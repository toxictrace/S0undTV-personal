package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.X4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4711X4 extends AbstractC4820k {

    /* JADX INFO: renamed from: p */
    final /* synthetic */ InterfaceC4645P5 f21260p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4711X4(C4862o5 c4862o5, String str, InterfaceC4645P5 interfaceC4645P5) {
        super("getValue");
        this.f21260p = interfaceC4645P5;
        Objects.requireNonNull(c4862o5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4820k
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23789a(C4676T1 c4676t1, List list) {
        AbstractC4913u2.m24962a("getValue", 2, list);
        InterfaceC4883r interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(0));
        InterfaceC4883r interfaceC4883rM23996a2 = c4676t1.m23996a((InterfaceC4883r) list.get(1));
        String strMo23929a = this.f21260p.mo23929a(interfaceC4883rM23996a.mo24541b());
        return strMo23929a != null ? new C4919v(strMo23929a) : interfaceC4883rM23996a2;
    }
}
