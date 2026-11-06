package p398q7;

import p205W6.C2722j;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: q7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC7050j {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: a */
    public static final Object m33290a(InterfaceC2721i interfaceC2721i, InterfaceC6127p interfaceC6127p) {
        AbstractC7055l0 abstractC7055l0M33230a;
        InterfaceC2721i interfaceC2721iM33171k;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC2718f interfaceC2718f = (InterfaceC2718f) interfaceC2721i.mo10367c(InterfaceC2718f.f11419a);
        if (interfaceC2718f == null) {
            abstractC7055l0M33230a = C7021Y0.f30711a.m33231b();
            interfaceC2721iM33171k = AbstractC6989I.m33171k(C7075v0.f30772n, interfaceC2721i.mo10364W0(abstractC7055l0M33230a));
        } else {
            AbstractC7055l0 abstractC7055l0 = interfaceC2718f instanceof AbstractC7055l0 ? (AbstractC7055l0) interfaceC2718f : null;
            if (abstractC7055l0 == null) {
                abstractC7055l0M33230a = C7021Y0.f30711a.m33230a();
            } else {
                AbstractC7055l0 abstractC7055l1 = abstractC7055l0.m33308u1() ? abstractC7055l0 : null;
                if (abstractC7055l1 == null) {
                    abstractC7055l0M33230a = C7021Y0.f30711a.m33230a();
                } else {
                    abstractC7055l0M33230a = abstractC7055l1;
                }
            }
            interfaceC2721iM33171k = AbstractC6989I.m33171k(C7075v0.f30772n, interfaceC2721i);
        }
        C7042g c7042g = new C7042g(interfaceC2721iM33171k, threadCurrentThread, abstractC7055l0M33230a);
        c7042g.m33240U0(EnumC7005Q.DEFAULT, c7042g, interfaceC6127p);
        return c7042g.m33281V0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m33291b(InterfaceC2721i interfaceC2721i, InterfaceC6127p interfaceC6127p, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            interfaceC2721i = C2722j.f11421n;
        }
        return AbstractC7048i.m33287e(interfaceC2721i, interfaceC6127p);
    }
}
