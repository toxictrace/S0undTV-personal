package p042E5;

/* JADX INFO: renamed from: E5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0410b extends AbstractC0412d {

    /* JADX INFO: renamed from: b */
    private final String f1719b;

    /* JADX INFO: renamed from: c */
    private final String f1720c;

    /* JADX INFO: renamed from: d */
    private final String f1721d;

    /* JADX INFO: renamed from: e */
    private final String f1722e;

    /* JADX INFO: renamed from: f */
    private final long f1723f;

    /* JADX INFO: renamed from: E5.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0412d.a {

        /* JADX INFO: renamed from: a */
        private String f1724a;

        /* JADX INFO: renamed from: b */
        private String f1725b;

        /* JADX INFO: renamed from: c */
        private String f1726c;

        /* JADX INFO: renamed from: d */
        private String f1727d;

        /* JADX INFO: renamed from: e */
        private long f1728e;

        /* JADX INFO: renamed from: f */
        private byte f1729f;

        b() {
        }

        @Override // p042E5.AbstractC0412d.a
        /* JADX INFO: renamed from: a */
        public AbstractC0412d mo1893a() {
            if (this.f1729f == 1 && this.f1724a != null && this.f1725b != null && this.f1726c != null && this.f1727d != null) {
                return new C0410b(this.f1724a, this.f1725b, this.f1726c, this.f1727d, this.f1728e);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f1724a == null) {
                sb.append(" rolloutId");
            }
            if (this.f1725b == null) {
                sb.append(" variantId");
            }
            if (this.f1726c == null) {
                sb.append(" parameterKey");
            }
            if (this.f1727d == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f1729f) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p042E5.AbstractC0412d.a
        /* JADX INFO: renamed from: b */
        public AbstractC0412d.a mo1894b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f1726c = str;
            return this;
        }

        @Override // p042E5.AbstractC0412d.a
        /* JADX INFO: renamed from: c */
        public AbstractC0412d.a mo1895c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f1727d = str;
            return this;
        }

        @Override // p042E5.AbstractC0412d.a
        /* JADX INFO: renamed from: d */
        public AbstractC0412d.a mo1896d(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f1724a = str;
            return this;
        }

        @Override // p042E5.AbstractC0412d.a
        /* JADX INFO: renamed from: e */
        public AbstractC0412d.a mo1897e(long j8) {
            this.f1728e = j8;
            this.f1729f = (byte) (this.f1729f | 1);
            return this;
        }

        @Override // p042E5.AbstractC0412d.a
        /* JADX INFO: renamed from: f */
        public AbstractC0412d.a mo1898f(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f1725b = str;
            return this;
        }
    }

    @Override // p042E5.AbstractC0412d
    /* JADX INFO: renamed from: b */
    public String mo1888b() {
        return this.f1721d;
    }

    @Override // p042E5.AbstractC0412d
    /* JADX INFO: renamed from: c */
    public String mo1889c() {
        return this.f1722e;
    }

    @Override // p042E5.AbstractC0412d
    /* JADX INFO: renamed from: d */
    public String mo1890d() {
        return this.f1719b;
    }

    @Override // p042E5.AbstractC0412d
    /* JADX INFO: renamed from: e */
    public long mo1891e() {
        return this.f1723f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0412d) {
            AbstractC0412d abstractC0412d = (AbstractC0412d) obj;
            if (this.f1719b.equals(abstractC0412d.mo1890d()) && this.f1720c.equals(abstractC0412d.mo1892f()) && this.f1721d.equals(abstractC0412d.mo1888b()) && this.f1722e.equals(abstractC0412d.mo1889c()) && this.f1723f == abstractC0412d.mo1891e()) {
                return true;
            }
        }
        return false;
    }

    @Override // p042E5.AbstractC0412d
    /* JADX INFO: renamed from: f */
    public String mo1892f() {
        return this.f1720c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f1719b.hashCode() ^ 1000003) * 1000003) ^ this.f1720c.hashCode()) * 1000003) ^ this.f1721d.hashCode()) * 1000003) ^ this.f1722e.hashCode()) * 1000003;
        long j8 = this.f1723f;
        return iHashCode ^ ((int) (j8 ^ (j8 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f1719b + ", variantId=" + this.f1720c + ", parameterKey=" + this.f1721d + ", parameterValue=" + this.f1722e + ", templateVersion=" + this.f1723f + "}";
    }

    private C0410b(String str, String str2, String str3, String str4, long j8) {
        this.f1719b = str;
        this.f1720c = str2;
        this.f1721d = str3;
        this.f1722e = str4;
        this.f1723f = j8;
    }
}
