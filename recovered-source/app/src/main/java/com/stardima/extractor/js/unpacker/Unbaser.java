package com.stardima.extractor.js.unpacker;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Unbaser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\tHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/stardima/extractor/js/unpacker/Unbaser;", "", "base", "", "<init>", "(I)V", "selector", "unbase", "value", "", "component1", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Unbaser {
    private final int base;
    private final int selector;
    private static final Map<Integer, String> ALPHABET = MapsKt.mapOf(TuplesKt.to(52, "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOP"), TuplesKt.to(54, "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQR"), TuplesKt.to(62, "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"), TuplesKt.to(95, " !\"#$%&\\'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~"));

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final int getBase() {
        return this.base;
    }

    public static /* synthetic */ Unbaser copy$default(Unbaser unbaser, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = unbaser.base;
        }
        return unbaser.copy(i);
    }

    public final Unbaser copy(int base) {
        return new Unbaser(base);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Unbaser) && this.base == ((Unbaser) other).base;
    }

    public int hashCode() {
        return Integer.hashCode(this.base);
    }

    public String toString() {
        return "Unbaser(base=" + this.base + ")";
    }

    public Unbaser(int i) {
        this.base = i;
        int i2 = 62;
        if (i > 62) {
            i2 = 95;
        } else if (i <= 54) {
            i2 = 52;
            if (i > 52) {
                i2 = 54;
            }
        }
        this.selector = i2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    public final int unbase(String value) {
        Map map;
        Integer num;
        Intrinsics.checkNotNullParameter(value, "value");
        int i = this.base;
        if (2 <= i && i < 37) {
            Integer intOrNull = StringsKt.toIntOrNull(value, i);
            if (intOrNull != null) {
                return intOrNull.intValue();
            }
            return 0;
        }
        String str = ALPHABET.get(Integer.valueOf(this.selector));
        if (str != null) {
            char[] charArray = str.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            if (charArray != null) {
                ArrayList arrayList = new ArrayList(charArray.length);
                int length = charArray.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    arrayList.add(TuplesKt.to(Character.valueOf(charArray[i2]), Integer.valueOf(i3)));
                    i2++;
                    i3++;
                }
                map = MapsKt.toMap(arrayList);
            } else {
                map = null;
            }
        } else {
            map = null;
        }
        char[] charArray2 = value.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray2, "toCharArray(...)");
        List<Character> listReversed = ArraysKt.reversed(charArray2);
        int size = listReversed.size();
        int iPow = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iPow += (int) (((float) Math.pow(this.base, i4)) * ((map == null || (num = (Integer) map.get(Character.valueOf(listReversed.get(i4).charValue()))) == null) ? 0 : num.intValue()));
        }
        return iPow;
    }
}
