package p188U7;

/* JADX INFO: renamed from: U7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2568a {

    /* JADX INFO: renamed from: a */
    private final int f10918a;

    /* JADX INFO: renamed from: b */
    private long f10919b;

    /* JADX INFO: renamed from: c */
    private long f10920c;

    public C2568a(int i8) {
        this.f10918a = i8;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m12159c(C2568a c2568a, long j8, long j9, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            j8 = 0;
        }
        if ((i8 & 2) != 0) {
            j9 = 0;
        }
        c2568a.m12161b(j8, j9);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m12160a() {
        return this.f10919b - this.f10920c;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m12161b(long j8, long j9) {
        try {
            if (j8 < 0) {
                throw new IllegalStateException("Check failed.");
            }
            if (j9 < 0) {
                throw new IllegalStateException("Check failed.");
            }
            long j10 = this.f10919b + j8;
            this.f10919b = j10;
            long j11 = this.f10920c + j9;
            this.f10920c = j11;
            if (j11 > j10) {
                throw new IllegalStateException("Check failed.");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        return "WindowCounter(streamId=" + this.f10918a + ", total=" + this.f10919b + ", acknowledged=" + this.f10920c + ", unacknowledged=" + m12160a() + ')';
    }
}
