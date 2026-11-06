package p015B5;

import java.util.Set;

/* JADX INFO: renamed from: B5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0187a extends AbstractC0188b {

    /* JADX INFO: renamed from: a */
    private final Set f628a;

    C0187a(Set set) {
        if (set == null) {
            throw new NullPointerException("Null updatedKeys");
        }
        this.f628a = set;
    }

    @Override // p015B5.AbstractC0188b
    /* JADX INFO: renamed from: b */
    public Set mo731b() {
        return this.f628a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0188b) {
            return this.f628a.equals(((AbstractC0188b) obj).mo731b());
        }
        return false;
    }

    public int hashCode() {
        return this.f628a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f628a + "}";
    }
}
