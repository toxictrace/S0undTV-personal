package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC3577A;
import androidx.fragment.app.ComponentCallbacksC3594i;
import java.util.ArrayList;
import java.util.List;
import p099L.C1497e;

/* JADX INFO: renamed from: androidx.transition.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4154e extends AbstractC3577A {

    /* JADX INFO: renamed from: androidx.transition.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC4160k.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Rect f19409a;

        a(Rect rect) {
            this.f19409a = rect;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC4168s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f19414a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f19415b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f19416c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ArrayList f19417d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Object f19418e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ArrayList f19419f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f19414a = obj;
            this.f19415b = arrayList;
            this.f19416c = obj2;
            this.f19417d = arrayList2;
            this.f19418e = obj3;
            this.f19419f = arrayList3;
        }

        @Override // androidx.transition.AbstractC4168s, androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: a */
        public void mo21760a(AbstractC4160k abstractC4160k) {
            Object obj = this.f19414a;
            if (obj != null) {
                C4154e.this.m21787x(obj, this.f19415b, null);
            }
            Object obj2 = this.f19416c;
            if (obj2 != null) {
                C4154e.this.m21787x(obj2, this.f19417d, null);
            }
            Object obj3 = this.f19418e;
            if (obj3 != null) {
                C4154e.this.m21787x(obj3, this.f19419f, null);
            }
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
            abstractC4160k.mo21820X(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AbstractC4160k.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Rect f19423a;

        e(Rect rect) {
            this.f19423a = rect;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m21785v(Runnable runnable, AbstractC4160k abstractC4160k, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            abstractC4160k.cancel();
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: w */
    private static boolean m21786w(AbstractC4160k abstractC4160k) {
        return (AbstractC3577A.m16977i(abstractC4160k.m21811F()) && AbstractC3577A.m16977i(abstractC4160k.m21812G()) && AbstractC3577A.m16977i(abstractC4160k.m21813H())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: a */
    public void mo16978a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC4160k) obj).mo21824b(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: b */
    public void mo16979b(Object obj, ArrayList arrayList) {
        AbstractC4160k abstractC4160k = (AbstractC4160k) obj;
        if (abstractC4160k == null) {
            return;
        }
        int i8 = 0;
        if (abstractC4160k instanceof C4171v) {
            C4171v c4171v = (C4171v) abstractC4160k;
            int iM21863p0 = c4171v.m21863p0();
            while (i8 < iM21863p0) {
                mo16979b(c4171v.m21862o0(i8), arrayList);
                i8++;
            }
            return;
        }
        if (m21786w(abstractC4160k) || !AbstractC3577A.m16977i(abstractC4160k.m21814I())) {
            return;
        }
        int size = arrayList.size();
        while (i8 < size) {
            abstractC4160k.mo21824b((View) arrayList.get(i8));
            i8++;
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: c */
    public void mo16980c(ViewGroup viewGroup, Object obj) {
        AbstractC4169t.m21852a(viewGroup, (AbstractC4160k) obj);
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: e */
    public boolean mo16981e(Object obj) {
        return obj instanceof AbstractC4160k;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: f */
    public Object mo16982f(Object obj) {
        if (obj != null) {
            return ((AbstractC4160k) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: j */
    public Object mo16984j(Object obj, Object obj2, Object obj3) {
        AbstractC4160k abstractC4160kM21868u0 = (AbstractC4160k) obj;
        AbstractC4160k abstractC4160k = (AbstractC4160k) obj2;
        AbstractC4160k abstractC4160k2 = (AbstractC4160k) obj3;
        if (abstractC4160kM21868u0 != null && abstractC4160k != null) {
            abstractC4160kM21868u0 = new C4171v().m21861m0(abstractC4160kM21868u0).m21861m0(abstractC4160k).m21868u0(1);
        } else if (abstractC4160kM21868u0 == null) {
            abstractC4160kM21868u0 = abstractC4160k != null ? abstractC4160k : null;
        }
        if (abstractC4160k2 == null) {
            return abstractC4160kM21868u0;
        }
        C4171v c4171v = new C4171v();
        if (abstractC4160kM21868u0 != null) {
            c4171v.m21861m0(abstractC4160kM21868u0);
        }
        c4171v.m21861m0(abstractC4160k2);
        return c4171v;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: k */
    public Object mo16985k(Object obj, Object obj2, Object obj3) {
        C4171v c4171v = new C4171v();
        if (obj != null) {
            c4171v.m21861m0((AbstractC4160k) obj);
        }
        if (obj2 != null) {
            c4171v.m21861m0((AbstractC4160k) obj2);
        }
        if (obj3 != null) {
            c4171v.m21861m0((AbstractC4160k) obj3);
        }
        return c4171v;
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: m */
    public void mo16987m(Object obj, View view, ArrayList arrayList) {
        ((AbstractC4160k) obj).mo21823a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: n */
    public void mo16988n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((AbstractC4160k) obj).mo21823a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: o */
    public void mo16989o(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC4160k) obj).mo21827d0(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: p */
    public void mo16990p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m16983h(view, rect);
            ((AbstractC4160k) obj).mo21827d0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: q */
    public void mo16991q(ComponentCallbacksC3594i componentCallbacksC3594i, Object obj, C1497e c1497e, Runnable runnable) {
        m21788y(componentCallbacksC3594i, obj, c1497e, null, runnable);
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: s */
    public void mo16993s(Object obj, View view, ArrayList arrayList) {
        C4171v c4171v = (C4171v) obj;
        List listM21814I = c4171v.m21814I();
        listM21814I.clear();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC3577A.m16975d(listM21814I, (View) arrayList.get(i8));
        }
        listM21814I.add(view);
        arrayList.add(view);
        mo16979b(c4171v, arrayList);
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: t */
    public void mo16994t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C4171v c4171v = (C4171v) obj;
        if (c4171v != null) {
            c4171v.m21814I().clear();
            c4171v.m21814I().addAll(arrayList2);
            m21787x(c4171v, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC3577A
    /* JADX INFO: renamed from: u */
    public Object mo16995u(Object obj) {
        if (obj == null) {
            return null;
        }
        C4171v c4171v = new C4171v();
        c4171v.m21861m0((AbstractC4160k) obj);
        return c4171v;
    }

    /* JADX INFO: renamed from: x */
    public void m21787x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC4160k abstractC4160k = (AbstractC4160k) obj;
        int i8 = 0;
        if (abstractC4160k instanceof C4171v) {
            C4171v c4171v = (C4171v) abstractC4160k;
            int iM21863p0 = c4171v.m21863p0();
            while (i8 < iM21863p0) {
                m21787x(c4171v.m21862o0(i8), arrayList, arrayList2);
                i8++;
            }
            return;
        }
        if (m21786w(abstractC4160k)) {
            return;
        }
        List listM21814I = abstractC4160k.m21814I();
        if (listM21814I.size() == arrayList.size() && listM21814I.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i8 < size) {
                abstractC4160k.mo21824b((View) arrayList2.get(i8));
                i8++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC4160k.mo21821Y((View) arrayList.get(size2));
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m21788y(ComponentCallbacksC3594i componentCallbacksC3594i, Object obj, C1497e c1497e, final Runnable runnable, final Runnable runnable2) {
        final AbstractC4160k abstractC4160k = (AbstractC4160k) obj;
        c1497e.m6979b(new C1497e.a() { // from class: androidx.transition.d
            @Override // p099L.C1497e.a
            public final void onCancel() {
                C4154e.m21785v(runnable, abstractC4160k, runnable2);
            }
        });
        abstractC4160k.mo21823a(new d(runnable2));
    }

    /* JADX INFO: renamed from: androidx.transition.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements AbstractC4160k.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f19411a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f19412b;

        b(View view, ArrayList arrayList) {
            this.f19411a = view;
            this.f19412b = arrayList;
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: a */
        public void mo21760a(AbstractC4160k abstractC4160k) {
            abstractC4160k.mo21820X(this);
            abstractC4160k.mo21823a(this);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo21762c(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21847a(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
            abstractC4160k.mo21820X(this);
            this.f19411a.setVisibility(8);
            int size = this.f19412b.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((View) this.f19412b.get(i8)).setVisibility(0);
            }
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo21765f(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21848b(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: b */
        public void mo21761b(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: e */
        public void mo21764e(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: g */
        public void mo21766g(AbstractC4160k abstractC4160k) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements AbstractC4160k.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f19421a;

        d(Runnable runnable) {
            this.f19421a = runnable;
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo21762c(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21847a(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
            this.f19421a.run();
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo21765f(AbstractC4160k abstractC4160k, boolean z8) {
            AbstractC4161l.m21848b(this, abstractC4160k, z8);
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: a */
        public void mo21760a(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: b */
        public void mo21761b(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: e */
        public void mo21764e(AbstractC4160k abstractC4160k) {
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: g */
        public void mo21766g(AbstractC4160k abstractC4160k) {
        }
    }
}
