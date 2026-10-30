package com.stardima.extractor.server.vedia;

import com.google.common.net.HttpHeaders;
import com.stardima.extractor.model.ExtractorLink;
import com.stardima.extractor.server.Server;
import com.stardima.extractor.util.HttpClient;
import com.startapp.simple.bloomfilter.parsing.TokenBuilder;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes3.dex */
public class VideaServer extends Server {
    private static final String STATIC_SECRET = "";

    public VideaServer(String url, Map<String, String> headers, int timeoutMs) {
        super(url, headers, timeoutMs);
    }

    private static byte[] rc4Decrypt(byte[] cipherText, String key) throws Exception {
        Cipher cipher = Cipher.getInstance("ARCFOUR");
        cipher.init(2, new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "ARCFOUR"));
        return cipher.doFinal(cipherText);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x041f  */
    @Override // com.stardima.extractor.server.Server
    public List<ExtractorLink> extract() throws Exception {
        String strSubstring;
        String str;
        HashMap map;
        String str2;
        ArrayList arrayList = new ArrayList();
        log("--------------------------------------------------");
        log("Starting extraction for URL: " + this.url);
        HashMap map2 = new HashMap();
        if (this.headers != null) {
            map2.putAll(this.headers);
        }
        map2.put(HttpHeaders.USER_AGENT, "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        map2.put(HttpHeaders.REFERER, this.url);
        log("Step 1: Fetching main page content...");
        String str3 = HttpClient.getWithHeaders(this.url, map2, this.timeoutMs).body;
        if (str3 == null || str3.isEmpty()) {
            throw new Exception("Videa page response was empty.");
        }
        log("Step 1: Main page fetched successfully.");
        Matcher matcher = Pattern.compile("[-/]([a-zA-Z0-9_]{10,})(?:\\?|&|$)").matcher(this.url);
        if (matcher.find()) {
            strSubstring = matcher.group(1);
        } else {
            Matcher matcher2 = Pattern.compile("player/v/([a-zA-Z0-9_-]+)").matcher(str3);
            if (matcher2.find()) {
                strSubstring = matcher2.group(1);
            } else {
                String[] strArrSplit = this.url.split("/");
                strSubstring = strArrSplit[strArrSplit.length - 1];
                if (strSubstring.contains(TokenBuilder.TOKEN_DELIMITER)) {
                    strSubstring = strSubstring.substring(strSubstring.lastIndexOf(TokenBuilder.TOKEN_DELIMITER) + 1);
                }
            }
        }
        log("Step 2: Extracted Video ID: " + strSubstring);
        Map<String, String> map3 = new HashMap<>();
        Matcher matcher3 = Pattern.compile("<iframe[^>]+src=\"(/player\\?[^\"]+)\"").matcher(str3);
        if (matcher3.find()) {
            String str4 = "https://videa.hu" + matcher3.group(1).replace("&amp;", "&");
            log("Step 3: Found Player iframe URL: " + str4);
            map3 = parseQueryParams(str4);
            String str5 = HttpClient.getWithHeaders(str4, map2, this.timeoutMs).body;
            log("Step 3: Fetched iframe content.");
            str = str4;
            str3 = str5;
        } else {
            log("Step 3: No iframe found, assuming main page is player.");
            str = null;
        }
        Matcher matcher4 = Pattern.compile("var _xt\\s*=\\s*[\"']([a-zA-Z0-9_]+)[\"']").matcher(str3);
        if (matcher4.find()) {
            String strGroup = matcher4.group(1);
            log("Step 3: Found '_xt' nonce.");
            String strSubstring2 = strGroup.substring(0, 32);
            String strSubstring3 = strGroup.substring(32);
            StringBuilder sb = new StringBuilder(32);
            short s = 1;
            int i = 0;
            for (int i2 = 32; i < i2; i2 = 32) {
                int iIndexOf = i - (STATIC_SECRET.indexOf(strSubstring2.charAt(i)) - 31);
                if (iIndexOf < 0) {
                    iIndexOf += strSubstring3.length();
                }
                if (iIndexOf >= 0 && iIndexOf < strSubstring3.length()) {
                    sb.append(strSubstring3.charAt(iIndexOf));
                }
                i++;
            }
            String string = sb.toString();
            String strSubstring4 = string.substring(0, 16);
            String strSubstring5 = string.substring(16);
            log("Step 4: Decrypted Nonce. _t: " + strSubstring4);
            String strGenerateRandomSeed = generateRandomSeed(8);
            map3.put("_s", strGenerateRandomSeed);
            map3.put("_t", strSubstring4);
            if (!map3.containsKey("v") && !map3.containsKey("f")) {
                map3.put("v", strSubstring);
            }
            StringBuilder sb2 = new StringBuilder("https://videa.hu/player/xml?");
            for (Map.Entry<String, String> entry : map3.entrySet()) {
                sb2.append(entry.getKey()).append("=").append(entry.getValue()).append("&");
            }
            String string2 = sb2.toString();
            if (string2.endsWith("&")) {
                string2 = string2.substring(0, string2.length() - 1);
            }
            log("Step 5: XML API URL: " + string2);
            if (str != null) {
                map2.put(HttpHeaders.REFERER, str);
            } else {
                map2.put(HttpHeaders.REFERER, "https://videa.hu/player?v=" + strSubstring);
            }
            map2.put(HttpHeaders.X_REQUESTED_WITH, "XMLHttpRequest");
            HttpClient.ResponseWithHeaders withHeaders = HttpClient.getWithHeaders(string2, map2, this.timeoutMs);
            String str6 = withHeaders.body;
            String str7 = withHeaders.headers.get("x-videa-xs");
            if (str7 == null) {
                str7 = withHeaders.headers.get("X-Videa-Xs");
            }
            if (str6 != null && str6.trim().startsWith("<?xml")) {
                log("Step 6: Received unencrypted XML. Content: " + str6);
                if (str6.contains("<error")) {
                    throw new Exception("Videa API Error: " + str6);
                }
            }
            if (str6 == null || str6.isEmpty() || str7 == null) {
                throw new Exception("Failed to retrieve encrypted data. Header x-videa-xs: " + str7);
            }
            String strReplaceAll = str6.replaceAll("\\s+", "");
            String str8 = strSubstring5 + strGenerateRandomSeed + str7;
            log("Step 7: Decrypting with key: " + str8);
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(new String(rc4Decrypt(Base64.getDecoder().decode(strReplaceAll), str8), StandardCharsets.UTF_8))));
            HashMap map4 = new HashMap();
            NodeList elementsByTagName = document.getElementsByTagName("hash_values");
            int i3 = 0;
            if (elementsByTagName.getLength() > 0) {
                NodeList childNodes = elementsByTagName.item(0).getChildNodes();
                int i4 = 0;
                while (i4 < childNodes.getLength()) {
                    Node nodeItem = childNodes.item(i4);
                    if (nodeItem.getNodeType() == s) {
                        map4.put(nodeItem.getNodeName(), nodeItem.getTextContent());
                    }
                    i4++;
                    s = 1;
                }
            }
            NodeList elementsByTagName2 = document.getElementsByTagName("video_source");
            HashMap map5 = new HashMap();
            if (str == null) {
                str = "https://videa.hu/";
            }
            map5.put(HttpHeaders.REFERER, str);
            map5.put(HttpHeaders.USER_AGENT, (String) map2.get(HttpHeaders.USER_AGENT));
            while (i3 < elementsByTagName2.getLength()) {
                Node nodeItem2 = elementsByTagName2.item(i3);
                if (nodeItem2.getNodeType() == 1) {
                    Element element = (Element) nodeItem2;
                    String textContent = element.getTextContent();
                    String attribute = element.getAttribute("name");
                    String attribute2 = element.getAttribute("mimetype");
                    String attribute3 = element.getAttribute("exp");
                    if (textContent == null || textContent.isEmpty()) {
                        map = map5;
                    } else {
                        if (textContent.startsWith("//")) {
                            textContent = "https:" + textContent;
                        }
                        String strReplace = textContent.replace("&amp;", "&");
                        if (attribute3 != null && !attribute3.isEmpty() && (str2 = (String) map4.get("hash_value_" + attribute)) != null) {
                            strReplace = strReplace + (strReplace.contains("?") ? "&" : "?") + "md5=" + str2 + "&expires=" + attribute3;
                        }
                        if (attribute2 != null && !attribute2.contains("mpegurl")) {
                            strReplace.contains(".m3u8");
                        }
                        log("Step 8: Found: " + attribute + " -> " + strReplace);
                        map = map5;
                        arrayList.add(new ExtractorLink("Videa", attribute, strReplace, attribute, map));
                    }
                } else {
                    map = map5;
                }
                i3++;
                map5 = map;
            }
            if (arrayList.isEmpty()) {
                throw new Exception("No video sources found.");
            }
            log("Extraction complete. Found " + arrayList.size() + " links.");
            return arrayList;
        }
        throw new Exception("Could not find '_xt' nonce.");
    }

    private String generateRandomSeed(int length) {
        StringBuilder sb = new StringBuilder(length);
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".length())));
        }
        return sb.toString();
    }

    private Map<String, String> parseQueryParams(String url) {
        HashMap map = new HashMap();
        try {
            if (url.contains("?")) {
                for (String str : url.split("\\?")[1].split("&")) {
                    String[] strArrSplit = str.split("=");
                    if (strArrSplit.length == 2) {
                        map.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            return map;
        }
    }

    private void log(String message) {
        System.out.println("[VideaServer] " + message);
    }
}
