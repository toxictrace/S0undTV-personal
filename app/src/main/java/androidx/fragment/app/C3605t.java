package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC3795U;
import androidx.lifecycle.AbstractC3797W;
import androidx.lifecycle.C3796V;
import androidx.lifecycle.C3798X;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import p361m7.InterfaceC6677b;
import p445w0.AbstractC7657a;

/* JADX INFO: renamed from: androidx.fragment.app.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3605t extends AbstractC3795U {

    /* JADX INFO: renamed from: i */
    private static final C3796V.c f15841i = new a();

    /* JADX INFO: renamed from: e */
    private final boolean f15845e;

    /* JADX INFO: renamed from: b */
    private final HashMap f15842b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final HashMap f15843c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final HashMap f15844d = new HashMap();

    /* JADX INFO: renamed from: f */
    private boolean f15846f = false;

    /* JADX INFO: renamed from: g */
    private boolean f15847g = false;

    /* JADX INFO: renamed from: h */
    private boolean f15848h = false;

    /* JADX INFO: renamed from: androidx.fragment.app.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements C3796V.c {
        a() {
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: a */
        public AbstractC3795U mo17463a(Class cls) {
            return new C3605t(true);
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ AbstractC3795U mo17464b(Class cls, AbstractC7657a abstractC7657a) {
            return AbstractC3797W.m18973b(this, cls, abstractC7657a);
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ AbstractC3795U mo17465c(InterfaceC6677b interfaceC6677b, AbstractC7657a abstractC7657a) {
            return AbstractC3797W.m18974c(this, interfaceC6677b, abstractC7657a);
        }
    }

    C3605t(boolean z8) {
        this.f15845e = z8;
    }

    /* JADX INFO: renamed from: h */
    private void m17449h(String str) {
        C3605t c3605t = (C3605t) this.f15843c.get(str);
        if (c3605t != null) {
            c3605t.mo17451d();
            this.f15843c.remove(str);
        }
        C3798X c3798x = (C3798X) this.f15844d.get(str);
        if (c3798x != null) {
            c3798x.m18975a();
            this.f15844d.remove(str);
        }
    }

    /* JADX INFO: renamed from: k */
    static C3605t m17450k(C3798X c3798x) {
        return (C3605t) new C3796V(c3798x, f15841i).m18960a(C3605t.class);
    }

    @Override // androidx.lifecycle.AbstractC3795U
    /* JADX INFO: renamed from: d */
    protected void mo17451d() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f15846f = true;
    }

    /* JADX INFO: renamed from: e */
    void m17452e(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (this.f15848h) {
            if (AbstractC3602q.m17317H0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f15842b.containsKey(componentCallbacksC3594i.f15703s)) {
                return;
            }
            this.f15842b.put(componentCallbacksC3594i.f15703s, componentCallbacksC3594i);
            if (AbstractC3602q.m17317H0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + componentCallbacksC3594i);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3605t.class == obj.getClass()) {
            C3605t c3605t = (C3605t) obj;
            if (this.f15842b.equals(c3605t.f15842b) && this.f15843c.equals(c3605t.f15843c) && this.f15844d.equals(c3605t.f15844d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    void m17453f(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + componentCallbacksC3594i);
        }
        m17449h(componentCallbacksC3594i.f15703s);
    }

    /* JADX INFO: renamed from: g */
    void m17454g(String str) {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m17449h(str);
    }

    public int hashCode() {
        return (((this.f15842b.hashCode() * 31) + this.f15843c.hashCode()) * 31) + this.f15844d.hashCode();
    }

    /* JADX INFO: renamed from: i */
    ComponentCallbacksC3594i m17455i(String str) {
        return (ComponentCallbacksC3594i) this.f15842b.get(str);
    }

    /* JADX INFO: renamed from: j */
    C3605t m17456j(ComponentCallbacksC3594i componentCallbacksC3594i) {
        C3605t c3605t = (C3605t) this.f15843c.get(componentCallbacksC3594i.f15703s);
        if (c3605t != null) {
            return c3605t;
        }
        C3605t c3605t2 = new C3605t(this.f15845e);
        this.f15843c.put(componentCallbacksC3594i.f15703s, c3605t2);
        return c3605t2;
    }

    /* JADX INFO: renamed from: l */
    Collection m17457l() {
        return new ArrayList(this.f15842b.values());
    }

    /* JADX INFO: renamed from: m */
    C3798X m17458m(ComponentCallbacksC3594i componentCallbacksC3594i) {
        C3798X c3798x = (C3798X) this.f15844d.get(componentCallbacksC3594i.f15703s);
        if (c3798x != null) {
            return c3798x;
        }
        C3798X c3798x2 = new C3798X();
        this.f15844d.put(componentCallbacksC3594i.f15703s, c3798x2);
        return c3798x2;
    }

    /* JADX INFO: renamed from: n */
    boolean m17459n() {
        return this.f15846f;
    }

    /* JADX INFO: renamed from: o */
    void m17460o(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (this.f15848h) {
            if (AbstractC3602q.m17317H0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f15842b.remove(componentCallbacksC3594i.f15703s) == null || !AbstractC3602q.m17317H0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + componentCallbacksC3594i);
        }
    }

    /* JADX INFO: renamed from: p */
    void m17461p(boolean z8) {
        this.f15848h = z8;
    }

    /* JADX INFO: renamed from: q */
    boolean m17462q(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (this.f15842b.containsKey(componentCallbacksC3594i.f15703s)) {
            return this.f15845e ? this.f15846f : !this.f15847g;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f15842b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f15843c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f15844d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
