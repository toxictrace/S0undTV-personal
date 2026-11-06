package p283e5;

/* JADX INFO: renamed from: e5.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6017x extends AbstractC5992F.e.d.AbstractC8130e.b {

    /* JADX INFO: renamed from: a */
    private final String f27067a;

    /* JADX INFO: renamed from: b */
    private final String f27068b;

    /* JADX INFO: renamed from: e5.x$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.AbstractC8130e.b.a {

        /* JADX INFO: renamed from: a */
        private String f27069a;

        /* JADX INFO: renamed from: b */
        private String f27070b;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.b.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.AbstractC8130e.b mo30349a() {
            String str;
            String str2 = this.f27069a;
            if (str2 != null && (str = this.f27070b) != null) {
                return new C6017x(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f27069a == null) {
                sb.append(" rolloutId");
            }
            if (this.f27070b == null) {
                sb.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.b.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.AbstractC8130e.b.a mo30350b(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f27069a = str;
            return this;
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.b.a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.e.d.AbstractC8130e.b.a mo30351c(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f27070b = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.b
    /* JADX INFO: renamed from: b */
    public String mo30347b() {
        return this.f27067a;
    }

    @Override // p283e5.AbstractC5992F.e.d.AbstractC8130e.b
    /* JADX INFO: renamed from: c */
    public String mo30348c() {
        return this.f27068b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.AbstractC8130e.b) {
            AbstractC5992F.e.d.AbstractC8130e.b bVar = (AbstractC5992F.e.d.AbstractC8130e.b) obj;
            if (this.f27067a.equals(bVar.mo30347b()) && this.f27068b.equals(bVar.mo30348c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f27067a.hashCode() ^ 1000003) * 1000003) ^ this.f27068b.hashCode();
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.f27067a + ", variantId=" + this.f27068b + "}";
    }

    private C6017x(String str, String str2) {
        this.f27067a = str;
        this.f27068b = str2;
    }
}
