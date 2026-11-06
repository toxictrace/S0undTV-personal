package p010B0;

/* JADX INFO: renamed from: B0.k0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0156k0 {
    /* JADX INFO: renamed from: a */
    public static int m525a(int i8, int i9) {
        if (i8 != 1) {
            if (i8 == 3) {
                return AbstractC0144e0.m388f0(i9);
            }
            if (i8 != 65534) {
                return 0;
            }
        }
        return AbstractC0144e0.m412n0(i9);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m526b(int i8, int i9) {
        if ((i8 >> 18) == 0) {
            return i8 == 0 || Integer.bitCount(i8) == i9;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static int m527c(int i8) {
        if (i8 == 0) {
            return -1;
        }
        return i8 << 2;
    }
}
