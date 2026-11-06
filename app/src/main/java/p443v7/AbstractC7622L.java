package p443v7;

import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7017W0;

/* JADX INFO: renamed from: v7.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7622L {

    /* JADX INFO: renamed from: a */
    public static final C7615E f32853a = new C7615E("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b */
    private static final InterfaceC6127p f32854b = new InterfaceC6127p() { // from class: v7.I
        @Override // p295f7.InterfaceC6127p
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC7622L.m35202d(obj, (InterfaceC2721i.b) obj2);
        }
    };

    /* JADX INFO: renamed from: c */
    private static final InterfaceC6127p f32855c = new InterfaceC6127p() { // from class: v7.J
        @Override // p295f7.InterfaceC6127p
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC7622L.m35203e((InterfaceC7017W0) obj, (InterfaceC2721i.b) obj2);
        }
    };

    /* JADX INFO: renamed from: d */
    private static final InterfaceC6127p f32856d = new InterfaceC6127p() { // from class: v7.K
        @Override // p295f7.InterfaceC6127p
        public final Object invoke(Object obj, Object obj2) {
            return AbstractC7622L.m35206h((C7628S) obj, (InterfaceC2721i.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Object m35202d(Object obj, InterfaceC2721i.b bVar) {
        if (!(bVar instanceof InterfaceC7017W0)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceC7017W0 m35203e(InterfaceC7017W0 interfaceC7017W0, InterfaceC2721i.b bVar) {
        if (interfaceC7017W0 != null) {
            return interfaceC7017W0;
        }
        if (bVar instanceof InterfaceC7017W0) {
            return (InterfaceC7017W0) bVar;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final void m35204f(InterfaceC2721i interfaceC2721i, Object obj) {
        if (obj == f32853a) {
            return;
        }
        if (obj instanceof C7628S) {
            ((C7628S) obj).m35224b(interfaceC2721i);
            return;
        }
        Object objMo10365X = interfaceC2721i.mo10365X(null, f32855c);
        AbstractC6232n.m31001c(objMo10365X, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((InterfaceC7017W0) objMo10365X).mo33223L0(interfaceC2721i, obj);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m35205g(InterfaceC2721i interfaceC2721i) {
        Object objMo10365X = interfaceC2721i.mo10365X(0, f32854b);
        AbstractC6232n.m31000b(objMo10365X);
        return objMo10365X;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final C7628S m35206h(C7628S c7628s, InterfaceC2721i.b bVar) {
        if (bVar instanceof InterfaceC7017W0) {
            InterfaceC7017W0 interfaceC7017W0 = (InterfaceC7017W0) bVar;
            c7628s.m35223a(interfaceC7017W0, interfaceC7017W0.mo33224r(c7628s.f32863a));
        }
        return c7628s;
    }

    /* JADX INFO: renamed from: i */
    public static final Object m35207i(InterfaceC2721i interfaceC2721i, Object obj) {
        if (obj == null) {
            obj = m35205g(interfaceC2721i);
        }
        if (obj == 0) {
            return f32853a;
        }
        if (obj instanceof Integer) {
            return interfaceC2721i.mo10365X(new C7628S(interfaceC2721i, ((Number) obj).intValue()), f32856d);
        }
        AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((InterfaceC7017W0) obj).mo33224r(interfaceC2721i);
    }
}
