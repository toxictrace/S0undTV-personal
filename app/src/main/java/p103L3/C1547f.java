package p103L3;

/* JADX INFO: renamed from: L3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1547f {

    /* JADX INFO: renamed from: c */
    private static final C1547f f6687c = new a().m7274a();

    /* JADX INFO: renamed from: a */
    private final long f6688a;

    /* JADX INFO: renamed from: b */
    private final long f6689b;

    /* JADX INFO: renamed from: L3.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private long f6690a = 0;

        /* JADX INFO: renamed from: b */
        private long f6691b = 0;

        a() {
        }

        /* JADX INFO: renamed from: a */
        public C1547f m7274a() {
            return new C1547f(this.f6690a, this.f6691b);
        }

        /* JADX INFO: renamed from: b */
        public a m7275b(long j8) {
            this.f6691b = j8;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m7276c(long j8) {
            this.f6690a = j8;
            return this;
        }
    }

    C1547f(long j8, long j9) {
        this.f6688a = j8;
        this.f6689b = j9;
    }

    /* JADX INFO: renamed from: c */
    public static a m7271c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public long m7272a() {
        return this.f6689b;
    }

    /* JADX INFO: renamed from: b */
    public long m7273b() {
        return this.f6688a;
    }
}
