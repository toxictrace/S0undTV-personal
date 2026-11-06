package p131O4;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: O4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1793c {
    /* JADX INFO: renamed from: a */
    public static char m8530a(long j8) {
        char c9 = (char) j8;
        AbstractC1315o.m5655i(((long) c9) == j8, "Out of range: %s", j8);
        return c9;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8531b(char[] cArr, char c9) {
        for (char c10 : cArr) {
            if (c10 == c9) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static char m8532c(byte b9, byte b10) {
        return (char) ((b9 << 8) | (b10 & 255));
    }
}
