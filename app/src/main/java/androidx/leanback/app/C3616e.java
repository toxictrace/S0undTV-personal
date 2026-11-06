package androidx.leanback.app;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC3594i;
import androidx.leanback.widget.AbstractC3662D0;
import androidx.leanback.widget.C3660C0;
import androidx.leanback.widget.SearchOrbView;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.app.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3616e extends ComponentCallbacksC3594i {

    /* JADX INFO: renamed from: q0 */
    private boolean f16005q0 = true;

    /* JADX INFO: renamed from: r0 */
    private CharSequence f16006r0;

    /* JADX INFO: renamed from: s0 */
    private Drawable f16007s0;

    /* JADX INFO: renamed from: t0 */
    private View f16008t0;

    /* JADX INFO: renamed from: u0 */
    private AbstractC3662D0 f16009u0;

    /* JADX INFO: renamed from: v0 */
    private SearchOrbView.C3710a f16010v0;

    /* JADX INFO: renamed from: w0 */
    private boolean f16011w0;

    /* JADX INFO: renamed from: x0 */
    private View.OnClickListener f16012x0;

    /* JADX INFO: renamed from: y0 */
    private C3660C0 f16013y0;

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: G0 */
    public void mo17112G0() {
        super.mo17112G0();
        this.f16013y0 = null;
        this.f16008t0 = null;
        this.f16009u0 = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: P0 */
    public void mo17179P0() {
        AbstractC3662D0 abstractC3662D0 = this.f16009u0;
        if (abstractC3662D0 != null) {
            abstractC3662D0.mo18039b(false);
        }
        super.mo17179P0();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: U0 */
    public void mo14117U0() {
        super.mo14117U0();
        AbstractC3662D0 abstractC3662D0 = this.f16009u0;
        if (abstractC3662D0 != null) {
            abstractC3662D0.mo18039b(true);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
        super.mo14118V0(bundle);
        bundle.putBoolean("titleShow", this.f16005q0);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: W0 */
    public void mo14119W0() {
        super.mo14119W0();
        if (this.f16009u0 != null) {
            m17628g2(this.f16005q0);
            this.f16009u0.mo18039b(true);
        }
    }

    /* JADX INFO: renamed from: W1 */
    public View m17618W1() {
        return this.f16008t0;
    }

    /* JADX INFO: renamed from: X1 */
    public AbstractC3662D0 m17619X1() {
        return this.f16009u0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: Y0 */
    public void mo17200Y0(View view, Bundle bundle) {
        super.mo17200Y0(view, bundle);
        if (bundle != null) {
            this.f16005q0 = bundle.getBoolean("titleShow");
        }
        View view2 = this.f16008t0;
        if (view2 == null || !(view instanceof ViewGroup)) {
            return;
        }
        C3660C0 c3660c0 = new C3660C0((ViewGroup) view, view2);
        this.f16013y0 = c3660c0;
        c3660c0.m17971b(this.f16005q0);
    }

    /* JADX INFO: renamed from: Y1 */
    public void m17620Y1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewMo17621Z1 = mo17621Z1(layoutInflater, viewGroup, bundle);
        if (viewMo17621Z1 == null) {
            m17626e2(null);
        } else {
            viewGroup.addView(viewMo17621Z1);
            m17626e2(viewMo17621Z1.findViewById(AbstractC6596g.f29129m));
        }
    }

    /* JADX INFO: renamed from: Z1 */
    public View mo17621Z1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedValue typedValue = new TypedValue();
        return layoutInflater.inflate((viewGroup == null || !viewGroup.getContext().getTheme().resolveAttribute(AbstractC6591b.f28967a, typedValue, true)) ? AbstractC6598i.f29182d : typedValue.resourceId, viewGroup, false);
    }

    /* JADX INFO: renamed from: a2 */
    public void m17622a2(View.OnClickListener onClickListener) {
        this.f16012x0 = onClickListener;
        AbstractC3662D0 abstractC3662D0 = this.f16009u0;
        if (abstractC3662D0 != null) {
            abstractC3662D0.mo18041d(onClickListener);
        }
    }

    /* JADX INFO: renamed from: b2 */
    public void m17623b2(int i8) {
        m17624c2(new SearchOrbView.C3710a(i8));
    }

    /* JADX INFO: renamed from: c2 */
    public void m17624c2(SearchOrbView.C3710a c3710a) {
        this.f16010v0 = c3710a;
        this.f16011w0 = true;
        AbstractC3662D0 abstractC3662D0 = this.f16009u0;
        if (abstractC3662D0 != null) {
            abstractC3662D0.mo18042e(c3710a);
        }
    }

    /* JADX INFO: renamed from: d2 */
    public void m17625d2(CharSequence charSequence) {
        this.f16006r0 = charSequence;
        AbstractC3662D0 abstractC3662D0 = this.f16009u0;
        if (abstractC3662D0 != null) {
            abstractC3662D0.mo18043f(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e2 */
    public void m17626e2(View view) {
        this.f16008t0 = view;
        if (view == 0) {
            this.f16009u0 = null;
            this.f16013y0 = null;
            return;
        }
        AbstractC3662D0 titleViewAdapter = ((AbstractC3662D0.a) view).getTitleViewAdapter();
        this.f16009u0 = titleViewAdapter;
        titleViewAdapter.mo18043f(this.f16006r0);
        this.f16009u0.mo18040c(this.f16007s0);
        if (this.f16011w0) {
            this.f16009u0.mo18042e(this.f16010v0);
        }
        View.OnClickListener onClickListener = this.f16012x0;
        if (onClickListener != null) {
            m17622a2(onClickListener);
        }
        if (m17209e0() instanceof ViewGroup) {
            this.f16013y0 = new C3660C0((ViewGroup) m17209e0(), this.f16008t0);
        }
    }

    /* JADX INFO: renamed from: f2 */
    public void m17627f2(int i8) {
        AbstractC3662D0 abstractC3662D0 = this.f16009u0;
        if (abstractC3662D0 != null) {
            abstractC3662D0.mo18044g(i8);
        }
        m17628g2(true);
    }

    /* JADX INFO: renamed from: g2 */
    public void m17628g2(boolean z8) {
        if (z8 == this.f16005q0) {
            return;
        }
        this.f16005q0 = z8;
        C3660C0 c3660c0 = this.f16013y0;
        if (c3660c0 != null) {
            c3660c0.m17971b(z8);
        }
    }
}
