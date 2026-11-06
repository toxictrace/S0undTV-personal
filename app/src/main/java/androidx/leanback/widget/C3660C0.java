package androidx.leanback.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.leanback.transition.AbstractC3648b;
import androidx.leanback.transition.AbstractC3650d;

/* JADX INFO: renamed from: androidx.leanback.widget.C0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3660C0 {

    /* JADX INFO: renamed from: a */
    ViewGroup f16401a;

    /* JADX INFO: renamed from: b */
    View f16402b;

    /* JADX INFO: renamed from: c */
    private Object f16403c;

    /* JADX INFO: renamed from: d */
    private Object f16404d;

    /* JADX INFO: renamed from: e */
    private Object f16405e;

    /* JADX INFO: renamed from: f */
    private Object f16406f;

    /* JADX INFO: renamed from: g */
    private final BrowseFrameLayout.InterfaceC3658b f16407g = new a();

    /* JADX INFO: renamed from: androidx.leanback.widget.C0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements BrowseFrameLayout.InterfaceC3658b {
        a() {
        }

        @Override // androidx.leanback.widget.BrowseFrameLayout.InterfaceC3658b
        /* JADX INFO: renamed from: a */
        public View mo17675a(View view, int i8) {
            View view2 = C3660C0.this.f16402b;
            if (view != view2 && i8 == 33) {
                return view2;
            }
            int i9 = view.getLayoutDirection() == 1 ? 17 : 66;
            if (!C3660C0.this.f16402b.hasFocus()) {
                return null;
            }
            if (i8 == 130 || i8 == i9) {
                return C3660C0.this.f16401a;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.C0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3660C0.this.f16402b.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.C0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3660C0.this.f16402b.setVisibility(4);
        }
    }

    public C3660C0(ViewGroup viewGroup, View view) {
        if (viewGroup == null || view == null) {
            throw new IllegalArgumentException("Views may not be null");
        }
        this.f16401a = viewGroup;
        this.f16402b = view;
        m17970a();
    }

    /* JADX INFO: renamed from: a */
    private void m17970a() {
        this.f16403c = AbstractC3648b.m17907b(this.f16401a.getContext());
        this.f16404d = AbstractC3648b.m17906a(this.f16401a.getContext());
        this.f16405e = AbstractC3650d.m17920i(this.f16401a, new b());
        this.f16406f = AbstractC3650d.m17920i(this.f16401a, new c());
    }

    /* JADX INFO: renamed from: b */
    public void m17971b(boolean z8) {
        if (z8) {
            AbstractC3650d.m17932u(this.f16405e, this.f16404d);
        } else {
            AbstractC3650d.m17932u(this.f16406f, this.f16403c);
        }
    }
}
