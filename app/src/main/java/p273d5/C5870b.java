package p273d5;

/* JADX INFO: renamed from: d5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5870b extends AbstractC5878j {

    /* JADX INFO: renamed from: b */
    private final String f26303b;

    /* JADX INFO: renamed from: c */
    private final String f26304c;

    /* JADX INFO: renamed from: d */
    private final String f26305d;

    /* JADX INFO: renamed from: e */
    private final String f26306e;

    /* JADX INFO: renamed from: f */
    private final long f26307f;

    C5870b(String str, String str2, String str3, String str4, long j8) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f26303b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f26304c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f26305d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f26306e = str4;
        this.f26307f = j8;
    }

    @Override // p273d5.AbstractC5878j
    /* JADX INFO: renamed from: c */
    public String mo29438c() {
        return this.f26304c;
    }

    @Override // p273d5.AbstractC5878j
    /* JADX INFO: renamed from: d */
    public String mo29439d() {
        return this.f26305d;
    }

    @Override // p273d5.AbstractC5878j
    /* JADX INFO: renamed from: e */
    public String mo29440e() {
        return this.f26303b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5878j) {
            AbstractC5878j abstractC5878j = (AbstractC5878j) obj;
            if (this.f26303b.equals(abstractC5878j.mo29440e()) && this.f26304c.equals(abstractC5878j.mo29438c()) && this.f26305d.equals(abstractC5878j.mo29439d()) && this.f26306e.equals(abstractC5878j.mo29442g()) && this.f26307f == abstractC5878j.mo29441f()) {
                return true;
            }
        }
        return false;
    }

    @Override // p273d5.AbstractC5878j
    /* JADX INFO: renamed from: f */
    public long mo29441f() {
        return this.f26307f;
    }

    @Override // p273d5.AbstractC5878j
    /* JADX INFO: renamed from: g */
    public String mo29442g() {
        return this.f26306e;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f26303b.hashCode() ^ 1000003) * 1000003) ^ this.f26304c.hashCode()) * 1000003) ^ this.f26305d.hashCode()) * 1000003) ^ this.f26306e.hashCode()) * 1000003;
        long j8 = this.f26307f;
        return iHashCode ^ ((int) (j8 ^ (j8 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f26303b + ", parameterKey=" + this.f26304c + ", parameterValue=" + this.f26305d + ", variantId=" + this.f26306e + ", templateVersion=" + this.f26307f + "}";
    }
}
