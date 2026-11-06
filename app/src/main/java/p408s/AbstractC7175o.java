package p408s;

/* JADX INFO: renamed from: s.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7175o {

    /* JADX INFO: renamed from: a */
    public static final long[] f31234a = {-9187201950435737345L, -1};

    /* JADX INFO: renamed from: b */
    private static final C7173m f31235b = new C7173m(0);

    /* JADX INFO: renamed from: a */
    public static final int m33868a(int i8) {
        if (i8 == 7) {
            return 6;
        }
        return i8 - (i8 / 8);
    }

    /* JADX INFO: renamed from: b */
    public static final int m33869b(int i8) {
        if (i8 == 0) {
            return 6;
        }
        return (i8 * 2) + 1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m33870c(int i8) {
        if (i8 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static final int m33871d(int i8) {
        if (i8 == 7) {
            return 8;
        }
        return i8 + ((i8 - 1) / 7);
    }
}
