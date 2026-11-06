package p086J4;

/* JADX INFO: renamed from: J4.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1318r extends AbstractC1312l {

    /* JADX INFO: renamed from: n */
    private final Object f5193n;

    C1318r(Object obj) {
        this.f5193n = obj;
    }

    @Override // p086J4.AbstractC1312l
    /* JADX INFO: renamed from: b */
    public Object mo5585b() {
        return this.f5193n;
    }

    @Override // p086J4.AbstractC1312l
    /* JADX INFO: renamed from: c */
    public boolean mo5586c() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1318r) {
            return this.f5193n.equals(((C1318r) obj).f5193n);
        }
        return false;
    }

    public int hashCode() {
        return this.f5193n.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.f5193n + ")";
    }
}
