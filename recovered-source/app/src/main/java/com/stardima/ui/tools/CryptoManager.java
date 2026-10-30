package com.stardima.ui.tools;

import android.content.Context;
import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public class CryptoManager {
    public static native String getDynamicNetworkToken(Context context, long timestamp);

    private static native String getNativeIV();

    private static native String getNativeKey();

    static {
        System.loadLibrary("native-lib");
    }

    public static String encrypt(String plainText) {
        if (plainText == null) {
            return null;
        }
        try {
            String nativeKey = getNativeKey();
            IvParameterSpec ivParameterSpec = new IvParameterSpec(getNativeIV().getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(nativeKey.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return Base64.encodeToString(cipher.doFinal(plainText.getBytes("UTF-8")), 2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String decrypt(String encryptedText) {
        try {
            String nativeKey = getNativeKey();
            IvParameterSpec ivParameterSpec = new IvParameterSpec(getNativeIV().getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(nativeKey.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(encryptedText, 0)), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
