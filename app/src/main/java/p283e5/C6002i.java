package p283e5;

/* JADX INFO: renamed from: e5.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6002i extends AbstractC5992F.e.a {

    /* JADX INFO: renamed from: a */
    private final String f26920a;

    /* JADX INFO: renamed from: b */
    private final String f26921b;

    /* JADX INFO: renamed from: c */
    private final String f26922c;

    /* JADX INFO: renamed from: d */
    private final String f26923d;

    /* JADX INFO: renamed from: e */
    private final String f26924e;

    /* JADX INFO: renamed from: f */
    private final String f26925f;

    /* JADX INFO: renamed from: e5.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.a.AbstractC8116a {

        /* JADX INFO: renamed from: a */
        private String f26926a;

        /* JADX INFO: renamed from: b */
        private String f26927b;

        /* JADX INFO: renamed from: c */
        private String f26928c;

        /* JADX INFO: renamed from: d */
        private String f26929d;

        /* JADX INFO: renamed from: e */
        private String f26930e;

        /* JADX INFO: renamed from: f */
        private String f26931f;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.a.AbstractC8116a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.a mo30171a() {
            String str;
            String str2 = this.f26926a;
            if (str2 != null && (str = this.f26927b) != null) {
                return new C6002i(str2, str, this.f26928c, null, this.f26929d, this.f26930e, this.f26931f);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26926a == null) {
                sb.append(" identifier");
            }
            if (this.f26927b == null) {
                sb.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.a.AbstractC8116a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.a.AbstractC8116a mo30172b(String str) {
            this.f26930e = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.a.AbstractC8116a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.a.AbstractC8116a mo30173c(String str) {
            this.f26931f = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.a.AbstractC8116a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.a.AbstractC8116a mo30174d(String str) {
            this.f26928c = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.a.AbstractC8116a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.a.AbstractC8116a mo30175e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f26926a = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.a.AbstractC8116a
        /* JADX INFO: renamed from: f */
        public AbstractC5992F.e.a.AbstractC8116a mo30176f(String str) {
            this.f26929d = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.a.AbstractC8116a
        /* JADX INFO: renamed from: g */
        public AbstractC5992F.e.a.AbstractC8116a mo30177g(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f26927b = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.a
    /* JADX INFO: renamed from: b */
    public String mo30164b() {
        return this.f26924e;
    }

    @Override // p283e5.AbstractC5992F.e.a
    /* JADX INFO: renamed from: c */
    public String mo30165c() {
        return this.f26925f;
    }

    @Override // p283e5.AbstractC5992F.e.a
    /* JADX INFO: renamed from: d */
    public String mo30166d() {
        return this.f26922c;
    }

    @Override // p283e5.AbstractC5992F.e.a
    /* JADX INFO: renamed from: e */
    public String mo30167e() {
        return this.f26920a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.a) {
            AbstractC5992F.e.a aVar = (AbstractC5992F.e.a) obj;
            if (this.f26920a.equals(aVar.mo30167e()) && this.f26921b.equals(aVar.mo30170h()) && ((str = this.f26922c) != null ? str.equals(aVar.mo30166d()) : aVar.mo30166d() == null)) {
                aVar.mo30169g();
                String str2 = this.f26923d;
                if (str2 != null ? str2.equals(aVar.mo30168f()) : aVar.mo30168f() == null) {
                    String str3 = this.f26924e;
                    if (str3 != null ? str3.equals(aVar.mo30164b()) : aVar.mo30164b() == null) {
                        String str4 = this.f26925f;
                        if (str4 != null ? str4.equals(aVar.mo30165c()) : aVar.mo30165c() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5992F.e.a
    /* JADX INFO: renamed from: f */
    public String mo30168f() {
        return this.f26923d;
    }

    @Override // p283e5.AbstractC5992F.e.a
    /* JADX INFO: renamed from: g */
    public AbstractC5992F.e.a.b mo30169g() {
        return null;
    }

    @Override // p283e5.AbstractC5992F.e.a
    /* JADX INFO: renamed from: h */
    public String mo30170h() {
        return this.f26921b;
    }

    public int hashCode() {
        int iHashCode = (((this.f26920a.hashCode() ^ 1000003) * 1000003) ^ this.f26921b.hashCode()) * 1000003;
        String str = this.f26922c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f26923d;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f26924e;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f26925f;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.f26920a + ", version=" + this.f26921b + ", displayVersion=" + this.f26922c + ", organization=" + ((Object) null) + ", installationUuid=" + this.f26923d + ", developmentPlatform=" + this.f26924e + ", developmentPlatformVersion=" + this.f26925f + "}";
    }

    private C6002i(String str, String str2, String str3, AbstractC5992F.e.a.b bVar, String str4, String str5, String str6) {
        this.f26920a = str;
        this.f26921b = str2;
        this.f26922c = str3;
        this.f26923d = str4;
        this.f26924e = str5;
        this.f26925f = str6;
    }
}
