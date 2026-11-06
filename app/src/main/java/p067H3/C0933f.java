package p067H3;

/* JADX INFO: renamed from: H3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0933f extends AbstractC0943p {

    /* JADX INFO: renamed from: a */
    private final AbstractC0946s f3678a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0943p.b f3679b;

    /* JADX INFO: renamed from: H3.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0943p.a {

        /* JADX INFO: renamed from: a */
        private AbstractC0946s f3680a;

        /* JADX INFO: renamed from: b */
        private AbstractC0943p.b f3681b;

        b() {
        }

        @Override // p067H3.AbstractC0943p.a
        /* JADX INFO: renamed from: a */
        public AbstractC0943p mo4092a() {
            return new C0933f(this.f3680a, this.f3681b);
        }

        @Override // p067H3.AbstractC0943p.a
        /* JADX INFO: renamed from: b */
        public AbstractC0943p.a mo4093b(AbstractC0946s abstractC0946s) {
            this.f3680a = abstractC0946s;
            return this;
        }

        @Override // p067H3.AbstractC0943p.a
        /* JADX INFO: renamed from: c */
        public AbstractC0943p.a mo4094c(AbstractC0943p.b bVar) {
            this.f3681b = bVar;
            return this;
        }
    }

    @Override // p067H3.AbstractC0943p
    /* JADX INFO: renamed from: b */
    public AbstractC0946s mo4090b() {
        return this.f3678a;
    }

    @Override // p067H3.AbstractC0943p
    /* JADX INFO: renamed from: c */
    public AbstractC0943p.b mo4091c() {
        return this.f3679b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0943p) {
            AbstractC0943p abstractC0943p = (AbstractC0943p) obj;
            AbstractC0946s abstractC0946s = this.f3678a;
            if (abstractC0946s != null ? abstractC0946s.equals(abstractC0943p.mo4090b()) : abstractC0943p.mo4090b() == null) {
                AbstractC0943p.b bVar = this.f3679b;
                if (bVar != null ? bVar.equals(abstractC0943p.mo4091c()) : abstractC0943p.mo4091c() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC0946s abstractC0946s = this.f3678a;
        int iHashCode = ((abstractC0946s == null ? 0 : abstractC0946s.hashCode()) ^ 1000003) * 1000003;
        AbstractC0943p.b bVar = this.f3679b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f3678a + ", productIdOrigin=" + this.f3679b + "}";
    }

    private C0933f(AbstractC0946s abstractC0946s, AbstractC0943p.b bVar) {
        this.f3678a = abstractC0946s;
        this.f3679b = bVar;
    }
}
