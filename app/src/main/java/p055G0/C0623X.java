package p055G0;

import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: G0.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0623X {

    /* JADX INFO: renamed from: c */
    public static final C0623X f2508c;

    /* JADX INFO: renamed from: d */
    public static final C0623X f2509d;

    /* JADX INFO: renamed from: e */
    public static final C0623X f2510e;

    /* JADX INFO: renamed from: f */
    public static final C0623X f2511f;

    /* JADX INFO: renamed from: g */
    public static final C0623X f2512g;

    /* JADX INFO: renamed from: a */
    public final long f2513a;

    /* JADX INFO: renamed from: b */
    public final long f2514b;

    static {
        C0623X c0623x = new C0623X(0L, 0L);
        f2508c = c0623x;
        f2509d = new C0623X(Long.MAX_VALUE, Long.MAX_VALUE);
        f2510e = new C0623X(Long.MAX_VALUE, 0L);
        f2511f = new C0623X(0L, Long.MAX_VALUE);
        f2512g = c0623x;
    }

    public C0623X(long j8, long j9) {
        AbstractC1315o.m5650d(j8 >= 0);
        AbstractC1315o.m5650d(j9 >= 0);
        this.f2513a = j8;
        this.f2514b = j9;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public long m2844a(long j8, long j9, long j10) {
        long j11 = this.f2513a;
        if (j11 == 0 && this.f2514b == 0) {
            return j8;
        }
        long jM437v1 = AbstractC0144e0.m437v1(j8, j11, Long.MIN_VALUE);
        long jM378c = AbstractC0144e0.m378c(j8, this.f2514b, Long.MAX_VALUE);
        boolean z8 = false;
        boolean z9 = jM437v1 <= j9 && j9 <= jM378c;
        if (jM437v1 <= j10 && j10 <= jM378c) {
            z8 = true;
        }
        if (z9 && z8) {
            if (Math.abs(j9 - j8) <= Math.abs(j10 - j8)) {
                return j9;
            }
            return j10;
        }
        if (!z9) {
            if (z8) {
                return j10;
            }
            return jM437v1;
        }
        return j9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0623X.class == obj.getClass()) {
            C0623X c0623x = (C0623X) obj;
            if (this.f2513a == c0623x.f2513a && this.f2514b == c0623x.f2514b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f2513a) * 31) + ((int) this.f2514b);
    }
}
