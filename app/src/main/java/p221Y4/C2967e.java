package p221Y4;

import java.util.ArrayList;
import java.util.Set;
import p042E5.AbstractC0412d;
import p042E5.AbstractC0413e;
import p042E5.InterfaceC0414f;
import p169S6.AbstractC2370p;
import p273d5.AbstractC5878j;
import p273d5.C5884p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2967e implements InterfaceC0414f {

    /* JADX INFO: renamed from: a */
    private final C5884p f12436a;

    public C2967e(C5884p c5884p) {
        AbstractC6232n.m31003e(c5884p, "userMetadata");
        this.f12436a = c5884p;
    }

    @Override // p042E5.InterfaceC0414f
    /* JADX INFO: renamed from: a */
    public void mo1902a(AbstractC0413e abstractC0413e) {
        AbstractC6232n.m31003e(abstractC0413e, "rolloutsState");
        C5884p c5884p = this.f12436a;
        Set<AbstractC0412d> setMo1899b = abstractC0413e.mo1899b();
        AbstractC6232n.m31002d(setMo1899b, "getRolloutAssignments(...)");
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(setMo1899b, 10));
        for (AbstractC0412d abstractC0412d : setMo1899b) {
            arrayList.add(AbstractC5878j.m29514b(abstractC0412d.mo1890d(), abstractC0412d.mo1888b(), abstractC0412d.mo1889c(), abstractC0412d.mo1892f(), abstractC0412d.mo1891e()));
        }
        c5884p.m29537r(arrayList);
        C2969g.m13753f().m13754b("Updated Crashlytics Rollout State");
    }
}
