package androidx.leanback.transition;

import android.content.Context;
import android.graphics.Rect;
import android.transition.ChangeTransform;
import android.transition.Fade;
import android.transition.Scene;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: renamed from: androidx.leanback.transition.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3650d {

    /* JADX INFO: renamed from: androidx.leanback.transition.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3651e f16370a;

        a(AbstractC3651e abstractC3651e) {
            this.f16370a = abstractC3651e;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
            this.f16370a.mo17746a(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f16370a.mo17617b(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
            this.f16370a.m17938c(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
            this.f16370a.m17939d(transition);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            this.f16370a.mo17678e(transition);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.transition.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3649c f16371a;

        b(AbstractC3649c abstractC3649c) {
            this.f16371a = abstractC3649c;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f16371a.mo17908a(transition);
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m17909A(Object obj, long j8) {
        ((Transition) obj).setStartDelay(j8);
    }

    /* JADX INFO: renamed from: B */
    public static void m17910B(ViewGroup viewGroup, boolean z8) {
        viewGroup.setTransitionGroup(z8);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m17911C() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m17912a(Object obj, Object obj2) {
        ((TransitionSet) obj).addTransition((Transition) obj2);
    }

    /* JADX INFO: renamed from: b */
    public static void m17913b(Object obj, AbstractC3651e abstractC3651e) {
        if (abstractC3651e == null) {
            return;
        }
        a aVar = new a(abstractC3651e);
        abstractC3651e.f16372a = aVar;
        ((Transition) obj).addListener(aVar);
    }

    /* JADX INFO: renamed from: c */
    public static void m17914c(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    /* JADX INFO: renamed from: d */
    public static Object m17915d(boolean z8) {
        C3647a c3647a = new C3647a();
        c3647a.setReparent(z8);
        return c3647a;
    }

    /* JADX INFO: renamed from: e */
    public static Object m17916e() {
        return new ChangeTransform();
    }

    /* JADX INFO: renamed from: f */
    public static Object m17917f(int i8) {
        return new FadeAndShortSlide(i8);
    }

    /* JADX INFO: renamed from: g */
    public static Object m17918g(int i8, float f9) {
        FadeAndShortSlide fadeAndShortSlide = new FadeAndShortSlide(i8);
        fadeAndShortSlide.m17895d(f9);
        return fadeAndShortSlide;
    }

    /* JADX INFO: renamed from: h */
    public static Object m17919h(int i8) {
        return new Fade(i8);
    }

    /* JADX INFO: renamed from: i */
    public static Object m17920i(ViewGroup viewGroup, Runnable runnable) {
        Scene scene = new Scene(viewGroup);
        scene.setEnterAction(runnable);
        return scene;
    }

    /* JADX INFO: renamed from: j */
    public static Object m17921j(boolean z8) {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(z8 ? 1 : 0);
        return transitionSet;
    }

    /* JADX INFO: renamed from: k */
    public static void m17922k(Object obj, int i8, boolean z8) {
        ((Transition) obj).excludeTarget(i8, z8);
    }

    /* JADX INFO: renamed from: l */
    public static void m17923l(Object obj, View view, boolean z8) {
        ((Transition) obj).excludeTarget(view, z8);
    }

    /* JADX INFO: renamed from: m */
    public static Object m17924m(Window window) {
        return window.getEnterTransition();
    }

    /* JADX INFO: renamed from: n */
    public static Object m17925n(Window window) {
        return window.getReturnTransition();
    }

    /* JADX INFO: renamed from: o */
    public static Object m17926o(Window window) {
        return window.getSharedElementEnterTransition();
    }

    /* JADX INFO: renamed from: p */
    public static Object m17927p(Window window) {
        return window.getSharedElementReturnTransition();
    }

    /* JADX INFO: renamed from: q */
    public static void m17928q(Object obj, int i8) {
        ((Transition) obj).addTarget(i8);
    }

    /* JADX INFO: renamed from: r */
    public static void m17929r(Object obj, View view) {
        ((Transition) obj).addTarget(view);
    }

    /* JADX INFO: renamed from: s */
    public static Object m17930s(Context context, int i8) {
        return TransitionInflater.from(context).inflateTransition(i8);
    }

    /* JADX INFO: renamed from: t */
    public static void m17931t(Object obj, AbstractC3651e abstractC3651e) {
        Object obj2;
        if (abstractC3651e == null || (obj2 = abstractC3651e.f16372a) == null) {
            return;
        }
        ((Transition) obj).removeListener((Transition.TransitionListener) obj2);
        abstractC3651e.f16372a = null;
    }

    /* JADX INFO: renamed from: u */
    public static void m17932u(Object obj, Object obj2) {
        TransitionManager.go((Scene) obj, (Transition) obj2);
    }

    /* JADX INFO: renamed from: v */
    public static void m17933v(Window window, Object obj) {
        window.setEnterTransition((Transition) obj);
    }

    /* JADX INFO: renamed from: w */
    public static void m17934w(Object obj, AbstractC3649c abstractC3649c) {
        if (abstractC3649c == null) {
            ((Transition) obj).setEpicenterCallback(null);
        } else {
            ((Transition) obj).setEpicenterCallback(new b(abstractC3649c));
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m17935x(Window window, Object obj) {
        window.setReturnTransition((Transition) obj);
    }

    /* JADX INFO: renamed from: y */
    public static void m17936y(Window window, Object obj) {
        window.setSharedElementEnterTransition((Transition) obj);
    }

    /* JADX INFO: renamed from: z */
    public static void m17937z(Window window, Object obj) {
        window.setSharedElementReturnTransition((Transition) obj);
    }
}
