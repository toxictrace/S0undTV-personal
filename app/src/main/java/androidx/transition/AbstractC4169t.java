package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p408s.C7161a;

/* JADX INFO: renamed from: androidx.transition.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4169t {

    /* JADX INFO: renamed from: a */
    private static AbstractC4160k f19482a = new C4150a();

    /* JADX INFO: renamed from: b */
    private static ThreadLocal f19483b = new ThreadLocal();

    /* JADX INFO: renamed from: c */
    static ArrayList f19484c = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static void m21852a(ViewGroup viewGroup, AbstractC4160k abstractC4160k) {
        if (f19484c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f19484c.add(viewGroup);
        if (abstractC4160k == null) {
            abstractC4160k = f19482a;
        }
        AbstractC4160k abstractC4160kClone = abstractC4160k.clone();
        m21855d(viewGroup, abstractC4160kClone);
        AbstractC4159j.m21794b(viewGroup, null);
        m21854c(viewGroup, abstractC4160kClone);
    }

    /* JADX INFO: renamed from: b */
    static C7161a m21853b() {
        C7161a c7161a;
        WeakReference weakReference = (WeakReference) f19483b.get();
        if (weakReference != null && (c7161a = (C7161a) weakReference.get()) != null) {
            return c7161a;
        }
        C7161a c7161a2 = new C7161a();
        f19483b.set(new WeakReference(c7161a2));
        return c7161a2;
    }

    /* JADX INFO: renamed from: c */
    private static void m21854c(ViewGroup viewGroup, AbstractC4160k abstractC4160k) {
        if (abstractC4160k == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC4160k, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: renamed from: d */
    private static void m21855d(ViewGroup viewGroup, AbstractC4160k abstractC4160k) {
        ArrayList arrayList = (ArrayList) m21853b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((AbstractC4160k) obj).mo21818V(viewGroup);
            }
        }
        if (abstractC4160k != null) {
            abstractC4160k.m21836l(viewGroup, true);
        }
        AbstractC4159j.m21793a(viewGroup);
    }

    /* JADX INFO: renamed from: androidx.transition.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: n */
        AbstractC4160k f19485n;

        /* JADX INFO: renamed from: o */
        ViewGroup f19486o;

        /* JADX INFO: renamed from: androidx.transition.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8105a extends AbstractC4168s {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C7161a f19487a;

            C8105a(C7161a c7161a) {
                this.f19487a = c7161a;
            }

            @Override // androidx.transition.AbstractC4160k.f
            /* JADX INFO: renamed from: d */
            public void mo21763d(AbstractC4160k abstractC4160k) {
                ((ArrayList) this.f19487a.get(a.this.f19486o)).remove(abstractC4160k);
                abstractC4160k.mo21820X(this);
            }
        }

        a(AbstractC4160k abstractC4160k, ViewGroup viewGroup) {
            this.f19485n = abstractC4160k;
            this.f19486o = viewGroup;
        }

        /* JADX INFO: renamed from: a */
        private void m21856a() {
            this.f19486o.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f19486o.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m21856a();
            if (!AbstractC4169t.f19484c.remove(this.f19486o)) {
                return true;
            }
            C7161a c7161aM21853b = AbstractC4169t.m21853b();
            ArrayList arrayList = (ArrayList) c7161aM21853b.get(this.f19486o);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                c7161aM21853b.put(this.f19486o, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f19485n);
            this.f19485n.mo21823a(new C8105a(c7161aM21853b));
            int i8 = 0;
            this.f19485n.m21836l(this.f19486o, false);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i8 < size) {
                    Object obj = arrayList2.get(i8);
                    i8++;
                    ((AbstractC4160k) obj).mo21822Z(this.f19486o);
                }
            }
            this.f19485n.m21819W(this.f19486o);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m21856a();
            AbstractC4169t.f19484c.remove(this.f19486o);
            ArrayList arrayList = (ArrayList) AbstractC4169t.m21853b().get(this.f19486o);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((AbstractC4160k) obj).mo21822Z(this.f19486o);
                }
            }
            this.f19485n.m21837o(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
