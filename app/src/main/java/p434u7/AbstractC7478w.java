package p434u7;

import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC6976B0;
import p443v7.C7611A;

/* JADX INFO: renamed from: u7.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7478w {
    /* JADX INFO: renamed from: b */
    public static final void m35146b(final C7475t c7475t, InterfaceC2721i interfaceC2721i) {
        if (((Number) interfaceC2721i.mo10365X(0, new InterfaceC6127p() { // from class: u7.v
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AbstractC7478w.m35147c(c7475t, ((Integer) obj).intValue(), (InterfaceC2721i.b) obj2));
            }
        })).intValue() == c7475t.f32521p) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + c7475t.f32520o + ",\n\t\tbut emission happened in " + interfaceC2721i + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final int m35147c(C7475t c7475t, int i8, InterfaceC2721i.b bVar) {
        InterfaceC2721i.c key = bVar.getKey();
        InterfaceC2721i.b bVarMo10367c = c7475t.f32520o.mo10367c(key);
        if (key != InterfaceC6976B0.f30661l) {
            if (bVar != bVarMo10367c) {
                return Integer.MIN_VALUE;
            }
            return i8 + 1;
        }
        InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) bVarMo10367c;
        AbstractC6232n.m31001c(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC6976B0 interfaceC6976B0M35148d = m35148d((InterfaceC6976B0) bVar, interfaceC6976B0);
        if (interfaceC6976B0M35148d == interfaceC6976B0) {
            return interfaceC6976B0 == null ? i8 : i8 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC6976B0M35148d + ", expected child of " + interfaceC6976B0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC6976B0 m35148d(InterfaceC6976B0 interfaceC6976B0, InterfaceC6976B0 interfaceC6976B1) {
        while (interfaceC6976B0 != null) {
            if (interfaceC6976B0 == interfaceC6976B1 || !(interfaceC6976B0 instanceof C7611A)) {
                return interfaceC6976B0;
            }
            interfaceC6976B0 = ((C7611A) interfaceC6976B0).m33129W();
        }
        return null;
    }
}
