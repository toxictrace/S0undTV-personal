package p086J4;

/* JADX INFO: renamed from: J4.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1315o {
    /* JADX INFO: renamed from: A */
    public static void m5645A(boolean z8, String str, Object obj) {
        if (!z8) {
            throw new IllegalStateException(AbstractC1320t.m5695b(str, obj));
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m5646B(boolean z8, String str, Object obj, Object obj2) {
        if (!z8) {
            throw new IllegalStateException(AbstractC1320t.m5695b(str, obj, obj2));
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m5647a(int i8, int i9, String str) {
        if (i8 < 0) {
            return AbstractC1320t.m5695b("%s (%s) must not be negative", str, Integer.valueOf(i8));
        }
        if (i9 >= 0) {
            return AbstractC1320t.m5695b("%s (%s) must be less than size (%s)", str, Integer.valueOf(i8), Integer.valueOf(i9));
        }
        throw new IllegalArgumentException("negative size: " + i9);
    }

    /* JADX INFO: renamed from: b */
    private static String m5648b(int i8, int i9, String str) {
        if (i8 < 0) {
            return AbstractC1320t.m5695b("%s (%s) must not be negative", str, Integer.valueOf(i8));
        }
        if (i9 >= 0) {
            return AbstractC1320t.m5695b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i8), Integer.valueOf(i9));
        }
        throw new IllegalArgumentException("negative size: " + i9);
    }

    /* JADX INFO: renamed from: c */
    private static String m5649c(int i8, int i9, int i10) {
        if (i8 < 0 || i8 > i10) {
            return m5648b(i8, i10, "start index");
        }
        return (i9 < 0 || i9 > i10) ? m5648b(i9, i10, "end index") : AbstractC1320t.m5695b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i9), Integer.valueOf(i8));
    }

    /* JADX INFO: renamed from: d */
    public static void m5650d(boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m5651e(boolean z8, Object obj) {
        if (!z8) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m5652f(boolean z8, String str, char c9) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1320t.m5695b(str, Character.valueOf(c9)));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m5653g(boolean z8, String str, int i8) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1320t.m5695b(str, Integer.valueOf(i8)));
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m5654h(boolean z8, String str, int i8, int i9) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1320t.m5695b(str, Integer.valueOf(i8), Integer.valueOf(i9)));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m5655i(boolean z8, String str, long j8) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1320t.m5695b(str, Long.valueOf(j8)));
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m5656j(boolean z8, String str, long j8, long j9) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1320t.m5695b(str, Long.valueOf(j8), Long.valueOf(j9)));
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m5657k(boolean z8, String str, Object obj) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1320t.m5695b(str, obj));
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m5658l(boolean z8, String str, Object obj, Object obj2) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1320t.m5695b(str, obj, obj2));
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m5659m(boolean z8, String str, Object... objArr) {
        if (!z8) {
            throw new IllegalArgumentException(AbstractC1320t.m5695b(str, objArr));
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m5660n(int i8, int i9) {
        return m5661o(i8, i9, "index");
    }

    /* JADX INFO: renamed from: o */
    public static int m5661o(int i8, int i9, String str) {
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(m5647a(i8, i9, str));
        }
        return i8;
    }

    /* JADX INFO: renamed from: p */
    public static Object m5662p(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: q */
    public static Object m5663q(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* JADX INFO: renamed from: r */
    public static int m5664r(int i8, int i9) {
        return m5665s(i8, i9, "index");
    }

    /* JADX INFO: renamed from: s */
    public static int m5665s(int i8, int i9, String str) {
        if (i8 < 0 || i8 > i9) {
            throw new IndexOutOfBoundsException(m5648b(i8, i9, str));
        }
        return i8;
    }

    /* JADX INFO: renamed from: t */
    public static void m5666t(int i8, int i9, int i10) {
        if (i8 < 0 || i9 < i8 || i9 > i10) {
            throw new IndexOutOfBoundsException(m5649c(i8, i9, i10));
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m5667u(boolean z8) {
        if (!z8) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m5668v(boolean z8, Object obj) {
        if (!z8) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m5669w(boolean z8, String str, char c9, char c10) {
        if (!z8) {
            throw new IllegalStateException(AbstractC1320t.m5695b(str, Character.valueOf(c9), Character.valueOf(c10)));
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m5670x(boolean z8, String str, int i8) {
        if (!z8) {
            throw new IllegalStateException(AbstractC1320t.m5695b(str, Integer.valueOf(i8)));
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m5671y(boolean z8, String str, int i8, int i9) {
        if (!z8) {
            throw new IllegalStateException(AbstractC1320t.m5695b(str, Integer.valueOf(i8), Integer.valueOf(i9)));
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m5672z(boolean z8, String str, long j8, long j9) {
        if (!z8) {
            throw new IllegalStateException(AbstractC1320t.m5695b(str, Long.valueOf(j8), Long.valueOf(j9)));
        }
    }
}
