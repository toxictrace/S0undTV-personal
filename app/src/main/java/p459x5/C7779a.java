package p459x5;

/* JADX INFO: renamed from: x5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7779a extends AbstractC7782d {

    /* JADX INFO: renamed from: a */
    private final String f33729a;

    /* JADX INFO: renamed from: b */
    private final String f33730b;

    /* JADX INFO: renamed from: c */
    private final String f33731c;

    /* JADX INFO: renamed from: d */
    private final AbstractC7784f f33732d;

    /* JADX INFO: renamed from: e */
    private final AbstractC7782d.b f33733e;

    /* JADX INFO: renamed from: x5.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC7782d.a {

        /* JADX INFO: renamed from: a */
        private String f33734a;

        /* JADX INFO: renamed from: b */
        private String f33735b;

        /* JADX INFO: renamed from: c */
        private String f33736c;

        /* JADX INFO: renamed from: d */
        private AbstractC7784f f33737d;

        /* JADX INFO: renamed from: e */
        private AbstractC7782d.b f33738e;

        b() {
        }

        @Override // p459x5.AbstractC7782d.a
        /* JADX INFO: renamed from: a */
        public AbstractC7782d mo36098a() {
            return new C7779a(this.f33734a, this.f33735b, this.f33736c, this.f33737d, this.f33738e);
        }

        @Override // p459x5.AbstractC7782d.a
        /* JADX INFO: renamed from: b */
        public AbstractC7782d.a mo36099b(AbstractC7784f abstractC7784f) {
            this.f33737d = abstractC7784f;
            return this;
        }

        @Override // p459x5.AbstractC7782d.a
        /* JADX INFO: renamed from: c */
        public AbstractC7782d.a mo36100c(String str) {
            this.f33735b = str;
            return this;
        }

        @Override // p459x5.AbstractC7782d.a
        /* JADX INFO: renamed from: d */
        public AbstractC7782d.a mo36101d(String str) {
            this.f33736c = str;
            return this;
        }

        @Override // p459x5.AbstractC7782d.a
        /* JADX INFO: renamed from: e */
        public AbstractC7782d.a mo36102e(AbstractC7782d.b bVar) {
            this.f33738e = bVar;
            return this;
        }

        @Override // p459x5.AbstractC7782d.a
        /* JADX INFO: renamed from: f */
        public AbstractC7782d.a mo36103f(String str) {
            this.f33734a = str;
            return this;
        }
    }

    @Override // p459x5.AbstractC7782d
    /* JADX INFO: renamed from: b */
    public AbstractC7784f mo36093b() {
        return this.f33732d;
    }

    @Override // p459x5.AbstractC7782d
    /* JADX INFO: renamed from: c */
    public String mo36094c() {
        return this.f33730b;
    }

    @Override // p459x5.AbstractC7782d
    /* JADX INFO: renamed from: d */
    public String mo36095d() {
        return this.f33731c;
    }

    @Override // p459x5.AbstractC7782d
    /* JADX INFO: renamed from: e */
    public AbstractC7782d.b mo36096e() {
        return this.f33733e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7782d) {
            AbstractC7782d abstractC7782d = (AbstractC7782d) obj;
            String str = this.f33729a;
            if (str != null ? str.equals(abstractC7782d.mo36097f()) : abstractC7782d.mo36097f() == null) {
                String str2 = this.f33730b;
                if (str2 != null ? str2.equals(abstractC7782d.mo36094c()) : abstractC7782d.mo36094c() == null) {
                    String str3 = this.f33731c;
                    if (str3 != null ? str3.equals(abstractC7782d.mo36095d()) : abstractC7782d.mo36095d() == null) {
                        AbstractC7784f abstractC7784f = this.f33732d;
                        if (abstractC7784f != null ? abstractC7784f.equals(abstractC7782d.mo36093b()) : abstractC7782d.mo36093b() == null) {
                            AbstractC7782d.b bVar = this.f33733e;
                            if (bVar != null ? bVar.equals(abstractC7782d.mo36096e()) : abstractC7782d.mo36096e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p459x5.AbstractC7782d
    /* JADX INFO: renamed from: f */
    public String mo36097f() {
        return this.f33729a;
    }

    public int hashCode() {
        String str = this.f33729a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f33730b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f33731c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        AbstractC7784f abstractC7784f = this.f33732d;
        int iHashCode4 = (iHashCode3 ^ (abstractC7784f == null ? 0 : abstractC7784f.hashCode())) * 1000003;
        AbstractC7782d.b bVar = this.f33733e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f33729a + ", fid=" + this.f33730b + ", refreshToken=" + this.f33731c + ", authToken=" + this.f33732d + ", responseCode=" + this.f33733e + "}";
    }

    private C7779a(String str, String str2, String str3, AbstractC7784f abstractC7784f, AbstractC7782d.b bVar) {
        this.f33729a = str;
        this.f33730b = str2;
        this.f33731c = str3;
        this.f33732d = abstractC7784f;
        this.f33733e = bVar;
    }
}
