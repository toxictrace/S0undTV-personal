package androidx.fragment.app;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p099L.C1497e;
import p135P.AbstractC1883a0;
import p135P.ViewTreeObserverOnPreDrawListenerC1851K;

/* JADX INFO: renamed from: androidx.fragment.app.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3577A {

    /* JADX INFO: renamed from: androidx.fragment.app.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f15537n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ArrayList f15538o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ ArrayList f15539p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ ArrayList f15540q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ ArrayList f15541r;

        a(int i8, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f15537n = i8;
            this.f15538o = arrayList;
            this.f15539p = arrayList2;
            this.f15540q = arrayList3;
            this.f15541r = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i8 = 0; i8 < this.f15537n; i8++) {
                AbstractC1883a0.m9015p0((View) this.f15538o.get(i8), (String) this.f15539p.get(i8));
                AbstractC1883a0.m9015p0((View) this.f15540q.get(i8), (String) this.f15541r.get(i8));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected static void m16975d(List list, View view) {
        int size = list.size();
        if (m16976g(list, view, size)) {
            return;
        }
        if (AbstractC1883a0.m8960C(view) != null) {
            list.add(view);
        }
        for (int i8 = size; i8 < list.size(); i8++) {
            View view2 = (View) list.get(i8);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (!m16976g(list, childAt, size) && AbstractC1883a0.m8960C(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m16976g(List list, View view, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (list.get(i9) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    protected static boolean m16977i(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo16978a(Object obj, View view);

    /* JADX INFO: renamed from: b */
    public abstract void mo16979b(Object obj, ArrayList arrayList);

    /* JADX INFO: renamed from: c */
    public abstract void mo16980c(ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract boolean mo16981e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract Object mo16982f(Object obj);

    /* JADX INFO: renamed from: h */
    protected void m16983h(View view, Rect rect) {
        if (AbstractC1883a0.m8968K(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract Object mo16984j(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: k */
    public abstract Object mo16985k(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: l */
    ArrayList m16986l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view = (View) arrayList.get(i8);
            arrayList2.add(AbstractC1883a0.m8960C(view));
            AbstractC1883a0.m9015p0(view, null);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo16987m(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: n */
    public abstract void mo16988n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3);

    /* JADX INFO: renamed from: o */
    public abstract void mo16989o(Object obj, Rect rect);

    /* JADX INFO: renamed from: p */
    public abstract void mo16990p(Object obj, View view);

    /* JADX INFO: renamed from: q */
    public abstract void mo16991q(ComponentCallbacksC3594i componentCallbacksC3594i, Object obj, C1497e c1497e, Runnable runnable);

    /* JADX INFO: renamed from: r */
    void m16992r(View view, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Map map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = (View) arrayList.get(i8);
            String strM8960C = AbstractC1883a0.m8960C(view2);
            arrayList4.add(strM8960C);
            if (strM8960C != null) {
                AbstractC1883a0.m9015p0(view2, null);
                String str = (String) map.get(strM8960C);
                for (int i9 = 0; i9 < size; i9++) {
                    if (str.equals(arrayList3.get(i9))) {
                        AbstractC1883a0.m9015p0((View) arrayList2.get(i9), strM8960C);
                        break;
                    }
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC1851K.m8900a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo16993s(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: t */
    public abstract void mo16994t(Object obj, ArrayList arrayList, ArrayList arrayList2);

    /* JADX INFO: renamed from: u */
    public abstract Object mo16995u(Object obj);
}
