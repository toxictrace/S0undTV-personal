package p283e5;

/* JADX INFO: renamed from: e5.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6008o extends AbstractC5992F.e.d.a.b.AbstractC8118a {

    /* JADX INFO: renamed from: a */
    private final long f26989a;

    /* JADX INFO: renamed from: b */
    private final long f26990b;

    /* JADX INFO: renamed from: c */
    private final String f26991c;

    /* JADX INFO: renamed from: d */
    private final String f26992d;

    /* JADX INFO: renamed from: e5.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a {

        /* JADX INFO: renamed from: a */
        private long f26993a;

        /* JADX INFO: renamed from: b */
        private long f26994b;

        /* JADX INFO: renamed from: c */
        private String f26995c;

        /* JADX INFO: renamed from: d */
        private String f26996d;

        /* JADX INFO: renamed from: e */
        private byte f26997e;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.a.b.AbstractC8118a mo30249a() {
            String str;
            if (this.f26997e == 3 && (str = this.f26995c) != null) {
                return new C6008o(this.f26993a, this.f26994b, str, this.f26996d);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f26997e & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((this.f26997e & 2) == 0) {
                sb.append(" size");
            }
            if (this.f26995c == null) {
                sb.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a mo30250b(long j8) {
            this.f26993a = j8;
            this.f26997e = (byte) (this.f26997e | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a mo30251c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f26995c = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a mo30252d(long j8) {
            this.f26994b = j8;
            this.f26997e = (byte) (this.f26997e | 2);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.a.b.AbstractC8118a.AbstractC8119a mo30253e(String str) {
            this.f26996d = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a
    /* JADX INFO: renamed from: b */
    public long mo30244b() {
        return this.f26989a;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a
    /* JADX INFO: renamed from: c */
    public String mo30245c() {
        return this.f26991c;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a
    /* JADX INFO: renamed from: d */
    public long mo30246d() {
        return this.f26990b;
    }

    @Override // p283e5.AbstractC5992F.e.d.a.b.AbstractC8118a
    /* JADX INFO: renamed from: e */
    public String mo30247e() {
        return this.f26992d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.a.b.AbstractC8118a) {
            AbstractC5992F.e.d.a.b.AbstractC8118a abstractC8118a = (AbstractC5992F.e.d.a.b.AbstractC8118a) obj;
            if (this.f26989a == abstractC8118a.mo30244b() && this.f26990b == abstractC8118a.mo30246d() && this.f26991c.equals(abstractC8118a.mo30245c()) && ((str = this.f26992d) != null ? str.equals(abstractC8118a.mo30247e()) : abstractC8118a.mo30247e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j8 = this.f26989a;
        long j9 = this.f26990b;
        int iHashCode = (((((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ this.f26991c.hashCode()) * 1000003;
        String str = this.f26992d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f26989a + ", size=" + this.f26990b + ", name=" + this.f26991c + ", uuid=" + this.f26992d + "}";
    }

    private C6008o(long j8, long j9, String str, String str2) {
        this.f26989a = j8;
        this.f26990b = j9;
        this.f26991c = str;
        this.f26992d = str2;
    }
}
