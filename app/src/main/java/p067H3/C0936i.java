package p067H3;

/* JADX INFO: renamed from: H3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0936i extends AbstractC0946s {

    /* JADX INFO: renamed from: a */
    private final AbstractC0945r f3688a;

    /* JADX INFO: renamed from: H3.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0946s.a {

        /* JADX INFO: renamed from: a */
        private AbstractC0945r f3689a;

        b() {
        }

        @Override // p067H3.AbstractC0946s.a
        /* JADX INFO: renamed from: a */
        public AbstractC0946s mo4104a() {
            return new C0936i(this.f3689a);
        }

        @Override // p067H3.AbstractC0946s.a
        /* JADX INFO: renamed from: b */
        public AbstractC0946s.a mo4105b(AbstractC0945r abstractC0945r) {
            this.f3689a = abstractC0945r;
            return this;
        }
    }

    @Override // p067H3.AbstractC0946s
    /* JADX INFO: renamed from: b */
    public AbstractC0945r mo4103b() {
        return this.f3688a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0946s)) {
            return false;
        }
        AbstractC0945r abstractC0945r = this.f3688a;
        AbstractC0945r abstractC0945rMo4103b = ((AbstractC0946s) obj).mo4103b();
        if (abstractC0945r == null) {
            return abstractC0945rMo4103b == null;
        }
        return abstractC0945r.equals(abstractC0945rMo4103b);
    }

    public int hashCode() {
        AbstractC0945r abstractC0945r = this.f3688a;
        return (abstractC0945r == null ? 0 : abstractC0945r.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f3688a + "}";
    }

    private C0936i(AbstractC0945r abstractC0945r) {
        this.f3688a = abstractC0945r;
    }
}
