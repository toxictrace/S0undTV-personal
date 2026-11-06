package p006A5;

/* JADX INFO: renamed from: A5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0023a extends AbstractC0028f {

    /* JADX INFO: renamed from: a */
    private final String f141a;

    /* JADX INFO: renamed from: b */
    private final String f142b;

    C0023a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f141a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f142b = str2;
    }

    @Override // p006A5.AbstractC0028f
    /* JADX INFO: renamed from: b */
    public String mo72b() {
        return this.f141a;
    }

    @Override // p006A5.AbstractC0028f
    /* JADX INFO: renamed from: c */
    public String mo73c() {
        return this.f142b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0028f) {
            AbstractC0028f abstractC0028f = (AbstractC0028f) obj;
            if (this.f141a.equals(abstractC0028f.mo72b()) && this.f142b.equals(abstractC0028f.mo73c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f141a.hashCode() ^ 1000003) * 1000003) ^ this.f142b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f141a + ", version=" + this.f142b + "}";
    }
}
