package p276d8;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.g0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5925g0 {
    /* JADX INFO: renamed from: a */
    public static final long m29772a(String str, int i8, int i9) {
        int i10;
        AbstractC6232n.m31003e(str, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i8).toString());
        }
        if (i9 < i8) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i9 + " < " + i8).toString());
        }
        if (i9 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i9 + " > " + str.length()).toString());
        }
        long j8 = 0;
        while (i8 < i9) {
            char cCharAt = str.charAt(i8);
            if (cCharAt < 128) {
                j8++;
            } else {
                if (cCharAt < 2048) {
                    i10 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i10 = 3;
                } else {
                    int i11 = i8 + 1;
                    char cCharAt2 = i11 < i9 ? str.charAt(i11) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j8++;
                        i8 = i11;
                    } else {
                        j8 += (long) 4;
                        i8 += 2;
                    }
                }
                j8 += (long) i10;
            }
            i8++;
        }
        return j8;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m29773b(String str, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        return m29772a(str, i8, i9);
    }
}
