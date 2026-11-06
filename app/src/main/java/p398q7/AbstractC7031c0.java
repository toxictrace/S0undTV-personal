package p398q7;

import java.util.concurrent.CancellationException;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;
import p443v7.AbstractC7622L;
import p443v7.C7638i;
import p461x7.AbstractRunnableC7822h;

/* JADX INFO: renamed from: q7.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7031c0 extends AbstractRunnableC7822h {

    /* JADX INFO: renamed from: p */
    public int f30718p;

    public AbstractC7031c0(int i8) {
        this.f30718p = i8;
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC2717e mo33251c();

    /* JADX INFO: renamed from: d */
    public Throwable mo33252d(Object obj) {
        C6977C c6977c = obj instanceof C6977C ? (C6977C) obj : null;
        if (c6977c != null) {
            return c6977c.f30664a;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m33254f(Throwable th) {
        AbstractC6997M.m33191a(mo33251c().getContext(), new C7008S("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo33255g();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC2717e interfaceC2717eMo33251c = mo33251c();
            AbstractC6232n.m31001c(interfaceC2717eMo33251c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C7638i c7638i = (C7638i) interfaceC2717eMo33251c;
            InterfaceC2717e interfaceC2717e = c7638i.f32876r;
            Object obj = c7638i.f32878t;
            InterfaceC2721i context = interfaceC2717e.getContext();
            Object objM35207i = AbstractC7622L.m35207i(context, obj);
            InterfaceC6976B0 interfaceC6976B0 = null;
            C7035d1 c7035d1M33173m = objM35207i != AbstractC7622L.f32853a ? AbstractC6989I.m33173m(interfaceC2717e, context, objM35207i) : null;
            try {
                InterfaceC2721i context2 = interfaceC2717e.getContext();
                Object objMo33255g = mo33255g();
                Throwable thMo33252d = mo33252d(objMo33255g);
                if (thMo33252d == null && AbstractC7034d0.m33257b(this.f30718p)) {
                    interfaceC6976B0 = (InterfaceC6976B0) context2.mo10367c(InterfaceC6976B0.f30661l);
                }
                if (interfaceC6976B0 != null && !interfaceC6976B0.mo33048a()) {
                    CancellationException cancellationExceptionMo33047V = interfaceC6976B0.mo33047V();
                    mo33250b(objMo33255g, cancellationExceptionMo33047V);
                    C2283o.a aVar = C2283o.f9622o;
                    interfaceC2717e.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(cancellationExceptionMo33047V)));
                } else if (thMo33252d != null) {
                    C2283o.a aVar2 = C2283o.f9622o;
                    interfaceC2717e.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(thMo33252d)));
                } else {
                    C2283o.a aVar3 = C2283o.f9622o;
                    interfaceC2717e.resumeWith(C2283o.m10694b(mo33253e(objMo33255g)));
                }
                C2267A c2267a = C2267A.f9604a;
            } finally {
                if (c7035d1M33173m == null || c7035d1M33173m.m33263X0()) {
                    AbstractC7622L.m35204f(context, objM35207i);
                }
            }
        } catch (C7025a0 e9) {
            AbstractC6997M.m33191a(mo33251c().getContext(), e9.getCause());
        } catch (Throwable th) {
            m33254f(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public Object mo33253e(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public void mo33250b(Object obj, Throwable th) {
    }
}
