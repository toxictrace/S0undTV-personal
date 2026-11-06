package p021C2;

/* JADX INFO: renamed from: C2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0258i {

    /* JADX INFO: renamed from: a */
    Object f1013a;

    /* JADX INFO: renamed from: b */
    Object f1014b;

    /* JADX INFO: renamed from: a */
    public void m1094a(Object obj, Object obj2) {
        this.f1013a = obj;
        this.f1014b = obj2;
    }

    public boolean equals(Object obj) {
        return false;
    }

    public int hashCode() {
        Object obj = this.f1013a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f1014b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f1013a + " " + this.f1014b + "}";
    }
}
