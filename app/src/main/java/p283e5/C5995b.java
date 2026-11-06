package p283e5;

/* JADX INFO: renamed from: e5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5995b extends AbstractC5992F {

    /* JADX INFO: renamed from: b */
    private final String f26833b;

    /* JADX INFO: renamed from: c */
    private final String f26834c;

    /* JADX INFO: renamed from: d */
    private final int f26835d;

    /* JADX INFO: renamed from: e */
    private final String f26836e;

    /* JADX INFO: renamed from: f */
    private final String f26837f;

    /* JADX INFO: renamed from: g */
    private final String f26838g;

    /* JADX INFO: renamed from: h */
    private final String f26839h;

    /* JADX INFO: renamed from: i */
    private final String f26840i;

    /* JADX INFO: renamed from: j */
    private final String f26841j;

    /* JADX INFO: renamed from: k */
    private final AbstractC5992F.e f26842k;

    /* JADX INFO: renamed from: l */
    private final AbstractC5992F.d f26843l;

    /* JADX INFO: renamed from: m */
    private final AbstractC5992F.a f26844m;

    /* JADX INFO: renamed from: e5.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.b {

        /* JADX INFO: renamed from: a */
        private String f26845a;

        /* JADX INFO: renamed from: b */
        private String f26846b;

        /* JADX INFO: renamed from: c */
        private int f26847c;

        /* JADX INFO: renamed from: d */
        private String f26848d;

        /* JADX INFO: renamed from: e */
        private String f26849e;

        /* JADX INFO: renamed from: f */
        private String f26850f;

        /* JADX INFO: renamed from: g */
        private String f26851g;

        /* JADX INFO: renamed from: h */
        private String f26852h;

        /* JADX INFO: renamed from: i */
        private String f26853i;

        /* JADX INFO: renamed from: j */
        private AbstractC5992F.e f26854j;

        /* JADX INFO: renamed from: k */
        private AbstractC5992F.d f26855k;

        /* JADX INFO: renamed from: l */
        private AbstractC5992F.a f26856l;

        /* JADX INFO: renamed from: m */
        private byte f26857m;

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: a */
        public AbstractC5992F mo30114a() {
            if (this.f26857m == 1 && this.f26845a != null && this.f26846b != null && this.f26848d != null && this.f26852h != null && this.f26853i != null) {
                return new C5995b(this.f26845a, this.f26846b, this.f26847c, this.f26848d, this.f26849e, this.f26850f, this.f26851g, this.f26852h, this.f26853i, this.f26854j, this.f26855k, this.f26856l);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26845a == null) {
                sb.append(" sdkVersion");
            }
            if (this.f26846b == null) {
                sb.append(" gmpAppId");
            }
            if ((1 & this.f26857m) == 0) {
                sb.append(" platform");
            }
            if (this.f26848d == null) {
                sb.append(" installationUuid");
            }
            if (this.f26852h == null) {
                sb.append(" buildVersion");
            }
            if (this.f26853i == null) {
                sb.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.b mo30115b(AbstractC5992F.a aVar) {
            this.f26856l = aVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.b mo30116c(String str) {
            this.f26851g = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.b mo30117d(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f26852h = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.b mo30118e(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f26853i = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.b mo30119f(String str) {
            this.f26850f = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: g */
        public AbstractC5992F.b mo30120g(String str) {
            this.f26849e = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: h */
        public AbstractC5992F.b mo30121h(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f26846b = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: i */
        public AbstractC5992F.b mo30122i(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f26848d = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: j */
        public AbstractC5992F.b mo30123j(AbstractC5992F.d dVar) {
            this.f26855k = dVar;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: k */
        public AbstractC5992F.b mo30124k(int i8) {
            this.f26847c = i8;
            this.f26857m = (byte) (this.f26857m | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: l */
        public AbstractC5992F.b mo30125l(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f26845a = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.b
        /* JADX INFO: renamed from: m */
        public AbstractC5992F.b mo30126m(AbstractC5992F.e eVar) {
            this.f26854j = eVar;
            return this;
        }

        b() {
        }

        private b(AbstractC5992F abstractC5992F) {
            this.f26845a = abstractC5992F.mo30076m();
            this.f26846b = abstractC5992F.mo30072i();
            this.f26847c = abstractC5992F.mo30075l();
            this.f26848d = abstractC5992F.mo30073j();
            this.f26849e = abstractC5992F.mo30071h();
            this.f26850f = abstractC5992F.mo30070g();
            this.f26851g = abstractC5992F.mo30067d();
            this.f26852h = abstractC5992F.mo30068e();
            this.f26853i = abstractC5992F.mo30069f();
            this.f26854j = abstractC5992F.mo30077n();
            this.f26855k = abstractC5992F.mo30074k();
            this.f26856l = abstractC5992F.mo30066c();
            this.f26857m = (byte) 1;
        }
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: c */
    public AbstractC5992F.a mo30066c() {
        return this.f26844m;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: d */
    public String mo30067d() {
        return this.f26839h;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: e */
    public String mo30068e() {
        return this.f26840i;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        AbstractC5992F.e eVar;
        AbstractC5992F.d dVar;
        AbstractC5992F.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F) {
            AbstractC5992F abstractC5992F = (AbstractC5992F) obj;
            if (this.f26833b.equals(abstractC5992F.mo30076m()) && this.f26834c.equals(abstractC5992F.mo30072i()) && this.f26835d == abstractC5992F.mo30075l() && this.f26836e.equals(abstractC5992F.mo30073j()) && ((str = this.f26837f) != null ? str.equals(abstractC5992F.mo30071h()) : abstractC5992F.mo30071h() == null) && ((str2 = this.f26838g) != null ? str2.equals(abstractC5992F.mo30070g()) : abstractC5992F.mo30070g() == null) && ((str3 = this.f26839h) != null ? str3.equals(abstractC5992F.mo30067d()) : abstractC5992F.mo30067d() == null) && this.f26840i.equals(abstractC5992F.mo30068e()) && this.f26841j.equals(abstractC5992F.mo30069f()) && ((eVar = this.f26842k) != null ? eVar.equals(abstractC5992F.mo30077n()) : abstractC5992F.mo30077n() == null) && ((dVar = this.f26843l) != null ? dVar.equals(abstractC5992F.mo30074k()) : abstractC5992F.mo30074k() == null) && ((aVar = this.f26844m) != null ? aVar.equals(abstractC5992F.mo30066c()) : abstractC5992F.mo30066c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: f */
    public String mo30069f() {
        return this.f26841j;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: g */
    public String mo30070g() {
        return this.f26838g;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: h */
    public String mo30071h() {
        return this.f26837f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f26833b.hashCode() ^ 1000003) * 1000003) ^ this.f26834c.hashCode()) * 1000003) ^ this.f26835d) * 1000003) ^ this.f26836e.hashCode()) * 1000003;
        String str = this.f26837f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f26838g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f26839h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f26840i.hashCode()) * 1000003) ^ this.f26841j.hashCode()) * 1000003;
        AbstractC5992F.e eVar = this.f26842k;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        AbstractC5992F.d dVar = this.f26843l;
        int iHashCode6 = (iHashCode5 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        AbstractC5992F.a aVar = this.f26844m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: i */
    public String mo30072i() {
        return this.f26834c;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: j */
    public String mo30073j() {
        return this.f26836e;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: k */
    public AbstractC5992F.d mo30074k() {
        return this.f26843l;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: l */
    public int mo30075l() {
        return this.f26835d;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: m */
    public String mo30076m() {
        return this.f26833b;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: n */
    public AbstractC5992F.e mo30077n() {
        return this.f26842k;
    }

    @Override // p283e5.AbstractC5992F
    /* JADX INFO: renamed from: o */
    protected AbstractC5992F.b mo30078o() {
        return new b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f26833b + ", gmpAppId=" + this.f26834c + ", platform=" + this.f26835d + ", installationUuid=" + this.f26836e + ", firebaseInstallationId=" + this.f26837f + ", firebaseAuthenticationToken=" + this.f26838g + ", appQualitySessionId=" + this.f26839h + ", buildVersion=" + this.f26840i + ", displayVersion=" + this.f26841j + ", session=" + this.f26842k + ", ndkPayload=" + this.f26843l + ", appExitInfo=" + this.f26844m + "}";
    }

    private C5995b(String str, String str2, int i8, String str3, String str4, String str5, String str6, String str7, String str8, AbstractC5992F.e eVar, AbstractC5992F.d dVar, AbstractC5992F.a aVar) {
        this.f26833b = str;
        this.f26834c = str2;
        this.f26835d = i8;
        this.f26836e = str3;
        this.f26837f = str4;
        this.f26838g = str5;
        this.f26839h = str6;
        this.f26840i = str7;
        this.f26841j = str8;
        this.f26842k = eVar;
        this.f26843l = dVar;
        this.f26844m = aVar;
    }
}
