package p055G0;

/* JADX INFO: renamed from: G0.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0619T {
    /* JADX INFO: renamed from: a */
    public static int m2822a(int i8) {
        return m2823b(i8, 0, 0, 0);
    }

    /* JADX INFO: renamed from: b */
    public static int m2823b(int i8, int i9, int i10, int i11) {
        return m2825d(i8, i9, i10, 0, 128, i11);
    }

    /* JADX INFO: renamed from: c */
    public static int m2824c(int i8, int i9, int i10, int i11, int i12) {
        return m2825d(i8, i9, i10, i11, i12, 0);
    }

    /* JADX INFO: renamed from: d */
    public static int m2825d(int i8, int i9, int i10, int i11, int i12, int i13) {
        return i8 | i9 | i10 | i11 | i12 | i13;
    }

    /* JADX INFO: renamed from: e */
    public static int m2826e(int i8) {
        return i8 & 24;
    }

    /* JADX INFO: renamed from: f */
    public static int m2827f(int i8) {
        return i8 & 3584;
    }

    /* JADX INFO: renamed from: g */
    public static int m2828g(int i8) {
        return i8 & 384;
    }

    /* JADX INFO: renamed from: h */
    public static int m2829h(int i8) {
        return i8 & 7;
    }

    /* JADX INFO: renamed from: i */
    public static int m2830i(int i8) {
        return i8 & 64;
    }

    /* JADX INFO: renamed from: j */
    public static int m2831j(int i8) {
        return i8 & 32;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m2832k(int i8, boolean z8) {
        int iM2829h = m2829h(i8);
        if (iM2829h != 4) {
            return z8 && iM2829h == 3;
        }
        return true;
    }
}
