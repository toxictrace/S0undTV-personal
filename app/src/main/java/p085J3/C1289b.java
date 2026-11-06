package p085J3;

/* JADX INFO: renamed from: J3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1289b extends AbstractC1294g {

    /* JADX INFO: renamed from: a */
    private final AbstractC1294g.a f5130a;

    /* JADX INFO: renamed from: b */
    private final long f5131b;

    C1289b(AbstractC1294g.a aVar, long j8) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f5130a = aVar;
        this.f5131b = j8;
    }

    @Override // p085J3.AbstractC1294g
    /* JADX INFO: renamed from: b */
    public long mo5558b() {
        return this.f5131b;
    }

    @Override // p085J3.AbstractC1294g
    /* JADX INFO: renamed from: c */
    public AbstractC1294g.a mo5559c() {
        return this.f5130a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1294g) {
            AbstractC1294g abstractC1294g = (AbstractC1294g) obj;
            if (this.f5130a.equals(abstractC1294g.mo5559c()) && this.f5131b == abstractC1294g.mo5558b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f5130a.hashCode() ^ 1000003) * 1000003;
        long j8 = this.f5131b;
        return iHashCode ^ ((int) (j8 ^ (j8 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f5130a + ", nextRequestWaitMillis=" + this.f5131b + "}";
    }
}
