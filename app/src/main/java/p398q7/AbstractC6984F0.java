package p398q7;

import java.util.concurrent.CancellationException;
import p160R6.C2267A;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6230l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: q7.F0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC6984F0 {

    /* JADX INFO: renamed from: q7.F0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class a extends AbstractC6230l implements InterfaceC6123l {
        a(Object obj) {
            super(1, obj, AbstractC6986G0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m33083n((Throwable) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: n */
        public final void m33083n(Throwable th) {
            ((AbstractC6986G0) this.f27864o).mo33040x(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6973A m33075a(InterfaceC6976B0 interfaceC6976B0) {
        return new C6980D0(interfaceC6976B0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC6973A m33076b(InterfaceC6976B0 interfaceC6976B0, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            interfaceC6976B0 = null;
        }
        return AbstractC6982E0.m33067a(interfaceC6976B0);
    }

    /* JADX INFO: renamed from: c */
    public static final void m33077c(InterfaceC2721i interfaceC2721i, CancellationException cancellationException) {
        InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) interfaceC2721i.mo10367c(InterfaceC6976B0.f30661l);
        if (interfaceC6976B0 != null) {
            interfaceC6976B0.mo33050m(cancellationException);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC7046h0 m33078d(InterfaceC6976B0 interfaceC6976B0, InterfaceC7046h0 interfaceC7046h0) {
        return m33082h(interfaceC6976B0, false, new C7051j0(interfaceC7046h0), 1, null);
    }

    /* JADX INFO: renamed from: e */
    public static final void m33079e(InterfaceC2721i interfaceC2721i) {
        InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) interfaceC2721i.mo10367c(InterfaceC6976B0.f30661l);
        if (interfaceC6976B0 != null) {
            AbstractC6982E0.m33072f(interfaceC6976B0);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m33080f(InterfaceC6976B0 interfaceC6976B0) {
        if (!interfaceC6976B0.mo33048a()) {
            throw interfaceC6976B0.mo33047V();
        }
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC7046h0 m33081g(InterfaceC6976B0 interfaceC6976B0, boolean z8, AbstractC6986G0 abstractC6986G0) {
        return interfaceC6976B0 instanceof C6988H0 ? ((C6988H0) interfaceC6976B0).m33135i0(z8, abstractC6986G0) : interfaceC6976B0.mo33046J(abstractC6986G0.mo33039w(), z8, new a(abstractC6986G0));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC7046h0 m33082h(InterfaceC6976B0 interfaceC6976B0, boolean z8, AbstractC6986G0 abstractC6986G0, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = true;
        }
        return AbstractC6982E0.m33073g(interfaceC6976B0, z8, abstractC6986G0);
    }
}
