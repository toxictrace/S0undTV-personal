package p450w5;

/* JADX INFO: renamed from: w5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7727a extends AbstractC7730d {

    /* JADX INFO: renamed from: b */
    private final String f33280b;

    /* JADX INFO: renamed from: c */
    private final C7729c.a f33281c;

    /* JADX INFO: renamed from: d */
    private final String f33282d;

    /* JADX INFO: renamed from: e */
    private final String f33283e;

    /* JADX INFO: renamed from: f */
    private final long f33284f;

    /* JADX INFO: renamed from: g */
    private final long f33285g;

    /* JADX INFO: renamed from: h */
    private final String f33286h;

    /* JADX INFO: renamed from: w5.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC7730d.a {

        /* JADX INFO: renamed from: a */
        private String f33287a;

        /* JADX INFO: renamed from: b */
        private C7729c.a f33288b;

        /* JADX INFO: renamed from: c */
        private String f33289c;

        /* JADX INFO: renamed from: d */
        private String f33290d;

        /* JADX INFO: renamed from: e */
        private Long f33291e;

        /* JADX INFO: renamed from: f */
        private Long f33292f;

        /* JADX INFO: renamed from: g */
        private String f33293g;

        @Override // p450w5.AbstractC7730d.a
        /* JADX INFO: renamed from: a */
        public AbstractC7730d mo35585a() {
            String str = "";
            if (this.f33288b == null) {
                str = " registrationStatus";
            }
            if (this.f33291e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f33292f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new C7727a(this.f33287a, this.f33288b, this.f33289c, this.f33290d, this.f33291e.longValue(), this.f33292f.longValue(), this.f33293g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p450w5.AbstractC7730d.a
        /* JADX INFO: renamed from: b */
        public AbstractC7730d.a mo35586b(String str) {
            this.f33289c = str;
            return this;
        }

        @Override // p450w5.AbstractC7730d.a
        /* JADX INFO: renamed from: c */
        public AbstractC7730d.a mo35587c(long j8) {
            this.f33291e = Long.valueOf(j8);
            return this;
        }

        @Override // p450w5.AbstractC7730d.a
        /* JADX INFO: renamed from: d */
        public AbstractC7730d.a mo35588d(String str) {
            this.f33287a = str;
            return this;
        }

        @Override // p450w5.AbstractC7730d.a
        /* JADX INFO: renamed from: e */
        public AbstractC7730d.a mo35589e(String str) {
            this.f33293g = str;
            return this;
        }

        @Override // p450w5.AbstractC7730d.a
        /* JADX INFO: renamed from: f */
        public AbstractC7730d.a mo35590f(String str) {
            this.f33290d = str;
            return this;
        }

        @Override // p450w5.AbstractC7730d.a
        /* JADX INFO: renamed from: g */
        public AbstractC7730d.a mo35591g(C7729c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f33288b = aVar;
            return this;
        }

        @Override // p450w5.AbstractC7730d.a
        /* JADX INFO: renamed from: h */
        public AbstractC7730d.a mo35592h(long j8) {
            this.f33292f = Long.valueOf(j8);
            return this;
        }

        b() {
        }

        private b(AbstractC7730d abstractC7730d) {
            this.f33287a = abstractC7730d.mo35579d();
            this.f33288b = abstractC7730d.mo35582g();
            this.f33289c = abstractC7730d.mo35577b();
            this.f33290d = abstractC7730d.mo35581f();
            this.f33291e = Long.valueOf(abstractC7730d.mo35578c());
            this.f33292f = Long.valueOf(abstractC7730d.mo35583h());
            this.f33293g = abstractC7730d.mo35580e();
        }
    }

    @Override // p450w5.AbstractC7730d
    /* JADX INFO: renamed from: b */
    public String mo35577b() {
        return this.f33282d;
    }

    @Override // p450w5.AbstractC7730d
    /* JADX INFO: renamed from: c */
    public long mo35578c() {
        return this.f33284f;
    }

    @Override // p450w5.AbstractC7730d
    /* JADX INFO: renamed from: d */
    public String mo35579d() {
        return this.f33280b;
    }

    @Override // p450w5.AbstractC7730d
    /* JADX INFO: renamed from: e */
    public String mo35580e() {
        return this.f33286h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7730d) {
            AbstractC7730d abstractC7730d = (AbstractC7730d) obj;
            String str4 = this.f33280b;
            if (str4 != null ? str4.equals(abstractC7730d.mo35579d()) : abstractC7730d.mo35579d() == null) {
                if (this.f33281c.equals(abstractC7730d.mo35582g()) && ((str = this.f33282d) != null ? str.equals(abstractC7730d.mo35577b()) : abstractC7730d.mo35577b() == null) && ((str2 = this.f33283e) != null ? str2.equals(abstractC7730d.mo35581f()) : abstractC7730d.mo35581f() == null) && this.f33284f == abstractC7730d.mo35578c() && this.f33285g == abstractC7730d.mo35583h() && ((str3 = this.f33286h) != null ? str3.equals(abstractC7730d.mo35580e()) : abstractC7730d.mo35580e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p450w5.AbstractC7730d
    /* JADX INFO: renamed from: f */
    public String mo35581f() {
        return this.f33283e;
    }

    @Override // p450w5.AbstractC7730d
    /* JADX INFO: renamed from: g */
    public C7729c.a mo35582g() {
        return this.f33281c;
    }

    @Override // p450w5.AbstractC7730d
    /* JADX INFO: renamed from: h */
    public long mo35583h() {
        return this.f33285g;
    }

    public int hashCode() {
        String str = this.f33280b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f33281c.hashCode()) * 1000003;
        String str2 = this.f33282d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f33283e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j8 = this.f33284f;
        int i8 = (iHashCode3 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        long j9 = this.f33285g;
        int i9 = (i8 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        String str4 = this.f33286h;
        return i9 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p450w5.AbstractC7730d
    /* JADX INFO: renamed from: n */
    public AbstractC7730d.a mo35584n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f33280b + ", registrationStatus=" + this.f33281c + ", authToken=" + this.f33282d + ", refreshToken=" + this.f33283e + ", expiresInSecs=" + this.f33284f + ", tokenCreationEpochInSecs=" + this.f33285g + ", fisError=" + this.f33286h + "}";
    }

    private C7727a(String str, C7729c.a aVar, String str2, String str3, long j8, long j9, String str4) {
        this.f33280b = str;
        this.f33281c = aVar;
        this.f33282d = str2;
        this.f33283e = str3;
        this.f33284f = j8;
        this.f33285g = j9;
        this.f33286h = str4;
    }
}
