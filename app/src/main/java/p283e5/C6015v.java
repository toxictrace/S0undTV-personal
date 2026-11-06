package p283e5;

/* JADX INFO: renamed from: e5.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6015v extends AbstractC5992F.e.d.AbstractC8129d {

    /* JADX INFO: renamed from: a */
    private final String f27056a;

    /* JADX INFO: renamed from: e5.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.AbstractC8129d.a {

        /* JADX INFO: renamed from: a */
        private String f27057a;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8129d.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.AbstractC8129d mo30334a() {
            String str = this.f27057a;
            if (str != null) {
                return new C6015v(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // p283e5.AbstractC5992F.e.d.AbstractC8129d.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.AbstractC8129d.a mo30335b(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f27057a = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.AbstractC8129d
    /* JADX INFO: renamed from: b */
    public String mo30333b() {
        return this.f27056a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.AbstractC8129d) {
            return this.f27056a.equals(((AbstractC5992F.e.d.AbstractC8129d) obj).mo30333b());
        }
        return false;
    }

    public int hashCode() {
        return this.f27056a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f27056a + "}";
    }

    private C6015v(String str) {
        this.f27056a = str;
    }
}
