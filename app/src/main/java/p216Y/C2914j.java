package p216Y;

import java.util.List;
import p169S6.AbstractC2370p;
import p225Z.C2984a;
import p225Z.C2985b;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: Y.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2914j {

    /* JADX INFO: renamed from: a */
    public static final C2914j f12043a = new C2914j();

    private C2914j() {
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2913i m13525a(InterfaceC2893E interfaceC2893E, C2985b c2985b, List list, InterfaceC7001O interfaceC7001O, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC2893E, "serializer");
        AbstractC6232n.m31003e(list, "migrations");
        AbstractC6232n.m31003e(interfaceC7001O, "scope");
        AbstractC6232n.m31003e(interfaceC6112a, "produceFile");
        return m13526b(new C2919o(interfaceC2893E, null, interfaceC6112a, 2, null), c2985b, list, interfaceC7001O);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2913i m13526b(InterfaceC2898J interfaceC2898J, C2985b c2985b, List list, InterfaceC7001O interfaceC7001O) {
        AbstractC6232n.m31003e(interfaceC2898J, "storage");
        AbstractC6232n.m31003e(list, "migrations");
        AbstractC6232n.m31003e(interfaceC7001O, "scope");
        InterfaceC2909e c2984a = c2985b;
        if (c2985b == null) {
            c2984a = new C2984a();
        }
        return new C2915k(interfaceC2898J, AbstractC2370p.m11030d(AbstractC2912h.f12025a.m13520b(list)), c2984a, interfaceC7001O);
    }
}
