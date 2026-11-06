package p058G3;

/* JADX INFO: renamed from: G3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0701a extends AbstractC0703c {

    /* JADX INFO: renamed from: a */
    private final Integer f2995a;

    /* JADX INFO: renamed from: b */
    private final Object f2996b;

    /* JADX INFO: renamed from: c */
    private final EnumC0705e f2997c;

    C0701a(Integer num, Object obj, EnumC0705e enumC0705e, AbstractC0706f abstractC0706f, AbstractC0704d abstractC0704d) {
        this.f2995a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f2996b = obj;
        if (enumC0705e == null) {
            throw new NullPointerException("Null priority");
        }
        this.f2997c = enumC0705e;
    }

    @Override // p058G3.AbstractC0703c
    /* JADX INFO: renamed from: a */
    public Integer mo3165a() {
        return this.f2995a;
    }

    @Override // p058G3.AbstractC0703c
    /* JADX INFO: renamed from: b */
    public AbstractC0704d mo3166b() {
        return null;
    }

    @Override // p058G3.AbstractC0703c
    /* JADX INFO: renamed from: c */
    public Object mo3167c() {
        return this.f2996b;
    }

    @Override // p058G3.AbstractC0703c
    /* JADX INFO: renamed from: d */
    public EnumC0705e mo3168d() {
        return this.f2997c;
    }

    @Override // p058G3.AbstractC0703c
    /* JADX INFO: renamed from: e */
    public AbstractC0706f mo3169e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0703c) {
            AbstractC0703c abstractC0703c = (AbstractC0703c) obj;
            Integer num = this.f2995a;
            if (num != null ? num.equals(abstractC0703c.mo3165a()) : abstractC0703c.mo3165a() == null) {
                if (this.f2996b.equals(abstractC0703c.mo3167c()) && this.f2997c.equals(abstractC0703c.mo3168d())) {
                    abstractC0703c.mo3169e();
                    abstractC0703c.mo3166b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f2995a;
        return ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f2996b.hashCode()) * 1000003) ^ this.f2997c.hashCode()) * (-721379959);
    }

    public String toString() {
        return "Event{code=" + this.f2995a + ", payload=" + this.f2996b + ", priority=" + this.f2997c + ", productData=" + ((Object) null) + ", eventContext=" + ((Object) null) + "}";
    }
}
