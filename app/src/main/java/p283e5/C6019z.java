package p283e5;

/* JADX INFO: renamed from: e5.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6019z extends AbstractC5992F.e.AbstractC8131e {

    /* JADX INFO: renamed from: a */
    private final int f27073a;

    /* JADX INFO: renamed from: b */
    private final String f27074b;

    /* JADX INFO: renamed from: c */
    private final String f27075c;

    /* JADX INFO: renamed from: d */
    private final boolean f27076d;

    /* JADX INFO: renamed from: e5.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.AbstractC8131e.a {

        /* JADX INFO: renamed from: a */
        private int f27077a;

        /* JADX INFO: renamed from: b */
        private String f27078b;

        /* JADX INFO: renamed from: c */
        private String f27079c;

        /* JADX INFO: renamed from: d */
        private boolean f27080d;

        /* JADX INFO: renamed from: e */
        private byte f27081e;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.AbstractC8131e.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.AbstractC8131e mo30361a() {
            String str;
            String str2;
            if (this.f27081e == 3 && (str = this.f27078b) != null && (str2 = this.f27079c) != null) {
                return new C6019z(this.f27077a, str, str2, this.f27080d);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f27081e & 1) == 0) {
                sb.append(" platform");
            }
            if (this.f27078b == null) {
                sb.append(" version");
            }
            if (this.f27079c == null) {
                sb.append(" buildVersion");
            }
            if ((this.f27081e & 2) == 0) {
                sb.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.AbstractC8131e.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.AbstractC8131e.a mo30362b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f27079c = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.AbstractC8131e.a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.AbstractC8131e.a mo30363c(boolean z8) {
            this.f27080d = z8;
            this.f27081e = (byte) (this.f27081e | 2);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.AbstractC8131e.a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.e.AbstractC8131e.a mo30364d(int i8) {
            this.f27077a = i8;
            this.f27081e = (byte) (this.f27081e | 1);
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.AbstractC8131e.a
        /* JADX INFO: renamed from: e */
        public AbstractC5992F.e.AbstractC8131e.a mo30365e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f27078b = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.AbstractC8131e
    /* JADX INFO: renamed from: b */
    public String mo30357b() {
        return this.f27075c;
    }

    @Override // p283e5.AbstractC5992F.e.AbstractC8131e
    /* JADX INFO: renamed from: c */
    public int mo30358c() {
        return this.f27073a;
    }

    @Override // p283e5.AbstractC5992F.e.AbstractC8131e
    /* JADX INFO: renamed from: d */
    public String mo30359d() {
        return this.f27074b;
    }

    @Override // p283e5.AbstractC5992F.e.AbstractC8131e
    /* JADX INFO: renamed from: e */
    public boolean mo30360e() {
        return this.f27076d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.AbstractC8131e) {
            AbstractC5992F.e.AbstractC8131e abstractC8131e = (AbstractC5992F.e.AbstractC8131e) obj;
            if (this.f27073a == abstractC8131e.mo30358c() && this.f27074b.equals(abstractC8131e.mo30359d()) && this.f27075c.equals(abstractC8131e.mo30357b()) && this.f27076d == abstractC8131e.mo30360e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f27073a ^ 1000003) * 1000003) ^ this.f27074b.hashCode()) * 1000003) ^ this.f27075c.hashCode()) * 1000003) ^ (this.f27076d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f27073a + ", version=" + this.f27074b + ", buildVersion=" + this.f27075c + ", jailbroken=" + this.f27076d + "}";
    }

    private C6019z(int i8, String str, String str2, boolean z8) {
        this.f27073a = i8;
        this.f27074b = str;
        this.f27075c = str2;
        this.f27076d = z8;
    }
}
