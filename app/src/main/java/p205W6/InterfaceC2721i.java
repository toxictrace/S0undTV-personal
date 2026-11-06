package p205W6;

import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W6.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2721i {

    /* JADX INFO: renamed from: W6.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: b */
        public static InterfaceC2721i m12801b(InterfaceC2721i interfaceC2721i, InterfaceC2721i interfaceC2721i2) {
            AbstractC6232n.m31003e(interfaceC2721i2, "context");
            return interfaceC2721i2 == C2722j.f11421n ? interfaceC2721i : (InterfaceC2721i) interfaceC2721i2.mo10365X(interfaceC2721i, new InterfaceC6127p() { // from class: W6.h
                @Override // p295f7.InterfaceC6127p
                public final Object invoke(Object obj, Object obj2) {
                    return InterfaceC2721i.a.m12802c((InterfaceC2721i) obj, (InterfaceC2721i.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static InterfaceC2721i m12802c(InterfaceC2721i interfaceC2721i, b bVar) {
            AbstractC6232n.m31003e(interfaceC2721i, "acc");
            AbstractC6232n.m31003e(bVar, "element");
            InterfaceC2721i interfaceC2721iMo10366Y = interfaceC2721i.mo10366Y(bVar.getKey());
            C2722j c2722j = C2722j.f11421n;
            if (interfaceC2721iMo10366Y == c2722j) {
                return bVar;
            }
            InterfaceC2718f.b bVar2 = InterfaceC2718f.f11419a;
            InterfaceC2718f interfaceC2718f = (InterfaceC2718f) interfaceC2721iMo10366Y.mo10367c(bVar2);
            if (interfaceC2718f == null) {
                return new C2716d(interfaceC2721iMo10366Y, bVar);
            }
            InterfaceC2721i interfaceC2721iMo10366Y2 = interfaceC2721iMo10366Y.mo10366Y(bVar2);
            return interfaceC2721iMo10366Y2 == c2722j ? new C2716d(bVar, interfaceC2718f) : new C2716d(new C2716d(interfaceC2721iMo10366Y2, bVar), interfaceC2718f);
        }
    }

    /* JADX INFO: renamed from: W6.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b extends InterfaceC2721i {

        /* JADX INFO: renamed from: W6.i$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            /* JADX INFO: renamed from: a */
            public static Object m12803a(b bVar, Object obj, InterfaceC6127p interfaceC6127p) {
                AbstractC6232n.m31003e(interfaceC6127p, "operation");
                return interfaceC6127p.invoke(obj, bVar);
            }

            /* JADX INFO: renamed from: b */
            public static b m12804b(b bVar, c cVar) {
                AbstractC6232n.m31003e(cVar, "key");
                if (!AbstractC6232n.m30999a(bVar.getKey(), cVar)) {
                    return null;
                }
                AbstractC6232n.m31001c(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            /* JADX INFO: renamed from: c */
            public static InterfaceC2721i m12805c(b bVar, c cVar) {
                AbstractC6232n.m31003e(cVar, "key");
                return AbstractC6232n.m30999a(bVar.getKey(), cVar) ? C2722j.f11421n : bVar;
            }

            /* JADX INFO: renamed from: d */
            public static InterfaceC2721i m12806d(b bVar, InterfaceC2721i interfaceC2721i) {
                AbstractC6232n.m31003e(interfaceC2721i, "context");
                return a.m12801b(bVar, interfaceC2721i);
            }
        }

        @Override // p205W6.InterfaceC2721i
        /* JADX INFO: renamed from: c */
        b mo10367c(c cVar);

        c getKey();
    }

    /* JADX INFO: renamed from: W6.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
    }

    /* JADX INFO: renamed from: W0 */
    InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i);

    /* JADX INFO: renamed from: X */
    Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p);

    /* JADX INFO: renamed from: Y */
    InterfaceC2721i mo10366Y(c cVar);

    /* JADX INFO: renamed from: c */
    b mo10367c(c cVar);
}
