package p283e5;

/* JADX INFO: renamed from: e5.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6005l extends AbstractC5992F.e.d {

    /* JADX INFO: renamed from: a */
    private final long f26951a;

    /* JADX INFO: renamed from: b */
    private final String f26952b;

    /* JADX INFO: renamed from: c */
    private final AbstractC5992F.e.d.a f26953c;

    /* JADX INFO: renamed from: d */
    private final AbstractC5992F.e.d.c f26954d;

    /* JADX INFO: renamed from: e */
    private final AbstractC5992F.e.d.AbstractC8129d f26955e;

    /* JADX INFO: renamed from: f */
    private final AbstractC5992F.e.d.f f26956f;

    /* JADX INFO: renamed from: e5.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.b {

        /* JADX INFO: renamed from: a */
        private long f26957a;

        /* JADX INFO: renamed from: b */
        private String f26958b;

        /* JADX INFO: renamed from: c */
        private AbstractC5992F.e.d.a f26959c;

        /* JADX INFO: renamed from: d */
        private AbstractC5992F.e.d.c f26960d;

        /* JADX INFO: renamed from: e */
        private AbstractC5992F.e.d.AbstractC8129d f26961e;

        /* JADX INFO: renamed from: f */
        private AbstractC5992F.e.d.f f26962f;

        /* JADX INFO: renamed from: g */
        private byte f26963g;

        @Override // p283e5.AbstractC5992F.e.d.b
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d mo30311a() {
            String str;
            AbstractC5992F.e.d.a aVar;
            AbstractC5992F.e.d.c cVar;
            if (this.f26963g == 1 && (str = this.f26958b) != null && (aVar = this.f26959c) != null && (cVar = this.f26960d) != null) {
                return new C6005l(this.f26957a, str, aVar, cVar, this.f26961e, this.f26962f);
            }
            StringBuilder sb = new StringBuilder();
            if ((1 & this.f26963g) == 0) {
                sb.append(" timestamp");
            }
            if (this.f26958b == null) {
                sb.append(" type");
            }
            if (this.f26959c == null) {
                sb.append(" app");
            }
            if (this.f26960d == null) {
                sb.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.b
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.b mo30312b(AbstractC5992F.e.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f26959c = aVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.b
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.b mo30313c(AbstractC5992F.e.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.f26960d = cVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.b
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.d.b mo30314d(AbstractC5992F.e.d.AbstractC8129d abstractC8129d) {
            this.f26961e = abstractC8129d;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.b
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.d.b mo30315e(AbstractC5992F.e.d.f fVar) {
            this.f26962f = fVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.b
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.d.b mo30316f(long j8) {
            this.f26957a = j8;
            this.f26963g = (byte) (this.f26963g | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.b
        /* JADX INFO: renamed from: g */
        public AbstractC5992F.e.d.b mo30317g(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f26958b = str;
            return this;
        }

        b() {
        }

        private b(AbstractC5992F.e.d dVar) {
            this.f26957a = dVar.mo30217f();
            this.f26958b = dVar.mo30218g();
            this.f26959c = dVar.mo30213b();
            this.f26960d = dVar.mo30214c();
            this.f26961e = dVar.mo30215d();
            this.f26962f = dVar.mo30216e();
            this.f26963g = (byte) 1;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d
    /* JADX INFO: renamed from: b */
    public AbstractC5992F.e.d.a mo30213b() {
        return this.f26953c;
    }

    @Override // p283e5.AbstractC5992F.e.d
    /* JADX INFO: renamed from: c */
    public AbstractC5992F.e.d.c mo30214c() {
        return this.f26954d;
    }

    @Override // p283e5.AbstractC5992F.e.d
    /* JADX INFO: renamed from: d */
    public AbstractC5992F.e.d.AbstractC8129d mo30215d() {
        return this.f26955e;
    }

    @Override // p283e5.AbstractC5992F.e.d
    /* JADX INFO: renamed from: e */
    public AbstractC5992F.e.d.f mo30216e() {
        return this.f26956f;
    }

    public boolean equals(Object obj) {
        AbstractC5992F.e.d.AbstractC8129d abstractC8129d;
        AbstractC5992F.e.d.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d) {
            AbstractC5992F.e.d dVar = (AbstractC5992F.e.d) obj;
            if (this.f26951a == dVar.mo30217f() && this.f26952b.equals(dVar.mo30218g()) && this.f26953c.equals(dVar.mo30213b()) && this.f26954d.equals(dVar.mo30214c()) && ((abstractC8129d = this.f26955e) != null ? abstractC8129d.equals(dVar.mo30215d()) : dVar.mo30215d() == null) && ((fVar = this.f26956f) != null ? fVar.equals(dVar.mo30216e()) : dVar.mo30216e() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e.d
    /* JADX INFO: renamed from: f */
    public long mo30217f() {
        return this.f26951a;
    }

    @Override // p283e5.AbstractC5992F.e.d
    /* JADX INFO: renamed from: g */
    public String mo30218g() {
        return this.f26952b;
    }

    @Override // p283e5.AbstractC5992F.e.d
    /* JADX INFO: renamed from: h */
    public AbstractC5992F.e.d.b mo30219h() {
        return new b(this);
    }

    public int hashCode() {
        long j8 = this.f26951a;
        int iHashCode = (((((((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ this.f26952b.hashCode()) * 1000003) ^ this.f26953c.hashCode()) * 1000003) ^ this.f26954d.hashCode()) * 1000003;
        AbstractC5992F.e.d.AbstractC8129d abstractC8129d = this.f26955e;
        int iHashCode2 = (iHashCode ^ (abstractC8129d == null ? 0 : abstractC8129d.hashCode())) * 1000003;
        AbstractC5992F.e.d.f fVar = this.f26956f;
        return iHashCode2 ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{timestamp=" + this.f26951a + ", type=" + this.f26952b + ", app=" + this.f26953c + ", device=" + this.f26954d + ", log=" + this.f26955e + ", rollouts=" + this.f26956f + "}";
    }

    private C6005l(long j8, String str, AbstractC5992F.e.d.a aVar, AbstractC5992F.e.d.c cVar, AbstractC5992F.e.d.AbstractC8129d abstractC8129d, AbstractC5992F.e.d.f fVar) {
        this.f26951a = j8;
        this.f26952b = str;
        this.f26953c = aVar;
        this.f26954d = cVar;
        this.f26955e = abstractC8129d;
        this.f26956f = fVar;
    }
}
