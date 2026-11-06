package p226Z0;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Z0.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3002Q {

    /* JADX INFO: renamed from: Z0.Q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C3003S f12530a;

        /* JADX INFO: renamed from: b */
        public final C3003S f12531b;

        public a(C3003S c3003s) {
            this(c3003s, c3003s);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f12530a.equals(aVar.f12530a) && this.f12531b.equals(aVar.f12531b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f12530a.hashCode() * 31) + this.f12531b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f12530a);
            if (this.f12530a.equals(this.f12531b)) {
                str = "";
            } else {
                str = ", " + this.f12531b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(C3003S c3003s, C3003S c3003s2) {
            this.f12530a = (C3003S) AbstractC1315o.m5662p(c3003s);
            this.f12531b = (C3003S) AbstractC1315o.m5662p(c3003s2);
        }
    }

    /* JADX INFO: renamed from: Z0.Q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements InterfaceC3002Q {

        /* JADX INFO: renamed from: a */
        private final long f12532a;

        /* JADX INFO: renamed from: b */
        private final a f12533b;

        public b(long j8) {
            this(j8, 0L);
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: c */
        public boolean mo3954c() {
            return false;
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: e */
        public /* synthetic */ boolean mo3955e() {
            return AbstractC3001P.m13865a(this);
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: f */
        public a mo3956f(long j8) {
            return this.f12533b;
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: h */
        public long mo3957h() {
            return this.f12532a;
        }

        public b(long j8, long j9) {
            this.f12532a = j8;
            this.f12533b = new a(j9 == 0 ? C3003S.f12534c : new C3003S(0L, j9));
        }
    }

    /* JADX INFO: renamed from: c */
    boolean mo3954c();

    /* JADX INFO: renamed from: e */
    boolean mo3955e();

    /* JADX INFO: renamed from: f */
    a mo3956f(long j8);

    /* JADX INFO: renamed from: h */
    long mo3957h();
}
