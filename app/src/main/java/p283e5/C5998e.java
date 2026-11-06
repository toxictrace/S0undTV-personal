package p283e5;

/* JADX INFO: renamed from: e5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5998e extends AbstractC5992F.c {

    /* JADX INFO: renamed from: a */
    private final String f26883a;

    /* JADX INFO: renamed from: b */
    private final String f26884b;

    /* JADX INFO: renamed from: e5.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.c.a {

        /* JADX INFO: renamed from: a */
        private String f26885a;

        /* JADX INFO: renamed from: b */
        private String f26886b;

        b() {
        }

        @Override // p283e5.AbstractC5992F.c.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.c mo30130a() {
            String str;
            String str2 = this.f26885a;
            if (str2 != null && (str = this.f26886b) != null) {
                return new C5998e(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26885a == null) {
                sb.append(" key");
            }
            if (this.f26886b == null) {
                sb.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.c.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.c.a mo30131b(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f26885a = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.c.a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.c.a mo30132c(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f26886b = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.c
    /* JADX INFO: renamed from: b */
    public String mo30128b() {
        return this.f26883a;
    }

    @Override // p283e5.AbstractC5992F.c
    /* JADX INFO: renamed from: c */
    public String mo30129c() {
        return this.f26884b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.c) {
            AbstractC5992F.c cVar = (AbstractC5992F.c) obj;
            if (this.f26883a.equals(cVar.mo30128b()) && this.f26884b.equals(cVar.mo30129c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f26883a.hashCode() ^ 1000003) * 1000003) ^ this.f26884b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f26883a + ", value=" + this.f26884b + "}";
    }

    private C5998e(String str, String str2) {
        this.f26883a = str;
        this.f26884b = str2;
    }
}
