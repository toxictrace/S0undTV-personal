package p398q7;

import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;
import p443v7.AbstractC7622L;
import p443v7.AbstractC7639j;
import p443v7.C7638i;

/* JADX INFO: renamed from: q7.d0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7034d0 {
    /* JADX INFO: renamed from: a */
    public static final void m33256a(AbstractC7031c0 abstractC7031c0, int i8) {
        InterfaceC2717e interfaceC2717eMo33251c = abstractC7031c0.mo33251c();
        boolean z8 = i8 == 4;
        if (z8 || !(interfaceC2717eMo33251c instanceof C7638i) || m33257b(i8) != m33257b(abstractC7031c0.f30718p)) {
            m33259d(abstractC7031c0, interfaceC2717eMo33251c, z8);
            return;
        }
        C7638i c7638i = (C7638i) interfaceC2717eMo33251c;
        AbstractC6993K abstractC6993K = c7638i.f32875q;
        InterfaceC2721i context = c7638i.getContext();
        if (AbstractC7639j.m35259d(abstractC6993K, context)) {
            AbstractC7639j.m35258c(abstractC6993K, context, abstractC7031c0);
        } else {
            m33260e(abstractC7031c0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m33257b(int i8) {
        return i8 == 1 || i8 == 2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m33258c(int i8) {
        return i8 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static final void m33259d(AbstractC7031c0 abstractC7031c0, InterfaceC2717e interfaceC2717e, boolean z8) {
        Object objMo33253e;
        Object objMo33255g = abstractC7031c0.mo33255g();
        Throwable thMo33252d = abstractC7031c0.mo33252d(objMo33255g);
        if (thMo33252d != null) {
            C2283o.a aVar = C2283o.f9622o;
            objMo33253e = AbstractC2284p.m10702a(thMo33252d);
        } else {
            C2283o.a aVar2 = C2283o.f9622o;
            objMo33253e = abstractC7031c0.mo33253e(objMo33255g);
        }
        Object objM10694b = C2283o.m10694b(objMo33253e);
        if (!z8) {
            interfaceC2717e.resumeWith(objM10694b);
            return;
        }
        AbstractC6232n.m31001c(interfaceC2717e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C7638i c7638i = (C7638i) interfaceC2717e;
        InterfaceC2717e interfaceC2717e2 = c7638i.f32876r;
        Object obj = c7638i.f32878t;
        InterfaceC2721i context = interfaceC2717e2.getContext();
        Object objM35207i = AbstractC7622L.m35207i(context, obj);
        C7035d1 c7035d1M33173m = objM35207i != AbstractC7622L.f32853a ? AbstractC6989I.m33173m(interfaceC2717e2, context, objM35207i) : null;
        try {
            c7638i.f32876r.resumeWith(objM10694b);
            C2267A c2267a = C2267A.f9604a;
        } finally {
            if (c7035d1M33173m == null || c7035d1M33173m.m33263X0()) {
                AbstractC7622L.m35204f(context, objM35207i);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static final void m33260e(AbstractC7031c0 abstractC7031c0) {
        AbstractC7055l0 abstractC7055l0M33231b = C7021Y0.f30711a.m33231b();
        if (abstractC7055l0M33231b.m33304q1()) {
            abstractC7055l0M33231b.m33301m1(abstractC7031c0);
            return;
        }
        abstractC7055l0M33231b.m33303o1(true);
        try {
            m33259d(abstractC7031c0, abstractC7031c0.mo33251c(), true);
            do {
            } while (abstractC7055l0M33231b.m33307t1());
        } catch (Throwable th) {
            try {
                abstractC7031c0.m33254f(th);
            } finally {
                abstractC7055l0M33231b.m33300j1(true);
            }
        }
    }
}
