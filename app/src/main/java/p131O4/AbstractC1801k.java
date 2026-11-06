package p131O4;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: O4.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1801k {
    /* JADX INFO: renamed from: a */
    public static byte m8585a(long j8) {
        AbstractC1315o.m5655i((j8 >> 8) == 0, "out of range: %s", j8);
        return (byte) j8;
    }

    /* JADX INFO: renamed from: b */
    public static int m8586b(byte b9) {
        return b9 & 255;
    }
}
