package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.drawable.AbstractC5457d;
import p027D.AbstractC0274b;
import p135P.AbstractC1883a0;
import p135P.C1887b1;
import p135P.C1935y0;
import p135P.InterfaceC1845H;

/* JADX INFO: renamed from: com.google.android.material.internal.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5483n {

    /* JADX INFO: renamed from: com.google.android.material.internal.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC1845H {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f23760a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ d f23761b;

        a(c cVar, d dVar) {
            this.f23760a = cVar;
            this.f23761b = dVar;
        }

        @Override // p135P.InterfaceC1845H
        /* JADX INFO: renamed from: a */
        public C1935y0 mo8894a(View view, C1935y0 c1935y0) {
            return this.f23760a.mo26361a(view, c1935y0, new d(this.f23761b));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.n$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        C1935y0 mo26361a(View view, C1935y0 c1935y0, d dVar);
    }

    /* JADX INFO: renamed from: b */
    public static void m27242b(View view, c cVar) {
        AbstractC1883a0.m9011n0(view, new a(cVar, new d(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        m27249i(view);
    }

    /* JADX INFO: renamed from: c */
    public static float m27243c(Context context, int i8) {
        return TypedValue.applyDimension(1, i8, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: d */
    public static Integer m27244d(View view) {
        ColorStateList colorStateListM27005a = AbstractC5457d.m27005a(view.getBackground());
        if (colorStateListM27005a != null) {
            return Integer.valueOf(colorStateListM27005a.getDefaultColor());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static InputMethodManager m27245e(View view) {
        return (InputMethodManager) AbstractC0274b.m1185h(view.getContext(), InputMethodManager.class);
    }

    /* JADX INFO: renamed from: f */
    public static float m27246f(View view) {
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        return elevation;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m27247g(View view) {
        return view.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: h */
    public static PorterDuff.Mode m27248h(int i8, PorterDuff.Mode mode) {
        if (i8 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i8 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i8 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i8) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m27249i(View view) {
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m27250j(final View view, final boolean z8) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.m
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5483n.m27251k(view, z8);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public static void m27251k(View view, boolean z8) {
        C1887b1 c1887b1M8962E;
        if (!z8 || (c1887b1M8962E = AbstractC1883a0.m8962E(view)) == null) {
            m27245e(view).showSoftInput(view, 1);
        } else {
            c1887b1M8962E.m9087c(C1935y0.s.m9336a());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.n$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d {

        /* JADX INFO: renamed from: a */
        public int f23762a;

        /* JADX INFO: renamed from: b */
        public int f23763b;

        /* JADX INFO: renamed from: c */
        public int f23764c;

        /* JADX INFO: renamed from: d */
        public int f23765d;

        public d(int i8, int i9, int i10, int i11) {
            this.f23762a = i8;
            this.f23763b = i9;
            this.f23764c = i10;
            this.f23765d = i11;
        }

        public d(d dVar) {
            this.f23762a = dVar.f23762a;
            this.f23763b = dVar.f23763b;
            this.f23764c = dVar.f23764c;
            this.f23765d = dVar.f23765d;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            view.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
