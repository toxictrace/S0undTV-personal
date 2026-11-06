package androidx.leanback.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.Map;
import p408s.C7161a;

/* JADX INFO: renamed from: androidx.leanback.widget.d0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3727d0 implements InterfaceC3750p {

    /* JADX INFO: renamed from: n */
    private Map f16891n;

    /* JADX INFO: renamed from: androidx.leanback.widget.d0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC3750p {

        /* JADX INFO: renamed from: n */
        public final View f16892n;

        /* JADX INFO: renamed from: o */
        private Map f16893o;

        public a(View view) {
            this.f16892n = view;
        }

        @Override // androidx.leanback.widget.InterfaceC3750p
        /* JADX INFO: renamed from: a */
        public final Object mo18037a(Class cls) {
            Map map = this.f16893o;
            if (map == null) {
                return null;
            }
            return map.get(cls);
        }
    }

    /* JADX INFO: renamed from: b */
    protected static void m18568b(View view) {
        if (view == null || !view.hasTransientState()) {
            return;
        }
        view.animate().cancel();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i8 = 0; view.hasTransientState() && i8 < childCount; i8++) {
                m18568b(viewGroup.getChildAt(i8));
            }
        }
    }

    @Override // androidx.leanback.widget.InterfaceC3750p
    /* JADX INFO: renamed from: a */
    public final Object mo18037a(Class cls) {
        Map map = this.f16891n;
        if (map == null) {
            return null;
        }
        return map.get(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo4192c(a aVar, Object obj);

    /* JADX INFO: renamed from: d */
    public void mo4193d(a aVar, Object obj, List list) {
        mo4192c(aVar, obj);
    }

    /* JADX INFO: renamed from: e */
    public abstract a mo4194e(ViewGroup viewGroup);

    /* JADX INFO: renamed from: f */
    public abstract void mo4195f(a aVar);

    /* JADX INFO: renamed from: h */
    public void mo18569h(a aVar) {
        m18568b(aVar.f16892n);
    }

    /* JADX INFO: renamed from: i */
    public final void m18570i(Class cls, Object obj) {
        if (this.f16891n == null) {
            this.f16891n = new C7161a();
        }
        this.f16891n.put(cls, obj);
    }

    /* JADX INFO: renamed from: j */
    public void m18571j(a aVar, View.OnClickListener onClickListener) {
        aVar.f16892n.setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: g */
    public void mo4218g(a aVar) {
    }
}
