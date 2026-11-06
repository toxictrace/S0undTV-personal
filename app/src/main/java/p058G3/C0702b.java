package p058G3;

/* JADX INFO: renamed from: G3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0702b {

    /* JADX INFO: renamed from: a */
    private final String f2998a;

    private C0702b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f2998a = str;
    }

    /* JADX INFO: renamed from: b */
    public static C0702b m3170b(String str) {
        return new C0702b(str);
    }

    /* JADX INFO: renamed from: a */
    public String m3171a() {
        return this.f2998a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0702b) {
            return this.f2998a.equals(((C0702b) obj).f2998a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2998a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f2998a + "\"}";
    }
}
