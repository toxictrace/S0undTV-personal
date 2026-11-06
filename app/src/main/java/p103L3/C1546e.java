package p103L3;

/* JADX INFO: renamed from: L3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1546e {

    /* JADX INFO: renamed from: c */
    private static final C1546e f6682c = new a().m7268a();

    /* JADX INFO: renamed from: a */
    private final long f6683a;

    /* JADX INFO: renamed from: b */
    private final long f6684b;

    /* JADX INFO: renamed from: L3.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private long f6685a = 0;

        /* JADX INFO: renamed from: b */
        private long f6686b = 0;

        a() {
        }

        /* JADX INFO: renamed from: a */
        public C1546e m7268a() {
            return new C1546e(this.f6685a, this.f6686b);
        }

        /* JADX INFO: renamed from: b */
        public a m7269b(long j8) {
            this.f6685a = j8;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m7270c(long j8) {
            this.f6686b = j8;
            return this;
        }
    }

    C1546e(long j8, long j9) {
        this.f6683a = j8;
        this.f6684b = j9;
    }

    /* JADX INFO: renamed from: c */
    public static a m7265c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public long m7266a() {
        return this.f6683a;
    }

    /* JADX INFO: renamed from: b */
    public long m7267b() {
        return this.f6684b;
    }
}
