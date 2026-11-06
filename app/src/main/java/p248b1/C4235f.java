package p248b1;

import p010B0.C0118I;
import p095K4.AbstractC1435h0;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: b1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4235f implements InterfaceC4230a {

    /* JADX INFO: renamed from: a */
    public final AbstractC1451w f19894a;

    /* JADX INFO: renamed from: b */
    private final int f19895b;

    private C4235f(int i8, AbstractC1451w abstractC1451w) {
        this.f19895b = i8;
        this.f19894a = abstractC1451w;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC4230a m22244b(int i8, int i9, C0118I c0118i) {
        switch (i8) {
            case 1718776947:
                return C4236g.m22250e(i9, c0118i);
            case 1751742049:
                return C4232c.m22225c(c0118i);
            case 1752331379:
                return C4233d.m22227d(c0118i);
            case 1852994675:
                return C4237h.m22252b(c0118i);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C4235f m22245d(int i8, C0118I c0118i) {
        AbstractC1451w.a aVar = new AbstractC1451w.a();
        int iM182l = c0118i.m182l();
        int iM22229c = -2;
        while (c0118i.m167b() > 8) {
            int iM146G = c0118i.m146G();
            int iM177h = c0118i.m177h() + c0118i.m146G();
            c0118i.m178h0(iM177h);
            InterfaceC4230a interfaceC4230aM22245d = iM146G == 1414744396 ? m22245d(c0118i.m146G(), c0118i) : m22244b(iM146G, iM22229c, c0118i);
            if (interfaceC4230aM22245d != null) {
                if (interfaceC4230aM22245d.mo22213a() == 1752331379) {
                    iM22229c = ((C4233d) interfaceC4230aM22245d).m22229c();
                }
                aVar.mo6354a(interfaceC4230aM22245d);
            }
            c0118i.m179i0(iM177h);
            c0118i.m178h0(iM182l);
        }
        return new C4235f(i8, aVar.m6738k());
    }

    @Override // p248b1.InterfaceC4230a
    /* JADX INFO: renamed from: a */
    public int mo22213a() {
        return this.f19895b;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC4230a m22246c(Class cls) {
        AbstractC1435h0 it = this.f19894a.iterator();
        while (it.hasNext()) {
            InterfaceC4230a interfaceC4230a = (InterfaceC4230a) it.next();
            if (interfaceC4230a.getClass() == cls) {
                return interfaceC4230a;
            }
        }
        return null;
    }
}
