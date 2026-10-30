package com.stardima.extractor.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: JsUnpacker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\r\"\u00020\u000b¢\u0006\u0002\u0010\u000eJ\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000bJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\r\"\u00020\u000b¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/stardima/extractor/util/JsUnpacker;", "", "<init>", "()V", "packedRegex", "Lkotlin/text/Regex;", "packedExtractRegex", "unpackReplaceRegex", "detect", "", "scriptBlock", "", "", "", "([Ljava/lang/String;)Ljava/util/List;", "scriptBlocks", "", "unpack", "Lkotlin/sequences/Sequence;", "unpackAndCombine", "unpacking", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JsUnpacker {
    public static final JsUnpacker INSTANCE = new JsUnpacker();
    private static final Regex packedRegex = new Regex("eval[(]function[(]p,a,c,k,e,[r|d]?", new java.util.LinkedHashSet<RegexOption>(java.util.Arrays.asList(RegexOption.IGNORE_CASE, RegexOption.MULTILINE)));
    private static final Regex packedExtractRegex = new Regex("[}][(]'(.*)', *(\\d+), *(\\d+), *'(.*?)'[.]split[(]'[|]'[)]", new java.util.LinkedHashSet<RegexOption>(java.util.Arrays.asList(RegexOption.IGNORE_CASE, RegexOption.MULTILINE)));
    private static final Regex unpackReplaceRegex = new Regex("\\b\\w+\\b", new java.util.LinkedHashSet<RegexOption>(java.util.Arrays.asList(RegexOption.IGNORE_CASE, RegexOption.MULTILINE)));

    private JsUnpacker() {
    }

    public final boolean detect(String scriptBlock) {
        Intrinsics.checkNotNullParameter(scriptBlock, "scriptBlock");
        return packedRegex.containsMatchIn(scriptBlock);
    }

    public final Sequence<String> unpack(String scriptBlock) {
        Intrinsics.checkNotNullParameter(scriptBlock, "scriptBlock");
        if (!detect(scriptBlock)) {
            return SequencesKt.emptySequence();
        }
        return unpacking(scriptBlock);
    }

    public final String unpackAndCombine(String scriptBlock) {
        Intrinsics.checkNotNullParameter(scriptBlock, "scriptBlock");
        Sequence<String> sequenceUnpack = unpack(scriptBlock);
        if (SequencesKt.toList(sequenceUnpack).isEmpty()) {
            return null;
        }
        return String.join(" ", SequencesKt.toList(sequenceUnpack));
    }

    public final List<String> unpack(String... scriptBlock) {
        Intrinsics.checkNotNullParameter(scriptBlock, "scriptBlock");
        List<String> listDetect = detect((String[]) Arrays.copyOf(scriptBlock, scriptBlock.length));
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listDetect.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, INSTANCE.unpacking((String) it.next()));
        }
        return arrayList;
    }

    private final Sequence<String> unpacking(String scriptBlock) {
        return SequencesKt.mapNotNull(packedExtractRegex.findAll(scriptBlock, 0), new Function1() { // from class: com.stardima.extractor.util.JsUnpacker$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JsUnpacker.unpacking$lambda$4((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unpacking$lambda$4(MatchResult result) {
        String value;
        String value2;
        Integer intOrNull;
        String value3;
        Intrinsics.checkNotNullParameter(result, "result");
        MatchGroup matchGroup = result.getGroups().get(1);
        String value4 = matchGroup != null ? matchGroup.getValue() : null;
        MatchGroup matchGroup2 = result.getGroups().get(4);
        final List listSplit$default = (matchGroup2 == null || (value3 = matchGroup2.getValue()) == null) ? null : java.util.Arrays.asList(value3.split("\\|"));
        MatchGroup matchGroup3 = result.getGroups().get(2);
        int iIntValue = (matchGroup3 == null || (value2 = matchGroup3.getValue()) == null || (intOrNull = StringsKt.toIntOrNull(value2)) == null) ? 10 : intOrNull.intValue();
        MatchGroup matchGroup4 = result.getGroups().get(3);
        Integer intOrNull2 = (matchGroup4 == null || (value = matchGroup4.getValue()) == null) ? null : StringsKt.toIntOrNull(value);
        final com.stardima.extractor.js.unpacker.Unbaser unbaser = new com.stardima.extractor.js.unpacker.Unbaser(iIntValue);
        if (listSplit$default == null || intOrNull2 == null || listSplit$default.size() != intOrNull2.intValue() || value4 == null) {
            return null;
        }
        return unpackReplaceRegex.replace(value4, new Function1() { // from class: com.stardima.extractor.util.JsUnpacker$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JsUnpacker.unpacking$lambda$4$lambda$3(listSplit$default, unbaser, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence unpacking$lambda$4$lambda$3(List list, com.stardima.extractor.js.unpacker.Unbaser unbaser, MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        String value = match.getValue();
        String str = (String) list.get(unbaser.unbase(value));
        if (str.length() != 0) {
            value = str;
        }
        return value;
    }

    public final List<String> detect(String... scriptBlock) {
        Intrinsics.checkNotNullParameter(scriptBlock, "scriptBlock");
        ArrayList arrayList = new ArrayList();
        for (String str : scriptBlock) {
            if (!packedRegex.containsMatchIn(str)) {
                str = null;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final List<String> detect(Collection<String> scriptBlocks) {
        Intrinsics.checkNotNullParameter(scriptBlocks, "scriptBlocks");
        String[] strArr = (String[]) scriptBlocks.toArray(new String[0]);
        return detect((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final List<String> unpack(Collection<String> scriptBlocks) {
        Intrinsics.checkNotNullParameter(scriptBlocks, "scriptBlocks");
        String[] strArr = (String[]) scriptBlocks.toArray(new String[0]);
        return unpack((String[]) Arrays.copyOf(strArr, strArr.length));
    }
}
