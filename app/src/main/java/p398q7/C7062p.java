package p398q7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.InterfaceC6554e;
import p160R6.C2267A;
import p160R6.C2272d;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6232n;
import p443v7.AbstractC7612B;
import p443v7.C7615E;
import p443v7.C7638i;

/* JADX INFO: renamed from: q7.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7062p extends AbstractC7031c0 implements InterfaceC7058n, InterfaceC6554e, InterfaceC7041f1 {

    /* JADX INFO: renamed from: s */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30759s = AtomicIntegerFieldUpdater.newUpdater(C7062p.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30760t = AtomicReferenceFieldUpdater.newUpdater(C7062p.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: u */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30761u = AtomicReferenceFieldUpdater.newUpdater(C7062p.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: q */
    private final InterfaceC2717e f30762q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC2721i f30763r;

    public C7062p(InterfaceC2717e interfaceC2717e, int i8) {
        super(i8);
        this.f30762q = interfaceC2717e;
        this.f30763r = interfaceC2717e.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C7033d.f30720a;
    }

    /* JADX INFO: renamed from: C */
    private final String m33342C() {
        Object objM33364B = m33364B();
        if (objM33364B instanceof InterfaceC7004P0) {
            return "Active";
        }
        return objM33364B instanceof C7068s ? "Cancelled" : "Completed";
    }

    /* JADX INFO: renamed from: H */
    private final InterfaceC7046h0 m33346H() {
        InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) getContext().mo10367c(InterfaceC6976B0.f30661l);
        if (interfaceC6976B0 == null) {
            return null;
        }
        InterfaceC7046h0 interfaceC7046h0M33082h = AbstractC6984F0.m33082h(interfaceC6976B0, false, new C7070t(this), 1, null);
        AbstractC3437b.m15612a(f30761u, this, null, interfaceC7046h0M33082h);
        return interfaceC7046h0M33082h;
    }

    /* JADX INFO: renamed from: I */
    private final void m33347I(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30760t;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C7033d) {
                if (AbstractC3437b.m15612a(f30760t, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof InterfaceC7056m) || (obj2 instanceof AbstractC7612B)) {
                m33349L(obj, obj2);
            } else {
                if (obj2 instanceof C6977C) {
                    C6977C c6977c = (C6977C) obj2;
                    if (!c6977c.m33059c()) {
                        m33349L(obj, obj2);
                    }
                    if (obj2 instanceof C7068s) {
                        Throwable th = c6977c.f30664a;
                        if (obj instanceof InterfaceC7056m) {
                            m33372j((InterfaceC7056m) obj, th);
                            return;
                        } else {
                            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m33358r((AbstractC7612B) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof C6975B) {
                    C6975B c6975b = (C6975B) obj2;
                    if (c6975b.f30657b != null) {
                        m33349L(obj, obj2);
                    }
                    if (obj instanceof AbstractC7612B) {
                        return;
                    }
                    AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC7056m interfaceC7056m = (InterfaceC7056m) obj;
                    if (c6975b.m33043c()) {
                        m33372j(interfaceC7056m, c6975b.f30660e);
                        return;
                    } else {
                        if (AbstractC3437b.m15612a(f30760t, this, obj2, C6975B.m33041b(c6975b, null, interfaceC7056m, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof AbstractC7612B) {
                        return;
                    }
                    AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (AbstractC3437b.m15612a(f30760t, this, obj2, new C6975B(obj2, (InterfaceC7056m) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: K */
    private final boolean m33348K() {
        if (!AbstractC7034d0.m33258c(this.f30718p)) {
            return false;
        }
        InterfaceC2717e interfaceC2717e = this.f30762q;
        AbstractC6232n.m31001c(interfaceC2717e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C7638i) interfaceC2717e).m35252t();
    }

    /* JADX INFO: renamed from: L */
    private final void m33349L(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final C2267A m33350R(InterfaceC6123l interfaceC6123l, Throwable th, Object obj, InterfaceC2721i interfaceC2721i) {
        interfaceC6123l.mo103a(th);
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ void m33351T(C7062p c7062p, Object obj, int i8, InterfaceC6128q interfaceC6128q, int i9, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i9 & 4) != 0) {
            interfaceC6128q = null;
        }
        c7062p.m33371S(obj, i8, interfaceC6128q);
    }

    /* JADX INFO: renamed from: U */
    private final Object m33352U(InterfaceC7004P0 interfaceC7004P0, Object obj, int i8, InterfaceC6128q interfaceC6128q, Object obj2) {
        if (obj instanceof C6977C) {
            return obj;
        }
        if ((AbstractC7034d0.m33257b(i8) || obj2 != null) && !(interfaceC6128q == null && !(interfaceC7004P0 instanceof InterfaceC7056m) && obj2 == null)) {
            return new C6975B(obj, interfaceC7004P0 instanceof InterfaceC7056m ? (InterfaceC7056m) interfaceC7004P0 : null, interfaceC6128q, obj2, null, 16, null);
        }
        return obj;
    }

    /* JADX INFO: renamed from: V */
    private final boolean m33353V() {
        int i8;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f30759s;
        do {
            i8 = atomicIntegerFieldUpdater.get(this);
            int i9 = i8 >> 29;
            if (i9 != 0) {
                if (i9 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f30759s.compareAndSet(this, i8, 1073741824 + (536870911 & i8)));
        return true;
    }

    /* JADX INFO: renamed from: W */
    private final C7615E m33354W(Object obj, Object obj2, InterfaceC6128q interfaceC6128q) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30760t;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC7004P0)) {
                Object obj4 = obj2;
                if ((obj3 instanceof C6975B) && obj4 != null && ((C6975B) obj3).f30659d == obj4) {
                    return AbstractC7064q.f30766a;
                }
                return null;
            }
            Object obj5 = obj;
            Object obj6 = obj2;
            InterfaceC6128q interfaceC6128q2 = interfaceC6128q;
            if (AbstractC3437b.m15612a(f30760t, this, obj3, m33352U((InterfaceC7004P0) obj3, obj5, this.f30718p, interfaceC6128q2, obj6))) {
                m33360v();
                return AbstractC7064q.f30766a;
            }
            obj = obj5;
            interfaceC6128q = interfaceC6128q2;
            obj2 = obj6;
        }
    }

    /* JADX INFO: renamed from: X */
    private final boolean m33355X() {
        int i8;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f30759s;
        do {
            i8 = atomicIntegerFieldUpdater.get(this);
            int i9 = i8 >> 29;
            if (i9 != 0) {
                if (i9 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f30759s.compareAndSet(this, i8, 536870912 + (536870911 & i8)));
        return true;
    }

    /* JADX INFO: renamed from: i */
    private final Void m33357i(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    /* JADX INFO: renamed from: r */
    private final void m33358r(AbstractC7612B abstractC7612B, Throwable th) {
        int i8 = f30759s.get(this) & 536870911;
        if (i8 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC7612B.mo34279s(i8, th, getContext());
        } catch (Throwable th2) {
            AbstractC6997M.m33191a(getContext(), new C6979D("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: t */
    private final boolean m33359t(Throwable th) {
        if (!m33348K()) {
            return false;
        }
        InterfaceC2717e interfaceC2717e = this.f30762q;
        AbstractC6232n.m31001c(interfaceC2717e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C7638i) interfaceC2717e).m35253u(th);
    }

    /* JADX INFO: renamed from: v */
    private final void m33360v() {
        if (m33348K()) {
            return;
        }
        m33374u();
    }

    /* JADX INFO: renamed from: x */
    private final void m33361x(int i8) {
        if (m33353V()) {
            return;
        }
        AbstractC7034d0.m33256a(this, i8);
    }

    /* JADX INFO: renamed from: z */
    private final InterfaceC7046h0 m33362z() {
        return (InterfaceC7046h0) f30761u.get(this);
    }

    /* JADX INFO: renamed from: A */
    public final Object m33363A() {
        InterfaceC6976B0 interfaceC6976B0;
        boolean zM33348K = m33348K();
        if (m33355X()) {
            if (m33362z() == null) {
                m33346H();
            }
            if (zM33348K) {
                m33368O();
            }
            return AbstractC2870b.m13422e();
        }
        if (zM33348K) {
            m33368O();
        }
        Object objM33364B = m33364B();
        if (objM33364B instanceof C6977C) {
            throw ((C6977C) objM33364B).f30664a;
        }
        if (!AbstractC7034d0.m33257b(this.f30718p) || (interfaceC6976B0 = (InterfaceC6976B0) getContext().mo10367c(InterfaceC6976B0.f30661l)) == null || interfaceC6976B0.mo33048a()) {
            return mo33253e(objM33364B);
        }
        CancellationException cancellationExceptionMo33047V = interfaceC6976B0.mo33047V();
        mo33250b(objM33364B, cancellationExceptionMo33047V);
        throw cancellationExceptionMo33047V;
    }

    /* JADX INFO: renamed from: B */
    public final Object m33364B() {
        return f30760t.get(this);
    }

    /* JADX INFO: renamed from: G */
    public void m33365G() {
        InterfaceC7046h0 interfaceC7046h0M33346H = m33346H();
        if (interfaceC7046h0M33346H != null && mo33331k()) {
            interfaceC7046h0M33346H.mo13619j();
            f30761u.set(this, C7002O0.f30696n);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m33366J(InterfaceC7056m interfaceC7056m) {
        m33347I(interfaceC7056m);
    }

    /* JADX INFO: renamed from: M */
    protected String mo33145M() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: N */
    public final void m33367N(Throwable th) {
        if (m33359t(th)) {
            return;
        }
        mo33337s(th);
        m33360v();
    }

    /* JADX INFO: renamed from: O */
    public final void m33368O() {
        Throwable thM35255x;
        InterfaceC2717e interfaceC2717e = this.f30762q;
        C7638i c7638i = interfaceC2717e instanceof C7638i ? (C7638i) interfaceC2717e : null;
        if (c7638i == null || (thM35255x = c7638i.m35255x(this)) == null) {
            return;
        }
        m33374u();
        mo33337s(thM35255x);
    }

    /* JADX INFO: renamed from: P */
    public final boolean m33369P() {
        Object obj = f30760t.get(this);
        if ((obj instanceof C6975B) && ((C6975B) obj).f30659d != null) {
            m33374u();
            return false;
        }
        f30759s.set(this, 536870911);
        f30760t.set(this, C7033d.f30720a);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m33370Q(Object obj, final InterfaceC6123l interfaceC6123l) {
        m33371S(obj, this.f30718p, interfaceC6123l != null ? new InterfaceC6128q() { // from class: q7.o
            @Override // p295f7.InterfaceC6128q
            /* JADX INFO: renamed from: e */
            public final Object mo2553e(Object obj2, Object obj3, Object obj4) {
                return C7062p.m33350R(interfaceC6123l, (Throwable) obj2, obj3, (InterfaceC2721i) obj4);
            }
        } : null);
    }

    /* JADX INFO: renamed from: S */
    public final void m33371S(Object obj, int i8, InterfaceC6128q interfaceC6128q) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30760t;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC7004P0)) {
                Object obj3 = obj;
                InterfaceC6128q interfaceC6128q2 = interfaceC6128q;
                if (obj2 instanceof C7068s) {
                    C7068s c7068s = (C7068s) obj2;
                    if (c7068s.m33383e()) {
                        if (interfaceC6128q2 != null) {
                            m33373m(interfaceC6128q2, c7068s.f30664a, obj3);
                            return;
                        }
                        return;
                    }
                }
                m33357i(obj3);
                throw new C2272d();
            }
            Object obj4 = obj;
            int i9 = i8;
            InterfaceC6128q interfaceC6128q3 = interfaceC6128q;
            if (AbstractC3437b.m15612a(f30760t, this, obj2, m33352U((InterfaceC7004P0) obj2, obj4, i9, interfaceC6128q3, null))) {
                m33360v();
                m33361x(i9);
                return;
            } else {
                obj = obj4;
                i8 = i9;
                interfaceC6128q = interfaceC6128q3;
            }
        }
    }

    @Override // p398q7.InterfaceC7041f1
    /* JADX INFO: renamed from: a */
    public void mo33280a(AbstractC7612B abstractC7612B, int i8) {
        int i9;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f30759s;
        do {
            i9 = atomicIntegerFieldUpdater.get(this);
            if ((i9 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, ((i9 >> 29) << 29) + i8));
        m33347I(abstractC7612B);
    }

    @Override // p398q7.AbstractC7031c0
    /* JADX INFO: renamed from: b */
    public void mo33250b(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30760t;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC7004P0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C6977C) {
                return;
            }
            if (obj2 instanceof C6975B) {
                C6975B c6975b = (C6975B) obj2;
                if (c6975b.m33043c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (AbstractC3437b.m15612a(f30760t, this, obj2, C6975B.m33041b(c6975b, null, null, null, null, th3, 15, null))) {
                    c6975b.m33044d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (AbstractC3437b.m15612a(f30760t, this, obj2, new C6975B(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // p398q7.AbstractC7031c0
    /* JADX INFO: renamed from: c */
    public final InterfaceC2717e mo33251c() {
        return this.f30762q;
    }

    @Override // p398q7.AbstractC7031c0
    /* JADX INFO: renamed from: d */
    public Throwable mo33252d(Object obj) {
        Throwable thMo33252d = super.mo33252d(obj);
        if (thMo33252d != null) {
            return thMo33252d;
        }
        return null;
    }

    @Override // p398q7.AbstractC7031c0
    /* JADX INFO: renamed from: e */
    public Object mo33253e(Object obj) {
        return obj instanceof C6975B ? ((C6975B) obj).f30656a : obj;
    }

    @Override // p398q7.AbstractC7031c0
    /* JADX INFO: renamed from: g */
    public Object mo33255g() {
        return m33364B();
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC6554e
    public InterfaceC6554e getCallerFrame() {
        InterfaceC2717e interfaceC2717e = this.f30762q;
        if (interfaceC2717e instanceof InterfaceC6554e) {
            return (InterfaceC6554e) interfaceC2717e;
        }
        return null;
    }

    @Override // p205W6.InterfaceC2717e
    public InterfaceC2721i getContext() {
        return this.f30763r;
    }

    /* JADX INFO: renamed from: j */
    public final void m33372j(InterfaceC7056m interfaceC7056m, Throwable th) {
        try {
            interfaceC7056m.mo33274a(th);
        } catch (Throwable th2) {
            AbstractC6997M.m33191a(getContext(), new C6979D("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // p398q7.InterfaceC7058n
    /* JADX INFO: renamed from: k */
    public boolean mo33331k() {
        return !(m33364B() instanceof InterfaceC7004P0);
    }

    @Override // p398q7.InterfaceC7058n
    /* JADX INFO: renamed from: l */
    public void mo33332l(AbstractC6993K abstractC6993K, Object obj) {
        InterfaceC2717e interfaceC2717e = this.f30762q;
        C7638i c7638i = interfaceC2717e instanceof C7638i ? (C7638i) interfaceC2717e : null;
        m33351T(this, obj, (c7638i != null ? c7638i.f32875q : null) == abstractC6993K ? 4 : this.f30718p, null, 4, null);
    }

    /* JADX INFO: renamed from: m */
    public final void m33373m(InterfaceC6128q interfaceC6128q, Throwable th, Object obj) {
        try {
            interfaceC6128q.mo2553e(th, obj, getContext());
        } catch (Throwable th2) {
            AbstractC6997M.m33191a(getContext(), new C6979D("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // p398q7.InterfaceC7058n
    /* JADX INFO: renamed from: n */
    public void mo33333n(InterfaceC6123l interfaceC6123l) {
        AbstractC7066r.m33381c(this, new InterfaceC7056m.a(interfaceC6123l));
    }

    @Override // p398q7.InterfaceC7058n
    /* JADX INFO: renamed from: o */
    public void mo33334o(Object obj, InterfaceC6128q interfaceC6128q) {
        m33371S(obj, this.f30718p, interfaceC6128q);
    }

    @Override // p398q7.InterfaceC7058n
    /* JADX INFO: renamed from: p */
    public Object mo33335p(Throwable th) {
        return m33354W(new C6977C(th, false, 2, null), null, null);
    }

    @Override // p398q7.InterfaceC7058n
    /* JADX INFO: renamed from: q */
    public Object mo33336q(Object obj, Object obj2, InterfaceC6128q interfaceC6128q) {
        return m33354W(obj, obj2, interfaceC6128q);
    }

    @Override // p205W6.InterfaceC2717e
    public void resumeWith(Object obj) {
        m33351T(this, AbstractC6981E.m33066c(obj, this), this.f30718p, null, 4, null);
    }

    @Override // p398q7.InterfaceC7058n
    /* JADX INFO: renamed from: s */
    public boolean mo33337s(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30760t;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC7004P0)) {
                return false;
            }
        } while (!AbstractC3437b.m15612a(f30760t, this, obj, new C7068s(this, th, (obj instanceof InterfaceC7056m) || (obj instanceof AbstractC7612B))));
        InterfaceC7004P0 interfaceC7004P0 = (InterfaceC7004P0) obj;
        if (interfaceC7004P0 instanceof InterfaceC7056m) {
            m33372j((InterfaceC7056m) obj, th);
        } else if (interfaceC7004P0 instanceof AbstractC7612B) {
            m33358r((AbstractC7612B) obj, th);
        }
        m33360v();
        m33361x(this.f30718p);
        return true;
    }

    public String toString() {
        return mo33145M() + '(' + AbstractC7010T.m33206c(this.f30762q) + "){" + m33342C() + "}@" + AbstractC7010T.m33205b(this);
    }

    /* JADX INFO: renamed from: u */
    public final void m33374u() {
        InterfaceC7046h0 interfaceC7046h0M33362z = m33362z();
        if (interfaceC7046h0M33362z == null) {
            return;
        }
        interfaceC7046h0M33362z.mo13619j();
        f30761u.set(this, C7002O0.f30696n);
    }

    @Override // p398q7.InterfaceC7058n
    /* JADX INFO: renamed from: w */
    public void mo33338w(Object obj) {
        m33361x(this.f30718p);
    }

    /* JADX INFO: renamed from: y */
    public Throwable mo33146y(InterfaceC6976B0 interfaceC6976B0) {
        return interfaceC6976B0.mo33047V();
    }
}
