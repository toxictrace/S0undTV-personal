package p438v2;

/* JADX INFO: renamed from: v2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7488d {

    /* JADX INFO: renamed from: a */
    private C7485a f32609a;

    /* JADX INFO: renamed from: b */
    private String f32610b;

    C7488d(C7485a c7485a, String str) {
        this.f32609a = c7485a;
        this.f32610b = str;
    }

    /* JADX INFO: renamed from: a */
    public String m35164a() {
        return this.f32610b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C7488d c7488d = (C7488d) obj;
            C7485a c7485a = this.f32609a;
            if (c7485a == null ? c7488d.f32609a != null : !c7485a.equals(c7488d.f32609a)) {
                return false;
            }
            String str = this.f32610b;
            String str2 = c7488d.f32610b;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        C7485a c7485a = this.f32609a;
        int iHashCode = (c7485a != null ? c7485a.hashCode() : 0) * 31;
        String str = this.f32610b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "YtFile{format=" + this.f32609a + ", url='" + this.f32610b + "'}";
    }
}
