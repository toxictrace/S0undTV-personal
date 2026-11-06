package p398q7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.AbstractC2269a;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p305g7.C6214B;
import p443v7.C7645p;

/* JADX INFO: renamed from: q7.H0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6988H0 implements InterfaceC6976B0, InterfaceC7076w, InterfaceC7006Q0 {

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30670n = AtomicReferenceFieldUpdater.newUpdater(C6988H0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: o */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30671o = AtomicReferenceFieldUpdater.newUpdater(C6988H0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: q7.H0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends C7062p {

        /* JADX INFO: renamed from: v */
        private final C6988H0 f30672v;

        public a(InterfaceC2717e interfaceC2717e, C6988H0 c6988h0) {
            super(interfaceC2717e, 1);
            this.f30672v = c6988h0;
        }

        @Override // p398q7.C7062p
        /* JADX INFO: renamed from: M */
        protected String mo33145M() {
            return "AwaitContinuation";
        }

        @Override // p398q7.C7062p
        /* JADX INFO: renamed from: y */
        public Throwable mo33146y(InterfaceC6976B0 interfaceC6976B0) {
            Throwable thM33154f;
            Object objM33131a0 = this.f30672v.m33131a0();
            if (!(objM33131a0 instanceof c) || (thM33154f = ((c) objM33131a0).m33154f()) == null) {
                return objM33131a0 instanceof C6977C ? ((C6977C) objM33131a0).f30664a : interfaceC6976B0.mo33047V();
            }
            return thM33154f;
        }
    }

    /* JADX INFO: renamed from: q7.H0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends AbstractC6986G0 {

        /* JADX INFO: renamed from: r */
        private final C6988H0 f30673r;

        /* JADX INFO: renamed from: s */
        private final c f30674s;

        /* JADX INFO: renamed from: t */
        private final C7074v f30675t;

        /* JADX INFO: renamed from: u */
        private final Object f30676u;

        public b(C6988H0 c6988h0, c cVar, C7074v c7074v, Object obj) {
            this.f30673r = c6988h0;
            this.f30674s = cVar;
            this.f30675t = c7074v;
            this.f30676u = obj;
        }

        @Override // p398q7.AbstractC6986G0
        /* JADX INFO: renamed from: w */
        public boolean mo33039w() {
            return false;
        }

        @Override // p398q7.AbstractC6986G0
        /* JADX INFO: renamed from: x */
        public void mo33040x(Throwable th) {
            this.f30673r.m33098M(this.f30674s, this.f30675t, this.f30676u);
        }
    }

    /* JADX INFO: renamed from: q7.H0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements InterfaceC7079x0 {

        /* JADX INFO: renamed from: o */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f30677o = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: p */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f30678p = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: q */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f30679q = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: n */
        private final C6998M0 f30680n;

        public c(C6998M0 c6998m0, boolean z8, Throwable th) {
            this.f30680n = c6998m0;
            this._isCompleting$volatile = z8 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        /* JADX INFO: renamed from: d */
        private final ArrayList m33147d() {
            return new ArrayList(4);
        }

        /* JADX INFO: renamed from: e */
        private final Object m33148e() {
            return f30679q.get(this);
        }

        /* JADX INFO: renamed from: o */
        private final void m33152o(Object obj) {
            f30679q.set(this, obj);
        }

        @Override // p398q7.InterfaceC7079x0
        /* JADX INFO: renamed from: a */
        public boolean mo33084a() {
            return m33154f() == null;
        }

        @Override // p398q7.InterfaceC7079x0
        /* JADX INFO: renamed from: b */
        public C6998M0 mo33085b() {
            return this.f30680n;
        }

        /* JADX INFO: renamed from: c */
        public final void m33153c(Throwable th) {
            Throwable thM33154f = m33154f();
            if (thM33154f == null) {
                m33160p(th);
                return;
            }
            if (th == thM33154f) {
                return;
            }
            Object objM33148e = m33148e();
            if (objM33148e == null) {
                m33152o(th);
                return;
            }
            if (objM33148e instanceof Throwable) {
                if (th == objM33148e) {
                    return;
                }
                ArrayList arrayListM33147d = m33147d();
                arrayListM33147d.add(objM33148e);
                arrayListM33147d.add(th);
                m33152o(arrayListM33147d);
                return;
            }
            if (objM33148e instanceof ArrayList) {
                ((ArrayList) objM33148e).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objM33148e).toString());
        }

        /* JADX INFO: renamed from: f */
        public final Throwable m33154f() {
            return (Throwable) f30678p.get(this);
        }

        /* JADX INFO: renamed from: j */
        public final boolean m33155j() {
            return m33154f() != null;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m33156k() {
            return f30677o.get(this) == 1;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m33157l() {
            return m33148e() == AbstractC6990I0.f30685e;
        }

        /* JADX INFO: renamed from: m */
        public final List m33158m(Throwable th) {
            ArrayList arrayListM33147d;
            Object objM33148e = m33148e();
            if (objM33148e == null) {
                arrayListM33147d = m33147d();
            } else if (objM33148e instanceof Throwable) {
                ArrayList arrayListM33147d2 = m33147d();
                arrayListM33147d2.add(objM33148e);
                arrayListM33147d = arrayListM33147d2;
            } else {
                if (!(objM33148e instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objM33148e).toString());
                }
                arrayListM33147d = (ArrayList) objM33148e;
            }
            Throwable thM33154f = m33154f();
            if (thM33154f != null) {
                arrayListM33147d.add(0, thM33154f);
            }
            if (th != null && !AbstractC6232n.m30999a(th, thM33154f)) {
                arrayListM33147d.add(th);
            }
            m33152o(AbstractC6990I0.f30685e);
            return arrayListM33147d;
        }

        /* JADX INFO: renamed from: n */
        public final void m33159n(boolean z8) {
            f30677o.set(this, z8 ? 1 : 0);
        }

        /* JADX INFO: renamed from: p */
        public final void m33160p(Throwable th) {
            f30678p.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + m33155j() + ", completing=" + m33156k() + ", rootCause=" + m33154f() + ", exceptions=" + m33148e() + ", list=" + mo33085b() + ']';
        }
    }

    public C6988H0(boolean z8) {
        this._state$volatile = z8 ? AbstractC6990I0.f30687g : AbstractC6990I0.f30686f;
    }

    /* JADX INFO: renamed from: B0 */
    private final int m33088B0(Object obj) {
        if (obj instanceof C7053k0) {
            if (((C7053k0) obj).mo33084a()) {
                return 0;
            }
            if (!AbstractC3437b.m15612a(f30670n, this, obj, AbstractC6990I0.f30687g)) {
                return -1;
            }
            mo33142u0();
            return 1;
        }
        if (!(obj instanceof C7077w0)) {
            return 0;
        }
        if (!AbstractC3437b.m15612a(f30670n, this, obj, ((C7077w0) obj).mo33085b())) {
            return -1;
        }
        mo33142u0();
        return 1;
    }

    /* JADX INFO: renamed from: C */
    private final Object m33089C(InterfaceC2717e interfaceC2717e) {
        a aVar = new a(AbstractC2870b.m13420c(interfaceC2717e), this);
        aVar.m33365G();
        AbstractC7066r.m33379a(aVar, AbstractC6984F0.m33082h(this, false, new C7007R0(aVar), 1, null));
        Object objM33363A = aVar.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A;
    }

    /* JADX INFO: renamed from: C0 */
    private final String m33090C0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC7079x0) {
                return ((InterfaceC7079x0) obj).mo33084a() ? "Active" : "New";
            }
            return obj instanceof C6977C ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.m33155j()) {
            return "Cancelling";
        }
        return cVar.m33156k() ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ CancellationException m33091E0(C6988H0 c6988h0, Throwable th, String str, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i8 & 1) != 0) {
            str = null;
        }
        return c6988h0.m33120D0(th, str);
    }

    /* JADX INFO: renamed from: G */
    private final Object m33092G(Object obj) {
        Object objM33096K0;
        do {
            Object objM33131a0 = m33131a0();
            if (!(objM33131a0 instanceof InterfaceC7079x0) || ((objM33131a0 instanceof c) && ((c) objM33131a0).m33156k())) {
                return AbstractC6990I0.f30681a;
            }
            objM33096K0 = m33096K0(objM33131a0, new C6977C(m33099N(obj), false, 2, null));
        } while (objM33096K0 == AbstractC6990I0.f30683c);
        return objM33096K0;
    }

    /* JADX INFO: renamed from: H */
    private final boolean m33093H(Throwable th) {
        if (mo33136j0()) {
            return true;
        }
        boolean z8 = th instanceof CancellationException;
        InterfaceC7072u interfaceC7072uM33130Z = m33130Z();
        if (interfaceC7072uM33130Z == null || interfaceC7072uM33130Z == C7002O0.f30696n) {
            return z8;
        }
        return interfaceC7072uM33130Z.mo33194f(th) || z8;
    }

    /* JADX INFO: renamed from: I0 */
    private final boolean m33094I0(InterfaceC7079x0 interfaceC7079x0, Object obj) throws Throwable {
        if (!AbstractC3437b.m15612a(f30670n, this, interfaceC7079x0, AbstractC6990I0.m33180g(obj))) {
            return false;
        }
        m33140s0(null);
        mo33141t0(obj);
        m33097L(interfaceC7079x0, obj);
        return true;
    }

    /* JADX INFO: renamed from: J0 */
    private final boolean m33095J0(InterfaceC7079x0 interfaceC7079x0, Throwable th) throws Throwable {
        C6998M0 c6998m0M33105U = m33105U(interfaceC7079x0);
        if (c6998m0M33105U == null) {
            return false;
        }
        if (!AbstractC3437b.m15612a(f30670n, this, interfaceC7079x0, new c(c6998m0M33105U, false, th))) {
            return false;
        }
        m33110q0(c6998m0M33105U, th);
        return true;
    }

    /* JADX INFO: renamed from: K0 */
    private final Object m33096K0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC7079x0)) {
            return AbstractC6990I0.f30681a;
        }
        if ((!(obj instanceof C7053k0) && !(obj instanceof AbstractC6986G0)) || (obj instanceof C7074v) || (obj2 instanceof C6977C)) {
            return m33100N0((InterfaceC7079x0) obj, obj2);
        }
        return m33094I0((InterfaceC7079x0) obj, obj2) ? obj2 : AbstractC6990I0.f30683c;
    }

    /* JADX INFO: renamed from: L */
    private final void m33097L(InterfaceC7079x0 interfaceC7079x0, Object obj) throws Throwable {
        InterfaceC7072u interfaceC7072uM33130Z = m33130Z();
        if (interfaceC7072uM33130Z != null) {
            interfaceC7072uM33130Z.mo13619j();
            m33144z0(C7002O0.f30696n);
        }
        C6977C c6977c = obj instanceof C6977C ? (C6977C) obj : null;
        Throwable th = c6977c != null ? c6977c.f30664a : null;
        if (!(interfaceC7079x0 instanceof AbstractC6986G0)) {
            C6998M0 c6998m0Mo33085b = interfaceC7079x0.mo33085b();
            if (c6998m0Mo33085b != null) {
                m33111r0(c6998m0Mo33085b, th);
                return;
            }
            return;
        }
        try {
            ((AbstractC6986G0) interfaceC7079x0).mo33040x(th);
        } catch (Throwable th2) {
            mo33133g0(new C6979D("Exception in completion handler " + interfaceC7079x0 + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final void m33098M(c cVar, C7074v c7074v, Object obj) {
        C7074v c7074vM33109p0 = m33109p0(c7074v);
        if (c7074vM33109p0 == null || !m33102O0(cVar, c7074vM33109p0, obj)) {
            cVar.mo33085b().m35284g(2);
            C7074v c7074vM33109p1 = m33109p0(c7074v);
            if (c7074vM33109p1 == null || !m33102O0(cVar, c7074vM33109p1, obj)) {
                mo33117A(m33101O(cVar, obj));
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private final Throwable m33099N(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new C6978C0(mo33124I(), null, this) : th;
        }
        AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((InterfaceC7006Q0) obj).mo33126M0();
    }

    /* JADX INFO: renamed from: N0 */
    private final Object m33100N0(InterfaceC7079x0 interfaceC7079x0, Object obj) throws Throwable {
        C6998M0 c6998m0M33105U = m33105U(interfaceC7079x0);
        if (c6998m0M33105U == null) {
            return AbstractC6990I0.f30683c;
        }
        c cVar = interfaceC7079x0 instanceof c ? (c) interfaceC7079x0 : null;
        if (cVar == null) {
            cVar = new c(c6998m0M33105U, false, null);
        }
        C6214B c6214b = new C6214B();
        synchronized (cVar) {
            if (cVar.m33156k()) {
                return AbstractC6990I0.f30681a;
            }
            cVar.m33159n(true);
            if (cVar != interfaceC7079x0 && !AbstractC3437b.m15612a(f30670n, this, interfaceC7079x0, cVar)) {
                return AbstractC6990I0.f30683c;
            }
            boolean zM33155j = cVar.m33155j();
            C6977C c6977c = obj instanceof C6977C ? (C6977C) obj : null;
            if (c6977c != null) {
                cVar.m33153c(c6977c.f30664a);
            }
            Throwable thM33154f = zM33155j ? null : cVar.m33154f();
            c6214b.f27849n = thM33154f;
            C2267A c2267a = C2267A.f9604a;
            if (thM33154f != null) {
                m33110q0(c6998m0M33105U, thM33154f);
            }
            C7074v c7074vM33109p0 = m33109p0(c6998m0M33105U);
            if (c7074vM33109p0 != null && m33102O0(cVar, c7074vM33109p0, obj)) {
                return AbstractC6990I0.f30682b;
            }
            c6998m0M33105U.m35284g(2);
            C7074v c7074vM33109p1 = m33109p0(c6998m0M33105U);
            return (c7074vM33109p1 == null || !m33102O0(cVar, c7074vM33109p1, obj)) ? m33101O(cVar, obj) : AbstractC6990I0.f30682b;
        }
    }

    /* JADX INFO: renamed from: O */
    private final Object m33101O(c cVar, Object obj) throws Throwable {
        boolean zM33155j;
        Throwable thM33104R;
        C6977C c6977c = obj instanceof C6977C ? (C6977C) obj : null;
        Throwable th = c6977c != null ? c6977c.f30664a : null;
        synchronized (cVar) {
            zM33155j = cVar.m33155j();
            List listM33158m = cVar.m33158m(th);
            thM33104R = m33104R(cVar, listM33158m);
            if (thM33104R != null) {
                m33116z(thM33104R, listM33158m);
            }
        }
        if (thM33104R != null && thM33104R != th) {
            obj = new C6977C(thM33104R, false, 2, null);
        }
        if (thM33104R != null && (m33093H(thM33104R) || mo33132f0(thM33104R))) {
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((C6977C) obj).m33059c();
        }
        if (!zM33155j) {
            m33140s0(thM33104R);
        }
        mo33141t0(obj);
        AbstractC3437b.m15612a(f30670n, this, cVar, AbstractC6990I0.m33180g(obj));
        m33097L(cVar, obj);
        return obj;
    }

    /* JADX INFO: renamed from: O0 */
    private final boolean m33102O0(c cVar, C7074v c7074v, Object obj) {
        while (AbstractC6982E0.m33073g(c7074v.f30771r, false, new b(this, cVar, c7074v, obj)) == C7002O0.f30696n) {
            c7074v = m33109p0(c7074v);
            if (c7074v == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    private final Throwable m33103Q(Object obj) {
        C6977C c6977c = obj instanceof C6977C ? (C6977C) obj : null;
        if (c6977c != null) {
            return c6977c.f30664a;
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    private final Throwable m33104R(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.m33155j()) {
                return new C6978C0(mo33124I(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof C7023Z0) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof C7023Z0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* JADX INFO: renamed from: U */
    private final C6998M0 m33105U(InterfaceC7079x0 interfaceC7079x0) {
        C6998M0 c6998m0Mo33085b = interfaceC7079x0.mo33085b();
        if (c6998m0Mo33085b != null) {
            return c6998m0Mo33085b;
        }
        if (interfaceC7079x0 instanceof C7053k0) {
            return new C6998M0();
        }
        if (interfaceC7079x0 instanceof AbstractC6986G0) {
            m33113w0((AbstractC6986G0) interfaceC7079x0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC7079x0).toString());
    }

    /* JADX INFO: renamed from: l0 */
    private final Object m33108l0(Object obj) throws Throwable {
        Throwable thM33099N = null;
        while (true) {
            Object objM33131a0 = m33131a0();
            if (objM33131a0 instanceof c) {
                synchronized (objM33131a0) {
                    if (((c) objM33131a0).m33157l()) {
                        return AbstractC6990I0.f30684d;
                    }
                    boolean zM33155j = ((c) objM33131a0).m33155j();
                    if (obj != null || !zM33155j) {
                        if (thM33099N == null) {
                            thM33099N = m33099N(obj);
                        }
                        ((c) objM33131a0).m33153c(thM33099N);
                    }
                    Throwable thM33154f = zM33155j ? null : ((c) objM33131a0).m33154f();
                    if (thM33154f != null) {
                        m33110q0(((c) objM33131a0).mo33085b(), thM33154f);
                    }
                    return AbstractC6990I0.f30681a;
                }
            }
            if (!(objM33131a0 instanceof InterfaceC7079x0)) {
                return AbstractC6990I0.f30684d;
            }
            if (thM33099N == null) {
                thM33099N = m33099N(obj);
            }
            InterfaceC7079x0 interfaceC7079x0 = (InterfaceC7079x0) objM33131a0;
            if (!interfaceC7079x0.mo33084a()) {
                Object objM33096K0 = m33096K0(objM33131a0, new C6977C(thM33099N, false, 2, null));
                if (objM33096K0 == AbstractC6990I0.f30681a) {
                    throw new IllegalStateException(("Cannot happen in " + objM33131a0).toString());
                }
                if (objM33096K0 != AbstractC6990I0.f30683c) {
                    return objM33096K0;
                }
            } else if (m33095J0(interfaceC7079x0, thM33099N)) {
                return AbstractC6990I0.f30681a;
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    private final C7074v m33109p0(C7645p c7645p) {
        while (c7645p.mo35273r()) {
            c7645p = c7645p.m35287n();
        }
        while (true) {
            c7645p = c7645p.m35286m();
            if (!c7645p.mo35273r()) {
                if (c7645p instanceof C7074v) {
                    return (C7074v) c7645p;
                }
                if (c7645p instanceof C6998M0) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    private final void m33110q0(C6998M0 c6998m0, Throwable th) throws Throwable {
        m33140s0(th);
        c6998m0.m35284g(4);
        Object objM35285l = c6998m0.m35285l();
        AbstractC6232n.m31001c(objM35285l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C6979D c6979d = null;
        for (C7645p c7645pM35286m = (C7645p) objM35285l; !AbstractC6232n.m30999a(c7645pM35286m, c6998m0); c7645pM35286m = c7645pM35286m.m35286m()) {
            if ((c7645pM35286m instanceof AbstractC6986G0) && ((AbstractC6986G0) c7645pM35286m).mo33039w()) {
                try {
                    ((AbstractC6986G0) c7645pM35286m).mo33040x(th);
                } catch (Throwable th2) {
                    if (c6979d != null) {
                        AbstractC2269a.m10681a(c6979d, th2);
                    } else {
                        c6979d = new C6979D("Exception in completion handler " + c7645pM35286m + " for " + this, th2);
                        C2267A c2267a = C2267A.f9604a;
                    }
                }
            }
        }
        if (c6979d != null) {
            mo33133g0(c6979d);
        }
        m33093H(th);
    }

    /* JADX INFO: renamed from: r0 */
    private final void m33111r0(C6998M0 c6998m0, Throwable th) throws Throwable {
        c6998m0.m35284g(1);
        Object objM35285l = c6998m0.m35285l();
        AbstractC6232n.m31001c(objM35285l, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C6979D c6979d = null;
        for (C7645p c7645pM35286m = (C7645p) objM35285l; !AbstractC6232n.m30999a(c7645pM35286m, c6998m0); c7645pM35286m = c7645pM35286m.m35286m()) {
            if (c7645pM35286m instanceof AbstractC6986G0) {
                try {
                    ((AbstractC6986G0) c7645pM35286m).mo33040x(th);
                } catch (Throwable th2) {
                    if (c6979d != null) {
                        AbstractC2269a.m10681a(c6979d, th2);
                    } else {
                        c6979d = new C6979D("Exception in completion handler " + c7645pM35286m + " for " + this, th2);
                        C2267A c2267a = C2267A.f9604a;
                    }
                }
            }
        }
        if (c6979d != null) {
            mo33133g0(c6979d);
        }
    }

    /* JADX INFO: renamed from: v0 */
    private final void m33112v0(C7053k0 c7053k0) {
        C6998M0 c6998m0 = new C6998M0();
        Object c7077w0 = c6998m0;
        if (!c7053k0.mo33084a()) {
            c7077w0 = new C7077w0(c6998m0);
        }
        AbstractC3437b.m15612a(f30670n, this, c7053k0, c7077w0);
    }

    /* JADX INFO: renamed from: w0 */
    private final void m33113w0(AbstractC6986G0 abstractC6986G0) {
        abstractC6986G0.m35283e(new C6998M0());
        AbstractC3437b.m15612a(f30670n, this, abstractC6986G0, abstractC6986G0.m35286m());
    }

    /* JADX INFO: renamed from: z */
    private final void m33116z(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                AbstractC2269a.m10681a(th, th2);
            }
        }
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: A0 */
    public final InterfaceC7072u mo33045A0(InterfaceC7076w interfaceC7076w) {
        C7074v c7074v = new C7074v(interfaceC7076w);
        c7074v.m33087y(this);
        while (true) {
            Object objM33131a0 = m33131a0();
            if (objM33131a0 instanceof C7053k0) {
                C7053k0 c7053k0 = (C7053k0) objM33131a0;
                if (!c7053k0.mo33084a()) {
                    m33112v0(c7053k0);
                } else if (AbstractC3437b.m15612a(f30670n, this, objM33131a0, c7074v)) {
                    return c7074v;
                }
            } else {
                Throwable thM33154f = null;
                if (!(objM33131a0 instanceof InterfaceC7079x0)) {
                    Object objM33131a1 = m33131a0();
                    C6977C c6977c = objM33131a1 instanceof C6977C ? (C6977C) objM33131a1 : null;
                    c7074v.mo33040x(c6977c != null ? c6977c.f30664a : null);
                    return C7002O0.f30696n;
                }
                C6998M0 c6998m0Mo33085b = ((InterfaceC7079x0) objM33131a0).mo33085b();
                if (c6998m0Mo33085b != null) {
                    if (!c6998m0Mo33085b.m35281c(c7074v, 7)) {
                        boolean zM35281c = c6998m0Mo33085b.m35281c(c7074v, 3);
                        Object objM33131a2 = m33131a0();
                        if (objM33131a2 instanceof c) {
                            thM33154f = ((c) objM33131a2).m33154f();
                        } else {
                            C6977C c6977c2 = objM33131a2 instanceof C6977C ? (C6977C) objM33131a2 : null;
                            if (c6977c2 != null) {
                                thM33154f = c6977c2.f30664a;
                            }
                        }
                        c7074v.mo33040x(thM33154f);
                        if (!zM35281c) {
                            return C7002O0.f30696n;
                        }
                    }
                    return c7074v;
                }
                AbstractC6232n.m31001c(objM33131a0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                m33113w0((AbstractC6986G0) objM33131a0);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    protected final Object m33118B(InterfaceC2717e interfaceC2717e) throws Throwable {
        Object objM33131a0;
        do {
            objM33131a0 = m33131a0();
            if (!(objM33131a0 instanceof InterfaceC7079x0)) {
                if (objM33131a0 instanceof C6977C) {
                    throw ((C6977C) objM33131a0).f30664a;
                }
                return AbstractC6990I0.m33181h(objM33131a0);
            }
        } while (m33088B0(objM33131a0) < 0);
        return m33089C(interfaceC2717e);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m33119D(Throwable th) {
        return m33121E(th);
    }

    /* JADX INFO: renamed from: D0 */
    protected final CancellationException m33120D0(Throwable th, String str) {
        CancellationException c6978c0 = th instanceof CancellationException ? (CancellationException) th : null;
        if (c6978c0 == null) {
            if (str == null) {
                str = mo33124I();
            }
            c6978c0 = new C6978C0(str, th, this);
        }
        return c6978c0;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m33121E(Object obj) throws Throwable {
        Object objM33108l0 = AbstractC6990I0.f30681a;
        if (mo33063T() && (objM33108l0 = m33092G(obj)) == AbstractC6990I0.f30682b) {
            return true;
        }
        if (objM33108l0 == AbstractC6990I0.f30681a) {
            objM33108l0 = m33108l0(obj);
        }
        if (objM33108l0 == AbstractC6990I0.f30681a || objM33108l0 == AbstractC6990I0.f30682b) {
            return true;
        }
        if (objM33108l0 == AbstractC6990I0.f30684d) {
            return false;
        }
        mo33117A(objM33108l0);
        return true;
    }

    /* JADX INFO: renamed from: F */
    public void mo33122F(Throwable th) throws Throwable {
        m33121E(th);
    }

    /* JADX INFO: renamed from: G0 */
    public final String m33123G0() {
        return mo33139o0() + '{' + m33090C0(m33131a0()) + '}';
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: I */
    public String mo33124I() {
        return "Job was cancelled";
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: J */
    public final InterfaceC7046h0 mo33046J(boolean z8, boolean z9, InterfaceC6123l interfaceC6123l) {
        return m33135i0(z9, z8 ? new C7083z0(interfaceC6123l) : new C6974A0(interfaceC6123l));
    }

    /* JADX INFO: renamed from: K */
    public boolean mo33125K(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m33121E(th) && mo33062S();
    }

    @Override // p398q7.InterfaceC7006Q0
    /* JADX INFO: renamed from: M0 */
    public CancellationException mo33126M0() {
        Throwable thM33154f;
        Object objM33131a0 = m33131a0();
        if (objM33131a0 instanceof c) {
            thM33154f = ((c) objM33131a0).m33154f();
        } else if (objM33131a0 instanceof C6977C) {
            thM33154f = ((C6977C) objM33131a0).f30664a;
        } else {
            if (objM33131a0 instanceof InterfaceC7079x0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM33131a0).toString());
            }
            thM33154f = null;
        }
        CancellationException cancellationException = thM33154f instanceof CancellationException ? (CancellationException) thM33154f : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C6978C0("Parent job is " + m33090C0(objM33131a0), thM33154f, this);
    }

    /* JADX INFO: renamed from: P */
    public final Object m33127P() throws Throwable {
        Object objM33131a0 = m33131a0();
        if (objM33131a0 instanceof InterfaceC7079x0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objM33131a0 instanceof C6977C) {
            throw ((C6977C) objM33131a0).f30664a;
        }
        return AbstractC6990I0.m33181h(objM33131a0);
    }

    /* JADX INFO: renamed from: S */
    public boolean mo33062S() {
        return true;
    }

    @Override // p398q7.InterfaceC7076w
    /* JADX INFO: renamed from: S0 */
    public final void mo33128S0(InterfaceC7006Q0 interfaceC7006Q0) throws Throwable {
        m33121E(interfaceC7006Q0);
    }

    /* JADX INFO: renamed from: T */
    public boolean mo33063T() {
        return false;
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: V */
    public final CancellationException mo33047V() {
        Object objM33131a0 = m33131a0();
        if (!(objM33131a0 instanceof c)) {
            if (objM33131a0 instanceof InterfaceC7079x0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objM33131a0 instanceof C6977C) {
                return m33091E0(this, ((C6977C) objM33131a0).f30664a, null, 1, null);
            }
            return new C6978C0(AbstractC7010T.m33204a(this) + " has completed normally", null, this);
        }
        Throwable thM33154f = ((c) objM33131a0).m33154f();
        if (thM33154f != null) {
            CancellationException cancellationExceptionM33120D0 = m33120D0(thM33154f, AbstractC7010T.m33204a(this) + " is cancelling");
            if (cancellationExceptionM33120D0 != null) {
                return cancellationExceptionM33120D0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    /* JADX INFO: renamed from: W */
    public InterfaceC6976B0 m33129W() {
        InterfaceC7072u interfaceC7072uM33130Z = m33130Z();
        if (interfaceC7072uM33130Z != null) {
            return interfaceC7072uM33130Z.getParent();
        }
        return null;
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: W0 */
    public InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i) {
        return InterfaceC6976B0.a.m33056e(this, interfaceC2721i);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: X */
    public Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p) {
        return InterfaceC6976B0.a.m33053b(this, obj, interfaceC6127p);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: Y */
    public InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
        return InterfaceC6976B0.a.m33055d(this, cVar);
    }

    /* JADX INFO: renamed from: Z */
    public final InterfaceC7072u m33130Z() {
        return (InterfaceC7072u) f30671o.get(this);
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: a */
    public boolean mo33048a() {
        Object objM33131a0 = m33131a0();
        return (objM33131a0 instanceof InterfaceC7079x0) && ((InterfaceC7079x0) objM33131a0).mo33084a();
    }

    /* JADX INFO: renamed from: a0 */
    public final Object m33131a0() {
        return f30670n.get(this);
    }

    @Override // p205W6.InterfaceC2721i.b, p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: c */
    public InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
        return InterfaceC6976B0.a.m33054c(this, cVar);
    }

    /* JADX INFO: renamed from: f0 */
    protected boolean mo33132f0(Throwable th) {
        return false;
    }

    @Override // p205W6.InterfaceC2721i.b
    public final InterfaceC2721i.c getKey() {
        return InterfaceC6976B0.f30661l;
    }

    /* JADX INFO: renamed from: h0 */
    protected final void m33134h0(InterfaceC6976B0 interfaceC6976B0) {
        if (interfaceC6976B0 == null) {
            m33144z0(C7002O0.f30696n);
            return;
        }
        interfaceC6976B0.start();
        InterfaceC7072u interfaceC7072uMo33045A0 = interfaceC6976B0.mo33045A0(this);
        m33144z0(interfaceC7072uMo33045A0);
        if (mo33049k()) {
            interfaceC7072uMo33045A0.mo13619j();
            m33144z0(C7002O0.f30696n);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final InterfaceC7046h0 m33135i0(boolean z8, AbstractC6986G0 abstractC6986G0) {
        boolean z9;
        boolean zM35281c;
        abstractC6986G0.m33087y(this);
        while (true) {
            Object objM33131a0 = m33131a0();
            z9 = true;
            if (!(objM33131a0 instanceof C7053k0)) {
                if (!(objM33131a0 instanceof InterfaceC7079x0)) {
                    z9 = false;
                    break;
                }
                InterfaceC7079x0 interfaceC7079x0 = (InterfaceC7079x0) objM33131a0;
                C6998M0 c6998m0Mo33085b = interfaceC7079x0.mo33085b();
                if (c6998m0Mo33085b == null) {
                    AbstractC6232n.m31001c(objM33131a0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m33113w0((AbstractC6986G0) objM33131a0);
                } else {
                    if (abstractC6986G0.mo33039w()) {
                        c cVar = interfaceC7079x0 instanceof c ? (c) interfaceC7079x0 : null;
                        Throwable thM33154f = cVar != null ? cVar.m33154f() : null;
                        if (thM33154f != null) {
                            if (z8) {
                                abstractC6986G0.mo33040x(thM33154f);
                            }
                            return C7002O0.f30696n;
                        }
                        zM35281c = c6998m0Mo33085b.m35281c(abstractC6986G0, 5);
                    } else {
                        zM35281c = c6998m0Mo33085b.m35281c(abstractC6986G0, 1);
                    }
                    if (zM35281c) {
                        break;
                    }
                }
            } else {
                C7053k0 c7053k0 = (C7053k0) objM33131a0;
                if (!c7053k0.mo33084a()) {
                    m33112v0(c7053k0);
                } else if (AbstractC3437b.m15612a(f30670n, this, objM33131a0, abstractC6986G0)) {
                    break;
                }
            }
        }
        if (z9) {
            return abstractC6986G0;
        }
        if (z8) {
            Object objM33131a1 = m33131a0();
            C6977C c6977c = objM33131a1 instanceof C6977C ? (C6977C) objM33131a1 : null;
            abstractC6986G0.mo33040x(c6977c != null ? c6977c.f30664a : null);
        }
        return C7002O0.f30696n;
    }

    @Override // p398q7.InterfaceC6976B0
    public final boolean isCancelled() {
        Object objM33131a0 = m33131a0();
        if (objM33131a0 instanceof C6977C) {
            return true;
        }
        return (objM33131a0 instanceof c) && ((c) objM33131a0).m33155j();
    }

    /* JADX INFO: renamed from: j0 */
    protected boolean mo33136j0() {
        return false;
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: k */
    public final boolean mo33049k() {
        return !(m33131a0() instanceof InterfaceC7079x0);
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: m */
    public void mo33050m(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new C6978C0(mo33124I(), null, this);
        }
        mo33122F(cancellationException);
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m33137m0(Object obj) {
        Object objM33096K0;
        do {
            objM33096K0 = m33096K0(m33131a0(), obj);
            if (objM33096K0 == AbstractC6990I0.f30681a) {
                return false;
            }
            if (objM33096K0 == AbstractC6990I0.f30682b) {
                return true;
            }
        } while (objM33096K0 == AbstractC6990I0.f30683c);
        mo33117A(objM33096K0);
        return true;
    }

    /* JADX INFO: renamed from: n0 */
    public final Object m33138n0(Object obj) {
        Object objM33096K0;
        do {
            objM33096K0 = m33096K0(m33131a0(), obj);
            if (objM33096K0 == AbstractC6990I0.f30681a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, m33103Q(obj));
            }
        } while (objM33096K0 == AbstractC6990I0.f30683c);
        return objM33096K0;
    }

    /* JADX INFO: renamed from: o0 */
    public String mo33139o0() {
        return AbstractC7010T.m33204a(this);
    }

    @Override // p398q7.InterfaceC6976B0
    public final boolean start() {
        int iM33088B0;
        do {
            iM33088B0 = m33088B0(m33131a0());
            if (iM33088B0 == 0) {
                return false;
            }
        } while (iM33088B0 != 1);
        return true;
    }

    public String toString() {
        return m33123G0() + '@' + AbstractC7010T.m33205b(this);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m33143x0(AbstractC6986G0 abstractC6986G0) {
        Object objM33131a0;
        do {
            objM33131a0 = m33131a0();
            if (!(objM33131a0 instanceof AbstractC6986G0)) {
                if (!(objM33131a0 instanceof InterfaceC7079x0) || ((InterfaceC7079x0) objM33131a0).mo33085b() == null) {
                    return;
                }
                abstractC6986G0.m35288s();
                return;
            }
            if (objM33131a0 != abstractC6986G0) {
                return;
            }
        } while (!AbstractC3437b.m15612a(f30670n, this, objM33131a0, AbstractC6990I0.f30687g));
    }

    @Override // p398q7.InterfaceC6976B0
    /* JADX INFO: renamed from: y0 */
    public final InterfaceC7046h0 mo33051y0(InterfaceC6123l interfaceC6123l) {
        return m33135i0(true, new C6974A0(interfaceC6123l));
    }

    /* JADX INFO: renamed from: z0 */
    public final void m33144z0(InterfaceC7072u interfaceC7072u) {
        f30671o.set(this, interfaceC7072u);
    }

    /* JADX INFO: renamed from: u0 */
    protected void mo33142u0() {
    }

    /* JADX INFO: renamed from: A */
    protected void mo33117A(Object obj) {
    }

    /* JADX INFO: renamed from: g0 */
    public void mo33133g0(Throwable th) throws Throwable {
        throw th;
    }

    /* JADX INFO: renamed from: s0 */
    protected void m33140s0(Throwable th) {
    }

    /* JADX INFO: renamed from: t0 */
    protected void mo33141t0(Object obj) {
    }
}
