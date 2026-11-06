package p334j7;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: j7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6503d {
    /* JADX INFO: renamed from: a */
    public static final String m31846a(Object obj, Object obj2) {
        AbstractC6232n.m31003e(obj, "from");
        AbstractC6232n.m31003e(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    /* JADX INFO: renamed from: b */
    public static final void m31847b(int i8, int i9) {
        if (i9 <= i8) {
            throw new IllegalArgumentException(m31846a(Integer.valueOf(i8), Integer.valueOf(i9)).toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m31848c(int i8) {
        return 31 - Integer.numberOfLeadingZeros(i8);
    }

    /* JADX INFO: renamed from: d */
    public static final int m31849d(int i8, int i9) {
        return (i8 >>> (32 - i9)) & ((-i9) >> 31);
    }
}
