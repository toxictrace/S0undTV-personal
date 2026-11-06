package p425t7;

import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: t7.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7393n {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC6123l f31949a = new InterfaceC6123l() { // from class: t7.l
        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public final Object mo103a(Object obj) {
            return AbstractC7393n.m34771d(obj);
        }
    };

    /* JADX INFO: renamed from: b */
    private static final InterfaceC6127p f31950b = new InterfaceC6127p() { // from class: t7.m
        @Override // p295f7.InterfaceC6127p
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(AbstractC7393n.m34770c(obj, obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m34770c(Object obj, Object obj2) {
        return AbstractC6232n.m30999a(obj, obj2);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC7384e m34772e(InterfaceC7384e interfaceC7384e) {
        return interfaceC7384e instanceof InterfaceC7375B ? interfaceC7384e : m34773f(interfaceC7384e, f31949a, f31950b);
    }

    /* JADX INFO: renamed from: f */
    private static final InterfaceC7384e m34773f(InterfaceC7384e interfaceC7384e, InterfaceC6123l interfaceC6123l, InterfaceC6127p interfaceC6127p) {
        if (interfaceC7384e instanceof C7383d) {
            C7383d c7383d = (C7383d) interfaceC7384e;
            if (c7383d.f31933o == interfaceC6123l && c7383d.f31934p == interfaceC6127p) {
                return interfaceC7384e;
            }
        }
        return new C7383d(interfaceC7384e, interfaceC6123l, interfaceC6127p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Object m34771d(Object obj) {
        return obj;
    }
}
