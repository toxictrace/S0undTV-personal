package p082J0;

import java.util.List;
import p095K4.AbstractC1451w;
import p145Q0.C2102y;

/* JADX INFO: renamed from: J0.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1199Q {

    /* JADX INFO: renamed from: a */
    public final AbstractC1451w f4727a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1451w f4728b;

    /* JADX INFO: renamed from: J0.Q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final AbstractC1451w.a f4729a = AbstractC1451w.m6726u();

        /* JADX INFO: renamed from: b */
        private AbstractC1451w f4730b;

        /* JADX INFO: renamed from: c */
        public b m5293c(C2102y c2102y) {
            this.f4729a.mo6354a(c2102y);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public C1199Q m5294d() {
            return new C1199Q(this);
        }

        /* JADX INFO: renamed from: e */
        public b m5295e(List list) {
            this.f4730b = AbstractC1451w.m6729x(list);
            return this;
        }
    }

    private C1199Q(b bVar) {
        this.f4727a = bVar.f4729a.m6738k();
        this.f4728b = bVar.f4730b;
    }
}
