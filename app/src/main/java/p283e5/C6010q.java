package p283e5;

/* JADX INFO: renamed from: e5.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6010q extends AbstractC5992F.e.d.a.b.AbstractC8122d {

    /* JADX INFO: renamed from: a */
    private final String f27009a;

    /* JADX INFO: renamed from: b */
    private final String f27010b;

    /* JADX INFO: renamed from: c */
    private final long f27011c;

    /* JADX INFO: renamed from: e5.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a {

        /* JADX INFO: renamed from: a */
        private String f27012a;

        /* JADX INFO: renamed from: b */
        private String f27013b;

        /* JADX INFO: renamed from: c */
        private long f27014c;

        /* JADX INFO: renamed from: d */
        private byte f27015d;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.a.b.AbstractC8122d mo30277a() {
            String str;
            String str2;
            if (this.f27015d == 1 && (str = this.f27012a) != null && (str2 = this.f27013b) != null) {
                return new C6010q(str, str2, this.f27014c);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27012a == null) {
                sb.append(" name");
            }
            if (this.f27013b == null) {
                sb.append(" code");
            }
            if ((1 & this.f27015d) == 0) {
                sb.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a mo30278b(long j8) {
            this.f27014c = j8;
            this.f27015d = (byte) (this.f27015d | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a mo30279c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f27013b = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.a.b.AbstractC8122d.AbstractC8123a mo30280d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f27012a = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8122d
    /* JADX INFO: renamed from: b */
    public long mo30274b() {
        return this.f27011c;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8122d
    /* JADX INFO: renamed from: c */
    public String mo30275c() {
        return this.f27010b;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8122d
    /* JADX INFO: renamed from: d */
    public String mo30276d() {
        return this.f27009a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.a.b.AbstractC8122d) {
            AbstractC5992F.e.d.a.b.AbstractC8122d abstractC8122d = (AbstractC5992F.e.d.a.b.AbstractC8122d) obj;
            if (this.f27009a.equals(abstractC8122d.mo30276d()) && this.f27010b.equals(abstractC8122d.mo30275c()) && this.f27011c == abstractC8122d.mo30274b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f27009a.hashCode() ^ 1000003) * 1000003) ^ this.f27010b.hashCode()) * 1000003;
        long j8 = this.f27011c;
        return iHashCode ^ ((int) (j8 ^ (j8 >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f27009a + ", code=" + this.f27010b + ", address=" + this.f27011c + "}";
    }

    private C6010q(String str, String str2, long j8) {
        this.f27009a = str;
        this.f27010b = str2;
        this.f27011c = j8;
    }
}
