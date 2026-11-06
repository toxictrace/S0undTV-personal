package p283e5;

/* JADX INFO: renamed from: e5.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6012s extends AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b {

    /* JADX INFO: renamed from: a */
    private final long f27023a;

    /* JADX INFO: renamed from: b */
    private final String f27024b;

    /* JADX INFO: renamed from: c */
    private final String f27025c;

    /* JADX INFO: renamed from: d */
    private final long f27026d;

    /* JADX INFO: renamed from: e */
    private final int f27027e;

    /* JADX INFO: renamed from: e5.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a {

        /* JADX INFO: renamed from: a */
        private long f27028a;

        /* JADX INFO: renamed from: b */
        private String f27029b;

        /* JADX INFO: renamed from: c */
        private String f27030c;

        /* JADX INFO: renamed from: d */
        private long f27031d;

        /* JADX INFO: renamed from: e */
        private int f27032e;

        /* JADX INFO: renamed from: f */
        private byte f27033f;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b mo30295a() {
            String str;
            if (this.f27033f == 7 && (str = this.f27029b) != null) {
                return new C6012s(this.f27028a, str, this.f27030c, this.f27031d, this.f27032e);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f27033f & 1) == 0) {
                sb.append(" pc");
            }
            if (this.f27029b == null) {
                sb.append(" symbol");
            }
            if ((this.f27033f & 2) == 0) {
                sb.append(" offset");
            }
            if ((this.f27033f & 4) == 0) {
                sb.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a mo30296b(String str) {
            this.f27030c = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a mo30297c(int i8) {
            this.f27032e = i8;
            this.f27033f = (byte) (this.f27033f | 4);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a mo30298d(long j8) {
            this.f27031d = j8;
            this.f27033f = (byte) (this.f27033f | 2);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a mo30299e(long j8) {
            this.f27028a = j8;
            this.f27033f = (byte) (this.f27033f | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b.AbstractC8127a mo30300f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f27029b = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b
    /* JADX INFO: renamed from: b */
    public String mo30290b() {
        return this.f27025c;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b
    /* JADX INFO: renamed from: c */
    public int mo30291c() {
        return this.f27027e;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b
    /* JADX INFO: renamed from: d */
    public long mo30292d() {
        return this.f27026d;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b
    /* JADX INFO: renamed from: e */
    public long mo30293e() {
        return this.f27023a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b) {
            AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b abstractC8126b = (AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b) obj;
            if (this.f27023a == abstractC8126b.mo30293e() && this.f27024b.equals(abstractC8126b.mo30294f()) && ((str = this.f27025c) != null ? str.equals(abstractC8126b.mo30290b()) : abstractC8126b.mo30290b() == null) && this.f27026d == abstractC8126b.mo30292d() && this.f27027e == abstractC8126b.mo30291c()) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8124e.AbstractC8126b
    /* JADX INFO: renamed from: f */
    public String mo30294f() {
        return this.f27024b;
    }

    public int hashCode() {
        long j8 = this.f27023a;
        int iHashCode = (((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ this.f27024b.hashCode()) * 1000003;
        String str = this.f27025c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j9 = this.f27026d;
        return ((iHashCode2 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f27027e;
    }

    public String toString() {
        return "Frame{pc=" + this.f27023a + ", symbol=" + this.f27024b + ", file=" + this.f27025c + ", offset=" + this.f27026d + ", importance=" + this.f27027e + "}";
    }

    private C6012s(long j8, String str, String str2, long j9, int i8) {
        this.f27023a = j8;
        this.f27024b = str;
        this.f27025c = str2;
        this.f27026d = j9;
        this.f27027e = i8;
    }
}
