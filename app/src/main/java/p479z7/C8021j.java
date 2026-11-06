package p479z7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7066r;
import p398q7.C7062p;
import p398q7.InterfaceC7041f1;
import p398q7.InterfaceC7058n;
import p416s7.AbstractC7280l;
import p443v7.AbstractC7612B;
import p443v7.AbstractC7613C;
import p443v7.AbstractC7631b;

/* JADX INFO: renamed from: z7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C8021j {

    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f35511p = AtomicReferenceFieldUpdater.newUpdater(C8021j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: q */
    private static final /* synthetic */ AtomicLongFieldUpdater f35512q = AtomicLongFieldUpdater.newUpdater(C8021j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f35513r = AtomicReferenceFieldUpdater.newUpdater(C8021j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: s */
    private static final /* synthetic */ AtomicLongFieldUpdater f35514s = AtomicLongFieldUpdater.newUpdater(C8021j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f35515t = AtomicIntegerFieldUpdater.newUpdater(C8021j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;

    /* JADX INFO: renamed from: n */
    private final int f35516n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC6128q f35517o;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: renamed from: z7.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class a extends AbstractC6230l implements InterfaceC6127p {

        /* JADX INFO: renamed from: w */
        public static final a f35518w = new a();

        a() {
            super(2, AbstractC8023l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // p295f7.InterfaceC6127p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m37610n(((Number) obj).longValue(), (C8024m) obj2);
        }

        /* JADX INFO: renamed from: n */
        public final C8024m m37610n(long j8, C8024m c8024m) {
            return AbstractC8023l.m37621j(j8, c8024m);
        }
    }

    /* JADX INFO: renamed from: z7.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class b extends AbstractC6230l implements InterfaceC6127p {

        /* JADX INFO: renamed from: w */
        public static final b f35519w = new b();

        b() {
            super(2, AbstractC8023l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // p295f7.InterfaceC6127p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m37611n(((Number) obj).longValue(), (C8024m) obj2);
        }

        /* JADX INFO: renamed from: n */
        public final C8024m m37611n(long j8, C8024m c8024m) {
            return AbstractC8023l.m37621j(j8, c8024m);
        }
    }

    public C8021j(int i8, int i9) {
        this.f35516n = i8;
        if (i8 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i8).toString());
        }
        if (i9 < 0 || i9 > i8) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i8).toString());
        }
        C8024m c8024m = new C8024m(0L, null, 2);
        this.head$volatile = c8024m;
        this.tail$volatile = c8024m;
        this._availablePermits$volatile = i8 - i9;
        this.f35517o = new InterfaceC6128q() { // from class: z7.i
            @Override // p295f7.InterfaceC6128q
            /* JADX INFO: renamed from: e */
            public final Object mo2553e(Object obj, Object obj2, Object obj3) {
                return C8021j.m37602t(this.f35510n, (Throwable) obj, (C2267A) obj2, (InterfaceC2721i) obj3);
            }
        };
    }

    /* JADX INFO: renamed from: h */
    private final Object m37593h(InterfaceC2717e interfaceC2717e) {
        C7062p c7062pM33380b = AbstractC7066r.m33380b(AbstractC2870b.m13420c(interfaceC2717e));
        try {
            if (!m37594i(c7062pM33380b)) {
                m37608g(c7062pM33380b);
            }
            Object objM33363A = c7062pM33380b.m33363A();
            if (objM33363A == AbstractC2870b.m13422e()) {
                AbstractC6557h.m32030c(interfaceC2717e);
            }
            return objM33363A == AbstractC2870b.m13422e() ? objM33363A : C2267A.f9604a;
        } catch (Throwable th) {
            c7062pM33380b.m33368O();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final boolean m37594i(InterfaceC7041f1 interfaceC7041f1) {
        Object objM35228c;
        C8024m c8024m = (C8024m) f35513r.get(this);
        long andIncrement = f35514s.getAndIncrement(this);
        a aVar = a.f35518w;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35513r;
        long j8 = andIncrement / ((long) AbstractC8023l.f35525f);
        loop0: while (true) {
            objM35228c = AbstractC7631b.m35228c(c8024m, j8, aVar);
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
        C8024m c8024m2 = (C8024m) AbstractC7613C.m35180b(objM35228c);
        int i8 = (int) (andIncrement % ((long) AbstractC8023l.f35525f));
        if (AbstractC7280l.m34269a(c8024m2.m37622v(), i8, null, interfaceC7041f1)) {
            interfaceC7041f1.mo33280a(c8024m2, i8);
            return true;
        }
        if (!AbstractC7280l.m34269a(c8024m2.m37622v(), i8, AbstractC8023l.f35521b, AbstractC8023l.f35522c)) {
            return false;
        }
        if (interfaceC7041f1 instanceof InterfaceC7058n) {
            AbstractC6232n.m31001c(interfaceC7041f1, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC7058n) interfaceC7041f1).mo33334o(C2267A.f9604a, this.f35517o);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + interfaceC7041f1).toString());
    }

    /* JADX INFO: renamed from: j */
    private final void m37595j() {
        int i8;
        do {
            i8 = f35515t.get(this);
            if (i8 <= this.f35516n) {
                return;
            }
        } while (!f35515t.compareAndSet(this, i8, this.f35516n));
    }

    /* JADX INFO: renamed from: l */
    private final int m37596l() {
        int andDecrement;
        do {
            andDecrement = f35515t.getAndDecrement(this);
        } while (andDecrement > this.f35516n);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final C2267A m37602t(C8021j c8021j, Throwable th, C2267A c2267a, InterfaceC2721i interfaceC2721i) {
        c8021j.m37606b();
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: v */
    private final boolean m37603v(Object obj) {
        if (!(obj instanceof InterfaceC7058n)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC7058n interfaceC7058n = (InterfaceC7058n) obj;
        Object objMo33336q = interfaceC7058n.mo33336q(C2267A.f9604a, null, this.f35517o);
        if (objMo33336q == null) {
            return false;
        }
        interfaceC7058n.mo33338w(objMo33336q);
        return true;
    }

    /* JADX INFO: renamed from: w */
    private final boolean m37604w() {
        Object objM35228c;
        C8024m c8024m = (C8024m) f35511p.get(this);
        long andIncrement = f35512q.getAndIncrement(this);
        long j8 = andIncrement / ((long) AbstractC8023l.f35525f);
        b bVar = b.f35519w;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35511p;
        loop0: while (true) {
            objM35228c = AbstractC7631b.m35228c(c8024m, j8, bVar);
            if (AbstractC7613C.m35181c(objM35228c)) {
                break;
            }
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
        }
        C8024m c8024m2 = (C8024m) AbstractC7613C.m35180b(objM35228c);
        c8024m2.m35235c();
        if (c8024m2.f32847c > j8) {
            return false;
        }
        int i8 = (int) (andIncrement % ((long) AbstractC8023l.f35525f));
        Object andSet = c8024m2.m37622v().getAndSet(i8, AbstractC8023l.f35521b);
        if (andSet != null) {
            if (andSet == AbstractC8023l.f35524e) {
                return false;
            }
            return m37603v(andSet);
        }
        int i9 = AbstractC8023l.f35520a;
        for (int i10 = 0; i10 < i9; i10++) {
            if (c8024m2.m37622v().get(i8) == AbstractC8023l.f35522c) {
                return true;
            }
        }
        return !AbstractC7280l.m34269a(c8024m2.m37622v(), i8, AbstractC8023l.f35521b, AbstractC8023l.f35523d);
    }

    /* JADX INFO: renamed from: a */
    public final int m37605a() {
        return Math.max(f35515t.get(this), 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m37606b() {
        do {
            int andIncrement = f35515t.getAndIncrement(this);
            if (andIncrement >= this.f35516n) {
                m37595j();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f35516n).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m37604w());
    }

    /* JADX INFO: renamed from: d */
    public final Object m37607d(InterfaceC2717e interfaceC2717e) {
        if (m37596l() > 0) {
            return C2267A.f9604a;
        }
        Object objM37593h = m37593h(interfaceC2717e);
        return objM37593h == AbstractC2870b.m13422e() ? objM37593h : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: g */
    protected final void m37608g(InterfaceC7058n interfaceC7058n) {
        while (m37596l() <= 0) {
            AbstractC6232n.m31001c(interfaceC7058n, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m37594i((InterfaceC7041f1) interfaceC7058n)) {
                return;
            }
        }
        interfaceC7058n.mo33334o(C2267A.f9604a, this.f35517o);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m37609u() {
        while (true) {
            int i8 = f35515t.get(this);
            if (i8 > this.f35516n) {
                m37595j();
            } else {
                if (i8 <= 0) {
                    return false;
                }
                if (f35515t.compareAndSet(this, i8, i8 - 1)) {
                    return true;
                }
            }
        }
    }
}
