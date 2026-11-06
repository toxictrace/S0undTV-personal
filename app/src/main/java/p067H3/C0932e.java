package p067H3;

/* JADX INFO: renamed from: H3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0932e extends AbstractC0942o {

    /* JADX INFO: renamed from: a */
    private final AbstractC0942o.b f3674a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0928a f3675b;

    /* JADX INFO: renamed from: H3.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0942o.a {

        /* JADX INFO: renamed from: a */
        private AbstractC0942o.b f3676a;

        /* JADX INFO: renamed from: b */
        private AbstractC0928a f3677b;

        b() {
        }

        @Override // p067H3.AbstractC0942o.a
        /* JADX INFO: renamed from: a */
        public AbstractC0942o mo4087a() {
            return new C0932e(this.f3676a, this.f3677b);
        }

        @Override // p067H3.AbstractC0942o.a
        /* JADX INFO: renamed from: b */
        public AbstractC0942o.a mo4088b(AbstractC0928a abstractC0928a) {
            this.f3677b = abstractC0928a;
            return this;
        }

        @Override // p067H3.AbstractC0942o.a
        /* JADX INFO: renamed from: c */
        public AbstractC0942o.a mo4089c(AbstractC0942o.b bVar) {
            this.f3676a = bVar;
            return this;
        }
    }

    @Override // p067H3.AbstractC0942o
    /* JADX INFO: renamed from: b */
    public AbstractC0928a mo4085b() {
        return this.f3675b;
    }

    @Override // p067H3.AbstractC0942o
    /* JADX INFO: renamed from: c */
    public AbstractC0942o.b mo4086c() {
        return this.f3674a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0942o) {
            AbstractC0942o abstractC0942o = (AbstractC0942o) obj;
            AbstractC0942o.b bVar = this.f3674a;
            if (bVar != null ? bVar.equals(abstractC0942o.mo4086c()) : abstractC0942o.mo4086c() == null) {
                AbstractC0928a abstractC0928a = this.f3675b;
                if (abstractC0928a != null ? abstractC0928a.equals(abstractC0942o.mo4085b()) : abstractC0942o.mo4085b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC0942o.b bVar = this.f3674a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC0928a abstractC0928a = this.f3675b;
        return iHashCode ^ (abstractC0928a != null ? abstractC0928a.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f3674a + ", androidClientInfo=" + this.f3675b + "}";
    }

    private C0932e(AbstractC0942o.b bVar, AbstractC0928a abstractC0928a) {
        this.f3674a = bVar;
        this.f3675b = abstractC0928a;
    }
}
