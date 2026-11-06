package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import p099L.C1497e;

/* JADX INFO: renamed from: androidx.fragment.app.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3611z extends AbstractC3577A {

    /* JADX INFO: renamed from: androidx.fragment.app.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Rect f15906a;

        a(Rect rect) {
            this.f15906a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f15906a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Rect f15920a;

        e(Rect rect) {
            this.f15920a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f15920a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f15920a;
        }
    }

    C3611z() {
    }

    /* JADX INFO: renamed from: v */
    private static boolean m17531v(Transition transition) {
        return (AbstractC3577A.m16977i(transition.getTargetIds()) && AbstractC3577A.m16977i(transition.getTargetNames()) && AbstractC3577A.m16977i(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: a */
    public void mo16978a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: b */
    public void mo16979b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i8 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i8 < transitionCount) {
                mo16979b(transitionSet.getTransitionAt(i8), arrayList);
                i8++;
            }
            return;
        }
        if (m17531v(transition) || !AbstractC3577A.m16977i(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i8 < size) {
            transition.addTarget((View) arrayList.get(i8));
            i8++;
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: c */
    public void mo16980c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: e */
    public boolean mo16981e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: f */
    public Object mo16982f(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: j */
    public Object mo16984j(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: k */
    public Object mo16985k(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: m */
    public void mo16987m(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: n */
    public void mo16988n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: o */
    public void mo16989o(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: p */
    public void mo16990p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m16983h(view, rect);
            ((Transition) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: q */
    public void mo16991q(ComponentCallbacksC3594i componentCallbacksC3594i, Object obj, C1497e c1497e, Runnable runnable) {
        ((Transition) obj).addListener(new d(runnable));
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: s */
    public void mo16993s(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC3577A.m16975d(targets, (View) arrayList.get(i8));
        }
        targets.add(view);
        arrayList.add(view);
        mo16979b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: t */
    public void mo16994t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m17532w(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: u */
    public Object mo16995u(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* JADX INFO: renamed from: w */
    public void m17532w(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i8 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i8 < transitionCount) {
                m17532w(transitionSet.getTransitionAt(i8), arrayList, arrayList2);
                i8++;
            }
            return;
        }
        if (m17531v(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i8 < size) {
            transition.addTarget((View) arrayList2.get(i8));
            i8++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget((View) arrayList.get(size2));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f15908a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f15909b;

        b(View view, ArrayList arrayList) {
            this.f15908a = view;
            this.f15909b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f15908a.setVisibility(8);
            int size = this.f15909b.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((View) this.f15909b.get(i8)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f15911a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f15912b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f15913c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ArrayList f15914d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Object f15915e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ArrayList f15916f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f15911a = obj;
            this.f15912b = arrayList;
            this.f15913c = obj2;
            this.f15914d = arrayList2;
            this.f15915e = obj3;
            this.f15916f = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f15911a;
            if (obj != null) {
                C3611z.this.m17532w(obj, this.f15912b, null);
            }
            Object obj2 = this.f15913c;
            if (obj2 != null) {
                C3611z.this.m17532w(obj2, this.f15914d, null);
            }
            Object obj3 = this.f15915e;
            if (obj3 != null) {
                C3611z.this.m17532w(obj3, this.f15916f, null);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f15918a;

        d(Runnable runnable) {
            this.f15918a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f15918a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }
}
