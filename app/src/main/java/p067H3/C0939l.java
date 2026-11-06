package p067H3;

/* JADX INFO: renamed from: H3.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0939l extends AbstractC0949v {

    /* JADX INFO: renamed from: a */
    private final long f3722a;

    C0939l(long j8) {
        this.f3722a = j8;
    }

    @Override // p067H3.AbstractC0949v
    /* JADX INFO: renamed from: c */
    public long mo4140c() {
        return this.f3722a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AbstractC0949v) && this.f3722a == ((AbstractC0949v) obj).mo4140c();
    }

    public int hashCode() {
        long j8 = this.f3722a;
        return ((int) (j8 ^ (j8 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f3722a + "}";
    }
}
