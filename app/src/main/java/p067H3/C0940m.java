package p067H3;

/* JADX INFO: renamed from: H3.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0940m extends AbstractC0950w {

    /* JADX INFO: renamed from: a */
    private final AbstractC0950w.c f3723a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0950w.b f3724b;

    /* JADX INFO: renamed from: H3.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0950w.a {

        /* JADX INFO: renamed from: a */
        private AbstractC0950w.c f3725a;

        /* JADX INFO: renamed from: b */
        private AbstractC0950w.b f3726b;

        b() {
        }

        @Override // p067H3.AbstractC0950w.a
        /* JADX INFO: renamed from: a */
        public AbstractC0950w mo4143a() {
            return new C0940m(this.f3725a, this.f3726b);
        }

        @Override // p067H3.AbstractC0950w.a
        /* JADX INFO: renamed from: b */
        public AbstractC0950w.a mo4144b(AbstractC0950w.b bVar) {
            this.f3726b = bVar;
            return this;
        }

        @Override // p067H3.AbstractC0950w.a
        /* JADX INFO: renamed from: c */
        public AbstractC0950w.a mo4145c(AbstractC0950w.c cVar) {
            this.f3725a = cVar;
            return this;
        }
    }

    @Override // p067H3.AbstractC0950w
    /* JADX INFO: renamed from: b */
    public AbstractC0950w.b mo4141b() {
        return this.f3724b;
    }

    @Override // p067H3.AbstractC0950w
    /* JADX INFO: renamed from: c */
    public AbstractC0950w.c mo4142c() {
        return this.f3723a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0950w) {
            AbstractC0950w abstractC0950w = (AbstractC0950w) obj;
            AbstractC0950w.c cVar = this.f3723a;
            if (cVar != null ? cVar.equals(abstractC0950w.mo4142c()) : abstractC0950w.mo4142c() == null) {
                AbstractC0950w.b bVar = this.f3724b;
                if (bVar != null ? bVar.equals(abstractC0950w.mo4141b()) : abstractC0950w.mo4141b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC0950w.c cVar = this.f3723a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC0950w.b bVar = this.f3724b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f3723a + ", mobileSubtype=" + this.f3724b + "}";
    }

    private C0940m(AbstractC0950w.c cVar, AbstractC0950w.b bVar) {
        this.f3723a = cVar;
        this.f3724b = bVar;
    }
}
