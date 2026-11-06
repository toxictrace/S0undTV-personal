package p398q7;

import java.util.concurrent.CancellationException;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;

/* JADX INFO: renamed from: q7.B0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6976B0 extends InterfaceC2721i.b {

    /* JADX INFO: renamed from: l */
    public static final b f30661l = b.f30662n;

    /* JADX INFO: renamed from: q7.B0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m33052a(InterfaceC6976B0 interfaceC6976B0, CancellationException cancellationException, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i8 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC6976B0.mo33050m(cancellationException);
        }

        /* JADX INFO: renamed from: b */
        public static Object m33053b(InterfaceC6976B0 interfaceC6976B0, Object obj, InterfaceC6127p interfaceC6127p) {
            return InterfaceC2721i.b.a.m12803a(interfaceC6976B0, obj, interfaceC6127p);
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC2721i.b m33054c(InterfaceC6976B0 interfaceC6976B0, InterfaceC2721i.c cVar) {
            return InterfaceC2721i.b.a.m12804b(interfaceC6976B0, cVar);
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC2721i m33055d(InterfaceC6976B0 interfaceC6976B0, InterfaceC2721i.c cVar) {
            return InterfaceC2721i.b.a.m12805c(interfaceC6976B0, cVar);
        }

        /* JADX INFO: renamed from: e */
        public static InterfaceC2721i m33056e(InterfaceC6976B0 interfaceC6976B0, InterfaceC2721i interfaceC2721i) {
            return InterfaceC2721i.b.a.m12806d(interfaceC6976B0, interfaceC2721i);
        }
    }

    /* JADX INFO: renamed from: q7.B0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC2721i.c {

        /* JADX INFO: renamed from: n */
        static final /* synthetic */ b f30662n = new b();

        private b() {
        }
    }

    /* JADX INFO: renamed from: A0 */
    InterfaceC7072u mo33045A0(InterfaceC7076w interfaceC7076w);

    /* JADX INFO: renamed from: J */
    InterfaceC7046h0 mo33046J(boolean z8, boolean z9, InterfaceC6123l interfaceC6123l);

    /* JADX INFO: renamed from: V */
    CancellationException mo33047V();

    /* JADX INFO: renamed from: a */
    boolean mo33048a();

    boolean isCancelled();

    /* JADX INFO: renamed from: k */
    boolean mo33049k();

    /* JADX INFO: renamed from: m */
    void mo33050m(CancellationException cancellationException);

    boolean start();

    /* JADX INFO: renamed from: y0 */
    InterfaceC7046h0 mo33051y0(InterfaceC6123l interfaceC6123l);
}
