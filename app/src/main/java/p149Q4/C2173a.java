package p149Q4;

/* JADX INFO: renamed from: Q4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2173a extends AbstractC2188p {

    /* JADX INFO: renamed from: a */
    private final long f9240a;

    /* JADX INFO: renamed from: b */
    private final long f9241b;

    /* JADX INFO: renamed from: c */
    private final long f9242c;

    C2173a(long j8, long j9, long j10) {
        this.f9240a = j8;
        this.f9241b = j9;
        this.f9242c = j10;
    }

    @Override // p149Q4.AbstractC2188p
    /* JADX INFO: renamed from: b */
    public long mo10286b() {
        return this.f9241b;
    }

    @Override // p149Q4.AbstractC2188p
    /* JADX INFO: renamed from: c */
    public long mo10287c() {
        return this.f9240a;
    }

    @Override // p149Q4.AbstractC2188p
    /* JADX INFO: renamed from: d */
    public long mo10288d() {
        return this.f9242c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2188p) {
            AbstractC2188p abstractC2188p = (AbstractC2188p) obj;
            if (this.f9240a == abstractC2188p.mo10287c() && this.f9241b == abstractC2188p.mo10286b() && this.f9242c == abstractC2188p.mo10288d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j8 = this.f9240a;
        long j9 = this.f9241b;
        int i8 = (((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f9242c;
        return i8 ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f9240a + ", elapsedRealtime=" + this.f9241b + ", uptimeMillis=" + this.f9242c + "}";
    }
}
