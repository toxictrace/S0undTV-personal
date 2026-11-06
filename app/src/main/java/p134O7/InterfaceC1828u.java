package p134O7;

import p089J7.C1329A;
import p089J7.C1343a;
import p169S6.C2363i;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1828u {

    /* JADX INFO: renamed from: O7.u$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        void cancel();

        /* JADX INFO: renamed from: f */
        boolean mo8672f();

        /* JADX INFO: renamed from: g */
        b mo8673g();

        /* JADX INFO: renamed from: h */
        C1821n mo8674h();

        /* JADX INFO: renamed from: i */
        a mo8675i();

        /* JADX INFO: renamed from: j */
        a mo8676j();
    }

    /* JADX INFO: renamed from: a */
    boolean mo8804a(C1329A c1329a);

    /* JADX INFO: renamed from: b */
    C1343a mo8805b();

    /* JADX INFO: renamed from: c */
    boolean mo8806c();

    /* JADX INFO: renamed from: d */
    C2363i mo8807d();

    /* JADX INFO: renamed from: e */
    b mo8808e();

    /* JADX INFO: renamed from: f */
    boolean mo8809f(C1821n c1821n);

    /* JADX INFO: renamed from: O7.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final b f8114a;

        /* JADX INFO: renamed from: b */
        private final b f8115b;

        /* JADX INFO: renamed from: c */
        private final Throwable f8116c;

        public a(b bVar, b bVar2, Throwable th) {
            AbstractC6232n.m31003e(bVar, "plan");
            this.f8114a = bVar;
            this.f8115b = bVar2;
            this.f8116c = th;
        }

        /* JADX INFO: renamed from: a */
        public final b m8824a() {
            return this.f8115b;
        }

        /* JADX INFO: renamed from: b */
        public final Throwable m8825b() {
            return this.f8116c;
        }

        /* JADX INFO: renamed from: c */
        public final b m8826c() {
            return this.f8115b;
        }

        /* JADX INFO: renamed from: d */
        public final b m8827d() {
            return this.f8114a;
        }

        /* JADX INFO: renamed from: e */
        public final Throwable m8828e() {
            return this.f8116c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return AbstractC6232n.m30999a(this.f8114a, aVar.f8114a) && AbstractC6232n.m30999a(this.f8115b, aVar.f8115b) && AbstractC6232n.m30999a(this.f8116c, aVar.f8116c);
        }

        /* JADX INFO: renamed from: f */
        public final boolean m8829f() {
            return this.f8115b == null && this.f8116c == null;
        }

        public int hashCode() {
            int iHashCode = this.f8114a.hashCode() * 31;
            b bVar = this.f8115b;
            int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
            Throwable th = this.f8116c;
            return iHashCode2 + (th != null ? th.hashCode() : 0);
        }

        public String toString() {
            return "ConnectResult(plan=" + this.f8114a + ", nextPlan=" + this.f8115b + ", throwable=" + this.f8116c + ')';
        }

        public /* synthetic */ a(b bVar, b bVar2, Throwable th, int i8, AbstractC6226h abstractC6226h) {
            this(bVar, (i8 & 2) != 0 ? null : bVar2, (i8 & 4) != 0 ? null : th);
        }
    }
}
