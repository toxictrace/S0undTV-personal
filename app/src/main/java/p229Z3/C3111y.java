package p229Z3;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.AbstractC3307b;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.AbstractC4467b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import p211X3.C2835b;
import p211X3.C2837d;
import p220Y3.AbstractC2958e;
import p220Y3.AbstractC2959f;
import p220Y3.C2954a;
import p220Y3.C2961h;
import p239a4.AbstractC3259m;
import p239a4.AbstractC3261n;
import p261c4.C4346e;
import p386p4.C6896m;
import p408s.C7161a;

/* JADX INFO: renamed from: Z3.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3111y implements AbstractC2959f.a, AbstractC2959f.b {

    /* JADX INFO: renamed from: e */
    private final C2954a.f f12833e;

    /* JADX INFO: renamed from: f */
    private final C3086b f12834f;

    /* JADX INFO: renamed from: g */
    private final C3102p f12835g;

    /* JADX INFO: renamed from: j */
    private final int f12838j;

    /* JADX INFO: renamed from: k */
    private final BinderC3072N f12839k;

    /* JADX INFO: renamed from: l */
    private boolean f12840l;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ C3091e f12844p;

    /* JADX INFO: renamed from: d */
    private final Queue f12832d = new LinkedList();

    /* JADX INFO: renamed from: h */
    private final Set f12836h = new HashSet();

    /* JADX INFO: renamed from: i */
    private final Map f12837i = new HashMap();

    /* JADX INFO: renamed from: m */
    private final List f12841m = new ArrayList();

    /* JADX INFO: renamed from: n */
    private C2835b f12842n = null;

    /* JADX INFO: renamed from: o */
    private int f12843o = 0;

    public C3111y(C3091e c3091e, AbstractC2958e abstractC2958e) {
        this.f12844p = c3091e;
        C2954a.f fVarM13728h = abstractC2958e.m13728h(c3091e.f12794A.getLooper(), this);
        this.f12833e = fVarM13728h;
        this.f12834f = abstractC2958e.m13725e();
        this.f12835g = new C3102p();
        this.f12838j = abstractC2958e.m13727g();
        if (fVarM13728h.mo13717o()) {
            this.f12839k = abstractC2958e.m13729i(c3091e.f12800r, c3091e.f12794A);
        } else {
            this.f12839k = null;
        }
    }

    /* JADX INFO: renamed from: B */
    static /* bridge */ /* synthetic */ void m14184B(C3111y c3111y, C3059A c3059a) {
        if (c3111y.f12841m.contains(c3059a) && !c3111y.f12840l) {
            if (c3111y.f12833e.m13712i()) {
                c3111y.m14191j();
            } else {
                c3111y.m14205E();
            }
        }
    }

    /* JADX INFO: renamed from: C */
    static /* bridge */ /* synthetic */ void m14185C(C3111y c3111y, C3059A c3059a) {
        C2837d[] c2837dArrMo14057g;
        if (c3111y.f12841m.remove(c3059a)) {
            c3111y.f12844p.f12794A.removeMessages(15, c3059a);
            c3111y.f12844p.f12794A.removeMessages(16, c3059a);
            C2837d c2837d = c3059a.f12720b;
            ArrayList arrayList = new ArrayList(c3111y.f12832d.size());
            for (AbstractC3078U abstractC3078U : c3111y.f12832d) {
                if ((abstractC3078U instanceof AbstractC3065G) && (c2837dArrMo14057g = ((AbstractC3065G) abstractC3078U).mo14057g(c3111y)) != null && AbstractC4467b.m23440b(c2837dArrMo14057g, c2837d)) {
                    arrayList.add(abstractC3078U);
                }
            }
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                AbstractC3078U abstractC3078U2 = (AbstractC3078U) arrayList.get(i8);
                c3111y.f12832d.remove(abstractC3078U2);
                abstractC3078U2.mo14070b(new C2961h(c2837d));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final C2837d m14187d(C2837d[] c2837dArr) {
        if (c2837dArr != null && c2837dArr.length != 0) {
            C2837d[] c2837dArrM13715m = this.f12833e.m13715m();
            if (c2837dArrM13715m == null) {
                c2837dArrM13715m = new C2837d[0];
            }
            C7161a c7161a = new C7161a(c2837dArrM13715m.length);
            for (C2837d c2837d : c2837dArrM13715m) {
                c7161a.put(c2837d.m13344d(), Long.valueOf(c2837d.m13345e()));
            }
            for (C2837d c2837d2 : c2837dArr) {
                Long l8 = (Long) c7161a.get(c2837d2.m13344d());
                if (l8 == null || l8.longValue() < c2837d2.m13345e()) {
                    return c2837d2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private final void m14188e(C2835b c2835b) {
        Iterator it = this.f12836h.iterator();
        if (!it.hasNext()) {
            this.f12836h.clear();
            return;
        }
        AbstractC3307b.m14783a(it.next());
        if (AbstractC3259m.m14630a(c2835b, C2835b.f11871r)) {
            this.f12833e.m13710g();
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m14189f(Status status) {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        m14190g(status, null, false);
    }

    /* JADX INFO: renamed from: g */
    private final void m14190g(Status status, Exception exc, boolean z8) {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f12832d.iterator();
        while (it.hasNext()) {
            AbstractC3078U abstractC3078U = (AbstractC3078U) it.next();
            if (!z8 || abstractC3078U.f12760a == 2) {
                if (status != null) {
                    abstractC3078U.mo14069a(status);
                } else {
                    abstractC3078U.mo14070b(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m14191j() {
        ArrayList arrayList = new ArrayList(this.f12832d);
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC3078U abstractC3078U = (AbstractC3078U) arrayList.get(i8);
            if (!this.f12833e.m13712i()) {
                return;
            }
            if (m14197p(abstractC3078U)) {
                this.f12832d.remove(abstractC3078U);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m14192k() {
        m14204D();
        m14188e(C2835b.f11871r);
        m14196o();
        Iterator it = this.f12837i.values().iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
        m14191j();
        m14194m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m14193l(int i8) {
        m14204D();
        this.f12840l = true;
        this.f12835g.m14176c(i8, this.f12833e.m13716n());
        C3086b c3086b = this.f12834f;
        C3091e c3091e = this.f12844p;
        c3091e.f12794A.sendMessageDelayed(Message.obtain(c3091e.f12794A, 9, c3086b), 5000L);
        C3086b c3086b2 = this.f12834f;
        C3091e c3091e2 = this.f12844p;
        c3091e2.f12794A.sendMessageDelayed(Message.obtain(c3091e2.f12794A, 11, c3086b2), 120000L);
        this.f12844p.f12802t.m14499c();
        Iterator it = this.f12837i.values().iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m14194m() {
        this.f12844p.f12794A.removeMessages(12, this.f12834f);
        C3086b c3086b = this.f12834f;
        C3091e c3091e = this.f12844p;
        c3091e.f12794A.sendMessageDelayed(c3091e.f12794A.obtainMessage(12, c3086b), this.f12844p.f12796n);
    }

    /* JADX INFO: renamed from: n */
    private final void m14195n(AbstractC3078U abstractC3078U) {
        abstractC3078U.mo14073d(this.f12835g, m14213b());
        try {
            abstractC3078U.mo14071c(this);
        } catch (DeadObjectException unused) {
            mo14062a(1);
            this.f12833e.m13705b("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m14196o() {
        if (this.f12840l) {
            C3091e c3091e = this.f12844p;
            c3091e.f12794A.removeMessages(11, this.f12834f);
            C3091e c3091e2 = this.f12844p;
            c3091e2.f12794A.removeMessages(9, this.f12834f);
            this.f12840l = false;
        }
    }

    /* JADX INFO: renamed from: p */
    private final boolean m14197p(AbstractC3078U abstractC3078U) {
        if (!(abstractC3078U instanceof AbstractC3065G)) {
            m14195n(abstractC3078U);
            return true;
        }
        AbstractC3065G abstractC3065G = (AbstractC3065G) abstractC3078U;
        C2837d c2837dM14187d = m14187d(abstractC3065G.mo14057g(this));
        if (c2837dM14187d == null) {
            m14195n(abstractC3078U);
            return true;
        }
        Log.w("GoogleApiManager", this.f12833e.getClass().getName() + " could not execute call because it requires feature (" + c2837dM14187d.m13344d() + ", " + c2837dM14187d.m13345e() + ").");
        if (!this.f12844p.f12795B || !abstractC3065G.mo14056f(this)) {
            abstractC3065G.mo14070b(new C2961h(c2837dM14187d));
            return true;
        }
        C3059A c3059a = new C3059A(this.f12834f, c2837dM14187d, null);
        int iIndexOf = this.f12841m.indexOf(c3059a);
        if (iIndexOf >= 0) {
            C3059A c3059a2 = (C3059A) this.f12841m.get(iIndexOf);
            this.f12844p.f12794A.removeMessages(15, c3059a2);
            C3091e c3091e = this.f12844p;
            c3091e.f12794A.sendMessageDelayed(Message.obtain(c3091e.f12794A, 15, c3059a2), 5000L);
            return false;
        }
        this.f12841m.add(c3059a);
        C3091e c3091e2 = this.f12844p;
        c3091e2.f12794A.sendMessageDelayed(Message.obtain(c3091e2.f12794A, 15, c3059a), 5000L);
        C3091e c3091e3 = this.f12844p;
        c3091e3.f12794A.sendMessageDelayed(Message.obtain(c3091e3.f12794A, 16, c3059a), 120000L);
        C2835b c2835b = new C2835b(2, null);
        if (m14198q(c2835b)) {
            return false;
        }
        this.f12844p.m14150e(c2835b, this.f12838j);
        return false;
    }

    /* JADX INFO: renamed from: q */
    private final boolean m14198q(C2835b c2835b) {
        synchronized (C3091e.f12792E) {
            try {
                C3091e c3091e = this.f12844p;
                if (c3091e.f12806x == null || !c3091e.f12807y.contains(this.f12834f)) {
                    return false;
                }
                this.f12844p.f12806x.m14089s(c2835b, this.f12838j);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private final boolean m14199r(boolean z8) {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        if (!this.f12833e.m13712i() || !this.f12837i.isEmpty()) {
            return false;
        }
        if (!this.f12835g.m14178e()) {
            this.f12833e.m13705b("Timing out service connection.");
            return true;
        }
        if (!z8) {
            return false;
        }
        m14194m();
        return false;
    }

    /* JADX INFO: renamed from: D */
    public final void m14204D() {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        this.f12842n = null;
    }

    /* JADX INFO: renamed from: E */
    public final void m14205E() {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        if (this.f12833e.m13712i() || this.f12833e.m13709f()) {
            return;
        }
        try {
            C3091e c3091e = this.f12844p;
            int iM14498b = c3091e.f12802t.m14498b(c3091e.f12800r, this.f12833e);
            if (iM14498b == 0) {
                C3091e c3091e2 = this.f12844p;
                C2954a.f fVar = this.f12833e;
                C3061C c3061c = new C3061C(c3091e2, fVar, this.f12834f);
                if (fVar.mo13717o()) {
                    ((BinderC3072N) AbstractC3261n.m14643j(this.f12839k)).m14063f0(c3061c);
                }
                try {
                    this.f12833e.m13706c(c3061c);
                    return;
                } catch (SecurityException e9) {
                    m14208H(new C2835b(10), e9);
                    return;
                }
            }
            C2835b c2835b = new C2835b(iM14498b, null);
            Log.w("GoogleApiManager", "The service for " + this.f12833e.getClass().getName() + " is not available: " + c2835b.toString());
            m14208H(c2835b, null);
        } catch (IllegalStateException e10) {
            m14208H(new C2835b(10), e10);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m14206F(AbstractC3078U abstractC3078U) {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        if (this.f12833e.m13712i()) {
            if (m14197p(abstractC3078U)) {
                m14194m();
                return;
            } else {
                this.f12832d.add(abstractC3078U);
                return;
            }
        }
        this.f12832d.add(abstractC3078U);
        C2835b c2835b = this.f12842n;
        if (c2835b == null || !c2835b.m13341m()) {
            m14205E();
        } else {
            m14208H(this.f12842n, null);
        }
    }

    /* JADX INFO: renamed from: G */
    final void m14207G() {
        this.f12843o++;
    }

    /* JADX INFO: renamed from: H */
    public final void m14208H(C2835b c2835b, Exception exc) {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        BinderC3072N binderC3072N = this.f12839k;
        if (binderC3072N != null) {
            binderC3072N.m14064g0();
        }
        m14204D();
        this.f12844p.f12802t.m14499c();
        m14188e(c2835b);
        if ((this.f12833e instanceof C4346e) && c2835b.m13338d() != 24) {
            this.f12844p.f12797o = true;
            C3091e c3091e = this.f12844p;
            c3091e.f12794A.sendMessageDelayed(c3091e.f12794A.obtainMessage(19), 300000L);
        }
        if (c2835b.m13338d() == 4) {
            m14189f(C3091e.f12791D);
            return;
        }
        if (this.f12832d.isEmpty()) {
            this.f12842n = c2835b;
            return;
        }
        if (exc != null) {
            AbstractC3261n.m14636c(this.f12844p.f12794A);
            m14190g(null, exc, false);
            return;
        }
        if (!this.f12844p.f12795B) {
            m14189f(C3091e.m14125f(this.f12834f, c2835b));
            return;
        }
        m14190g(C3091e.m14125f(this.f12834f, c2835b), null, true);
        if (this.f12832d.isEmpty() || m14198q(c2835b) || this.f12844p.m14150e(c2835b, this.f12838j)) {
            return;
        }
        if (c2835b.m13338d() == 18) {
            this.f12840l = true;
        }
        if (!this.f12840l) {
            m14189f(C3091e.m14125f(this.f12834f, c2835b));
            return;
        }
        C3091e c3091e2 = this.f12844p;
        c3091e2.f12794A.sendMessageDelayed(Message.obtain(c3091e2.f12794A, 9, this.f12834f), 5000L);
    }

    /* JADX INFO: renamed from: I */
    public final void m14209I(C2835b c2835b) {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        C2954a.f fVar = this.f12833e;
        fVar.m13705b("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(c2835b));
        m14208H(c2835b, null);
    }

    /* JADX INFO: renamed from: J */
    public final void m14210J() {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        if (this.f12840l) {
            m14205E();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m14211K() {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        m14189f(C3091e.f12790C);
        this.f12835g.m14177d();
        for (AbstractC3095i abstractC3095i : (AbstractC3095i[]) this.f12837i.keySet().toArray(new AbstractC3095i[0])) {
            m14206F(new C3077T(null, new C6896m()));
        }
        m14188e(new C2835b(4));
        if (this.f12833e.m13712i()) {
            this.f12833e.m13708e(new C3110x(this));
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m14212L() {
        AbstractC3261n.m14636c(this.f12844p.f12794A);
        if (this.f12840l) {
            m14196o();
            C3091e c3091e = this.f12844p;
            m14189f(c3091e.f12801s.mo13355g(c3091e.f12800r) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f12833e.m13705b("Timing out connection while resuming.");
        }
    }

    @Override // p229Z3.InterfaceC3090d
    /* JADX INFO: renamed from: a */
    public final void mo14062a(int i8) {
        if (Looper.myLooper() == this.f12844p.f12794A.getLooper()) {
            m14193l(i8);
        } else {
            this.f12844p.f12794A.post(new RunnableC3108v(this, i8));
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14213b() {
        return this.f12833e.mo13717o();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14214c() {
        return m14199r(true);
    }

    @Override // p229Z3.InterfaceC3097k
    /* JADX INFO: renamed from: h */
    public final void mo14065h(C2835b c2835b) {
        m14208H(c2835b, null);
    }

    @Override // p229Z3.InterfaceC3090d
    /* JADX INFO: renamed from: i */
    public final void mo14066i(Bundle bundle) {
        if (Looper.myLooper() == this.f12844p.f12794A.getLooper()) {
            m14192k();
        } else {
            this.f12844p.f12794A.post(new RunnableC3107u(this));
        }
    }

    /* JADX INFO: renamed from: s */
    public final int m14215s() {
        return this.f12838j;
    }

    /* JADX INFO: renamed from: t */
    final int m14216t() {
        return this.f12843o;
    }

    /* JADX INFO: renamed from: v */
    public final C2954a.f m14217v() {
        return this.f12833e;
    }

    /* JADX INFO: renamed from: x */
    public final Map m14218x() {
        return this.f12837i;
    }
}
