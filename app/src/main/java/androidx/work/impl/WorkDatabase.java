package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;
import p155R1.AbstractC2246y;
import p155R1.C2239r;
import p237a2.InterfaceC3146e;
import p249b2.C4247j;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p320i2.InterfaceC6320b;
import p329j2.C6429T;
import p329j2.C6441d;
import p329j2.C6444g;
import p329j2.C6445h;
import p329j2.C6446i;
import p329j2.C6447j;
import p329j2.C6448k;
import p329j2.C6449l;
import p329j2.C6450m;
import p329j2.C6451n;
import p329j2.C6452o;
import p329j2.C6453p;
import p329j2.C6458u;
import p402r2.InterfaceC7098C;
import p402r2.InterfaceC7102b;
import p402r2.InterfaceC7105e;
import p402r2.InterfaceC7111k;
import p402r2.InterfaceC7116p;
import p402r2.InterfaceC7119s;
import p402r2.InterfaceC7124x;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends AbstractC2246y {

    /* JADX INFO: renamed from: q */
    public static final C4195a f19692q = new C4195a(null);

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C4195a {
        public /* synthetic */ C4195a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final InterfaceC3146e m22091c(Context context, InterfaceC3146e.b bVar) {
            AbstractC6232n.m31003e(bVar, "configuration");
            InterfaceC3146e.b.a aVarM14300a = InterfaceC3146e.b.f12951f.m14300a(context);
            aVarM14300a.m14298d(bVar.f12953b).m14297c(bVar.f12954c).m14299e(true).m14295a(true);
            return new C4247j().mo12259a(aVarM14300a.m14296b());
        }

        /* JADX INFO: renamed from: b */
        public final WorkDatabase m22092b(final Context context, Executor executor, InterfaceC6320b interfaceC6320b, boolean z8) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(executor, "queryExecutor");
            AbstractC6232n.m31003e(interfaceC6320b, "clock");
            return (WorkDatabase) (z8 ? C2239r.m10535b(context, WorkDatabase.class).m10600c() : C2239r.m10534a(context, WorkDatabase.class, "androidx.work.workdb").m10603f(new InterfaceC3146e.c() { // from class: j2.H
                @Override // p237a2.InterfaceC3146e.c
                /* JADX INFO: renamed from: a */
                public final InterfaceC3146e mo12259a(InterfaceC3146e.b bVar) {
                    return WorkDatabase.C4195a.m22091c(context, bVar);
                }
            })).m10604g(executor).m10598a(new C6441d(interfaceC6320b)).m10599b(C6448k.f28484c).m10599b(new C6458u(context, 2, 3)).m10599b(C6449l.f28485c).m10599b(C6450m.f28486c).m10599b(new C6458u(context, 5, 6)).m10599b(C6451n.f28487c).m10599b(C6452o.f28488c).m10599b(C6453p.f28489c).m10599b(new C6429T(context)).m10599b(new C6458u(context, 10, 11)).m10599b(C6444g.f28480c).m10599b(C6445h.f28481c).m10599b(C6446i.f28482c).m10599b(C6447j.f28483c).m10599b(new C6458u(context, 21, 22)).m10602e().m10601d();
        }

        private C4195a() {
        }
    }

    /* JADX INFO: renamed from: a0 */
    public abstract InterfaceC7102b mo22083a0();

    /* JADX INFO: renamed from: b0 */
    public abstract InterfaceC7105e mo22084b0();

    /* JADX INFO: renamed from: c0 */
    public abstract InterfaceC7111k mo22085c0();

    /* JADX INFO: renamed from: d0 */
    public abstract InterfaceC7116p mo22086d0();

    /* JADX INFO: renamed from: e0 */
    public abstract InterfaceC7119s mo22087e0();

    /* JADX INFO: renamed from: f0 */
    public abstract InterfaceC7124x mo22088f0();

    /* JADX INFO: renamed from: g0 */
    public abstract InterfaceC7098C mo22089g0();
}
