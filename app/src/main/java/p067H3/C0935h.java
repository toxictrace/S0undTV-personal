package p067H3;

/* JADX INFO: renamed from: H3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0935h extends AbstractC0945r {

    /* JADX INFO: renamed from: a */
    private final Integer f3686a;

    /* JADX INFO: renamed from: H3.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0945r.a {

        /* JADX INFO: renamed from: a */
        private Integer f3687a;

        b() {
        }

        @Override // p067H3.AbstractC0945r.a
        /* JADX INFO: renamed from: a */
        public AbstractC0945r mo4101a() {
            return new C0935h(this.f3687a);
        }

        @Override // p067H3.AbstractC0945r.a
        /* JADX INFO: renamed from: b */
        public AbstractC0945r.a mo4102b(Integer num) {
            this.f3687a = num;
            return this;
        }
    }

    @Override // p067H3.AbstractC0945r
    /* JADX INFO: renamed from: b */
    public Integer mo4100b() {
        return this.f3686a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0945r)) {
            return false;
        }
        Integer num = this.f3686a;
        Integer numMo4100b = ((AbstractC0945r) obj).mo4100b();
        if (num == null) {
            return numMo4100b == null;
        }
        return num.equals(numMo4100b);
    }

    public int hashCode() {
        Integer num = this.f3686a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f3686a + "}";
    }

    private C0935h(Integer num) {
        this.f3686a = num;
    }
}
