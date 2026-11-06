package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.AbstractC3582F;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import p099L.C1497e;
import p135P.AbstractC1883a0;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p318i0.AbstractC6287b;

/* JADX INFO: renamed from: androidx.fragment.app.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3582F {

    /* JADX INFO: renamed from: f */
    public static final a f15555f = new a(null);

    /* JADX INFO: renamed from: a */
    private final ViewGroup f15556a;

    /* JADX INFO: renamed from: b */
    private final List f15557b;

    /* JADX INFO: renamed from: c */
    private final List f15558c;

    /* JADX INFO: renamed from: d */
    private boolean f15559d;

    /* JADX INFO: renamed from: e */
    private boolean f15560e;

    /* JADX INFO: renamed from: androidx.fragment.app.F$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC3582F m17025a(ViewGroup viewGroup, AbstractC3602q abstractC3602q) {
            AbstractC6232n.m31003e(viewGroup, "container");
            AbstractC6232n.m31003e(abstractC3602q, "fragmentManager");
            InterfaceC3584G interfaceC3584GM17435z0 = abstractC3602q.m17435z0();
            AbstractC6232n.m31002d(interfaceC3584GM17435z0, "fragmentManager.specialEffectsControllerFactory");
            return m17026b(viewGroup, interfaceC3584GM17435z0);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC3582F m17026b(ViewGroup viewGroup, InterfaceC3584G interfaceC3584G) {
            AbstractC6232n.m31003e(viewGroup, "container");
            AbstractC6232n.m31003e(interfaceC3584G, "factory");
            Object tag = viewGroup.getTag(AbstractC6287b.f28048b);
            if (tag instanceof AbstractC3582F) {
                return (AbstractC3582F) tag;
            }
            AbstractC3582F abstractC3582FMo17049a = interfaceC3584G.mo17049a(viewGroup);
            AbstractC6232n.m31002d(abstractC3582FMo17049a, "factory.createController(container)");
            viewGroup.setTag(AbstractC6287b.f28048b, abstractC3582FMo17049a);
            return abstractC3582FMo17049a;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.fragment.app.F$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends c {

        /* JADX INFO: renamed from: h */
        private final C3607v f15561h;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(c.b bVar, c.a aVar, C3607v c3607v, C1497e c1497e) {
            AbstractC6232n.m31003e(bVar, "finalState");
            AbstractC6232n.m31003e(aVar, "lifecycleImpact");
            AbstractC6232n.m31003e(c3607v, "fragmentStateManager");
            AbstractC6232n.m31003e(c1497e, "cancellationSignal");
            ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
            AbstractC6232n.m31002d(componentCallbacksC3594iM17480k, "fragmentStateManager.fragment");
            super(bVar, aVar, componentCallbacksC3594iM17480k, c1497e);
            this.f15561h = c3607v;
        }

        @Override // androidx.fragment.app.AbstractC3582F.c
        /* JADX INFO: renamed from: e */
        public void mo17027e() {
            super.mo17027e();
            this.f15561h.m17481m();
        }

        @Override // androidx.fragment.app.AbstractC3582F.c
        /* JADX INFO: renamed from: n */
        public void mo17028n() {
            if (m17036i() != c.a.ADDING) {
                if (m17036i() == c.a.REMOVING) {
                    ComponentCallbacksC3594i componentCallbacksC3594iM17480k = this.f15561h.m17480k();
                    AbstractC6232n.m31002d(componentCallbacksC3594iM17480k, "fragmentStateManager.fragment");
                    View viewM17152E1 = componentCallbacksC3594iM17480k.m17152E1();
                    AbstractC6232n.m31002d(viewM17152E1, "fragment.requireView()");
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewM17152E1.findFocus() + " on view " + viewM17152E1 + " for Fragment " + componentCallbacksC3594iM17480k);
                    }
                    viewM17152E1.clearFocus();
                    return;
                }
                return;
            }
            ComponentCallbacksC3594i componentCallbacksC3594iM17480k2 = this.f15561h.m17480k();
            AbstractC6232n.m31002d(componentCallbacksC3594iM17480k2, "fragmentStateManager.fragment");
            View viewFindFocus = componentCallbacksC3594iM17480k2.f15678V.findFocus();
            if (viewFindFocus != null) {
                componentCallbacksC3594iM17480k2.m17172M1(viewFindFocus);
                if (AbstractC3602q.m17317H0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + componentCallbacksC3594iM17480k2);
                }
            }
            View viewM17152E2 = m17035h().m17152E1();
            AbstractC6232n.m31002d(viewM17152E2, "this.fragment.requireView()");
            if (viewM17152E2.getParent() == null) {
                this.f15561h.m17471b();
                viewM17152E2.setAlpha(0.0f);
            }
            if (viewM17152E2.getAlpha() == 0.0f && viewM17152E2.getVisibility() == 0) {
                viewM17152E2.setVisibility(4);
            }
            viewM17152E2.setAlpha(componentCallbacksC3594iM17480k2.m17193U());
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.F$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {

        /* JADX INFO: renamed from: a */
        private b f15562a;

        /* JADX INFO: renamed from: b */
        private a f15563b;

        /* JADX INFO: renamed from: c */
        private final ComponentCallbacksC3594i f15564c;

        /* JADX INFO: renamed from: d */
        private final List f15565d;

        /* JADX INFO: renamed from: e */
        private final Set f15566e;

        /* JADX INFO: renamed from: f */
        private boolean f15567f;

        /* JADX INFO: renamed from: g */
        private boolean f15568g;

        /* JADX INFO: renamed from: androidx.fragment.app.F$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* JADX INFO: renamed from: androidx.fragment.app.F$c$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: n */
            public static final a f15573n = new a(null);

            /* JADX INFO: renamed from: androidx.fragment.app.F$c$b$a */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static final class a {
                public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final b m17045a(View view) {
                    AbstractC6232n.m31003e(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? b.INVISIBLE : m17046b(view.getVisibility());
                }

                /* JADX INFO: renamed from: b */
                public final b m17046b(int i8) {
                    if (i8 == 0) {
                        return b.VISIBLE;
                    }
                    if (i8 == 4) {
                        return b.INVISIBLE;
                    }
                    if (i8 == 8) {
                        return b.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i8);
                }

                private a() {
                }
            }

            /* JADX INFO: renamed from: androidx.fragment.app.F$c$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public /* synthetic */ class C8089b {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f15579a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f15579a = iArr;
                }
            }

            /* JADX INFO: renamed from: i */
            public static final b m17043i(int i8) {
                return f15573n.m17046b(i8);
            }

            /* JADX INFO: renamed from: f */
            public final void m17044f(View view) {
                AbstractC6232n.m31003e(view, "view");
                int i8 = C8089b.f15579a[ordinal()];
                if (i8 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (AbstractC3602q.m17317H0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i8 == 2) {
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i8 == 3) {
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i8 != 4) {
                    return;
                }
                if (AbstractC3602q.m17317H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        /* JADX INFO: renamed from: androidx.fragment.app.F$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public /* synthetic */ class C8090c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15580a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f15580a = iArr;
            }
        }

        public c(b bVar, a aVar, ComponentCallbacksC3594i componentCallbacksC3594i, C1497e c1497e) {
            AbstractC6232n.m31003e(bVar, "finalState");
            AbstractC6232n.m31003e(aVar, "lifecycleImpact");
            AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
            AbstractC6232n.m31003e(c1497e, "cancellationSignal");
            this.f15562a = bVar;
            this.f15563b = aVar;
            this.f15564c = componentCallbacksC3594i;
            this.f15565d = new ArrayList();
            this.f15566e = new LinkedHashSet();
            c1497e.m6979b(new C1497e.a() { // from class: j0.s
                @Override // p099L.C1497e.a
                public final void onCancel() {
                    AbstractC3582F.c.m17030b(this.f28355a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final void m17030b(c cVar) {
            AbstractC6232n.m31003e(cVar, "this$0");
            cVar.m17032d();
        }

        /* JADX INFO: renamed from: c */
        public final void m17031c(Runnable runnable) {
            AbstractC6232n.m31003e(runnable, "listener");
            this.f15565d.add(runnable);
        }

        /* JADX INFO: renamed from: d */
        public final void m17032d() {
            if (this.f15567f) {
                return;
            }
            this.f15567f = true;
            if (this.f15566e.isEmpty()) {
                mo17027e();
                return;
            }
            Iterator it = AbstractC2370p.m11092n0(this.f15566e).iterator();
            while (it.hasNext()) {
                ((C1497e) it.next()).m6978a();
            }
        }

        /* JADX INFO: renamed from: e */
        public void mo17027e() {
            if (this.f15568g) {
                return;
            }
            if (AbstractC3602q.m17317H0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f15568g = true;
            Iterator it = this.f15565d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m17033f(C1497e c1497e) {
            AbstractC6232n.m31003e(c1497e, "signal");
            if (this.f15566e.remove(c1497e) && this.f15566e.isEmpty()) {
                mo17027e();
            }
        }

        /* JADX INFO: renamed from: g */
        public final b m17034g() {
            return this.f15562a;
        }

        /* JADX INFO: renamed from: h */
        public final ComponentCallbacksC3594i m17035h() {
            return this.f15564c;
        }

        /* JADX INFO: renamed from: i */
        public final a m17036i() {
            return this.f15563b;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m17037j() {
            return this.f15567f;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m17038k() {
            return this.f15568g;
        }

        /* JADX INFO: renamed from: l */
        public final void m17039l(C1497e c1497e) {
            AbstractC6232n.m31003e(c1497e, "signal");
            mo17028n();
            this.f15566e.add(c1497e);
        }

        /* JADX INFO: renamed from: m */
        public final void m17040m(b bVar, a aVar) {
            AbstractC6232n.m31003e(bVar, "finalState");
            AbstractC6232n.m31003e(aVar, "lifecycleImpact");
            int i8 = C8090c.f15580a[aVar.ordinal()];
            if (i8 == 1) {
                if (this.f15562a == b.REMOVED) {
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f15564c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f15563b + " to ADDING.");
                    }
                    this.f15562a = b.VISIBLE;
                    this.f15563b = a.ADDING;
                    return;
                }
                return;
            }
            if (i8 == 2) {
                if (AbstractC3602q.m17317H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f15564c + " mFinalState = " + this.f15562a + " -> REMOVED. mLifecycleImpact  = " + this.f15563b + " to REMOVING.");
                }
                this.f15562a = b.REMOVED;
                this.f15563b = a.REMOVING;
                return;
            }
            if (i8 == 3 && this.f15562a != b.REMOVED) {
                if (AbstractC3602q.m17317H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f15564c + " mFinalState = " + this.f15562a + " -> " + bVar + '.');
                }
                this.f15562a = bVar;
            }
        }

        /* JADX INFO: renamed from: n */
        public abstract void mo17028n();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f15562a + " lifecycleImpact = " + this.f15563b + " fragment = " + this.f15564c + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.F$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15581a;

        static {
            int[] iArr = new int[c.a.values().length];
            try {
                iArr[c.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f15581a = iArr;
        }
    }

    public AbstractC3582F(ViewGroup viewGroup) {
        AbstractC6232n.m31003e(viewGroup, "container");
        this.f15556a = viewGroup;
        this.f15557b = new ArrayList();
        this.f15558c = new ArrayList();
    }

    /* JADX INFO: renamed from: c */
    private final void m17005c(c.b bVar, c.a aVar, C3607v c3607v) {
        synchronized (this.f15557b) {
            C1497e c1497e = new C1497e();
            ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
            AbstractC6232n.m31002d(componentCallbacksC3594iM17480k, "fragmentStateManager.fragment");
            c cVarM17008l = m17008l(componentCallbacksC3594iM17480k);
            if (cVarM17008l != null) {
                cVarM17008l.m17040m(bVar, aVar);
                return;
            }
            final b bVar2 = new b(bVar, aVar, c3607v, c1497e);
            this.f15557b.add(bVar2);
            bVar2.m17031c(new Runnable() { // from class: androidx.fragment.app.D
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC3582F.m17006d(this.f15551n, bVar2);
                }
            });
            bVar2.m17031c(new Runnable() { // from class: androidx.fragment.app.E
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC3582F.m17007e(this.f15553n, bVar2);
                }
            });
            C2267A c2267a = C2267A.f9604a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m17006d(AbstractC3582F abstractC3582F, b bVar) {
        AbstractC6232n.m31003e(abstractC3582F, "this$0");
        AbstractC6232n.m31003e(bVar, "$operation");
        if (abstractC3582F.f15557b.contains(bVar)) {
            c.b bVarM17034g = bVar.m17034g();
            View view = bVar.m17035h().f15678V;
            AbstractC6232n.m31002d(view, "operation.fragment.mView");
            bVarM17034g.m17044f(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m17007e(AbstractC3582F abstractC3582F, b bVar) {
        AbstractC6232n.m31003e(abstractC3582F, "this$0");
        AbstractC6232n.m31003e(bVar, "$operation");
        abstractC3582F.f15557b.remove(bVar);
        abstractC3582F.f15558c.remove(bVar);
    }

    /* JADX INFO: renamed from: l */
    private final c m17008l(ComponentCallbacksC3594i componentCallbacksC3594i) {
        Object next;
        Iterator it = this.f15557b.iterator();
        while (it.hasNext()) {
            next = it.next();
            c cVar = (c) next;
            if (AbstractC6232n.m30999a(cVar.m17035h(), componentCallbacksC3594i) && !cVar.m17037j()) {
                return (c) next;
            }
        }
        next = null;
        return (c) next;
    }

    /* JADX INFO: renamed from: m */
    private final c m17009m(ComponentCallbacksC3594i componentCallbacksC3594i) {
        Object next;
        Iterator it = this.f15558c.iterator();
        while (it.hasNext()) {
            next = it.next();
            c cVar = (c) next;
            if (AbstractC6232n.m30999a(cVar.m17035h(), componentCallbacksC3594i) && !cVar.m17037j()) {
                return (c) next;
            }
        }
        next = null;
        return (c) next;
    }

    /* JADX INFO: renamed from: r */
    public static final AbstractC3582F m17010r(ViewGroup viewGroup, AbstractC3602q abstractC3602q) {
        return f15555f.m17025a(viewGroup, abstractC3602q);
    }

    /* JADX INFO: renamed from: s */
    public static final AbstractC3582F m17011s(ViewGroup viewGroup, InterfaceC3584G interfaceC3584G) {
        return f15555f.m17026b(viewGroup, interfaceC3584G);
    }

    /* JADX INFO: renamed from: u */
    private final void m17012u() {
        for (c cVar : this.f15557b) {
            if (cVar.m17036i() == c.a.ADDING) {
                View viewM17152E1 = cVar.m17035h().m17152E1();
                AbstractC6232n.m31002d(viewM17152E1, "fragment.requireView()");
                cVar.m17040m(c.b.f15573n.m17046b(viewM17152E1.getVisibility()), c.a.NONE);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m17013f(c.b bVar, C3607v c3607v) {
        AbstractC6232n.m31003e(bVar, "finalState");
        AbstractC6232n.m31003e(c3607v, "fragmentStateManager");
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + c3607v.m17480k());
        }
        m17005c(bVar, c.a.ADDING, c3607v);
    }

    /* JADX INFO: renamed from: g */
    public final void m17014g(C3607v c3607v) {
        AbstractC6232n.m31003e(c3607v, "fragmentStateManager");
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + c3607v.m17480k());
        }
        m17005c(c.b.GONE, c.a.NONE, c3607v);
    }

    /* JADX INFO: renamed from: h */
    public final void m17015h(C3607v c3607v) {
        AbstractC6232n.m31003e(c3607v, "fragmentStateManager");
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + c3607v.m17480k());
        }
        m17005c(c.b.REMOVED, c.a.REMOVING, c3607v);
    }

    /* JADX INFO: renamed from: i */
    public final void m17016i(C3607v c3607v) {
        AbstractC6232n.m31003e(c3607v, "fragmentStateManager");
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + c3607v.m17480k());
        }
        m17005c(c.b.VISIBLE, c.a.NONE, c3607v);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo17017j(List list, boolean z8);

    /* JADX INFO: renamed from: k */
    public final void m17018k() {
        if (this.f15560e) {
            return;
        }
        if (!AbstractC1883a0.m8968K(this.f15556a)) {
            m17019n();
            this.f15559d = false;
            return;
        }
        synchronized (this.f15557b) {
            try {
                if (!this.f15557b.isEmpty()) {
                    List<c> listM0 = AbstractC2370p.m11091m0(this.f15558c);
                    this.f15558c.clear();
                    for (c cVar : listM0) {
                        if (AbstractC3602q.m17317H0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + cVar);
                        }
                        cVar.m17032d();
                        if (!cVar.m17038k()) {
                            this.f15558c.add(cVar);
                        }
                    }
                    m17012u();
                    List listM1 = AbstractC2370p.m11091m0(this.f15557b);
                    this.f15557b.clear();
                    this.f15558c.addAll(listM1);
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    Iterator it = listM1.iterator();
                    while (it.hasNext()) {
                        ((c) it.next()).mo17028n();
                    }
                    mo17017j(listM1, this.f15559d);
                    this.f15559d = false;
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m17019n() {
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zM8968K = AbstractC1883a0.m8968K(this.f15556a);
        synchronized (this.f15557b) {
            try {
                m17012u();
                Iterator it = this.f15557b.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).mo17028n();
                }
                for (c cVar : AbstractC2370p.m11091m0(this.f15558c)) {
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zM8968K ? "" : "Container " + this.f15556a + " is not attached to window. ") + "Cancelling running operation " + cVar);
                    }
                    cVar.m17032d();
                }
                for (c cVar2 : AbstractC2370p.m11091m0(this.f15557b)) {
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zM8968K ? "" : "Container " + this.f15556a + " is not attached to window. ") + "Cancelling pending operation " + cVar2);
                    }
                    cVar2.m17032d();
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m17020o() {
        if (this.f15560e) {
            if (AbstractC3602q.m17317H0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f15560e = false;
            m17018k();
        }
    }

    /* JADX INFO: renamed from: p */
    public final c.a m17021p(C3607v c3607v) {
        AbstractC6232n.m31003e(c3607v, "fragmentStateManager");
        ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
        AbstractC6232n.m31002d(componentCallbacksC3594iM17480k, "fragmentStateManager.fragment");
        c cVarM17008l = m17008l(componentCallbacksC3594iM17480k);
        c.a aVarM17036i = cVarM17008l != null ? cVarM17008l.m17036i() : null;
        c cVarM17009m = m17009m(componentCallbacksC3594iM17480k);
        c.a aVarM17036i2 = cVarM17009m != null ? cVarM17009m.m17036i() : null;
        int i8 = aVarM17036i == null ? -1 : d.f15581a[aVarM17036i.ordinal()];
        return (i8 == -1 || i8 == 1) ? aVarM17036i2 : aVarM17036i;
    }

    /* JADX INFO: renamed from: q */
    public final ViewGroup m17022q() {
        return this.f15556a;
    }

    /* JADX INFO: renamed from: t */
    public final void m17023t() {
        Object objPrevious;
        synchronized (this.f15557b) {
            try {
                m17012u();
                List list = this.f15557b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    c cVar = (c) objPrevious;
                    c.b.a aVar = c.b.f15573n;
                    View view = cVar.m17035h().f15678V;
                    AbstractC6232n.m31002d(view, "operation.fragment.mView");
                    c.b bVarM17045a = aVar.m17045a(view);
                    c.b bVarM17034g = cVar.m17034g();
                    c.b bVar = c.b.VISIBLE;
                    if (bVarM17034g == bVar && bVarM17045a != bVar) {
                        break;
                    }
                }
                c cVar2 = (c) objPrevious;
                ComponentCallbacksC3594i componentCallbacksC3594iM17035h = cVar2 != null ? cVar2.m17035h() : null;
                this.f15560e = componentCallbacksC3594iM17035h != null ? componentCallbacksC3594iM17035h.m17224n0() : false;
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m17024v(boolean z8) {
        this.f15559d = z8;
    }
}
