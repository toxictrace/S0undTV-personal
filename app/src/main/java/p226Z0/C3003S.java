package p226Z0;

/* JADX INFO: renamed from: Z0.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3003S {

    /* JADX INFO: renamed from: c */
    public static final C3003S f12534c = new C3003S(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f12535a;

    /* JADX INFO: renamed from: b */
    public final long f12536b;

    public C3003S(long j8, long j9) {
        this.f12535a = j8;
        this.f12536b = j9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3003S.class == obj.getClass()) {
            C3003S c3003s = (C3003S) obj;
            if (this.f12535a == c3003s.f12535a && this.f12536b == c3003s.f12536b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f12535a) * 31) + ((int) this.f12536b);
    }

    public String toString() {
        return "[timeUs=" + this.f12535a + ", position=" + this.f12536b + "]";
    }
}
