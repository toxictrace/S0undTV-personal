package p443v7;

import java.util.concurrent.CancellationException;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p398q7.AbstractC6981E;
import p398q7.AbstractC6989I;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7055l0;
import p398q7.C7021Y0;
import p398q7.C7025a0;
import p398q7.C7035d1;
import p398q7.InterfaceC6976B0;

/* JADX INFO: renamed from: v7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7639j {

    /* JADX INFO: renamed from: a */
    private static final C7615E f32879a = new C7615E("UNDEFINED");

    /* JADX INFO: renamed from: b */
    public static final C7615E f32880b = new C7615E("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: b */
    public static final void m35257b(InterfaceC2717e interfaceC2717e, Object obj) {
        if (!(interfaceC2717e instanceof C7638i)) {
            interfaceC2717e.resumeWith(obj);
            return;
        }
        C7638i c7638i = (C7638i) interfaceC2717e;
        Object objM33065b = AbstractC6981E.m33065b(obj);
        if (m35259d(c7638i.f32875q, c7638i.getContext())) {
            c7638i.f32877s = objM33065b;
            c7638i.f30718p = 1;
            m35258c(c7638i.f32875q, c7638i.getContext(), c7638i);
            return;
        }
        AbstractC7055l0 abstractC7055l0M33231b = C7021Y0.f30711a.m33231b();
        if (abstractC7055l0M33231b.m33304q1()) {
            c7638i.f32877s = objM33065b;
            c7638i.f30718p = 1;
            abstractC7055l0M33231b.m33301m1(c7638i);
            return;
        }
        abstractC7055l0M33231b.m33303o1(true);
        try {
            InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) c7638i.getContext().mo10367c(InterfaceC6976B0.f30661l);
            if (interfaceC6976B0 == null || interfaceC6976B0.mo33048a()) {
                InterfaceC2717e interfaceC2717e2 = c7638i.f32876r;
                Object obj2 = c7638i.f32878t;
                InterfaceC2721i context = interfaceC2717e2.getContext();
                Object objM35207i = AbstractC7622L.m35207i(context, obj2);
                C7035d1 c7035d1M33173m = objM35207i != AbstractC7622L.f32853a ? AbstractC6989I.m33173m(interfaceC2717e2, context, objM35207i) : null;
                try {
                    c7638i.f32876r.resumeWith(obj);
                    C2267A c2267a = C2267A.f9604a;
                    if (c7035d1M33173m == null || c7035d1M33173m.m33263X0()) {
                        AbstractC7622L.m35204f(context, objM35207i);
                    }
                } catch (Throwable th) {
                    if (c7035d1M33173m == null || c7035d1M33173m.m33263X0()) {
                        AbstractC7622L.m35204f(context, objM35207i);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionMo33047V = interfaceC6976B0.mo33047V();
                c7638i.mo33250b(objM33065b, cancellationExceptionMo33047V);
                C2283o.a aVar = C2283o.f9622o;
                c7638i.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(cancellationExceptionMo33047V)));
            }
            while (abstractC7055l0M33231b.m33307t1()) {
            }
        } catch (Throwable th2) {
            try {
                c7638i.m33254f(th2);
            } finally {
                abstractC7055l0M33231b.m33300j1(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m35258c(AbstractC6993K abstractC6993K, InterfaceC2721i interfaceC2721i, Runnable runnable) {
        try {
            abstractC6993K.mo21992d1(interfaceC2721i, runnable);
        } catch (Throwable th) {
            throw new C7025a0(th, abstractC6993K, interfaceC2721i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m35259d(AbstractC6993K abstractC6993K, InterfaceC2721i interfaceC2721i) throws C7025a0 {
        try {
            return abstractC6993K.mo21993f1(interfaceC2721i);
        } catch (Throwable th) {
            throw new C7025a0(th, abstractC6993K, interfaceC2721i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m35260e(C7638i c7638i) {
        C2267A c2267a = C2267A.f9604a;
        AbstractC7055l0 abstractC7055l0M33231b = C7021Y0.f30711a.m33231b();
        if (abstractC7055l0M33231b.m33305r1()) {
            return false;
        }
        if (abstractC7055l0M33231b.m33304q1()) {
            c7638i.f32877s = c2267a;
            c7638i.f30718p = 1;
            abstractC7055l0M33231b.m33301m1(c7638i);
            return true;
        }
        abstractC7055l0M33231b.m33303o1(true);
        try {
            c7638i.run();
            do {
            } while (abstractC7055l0M33231b.m33307t1());
        } catch (Throwable th) {
            try {
                c7638i.m33254f(th);
            } finally {
                abstractC7055l0M33231b.m33300j1(true);
            }
        }
        return false;
    }
}
