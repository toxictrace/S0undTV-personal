package p283e5;

/* JADX INFO: renamed from: e5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5997d extends AbstractC5992F.a.AbstractC8114a {

    /* JADX INFO: renamed from: a */
    private final String f26877a;

    /* JADX INFO: renamed from: b */
    private final String f26878b;

    /* JADX INFO: renamed from: c */
    private final String f26879c;

    /* JADX INFO: renamed from: e5.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.a.AbstractC8114a.AbstractC8115a {

        /* JADX INFO: renamed from: a */
        private String f26880a;

        /* JADX INFO: renamed from: b */
        private String f26881b;

        /* JADX INFO: renamed from: c */
        private String f26882c;

        b() {
        }

        @Override // p283e5.AbstractC5992F.a.AbstractC8114a.AbstractC8115a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.a.AbstractC8114a mo30100a() {
            String str;
            String str2;
            String str3 = this.f26880a;
            if (str3 != null && (str = this.f26881b) != null && (str2 = this.f26882c) != null) {
                return new C5997d(str3, str, str2);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26880a == null) {
                sb.append(" arch");
            }
            if (this.f26881b == null) {
                sb.append(" libraryName");
            }
            if (this.f26882c == null) {
                sb.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.a.AbstractC8114a.AbstractC8115a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.a.AbstractC8114a.AbstractC8115a mo30101b(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.f26880a = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.AbstractC8114a.AbstractC8115a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.a.AbstractC8114a.AbstractC8115a mo30102c(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.f26882c = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.a.AbstractC8114a.AbstractC8115a
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.a.AbstractC8114a.AbstractC8115a mo30103d(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.f26881b = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.a.AbstractC8114a
    /* JADX INFO: renamed from: b */
    public String mo30097b() {
        return this.f26877a;
    }

    @Override // p283e5.AbstractC5992F.a.AbstractC8114a
    /* JADX INFO: renamed from: c */
    public String mo30098c() {
        return this.f26879c;
    }

    @Override // p283e5.AbstractC5992F.a.AbstractC8114a
    /* JADX INFO: renamed from: d */
    public String mo30099d() {
        return this.f26878b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.a.AbstractC8114a) {
            AbstractC5992F.a.AbstractC8114a abstractC8114a = (AbstractC5992F.a.AbstractC8114a) obj;
            if (this.f26877a.equals(abstractC8114a.mo30097b()) && this.f26878b.equals(abstractC8114a.mo30099d()) && this.f26879c.equals(abstractC8114a.mo30098c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f26877a.hashCode() ^ 1000003) * 1000003) ^ this.f26878b.hashCode()) * 1000003) ^ this.f26879c.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.f26877a + ", libraryName=" + this.f26878b + ", buildId=" + this.f26879c + "}";
    }

    private C5997d(String str, String str2, String str3) {
        this.f26877a = str;
        this.f26878b = str2;
        this.f26879c = str3;
    }
}
