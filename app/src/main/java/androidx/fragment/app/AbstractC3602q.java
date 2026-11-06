package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC3324q;
import androidx.activity.C3326s;
import androidx.activity.InterfaceC3328u;
import androidx.fragment.app.AbstractC3602q;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.C3798X;
import androidx.lifecycle.InterfaceC3799Y;
import androidx.lifecycle.InterfaceC3820q;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p018C.C0216e;
import p018C.C0225n;
import p018C.InterfaceC0222k;
import p018C.InterfaceC0223l;
import p027D.InterfaceC0276d;
import p027D.InterfaceC0277e;
import p126O.InterfaceC1763a;
import p135P.InterfaceC1833B;
import p135P.InterfaceC1934y;
import p209X1.C2786f;
import p209X1.InterfaceC2789i;
import p277e.AbstractC5949c;
import p277e.AbstractC5950d;
import p277e.C5947a;
import p277e.C5952f;
import p277e.InterfaceC5948b;
import p277e.InterfaceC5951e;
import p287f.AbstractC6047a;
import p287f.C6048b;
import p287f.C6049c;
import p318i0.AbstractC6287b;
import p327j0.AbstractC6400k;
import p327j0.InterfaceC6407r;
import p336k0.C6508c;

/* JADX INFO: renamed from: androidx.fragment.app.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3602q {

    /* JADX INFO: renamed from: S */
    private static boolean f15772S = false;

    /* JADX INFO: renamed from: D */
    private AbstractC5949c f15776D;

    /* JADX INFO: renamed from: E */
    private AbstractC5949c f15777E;

    /* JADX INFO: renamed from: F */
    private AbstractC5949c f15778F;

    /* JADX INFO: renamed from: H */
    private boolean f15780H;

    /* JADX INFO: renamed from: I */
    private boolean f15781I;

    /* JADX INFO: renamed from: J */
    private boolean f15782J;

    /* JADX INFO: renamed from: K */
    private boolean f15783K;

    /* JADX INFO: renamed from: L */
    private boolean f15784L;

    /* JADX INFO: renamed from: M */
    private ArrayList f15785M;

    /* JADX INFO: renamed from: N */
    private ArrayList f15786N;

    /* JADX INFO: renamed from: O */
    private ArrayList f15787O;

    /* JADX INFO: renamed from: P */
    private C3605t f15788P;

    /* JADX INFO: renamed from: Q */
    private C6508c.c f15789Q;

    /* JADX INFO: renamed from: b */
    private boolean f15792b;

    /* JADX INFO: renamed from: d */
    ArrayList f15794d;

    /* JADX INFO: renamed from: e */
    private ArrayList f15795e;

    /* JADX INFO: renamed from: g */
    private C3326s f15797g;

    /* JADX INFO: renamed from: m */
    private ArrayList f15803m;

    /* JADX INFO: renamed from: v */
    private AbstractC3599n f15812v;

    /* JADX INFO: renamed from: w */
    private AbstractC6400k f15813w;

    /* JADX INFO: renamed from: x */
    private ComponentCallbacksC3594i f15814x;

    /* JADX INFO: renamed from: y */
    ComponentCallbacksC3594i f15815y;

    /* JADX INFO: renamed from: a */
    private final ArrayList f15791a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final C3608w f15793c = new C3608w();

    /* JADX INFO: renamed from: f */
    private final LayoutInflaterFactory2C3600o f15796f = new LayoutInflaterFactory2C3600o(this);

    /* JADX INFO: renamed from: h */
    private final AbstractC3324q f15798h = new b(false);

    /* JADX INFO: renamed from: i */
    private final AtomicInteger f15799i = new AtomicInteger();

    /* JADX INFO: renamed from: j */
    private final Map f15800j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k */
    private final Map f15801k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l */
    private final Map f15802l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n */
    private final C3601p f15804n = new C3601p(this);

    /* JADX INFO: renamed from: o */
    private final CopyOnWriteArrayList f15805o = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: p */
    private final InterfaceC1763a f15806p = new InterfaceC1763a() { // from class: j0.l
        @Override // p126O.InterfaceC1763a
        public final void accept(Object obj) {
            AbstractC3602q.m17334e(this.f28350a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: q */
    private final InterfaceC1763a f15807q = new InterfaceC1763a() { // from class: j0.m
        @Override // p126O.InterfaceC1763a
        public final void accept(Object obj) {
            AbstractC3602q.m17326a(this.f28351a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: r */
    private final InterfaceC1763a f15808r = new InterfaceC1763a() { // from class: j0.n
        @Override // p126O.InterfaceC1763a
        public final void accept(Object obj) {
            AbstractC3602q.m17332d(this.f28352a, (C0216e) obj);
        }
    };

    /* JADX INFO: renamed from: s */
    private final InterfaceC1763a f15809s = new InterfaceC1763a() { // from class: j0.o
        @Override // p126O.InterfaceC1763a
        public final void accept(Object obj) {
            AbstractC3602q.m17329c(this.f28353a, (C0225n) obj);
        }
    };

    /* JADX INFO: renamed from: t */
    private final InterfaceC1833B f15810t = new c();

    /* JADX INFO: renamed from: u */
    int f15811u = -1;

    /* JADX INFO: renamed from: z */
    private AbstractC3598m f15816z = null;

    /* JADX INFO: renamed from: A */
    private AbstractC3598m f15773A = new d();

    /* JADX INFO: renamed from: B */
    private InterfaceC3584G f15774B = null;

    /* JADX INFO: renamed from: C */
    private InterfaceC3584G f15775C = new e();

    /* JADX INFO: renamed from: G */
    ArrayDeque f15779G = new ArrayDeque();

    /* JADX INFO: renamed from: R */
    private Runnable f15790R = new f();

    /* JADX INFO: renamed from: androidx.fragment.app.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC5948b {
        a() {
        }

        @Override // p277e.InterfaceC5948b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo97a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                iArr[i8] = ((Boolean) arrayList.get(i8)).booleanValue() ? 0 : -1;
            }
            l lVar = (l) AbstractC3602q.this.f15779G.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVar.f15827n;
            int i9 = lVar.f15828o;
            ComponentCallbacksC3594i componentCallbacksC3594iM17500i = AbstractC3602q.this.f15793c.m17500i(str);
            if (componentCallbacksC3594iM17500i != null) {
                componentCallbacksC3594iM17500i.mo17191T0(i9, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC3324q {
        b(boolean z8) {
            super(z8);
        }

        @Override // androidx.activity.AbstractC3324q
        /* JADX INFO: renamed from: d */
        public void mo14827d() {
            AbstractC3602q.this.m17360D0();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements InterfaceC1833B {
        c() {
        }

        @Override // p135P.InterfaceC1833B
        /* JADX INFO: renamed from: a */
        public boolean mo8855a(MenuItem menuItem) {
            return AbstractC3602q.this.m17368I(menuItem);
        }

        @Override // p135P.InterfaceC1833B
        /* JADX INFO: renamed from: b */
        public void mo8856b(Menu menu) {
            AbstractC3602q.this.m17369J(menu);
        }

        @Override // p135P.InterfaceC1833B
        /* JADX INFO: renamed from: c */
        public void mo8857c(Menu menu, MenuInflater menuInflater) {
            AbstractC3602q.this.m17356B(menu, menuInflater);
        }

        @Override // p135P.InterfaceC1833B
        /* JADX INFO: renamed from: d */
        public void mo8858d(Menu menu) {
            AbstractC3602q.this.m17375N(menu);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends AbstractC3598m {
        d() {
        }

        @Override // androidx.fragment.app.AbstractC3598m
        /* JADX INFO: renamed from: a */
        public ComponentCallbacksC3594i mo17296a(ClassLoader classLoader, String str) {
            return AbstractC3602q.this.m17425u0().m31516d(AbstractC3602q.this.m17425u0().m17299u(), str, null);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e implements InterfaceC3584G {
        e() {
        }

        @Override // androidx.fragment.app.InterfaceC3584G
        /* JADX INFO: renamed from: a */
        public AbstractC3582F mo17049a(ViewGroup viewGroup) {
            return new C3591f(viewGroup);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3602q.this.m17394Z(true);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g implements InterfaceC6407r {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ComponentCallbacksC3594i f15823n;

        g(ComponentCallbacksC3594i componentCallbacksC3594i) {
            this.f15823n = componentCallbacksC3594i;
        }

        @Override // p327j0.InterfaceC6407r
        /* JADX INFO: renamed from: a */
        public void mo17271a(AbstractC3602q abstractC3602q, ComponentCallbacksC3594i componentCallbacksC3594i) {
            this.f15823n.m17246x0(componentCallbacksC3594i);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h implements InterfaceC5948b {
        h() {
        }

        @Override // p277e.InterfaceC5948b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo97a(C5947a c5947a) {
            l lVar = (l) AbstractC3602q.this.f15779G.pollLast();
            if (lVar == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVar.f15827n;
            int i8 = lVar.f15828o;
            ComponentCallbacksC3594i componentCallbacksC3594iM17500i = AbstractC3602q.this.f15793c.m17500i(str);
            if (componentCallbacksC3594iM17500i != null) {
                componentCallbacksC3594iM17500i.mo14122u0(i8, c5947a.m29867c(), c5947a.m29866a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class i implements InterfaceC5948b {
        i() {
        }

        @Override // p277e.InterfaceC5948b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo97a(C5947a c5947a) {
            l lVar = (l) AbstractC3602q.this.f15779G.pollFirst();
            if (lVar == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVar.f15827n;
            int i8 = lVar.f15828o;
            ComponentCallbacksC3594i componentCallbacksC3594iM17500i = AbstractC3602q.this.f15793c.m17500i(str);
            if (componentCallbacksC3594iM17500i != null) {
                componentCallbacksC3594iM17500i.mo14122u0(i8, c5947a.m29867c(), c5947a.m29866a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface j {
        int getId();

        String getName();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class k extends AbstractC6047a {
        k() {
        }

        @Override // p287f.AbstractC6047a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent mo17439a(Context context, C5952f c5952f) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentM29884a = c5952f.m29884a();
            if (intentM29884a != null && (bundleExtra = intentM29884a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentM29884a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentM29884a.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    c5952f = new C5952f.a(c5952f.m29887e()).m29889b(null).m29890c(c5952f.m29886d(), c5952f.m29885c()).m29888a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c5952f);
            if (AbstractC3602q.m17317H0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p287f.AbstractC6047a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C5947a mo17440c(int i8, Intent intent) {
            return new C5947a(i8, intent);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface m {
        /* JADX INFO: renamed from: a */
        void mo17445a(ComponentCallbacksC3594i componentCallbacksC3594i, boolean z8);

        /* JADX INFO: renamed from: b */
        void mo17446b(ComponentCallbacksC3594i componentCallbacksC3594i, boolean z8);

        void onBackStackChanged();
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface n {
        /* JADX INFO: renamed from: a */
        boolean mo17050a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class o implements n {

        /* JADX INFO: renamed from: a */
        final String f15829a;

        /* JADX INFO: renamed from: b */
        final int f15830b;

        /* JADX INFO: renamed from: c */
        final int f15831c;

        o(String str, int i8, int i9) {
            this.f15829a = str;
            this.f15830b = i8;
            this.f15831c = i9;
        }

        @Override // androidx.fragment.app.AbstractC3602q.n
        /* JADX INFO: renamed from: a */
        public boolean mo17050a(ArrayList arrayList, ArrayList arrayList2) {
            ComponentCallbacksC3594i componentCallbacksC3594i = AbstractC3602q.this.f15815y;
            if (componentCallbacksC3594i == null || this.f15830b >= 0 || this.f15829a != null || !componentCallbacksC3594i.m17142B().m17391W0()) {
                return AbstractC3602q.this.m17395Z0(arrayList, arrayList2, this.f15829a, this.f15830b, this.f15831c);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: B0 */
    static ComponentCallbacksC3594i m17316B0(View view) {
        Object tag = view.getTag(AbstractC6287b.f28047a);
        if (tag instanceof ComponentCallbacksC3594i) {
            return (ComponentCallbacksC3594i) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public static boolean m17317H0(int i8) {
        return f15772S || Log.isLoggable("FragmentManager", i8);
    }

    /* JADX INFO: renamed from: I0 */
    private boolean m17318I0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        return (componentCallbacksC3594i.f15674R && componentCallbacksC3594i.f15675S) || componentCallbacksC3594i.f15665I.m17419o();
    }

    /* JADX INFO: renamed from: J0 */
    private boolean m17319J0() {
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15814x;
        if (componentCallbacksC3594i == null) {
            return true;
        }
        return componentCallbacksC3594i.m17216j0() && this.f15814x.m17181Q().m17319J0();
    }

    /* JADX INFO: renamed from: K */
    private void m17320K(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (componentCallbacksC3594i == null || !componentCallbacksC3594i.equals(m17399d0(componentCallbacksC3594i.f15703s))) {
            return;
        }
        componentCallbacksC3594i.m17236s1();
    }

    /* JADX INFO: renamed from: R */
    private void m17321R(int i8) {
        try {
            this.f15792b = true;
            this.f15793c.m17495d(i8);
            m17383R0(i8, false);
            Iterator it = m17352s().iterator();
            while (it.hasNext()) {
                ((AbstractC3582F) it.next()).m17019n();
            }
            this.f15792b = false;
            m17394Z(true);
        } catch (Throwable th) {
            this.f15792b = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: U */
    private void m17322U() {
        if (this.f15784L) {
            this.f15784L = false;
            m17344n1();
        }
    }

    /* JADX INFO: renamed from: W */
    private void m17323W() {
        Iterator it = m17352s().iterator();
        while (it.hasNext()) {
            ((AbstractC3582F) it.next()).m17019n();
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m17324Y(boolean z8) {
        if (this.f15792b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f15812v == null) {
            if (!this.f15783K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f15812v.m17300v().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z8) {
            m17346p();
        }
        if (this.f15785M == null) {
            this.f15785M = new ArrayList();
            this.f15786N = new ArrayList();
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private boolean m17325Y0(String str, int i8, int i9) {
        m17394Z(false);
        m17324Y(true);
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15815y;
        if (componentCallbacksC3594i != null && i8 < 0 && str == null && componentCallbacksC3594i.m17142B().m17391W0()) {
            return true;
        }
        boolean zM17395Z0 = m17395Z0(this.f15785M, this.f15786N, str, i8, i9);
        if (zM17395Z0) {
            this.f15792b = true;
            try {
                m17331c1(this.f15785M, this.f15786N);
                m17349q();
            } catch (Throwable th) {
                m17349q();
                throw th;
            }
        }
        m17348p1();
        m17322U();
        this.f15793c.m17493b();
        return zM17395Z0;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17326a(AbstractC3602q abstractC3602q, Integer num) {
        if (abstractC3602q.m17319J0() && num.intValue() == 80) {
            abstractC3602q.m17361E(false);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private static void m17328b0(ArrayList arrayList, ArrayList arrayList2, int i8, int i9) {
        while (i8 < i9) {
            C3586a c3586a = (C3586a) arrayList.get(i8);
            if (((Boolean) arrayList2.get(i8)).booleanValue()) {
                c3586a.m17057q(-1);
                c3586a.m17062v();
            } else {
                c3586a.m17057q(1);
                c3586a.m17061u();
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m17329c(AbstractC3602q abstractC3602q, C0225n c0225n) {
        if (abstractC3602q.m17319J0()) {
            abstractC3602q.m17373M(c0225n.m855a(), false);
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m17330c0(ArrayList arrayList, ArrayList arrayList2, int i8, int i9) {
        ArrayList arrayList3;
        boolean z8 = ((C3586a) arrayList.get(i8)).f15892r;
        ArrayList arrayList4 = this.f15787O;
        if (arrayList4 == null) {
            this.f15787O = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.f15787O.addAll(this.f15793c.m17506o());
        ComponentCallbacksC3594i componentCallbacksC3594iM17433y0 = m17433y0();
        boolean z9 = false;
        for (int i10 = i8; i10 < i9; i10++) {
            C3586a c3586a = (C3586a) arrayList.get(i10);
            componentCallbacksC3594iM17433y0 = !((Boolean) arrayList2.get(i10)).booleanValue() ? c3586a.m17063w(this.f15787O, componentCallbacksC3594iM17433y0) : c3586a.m17065y(this.f15787O, componentCallbacksC3594iM17433y0);
            z9 = z9 || c3586a.f15883i;
        }
        this.f15787O.clear();
        if (!z8 && this.f15811u >= 1) {
            for (int i11 = i8; i11 < i9; i11++) {
                ArrayList arrayList5 = ((C3586a) arrayList.get(i11)).f15877c;
                int size = arrayList5.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj = arrayList5.get(i12);
                    i12++;
                    ComponentCallbacksC3594i componentCallbacksC3594i = ((AbstractC3609x.a) obj).f15895b;
                    if (componentCallbacksC3594i != null && componentCallbacksC3594i.f15663G != null) {
                        this.f15793c.m17509r(m17424u(componentCallbacksC3594i));
                    }
                }
            }
        }
        m17328b0(arrayList, arrayList2, i8, i9);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i9 - 1)).booleanValue();
        if (z9 && (arrayList3 = this.f15803m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj2 = arrayList.get(i13);
                i13++;
                linkedHashSet.addAll(m17341l0((C3586a) obj2));
            }
            ArrayList arrayList6 = this.f15803m;
            int size3 = arrayList6.size();
            int i14 = 0;
            while (i14 < size3) {
                Object obj3 = arrayList6.get(i14);
                i14++;
                m mVar = (m) obj3;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    mVar.mo17446b((ComponentCallbacksC3594i) it.next(), zBooleanValue);
                }
            }
            ArrayList arrayList7 = this.f15803m;
            int size4 = arrayList7.size();
            int i15 = 0;
            while (i15 < size4) {
                Object obj4 = arrayList7.get(i15);
                i15++;
                m mVar2 = (m) obj4;
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    mVar2.mo17445a((ComponentCallbacksC3594i) it2.next(), zBooleanValue);
                }
            }
        }
        for (int i16 = i8; i16 < i9; i16++) {
            C3586a c3586a2 = (C3586a) arrayList.get(i16);
            if (zBooleanValue) {
                for (int size5 = c3586a2.f15877c.size() - 1; size5 >= 0; size5--) {
                    ComponentCallbacksC3594i componentCallbacksC3594i2 = ((AbstractC3609x.a) c3586a2.f15877c.get(size5)).f15895b;
                    if (componentCallbacksC3594i2 != null) {
                        m17424u(componentCallbacksC3594i2).m17481m();
                    }
                }
            } else {
                ArrayList arrayList8 = c3586a2.f15877c;
                int size6 = arrayList8.size();
                int i17 = 0;
                while (i17 < size6) {
                    Object obj5 = arrayList8.get(i17);
                    i17++;
                    ComponentCallbacksC3594i componentCallbacksC3594i3 = ((AbstractC3609x.a) obj5).f15895b;
                    if (componentCallbacksC3594i3 != null) {
                        m17424u(componentCallbacksC3594i3).m17481m();
                    }
                }
            }
        }
        m17383R0(this.f15811u, true);
        for (AbstractC3582F abstractC3582F : m17353t(arrayList, i8, i9)) {
            abstractC3582F.m17024v(zBooleanValue);
            abstractC3582F.m17023t();
            abstractC3582F.m17018k();
        }
        while (i8 < i9) {
            C3586a c3586a3 = (C3586a) arrayList.get(i8);
            if (((Boolean) arrayList2.get(i8)).booleanValue() && c3586a3.f15589v >= 0) {
                c3586a3.f15589v = -1;
            }
            c3586a3.m17064x();
            i8++;
        }
        if (z9) {
            m17333d1();
        }
    }

    /* JADX INFO: renamed from: c1 */
    private void m17331c1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i8 < size) {
            if (!((C3586a) arrayList.get(i8)).f15892r) {
                if (i9 != i8) {
                    m17330c0(arrayList, arrayList2, i9, i8);
                }
                i9 = i8 + 1;
                if (((Boolean) arrayList2.get(i8)).booleanValue()) {
                    while (i9 < size && ((Boolean) arrayList2.get(i9)).booleanValue() && !((C3586a) arrayList.get(i9)).f15892r) {
                        i9++;
                    }
                }
                m17330c0(arrayList, arrayList2, i8, i9);
                i8 = i9 - 1;
            }
            i8++;
        }
        if (i9 != size) {
            m17330c0(arrayList, arrayList2, i9, size);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m17332d(AbstractC3602q abstractC3602q, C0216e c0216e) {
        if (abstractC3602q.m17319J0()) {
            abstractC3602q.m17363F(c0216e.m780a(), false);
        }
    }

    /* JADX INFO: renamed from: d1 */
    private void m17333d1() {
        if (this.f15803m != null) {
            for (int i8 = 0; i8 < this.f15803m.size(); i8++) {
                ((m) this.f15803m.get(i8)).onBackStackChanged();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m17334e(AbstractC3602q abstractC3602q, Configuration configuration) {
        if (abstractC3602q.m17319J0()) {
            abstractC3602q.m17432y(configuration, false);
        }
    }

    /* JADX INFO: renamed from: e0 */
    private int m17335e0(String str, int i8, boolean z8) {
        ArrayList arrayList = this.f15794d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i8 < 0) {
            if (z8) {
                return 0;
            }
            return this.f15794d.size() - 1;
        }
        int size = this.f15794d.size() - 1;
        while (size >= 0) {
            C3586a c3586a = (C3586a) this.f15794d.get(size);
            if ((str != null && str.equals(c3586a.getName())) || (i8 >= 0 && i8 == c3586a.f15589v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z8) {
            if (size == this.f15794d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C3586a c3586a2 = (C3586a) this.f15794d.get(size - 1);
            if ((str == null || !str.equals(c3586a2.getName())) && (i8 < 0 || i8 != c3586a2.f15589v)) {
                break;
            }
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: f1 */
    static int m17337f1(int i8) {
        if (i8 == 4097) {
            return 8194;
        }
        if (i8 == 8194) {
            return 4097;
        }
        if (i8 == 8197) {
            return 4100;
        }
        if (i8 != 4099) {
            return i8 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    /* JADX INFO: renamed from: i0 */
    static AbstractC3602q m17338i0(View view) {
        AbstractActivityC3595j abstractActivityC3595j;
        ComponentCallbacksC3594i componentCallbacksC3594iM17339j0 = m17339j0(view);
        if (componentCallbacksC3594iM17339j0 != null) {
            if (componentCallbacksC3594iM17339j0.m17216j0()) {
                return componentCallbacksC3594iM17339j0.m17142B();
            }
            throw new IllegalStateException("The Fragment " + componentCallbacksC3594iM17339j0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                abstractActivityC3595j = null;
                break;
            }
            if (context instanceof AbstractActivityC3595j) {
                abstractActivityC3595j = (AbstractActivityC3595j) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (abstractActivityC3595j != null) {
            return abstractActivityC3595j.m17264M();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* JADX INFO: renamed from: j0 */
    static ComponentCallbacksC3594i m17339j0(View view) {
        while (view != null) {
            ComponentCallbacksC3594i componentCallbacksC3594iM17316B0 = m17316B0(view);
            if (componentCallbacksC3594iM17316B0 != null) {
                return componentCallbacksC3594iM17316B0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    private void m17340k0() {
        Iterator it = m17352s().iterator();
        while (it.hasNext()) {
            ((AbstractC3582F) it.next()).m17020o();
        }
    }

    /* JADX INFO: renamed from: l0 */
    private Set m17341l0(C3586a c3586a) {
        HashSet hashSet = new HashSet();
        for (int i8 = 0; i8 < c3586a.f15877c.size(); i8++) {
            ComponentCallbacksC3594i componentCallbacksC3594i = ((AbstractC3609x.a) c3586a.f15877c.get(i8)).f15895b;
            if (componentCallbacksC3594i != null && c3586a.f15883i) {
                hashSet.add(componentCallbacksC3594i);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: l1 */
    private void m17342l1(ComponentCallbacksC3594i componentCallbacksC3594i) {
        ViewGroup viewGroupM17351r0 = m17351r0(componentCallbacksC3594i);
        if (viewGroupM17351r0 == null || componentCallbacksC3594i.m17148D() + componentCallbacksC3594i.m17156G() + componentCallbacksC3594i.m17187S() + componentCallbacksC3594i.m17190T() <= 0) {
            return;
        }
        if (viewGroupM17351r0.getTag(AbstractC6287b.f28049c) == null) {
            viewGroupM17351r0.setTag(AbstractC6287b.f28049c, componentCallbacksC3594i);
        }
        ((ComponentCallbacksC3594i) viewGroupM17351r0.getTag(AbstractC6287b.f28049c)).m17177O1(componentCallbacksC3594i.m17184R());
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m17343m0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f15791a) {
            if (this.f15791a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f15791a.size();
                boolean zMo17050a = false;
                for (int i8 = 0; i8 < size; i8++) {
                    zMo17050a |= ((n) this.f15791a.get(i8)).mo17050a(arrayList, arrayList2);
                }
                this.f15791a.clear();
                this.f15812v.m17300v().removeCallbacks(this.f15790R);
                return zMo17050a;
            } catch (Throwable th) {
                this.f15791a.clear();
                this.f15812v.m17300v().removeCallbacks(this.f15790R);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n1 */
    private void m17344n1() {
        Iterator it = this.f15793c.m17502k().iterator();
        while (it.hasNext()) {
            m17388U0((C3607v) it.next());
        }
    }

    /* JADX INFO: renamed from: o1 */
    private void m17345o1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C3579C("FragmentManager"));
        AbstractC3599n abstractC3599n = this.f15812v;
        if (abstractC3599n != null) {
            try {
                abstractC3599n.mo17272w("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e9) {
                Log.e("FragmentManager", "Failed dumping state", e9);
                throw runtimeException;
            }
        }
        try {
            m17389V("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e10) {
            Log.e("FragmentManager", "Failed dumping state", e10);
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: p */
    private void m17346p() {
        if (m17378O0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: renamed from: p0 */
    private C3605t m17347p0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        return this.f15788P.m17456j(componentCallbacksC3594i);
    }

    /* JADX INFO: renamed from: p1 */
    private void m17348p1() {
        synchronized (this.f15791a) {
            try {
                if (this.f15791a.isEmpty()) {
                    this.f15798h.m14833j(m17420o0() > 0 && m17374M0(this.f15814x));
                } else {
                    this.f15798h.m14833j(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m17349q() {
        this.f15792b = false;
        this.f15786N.clear();
        this.f15785M.clear();
    }

    /* JADX INFO: renamed from: r */
    private void m17350r() {
        boolean zM17459n;
        AbstractC3599n abstractC3599n = this.f15812v;
        if (abstractC3599n instanceof InterfaceC3799Y) {
            zM17459n = this.f15793c.m17507p().m17459n();
        } else {
            zM17459n = abstractC3599n.m17299u() instanceof Activity ? !((Activity) this.f15812v.m17299u()).isChangingConfigurations() : true;
        }
        if (zM17459n) {
            Iterator it = this.f15800j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C3588c) it.next()).f15605n.iterator();
                while (it2.hasNext()) {
                    this.f15793c.m17507p().m17454g((String) it2.next());
                }
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    private ViewGroup m17351r0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        ViewGroup viewGroup = componentCallbacksC3594i.f15677U;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (componentCallbacksC3594i.f15668L > 0 && this.f15813w.mo17130n()) {
            View viewMo17129e = this.f15813w.mo17129e(componentCallbacksC3594i.f15668L);
            if (viewMo17129e instanceof ViewGroup) {
                return (ViewGroup) viewMo17129e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private Set m17352s() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f15793c.m17502k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((C3607v) it.next()).m17480k().f15677U;
            if (viewGroup != null) {
                hashSet.add(AbstractC3582F.m17011s(viewGroup, m17435z0()));
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: t */
    private Set m17353t(ArrayList arrayList, int i8, int i9) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i8 < i9) {
            ArrayList arrayList2 = ((C3586a) arrayList.get(i8)).f15877c;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                ComponentCallbacksC3594i componentCallbacksC3594i = ((AbstractC3609x.a) obj).f15895b;
                if (componentCallbacksC3594i != null && (viewGroup = componentCallbacksC3594i.f15677U) != null) {
                    hashSet.add(AbstractC3582F.m17010r(viewGroup, this));
                }
            }
            i8++;
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: A */
    void m17354A() {
        this.f15781I = false;
        this.f15782J = false;
        this.f15788P.m17461p(false);
        m17321R(1);
    }

    /* JADX INFO: renamed from: A0 */
    public C6508c.c m17355A0() {
        return this.f15789Q;
    }

    /* JADX INFO: renamed from: B */
    boolean m17356B(Menu menu, MenuInflater menuInflater) {
        if (this.f15811u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z8 = false;
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null && m17372L0(componentCallbacksC3594i) && componentCallbacksC3594i.m17212f1(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(componentCallbacksC3594i);
                z8 = true;
            }
        }
        if (this.f15795e != null) {
            for (int i8 = 0; i8 < this.f15795e.size(); i8++) {
                ComponentCallbacksC3594i componentCallbacksC3594i2 = (ComponentCallbacksC3594i) this.f15795e.get(i8);
                if (arrayList == null || !arrayList.contains(componentCallbacksC3594i2)) {
                    componentCallbacksC3594i2.m17154F0();
                }
            }
        }
        this.f15795e = arrayList;
        return z8;
    }

    /* JADX INFO: renamed from: C */
    void m17357C() {
        this.f15783K = true;
        m17394Z(true);
        m17323W();
        m17350r();
        m17321R(-1);
        Object obj = this.f15812v;
        if (obj instanceof InterfaceC0277e) {
            ((InterfaceC0277e) obj).mo1213j(this.f15807q);
        }
        Object obj2 = this.f15812v;
        if (obj2 instanceof InterfaceC0276d) {
            ((InterfaceC0276d) obj2).mo1211r(this.f15806p);
        }
        Object obj3 = this.f15812v;
        if (obj3 instanceof InterfaceC0222k) {
            ((InterfaceC0222k) obj3).mo849o(this.f15808r);
        }
        Object obj4 = this.f15812v;
        if (obj4 instanceof InterfaceC0223l) {
            ((InterfaceC0223l) obj4).mo852q(this.f15809s);
        }
        Object obj5 = this.f15812v;
        if ((obj5 instanceof InterfaceC1934y) && this.f15814x == null) {
            ((InterfaceC1934y) obj5).mo9253c(this.f15810t);
        }
        this.f15812v = null;
        this.f15813w = null;
        this.f15814x = null;
        if (this.f15797g != null) {
            this.f15798h.m14831h();
            this.f15797g = null;
        }
        AbstractC5949c abstractC5949c = this.f15776D;
        if (abstractC5949c != null) {
            abstractC5949c.mo17253c();
            this.f15777E.mo17253c();
            this.f15778F.mo17253c();
        }
    }

    /* JADX INFO: renamed from: C0 */
    C3798X m17358C0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        return this.f15788P.m17458m(componentCallbacksC3594i);
    }

    /* JADX INFO: renamed from: D */
    void m17359D() {
        m17321R(1);
    }

    /* JADX INFO: renamed from: D0 */
    void m17360D0() {
        m17394Z(true);
        if (this.f15798h.m14830g()) {
            m17391W0();
        } else {
            this.f15797g.m14850k();
        }
    }

    /* JADX INFO: renamed from: E */
    void m17361E(boolean z8) {
        if (z8 && (this.f15812v instanceof InterfaceC0277e)) {
            m17345o1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null) {
                componentCallbacksC3594i.m17221l1();
                if (z8) {
                    componentCallbacksC3594i.f15665I.m17361E(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    void m17362E0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (m17317H0(2)) {
            Log.v("FragmentManager", "hide: " + componentCallbacksC3594i);
        }
        if (componentCallbacksC3594i.f15670N) {
            return;
        }
        componentCallbacksC3594i.f15670N = true;
        componentCallbacksC3594i.f15684b0 = true ^ componentCallbacksC3594i.f15684b0;
        m17342l1(componentCallbacksC3594i);
    }

    /* JADX INFO: renamed from: F */
    void m17363F(boolean z8, boolean z9) {
        if (z9 && (this.f15812v instanceof InterfaceC0222k)) {
            m17345o1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null) {
                componentCallbacksC3594i.m17223m1(z8);
                if (z9) {
                    componentCallbacksC3594i.f15665I.m17363F(z8, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    void m17364F0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (componentCallbacksC3594i.f15709y && m17318I0(componentCallbacksC3594i)) {
            this.f15780H = true;
        }
    }

    /* JADX INFO: renamed from: G */
    void m17365G(ComponentCallbacksC3594i componentCallbacksC3594i) {
        Iterator it = this.f15805o.iterator();
        while (it.hasNext()) {
            ((InterfaceC6407r) it.next()).mo17271a(this, componentCallbacksC3594i);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m17366G0() {
        return this.f15783K;
    }

    /* JADX INFO: renamed from: H */
    void m17367H() {
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17503l()) {
            if (componentCallbacksC3594i != null) {
                componentCallbacksC3594i.m17162J0(componentCallbacksC3594i.m17218k0());
                componentCallbacksC3594i.f15665I.m17367H();
            }
        }
    }

    /* JADX INFO: renamed from: I */
    boolean m17368I(MenuItem menuItem) {
        if (this.f15811u < 1) {
            return false;
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null && componentCallbacksC3594i.m17225n1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    void m17369J(Menu menu) {
        if (this.f15811u < 1) {
            return;
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null) {
                componentCallbacksC3594i.m17227o1(menu);
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    boolean m17370K0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (componentCallbacksC3594i == null) {
            return false;
        }
        return componentCallbacksC3594i.m17218k0();
    }

    /* JADX INFO: renamed from: L */
    void m17371L() {
        m17321R(5);
    }

    /* JADX INFO: renamed from: L0 */
    boolean m17372L0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (componentCallbacksC3594i == null) {
            return true;
        }
        return componentCallbacksC3594i.m17222m0();
    }

    /* JADX INFO: renamed from: M */
    void m17373M(boolean z8, boolean z9) {
        if (z9 && (this.f15812v instanceof InterfaceC0223l)) {
            m17345o1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null) {
                componentCallbacksC3594i.m17232q1(z8);
                if (z9) {
                    componentCallbacksC3594i.f15665I.m17373M(z8, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    boolean m17374M0(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (componentCallbacksC3594i == null) {
            return true;
        }
        AbstractC3602q abstractC3602q = componentCallbacksC3594i.f15663G;
        return componentCallbacksC3594i.equals(abstractC3602q.m17433y0()) && m17374M0(abstractC3602q.f15814x);
    }

    /* JADX INFO: renamed from: N */
    boolean m17375N(Menu menu) {
        boolean z8 = false;
        if (this.f15811u < 1) {
            return false;
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null && m17372L0(componentCallbacksC3594i) && componentCallbacksC3594i.m17234r1(menu)) {
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: N0 */
    boolean m17376N0(int i8) {
        return this.f15811u >= i8;
    }

    /* JADX INFO: renamed from: O */
    void m17377O() {
        m17348p1();
        m17320K(this.f15815y);
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m17378O0() {
        return this.f15781I || this.f15782J;
    }

    /* JADX INFO: renamed from: P */
    void m17379P() {
        this.f15781I = false;
        this.f15782J = false;
        this.f15788P.m17461p(false);
        m17321R(7);
    }

    /* JADX INFO: renamed from: P0 */
    void m17380P0(ComponentCallbacksC3594i componentCallbacksC3594i, String[] strArr, int i8) {
        if (this.f15778F == null) {
            this.f15812v.m17301z(componentCallbacksC3594i, strArr, i8);
            return;
        }
        this.f15779G.addLast(new l(componentCallbacksC3594i.f15703s, i8));
        this.f15778F.m29870a(strArr);
    }

    /* JADX INFO: renamed from: Q */
    void m17381Q() {
        this.f15781I = false;
        this.f15782J = false;
        this.f15788P.m17461p(false);
        m17321R(5);
    }

    /* JADX INFO: renamed from: Q0 */
    void m17382Q0(ComponentCallbacksC3594i componentCallbacksC3594i, Intent intent, int i8, Bundle bundle) {
        if (this.f15776D == null) {
            this.f15812v.m17297A(componentCallbacksC3594i, intent, i8, bundle);
            return;
        }
        this.f15779G.addLast(new l(componentCallbacksC3594i.f15703s, i8));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f15776D.m29870a(intent);
    }

    /* JADX INFO: renamed from: R0 */
    void m17383R0(int i8, boolean z8) {
        AbstractC3599n abstractC3599n;
        if (this.f15812v == null && i8 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z8 || i8 != this.f15811u) {
            this.f15811u = i8;
            this.f15793c.m17511t();
            m17344n1();
            if (this.f15780H && (abstractC3599n = this.f15812v) != null && this.f15811u == 7) {
                abstractC3599n.mo17268B();
                this.f15780H = false;
            }
        }
    }

    /* JADX INFO: renamed from: S */
    void m17384S() {
        this.f15782J = true;
        this.f15788P.m17461p(true);
        m17321R(4);
    }

    /* JADX INFO: renamed from: S0 */
    void m17385S0() {
        if (this.f15812v == null) {
            return;
        }
        this.f15781I = false;
        this.f15782J = false;
        this.f15788P.m17461p(false);
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null) {
                componentCallbacksC3594i.m17235s0();
            }
        }
    }

    /* JADX INFO: renamed from: T */
    void m17386T() {
        m17321R(2);
    }

    /* JADX INFO: renamed from: T0 */
    void m17387T0(FragmentContainerView fragmentContainerView) {
        View view;
        for (C3607v c3607v : this.f15793c.m17502k()) {
            ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
            if (componentCallbacksC3594iM17480k.f15668L == fragmentContainerView.getId() && (view = componentCallbacksC3594iM17480k.f15678V) != null && view.getParent() == null) {
                componentCallbacksC3594iM17480k.f15677U = fragmentContainerView;
                c3607v.m17471b();
            }
        }
    }

    /* JADX INFO: renamed from: U0 */
    void m17388U0(C3607v c3607v) {
        ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
        if (componentCallbacksC3594iM17480k.f15679W) {
            if (this.f15792b) {
                this.f15784L = true;
            } else {
                componentCallbacksC3594iM17480k.f15679W = false;
                c3607v.m17481m();
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public void m17389V(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f15793c.m17496e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f15795e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i8 = 0; i8 < size2; i8++) {
                ComponentCallbacksC3594i componentCallbacksC3594i = (ComponentCallbacksC3594i) this.f15795e.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC3594i.toString());
            }
        }
        ArrayList arrayList2 = this.f15794d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i9 = 0; i9 < size; i9++) {
                C3586a c3586a = (C3586a) this.f15794d.get(i9);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i9);
                printWriter.print(": ");
                printWriter.println(c3586a.toString());
                c3586a.m17059s(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f15799i.get());
        synchronized (this.f15791a) {
            try {
                int size3 = this.f15791a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i10 = 0; i10 < size3; i10++) {
                        n nVar = (n) this.f15791a.get(i10);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i10);
                        printWriter.print(": ");
                        printWriter.println(nVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f15812v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f15813w);
        if (this.f15814x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f15814x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f15811u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f15781I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f15782J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f15783K);
        if (this.f15780H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f15780H);
        }
    }

    /* JADX INFO: renamed from: V0 */
    void m17390V0(int i8, int i9, boolean z8) {
        if (i8 >= 0) {
            m17392X(new o(null, i8, i9), z8);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i8);
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m17391W0() {
        return m17325Y0(null, -1, 0);
    }

    /* JADX INFO: renamed from: X */
    void m17392X(n nVar, boolean z8) {
        if (!z8) {
            if (this.f15812v == null) {
                if (!this.f15783K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m17346p();
        }
        synchronized (this.f15791a) {
            try {
                if (this.f15812v == null) {
                    if (!z8) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f15791a.add(nVar);
                    m17407h1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m17393X0(int i8, int i9) {
        if (i8 >= 0) {
            return m17325Y0(null, i8, i9);
        }
        throw new IllegalArgumentException("Bad id: " + i8);
    }

    /* JADX INFO: renamed from: Z */
    boolean m17394Z(boolean z8) {
        m17324Y(z8);
        boolean z9 = false;
        while (m17343m0(this.f15785M, this.f15786N)) {
            z9 = true;
            this.f15792b = true;
            try {
                m17331c1(this.f15785M, this.f15786N);
                m17349q();
            } catch (Throwable th) {
                m17349q();
                throw th;
            }
        }
        m17348p1();
        m17322U();
        this.f15793c.m17493b();
        return z9;
    }

    /* JADX INFO: renamed from: Z0 */
    boolean m17395Z0(ArrayList arrayList, ArrayList arrayList2, String str, int i8, int i9) {
        int iM17335e0 = m17335e0(str, i8, (i9 & 1) != 0);
        if (iM17335e0 < 0) {
            return false;
        }
        for (int size = this.f15794d.size() - 1; size >= iM17335e0; size--) {
            arrayList.add((C3586a) this.f15794d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    void m17396a0(n nVar, boolean z8) {
        if (z8 && (this.f15812v == null || this.f15783K)) {
            return;
        }
        m17324Y(z8);
        if (nVar.mo17050a(this.f15785M, this.f15786N)) {
            this.f15792b = true;
            try {
                m17331c1(this.f15785M, this.f15786N);
                m17349q();
            } catch (Throwable th) {
                m17349q();
                throw th;
            }
        }
        m17348p1();
        m17322U();
        this.f15793c.m17493b();
    }

    /* JADX INFO: renamed from: a1 */
    void m17397a1(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (m17317H0(2)) {
            Log.v("FragmentManager", "remove: " + componentCallbacksC3594i + " nesting=" + componentCallbacksC3594i.f15662F);
        }
        boolean zM17220l0 = componentCallbacksC3594i.m17220l0();
        if (componentCallbacksC3594i.f15671O && zM17220l0) {
            return;
        }
        this.f15793c.m17512u(componentCallbacksC3594i);
        if (m17318I0(componentCallbacksC3594i)) {
            this.f15780H = true;
        }
        componentCallbacksC3594i.f15710z = true;
        m17342l1(componentCallbacksC3594i);
    }

    /* JADX INFO: renamed from: b1 */
    public void m17398b1(m mVar) {
        ArrayList arrayList = this.f15803m;
        if (arrayList != null) {
            arrayList.remove(mVar);
        }
    }

    /* JADX INFO: renamed from: d0 */
    ComponentCallbacksC3594i m17399d0(String str) {
        return this.f15793c.m17497f(str);
    }

    /* JADX INFO: renamed from: e1 */
    void m17400e1(Parcelable parcelable) {
        C3607v c3607v;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f15812v.m17299u().getClassLoader());
                this.f15801k.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f15812v.m17299u().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f15793c.m17515x(map);
        C3604s c3604s = (C3604s) bundle3.getParcelable("state");
        if (c3604s == null) {
            return;
        }
        this.f15793c.m17513v();
        ArrayList arrayList = c3604s.f15833n;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            Bundle bundleM17491B = this.f15793c.m17491B((String) obj, null);
            if (bundleM17491B != null) {
                ComponentCallbacksC3594i componentCallbacksC3594iM17455i = this.f15788P.m17455i(((C3606u) bundleM17491B.getParcelable("state")).f15851o);
                if (componentCallbacksC3594iM17455i != null) {
                    if (m17317H0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + componentCallbacksC3594iM17455i);
                    }
                    c3607v = new C3607v(this.f15804n, this.f15793c, componentCallbacksC3594iM17455i, bundleM17491B);
                } else {
                    c3607v = new C3607v(this.f15804n, this.f15793c, this.f15812v.m17299u().getClassLoader(), m17422s0(), bundleM17491B);
                }
                ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
                componentCallbacksC3594iM17480k.f15698o = bundleM17491B;
                componentCallbacksC3594iM17480k.f15663G = this;
                if (m17317H0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + componentCallbacksC3594iM17480k.f15703s + "): " + componentCallbacksC3594iM17480k);
                }
                c3607v.m17483o(this.f15812v.m17299u().getClassLoader());
                this.f15793c.m17509r(c3607v);
                c3607v.m17487s(this.f15811u);
            }
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15788P.m17457l()) {
            if (!this.f15793c.m17494c(componentCallbacksC3594i.f15703s)) {
                if (m17317H0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + componentCallbacksC3594i + " that was not found in the set of active Fragments " + c3604s.f15833n);
                }
                this.f15788P.m17460o(componentCallbacksC3594i);
                componentCallbacksC3594i.f15663G = this;
                C3607v c3607v2 = new C3607v(this.f15804n, this.f15793c, componentCallbacksC3594i);
                c3607v2.m17487s(1);
                c3607v2.m17481m();
                componentCallbacksC3594i.f15710z = true;
                c3607v2.m17481m();
            }
        }
        this.f15793c.m17514w(c3604s.f15834o);
        if (c3604s.f15835p != null) {
            this.f15794d = new ArrayList(c3604s.f15835p.length);
            int i9 = 0;
            while (true) {
                C3587b[] c3587bArr = c3604s.f15835p;
                if (i9 >= c3587bArr.length) {
                    break;
                }
                C3586a c3586aM17067c = c3587bArr[i9].m17067c(this);
                if (m17317H0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i9 + " (index " + c3586aM17067c.f15589v + "): " + c3586aM17067c);
                    PrintWriter printWriter = new PrintWriter(new C3579C("FragmentManager"));
                    c3586aM17067c.m17060t("  ", printWriter, false);
                    printWriter.close();
                }
                this.f15794d.add(c3586aM17067c);
                i9++;
            }
        } else {
            this.f15794d = null;
        }
        this.f15799i.set(c3604s.f15836q);
        String str3 = c3604s.f15837r;
        if (str3 != null) {
            ComponentCallbacksC3594i componentCallbacksC3594iM17399d0 = m17399d0(str3);
            this.f15815y = componentCallbacksC3594iM17399d0;
            m17320K(componentCallbacksC3594iM17399d0);
        }
        ArrayList arrayList2 = c3604s.f15838s;
        if (arrayList2 != null) {
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                this.f15800j.put((String) arrayList2.get(i10), (C3588c) c3604s.f15839t.get(i10));
            }
        }
        this.f15779G = new ArrayDeque(c3604s.f15840u);
    }

    /* JADX INFO: renamed from: f0 */
    public ComponentCallbacksC3594i m17401f0(int i8) {
        return this.f15793c.m17498g(i8);
    }

    /* JADX INFO: renamed from: g */
    void m17402g(C3586a c3586a) {
        if (this.f15794d == null) {
            this.f15794d = new ArrayList();
        }
        this.f15794d.add(c3586a);
    }

    /* JADX INFO: renamed from: g0 */
    public ComponentCallbacksC3594i m17403g0(String str) {
        return this.f15793c.m17499h(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: g1 */
    public Bundle m17404g1() {
        C3587b[] c3587bArr;
        int size;
        Bundle bundle = new Bundle();
        m17340k0();
        m17323W();
        m17394Z(true);
        this.f15781I = true;
        this.f15788P.m17461p(true);
        ArrayList arrayListM17516y = this.f15793c.m17516y();
        HashMap mapM17504m = this.f15793c.m17504m();
        if (!mapM17504m.isEmpty()) {
            ArrayList arrayListM17517z = this.f15793c.m17517z();
            ArrayList arrayList = this.f15794d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                c3587bArr = null;
            } else {
                c3587bArr = new C3587b[size];
                for (int i8 = 0; i8 < size; i8++) {
                    c3587bArr[i8] = new C3587b((C3586a) this.f15794d.get(i8));
                    if (m17317H0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i8 + ": " + this.f15794d.get(i8));
                    }
                }
            }
            C3604s c3604s = new C3604s();
            c3604s.f15833n = arrayListM17516y;
            c3604s.f15834o = arrayListM17517z;
            c3604s.f15835p = c3587bArr;
            c3604s.f15836q = this.f15799i.get();
            ComponentCallbacksC3594i componentCallbacksC3594i = this.f15815y;
            if (componentCallbacksC3594i != null) {
                c3604s.f15837r = componentCallbacksC3594i.f15703s;
            }
            c3604s.f15838s.addAll(this.f15800j.keySet());
            c3604s.f15839t.addAll(this.f15800j.values());
            c3604s.f15840u = new ArrayList(this.f15779G);
            bundle.putParcelable("state", c3604s);
            for (String str : this.f15801k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f15801k.get(str));
            }
            for (String str2 : mapM17504m.keySet()) {
                bundle.putBundle("fragment_" + str2, (Bundle) mapM17504m.get(str2));
            }
        } else if (m17317H0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: h */
    C3607v m17405h(ComponentCallbacksC3594i componentCallbacksC3594i) {
        String str = componentCallbacksC3594i.f15687e0;
        if (str != null) {
            C6508c.m31855f(componentCallbacksC3594i, str);
        }
        if (m17317H0(2)) {
            Log.v("FragmentManager", "add: " + componentCallbacksC3594i);
        }
        C3607v c3607vM17424u = m17424u(componentCallbacksC3594i);
        componentCallbacksC3594i.f15663G = this;
        this.f15793c.m17509r(c3607vM17424u);
        if (!componentCallbacksC3594i.f15671O) {
            this.f15793c.m17492a(componentCallbacksC3594i);
            componentCallbacksC3594i.f15710z = false;
            if (componentCallbacksC3594i.f15678V == null) {
                componentCallbacksC3594i.f15684b0 = false;
            }
            if (m17318I0(componentCallbacksC3594i)) {
                this.f15780H = true;
            }
        }
        return c3607vM17424u;
    }

    /* JADX INFO: renamed from: h0 */
    ComponentCallbacksC3594i m17406h0(String str) {
        return this.f15793c.m17500i(str);
    }

    /* JADX INFO: renamed from: h1 */
    void m17407h1() {
        synchronized (this.f15791a) {
            try {
                if (this.f15791a.size() == 1) {
                    this.f15812v.m17300v().removeCallbacks(this.f15790R);
                    this.f15812v.m17300v().post(this.f15790R);
                    m17348p1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m17408i(InterfaceC6407r interfaceC6407r) {
        this.f15805o.add(interfaceC6407r);
    }

    /* JADX INFO: renamed from: i1 */
    void m17409i1(ComponentCallbacksC3594i componentCallbacksC3594i, boolean z8) {
        ViewGroup viewGroupM17351r0 = m17351r0(componentCallbacksC3594i);
        if (viewGroupM17351r0 == null || !(viewGroupM17351r0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM17351r0).setDrawDisappearingViewsLast(!z8);
    }

    /* JADX INFO: renamed from: j */
    public void m17410j(m mVar) {
        if (this.f15803m == null) {
            this.f15803m = new ArrayList();
        }
        this.f15803m.add(mVar);
    }

    /* JADX INFO: renamed from: j1 */
    void m17411j1(ComponentCallbacksC3594i componentCallbacksC3594i, AbstractC3816m.b bVar) {
        if (componentCallbacksC3594i.equals(m17399d0(componentCallbacksC3594i.f15703s)) && (componentCallbacksC3594i.f15664H == null || componentCallbacksC3594i.f15663G == this)) {
            componentCallbacksC3594i.f15688f0 = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + componentCallbacksC3594i + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: k */
    int m17412k() {
        return this.f15799i.getAndIncrement();
    }

    /* JADX INFO: renamed from: k1 */
    void m17413k1(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (componentCallbacksC3594i == null || (componentCallbacksC3594i.equals(m17399d0(componentCallbacksC3594i.f15703s)) && (componentCallbacksC3594i.f15664H == null || componentCallbacksC3594i.f15663G == this))) {
            ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15815y;
            this.f15815y = componentCallbacksC3594i;
            m17320K(componentCallbacksC3594i2);
            m17320K(this.f15815y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + componentCallbacksC3594i + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    void m17414l(AbstractC3599n abstractC3599n, AbstractC6400k abstractC6400k, ComponentCallbacksC3594i componentCallbacksC3594i) {
        String str;
        InterfaceC3820q interfaceC3820q;
        if (this.f15812v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f15812v = abstractC3599n;
        this.f15813w = abstractC6400k;
        this.f15814x = componentCallbacksC3594i;
        if (componentCallbacksC3594i != null) {
            m17408i(new g(componentCallbacksC3594i));
        } else if (abstractC3599n instanceof InterfaceC6407r) {
            m17408i((InterfaceC6407r) abstractC3599n);
        }
        if (this.f15814x != null) {
            m17348p1();
        }
        if (abstractC3599n instanceof InterfaceC3328u) {
            InterfaceC3328u interfaceC3328u = (InterfaceC3328u) abstractC3599n;
            C3326s c3326sMo14802b = interfaceC3328u.mo14802b();
            this.f15797g = c3326sMo14802b;
            if (componentCallbacksC3594i != null) {
                interfaceC3820q = interfaceC3328u;
                interfaceC3820q = componentCallbacksC3594i;
            }
            interfaceC3820q = interfaceC3328u;
            c3326sMo14802b.m14848h(interfaceC3820q, this.f15798h);
        }
        if (componentCallbacksC3594i != null) {
            this.f15788P = componentCallbacksC3594i.f15663G.m17347p0(componentCallbacksC3594i);
        } else if (abstractC3599n instanceof InterfaceC3799Y) {
            this.f15788P = C3605t.m17450k(((InterfaceC3799Y) abstractC3599n).mo14806k());
        } else {
            this.f15788P = new C3605t(false);
        }
        this.f15788P.m17461p(m17378O0());
        this.f15793c.m17490A(this.f15788P);
        Object obj = this.f15812v;
        if ((obj instanceof InterfaceC2789i) && componentCallbacksC3594i == null) {
            C2786f c2786fMo13197m = ((InterfaceC2789i) obj).mo13197m();
            c2786fMo13197m.m13186c("android:support:fragments", new C2786f.b() { // from class: j0.p
                @Override // p209X1.C2786f.b
                /* JADX INFO: renamed from: a */
                public final Bundle mo13173a() {
                    return this.f28354a.m17404g1();
                }
            });
            Bundle bundleM13184a = c2786fMo13197m.m13184a("android:support:fragments");
            if (bundleM13184a != null) {
                m17400e1(bundleM13184a);
            }
        }
        Object obj2 = this.f15812v;
        if (obj2 instanceof InterfaceC5951e) {
            AbstractC5950d abstractC5950dMo14805i = ((InterfaceC5951e) obj2).mo14805i();
            if (componentCallbacksC3594i != null) {
                str = componentCallbacksC3594i.f15703s + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f15776D = abstractC5950dMo14805i.m29880j(str2 + "StartActivityForResult", new C6049c(), new h());
            this.f15777E = abstractC5950dMo14805i.m29880j(str2 + "StartIntentSenderForResult", new k(), new i());
            this.f15778F = abstractC5950dMo14805i.m29880j(str2 + "RequestPermissions", new C6048b(), new a());
        }
        Object obj3 = this.f15812v;
        if (obj3 instanceof InterfaceC0276d) {
            ((InterfaceC0276d) obj3).mo1210l(this.f15806p);
        }
        Object obj4 = this.f15812v;
        if (obj4 instanceof InterfaceC0277e) {
            ((InterfaceC0277e) obj4).mo1212g(this.f15807q);
        }
        Object obj5 = this.f15812v;
        if (obj5 instanceof InterfaceC0222k) {
            ((InterfaceC0222k) obj5).mo850p(this.f15808r);
        }
        Object obj6 = this.f15812v;
        if (obj6 instanceof InterfaceC0223l) {
            ((InterfaceC0223l) obj6).mo851f(this.f15809s);
        }
        Object obj7 = this.f15812v;
        if ((obj7 instanceof InterfaceC1934y) && componentCallbacksC3594i == null) {
            ((InterfaceC1934y) obj7).mo9254h(this.f15810t);
        }
    }

    /* JADX INFO: renamed from: m */
    void m17415m(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (m17317H0(2)) {
            Log.v("FragmentManager", "attach: " + componentCallbacksC3594i);
        }
        if (componentCallbacksC3594i.f15671O) {
            componentCallbacksC3594i.f15671O = false;
            if (componentCallbacksC3594i.f15709y) {
                return;
            }
            this.f15793c.m17492a(componentCallbacksC3594i);
            if (m17317H0(2)) {
                Log.v("FragmentManager", "add from attach: " + componentCallbacksC3594i);
            }
            if (m17318I0(componentCallbacksC3594i)) {
                this.f15780H = true;
            }
        }
    }

    /* JADX INFO: renamed from: m1 */
    void m17416m1(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (m17317H0(2)) {
            Log.v("FragmentManager", "show: " + componentCallbacksC3594i);
        }
        if (componentCallbacksC3594i.f15670N) {
            componentCallbacksC3594i.f15670N = false;
            componentCallbacksC3594i.f15684b0 = !componentCallbacksC3594i.f15684b0;
        }
    }

    /* JADX INFO: renamed from: n */
    public AbstractC3609x m17417n() {
        return new C3586a(this);
    }

    /* JADX INFO: renamed from: n0 */
    public j m17418n0(int i8) {
        return (j) this.f15794d.get(i8);
    }

    /* JADX INFO: renamed from: o */
    boolean m17419o() {
        boolean zM17318I0 = false;
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17503l()) {
            if (componentCallbacksC3594i != null) {
                zM17318I0 = m17318I0(componentCallbacksC3594i);
            }
            if (zM17318I0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o0 */
    public int m17420o0() {
        ArrayList arrayList = this.f15794d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: q0 */
    AbstractC6400k m17421q0() {
        return this.f15813w;
    }

    /* JADX INFO: renamed from: s0 */
    public AbstractC3598m m17422s0() {
        AbstractC3598m abstractC3598m = this.f15816z;
        if (abstractC3598m != null) {
            return abstractC3598m;
        }
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15814x;
        return componentCallbacksC3594i != null ? componentCallbacksC3594i.f15663G.m17422s0() : this.f15773A;
    }

    /* JADX INFO: renamed from: t0 */
    public List m17423t0() {
        return this.f15793c.m17506o();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15814x;
        if (componentCallbacksC3594i != null) {
            sb.append(componentCallbacksC3594i.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f15814x)));
            sb.append("}");
        } else {
            AbstractC3599n abstractC3599n = this.f15812v;
            if (abstractC3599n != null) {
                sb.append(abstractC3599n.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f15812v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    C3607v m17424u(ComponentCallbacksC3594i componentCallbacksC3594i) {
        C3607v c3607vM17505n = this.f15793c.m17505n(componentCallbacksC3594i.f15703s);
        if (c3607vM17505n != null) {
            return c3607vM17505n;
        }
        C3607v c3607v = new C3607v(this.f15804n, this.f15793c, componentCallbacksC3594i);
        c3607v.m17483o(this.f15812v.m17299u().getClassLoader());
        c3607v.m17487s(this.f15811u);
        return c3607v;
    }

    /* JADX INFO: renamed from: u0 */
    public AbstractC3599n m17425u0() {
        return this.f15812v;
    }

    /* JADX INFO: renamed from: v */
    void m17426v(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (m17317H0(2)) {
            Log.v("FragmentManager", "detach: " + componentCallbacksC3594i);
        }
        if (componentCallbacksC3594i.f15671O) {
            return;
        }
        componentCallbacksC3594i.f15671O = true;
        if (componentCallbacksC3594i.f15709y) {
            if (m17317H0(2)) {
                Log.v("FragmentManager", "remove from detach: " + componentCallbacksC3594i);
            }
            this.f15793c.m17512u(componentCallbacksC3594i);
            if (m17318I0(componentCallbacksC3594i)) {
                this.f15780H = true;
            }
            m17342l1(componentCallbacksC3594i);
        }
    }

    /* JADX INFO: renamed from: v0 */
    LayoutInflater.Factory2 m17427v0() {
        return this.f15796f;
    }

    /* JADX INFO: renamed from: w */
    void m17428w() {
        this.f15781I = false;
        this.f15782J = false;
        this.f15788P.m17461p(false);
        m17321R(4);
    }

    /* JADX INFO: renamed from: w0 */
    C3601p m17429w0() {
        return this.f15804n;
    }

    /* JADX INFO: renamed from: x */
    void m17430x() {
        this.f15781I = false;
        this.f15782J = false;
        this.f15788P.m17461p(false);
        m17321R(0);
    }

    /* JADX INFO: renamed from: x0 */
    ComponentCallbacksC3594i m17431x0() {
        return this.f15814x;
    }

    /* JADX INFO: renamed from: y */
    void m17432y(Configuration configuration, boolean z8) {
        if (z8 && (this.f15812v instanceof InterfaceC0276d)) {
            m17345o1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null) {
                componentCallbacksC3594i.m17207c1(configuration);
                if (z8) {
                    componentCallbacksC3594i.f15665I.m17432y(configuration, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    public ComponentCallbacksC3594i m17433y0() {
        return this.f15815y;
    }

    /* JADX INFO: renamed from: z */
    boolean m17434z(MenuItem menuItem) {
        if (this.f15811u < 1) {
            return false;
        }
        for (ComponentCallbacksC3594i componentCallbacksC3594i : this.f15793c.m17506o()) {
            if (componentCallbacksC3594i != null && componentCallbacksC3594i.m17208d1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z0 */
    InterfaceC3584G m17435z0() {
        InterfaceC3584G interfaceC3584G = this.f15774B;
        if (interfaceC3584G != null) {
            return interfaceC3584G;
        }
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15814x;
        return componentCallbacksC3594i != null ? componentCallbacksC3594i.f15663G.m17435z0() : this.f15775C;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        String f15827n;

        /* JADX INFO: renamed from: o */
        int f15828o;

        /* JADX INFO: renamed from: androidx.fragment.app.q$l$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i8) {
                return new l[i8];
            }
        }

        l(String str, int i8) {
            this.f15827n = str;
            this.f15828o = i8;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeString(this.f15827n);
            parcel.writeInt(this.f15828o);
        }

        l(Parcel parcel) {
            this.f15827n = parcel.readString();
            this.f15828o = parcel.readInt();
        }
    }
}
