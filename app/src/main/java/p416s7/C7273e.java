package p416s7;

import android.support.v4.media.session.AbstractC3307b;
import androidx.activity.AbstractC3325r;
import androidx.concurrent.futures.AbstractC3437b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6679d;
import p379o7.AbstractC6817n;
import p398q7.AbstractC7066r;
import p398q7.C7062p;
import p398q7.InterfaceC7041f1;
import p398q7.InterfaceC7058n;
import p443v7.AbstractC7612B;
import p443v7.AbstractC7613C;
import p443v7.AbstractC7614D;
import p443v7.AbstractC7631b;
import p443v7.AbstractC7632c;
import p443v7.AbstractC7640k;
import p443v7.AbstractC7653x;
import p443v7.C7629T;
import p470y7.InterfaceC7944a;

/* JADX INFO: renamed from: s7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7273e implements InterfaceC7275g {

    /* JADX INFO: renamed from: q */
    private static final /* synthetic */ AtomicLongFieldUpdater f31457q = AtomicLongFieldUpdater.newUpdater(C7273e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ AtomicLongFieldUpdater f31458r = AtomicLongFieldUpdater.newUpdater(C7273e.class, "receivers$volatile");

    /* JADX INFO: renamed from: s */
    private static final /* synthetic */ AtomicLongFieldUpdater f31459s = AtomicLongFieldUpdater.newUpdater(C7273e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ AtomicLongFieldUpdater f31460t = AtomicLongFieldUpdater.newUpdater(C7273e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: u */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f31461u = AtomicReferenceFieldUpdater.newUpdater(C7273e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: v */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f31462v = AtomicReferenceFieldUpdater.newUpdater(C7273e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: w */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f31463w = AtomicReferenceFieldUpdater.newUpdater(C7273e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: x */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f31464x = AtomicReferenceFieldUpdater.newUpdater(C7273e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: y */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f31465y = AtomicReferenceFieldUpdater.newUpdater(C7273e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: n */
    private final int f31466n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC6123l f31467o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC6128q f31468p;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: s7.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements InterfaceC7277i, InterfaceC7041f1 {

        /* JADX INFO: renamed from: n */
        private Object f31469n = AbstractC7274f.f31497p;

        /* JADX INFO: renamed from: o */
        private C7062p f31470o;

        public a() {
        }

        /* JADX INFO: renamed from: f */
        private final Object m34212f(C7281m c7281m, int i8, long j8, InterfaceC2717e interfaceC2717e) throws Throwable {
            Boolean boolM32017a;
            InterfaceC6123l interfaceC6123l;
            C7281m c7281mM34132X;
            C7273e c7273e = C7273e.this;
            C7062p c7062pM33380b = AbstractC7066r.m33380b(AbstractC2870b.m13420c(interfaceC2717e));
            try {
                this.f31470o = c7062pM33380b;
                try {
                    Object objM34154h1 = c7273e.m34154h1(c7281m, i8, j8, this);
                    if (objM34154h1 == AbstractC7274f.f31494m) {
                        c7273e.m34119P0(this, c7281m, i8);
                    } else {
                        InterfaceC6128q interfaceC6128qM34107I = null;
                        if (objM34154h1 == AbstractC7274f.f31496o) {
                            if (j8 < c7273e.m34202m0()) {
                                c7281m.m35235c();
                            }
                            C7281m c7281m2 = (C7281m) C7273e.m34150g0().get(c7273e);
                            while (true) {
                                if (c7273e.m34207u0()) {
                                    m34214h();
                                } else {
                                    long andIncrement = C7273e.m34153h0().getAndIncrement(c7273e);
                                    int i9 = AbstractC7274f.f31483b;
                                    long j9 = andIncrement / ((long) i9);
                                    int i10 = (int) (andIncrement % ((long) i9));
                                    if (c7281m2.f32847c != j9) {
                                        c7281mM34132X = c7273e.m34132X(j9, c7281m2);
                                        if (c7281mM34132X == null) {
                                        }
                                    } else {
                                        c7281mM34132X = c7281m2;
                                    }
                                    objM34154h1 = c7273e.m34154h1(c7281mM34132X, i10, andIncrement, this);
                                    if (objM34154h1 == AbstractC7274f.f31494m) {
                                        c7273e.m34119P0(this, c7281mM34132X, i10);
                                    } else if (objM34154h1 == AbstractC7274f.f31496o) {
                                        if (andIncrement < c7273e.m34202m0()) {
                                            c7281mM34132X.m35235c();
                                        }
                                        c7281m2 = c7281mM34132X;
                                    } else {
                                        if (objM34154h1 == AbstractC7274f.f31495n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c7281mM34132X.m35235c();
                                        this.f31469n = objM34154h1;
                                        this.f31470o = null;
                                        boolM32017a = AbstractC6551b.m32017a(true);
                                        interfaceC6123l = c7273e.f31467o;
                                        if (interfaceC6123l != null) {
                                            interfaceC6128qM34107I = c7273e.m34107I(interfaceC6123l, objM34154h1);
                                        }
                                        c7062pM33380b.mo33334o(boolM32017a, interfaceC6128qM34107I);
                                    }
                                }
                            }
                        } else {
                            c7281m.m35235c();
                            this.f31469n = objM34154h1;
                            this.f31470o = null;
                            boolM32017a = AbstractC6551b.m32017a(true);
                            interfaceC6123l = c7273e.f31467o;
                            if (interfaceC6123l != null) {
                                interfaceC6128qM34107I = c7273e.m34107I(interfaceC6123l, objM34154h1);
                            }
                            c7062pM33380b.mo33334o(boolM32017a, interfaceC6128qM34107I);
                        }
                    }
                    Object objM33363A = c7062pM33380b.m33363A();
                    if (objM33363A == AbstractC2870b.m13422e()) {
                        AbstractC6557h.m32030c(interfaceC2717e);
                    }
                    return objM33363A;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    c7062pM33380b.m33368O();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: renamed from: g */
        private final boolean m34213g() throws Throwable {
            this.f31469n = AbstractC7274f.m34248z();
            Throwable thM34192c0 = C7273e.this.m34192c0();
            if (thM34192c0 == null) {
                return false;
            }
            throw AbstractC7614D.m35182a(thM34192c0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final void m34214h() {
            C7062p c7062p = this.f31470o;
            AbstractC6232n.m31000b(c7062p);
            this.f31470o = null;
            this.f31469n = AbstractC7274f.m34248z();
            Throwable thM34192c0 = C7273e.this.m34192c0();
            if (thM34192c0 == null) {
                C2283o.a aVar = C2283o.f9622o;
                c7062p.resumeWith(C2283o.m10694b(Boolean.FALSE));
            } else {
                C2283o.a aVar2 = C2283o.f9622o;
                c7062p.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(thM34192c0)));
            }
        }

        @Override // p398q7.InterfaceC7041f1
        /* JADX INFO: renamed from: a */
        public void mo33280a(AbstractC7612B abstractC7612B, int i8) {
            C7062p c7062p = this.f31470o;
            if (c7062p != null) {
                c7062p.mo33280a(abstractC7612B, i8);
            }
        }

        @Override // p416s7.InterfaceC7277i
        /* JADX INFO: renamed from: b */
        public Object mo34215b(InterfaceC2717e interfaceC2717e) throws Throwable {
            C7281m c7281mM34132X;
            boolean zM34213g = true;
            if (this.f31469n == AbstractC7274f.f31497p || this.f31469n == AbstractC7274f.m34248z()) {
                C7273e c7273e = C7273e.this;
                C7281m c7281m = (C7281m) C7273e.m34150g0().get(c7273e);
                while (!c7273e.m34207u0()) {
                    long andIncrement = C7273e.m34153h0().getAndIncrement(c7273e);
                    int i8 = AbstractC7274f.f31483b;
                    long j8 = andIncrement / ((long) i8);
                    int i9 = (int) (andIncrement % ((long) i8));
                    if (c7281m.f32847c != j8) {
                        c7281mM34132X = c7273e.m34132X(j8, c7281m);
                        if (c7281mM34132X == null) {
                            continue;
                        }
                    } else {
                        c7281mM34132X = c7281m;
                    }
                    Object objM34154h1 = c7273e.m34154h1(c7281mM34132X, i9, andIncrement, null);
                    if (objM34154h1 == AbstractC7274f.f31494m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objM34154h1 == AbstractC7274f.f31496o) {
                        if (andIncrement < c7273e.m34202m0()) {
                            c7281mM34132X.m35235c();
                        }
                        c7281m = c7281mM34132X;
                    } else {
                        if (objM34154h1 == AbstractC7274f.f31495n) {
                            return m34212f(c7281mM34132X, i9, andIncrement, interfaceC2717e);
                        }
                        c7281mM34132X.m35235c();
                        this.f31469n = objM34154h1;
                    }
                }
                zM34213g = m34213g();
            }
            return AbstractC6551b.m32017a(zM34213g);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m34216i(Object obj) {
            C7062p c7062p = this.f31470o;
            AbstractC6232n.m31000b(c7062p);
            this.f31470o = null;
            this.f31469n = obj;
            Boolean bool = Boolean.TRUE;
            C7273e c7273e = C7273e.this;
            InterfaceC6123l interfaceC6123l = c7273e.f31467o;
            return AbstractC7274f.m34221B(c7062p, bool, interfaceC6123l != null ? c7273e.m34107I(interfaceC6123l, obj) : null);
        }

        /* JADX INFO: renamed from: j */
        public final void m34217j() {
            C7062p c7062p = this.f31470o;
            AbstractC6232n.m31000b(c7062p);
            this.f31470o = null;
            this.f31469n = AbstractC7274f.m34248z();
            Throwable thM34192c0 = C7273e.this.m34192c0();
            if (thM34192c0 == null) {
                C2283o.a aVar = C2283o.f9622o;
                c7062p.resumeWith(C2283o.m10694b(Boolean.FALSE));
            } else {
                C2283o.a aVar2 = C2283o.f9622o;
                c7062p.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(thM34192c0)));
            }
        }

        @Override // p416s7.InterfaceC7277i
        public Object next() throws Throwable {
            Object obj = this.f31469n;
            if (obj == AbstractC7274f.f31497p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f31469n = AbstractC7274f.f31497p;
            if (obj != AbstractC7274f.m34248z()) {
                return obj;
            }
            throw AbstractC7614D.m35182a(C7273e.this.m34148f0());
        }
    }

    /* JADX INFO: renamed from: s7.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class b extends AbstractC6230l implements InterfaceC6128q {
        b(Object obj) {
            super(3, obj, C7273e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // p295f7.InterfaceC6128q
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Object mo2553e(Object obj, Object obj2, Object obj3) {
            m34218n((Throwable) obj, obj2, (InterfaceC2721i) obj3);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: n */
        public final void m34218n(Throwable th, Object obj, InterfaceC2721i interfaceC2721i) {
            ((C7273e) this.f27864o).m34103F0(th, obj, interfaceC2721i);
        }
    }

    /* JADX INFO: renamed from: s7.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class c extends AbstractC6230l implements InterfaceC6128q {
        c(Object obj) {
            super(3, obj, C7273e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // p295f7.InterfaceC6128q
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Object mo2553e(Object obj, Object obj2, Object obj3) {
            m34219n((Throwable) obj, ((C7279k) obj2).m34265k(), (InterfaceC2721i) obj3);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: n */
        public final void m34219n(Throwable th, Object obj, InterfaceC2721i interfaceC2721i) {
            ((C7273e) this.f27864o).m34101E0(th, obj, interfaceC2721i);
        }
    }

    /* JADX INFO: renamed from: s7.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f31472n;

        /* JADX INFO: renamed from: p */
        int f31474p;

        d(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f31472n = obj;
            this.f31474p |= Integer.MIN_VALUE;
            Object objM34124S0 = C7273e.m34124S0(C7273e.this, this);
            return objM34124S0 == AbstractC2870b.m13422e() ? objM34124S0 : C7279k.m34256b(objM34124S0);
        }
    }

    /* JADX INFO: renamed from: s7.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f31475n;

        /* JADX INFO: renamed from: o */
        Object f31476o;

        /* JADX INFO: renamed from: p */
        int f31477p;

        /* JADX INFO: renamed from: q */
        long f31478q;

        /* JADX INFO: renamed from: r */
        /* synthetic */ Object f31479r;

        /* JADX INFO: renamed from: t */
        int f31481t;

        e(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f31479r = obj;
            this.f31481t |= Integer.MIN_VALUE;
            Object objM34126T0 = C7273e.this.m34126T0(null, 0, 0L, this);
            return objM34126T0 == AbstractC2870b.m13422e() ? objM34126T0 : C7279k.m34256b(objM34126T0);
        }
    }

    public C7273e(int i8, InterfaceC6123l interfaceC6123l) {
        this.f31466n = i8;
        this.f31467o = interfaceC6123l;
        if (i8 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i8 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = AbstractC7274f.m34220A(i8);
        this.completedExpandBuffersAndPauseFlag$volatile = m34139a0();
        C7281m c7281m = new C7281m(0L, null, this, 3);
        this.sendSegment$volatile = c7281m;
        this.receiveSegment$volatile = c7281m;
        if (m34182y0()) {
            c7281m = AbstractC7274f.f31482a;
            AbstractC6232n.m31001c(c7281m, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c7281m;
        this.f31468p = interfaceC6123l != null ? new InterfaceC6128q() { // from class: s7.b
            @Override // p295f7.InterfaceC6128q
            /* JADX INFO: renamed from: e */
            public final Object mo2553e(Object obj, Object obj2, Object obj3) {
                C7273e c7273e = this.f31452n;
                AbstractC3307b.m14783a(obj);
                return C7273e.m34115N0(c7273e, null, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = AbstractC7274f.f31500s;
    }

    /* JADX INFO: renamed from: A0 */
    private final void m34093A0() {
        long j8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f31457q;
        do {
            j8 = atomicLongFieldUpdater.get(this);
            if (((int) (j8 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j8, AbstractC7274f.m34245w(1152921504606846975L & j8, 1)));
    }

    /* JADX INFO: renamed from: B0 */
    private final void m34095B0() {
        long j8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f31457q;
        do {
            j8 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j8, AbstractC7274f.m34245w(1152921504606846975L & j8, 3)));
    }

    /* JADX INFO: renamed from: C0 */
    private final void m34097C0() {
        long j8;
        long jM34245w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f31457q;
        do {
            j8 = atomicLongFieldUpdater.get(this);
            int i8 = (int) (j8 >> 60);
            if (i8 == 0) {
                jM34245w = AbstractC7274f.m34245w(1152921504606846975L & j8, 2);
            } else if (i8 != 1) {
                return;
            } else {
                jM34245w = AbstractC7274f.m34245w(1152921504606846975L & j8, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j8, jM34245w));
    }

    /* JADX INFO: renamed from: D0 */
    private final void m34099D0(long j8, C7281m c7281m) {
        C7281m c7281m2;
        C7281m c7281m3;
        while (c7281m.f32847c < j8 && (c7281m3 = (C7281m) c7281m.m35236f()) != null) {
            c7281m = c7281m3;
        }
        while (true) {
            if (!c7281m.mo35175k() || (c7281m2 = (C7281m) c7281m.m35236f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31463w;
                while (true) {
                    AbstractC7612B abstractC7612B = (AbstractC7612B) atomicReferenceFieldUpdater.get(this);
                    if (abstractC7612B.f32847c >= c7281m.f32847c) {
                        return;
                    }
                    if (!c7281m.m35178u()) {
                        break;
                    }
                    if (AbstractC3437b.m15612a(atomicReferenceFieldUpdater, this, abstractC7612B, c7281m)) {
                        if (abstractC7612B.m35176p()) {
                            abstractC7612B.m35240n();
                            return;
                        }
                        return;
                    } else if (c7281m.m35176p()) {
                        c7281m.m35240n();
                    }
                }
            } else {
                c7281m = c7281m2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public final void m34101E0(Throwable th, Object obj, InterfaceC2721i interfaceC2721i) {
        InterfaceC6123l interfaceC6123l = this.f31467o;
        AbstractC6232n.m31000b(interfaceC6123l);
        Object objM34260f = C7279k.m34260f(obj);
        AbstractC6232n.m31000b(objM34260f);
        AbstractC7653x.m35319a(interfaceC6123l, objM34260f, interfaceC2721i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public final void m34103F0(Throwable th, Object obj, InterfaceC2721i interfaceC2721i) {
        InterfaceC6123l interfaceC6123l = this.f31467o;
        AbstractC6232n.m31000b(interfaceC6123l);
        AbstractC7653x.m35319a(interfaceC6123l, obj, interfaceC2721i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final void m34106H0(InterfaceC7058n interfaceC7058n) {
        C2283o.a aVar = C2283o.f9622o;
        interfaceC7058n.resumeWith(C2283o.m10694b(C7279k.m34256b(C7279k.f31506b.m34266a(m34192c0()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final InterfaceC6128q m34107I(final InterfaceC6123l interfaceC6123l, final Object obj) {
        return new InterfaceC6128q() { // from class: s7.c
            @Override // p295f7.InterfaceC6128q
            /* JADX INFO: renamed from: e */
            public final Object mo2553e(Object obj2, Object obj3, Object obj4) {
                return C7273e.m34111K(interfaceC6123l, obj, (Throwable) obj2, obj3, (InterfaceC2721i) obj4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public final void m34108I0(InterfaceC7058n interfaceC7058n) {
        C2283o.a aVar = C2283o.f9622o;
        interfaceC7058n.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(m34148f0())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final InterfaceC6679d m34109J(InterfaceC6123l interfaceC6123l) {
        return new b(this);
    }

    /* JADX INFO: renamed from: J0 */
    private final Object m34110J0(Object obj, InterfaceC2717e interfaceC2717e) {
        C7629T c7629tM35321c;
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        InterfaceC6123l interfaceC6123l = this.f31467o;
        if (interfaceC6123l == null || (c7629tM35321c = AbstractC7653x.m35321c(interfaceC6123l, obj, null, 2, null)) == null) {
            Throwable thM34200j0 = m34200j0();
            C2283o.a aVar = C2283o.f9622o;
            c7062p.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(thM34200j0)));
        } else {
            AbstractC2269a.m10681a(c7629tM35321c, m34200j0());
            C2283o.a aVar2 = C2283o.f9622o;
            c7062p.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(c7629tM35321c)));
        }
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A == AbstractC2870b.m13422e() ? objM33363A : C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final C2267A m34111K(InterfaceC6123l interfaceC6123l, Object obj, Throwable th, Object obj2, InterfaceC2721i interfaceC2721i) {
        AbstractC7653x.m35319a(interfaceC6123l, obj, interfaceC2721i);
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final void m34112K0(Object obj, InterfaceC7058n interfaceC7058n) {
        InterfaceC6123l interfaceC6123l = this.f31467o;
        if (interfaceC6123l != null) {
            AbstractC7653x.m35319a(interfaceC6123l, obj, interfaceC7058n.getContext());
        }
        Throwable thM34200j0 = m34200j0();
        C2283o.a aVar = C2283o.f9622o;
        interfaceC7058n.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(thM34200j0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final InterfaceC6679d m34113L(InterfaceC6123l interfaceC6123l) {
        return new c(this);
    }

    /* JADX INFO: renamed from: M */
    private final boolean m34114M(long j8) {
        return j8 < m34139a0() || j8 < m34198i0() + ((long) this.f31466n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static final InterfaceC6128q m34115N0(final C7273e c7273e, final InterfaceC7944a interfaceC7944a, Object obj, final Object obj2) {
        return new InterfaceC6128q(obj2, c7273e, interfaceC7944a) { // from class: s7.d

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Object f31455n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ C7273e f31456o;

            @Override // p295f7.InterfaceC6128q
            /* JADX INFO: renamed from: e */
            public final Object mo2553e(Object obj3, Object obj4, Object obj5) {
                return C7273e.m34117O0(this.f31455n, this.f31456o, null, (Throwable) obj3, obj4, (InterfaceC2721i) obj5);
            }
        };
    }

    /* JADX INFO: renamed from: O */
    private final void m34116O(C7281m c7281m, long j8) {
        Object objM35262b = AbstractC7640k.m35262b(null, 1, null);
        loop0: while (c7281m != null) {
            for (int i8 = AbstractC7274f.f31483b - 1; -1 < i8; i8--) {
                if ((c7281m.f32847c * ((long) AbstractC7274f.f31483b)) + ((long) i8) < j8) {
                    break loop0;
                }
                while (true) {
                    Object objM34273B = c7281m.m34273B(i8);
                    if (objM34273B != null && objM34273B != AbstractC7274f.f31486e) {
                        if (!(objM34273B instanceof C7294z)) {
                            if (!(objM34273B instanceof InterfaceC7041f1)) {
                                break;
                            }
                            if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.m34248z())) {
                                objM35262b = AbstractC7640k.m35263c(objM35262b, objM34273B);
                                c7281m.m34274C(i8, true);
                                break;
                            }
                        } else {
                            if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.m34248z())) {
                                objM35262b = AbstractC7640k.m35263c(objM35262b, ((C7294z) objM34273B).f31524a);
                                c7281m.m34274C(i8, true);
                                break;
                            }
                        }
                    } else {
                        if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.m34248z())) {
                            c7281m.m35177t();
                            break;
                        }
                    }
                }
            }
            c7281m = (C7281m) c7281m.m35237h();
        }
        if (objM35262b != null) {
            if (!(objM35262b instanceof ArrayList)) {
                m34131W0((InterfaceC7041f1) objM35262b);
                return;
            }
            AbstractC6232n.m31001c(objM35262b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM35262b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m34131W0((InterfaceC7041f1) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final C2267A m34117O0(Object obj, C7273e c7273e, InterfaceC7944a interfaceC7944a, Throwable th, Object obj2, InterfaceC2721i interfaceC2721i) {
        if (obj != AbstractC7274f.m34248z()) {
            AbstractC7653x.m35319a(c7273e.f31467o, obj, interfaceC7944a.getContext());
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: P */
    private final C7281m m34118P() {
        Object obj = f31463w.get(this);
        C7281m c7281m = (C7281m) f31461u.get(this);
        if (c7281m.f32847c > ((C7281m) obj).f32847c) {
            obj = c7281m;
        }
        C7281m c7281m2 = (C7281m) f31462v.get(this);
        if (c7281m2.f32847c > ((C7281m) obj).f32847c) {
            obj = c7281m2;
        }
        return (C7281m) AbstractC7631b.m35227b((AbstractC7632c) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public final void m34119P0(InterfaceC7041f1 interfaceC7041f1, C7281m c7281m, int i8) {
        m34187M0();
        interfaceC7041f1.mo33280a(c7281m, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public final void m34120Q0(InterfaceC7041f1 interfaceC7041f1, C7281m c7281m, int i8) {
        interfaceC7041f1.mo33280a(c7281m, i8 + AbstractC7274f.f31483b);
    }

    /* JADX INFO: renamed from: R */
    private final void m34121R(long j8) {
        m34129V0(m34123S(j8));
    }

    /* JADX INFO: renamed from: R0 */
    static /* synthetic */ Object m34122R0(C7273e c7273e, InterfaceC2717e interfaceC2717e) throws Throwable {
        C7281m c7281m;
        C7281m c7281m2 = (C7281m) m34150g0().get(c7273e);
        while (!c7273e.m34207u0()) {
            long andIncrement = m34153h0().getAndIncrement(c7273e);
            int i8 = AbstractC7274f.f31483b;
            long j8 = andIncrement / ((long) i8);
            int i9 = (int) (andIncrement % ((long) i8));
            if (c7281m2.f32847c != j8) {
                C7281m c7281mM34132X = c7273e.m34132X(j8, c7281m2);
                if (c7281mM34132X == null) {
                    continue;
                } else {
                    c7281m = c7281mM34132X;
                }
            } else {
                c7281m = c7281m2;
            }
            C7273e c7273e2 = c7273e;
            Object objM34154h1 = c7273e2.m34154h1(c7281m, i9, andIncrement, null);
            if (objM34154h1 == AbstractC7274f.f31494m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM34154h1 != AbstractC7274f.f31496o) {
                if (objM34154h1 == AbstractC7274f.f31495n) {
                    return c7273e2.m34127U0(c7281m, i9, andIncrement, interfaceC2717e);
                }
                c7281m.m35235c();
                return objM34154h1;
            }
            if (andIncrement < c7273e2.m34202m0()) {
                c7281m.m35235c();
            }
            c7273e = c7273e2;
            c7281m2 = c7281m;
        }
        throw AbstractC7614D.m35182a(c7273e.m34148f0());
    }

    /* JADX INFO: renamed from: S */
    private final C7281m m34123S(long j8) {
        C7281m c7281mM34118P = m34118P();
        if (mo34208x0()) {
            long jM34184z0 = m34184z0(c7281mM34118P);
            if (jM34184z0 != -1) {
                m34190U(jM34184z0);
            }
        }
        m34116O(c7281mM34118P, j8);
        return c7281mM34118P;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: S0 */
    static /* synthetic */ Object m34124S0(C7273e c7273e, InterfaceC2717e interfaceC2717e) throws Throwable {
        d dVar;
        C7281m c7281m;
        if (interfaceC2717e instanceof d) {
            dVar = (d) interfaceC2717e;
            int i8 = dVar.f31474p;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                dVar.f31474p = i8 - Integer.MIN_VALUE;
            } else {
                dVar = c7273e.new d(interfaceC2717e);
            }
        } else {
            dVar = c7273e.new d(interfaceC2717e);
        }
        d dVar2 = dVar;
        Object obj = dVar2.f31472n;
        Object objE = AbstractC2870b.m13422e();
        int i9 = dVar2.f31474p;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            return ((C7279k) obj).m34265k();
        }
        AbstractC2284p.m10703b(obj);
        C7281m c7281m2 = (C7281m) m34150g0().get(c7273e);
        while (!c7273e.m34207u0()) {
            long andIncrement = m34153h0().getAndIncrement(c7273e);
            int i10 = AbstractC7274f.f31483b;
            long j8 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (c7281m2.f32847c != j8) {
                C7281m c7281mM34132X = c7273e.m34132X(j8, c7281m2);
                if (c7281mM34132X == null) {
                    continue;
                } else {
                    c7281m = c7281mM34132X;
                }
            } else {
                c7281m = c7281m2;
            }
            C7273e c7273e2 = c7273e;
            Object objM34154h1 = c7273e2.m34154h1(c7281m, i11, andIncrement, null);
            if (objM34154h1 == AbstractC7274f.f31494m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM34154h1 != AbstractC7274f.f31496o) {
                if (objM34154h1 != AbstractC7274f.f31495n) {
                    c7281m.m35235c();
                    return C7279k.f31506b.m34268c(objM34154h1);
                }
                dVar2.f31474p = 1;
                Object objM34126T0 = c7273e2.m34126T0(c7281m, i11, andIncrement, dVar2);
                return objM34126T0 == objE ? objE : objM34126T0;
            }
            if (andIncrement < c7273e2.m34202m0()) {
                c7281m.m35235c();
            }
            c7273e = c7273e2;
            c7281m2 = c7281m;
        }
        return C7279k.f31506b.m34266a(c7273e.m34192c0());
    }

    /* JADX INFO: renamed from: T */
    private final void m34125T() {
        mo34206u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: T0 */
    public final Object m34126T0(C7281m c7281m, int i8, long j8, InterfaceC2717e interfaceC2717e) throws Throwable {
        e eVar;
        C7279k c7279kM34256b;
        C7281m c7281m2;
        if (interfaceC2717e instanceof e) {
            eVar = (e) interfaceC2717e;
            int i9 = eVar.f31481t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                eVar.f31481t = i9 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2717e);
            }
        } else {
            eVar = new e(interfaceC2717e);
        }
        Object objM33363A = eVar.f31479r;
        Object objE = AbstractC2870b.m13422e();
        int i10 = eVar.f31481t;
        if (i10 == 0) {
            AbstractC2284p.m10703b(objM33363A);
            eVar.f31475n = this;
            eVar.f31476o = c7281m;
            eVar.f31477p = i8;
            eVar.f31478q = j8;
            eVar.f31481t = 1;
            C7062p c7062pM33380b = AbstractC7066r.m33380b(AbstractC2870b.m13420c(eVar));
            try {
                AbstractC6232n.m31001c(c7062pM33380b, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel>>");
                C7291w c7291w = new C7291w(c7062pM33380b);
                try {
                    Object objM34154h1 = m34154h1(c7281m, i8, j8, c7291w);
                    if (objM34154h1 == AbstractC7274f.f31494m) {
                        m34119P0(c7291w, c7281m, i8);
                    } else {
                        InterfaceC6679d interfaceC6679dM34113L = null;
                        if (objM34154h1 == AbstractC7274f.f31496o) {
                            if (j8 < m34202m0()) {
                                c7281m.m35235c();
                            }
                            C7281m c7281m3 = (C7281m) m34150g0().get(this);
                            while (true) {
                                if (m34207u0()) {
                                    m34106H0(c7062pM33380b);
                                } else {
                                    long andIncrement = m34153h0().getAndIncrement(this);
                                    int i11 = AbstractC7274f.f31483b;
                                    long j9 = andIncrement / ((long) i11);
                                    int i12 = (int) (andIncrement % ((long) i11));
                                    if (c7281m3.f32847c != j9) {
                                        C7281m c7281mM34132X = m34132X(j9, c7281m3);
                                        if (c7281mM34132X != null) {
                                            c7281m2 = c7281mM34132X;
                                        }
                                    } else {
                                        c7281m2 = c7281m3;
                                    }
                                    Object objM34154h2 = m34154h1(c7281m2, i12, andIncrement, c7291w);
                                    C7281m c7281m4 = c7281m2;
                                    if (objM34154h2 == AbstractC7274f.f31494m) {
                                        m34119P0(c7291w, c7281m4, i12);
                                    } else if (objM34154h2 == AbstractC7274f.f31496o) {
                                        if (andIncrement < m34202m0()) {
                                            c7281m4.m35235c();
                                        }
                                        c7281m3 = c7281m4;
                                    } else {
                                        if (objM34154h2 == AbstractC7274f.f31495n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c7281m4.m35235c();
                                        c7279kM34256b = C7279k.m34256b(C7279k.f31506b.m34268c(objM34154h2));
                                        InterfaceC6123l interfaceC6123l = this.f31467o;
                                        if (interfaceC6123l != null) {
                                            interfaceC6679dM34113L = m34113L(interfaceC6123l);
                                        }
                                    }
                                }
                            }
                        } else {
                            c7281m.m35235c();
                            c7279kM34256b = C7279k.m34256b(C7279k.f31506b.m34268c(objM34154h1));
                            InterfaceC6123l interfaceC6123l2 = this.f31467o;
                            if (interfaceC6123l2 != null) {
                                interfaceC6679dM34113L = m34113L(interfaceC6123l2);
                            }
                        }
                        c7062pM33380b.mo33334o(c7279kM34256b, (InterfaceC6128q) interfaceC6679dM34113L);
                    }
                    objM33363A = c7062pM33380b.m33363A();
                    if (objM33363A == AbstractC2870b.m13422e()) {
                        AbstractC6557h.m32030c(eVar);
                    }
                    if (objM33363A == objE) {
                        return objE;
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    c7062pM33380b.m33368O();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(objM33363A);
        }
        return ((C7279k) objM33363A).m34265k();
    }

    /* JADX INFO: renamed from: U0 */
    private final Object m34127U0(C7281m c7281m, int i8, long j8, InterfaceC2717e interfaceC2717e) {
        C7281m c7281m2;
        C7062p c7062pM33380b = AbstractC7066r.m33380b(AbstractC2870b.m13420c(interfaceC2717e));
        try {
            Object objM34154h1 = m34154h1(c7281m, i8, j8, c7062pM33380b);
            if (objM34154h1 != AbstractC7274f.f31494m) {
                InterfaceC6679d interfaceC6679dM34109J = null;
                interfaceC6679dM34109J = null;
                if (objM34154h1 == AbstractC7274f.f31496o) {
                    if (j8 < m34202m0()) {
                        c7281m.m35235c();
                    }
                    C7281m c7281m3 = (C7281m) m34150g0().get(this);
                    while (true) {
                        if (m34207u0()) {
                            m34108I0(c7062pM33380b);
                            break;
                        }
                        long andIncrement = m34153h0().getAndIncrement(this);
                        int i9 = AbstractC7274f.f31483b;
                        long j9 = andIncrement / ((long) i9);
                        int i10 = (int) (andIncrement % ((long) i9));
                        if (c7281m3.f32847c != j9) {
                            C7281m c7281mM34132X = m34132X(j9, c7281m3);
                            if (c7281mM34132X != null) {
                                c7281m2 = c7281mM34132X;
                            }
                        } else {
                            c7281m2 = c7281m3;
                        }
                        objM34154h1 = m34154h1(c7281m2, i10, andIncrement, c7062pM33380b);
                        C7281m c7281m4 = c7281m2;
                        if (objM34154h1 == AbstractC7274f.f31494m) {
                            C7062p c7062p = AbstractC3325r.m14835a(c7062pM33380b) ? c7062pM33380b : null;
                            if (c7062p == null) {
                                break;
                            }
                            m34119P0(c7062p, c7281m4, i10);
                            break;
                        }
                        if (objM34154h1 == AbstractC7274f.f31496o) {
                            if (andIncrement < m34202m0()) {
                                c7281m4.m35235c();
                            }
                            c7281m3 = c7281m4;
                        } else {
                            if (objM34154h1 == AbstractC7274f.f31495n) {
                                throw new IllegalStateException("unexpected");
                            }
                            c7281m4.m35235c();
                            InterfaceC6123l interfaceC6123l = this.f31467o;
                            if (interfaceC6123l != null) {
                                interfaceC6679dM34109J = m34109J(interfaceC6123l);
                            }
                        }
                    }
                } else {
                    c7281m.m35235c();
                    InterfaceC6123l interfaceC6123l2 = this.f31467o;
                    if (interfaceC6123l2 != null) {
                        interfaceC6679dM34109J = m34109J(interfaceC6123l2);
                    }
                }
                c7062pM33380b.mo33334o(objM34154h1, (InterfaceC6128q) interfaceC6679dM34109J);
                break;
            }
            m34119P0(c7062pM33380b, c7281m, i8);
            Object objM33363A = c7062pM33380b.m33363A();
            if (objM33363A == AbstractC2870b.m13422e()) {
                AbstractC6557h.m32030c(interfaceC2717e);
            }
            return objM33363A;
        } catch (Throwable th) {
            c7062pM33380b.m33368O();
            throw th;
        }
    }

    /* JADX INFO: renamed from: V */
    private final void m34128V() {
        if (m34182y0()) {
            return;
        }
        C7281m c7281m = (C7281m) f31463w.get(this);
        while (true) {
            long andIncrement = f31459s.getAndIncrement(this);
            int i8 = AbstractC7274f.f31483b;
            long j8 = andIncrement / ((long) i8);
            if (m34202m0() <= andIncrement) {
                if (c7281m.f32847c < j8 && c7281m.m35236f() != null) {
                    m34099D0(j8, c7281m);
                }
                m34170q0(this, 0L, 1, null);
                return;
            }
            if (c7281m.f32847c != j8) {
                C7281m c7281mM34130W = m34130W(j8, c7281m, andIncrement);
                if (c7281mM34130W == null) {
                    continue;
                } else {
                    c7281m = c7281mM34130W;
                }
            }
            if (m34149f1(c7281m, (int) (andIncrement % ((long) i8)), andIncrement)) {
                m34170q0(this, 0L, 1, null);
                return;
            }
            m34170q0(this, 0L, 1, null);
        }
    }

    /* JADX INFO: renamed from: V0 */
    private final void m34129V0(C7281m c7281m) {
        InterfaceC6123l interfaceC6123l = this.f31467o;
        C7629T c7629tM35320b = null;
        Object objM35262b = AbstractC7640k.m35262b(null, 1, null);
        loop0: do {
            for (int i8 = AbstractC7274f.f31483b - 1; -1 < i8; i8--) {
                long j8 = (c7281m.f32847c * ((long) AbstractC7274f.f31483b)) + ((long) i8);
                while (true) {
                    Object objM34273B = c7281m.m34273B(i8);
                    if (objM34273B == AbstractC7274f.f31490i) {
                        break loop0;
                    }
                    if (objM34273B != AbstractC7274f.f31485d) {
                        if (objM34273B != AbstractC7274f.f31486e && objM34273B != null) {
                            if (!(objM34273B instanceof InterfaceC7041f1) && !(objM34273B instanceof C7294z)) {
                                if (objM34273B != AbstractC7274f.f31488g && objM34273B != AbstractC7274f.f31487f) {
                                    if (objM34273B != AbstractC7274f.f31488g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j8 < m34198i0()) {
                                    break loop0;
                                }
                                InterfaceC7041f1 interfaceC7041f1 = objM34273B instanceof C7294z ? ((C7294z) objM34273B).f31524a : (InterfaceC7041f1) objM34273B;
                                if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.m34248z())) {
                                    if (interfaceC6123l != null) {
                                        c7629tM35320b = AbstractC7653x.m35320b(interfaceC6123l, c7281m.m34272A(i8), c7629tM35320b);
                                    }
                                    objM35262b = AbstractC7640k.m35263c(objM35262b, interfaceC7041f1);
                                    c7281m.m34281w(i8);
                                    c7281m.m35177t();
                                    break;
                                }
                            }
                        } else {
                            if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.m34248z())) {
                                c7281m.m35177t();
                                break;
                            }
                        }
                    } else {
                        if (j8 < m34198i0()) {
                            break loop0;
                        }
                        if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.m34248z())) {
                            if (interfaceC6123l != null) {
                                c7629tM35320b = AbstractC7653x.m35320b(interfaceC6123l, c7281m.m34272A(i8), c7629tM35320b);
                            }
                            c7281m.m34281w(i8);
                            c7281m.m35177t();
                            break;
                        }
                    }
                }
            }
            c7281m = (C7281m) c7281m.m35237h();
        } while (c7281m != null);
        if (objM35262b != null) {
            if (objM35262b instanceof ArrayList) {
                AbstractC6232n.m31001c(objM35262b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objM35262b;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m34133X0((InterfaceC7041f1) arrayList.get(size));
                }
            } else {
                m34133X0((InterfaceC7041f1) objM35262b);
            }
        }
        if (c7629tM35320b != null) {
            throw c7629tM35320b;
        }
    }

    /* JADX INFO: renamed from: W */
    private final C7281m m34130W(long j8, C7281m c7281m, long j9) {
        Object objM35228c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31463w;
        InterfaceC6127p interfaceC6127p = (InterfaceC6127p) AbstractC7274f.m34247y();
        loop0: while (true) {
            objM35228c = AbstractC7631b.m35228c(c7281m, j8, interfaceC6127p);
            if (!AbstractC7613C.m35181c(objM35228c)) {
                AbstractC7612B abstractC7612BM35180b = AbstractC7613C.m35180b(objM35228c);
                while (true) {
                    AbstractC7612B abstractC7612B = (AbstractC7612B) atomicReferenceFieldUpdater.get(this);
                    if (abstractC7612B.f32847c >= abstractC7612BM35180b.f32847c) {
                        break loop0;
                    }
                    if (!abstractC7612BM35180b.m35178u()) {
                        break;
                    }
                    if (AbstractC3437b.m15612a(atomicReferenceFieldUpdater, this, abstractC7612B, abstractC7612BM35180b)) {
                        if (!abstractC7612B.m35176p()) {
                            break loop0;
                        }
                        abstractC7612B.m35240n();
                        break loop0;
                    }
                    if (abstractC7612BM35180b.m35176p()) {
                        abstractC7612BM35180b.m35240n();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC7613C.m35181c(objM35228c)) {
            m34125T();
            m34099D0(j8, c7281m);
            m34170q0(this, 0L, 1, null);
            return null;
        }
        C7281m c7281m2 = (C7281m) AbstractC7613C.m35180b(objM35228c);
        if (c7281m2.f32847c <= j8) {
            return c7281m2;
        }
        long j10 = c7281m2.f32847c;
        int i8 = AbstractC7274f.f31483b;
        if (f31459s.compareAndSet(this, j9 + 1, j10 * ((long) i8))) {
            m34168p0((c7281m2.f32847c * ((long) i8)) - j9);
        } else {
            m34170q0(this, 0L, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    private final void m34131W0(InterfaceC7041f1 interfaceC7041f1) {
        m34135Y0(interfaceC7041f1, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final C7281m m34132X(long j8, C7281m c7281m) {
        Object objM35228c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31462v;
        InterfaceC6127p interfaceC6127p = (InterfaceC6127p) AbstractC7274f.m34247y();
        loop0: while (true) {
            objM35228c = AbstractC7631b.m35228c(c7281m, j8, interfaceC6127p);
            if (!AbstractC7613C.m35181c(objM35228c)) {
                AbstractC7612B abstractC7612BM35180b = AbstractC7613C.m35180b(objM35228c);
                while (true) {
                    AbstractC7612B abstractC7612B = (AbstractC7612B) atomicReferenceFieldUpdater.get(this);
                    if (abstractC7612B.f32847c >= abstractC7612BM35180b.f32847c) {
                        break loop0;
                    }
                    if (!abstractC7612BM35180b.m35178u()) {
                        break;
                    }
                    if (AbstractC3437b.m15612a(atomicReferenceFieldUpdater, this, abstractC7612B, abstractC7612BM35180b)) {
                        if (!abstractC7612B.m35176p()) {
                            break loop0;
                        }
                        abstractC7612B.m35240n();
                        break loop0;
                    }
                    if (abstractC7612BM35180b.m35176p()) {
                        abstractC7612BM35180b.m35240n();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC7613C.m35181c(objM35228c)) {
            m34125T();
            if (c7281m.f32847c * ((long) AbstractC7274f.f31483b) < m34202m0()) {
                c7281m.m35235c();
            }
            return null;
        }
        C7281m c7281m2 = (C7281m) AbstractC7613C.m35180b(objM35228c);
        if (!m34182y0() && j8 <= m34139a0() / ((long) AbstractC7274f.f31483b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f31463w;
            while (true) {
                AbstractC7612B abstractC7612B2 = (AbstractC7612B) atomicReferenceFieldUpdater2.get(this);
                if (abstractC7612B2.f32847c >= c7281m2.f32847c || !c7281m2.m35178u()) {
                    break;
                }
                if (AbstractC3437b.m15612a(atomicReferenceFieldUpdater2, this, abstractC7612B2, c7281m2)) {
                    if (!abstractC7612B2.m35176p()) {
                        break;
                    }
                    abstractC7612B2.m35240n();
                    break;
                }
                if (c7281m2.m35176p()) {
                    c7281m2.m35240n();
                }
            }
        }
        long j9 = c7281m2.f32847c;
        if (j9 <= j8) {
            return c7281m2;
        }
        int i8 = AbstractC7274f.f31483b;
        m34162l1(j9 * ((long) i8));
        if (c7281m2.f32847c * ((long) i8) < m34202m0()) {
            c7281m2.m35235c();
        }
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    private final void m34133X0(InterfaceC7041f1 interfaceC7041f1) {
        m34135Y0(interfaceC7041f1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final C7281m m34134Y(long j8, C7281m c7281m) {
        Object objM35228c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31461u;
        InterfaceC6127p interfaceC6127p = (InterfaceC6127p) AbstractC7274f.m34247y();
        loop0: while (true) {
            objM35228c = AbstractC7631b.m35228c(c7281m, j8, interfaceC6127p);
            if (!AbstractC7613C.m35181c(objM35228c)) {
                AbstractC7612B abstractC7612BM35180b = AbstractC7613C.m35180b(objM35228c);
                while (true) {
                    AbstractC7612B abstractC7612B = (AbstractC7612B) atomicReferenceFieldUpdater.get(this);
                    if (abstractC7612B.f32847c >= abstractC7612BM35180b.f32847c) {
                        break loop0;
                    }
                    if (!abstractC7612BM35180b.m35178u()) {
                        break;
                    }
                    if (AbstractC3437b.m15612a(atomicReferenceFieldUpdater, this, abstractC7612B, abstractC7612BM35180b)) {
                        if (!abstractC7612B.m35176p()) {
                            break loop0;
                        }
                        abstractC7612B.m35240n();
                        break loop0;
                    }
                    if (abstractC7612BM35180b.m35176p()) {
                        abstractC7612BM35180b.m35240n();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC7613C.m35181c(objM35228c)) {
            m34125T();
            if (c7281m.f32847c * ((long) AbstractC7274f.f31483b) < m34198i0()) {
                c7281m.m35235c();
            }
            return null;
        }
        C7281m c7281m2 = (C7281m) AbstractC7613C.m35180b(objM35228c);
        long j9 = c7281m2.f32847c;
        if (j9 <= j8) {
            return c7281m2;
        }
        int i8 = AbstractC7274f.f31483b;
        m34163m1(j9 * ((long) i8));
        if (c7281m2.f32847c * ((long) i8) < m34198i0()) {
            c7281m2.m35235c();
        }
        return null;
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m34135Y0(InterfaceC7041f1 interfaceC7041f1, boolean z8) {
        if (interfaceC7041f1 instanceof InterfaceC7058n) {
            InterfaceC2717e interfaceC2717e = (InterfaceC2717e) interfaceC7041f1;
            C2283o.a aVar = C2283o.f9622o;
            interfaceC2717e.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(z8 ? m34148f0() : m34200j0())));
        } else if (interfaceC7041f1 instanceof C7291w) {
            C7062p c7062p = ((C7291w) interfaceC7041f1).f31523n;
            C2283o.a aVar2 = C2283o.f9622o;
            c7062p.resumeWith(C2283o.m10694b(C7279k.m34256b(C7279k.f31506b.m34266a(m34192c0()))));
        } else {
            if (interfaceC7041f1 instanceof a) {
                ((a) interfaceC7041f1).m34217j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC7041f1).toString());
        }
    }

    /* JADX INFO: renamed from: Z0 */
    static /* synthetic */ Object m34137Z0(C7273e c7273e, Object obj, InterfaceC2717e interfaceC2717e) {
        C7281m c7281m;
        C7281m c7281m2 = (C7281m) m34158k0().get(c7273e);
        while (true) {
            long andIncrement = m34161l0().getAndIncrement(c7273e);
            long j8 = andIncrement & 1152921504606846975L;
            boolean zM34179w0 = c7273e.m34179w0(andIncrement);
            int i8 = AbstractC7274f.f31483b;
            long j9 = j8 / ((long) i8);
            int i9 = (int) (j8 % ((long) i8));
            if (c7281m2.f32847c != j9) {
                C7281m c7281mM34134Y = c7273e.m34134Y(j9, c7281m2);
                if (c7281mM34134Y != null) {
                    c7281m = c7281mM34134Y;
                } else if (zM34179w0) {
                    Object objM34110J0 = c7273e.m34110J0(obj, interfaceC2717e);
                    if (objM34110J0 != AbstractC2870b.m13422e()) {
                        break;
                    }
                    return objM34110J0;
                }
            } else {
                c7281m = c7281m2;
            }
            C7273e c7273e2 = c7273e;
            Object obj2 = obj;
            int iM34156j1 = c7273e2.m34156j1(c7281m, i9, obj2, j8, null, zM34179w0);
            if (iM34156j1 == 0) {
                c7281m.m35235c();
                break;
            }
            if (iM34156j1 != 1) {
                if (iM34156j1 == 2) {
                    if (!zM34179w0) {
                        break;
                    }
                    c7281m.m35177t();
                    Object objM34110J1 = c7273e2.m34110J0(obj2, interfaceC2717e);
                    if (objM34110J1 != AbstractC2870b.m13422e()) {
                        break;
                    }
                    return objM34110J1;
                }
                if (iM34156j1 == 3) {
                    Object objM34140a1 = c7273e2.m34140a1(c7281m, i9, obj2, j8, interfaceC2717e);
                    if (objM34140a1 != AbstractC2870b.m13422e()) {
                        break;
                    }
                    return objM34140a1;
                }
                if (iM34156j1 == 4) {
                    if (j8 < c7273e2.m34198i0()) {
                        c7281m.m35235c();
                    }
                    Object objM34110J2 = c7273e2.m34110J0(obj2, interfaceC2717e);
                    if (objM34110J2 != AbstractC2870b.m13422e()) {
                        break;
                    }
                    return objM34110J2;
                }
                if (iM34156j1 == 5) {
                    c7281m.m35235c();
                }
                c7273e = c7273e2;
                c7281m2 = c7281m;
                obj = obj2;
            } else {
                break;
            }
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: a0 */
    private final long m34139a0() {
        return f31459s.get(this);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0102  */
    /* JADX INFO: renamed from: a1 */
    private final Object m34140a1(C7281m c7281m, int i8, Object obj, long j8, InterfaceC2717e interfaceC2717e) {
        C2267A c2267a;
        Object objM33363A;
        C7281m c7281mM34134Y;
        C7062p c7062pM33380b = AbstractC7066r.m33380b(AbstractC2870b.m13420c(interfaceC2717e));
        try {
            int iM34156j1 = m34156j1(c7281m, i8, obj, j8, c7062pM33380b, false);
            if (iM34156j1 == 0) {
                c7281m.m35235c();
                C2283o.a aVar = C2283o.f9622o;
                c2267a = C2267A.f9604a;
            } else {
                if (iM34156j1 != 1) {
                    if (iM34156j1 != 2) {
                        if (iM34156j1 != 4) {
                            String str = "unexpected";
                            if (iM34156j1 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            c7281m.m35235c();
                            C7281m c7281m2 = (C7281m) m34158k0().get(this);
                            while (true) {
                                long andIncrement = m34161l0().getAndIncrement(this);
                                long j9 = 1152921504606846975L & andIncrement;
                                boolean zM34179w0 = m34179w0(andIncrement);
                                int i9 = AbstractC7274f.f31483b;
                                long j10 = j9 / ((long) i9);
                                int i10 = (int) (j9 % ((long) i9));
                                str = str;
                                if (c7281m2.f32847c != j10) {
                                    c7281mM34134Y = m34134Y(j10, c7281m2);
                                    if (c7281mM34134Y == null) {
                                        if (zM34179w0) {
                                        }
                                    }
                                } else {
                                    c7281mM34134Y = c7281m2;
                                }
                                int iM34156j2 = m34156j1(c7281mM34134Y, i10, obj, j9, c7062pM33380b, zM34179w0);
                                if (iM34156j2 == 0) {
                                    c7281mM34134Y.m35235c();
                                    C2283o.a aVar2 = C2283o.f9622o;
                                    c2267a = C2267A.f9604a;
                                } else if (iM34156j2 == 1) {
                                    C2283o.a aVar3 = C2283o.f9622o;
                                    c2267a = C2267A.f9604a;
                                } else if (iM34156j2 == 2) {
                                    if (!zM34179w0) {
                                        C7062p c7062p = AbstractC3325r.m14835a(c7062pM33380b) ? c7062pM33380b : null;
                                        if (c7062p == null) {
                                            break;
                                        }
                                        m34120Q0(c7062p, c7281mM34134Y, i10);
                                        break;
                                    }
                                    c7281mM34134Y.m35177t();
                                } else {
                                    if (iM34156j2 == 3) {
                                        throw new IllegalStateException(str);
                                    }
                                    if (iM34156j2 != 4) {
                                        if (iM34156j2 == 5) {
                                            c7281mM34134Y.m35235c();
                                        }
                                        c7281m2 = c7281mM34134Y;
                                    } else if (j9 < m34198i0()) {
                                        c7281mM34134Y.m35235c();
                                    }
                                }
                            }
                        } else if (j8 < m34198i0()) {
                            c7281m.m35235c();
                        }
                        m34112K0(obj, c7062pM33380b);
                        break;
                    } else {
                        m34120Q0(c7062pM33380b, c7281m, i8);
                    }
                    objM33363A = c7062pM33380b.m33363A();
                    if (objM33363A == AbstractC2870b.m13422e()) {
                        AbstractC6557h.m32030c(interfaceC2717e);
                    }
                    if (objM33363A == AbstractC2870b.m13422e()) {
                        return objM33363A;
                    }
                    return C2267A.f9604a;
                }
                C2283o.a aVar4 = C2283o.f9622o;
                c2267a = C2267A.f9604a;
            }
            c7062pM33380b.resumeWith(C2283o.m10694b(c2267a));
            objM33363A = c7062pM33380b.m33363A();
            if (objM33363A == AbstractC2870b.m13422e()) {
                AbstractC6557h.m32030c(interfaceC2717e);
            }
            if (objM33363A == AbstractC2870b.m13422e()) {
                return objM33363A;
            }
            return C2267A.f9604a;
        } catch (Throwable th) {
            c7062pM33380b.m33368O();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b1 */
    private final boolean m34142b1(long j8) {
        if (m34179w0(j8)) {
            return false;
        }
        return !m34114M(j8 & 1152921504606846975L);
    }

    /* JADX INFO: renamed from: c1 */
    private final boolean m34144c1(Object obj, Object obj2) {
        if (obj instanceof C7291w) {
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C7062p c7062p = ((C7291w) obj).f31523n;
            C7279k c7279kM34256b = C7279k.m34256b(C7279k.f31506b.m34268c(obj2));
            InterfaceC6123l interfaceC6123l = this.f31467o;
            return AbstractC7274f.m34221B(c7062p, c7279kM34256b, (InterfaceC6128q) (interfaceC6123l != null ? m34113L(interfaceC6123l) : null));
        }
        if (obj instanceof a) {
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).m34216i(obj2);
        }
        if (obj instanceof InterfaceC7058n) {
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC7058n interfaceC7058n = (InterfaceC7058n) obj;
            InterfaceC6123l interfaceC6123l2 = this.f31467o;
            return AbstractC7274f.m34221B(interfaceC7058n, obj2, (InterfaceC6128q) (interfaceC6123l2 != null ? m34109J(interfaceC6123l2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX INFO: renamed from: d1 */
    private final boolean m34146d1(Object obj, C7281m c7281m, int i8) {
        if (obj instanceof InterfaceC7058n) {
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return AbstractC7274f.m34222C((InterfaceC7058n) obj, C2267A.f9604a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final Throwable m34148f0() {
        Throwable thM34192c0 = m34192c0();
        return thM34192c0 == null ? new C7285q("Channel was closed") : thM34192c0;
    }

    /* JADX INFO: renamed from: f1 */
    private final boolean m34149f1(C7281m c7281m, int i8, long j8) {
        Object objM34273B = c7281m.m34273B(i8);
        if (!(objM34273B instanceof InterfaceC7041f1) || j8 < f31458r.get(this) || !c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31488g)) {
            return m34151g1(c7281m, i8, j8);
        }
        if (m34146d1(objM34273B, c7281m, i8)) {
            c7281m.m34276F(i8, AbstractC7274f.f31485d);
            return true;
        }
        c7281m.m34276F(i8, AbstractC7274f.f31491j);
        c7281m.m34274C(i8, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m34150g0() {
        return f31462v;
    }

    /* JADX INFO: renamed from: g1 */
    private final boolean m34151g1(C7281m c7281m, int i8, long j8) {
        while (true) {
            Object objM34273B = c7281m.m34273B(i8);
            if (objM34273B instanceof InterfaceC7041f1) {
                if (j8 < f31458r.get(this)) {
                    if (c7281m.m34280v(i8, objM34273B, new C7294z((InterfaceC7041f1) objM34273B))) {
                        return true;
                    }
                } else if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31488g)) {
                    if (m34146d1(objM34273B, c7281m, i8)) {
                        c7281m.m34276F(i8, AbstractC7274f.f31485d);
                        return true;
                    }
                    c7281m.m34276F(i8, AbstractC7274f.f31491j);
                    c7281m.m34274C(i8, false);
                    return false;
                }
            } else {
                if (objM34273B == AbstractC7274f.f31491j) {
                    return false;
                }
                if (objM34273B == null) {
                    if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31486e)) {
                        return true;
                    }
                } else {
                    if (objM34273B == AbstractC7274f.f31485d || objM34273B == AbstractC7274f.f31489h || objM34273B == AbstractC7274f.f31490i || objM34273B == AbstractC7274f.f31492k || objM34273B == AbstractC7274f.m34248z()) {
                        return true;
                    }
                    if (objM34273B != AbstractC7274f.f31487f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM34273B).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m34153h0() {
        return f31458r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public final Object m34154h1(C7281m c7281m, int i8, long j8, Object obj) {
        Object objM34273B = c7281m.m34273B(i8);
        if (objM34273B == null) {
            if (j8 >= (f31457q.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC7274f.f31495n;
                }
                if (c7281m.m34280v(i8, objM34273B, obj)) {
                    m34128V();
                    return AbstractC7274f.f31494m;
                }
            }
        } else if (objM34273B == AbstractC7274f.f31485d && c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31490i)) {
            m34128V();
            return c7281m.m34275D(i8);
        }
        return m34155i1(c7281m, i8, j8, obj);
    }

    /* JADX INFO: renamed from: i1 */
    private final Object m34155i1(C7281m c7281m, int i8, long j8, Object obj) {
        while (true) {
            Object objM34273B = c7281m.m34273B(i8);
            if (objM34273B == null || objM34273B == AbstractC7274f.f31486e) {
                if (j8 < (f31457q.get(this) & 1152921504606846975L)) {
                    if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31489h)) {
                        m34128V();
                        return AbstractC7274f.f31496o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC7274f.f31495n;
                    }
                    if (c7281m.m34280v(i8, objM34273B, obj)) {
                        m34128V();
                        return AbstractC7274f.f31494m;
                    }
                }
            } else {
                if (objM34273B != AbstractC7274f.f31485d) {
                    if (objM34273B != AbstractC7274f.f31491j && objM34273B != AbstractC7274f.f31489h) {
                        if (objM34273B == AbstractC7274f.m34248z()) {
                            m34128V();
                            return AbstractC7274f.f31496o;
                        }
                        if (objM34273B != AbstractC7274f.f31488g && c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31487f)) {
                            boolean z8 = objM34273B instanceof C7294z;
                            if (z8) {
                                objM34273B = ((C7294z) objM34273B).f31524a;
                            }
                            if (m34146d1(objM34273B, c7281m, i8)) {
                                c7281m.m34276F(i8, AbstractC7274f.f31490i);
                                m34128V();
                                return c7281m.m34275D(i8);
                            }
                            c7281m.m34276F(i8, AbstractC7274f.f31491j);
                            c7281m.m34274C(i8, false);
                            if (z8) {
                                m34128V();
                            }
                            return AbstractC7274f.f31496o;
                        }
                    }
                    return AbstractC7274f.f31496o;
                }
                if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31490i)) {
                    m34128V();
                    return c7281m.m34275D(i8);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public final int m34156j1(C7281m c7281m, int i8, Object obj, long j8, Object obj2, boolean z8) {
        c7281m.m34277G(i8, obj);
        if (z8) {
            return m34159k1(c7281m, i8, obj, j8, obj2, z8);
        }
        Object objM34273B = c7281m.m34273B(i8);
        if (objM34273B == null) {
            if (m34114M(j8)) {
                if (c7281m.m34280v(i8, null, AbstractC7274f.f31485d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c7281m.m34280v(i8, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM34273B instanceof InterfaceC7041f1) {
            c7281m.m34281w(i8);
            if (m34144c1(objM34273B, obj)) {
                c7281m.m34276F(i8, AbstractC7274f.f31490i);
                m34186L0();
                return 0;
            }
            if (c7281m.m34282x(i8, AbstractC7274f.f31492k) == AbstractC7274f.f31492k) {
                return 5;
            }
            c7281m.m34274C(i8, true);
            return 5;
        }
        return m34159k1(c7281m, i8, obj, j8, obj2, z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m34158k0() {
        return f31461u;
    }

    /* JADX INFO: renamed from: k1 */
    private final int m34159k1(C7281m c7281m, int i8, Object obj, long j8, Object obj2, boolean z8) {
        while (true) {
            Object objM34273B = c7281m.m34273B(i8);
            if (objM34273B == null) {
                if (!m34114M(j8) || z8) {
                    if (z8) {
                        if (c7281m.m34280v(i8, null, AbstractC7274f.f31491j)) {
                            c7281m.m34274C(i8, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c7281m.m34280v(i8, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c7281m.m34280v(i8, null, AbstractC7274f.f31485d)) {
                    return 1;
                }
            } else {
                if (objM34273B != AbstractC7274f.f31486e) {
                    if (objM34273B == AbstractC7274f.f31492k) {
                        c7281m.m34281w(i8);
                        return 5;
                    }
                    if (objM34273B == AbstractC7274f.f31489h) {
                        c7281m.m34281w(i8);
                        return 5;
                    }
                    if (objM34273B == AbstractC7274f.m34248z()) {
                        c7281m.m34281w(i8);
                        m34125T();
                        return 4;
                    }
                    c7281m.m34281w(i8);
                    if (objM34273B instanceof C7294z) {
                        objM34273B = ((C7294z) objM34273B).f31524a;
                    }
                    if (m34144c1(objM34273B, obj)) {
                        c7281m.m34276F(i8, AbstractC7274f.f31490i);
                        m34186L0();
                        return 0;
                    }
                    if (c7281m.m34282x(i8, AbstractC7274f.f31492k) != AbstractC7274f.f31492k) {
                        c7281m.m34274C(i8, true);
                    }
                    return 5;
                }
                if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31485d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m34161l0() {
        return f31457q;
    }

    /* JADX INFO: renamed from: l1 */
    private final void m34162l1(long j8) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f31458r;
        while (true) {
            long j9 = atomicLongFieldUpdater.get(this);
            if (j9 >= j8) {
                return;
            }
            long j10 = j8;
            if (f31458r.compareAndSet(this, j9, j10)) {
                return;
            } else {
                j8 = j10;
            }
        }
    }

    /* JADX INFO: renamed from: m1 */
    private final void m34163m1(long j8) {
        long j9;
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f31457q;
        do {
            j9 = atomicLongFieldUpdater.get(this);
            j10 = 1152921504606846975L & j9;
            if (j10 >= j8) {
                return;
            }
        } while (!f31457q.compareAndSet(this, j9, AbstractC7274f.m34245w(j10, (int) (j9 >> 60))));
    }

    /* JADX INFO: renamed from: p0 */
    private final void m34168p0(long j8) {
        if ((f31460t.addAndGet(this, j8) & 4611686018427387904L) != 0) {
            while ((f31460t.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    static /* synthetic */ void m34170q0(C7273e c7273e, long j8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i8 & 1) != 0) {
            j8 = 1;
        }
        c7273e.m34168p0(j8);
    }

    /* JADX INFO: renamed from: r0 */
    private final void m34172r0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31465y;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!AbstractC3437b.m15612a(atomicReferenceFieldUpdater, this, obj, obj == null ? AbstractC7274f.f31498q : AbstractC7274f.f31499r));
        if (obj == null) {
            return;
        }
        ((InterfaceC6123l) obj).mo103a(m34192c0());
    }

    /* JADX INFO: renamed from: s0 */
    private final boolean m34174s0(C7281m c7281m, int i8, long j8) {
        Object objM34273B;
        do {
            objM34273B = c7281m.m34273B(i8);
            if (objM34273B != null && objM34273B != AbstractC7274f.f31486e) {
                if (objM34273B == AbstractC7274f.f31485d) {
                    return true;
                }
                if (objM34273B == AbstractC7274f.f31491j || objM34273B == AbstractC7274f.m34248z() || objM34273B == AbstractC7274f.f31490i || objM34273B == AbstractC7274f.f31489h) {
                    return false;
                }
                if (objM34273B == AbstractC7274f.f31488g) {
                    return true;
                }
                return objM34273B != AbstractC7274f.f31487f && j8 == m34198i0();
            }
        } while (!c7281m.m34280v(i8, objM34273B, AbstractC7274f.f31489h));
        m34128V();
        return false;
    }

    /* JADX INFO: renamed from: t0 */
    private final boolean m34175t0(long j8, boolean z8) {
        int i8 = (int) (j8 >> 60);
        if (i8 == 0 || i8 == 1) {
            return false;
        }
        if (i8 == 2) {
            m34123S(j8 & 1152921504606846975L);
            return (z8 && m34204o0()) ? false : true;
        }
        if (i8 == 3) {
            m34121R(j8 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i8).toString());
    }

    /* JADX INFO: renamed from: v0 */
    private final boolean m34177v0(long j8) {
        return m34175t0(j8, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public final boolean m34179w0(long j8) {
        return m34175t0(j8, false);
    }

    /* JADX INFO: renamed from: y0 */
    private final boolean m34182y0() {
        long jM34139a0 = m34139a0();
        return jM34139a0 == 0 || jM34139a0 == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: z0 */
    private final long m34184z0(C7281m c7281m) {
        do {
            int i8 = AbstractC7274f.f31483b;
            while (true) {
                i8--;
                if (-1 < i8) {
                    long j8 = (c7281m.f32847c * ((long) AbstractC7274f.f31483b)) + ((long) i8);
                    if (j8 >= m34198i0()) {
                        while (true) {
                            Object objM34273B = c7281m.m34273B(i8);
                            if (objM34273B != null && objM34273B != AbstractC7274f.f31486e) {
                                if (objM34273B != AbstractC7274f.f31485d) {
                                    break;
                                }
                                return j8;
                            }
                            if (c7281m.m34280v(i8, objM34273B, AbstractC7274f.m34248z())) {
                                c7281m.m35177t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            c7281m = (C7281m) c7281m.m35237h();
        } while (c7281m != null);
        return -1L;
    }

    /* JADX INFO: renamed from: N */
    public boolean m34188N(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return m34189Q(th, true);
    }

    /* JADX INFO: renamed from: Q */
    protected boolean m34189Q(Throwable th, boolean z8) {
        if (z8) {
            m34093A0();
        }
        boolean zM15612a = AbstractC3437b.m15612a(f31464x, this, AbstractC7274f.f31500s, th);
        if (z8) {
            m34095B0();
        } else {
            m34097C0();
        }
        m34125T();
        m34185G0();
        if (zM15612a) {
            m34172r0();
        }
        return zM15612a;
    }

    /* JADX INFO: renamed from: U */
    protected final void m34190U(long j8) {
        C7281m c7281mM34132X;
        C7629T c7629tM35321c;
        C7281m c7281m = (C7281m) f31462v.get(this);
        while (true) {
            long j9 = f31458r.get(this);
            if (j8 < Math.max(((long) this.f31466n) + j9, m34139a0())) {
                return;
            }
            if (f31458r.compareAndSet(this, j9, 1 + j9)) {
                int i8 = AbstractC7274f.f31483b;
                long j10 = j9 / ((long) i8);
                int i9 = (int) (j9 % ((long) i8));
                if (c7281m.f32847c != j10) {
                    c7281mM34132X = m34132X(j10, c7281m);
                    if (c7281mM34132X == null) {
                        continue;
                    }
                } else {
                    c7281mM34132X = c7281m;
                }
                Object objM34154h1 = m34154h1(c7281mM34132X, i9, j9, null);
                if (objM34154h1 != AbstractC7274f.f31496o) {
                    c7281mM34132X.m35235c();
                    InterfaceC6123l interfaceC6123l = this.f31467o;
                    if (interfaceC6123l != null && (c7629tM35321c = AbstractC7653x.m35321c(interfaceC6123l, objM34154h1, null, 2, null)) != null) {
                        throw c7629tM35321c;
                    }
                } else if (j9 < m34202m0()) {
                    c7281mM34132X.m35235c();
                }
                c7281m = c7281mM34132X;
            }
        }
    }

    @Override // p416s7.InterfaceC7292x
    /* JADX INFO: renamed from: b */
    public Object mo34191b(InterfaceC2717e interfaceC2717e) {
        return m34124S0(this, interfaceC2717e);
    }

    /* JADX INFO: renamed from: c0 */
    protected final Throwable m34192c0() {
        return (Throwable) f31464x.get(this);
    }

    @Override // p416s7.InterfaceC7292x
    /* JADX INFO: renamed from: d */
    public Object mo34193d() {
        C7281m c7281mM34132X;
        long j8 = f31458r.get(this);
        long j9 = f31457q.get(this);
        if (m34177v0(j9)) {
            return C7279k.f31506b.m34266a(m34192c0());
        }
        if (j8 >= (j9 & 1152921504606846975L)) {
            return C7279k.f31506b.m34267b();
        }
        Object obj = AbstractC7274f.f31492k;
        C7281m c7281m = (C7281m) m34150g0().get(this);
        while (!m34207u0()) {
            long andIncrement = m34153h0().getAndIncrement(this);
            int i8 = AbstractC7274f.f31483b;
            long j10 = andIncrement / ((long) i8);
            int i9 = (int) (andIncrement % ((long) i8));
            if (c7281m.f32847c != j10) {
                c7281mM34132X = m34132X(j10, c7281m);
                if (c7281mM34132X == null) {
                    continue;
                }
            } else {
                c7281mM34132X = c7281m;
            }
            Object objM34154h1 = m34154h1(c7281mM34132X, i9, andIncrement, obj);
            if (objM34154h1 == AbstractC7274f.f31494m) {
                InterfaceC7041f1 interfaceC7041f1 = obj instanceof InterfaceC7041f1 ? (InterfaceC7041f1) obj : null;
                if (interfaceC7041f1 != null) {
                    m34119P0(interfaceC7041f1, c7281mM34132X, i9);
                }
                m34203n1(andIncrement);
                c7281mM34132X.m35177t();
                return C7279k.f31506b.m34267b();
            }
            if (objM34154h1 != AbstractC7274f.f31496o) {
                if (objM34154h1 == AbstractC7274f.f31495n) {
                    throw new IllegalStateException("unexpected");
                }
                c7281mM34132X.m35235c();
                return C7279k.f31506b.m34268c(objM34154h1);
            }
            if (andIncrement < m34202m0()) {
                c7281mM34132X.m35235c();
            }
            c7281m = c7281mM34132X;
        }
        return C7279k.f31506b.m34266a(m34192c0());
    }

    /* JADX INFO: renamed from: e1 */
    protected final Object m34194e1(Object obj) {
        C7281m c7281mM34134Y;
        Object obj2 = AbstractC7274f.f31485d;
        C7281m c7281m = (C7281m) m34158k0().get(this);
        while (true) {
            long andIncrement = m34161l0().getAndIncrement(this);
            long j8 = 1152921504606846975L & andIncrement;
            boolean zM34179w0 = m34179w0(andIncrement);
            int i8 = AbstractC7274f.f31483b;
            long j9 = j8 / ((long) i8);
            int i9 = (int) (j8 % ((long) i8));
            if (c7281m.f32847c != j9) {
                c7281mM34134Y = m34134Y(j9, c7281m);
                if (c7281mM34134Y == null) {
                    if (zM34179w0) {
                        return C7279k.f31506b.m34266a(m34200j0());
                    }
                }
            } else {
                c7281mM34134Y = c7281m;
            }
            Object obj3 = obj;
            int iM34156j1 = m34156j1(c7281mM34134Y, i9, obj3, j8, obj2, zM34179w0);
            c7281m = c7281mM34134Y;
            if (iM34156j1 == 0) {
                c7281m.m35235c();
                return C7279k.f31506b.m34268c(C2267A.f9604a);
            }
            if (iM34156j1 == 1) {
                return C7279k.f31506b.m34268c(C2267A.f9604a);
            }
            if (iM34156j1 == 2) {
                if (zM34179w0) {
                    c7281m.m35177t();
                    return C7279k.f31506b.m34266a(m34200j0());
                }
                InterfaceC7041f1 interfaceC7041f1 = obj2 instanceof InterfaceC7041f1 ? (InterfaceC7041f1) obj2 : null;
                if (interfaceC7041f1 != null) {
                    m34120Q0(interfaceC7041f1, c7281m, i9);
                }
                m34190U((c7281m.f32847c * ((long) i8)) + ((long) i9));
                return C7279k.f31506b.m34268c(C2267A.f9604a);
            }
            if (iM34156j1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM34156j1 == 4) {
                if (j8 < m34198i0()) {
                    c7281m.m35235c();
                }
                return C7279k.f31506b.m34266a(m34200j0());
            }
            if (iM34156j1 == 5) {
                c7281m.m35235c();
            }
            obj = obj3;
        }
    }

    @Override // p416s7.InterfaceC7292x
    /* JADX INFO: renamed from: f */
    public Object mo34195f(InterfaceC2717e interfaceC2717e) {
        return m34122R0(this, interfaceC2717e);
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: g */
    public boolean mo34196g(Throwable th) {
        return m34189Q(th, false);
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: i */
    public Object mo34197i(Object obj, InterfaceC2717e interfaceC2717e) {
        return m34137Z0(this, obj, interfaceC2717e);
    }

    /* JADX INFO: renamed from: i0 */
    public final long m34198i0() {
        return f31458r.get(this);
    }

    @Override // p416s7.InterfaceC7292x
    public InterfaceC7277i iterator() {
        return new a();
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: j */
    public void mo34199j(InterfaceC6123l interfaceC6123l) {
        if (AbstractC3437b.m15612a(f31465y, this, null, interfaceC6123l)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31465y;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != AbstractC7274f.f31498q) {
                if (obj == AbstractC7274f.f31499r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!AbstractC3437b.m15612a(f31465y, this, AbstractC7274f.f31498q, AbstractC7274f.f31499r));
        interfaceC6123l.mo103a(m34192c0());
    }

    /* JADX INFO: renamed from: j0 */
    protected final Throwable m34200j0() {
        Throwable thM34192c0 = m34192c0();
        return thM34192c0 == null ? new C7286r("Channel was closed") : thM34192c0;
    }

    @Override // p416s7.InterfaceC7292x
    /* JADX INFO: renamed from: m */
    public final void mo34201m(CancellationException cancellationException) {
        m34188N(cancellationException);
    }

    /* JADX INFO: renamed from: m0 */
    public final long m34202m0() {
        return f31457q.get(this) & 1152921504606846975L;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m34203n1(long j8) {
        C7273e c7273e = this;
        if (c7273e.m34182y0()) {
            return;
        }
        while (c7273e.m34139a0() <= j8) {
            c7273e = this;
        }
        int i8 = AbstractC7274f.f31484c;
        for (int i9 = 0; i9 < i8; i9++) {
            long jM34139a0 = c7273e.m34139a0();
            if (jM34139a0 == (4611686018427387903L & f31460t.get(c7273e)) && jM34139a0 == c7273e.m34139a0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f31460t;
        while (true) {
            long j9 = atomicLongFieldUpdater.get(c7273e);
            if (atomicLongFieldUpdater.compareAndSet(c7273e, j9, AbstractC7274f.m34244v(j9 & 4611686018427387903L, true))) {
                break;
            } else {
                c7273e = this;
            }
        }
        while (true) {
            long jM34139a1 = c7273e.m34139a0();
            long j10 = f31460t.get(c7273e);
            long j11 = j10 & 4611686018427387903L;
            boolean z8 = (4611686018427387904L & j10) != 0;
            if (jM34139a1 == j11 && jM34139a1 == c7273e.m34139a0()) {
                break;
            }
            if (z8) {
                c7273e = this;
            } else {
                c7273e = this;
                f31460t.compareAndSet(c7273e, j10, AbstractC7274f.m34244v(j11, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f31460t;
        while (true) {
            long j12 = atomicLongFieldUpdater2.get(c7273e);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(c7273e, j12, AbstractC7274f.m34244v(j12 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            c7273e = this;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m34204o0() {
        while (true) {
            C7281m c7281mM34132X = (C7281m) f31462v.get(this);
            long jM34198i0 = m34198i0();
            if (m34202m0() <= jM34198i0) {
                return false;
            }
            int i8 = AbstractC7274f.f31483b;
            long j8 = jM34198i0 / ((long) i8);
            if (c7281mM34132X.f32847c == j8 || (c7281mM34132X = m34132X(j8, c7281mM34132X)) != null) {
                c7281mM34132X.m35235c();
                if (m34174s0(c7281mM34132X, (int) (jM34198i0 % ((long) i8)), jM34198i0)) {
                    return true;
                }
                f31458r.compareAndSet(this, jM34198i0, 1 + jM34198i0);
            } else if (((C7281m) f31462v.get(this)).f32847c < j8) {
                return false;
            }
        }
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: t */
    public Object mo34205t(Object obj) {
        C7281m c7281mM34134Y;
        if (m34142b1(f31457q.get(this))) {
            return C7279k.f31506b.m34267b();
        }
        Object obj2 = AbstractC7274f.f31491j;
        C7281m c7281m = (C7281m) m34158k0().get(this);
        while (true) {
            long andIncrement = m34161l0().getAndIncrement(this);
            long j8 = 1152921504606846975L & andIncrement;
            boolean zM34179w0 = m34179w0(andIncrement);
            int i8 = AbstractC7274f.f31483b;
            long j9 = j8 / ((long) i8);
            int i9 = (int) (j8 % ((long) i8));
            if (c7281m.f32847c != j9) {
                c7281mM34134Y = m34134Y(j9, c7281m);
                if (c7281mM34134Y == null) {
                    if (zM34179w0) {
                        return C7279k.f31506b.m34266a(m34200j0());
                    }
                }
            } else {
                c7281mM34134Y = c7281m;
            }
            Object obj3 = obj;
            int iM34156j1 = m34156j1(c7281mM34134Y, i9, obj3, j8, obj2, zM34179w0);
            c7281m = c7281mM34134Y;
            if (iM34156j1 == 0) {
                c7281m.m35235c();
                return C7279k.f31506b.m34268c(C2267A.f9604a);
            }
            if (iM34156j1 == 1) {
                return C7279k.f31506b.m34268c(C2267A.f9604a);
            }
            if (iM34156j1 == 2) {
                if (zM34179w0) {
                    c7281m.m35177t();
                    return C7279k.f31506b.m34266a(m34200j0());
                }
                InterfaceC7041f1 interfaceC7041f1 = obj2 instanceof InterfaceC7041f1 ? (InterfaceC7041f1) obj2 : null;
                if (interfaceC7041f1 != null) {
                    m34120Q0(interfaceC7041f1, c7281m, i9);
                }
                c7281m.m35177t();
                return C7279k.f31506b.m34267b();
            }
            if (iM34156j1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM34156j1 == 4) {
                if (j8 < m34198i0()) {
                    c7281m.m35235c();
                }
                return C7279k.f31506b.m34266a(m34200j0());
            }
            if (iM34156j1 == 5) {
                c7281m.m35235c();
            }
            obj = obj3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i8 = (int) (f31457q.get(this) >> 60);
        if (i8 == 2) {
            sb.append("closed,");
        } else if (i8 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f31466n + ',');
        sb.append("data=[");
        int i9 = 0;
        boolean z8 = true;
        List listM = AbstractC2370p.m11039m(f31462v.get(this), f31461u.get(this), f31463w.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (((C7281m) obj) != AbstractC7274f.f31482a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j8 = ((C7281m) next).f32847c;
            do {
                Object next2 = it.next();
                long j9 = ((C7281m) next2).f32847c;
                if (j8 > j9) {
                    next = next2;
                    j8 = j9;
                }
            } while (it.hasNext());
        }
        C7281m c7281m = (C7281m) next;
        long jM34198i0 = m34198i0();
        long jM34202m0 = m34202m0();
        loop2: while (true) {
            int i10 = AbstractC7274f.f31483b;
            int i11 = i9;
            while (i11 < i10) {
                long j10 = (c7281m.f32847c * ((long) AbstractC7274f.f31483b)) + ((long) i11);
                if (j10 >= jM34202m0 && j10 >= jM34198i0) {
                    break loop2;
                }
                Object objM34273B = c7281m.m34273B(i11);
                Object objM34272A = c7281m.m34272A(i11);
                boolean z9 = z8;
                if (objM34273B instanceof InterfaceC7058n) {
                    string = (j10 >= jM34198i0 || j10 < jM34202m0) ? (j10 >= jM34202m0 || j10 < jM34198i0) ? "cont" : "send" : "receive";
                } else if (objM34273B instanceof C7291w) {
                    string = "receiveCatching";
                } else if (objM34273B instanceof C7294z) {
                    string = "EB(" + objM34273B + ')';
                } else if (AbstractC6232n.m30999a(objM34273B, AbstractC7274f.f31487f) || AbstractC6232n.m30999a(objM34273B, AbstractC7274f.f31488g)) {
                    string = "resuming_sender";
                } else {
                    if (objM34273B != null && !AbstractC6232n.m30999a(objM34273B, AbstractC7274f.f31486e) && !AbstractC6232n.m30999a(objM34273B, AbstractC7274f.f31490i) && !AbstractC6232n.m30999a(objM34273B, AbstractC7274f.f31489h) && !AbstractC6232n.m30999a(objM34273B, AbstractC7274f.f31492k) && !AbstractC6232n.m30999a(objM34273B, AbstractC7274f.f31491j) && !AbstractC6232n.m30999a(objM34273B, AbstractC7274f.m34248z())) {
                        string = objM34273B.toString();
                    }
                    i11++;
                    z8 = z9;
                }
                if (objM34272A != null) {
                    sb.append('(' + string + ',' + objM34272A + "),");
                } else {
                    sb.append(string + ',');
                }
                i11++;
                z8 = z9;
            }
            boolean z10 = z8;
            c7281m = (C7281m) c7281m.m35236f();
            if (c7281m == null) {
                break;
            }
            z8 = z10;
            i9 = 0;
        }
        if (AbstractC6817n.m32562Z0(sb) == ',') {
            AbstractC6232n.m31002d(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: u */
    public boolean mo34206u() {
        return m34179w0(f31457q.get(this));
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m34207u0() {
        return m34177v0(f31457q.get(this));
    }

    /* JADX INFO: renamed from: x0 */
    protected boolean mo34208x0() {
        return false;
    }

    /* JADX INFO: renamed from: G0 */
    protected void m34185G0() {
    }

    /* JADX INFO: renamed from: L0 */
    protected void m34186L0() {
    }

    /* JADX INFO: renamed from: M0 */
    protected void m34187M0() {
    }
}
