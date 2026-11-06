package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;
import p135P.AbstractC1883a0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4112e extends AbstractC4124q {

    /* JADX INFO: renamed from: s */
    private static TimeInterpolator f19099s;

    /* JADX INFO: renamed from: h */
    private ArrayList f19100h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private ArrayList f19101i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private ArrayList f19102j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private ArrayList f19103k = new ArrayList();

    /* JADX INFO: renamed from: l */
    ArrayList f19104l = new ArrayList();

    /* JADX INFO: renamed from: m */
    ArrayList f19105m = new ArrayList();

    /* JADX INFO: renamed from: n */
    ArrayList f19106n = new ArrayList();

    /* JADX INFO: renamed from: o */
    ArrayList f19107o = new ArrayList();

    /* JADX INFO: renamed from: p */
    ArrayList f19108p = new ArrayList();

    /* JADX INFO: renamed from: q */
    ArrayList f19109q = new ArrayList();

    /* JADX INFO: renamed from: r */
    ArrayList f19110r = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ArrayList f19111n;

        a(ArrayList arrayList) {
            this.f19111n = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f19111n;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                j jVar = (j) obj;
                C4112e.this.m21473T(jVar.f19145a, jVar.f19146b, jVar.f19147c, jVar.f19148d, jVar.f19149e);
            }
            this.f19111n.clear();
            C4112e.this.f19105m.remove(this.f19111n);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ArrayList f19113n;

        b(ArrayList arrayList) {
            this.f19113n = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f19113n;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                C4112e.this.m21472S((i) obj);
            }
            this.f19113n.clear();
            C4112e.this.f19106n.remove(this.f19113n);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ArrayList f19115n;

        c(ArrayList arrayList) {
            this.f19115n = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f19115n;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                C4112e.this.m21471R((RecyclerView.AbstractC4075F) obj);
            }
            this.f19115n.clear();
            C4112e.this.f19104l.remove(this.f19115n);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC4075F f19117a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f19118b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f19119c;

        d(RecyclerView.AbstractC4075F abstractC4075F, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f19117a = abstractC4075F;
            this.f19118b = viewPropertyAnimator;
            this.f19119c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19118b.setListener(null);
            this.f19119c.setAlpha(1.0f);
            C4112e.this.m21599G(this.f19117a);
            C4112e.this.f19109q.remove(this.f19117a);
            C4112e.this.m21475W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4112e.this.m21600H(this.f19117a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC4075F f19121a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f19122b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ViewPropertyAnimator f19123c;

        e(RecyclerView.AbstractC4075F abstractC4075F, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f19121a = abstractC4075F;
            this.f19122b = view;
            this.f19123c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f19122b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19123c.setListener(null);
            C4112e.this.m21593A(this.f19121a);
            C4112e.this.f19107o.remove(this.f19121a);
            C4112e.this.m21475W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4112e.this.m21594B(this.f19121a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RecyclerView.AbstractC4075F f19125a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f19126b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f19127c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f19128d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ViewPropertyAnimator f19129e;

        f(RecyclerView.AbstractC4075F abstractC4075F, int i8, View view, int i9, ViewPropertyAnimator viewPropertyAnimator) {
            this.f19125a = abstractC4075F;
            this.f19126b = i8;
            this.f19127c = view;
            this.f19128d = i9;
            this.f19129e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f19126b != 0) {
                this.f19127c.setTranslationX(0.0f);
            }
            if (this.f19128d != 0) {
                this.f19127c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19129e.setListener(null);
            C4112e.this.m21597E(this.f19125a);
            C4112e.this.f19108p.remove(this.f19125a);
            C4112e.this.m21475W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4112e.this.m21598F(this.f19125a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ i f19131a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f19132b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f19133c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f19131a = iVar;
            this.f19132b = viewPropertyAnimator;
            this.f19133c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19132b.setListener(null);
            this.f19133c.setAlpha(1.0f);
            this.f19133c.setTranslationX(0.0f);
            this.f19133c.setTranslationY(0.0f);
            C4112e.this.m21595C(this.f19131a.f19139a, true);
            C4112e.this.f19110r.remove(this.f19131a.f19139a);
            C4112e.this.m21475W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4112e.this.m21596D(this.f19131a.f19139a, true);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ i f19135a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewPropertyAnimator f19136b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f19137c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f19135a = iVar;
            this.f19136b = viewPropertyAnimator;
            this.f19137c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19136b.setListener(null);
            this.f19137c.setAlpha(1.0f);
            this.f19137c.setTranslationX(0.0f);
            this.f19137c.setTranslationY(0.0f);
            C4112e.this.m21595C(this.f19135a.f19140b, false);
            C4112e.this.f19110r.remove(this.f19135a.f19140b);
            C4112e.this.m21475W();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4112e.this.m21596D(this.f19135a.f19140b, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class j {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC4075F f19145a;

        /* JADX INFO: renamed from: b */
        public int f19146b;

        /* JADX INFO: renamed from: c */
        public int f19147c;

        /* JADX INFO: renamed from: d */
        public int f19148d;

        /* JADX INFO: renamed from: e */
        public int f19149e;

        j(RecyclerView.AbstractC4075F abstractC4075F, int i8, int i9, int i10, int i11) {
            this.f19145a = abstractC4075F;
            this.f19146b = i8;
            this.f19147c = i9;
            this.f19148d = i10;
            this.f19149e = i11;
        }
    }

    /* JADX INFO: renamed from: U */
    private void m21466U(RecyclerView.AbstractC4075F abstractC4075F) {
        View view = abstractC4075F.f18936n;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f19109q.add(abstractC4075F);
        viewPropertyAnimatorAnimate.setDuration(m21119o()).alpha(0.0f).setListener(new d(abstractC4075F, viewPropertyAnimatorAnimate, view)).start();
    }

    /* JADX INFO: renamed from: X */
    private void m21467X(List list, RecyclerView.AbstractC4075F abstractC4075F) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (m21469Z(iVar, abstractC4075F) && iVar.f19139a == null && iVar.f19140b == null) {
                list.remove(iVar);
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m21468Y(i iVar) {
        RecyclerView.AbstractC4075F abstractC4075F = iVar.f19139a;
        if (abstractC4075F != null) {
            m21469Z(iVar, abstractC4075F);
        }
        RecyclerView.AbstractC4075F abstractC4075F2 = iVar.f19140b;
        if (abstractC4075F2 != null) {
            m21469Z(iVar, abstractC4075F2);
        }
    }

    /* JADX INFO: renamed from: Z */
    private boolean m21469Z(i iVar, RecyclerView.AbstractC4075F abstractC4075F) {
        boolean z8 = false;
        if (iVar.f19140b == abstractC4075F) {
            iVar.f19140b = null;
        } else {
            if (iVar.f19139a != abstractC4075F) {
                return false;
            }
            iVar.f19139a = null;
            z8 = true;
        }
        abstractC4075F.f18936n.setAlpha(1.0f);
        abstractC4075F.f18936n.setTranslationX(0.0f);
        abstractC4075F.f18936n.setTranslationY(0.0f);
        m21595C(abstractC4075F, z8);
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    private void m21470a0(RecyclerView.AbstractC4075F abstractC4075F) {
        if (f19099s == null) {
            f19099s = new ValueAnimator().getInterpolator();
        }
        abstractC4075F.f18936n.animate().setInterpolator(f19099s);
        mo21114j(abstractC4075F);
    }

    /* JADX INFO: renamed from: R */
    void m21471R(RecyclerView.AbstractC4075F abstractC4075F) {
        View view = abstractC4075F.f18936n;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f19107o.add(abstractC4075F);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m21116l()).setListener(new e(abstractC4075F, view, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: S */
    void m21472S(i iVar) {
        RecyclerView.AbstractC4075F abstractC4075F = iVar.f19139a;
        View view = abstractC4075F == null ? null : abstractC4075F.f18936n;
        RecyclerView.AbstractC4075F abstractC4075F2 = iVar.f19140b;
        View view2 = abstractC4075F2 != null ? abstractC4075F2.f18936n : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m21117m());
            this.f19110r.add(iVar.f19139a);
            duration.translationX(iVar.f19143e - iVar.f19141c);
            duration.translationY(iVar.f19144f - iVar.f19142d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f19110r.add(iVar.f19140b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m21117m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    /* JADX INFO: renamed from: T */
    void m21473T(RecyclerView.AbstractC4075F abstractC4075F, int i8, int i9, int i10, int i11) {
        View view = abstractC4075F.f18936n;
        int i12 = i10 - i8;
        int i13 = i11 - i9;
        if (i12 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i13 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f19108p.add(abstractC4075F);
        viewPropertyAnimatorAnimate.setDuration(m21118n()).setListener(new f(abstractC4075F, i12, view, i13, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: V */
    void m21474V(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.AbstractC4075F) list.get(size)).f18936n.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: W */
    void m21475W() {
        if (mo21120p()) {
            return;
        }
        m21113i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: g */
    public boolean mo21111g(RecyclerView.AbstractC4075F abstractC4075F, List list) {
        return !list.isEmpty() || super.mo21111g(abstractC4075F, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: j */
    public void mo21114j(RecyclerView.AbstractC4075F abstractC4075F) {
        View view = abstractC4075F.f18936n;
        view.animate().cancel();
        int size = this.f19102j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f19102j.get(size)).f19145a == abstractC4075F) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m21597E(abstractC4075F);
                this.f19102j.remove(size);
            }
        }
        m21467X(this.f19103k, abstractC4075F);
        if (this.f19100h.remove(abstractC4075F)) {
            view.setAlpha(1.0f);
            m21599G(abstractC4075F);
        }
        if (this.f19101i.remove(abstractC4075F)) {
            view.setAlpha(1.0f);
            m21593A(abstractC4075F);
        }
        for (int size2 = this.f19106n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f19106n.get(size2);
            m21467X(arrayList, abstractC4075F);
            if (arrayList.isEmpty()) {
                this.f19106n.remove(size2);
            }
        }
        for (int size3 = this.f19105m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f19105m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList2.get(size4)).f19145a == abstractC4075F) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m21597E(abstractC4075F);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f19105m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f19104l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f19104l.get(size5);
            if (arrayList3.remove(abstractC4075F)) {
                view.setAlpha(1.0f);
                m21593A(abstractC4075F);
                if (arrayList3.isEmpty()) {
                    this.f19104l.remove(size5);
                }
            }
        }
        this.f19109q.remove(abstractC4075F);
        this.f19107o.remove(abstractC4075F);
        this.f19110r.remove(abstractC4075F);
        this.f19108p.remove(abstractC4075F);
        m21475W();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: k */
    public void mo21115k() {
        int size = this.f19102j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f19102j.get(size);
            View view = jVar.f19145a.f18936n;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m21597E(jVar.f19145a);
            this.f19102j.remove(size);
        }
        for (int size2 = this.f19100h.size() - 1; size2 >= 0; size2--) {
            m21599G((RecyclerView.AbstractC4075F) this.f19100h.get(size2));
            this.f19100h.remove(size2);
        }
        int size3 = this.f19101i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC4075F abstractC4075F = (RecyclerView.AbstractC4075F) this.f19101i.get(size3);
            abstractC4075F.f18936n.setAlpha(1.0f);
            m21593A(abstractC4075F);
            this.f19101i.remove(size3);
        }
        for (int size4 = this.f19103k.size() - 1; size4 >= 0; size4--) {
            m21468Y((i) this.f19103k.get(size4));
        }
        this.f19103k.clear();
        if (mo21120p()) {
            for (int size5 = this.f19105m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f19105m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f19145a.f18936n;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m21597E(jVar2.f19145a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f19105m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f19104l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f19104l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC4075F abstractC4075F2 = (RecyclerView.AbstractC4075F) arrayList2.get(size8);
                    abstractC4075F2.f18936n.setAlpha(1.0f);
                    m21593A(abstractC4075F2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f19104l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f19106n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f19106n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m21468Y((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f19106n.remove(arrayList3);
                    }
                }
            }
            m21474V(this.f19109q);
            m21474V(this.f19108p);
            m21474V(this.f19107o);
            m21474V(this.f19110r);
            m21113i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: p */
    public boolean mo21120p() {
        return (this.f19101i.isEmpty() && this.f19103k.isEmpty() && this.f19102j.isEmpty() && this.f19100h.isEmpty() && this.f19108p.isEmpty() && this.f19109q.isEmpty() && this.f19107o.isEmpty() && this.f19110r.isEmpty() && this.f19105m.isEmpty() && this.f19104l.isEmpty() && this.f19106n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n
    /* JADX INFO: renamed from: u */
    public void mo21125u() {
        boolean zIsEmpty = this.f19100h.isEmpty();
        boolean zIsEmpty2 = this.f19102j.isEmpty();
        boolean zIsEmpty3 = this.f19103k.isEmpty();
        boolean zIsEmpty4 = this.f19101i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList arrayList = this.f19100h;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            m21466U((RecyclerView.AbstractC4075F) obj);
        }
        this.f19100h.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f19102j);
            this.f19105m.add(arrayList2);
            this.f19102j.clear();
            a aVar = new a(arrayList2);
            if (zIsEmpty) {
                aVar.run();
            } else {
                AbstractC1883a0.m8980W(((j) arrayList2.get(0)).f19145a.f18936n, aVar, m21119o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(this.f19103k);
            this.f19106n.add(arrayList3);
            this.f19103k.clear();
            b bVar = new b(arrayList3);
            if (zIsEmpty) {
                bVar.run();
            } else {
                AbstractC1883a0.m8980W(((i) arrayList3.get(0)).f19139a.f18936n, bVar, m21119o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(this.f19101i);
        this.f19104l.add(arrayList4);
        this.f19101i.clear();
        c cVar = new c(arrayList4);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            AbstractC1883a0.m8980W(((RecyclerView.AbstractC4075F) arrayList4.get(0)).f18936n, cVar, (!zIsEmpty ? m21119o() : 0L) + Math.max(!zIsEmpty2 ? m21118n() : 0L, zIsEmpty3 ? 0L : m21117m()));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC4124q
    /* JADX INFO: renamed from: w */
    public boolean mo21476w(RecyclerView.AbstractC4075F abstractC4075F) {
        m21470a0(abstractC4075F);
        abstractC4075F.f18936n.setAlpha(0.0f);
        this.f19101i.add(abstractC4075F);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC4124q
    /* JADX INFO: renamed from: x */
    public boolean mo21477x(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4075F abstractC4075F2, int i8, int i9, int i10, int i11) {
        if (abstractC4075F == abstractC4075F2) {
            return mo21478y(abstractC4075F, i8, i9, i10, i11);
        }
        float translationX = abstractC4075F.f18936n.getTranslationX();
        float translationY = abstractC4075F.f18936n.getTranslationY();
        float alpha = abstractC4075F.f18936n.getAlpha();
        m21470a0(abstractC4075F);
        int i12 = (int) ((i10 - i8) - translationX);
        int i13 = (int) ((i11 - i9) - translationY);
        abstractC4075F.f18936n.setTranslationX(translationX);
        abstractC4075F.f18936n.setTranslationY(translationY);
        abstractC4075F.f18936n.setAlpha(alpha);
        if (abstractC4075F2 != null) {
            m21470a0(abstractC4075F2);
            abstractC4075F2.f18936n.setTranslationX(-i12);
            abstractC4075F2.f18936n.setTranslationY(-i13);
            abstractC4075F2.f18936n.setAlpha(0.0f);
        }
        this.f19103k.add(new i(abstractC4075F, abstractC4075F2, i8, i9, i10, i11));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC4124q
    /* JADX INFO: renamed from: y */
    public boolean mo21478y(RecyclerView.AbstractC4075F abstractC4075F, int i8, int i9, int i10, int i11) {
        View view = abstractC4075F.f18936n;
        int translationX = i8 + ((int) view.getTranslationX());
        int translationY = i9 + ((int) abstractC4075F.f18936n.getTranslationY());
        m21470a0(abstractC4075F);
        int i12 = i10 - translationX;
        int i13 = i11 - translationY;
        if (i12 == 0 && i13 == 0) {
            m21597E(abstractC4075F);
            return false;
        }
        if (i12 != 0) {
            view.setTranslationX(-i12);
        }
        if (i13 != 0) {
            view.setTranslationY(-i13);
        }
        this.f19102j.add(new j(abstractC4075F, translationX, translationY, i10, i11));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC4124q
    /* JADX INFO: renamed from: z */
    public boolean mo21479z(RecyclerView.AbstractC4075F abstractC4075F) {
        m21470a0(abstractC4075F);
        this.f19100h.add(abstractC4075F);
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class i {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC4075F f19139a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC4075F f19140b;

        /* JADX INFO: renamed from: c */
        public int f19141c;

        /* JADX INFO: renamed from: d */
        public int f19142d;

        /* JADX INFO: renamed from: e */
        public int f19143e;

        /* JADX INFO: renamed from: f */
        public int f19144f;

        private i(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4075F abstractC4075F2) {
            this.f19139a = abstractC4075F;
            this.f19140b = abstractC4075F2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f19139a + ", newHolder=" + this.f19140b + ", fromX=" + this.f19141c + ", fromY=" + this.f19142d + ", toX=" + this.f19143e + ", toY=" + this.f19144f + '}';
        }

        i(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4075F abstractC4075F2, int i8, int i9, int i10, int i11) {
            this(abstractC4075F, abstractC4075F2);
            this.f19141c = i8;
            this.f19142d = i9;
            this.f19143e = i10;
            this.f19144f = i11;
        }
    }
}
