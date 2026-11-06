package p452w7;

import kotlin.coroutines.jvm.internal.AbstractC6550a;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.AbstractC2284p;
import p160R6.C2272d;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6218F;
import p398q7.AbstractC6990I0;
import p398q7.C6977C;
import p398q7.C7023Z0;
import p398q7.C7025a0;
import p443v7.AbstractC7622L;
import p443v7.C7611A;

/* JADX INFO: renamed from: w7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7736b {
    /* JADX INFO: renamed from: a */
    private static final Void m35624a(C7611A c7611a, C7025a0 c7025a0) throws Throwable {
        c7611a.m33137m0(new C6977C(c7025a0.getCause(), false, 2, null));
        throw c7025a0.getCause();
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m35625b(C7611A c7611a, Throwable th) {
        return ((th instanceof C7023Z0) && ((C7023Z0) th).f30713n == c7611a) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static final void m35626c(InterfaceC6127p interfaceC6127p, Object obj, InterfaceC2717e interfaceC2717e) {
        InterfaceC2717e interfaceC2717eM32028a = AbstractC6557h.m32028a(interfaceC2717e);
        try {
            InterfaceC2721i context = interfaceC2717eM32028a.getContext();
            Object objM35207i = AbstractC7622L.m35207i(context, null);
            try {
                AbstractC6557h.m32029b(interfaceC2717eM32028a);
                Object objD = !(interfaceC6127p instanceof AbstractC6550a) ? AbstractC2870b.m13421d(interfaceC6127p, obj, interfaceC2717eM32028a) : ((InterfaceC6127p) AbstractC6218F.m30968a(interfaceC6127p, 2)).invoke(obj, interfaceC2717eM32028a);
                AbstractC7622L.m35204f(context, objM35207i);
                if (objD != AbstractC2870b.m13422e()) {
                    interfaceC2717eM32028a.resumeWith(C2283o.m10694b(objD));
                }
            } catch (Throwable th) {
                AbstractC7622L.m35204f(context, objM35207i);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof C7025a0) {
                th = ((C7025a0) th).getCause();
            }
            C2283o.a aVar = C2283o.f9622o;
            interfaceC2717eM32028a.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(th)));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Object m35627d(C7611A c7611a, Object obj, InterfaceC6127p interfaceC6127p) {
        return m35629f(c7611a, true, obj, interfaceC6127p);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m35628e(C7611A c7611a, Object obj, InterfaceC6127p interfaceC6127p) {
        return m35629f(c7611a, false, obj, interfaceC6127p);
    }

    /* JADX INFO: renamed from: f */
    private static final Object m35629f(C7611A c7611a, boolean z8, Object obj, InterfaceC6127p interfaceC6127p) throws Throwable {
        Object c6977c;
        try {
            c6977c = !(interfaceC6127p instanceof AbstractC6550a) ? AbstractC2870b.m13421d(interfaceC6127p, obj, c7611a) : ((InterfaceC6127p) AbstractC6218F.m30968a(interfaceC6127p, 2)).invoke(obj, c7611a);
        } catch (C7025a0 e9) {
            m35624a(c7611a, e9);
            throw new C2272d();
        } catch (Throwable th) {
            c6977c = new C6977C(th, false, 2, null);
        }
        if (c6977c == AbstractC2870b.m13422e()) {
            return AbstractC2870b.m13422e();
        }
        Object objM33138n0 = c7611a.m33138n0(c6977c);
        if (objM33138n0 == AbstractC6990I0.f30682b) {
            return AbstractC2870b.m13422e();
        }
        c7611a.mo33262V0();
        if (!(objM33138n0 instanceof C6977C)) {
            return AbstractC6990I0.m33181h(objM33138n0);
        }
        if (z8 || m35625b(c7611a, ((C6977C) objM33138n0).f30664a)) {
            throw ((C6977C) objM33138n0).f30664a;
        }
        if (c6977c instanceof C6977C) {
            throw ((C6977C) c6977c).f30664a;
        }
        return c6977c;
    }
}
