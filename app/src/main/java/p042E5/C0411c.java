package p042E5;

import java.util.Set;

/* JADX INFO: renamed from: E5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0411c extends AbstractC0413e {

    /* JADX INFO: renamed from: a */
    private final Set f1730a;

    C0411c(Set set) {
        if (set == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.f1730a = set;
    }

    @Override // p042E5.AbstractC0413e
    /* JADX INFO: renamed from: b */
    public Set mo1899b() {
        return this.f1730a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0413e) {
            return this.f1730a.equals(((AbstractC0413e) obj).mo1899b());
        }
        return false;
    }

    public int hashCode() {
        return this.f1730a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f1730a + "}";
    }
}
