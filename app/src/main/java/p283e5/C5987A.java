package p283e5;

/* JADX INFO: renamed from: e5.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5987A extends AbstractC5992F.e.f {

    /* JADX INFO: renamed from: a */
    private final String f26662a;

    /* JADX INFO: renamed from: e5.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.f.a {

        /* JADX INFO: renamed from: a */
        private String f26663a;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.f.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.f mo30041a() {
            String str = this.f26663a;
            if (str != null) {
                return new C5987A(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // p283e5.AbstractC5992F.e.f.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.f.a mo30042b(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f26663a = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.f
    /* JADX INFO: renamed from: b */
    public String mo30040b() {
        return this.f26662a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.f) {
            return this.f26662a.equals(((AbstractC5992F.e.f) obj).mo30040b());
        }
        return false;
    }

    public int hashCode() {
        return this.f26662a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f26662a + "}";
    }

    private C5987A(String str) {
        this.f26662a = str;
    }
}
