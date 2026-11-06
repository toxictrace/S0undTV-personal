package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.M7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4620M7 extends AbstractC4820k {

    /* JADX INFO: renamed from: p */
    private final InterfaceC4891r7 f21034p;

    public C4620M7(InterfaceC4891r7 interfaceC4891r7) {
        super("internal.logger");
        this.f21034p = interfaceC4891r7;
        this.f21446o.put("log", new C4611L7(this, false, true));
        this.f21446o.put("silent", new C4872p6(this, "silent"));
        ((AbstractC4820k) this.f21446o.get("silent")).mo24547n("log", new C4611L7(this, true, true));
        this.f21446o.put("unmonitored", new C4655Q6(this, "unmonitored"));
        ((AbstractC4820k) this.f21446o.get("unmonitored")).mo24547n("log", new C4611L7(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4820k
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23789a(C4676T1 c4676t1, List list) {
        return InterfaceC4883r.f21544c;
    }

    /* JADX INFO: renamed from: g */
    final /* synthetic */ InterfaceC4891r7 m23846g() {
        return this.f21034p;
    }
}
