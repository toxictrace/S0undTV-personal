package p283e5;

import java.util.List;

/* JADX INFO: renamed from: e5.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6018y extends AbstractC5992F.e.d.f {

    /* JADX INFO: renamed from: a */
    private final List f27071a;

    /* JADX INFO: renamed from: e5.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.e.d.f.a {

        /* JADX INFO: renamed from: a */
        private List f27072a;

        b() {
        }

        @Override // p283e5.AbstractC5992F.e.d.f.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.e.d.f mo30354a() {
            List list = this.f27072a;
            if (list != null) {
                return new C6018y(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // p283e5.AbstractC5992F.e.d.f.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.e.d.f.a mo30355b(List list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.f27072a = list;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.e.d.f
    /* JADX INFO: renamed from: b */
    public List mo30353b() {
        return this.f27071a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.e.d.f) {
            return this.f27071a.equals(((AbstractC5992F.e.d.f) obj).mo30353b());
        }
        return false;
    }

    public int hashCode() {
        return this.f27071a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f27071a + "}";
    }

    private C6018y(List list) {
        this.f27071a = list;
    }
}
