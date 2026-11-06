package p443v7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.InterfaceC6554e;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;
import p398q7.AbstractC6981E;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7010T;
import p398q7.AbstractC7031c0;
import p398q7.AbstractC7055l0;
import p398q7.C7021Y0;
import p398q7.C7062p;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: v7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7638i extends AbstractC7031c0 implements InterfaceC6554e, InterfaceC2717e {

    /* JADX INFO: renamed from: u */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32874u = AtomicReferenceFieldUpdater.newUpdater(C7638i.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: q */
    public final AbstractC6993K f32875q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC2717e f32876r;

    /* JADX INFO: renamed from: s */
    public Object f32877s;

    /* JADX INFO: renamed from: t */
    public final Object f32878t;

    public C7638i(AbstractC6993K abstractC6993K, InterfaceC2717e interfaceC2717e) {
        super(-1);
        this.f32875q = abstractC6993K;
        this.f32876r = interfaceC2717e;
        this.f32877s = AbstractC7639j.f32879a;
        this.f32878t = AbstractC7622L.m35205g(getContext());
    }

    /* JADX INFO: renamed from: m */
    private final C7062p m35247m() {
        Object obj = f32874u.get(this);
        if (obj instanceof C7062p) {
            return (C7062p) obj;
        }
        return null;
    }

    @Override // p398q7.AbstractC7031c0
    /* JADX INFO: renamed from: g */
    public Object mo33255g() {
        Object obj = this.f32877s;
        this.f32877s = AbstractC7639j.f32879a;
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC6554e
    public InterfaceC6554e getCallerFrame() {
        InterfaceC2717e interfaceC2717e = this.f32876r;
        if (interfaceC2717e instanceof InterfaceC6554e) {
            return (InterfaceC6554e) interfaceC2717e;
        }
        return null;
    }

    @Override // p205W6.InterfaceC2717e
    public InterfaceC2721i getContext() {
        return this.f32876r.getContext();
    }

    /* JADX INFO: renamed from: h */
    public final void m35249h() {
        while (f32874u.get(this) == AbstractC7639j.f32880b) {
        }
    }

    /* JADX INFO: renamed from: i */
    public final C7062p m35250i() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32874u;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f32874u.set(this, AbstractC7639j.f32880b);
                return null;
            }
            if (obj instanceof C7062p) {
                if (AbstractC3437b.m15612a(f32874u, this, obj, AbstractC7639j.f32880b)) {
                    return (C7062p) obj;
                }
            } else if (obj != AbstractC7639j.f32880b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m35251j(InterfaceC2721i interfaceC2721i, Object obj) {
        this.f32877s = obj;
        this.f30718p = 1;
        this.f32875q.mo33183e1(interfaceC2721i, this);
    }

    @Override // p205W6.InterfaceC2717e
    public void resumeWith(Object obj) {
        Object objM33065b = AbstractC6981E.m33065b(obj);
        if (AbstractC7639j.m35259d(this.f32875q, getContext())) {
            this.f32877s = objM33065b;
            this.f30718p = 0;
            AbstractC7639j.m35258c(this.f32875q, getContext(), this);
            return;
        }
        AbstractC7055l0 abstractC7055l0M33231b = C7021Y0.f30711a.m33231b();
        if (abstractC7055l0M33231b.m33304q1()) {
            this.f32877s = objM33065b;
            this.f30718p = 0;
            abstractC7055l0M33231b.m33301m1(this);
            return;
        }
        abstractC7055l0M33231b.m33303o1(true);
        try {
            InterfaceC2721i context = getContext();
            Object objM35207i = AbstractC7622L.m35207i(context, this.f32878t);
            try {
                this.f32876r.resumeWith(obj);
                C2267A c2267a = C2267A.f9604a;
                AbstractC7622L.m35204f(context, objM35207i);
                while (abstractC7055l0M33231b.m33307t1()) {
                }
            } catch (Throwable th) {
                AbstractC7622L.m35204f(context, objM35207i);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m33254f(th2);
            } finally {
                abstractC7055l0M33231b.m33300j1(true);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m35252t() {
        return f32874u.get(this) != null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f32875q + ", " + AbstractC7010T.m33206c(this.f32876r) + ']';
    }

    /* JADX INFO: renamed from: u */
    public final boolean m35253u(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32874u;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C7615E c7615e = AbstractC7639j.f32880b;
            if (AbstractC6232n.m30999a(obj, c7615e)) {
                if (AbstractC3437b.m15612a(f32874u, this, c7615e, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (AbstractC3437b.m15612a(f32874u, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m35254v() {
        m35249h();
        C7062p c7062pM35247m = m35247m();
        if (c7062pM35247m != null) {
            c7062pM35247m.m33374u();
        }
    }

    /* JADX INFO: renamed from: x */
    public final Throwable m35255x(InterfaceC7058n interfaceC7058n) {
        C7615E c7615e;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32874u;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c7615e = AbstractC7639j.f32880b;
            if (obj != c7615e) {
                if (obj instanceof Throwable) {
                    if (AbstractC3437b.m15612a(f32874u, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!AbstractC3437b.m15612a(f32874u, this, c7615e, interfaceC7058n));
        return null;
    }

    @Override // p398q7.AbstractC7031c0
    /* JADX INFO: renamed from: c */
    public InterfaceC2717e mo33251c() {
        return this;
    }
}
