package androidx.fragment.app;

import android.view.View;
import androidx.transition.C4154e;
import java.util.Iterator;
import java.util.List;
import p305g7.AbstractC6232n;
import p408s.C7161a;

/* JADX INFO: renamed from: androidx.fragment.app.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3610y {

    /* JADX INFO: renamed from: a */
    public static final C3610y f15903a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC3577A f15904b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC3577A f15905c;

    static {
        C3610y c3610y = new C3610y();
        f15903a = c3610y;
        f15904b = new C3611z();
        f15905c = c3610y.m17528b();
    }

    private C3610y() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m17527a(ComponentCallbacksC3594i componentCallbacksC3594i, ComponentCallbacksC3594i componentCallbacksC3594i2, boolean z8, C7161a c7161a, boolean z9) {
        AbstractC6232n.m31003e(componentCallbacksC3594i, "inFragment");
        AbstractC6232n.m31003e(componentCallbacksC3594i2, "outFragment");
        AbstractC6232n.m31003e(c7161a, "sharedElements");
        if (z8) {
            componentCallbacksC3594i2.m17153F();
        } else {
            componentCallbacksC3594i.m17153F();
        }
    }

    /* JADX INFO: renamed from: b */
    private final AbstractC3577A m17528b() {
        try {
            AbstractC6232n.m31001c(C4154e.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (AbstractC3577A) C4154e.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m17529c(C7161a c7161a, C7161a c7161a2) {
        AbstractC6232n.m31003e(c7161a, "<this>");
        AbstractC6232n.m31003e(c7161a2, "namedViews");
        int size = c7161a.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!c7161a2.containsKey((String) c7161a.m33878j(size))) {
                c7161a.mo32274h(size);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m17530d(List list, int i8) {
        AbstractC6232n.m31003e(list, "views");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i8);
        }
    }
}
