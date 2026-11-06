package p398q7;

import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p443v7.AbstractC7622L;
import p443v7.C7611A;
import p452w7.AbstractC7735a;
import p452w7.AbstractC7736b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: q7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC7052k {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7016W m33292a(InterfaceC7001O interfaceC7001O, InterfaceC2721i interfaceC2721i, EnumC7005Q enumC7005Q, InterfaceC6127p interfaceC6127p) {
        InterfaceC2721i interfaceC2721iM33171k = AbstractC6989I.m33171k(interfaceC7001O, interfaceC2721i);
        C7018X c6992j0 = enumC7005Q.m33203i() ? new C6992J0(interfaceC2721iM33171k, interfaceC6127p) : new C7018X(interfaceC2721iM33171k, true);
        c6992j0.m33240U0(enumC7005Q, c6992j0, interfaceC6127p);
        return c6992j0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC7016W m33293b(InterfaceC7001O interfaceC7001O, InterfaceC2721i interfaceC2721i, EnumC7005Q enumC7005Q, InterfaceC6127p interfaceC6127p, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            interfaceC2721i = C2722j.f11421n;
        }
        if ((i8 & 2) != 0) {
            enumC7005Q = EnumC7005Q.DEFAULT;
        }
        return AbstractC7048i.m33283a(interfaceC7001O, interfaceC2721i, enumC7005Q, interfaceC6127p);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC6976B0 m33294c(InterfaceC7001O interfaceC7001O, InterfaceC2721i interfaceC2721i, EnumC7005Q enumC7005Q, InterfaceC6127p interfaceC6127p) {
        InterfaceC2721i interfaceC2721iM33171k = AbstractC6989I.m33171k(interfaceC7001O, interfaceC2721i);
        C7011T0 c6994k0 = enumC7005Q.m33203i() ? new C6994K0(interfaceC2721iM33171k, interfaceC6127p) : new C7011T0(interfaceC2721iM33171k, true);
        c6994k0.m33240U0(enumC7005Q, c6994k0, interfaceC6127p);
        return c6994k0;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC6976B0 m33295d(InterfaceC7001O interfaceC7001O, InterfaceC2721i interfaceC2721i, EnumC7005Q enumC7005Q, InterfaceC6127p interfaceC6127p, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            interfaceC2721i = C2722j.f11421n;
        }
        if ((i8 & 2) != 0) {
            enumC7005Q = EnumC7005Q.DEFAULT;
        }
        return AbstractC7048i.m33285c(interfaceC7001O, interfaceC2721i, enumC7005Q, interfaceC6127p);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m33296e(InterfaceC2721i interfaceC2721i, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        Object objM33244X0;
        InterfaceC2721i context = interfaceC2717e.getContext();
        InterfaceC2721i interfaceC2721iM33170j = AbstractC6989I.m33170j(context, interfaceC2721i);
        AbstractC6982E0.m33071e(interfaceC2721iM33170j);
        if (interfaceC2721iM33170j == context) {
            C7611A c7611a = new C7611A(interfaceC2721iM33170j, interfaceC2717e);
            objM33244X0 = AbstractC7736b.m35627d(c7611a, c7611a, interfaceC6127p);
        } else {
            InterfaceC2718f.b bVar = InterfaceC2718f.f11419a;
            if (AbstractC6232n.m30999a(interfaceC2721iM33170j.mo10367c(bVar), context.mo10367c(bVar))) {
                C7035d1 c7035d1 = new C7035d1(interfaceC2721iM33170j, interfaceC2717e);
                InterfaceC2721i context2 = c7035d1.getContext();
                Object objM35207i = AbstractC7622L.m35207i(context2, null);
                try {
                    Object objM35627d = AbstractC7736b.m35627d(c7035d1, c7035d1, interfaceC6127p);
                    AbstractC7622L.m35204f(context2, objM35207i);
                    objM33244X0 = objM35627d;
                } catch (Throwable th) {
                    AbstractC7622L.m35204f(context2, objM35207i);
                    throw th;
                }
            } else {
                C7028b0 c7028b0 = new C7028b0(interfaceC2721iM33170j, interfaceC2717e);
                AbstractC7735a.m35623c(interfaceC6127p, c7028b0, c7028b0);
                objM33244X0 = c7028b0.m33244X0();
            }
        }
        if (objM33244X0 == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33244X0;
    }
}
