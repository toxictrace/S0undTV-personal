package androidx.leanback.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Bundle;
import android.util.Property;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.ComponentCallbacksC3594i;
import androidx.leanback.widget.PagingIndicator;
import java.util.ArrayList;
import p354m0.AbstractC6590a;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.app.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3624m extends ComponentCallbacksC3594i {

    /* JADX INFO: renamed from: S0 */
    private static int f16200S0;

    /* JADX INFO: renamed from: T0 */
    private static final TimeInterpolator f16201T0 = new DecelerateInterpolator();

    /* JADX INFO: renamed from: U0 */
    private static final TimeInterpolator f16202U0 = new AccelerateInterpolator();

    /* JADX INFO: renamed from: A0 */
    boolean f16203A0;

    /* JADX INFO: renamed from: B0 */
    boolean f16204B0;

    /* JADX INFO: renamed from: C0 */
    int f16205C0;

    /* JADX INFO: renamed from: E0 */
    private boolean f16207E0;

    /* JADX INFO: renamed from: G0 */
    private boolean f16209G0;

    /* JADX INFO: renamed from: I0 */
    private boolean f16211I0;

    /* JADX INFO: renamed from: K0 */
    private boolean f16213K0;

    /* JADX INFO: renamed from: M0 */
    private boolean f16215M0;

    /* JADX INFO: renamed from: N0 */
    private CharSequence f16216N0;

    /* JADX INFO: renamed from: O0 */
    private boolean f16217O0;

    /* JADX INFO: renamed from: P0 */
    private AnimatorSet f16218P0;

    /* JADX INFO: renamed from: q0 */
    private ContextThemeWrapper f16221q0;

    /* JADX INFO: renamed from: r0 */
    PagingIndicator f16222r0;

    /* JADX INFO: renamed from: s0 */
    View f16223s0;

    /* JADX INFO: renamed from: t0 */
    private ImageView f16224t0;

    /* JADX INFO: renamed from: u0 */
    private ImageView f16225u0;

    /* JADX INFO: renamed from: v0 */
    private int f16226v0;

    /* JADX INFO: renamed from: w0 */
    TextView f16227w0;

    /* JADX INFO: renamed from: x0 */
    TextView f16228x0;

    /* JADX INFO: renamed from: y0 */
    boolean f16229y0;

    /* JADX INFO: renamed from: z0 */
    private int f16230z0;

    /* JADX INFO: renamed from: D0 */
    private int f16206D0 = 0;

    /* JADX INFO: renamed from: F0 */
    private int f16208F0 = 0;

    /* JADX INFO: renamed from: H0 */
    private int f16210H0 = 0;

    /* JADX INFO: renamed from: J0 */
    private int f16212J0 = 0;

    /* JADX INFO: renamed from: L0 */
    private int f16214L0 = 0;

    /* JADX INFO: renamed from: Q0 */
    private final View.OnClickListener f16219Q0 = new a();

    /* JADX INFO: renamed from: R0 */
    private final View.OnKeyListener f16220R0 = new b();

    /* JADX INFO: renamed from: androidx.leanback.app.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC3624m abstractC3624m = AbstractC3624m.this;
            if (abstractC3624m.f16203A0) {
                if (abstractC3624m.f16205C0 == abstractC3624m.mo17822Y1() - 1) {
                    AbstractC3624m.this.mo17835m2();
                } else {
                    AbstractC3624m.this.m17826d2();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i8, KeyEvent keyEvent) {
            if (!AbstractC3624m.this.f16203A0) {
                return i8 != 4;
            }
            if (keyEvent.getAction() == 0) {
                return false;
            }
            if (i8 == 4) {
                AbstractC3624m abstractC3624m = AbstractC3624m.this;
                if (abstractC3624m.f16205C0 == 0) {
                    return false;
                }
                abstractC3624m.m17827e2();
                return true;
            }
            if (i8 == 21) {
                AbstractC3624m abstractC3624m2 = AbstractC3624m.this;
                if (abstractC3624m2.f16229y0) {
                    abstractC3624m2.m17827e2();
                } else {
                    abstractC3624m2.m17826d2();
                }
                return true;
            }
            if (i8 != 22) {
                return false;
            }
            AbstractC3624m abstractC3624m3 = AbstractC3624m.this;
            if (abstractC3624m3.f16229y0) {
                abstractC3624m3.m17826d2();
            } else {
                abstractC3624m3.m17827e2();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements ViewTreeObserver.OnPreDrawListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            AbstractC3624m.this.m17209e0().getViewTreeObserver().removeOnPreDrawListener(this);
            if (!AbstractC3624m.this.m17840t2()) {
                AbstractC3624m abstractC3624m = AbstractC3624m.this;
                abstractC3624m.f16203A0 = true;
                abstractC3624m.m17836n2();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.m$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f16234a;

        d(Context context) {
            this.f16234a = context;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f16234a != null) {
                AbstractC3624m abstractC3624m = AbstractC3624m.this;
                abstractC3624m.f16203A0 = true;
                abstractC3624m.m17836n2();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.m$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC3624m.this.f16204B0 = true;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.m$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f16237a;

        f(int i8) {
            this.f16237a = i8;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC3624m abstractC3624m = AbstractC3624m.this;
            abstractC3624m.f16227w0.setText(abstractC3624m.mo17824a2(this.f16237a));
            AbstractC3624m abstractC3624m2 = AbstractC3624m.this;
            abstractC3624m2.f16228x0.setText(abstractC3624m2.mo17823Z1(this.f16237a));
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.m$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC3624m.this.f16222r0.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.m$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC3624m.this.f16223s0.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: W1 */
    private Animator m17817W1(View view, boolean z8, int i8, long j8) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        boolean z9 = m17209e0().getLayoutDirection() == 0;
        boolean z10 = (z9 && i8 == 8388613) || (!z9 && i8 == 8388611) || i8 == 5;
        if (z8) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, z10 ? f16200S0 : -f16200S0, 0.0f);
            TimeInterpolator timeInterpolator = f16201T0;
            objectAnimatorOfFloat.setInterpolator(timeInterpolator);
            objectAnimatorOfFloat2.setInterpolator(timeInterpolator);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, 0.0f, z10 ? f16200S0 : -f16200S0);
            TimeInterpolator timeInterpolator2 = f16202U0;
            objectAnimatorOfFloat.setInterpolator(timeInterpolator2);
            objectAnimatorOfFloat2.setInterpolator(timeInterpolator2);
        }
        objectAnimatorOfFloat.setDuration(417L);
        objectAnimatorOfFloat.setTarget(view);
        objectAnimatorOfFloat2.setDuration(417L);
        objectAnimatorOfFloat2.setTarget(view);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        if (j8 > 0) {
            animatorSet.setStartDelay(j8);
        }
        return animatorSet;
    }

    /* JADX INFO: renamed from: b2 */
    private LayoutInflater m17818b2(LayoutInflater layoutInflater) {
        ContextThemeWrapper contextThemeWrapper = this.f16221q0;
        return contextThemeWrapper == null ? layoutInflater : layoutInflater.cloneInContext(contextThemeWrapper);
    }

    /* JADX INFO: renamed from: p2 */
    private void m17819p2(int i8) {
        AbstractC3624m abstractC3624m;
        Animator animatorM17817W1;
        AnimatorSet animatorSet = this.f16218P0;
        if (animatorSet != null) {
            animatorSet.end();
        }
        this.f16222r0.m18424i(this.f16205C0, true);
        ArrayList arrayList = new ArrayList();
        if (i8 < m17821X1()) {
            abstractC3624m = this;
            arrayList.add(abstractC3624m.m17817W1(this.f16227w0, false, 8388611, 0L));
            animatorM17817W1 = abstractC3624m.m17817W1(abstractC3624m.f16228x0, false, 8388611, 33L);
            arrayList.add(animatorM17817W1);
            arrayList.add(abstractC3624m.m17817W1(abstractC3624m.f16227w0, true, 8388613, 500L));
            arrayList.add(abstractC3624m.m17817W1(abstractC3624m.f16228x0, true, 8388613, 533L));
        } else {
            abstractC3624m = this;
            arrayList.add(abstractC3624m.m17817W1(abstractC3624m.f16227w0, false, 8388613, 0L));
            animatorM17817W1 = abstractC3624m.m17817W1(abstractC3624m.f16228x0, false, 8388613, 33L);
            arrayList.add(animatorM17817W1);
            arrayList.add(abstractC3624m.m17817W1(abstractC3624m.f16227w0, true, 8388611, 500L));
            arrayList.add(abstractC3624m.m17817W1(abstractC3624m.f16228x0, true, 8388611, 533L));
        }
        animatorM17817W1.addListener(new f(m17821X1()));
        Context contextM17145C = m17145C();
        if (m17821X1() == mo17822Y1() - 1) {
            abstractC3624m.f16223s0.setVisibility(0);
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(contextM17145C, AbstractC6590a.f28959f);
            animatorLoadAnimator.setTarget(abstractC3624m.f16222r0);
            animatorLoadAnimator.addListener(new g());
            arrayList.add(animatorLoadAnimator);
            Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(contextM17145C, AbstractC6590a.f28960g);
            animatorLoadAnimator2.setTarget(abstractC3624m.f16223s0);
            arrayList.add(animatorLoadAnimator2);
        } else if (i8 == mo17822Y1() - 1) {
            abstractC3624m.f16222r0.setVisibility(0);
            Animator animatorLoadAnimator3 = AnimatorInflater.loadAnimator(contextM17145C, AbstractC6590a.f28958e);
            animatorLoadAnimator3.setTarget(abstractC3624m.f16222r0);
            arrayList.add(animatorLoadAnimator3);
            Animator animatorLoadAnimator4 = AnimatorInflater.loadAnimator(contextM17145C, AbstractC6590a.f28961h);
            animatorLoadAnimator4.setTarget(abstractC3624m.f16223s0);
            animatorLoadAnimator4.addListener(new h());
            arrayList.add(animatorLoadAnimator4);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        abstractC3624m.f16218P0 = animatorSet2;
        animatorSet2.playTogether(arrayList);
        abstractC3624m.f16218P0.start();
        mo17837o2(abstractC3624m.f16205C0, i8);
    }

    /* JADX INFO: renamed from: r2 */
    private void m17820r2() {
        Context contextM17145C = m17145C();
        int iMo17838q2 = mo17838q2();
        if (iMo17838q2 != -1) {
            this.f16221q0 = new ContextThemeWrapper(contextM17145C, iMo17838q2);
            return;
        }
        int i8 = AbstractC6591b.f28983q;
        TypedValue typedValue = new TypedValue();
        if (contextM17145C.getTheme().resolveAttribute(i8, typedValue, true)) {
            this.f16221q0 = new ContextThemeWrapper(contextM17145C, typedValue.resourceId);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: D0 */
    public View mo17149D0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        m17820r2();
        ViewGroup viewGroup2 = (ViewGroup) m17818b2(layoutInflater).inflate(AbstractC6598i.f29202x, viewGroup, false);
        this.f16229y0 = m17197W().getConfiguration().getLayoutDirection() == 0;
        PagingIndicator pagingIndicator = (PagingIndicator) viewGroup2.findViewById(AbstractC6596g.f29140r0);
        this.f16222r0 = pagingIndicator;
        pagingIndicator.setOnClickListener(this.f16219Q0);
        this.f16222r0.setOnKeyListener(this.f16220R0);
        View viewFindViewById = viewGroup2.findViewById(AbstractC6596g.f29131n);
        this.f16223s0 = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f16219Q0);
        this.f16223s0.setOnKeyListener(this.f16220R0);
        this.f16225u0 = (ImageView) viewGroup2.findViewById(AbstractC6596g.f29134o0);
        this.f16224t0 = (ImageView) viewGroup2.findViewById(AbstractC6596g.f29132n0);
        this.f16227w0 = (TextView) viewGroup2.findViewById(AbstractC6596g.f29075B0);
        this.f16228x0 = (TextView) viewGroup2.findViewById(AbstractC6596g.f29139r);
        if (this.f16207E0) {
            this.f16227w0.setTextColor(this.f16206D0);
        }
        if (this.f16209G0) {
            this.f16228x0.setTextColor(this.f16208F0);
        }
        if (this.f16211I0) {
            this.f16222r0.setDotBackgroundColor(this.f16210H0);
        }
        if (this.f16213K0) {
            this.f16222r0.setArrowColor(this.f16212J0);
        }
        if (this.f16215M0) {
            this.f16222r0.setDotBackgroundColor(this.f16214L0);
        }
        if (this.f16217O0) {
            ((Button) this.f16223s0).setText(this.f16216N0);
        }
        Context contextM17145C = m17145C();
        if (f16200S0 == 0) {
            f16200S0 = (int) (contextM17145C.getResources().getDisplayMetrics().scaledDensity * 60.0f);
        }
        viewGroup2.requestFocus();
        return viewGroup2;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
        super.mo14118V0(bundle);
        bundle.putInt("leanback.onboarding.current_page_index", this.f16205C0);
        bundle.putBoolean("leanback.onboarding.logo_animation_finished", this.f16203A0);
        bundle.putBoolean("leanback.onboarding.enter_animation_finished", this.f16204B0);
    }

    /* JADX INFO: renamed from: X1 */
    protected final int m17821X1() {
        return this.f16205C0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: Y0 */
    public void mo17200Y0(View view, Bundle bundle) {
        super.mo17200Y0(view, bundle);
        if (bundle == null) {
            this.f16205C0 = 0;
            this.f16203A0 = false;
            this.f16204B0 = false;
            this.f16222r0.m18424i(0, false);
            view.getViewTreeObserver().addOnPreDrawListener(new c());
            return;
        }
        this.f16205C0 = bundle.getInt("leanback.onboarding.current_page_index");
        this.f16203A0 = bundle.getBoolean("leanback.onboarding.logo_animation_finished");
        this.f16204B0 = bundle.getBoolean("leanback.onboarding.enter_animation_finished");
        if (this.f16203A0) {
            m17836n2();
        } else {
            if (m17840t2()) {
                return;
            }
            this.f16203A0 = true;
            m17836n2();
        }
    }

    /* JADX INFO: renamed from: Y1 */
    protected abstract int mo17822Y1();

    /* JADX INFO: renamed from: Z1 */
    protected abstract CharSequence mo17823Z1(int i8);

    /* JADX INFO: renamed from: a2 */
    protected abstract CharSequence mo17824a2(int i8);

    /* JADX INFO: renamed from: c2 */
    void m17825c2() {
        this.f16224t0.setVisibility(8);
        int i8 = this.f16226v0;
        if (i8 != 0) {
            this.f16225u0.setImageResource(i8);
            this.f16225u0.setVisibility(0);
        }
        View viewM17209e0 = m17209e0();
        LayoutInflater layoutInflaterM17818b2 = m17818b2(LayoutInflater.from(m17145C()));
        ViewGroup viewGroup = (ViewGroup) viewM17209e0.findViewById(AbstractC6596g.f29109c);
        View viewMo17828f2 = mo17828f2(layoutInflaterM17818b2, viewGroup);
        if (viewMo17828f2 != null) {
            viewGroup.setVisibility(0);
            viewGroup.addView(viewMo17828f2);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewM17209e0.findViewById(AbstractC6596g.f29135p);
        View viewMo17829g2 = mo17829g2(layoutInflaterM17818b2, viewGroup2);
        if (viewMo17829g2 != null) {
            viewGroup2.setVisibility(0);
            viewGroup2.addView(viewMo17829g2);
        }
        ViewGroup viewGroup3 = (ViewGroup) viewM17209e0.findViewById(AbstractC6596g.f29074B);
        View viewMo17832j2 = mo17832j2(layoutInflaterM17818b2, viewGroup3);
        if (viewMo17832j2 != null) {
            viewGroup3.setVisibility(0);
            viewGroup3.addView(viewMo17832j2);
        }
        viewM17209e0.findViewById(AbstractC6596g.f29138q0).setVisibility(0);
        viewM17209e0.findViewById(AbstractC6596g.f29135p).setVisibility(0);
        if (mo17822Y1() > 1) {
            this.f16222r0.setPageCount(mo17822Y1());
            this.f16222r0.m18424i(this.f16205C0, false);
        }
        if (this.f16205C0 == mo17822Y1() - 1) {
            this.f16223s0.setVisibility(0);
        } else {
            this.f16222r0.setVisibility(0);
        }
        this.f16227w0.setText(mo17824a2(this.f16205C0));
        this.f16228x0.setText(mo17823Z1(this.f16205C0));
    }

    /* JADX INFO: renamed from: d2 */
    protected void m17826d2() {
        if (this.f16203A0 && this.f16205C0 < mo17822Y1() - 1) {
            int i8 = this.f16205C0;
            this.f16205C0 = i8 + 1;
            m17819p2(i8);
        }
    }

    /* JADX INFO: renamed from: e2 */
    protected void m17827e2() {
        int i8;
        if (this.f16203A0 && (i8 = this.f16205C0) > 0) {
            this.f16205C0 = i8 - 1;
            m17819p2(i8);
        }
    }

    /* JADX INFO: renamed from: f2 */
    protected abstract View mo17828f2(LayoutInflater layoutInflater, ViewGroup viewGroup);

    /* JADX INFO: renamed from: g2 */
    protected abstract View mo17829g2(LayoutInflater layoutInflater, ViewGroup viewGroup);

    /* JADX INFO: renamed from: h2 */
    protected Animator m17830h2() {
        return AnimatorInflater.loadAnimator(m17145C(), AbstractC6590a.f28954a);
    }

    /* JADX INFO: renamed from: i2 */
    protected Animator m17831i2() {
        return null;
    }

    /* JADX INFO: renamed from: j2 */
    protected abstract View mo17832j2(LayoutInflater layoutInflater, ViewGroup viewGroup);

    /* JADX INFO: renamed from: k2 */
    protected Animator m17833k2() {
        return null;
    }

    /* JADX INFO: renamed from: l2 */
    protected Animator m17834l2() {
        return AnimatorInflater.loadAnimator(m17145C(), AbstractC6590a.f28962i);
    }

    /* JADX INFO: renamed from: n2 */
    protected void m17836n2() {
        m17839s2(false);
    }

    /* JADX INFO: renamed from: q2 */
    public int mo17838q2() {
        return -1;
    }

    /* JADX INFO: renamed from: s2 */
    protected final void m17839s2(boolean z8) {
        Context contextM17145C = m17145C();
        if (contextM17145C == null) {
            return;
        }
        m17825c2();
        if (!this.f16204B0 || z8) {
            ArrayList arrayList = new ArrayList();
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(contextM17145C, AbstractC6590a.f28957d);
            animatorLoadAnimator.setTarget(mo17822Y1() <= 1 ? this.f16223s0 : this.f16222r0);
            arrayList.add(animatorLoadAnimator);
            Animator animatorM17834l2 = m17834l2();
            if (animatorM17834l2 != null) {
                animatorM17834l2.setTarget(this.f16227w0);
                arrayList.add(animatorM17834l2);
            }
            Animator animatorM17830h2 = m17830h2();
            if (animatorM17830h2 != null) {
                animatorM17830h2.setTarget(this.f16228x0);
                arrayList.add(animatorM17830h2);
            }
            Animator animatorM17831i2 = m17831i2();
            if (animatorM17831i2 != null) {
                arrayList.add(animatorM17831i2);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            this.f16218P0 = animatorSet;
            animatorSet.playTogether(arrayList);
            this.f16218P0.start();
            this.f16218P0.addListener(new e());
            m17209e0().requestFocus();
        }
    }

    /* JADX INFO: renamed from: t2 */
    boolean m17840t2() {
        Animator animatorM17833k2;
        Animator animator;
        AnimatorSet animatorSet;
        Context contextM17145C = m17145C();
        if (contextM17145C == null) {
            return false;
        }
        if (this.f16230z0 != 0) {
            this.f16224t0.setVisibility(0);
            this.f16224t0.setImageResource(this.f16230z0);
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(contextM17145C, AbstractC6590a.f28955b);
            Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(contextM17145C, AbstractC6590a.f28956c);
            animatorLoadAnimator2.setStartDelay(1333L);
            animatorSet = new AnimatorSet();
            animatorSet.playSequentially(animatorLoadAnimator, animatorLoadAnimator2);
            animatorSet.setTarget(this.f16224t0);
        } else {
            animatorM17833k2 = m17833k2();
        }
        if (animator == null) {
            animator = animatorM17833k2;
            animator = animatorSet;
            return false;
        }
        animator = animatorM17833k2;
        animator = animatorSet;
        animator.addListener(new d(contextM17145C));
        animator.start();
        return true;
    }

    /* JADX INFO: renamed from: m2 */
    protected void mo17835m2() {
    }

    /* JADX INFO: renamed from: o2 */
    protected void mo17837o2(int i8, int i9) {
    }
}
