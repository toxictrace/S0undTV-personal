package p086J4;

/* JADX INFO: renamed from: J4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1301a extends AbstractC1312l {

    /* JADX INFO: renamed from: n */
    static final C1301a f5154n = new C1301a();

    private C1301a() {
    }

    /* JADX INFO: renamed from: e */
    static AbstractC1312l m5584e() {
        return f5154n;
    }

    @Override // p086J4.AbstractC1312l
    /* JADX INFO: renamed from: b */
    public Object mo5585b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // p086J4.AbstractC1312l
    /* JADX INFO: renamed from: c */
    public boolean mo5586c() {
        return false;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
