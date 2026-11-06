package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.AbstractC3307b;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C3345A;
import androidx.appcompat.widget.C3393Y;
import androidx.core.widget.AbstractC3486g;
import com.google.android.material.internal.AbstractC5479j;
import com.google.android.material.internal.AbstractC5483n;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p032D4.AbstractC0342c;
import p063H.AbstractC0746a;
import p317i.AbstractC6285a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6955e;
import p395q4.AbstractC6957g;
import p395q4.AbstractC6958h;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: com.google.android.material.textfield.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5539u extends LinearLayout {

    /* JADX INFO: renamed from: A */
    private ImageView.ScaleType f23981A;

    /* JADX INFO: renamed from: B */
    private View.OnLongClickListener f23982B;

    /* JADX INFO: renamed from: C */
    private CharSequence f23983C;

    /* JADX INFO: renamed from: D */
    private final TextView f23984D;

    /* JADX INFO: renamed from: E */
    private boolean f23985E;

    /* JADX INFO: renamed from: F */
    private EditText f23986F;

    /* JADX INFO: renamed from: G */
    private final AccessibilityManager f23987G;

    /* JADX INFO: renamed from: H */
    private AccessibilityManager.TouchExplorationStateChangeListener f23988H;

    /* JADX INFO: renamed from: I */
    private final TextWatcher f23989I;

    /* JADX INFO: renamed from: J */
    private final TextInputLayout.InterfaceC5517g f23990J;

    /* JADX INFO: renamed from: n */
    final TextInputLayout f23991n;

    /* JADX INFO: renamed from: o */
    private final FrameLayout f23992o;

    /* JADX INFO: renamed from: p */
    private final CheckableImageButton f23993p;

    /* JADX INFO: renamed from: q */
    private ColorStateList f23994q;

    /* JADX INFO: renamed from: r */
    private PorterDuff.Mode f23995r;

    /* JADX INFO: renamed from: s */
    private View.OnLongClickListener f23996s;

    /* JADX INFO: renamed from: t */
    private final CheckableImageButton f23997t;

    /* JADX INFO: renamed from: u */
    private final d f23998u;

    /* JADX INFO: renamed from: v */
    private int f23999v;

    /* JADX INFO: renamed from: w */
    private final LinkedHashSet f24000w;

    /* JADX INFO: renamed from: x */
    private ColorStateList f24001x;

    /* JADX INFO: renamed from: y */
    private PorterDuff.Mode f24002y;

    /* JADX INFO: renamed from: z */
    private int f24003z;

    /* JADX INFO: renamed from: com.google.android.material.textfield.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5479j {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C5539u.this.m27589o().mo27491a(editable);
        }

        @Override // com.google.android.material.internal.AbstractC5479j, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
            C5539u.this.m27589o().mo27348b(charSequence, i8, i9, i10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.u$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements TextInputLayout.InterfaceC5517g {
        b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC5517g
        /* JADX INFO: renamed from: a */
        public void mo27477a(TextInputLayout textInputLayout) {
            if (C5539u.this.f23986F == textInputLayout.getEditText()) {
                return;
            }
            if (C5539u.this.f23986F != null) {
                C5539u.this.f23986F.removeTextChangedListener(C5539u.this.f23989I);
                if (C5539u.this.f23986F.getOnFocusChangeListener() == C5539u.this.m27589o().mo27492e()) {
                    C5539u.this.f23986F.setOnFocusChangeListener(null);
                }
            }
            C5539u.this.f23986F = textInputLayout.getEditText();
            if (C5539u.this.f23986F != null) {
                C5539u.this.f23986F.addTextChangedListener(C5539u.this.f23989I);
            }
            C5539u.this.m27589o().mo27354n(C5539u.this.f23986F);
            C5539u c5539u = C5539u.this;
            c5539u.m27542j0(c5539u.m27589o());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.u$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C5539u.this.m27541i();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C5539u.this.m27532O();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.u$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d {

        /* JADX INFO: renamed from: a */
        private final SparseArray f24007a = new SparseArray();

        /* JADX INFO: renamed from: b */
        private final C5539u f24008b;

        /* JADX INFO: renamed from: c */
        private final int f24009c;

        /* JADX INFO: renamed from: d */
        private final int f24010d;

        d(C5539u c5539u, C3393Y c3393y) {
            this.f24008b = c5539u;
            this.f24009c = c3393y.m15354n(AbstractC6960j.f30354M4, 0);
            this.f24010d = c3393y.m15354n(AbstractC6960j.f30516l5, 0);
        }

        /* JADX INFO: renamed from: b */
        private AbstractC5540v m27608b(int i8) {
            if (i8 == -1) {
                return new C5525g(this.f24008b);
            }
            if (i8 == 0) {
                return new C5544z(this.f24008b);
            }
            if (i8 == 1) {
                return new C5498B(this.f24008b, this.f24010d);
            }
            if (i8 == 2) {
                return new C5524f(this.f24008b);
            }
            if (i8 == 3) {
                return new C5535q(this.f24008b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i8);
        }

        /* JADX INFO: renamed from: c */
        AbstractC5540v m27609c(int i8) {
            AbstractC5540v abstractC5540v = (AbstractC5540v) this.f24007a.get(i8);
            if (abstractC5540v != null) {
                return abstractC5540v;
            }
            AbstractC5540v abstractC5540vM27608b = m27608b(i8);
            this.f24007a.append(i8, abstractC5540vM27608b);
            return abstractC5540vM27608b;
        }
    }

    C5539u(TextInputLayout textInputLayout, C3393Y c3393y) {
        super(textInputLayout.getContext());
        this.f23999v = 0;
        this.f24000w = new LinkedHashSet();
        this.f23989I = new a();
        b bVar = new b();
        this.f23990J = bVar;
        this.f23987G = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f23991n = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f23992o = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM27543k = m27543k(this, layoutInflaterFrom, AbstractC6955e.f30171H);
        this.f23993p = checkableImageButtonM27543k;
        CheckableImageButton checkableImageButtonM27543k2 = m27543k(frameLayout, layoutInflaterFrom, AbstractC6955e.f30170G);
        this.f23997t = checkableImageButtonM27543k2;
        this.f23998u = new d(this, c3393y);
        C3345A c3345a = new C3345A(getContext());
        this.f23984D = c3345a;
        m27530E(c3393y);
        m27529D(c3393y);
        m27531F(c3393y);
        frameLayout.addView(checkableImageButtonM27543k2);
        addView(c3345a);
        addView(frameLayout);
        addView(checkableImageButtonM27543k);
        checkableImageButtonM27543k.setOnFocusableChangedListener(new CheckableImageButton.InterfaceC5467b() { // from class: com.google.android.material.textfield.s
            @Override // com.google.android.material.internal.CheckableImageButton.InterfaceC5467b
            /* JADX INFO: renamed from: a */
            public final void mo27111a(View view, boolean z8) {
                C5539u.m27533a(this.f23979a, view, z8);
            }
        });
        checkableImageButtonM27543k2.setOnFocusableChangedListener(new CheckableImageButton.InterfaceC5467b() { // from class: com.google.android.material.textfield.t
            @Override // com.google.android.material.internal.CheckableImageButton.InterfaceC5467b
            /* JADX INFO: renamed from: a */
            public final void mo27111a(View view, boolean z8) {
                C5539u c5539u = this.f23980a;
                AbstractC5542x.m27622k(c5539u.f23997t, c5539u.f23982B, c5539u.m27587n());
            }
        });
        textInputLayout.m27470j(bVar);
        addOnAttachStateChangeListener(new c());
    }

    /* JADX INFO: renamed from: A0 */
    private void m27528A0() {
        int visibility = this.f23984D.getVisibility();
        int i8 = (this.f23983C == null || this.f23985E) ? 8 : 0;
        if (visibility != i8) {
            m27589o().mo27494q(i8 == 0);
        }
        m27549x0();
        this.f23984D.setVisibility(i8);
        this.f23991n.m27473p0();
    }

    /* JADX INFO: renamed from: D */
    private void m27529D(C3393Y c3393y) {
        if (!c3393y.m15358r(AbstractC6960j.f30523m5)) {
            if (c3393y.m15358r(AbstractC6960j.f30378Q4)) {
                this.f24001x = AbstractC0342c.m1400b(getContext(), c3393y, AbstractC6960j.f30378Q4);
            }
            if (c3393y.m15358r(AbstractC6960j.f30384R4)) {
                this.f24002y = AbstractC5483n.m27248h(c3393y.m15351k(AbstractC6960j.f30384R4, -1), null);
            }
        }
        if (c3393y.m15358r(AbstractC6960j.f30366O4)) {
            m27569W(c3393y.m15351k(AbstractC6960j.f30366O4, 0));
            if (c3393y.m15358r(AbstractC6960j.f30348L4)) {
                m27565S(c3393y.m15356p(AbstractC6960j.f30348L4));
            }
            m27563Q(c3393y.m15341a(AbstractC6960j.f30342K4, true));
        } else if (c3393y.m15358r(AbstractC6960j.f30523m5)) {
            if (c3393y.m15358r(AbstractC6960j.f30530n5)) {
                this.f24001x = AbstractC0342c.m1400b(getContext(), c3393y, AbstractC6960j.f30530n5);
            }
            if (c3393y.m15358r(AbstractC6960j.f30537o5)) {
                this.f24002y = AbstractC5483n.m27248h(c3393y.m15351k(AbstractC6960j.f30537o5, -1), null);
            }
            m27569W(c3393y.m15341a(AbstractC6960j.f30523m5, false) ? 1 : 0);
            m27565S(c3393y.m15356p(AbstractC6960j.f30509k5));
        }
        m27568V(c3393y.m15346f(AbstractC6960j.f30360N4, getResources().getDimensionPixelSize(AbstractC6953c.f30125X)));
        if (c3393y.m15358r(AbstractC6960j.f30372P4)) {
            m27572Z(AbstractC5542x.m27613b(c3393y.m15351k(AbstractC6960j.f30372P4, -1)));
        }
    }

    /* JADX INFO: renamed from: E */
    private void m27530E(C3393Y c3393y) {
        if (c3393y.m15358r(AbstractC6960j.f30414W4)) {
            this.f23994q = AbstractC0342c.m1400b(getContext(), c3393y, AbstractC6960j.f30414W4);
        }
        if (c3393y.m15358r(AbstractC6960j.f30420X4)) {
            this.f23995r = AbstractC5483n.m27248h(c3393y.m15351k(AbstractC6960j.f30420X4, -1), null);
        }
        if (c3393y.m15358r(AbstractC6960j.f30408V4)) {
            m27577e0(c3393y.m15347g(AbstractC6960j.f30408V4));
        }
        this.f23993p.setContentDescription(getResources().getText(AbstractC6958h.f30234h));
        this.f23993p.setImportantForAccessibility(2);
        this.f23993p.setClickable(false);
        this.f23993p.setPressable(false);
        this.f23993p.setCheckable(false);
        this.f23993p.setFocusable(false);
    }

    /* JADX INFO: renamed from: F */
    private void m27531F(C3393Y c3393y) {
        this.f23984D.setVisibility(8);
        this.f23984D.setId(AbstractC6955e.f30177N);
        this.f23984D.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        this.f23984D.setAccessibilityLiveRegion(1);
        m27598s0(c3393y.m15354n(AbstractC6960j.f30294D5, 0));
        if (c3393y.m15358r(AbstractC6960j.f30301E5)) {
            m27600t0(c3393y.m15343c(AbstractC6960j.f30301E5));
        }
        m27596r0(c3393y.m15356p(AbstractC6960j.f30287C5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m27532O() {
        AccessibilityManager accessibilityManager;
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f23988H;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.f23987G) == null) {
            return;
        }
        accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m27533a(C5539u c5539u, View view, boolean z8) {
        CheckableImageButton checkableImageButton = c5539u.f23993p;
        AbstractC5542x.m27622k(checkableImageButton, c5539u.f23996s, checkableImageButton.getContentDescription());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m27541i() {
        if (this.f23988H == null || this.f23987G == null || !isAttachedToWindow()) {
            return;
        }
        this.f23987G.addTouchExplorationStateChangeListener(this.f23988H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public void m27542j0(AbstractC5540v abstractC5540v) {
        if (this.f23986F == null) {
            return;
        }
        if (abstractC5540v.mo27492e() != null) {
            this.f23986F.setOnFocusChangeListener(abstractC5540v.mo27492e());
        }
        if (abstractC5540v.mo27493g() != null) {
            this.f23997t.setOnFocusChangeListener(abstractC5540v.mo27493g());
        }
    }

    /* JADX INFO: renamed from: k */
    private CheckableImageButton m27543k(ViewGroup viewGroup, LayoutInflater layoutInflater, int i8) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(AbstractC6957g.f30206b, viewGroup, false);
        checkableImageButton.setId(i8);
        AbstractC5542x.m27616e(checkableImageButton);
        if (AbstractC0342c.m1404f(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    /* JADX INFO: renamed from: l */
    private void m27544l(int i8) {
        Iterator it = this.f24000w.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: u0 */
    private void m27545u0(AbstractC5540v abstractC5540v) {
        abstractC5540v.mo27355s();
        this.f23988H = abstractC5540v.mo27520h();
        m27541i();
    }

    /* JADX INFO: renamed from: v */
    private int m27546v(AbstractC5540v abstractC5540v) {
        int i8 = this.f23998u.f24009c;
        return i8 == 0 ? abstractC5540v.mo27350d() : i8;
    }

    /* JADX INFO: renamed from: v0 */
    private void m27547v0(AbstractC5540v abstractC5540v) {
        m27532O();
        this.f23988H = null;
        abstractC5540v.mo27356u();
    }

    /* JADX INFO: renamed from: w0 */
    private void m27548w0(boolean z8) {
        if (!z8 || m27591p() == null) {
            AbstractC5542x.m27612a(this.f23991n, this.f23997t, this.f24001x, this.f24002y);
            return;
        }
        Drawable drawableMutate = AbstractC0746a.m3526r(m27591p()).mutate();
        drawableMutate.setTint(this.f23991n.getErrorCurrentTextColors());
        this.f23997t.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: x0 */
    private void m27549x0() {
        this.f23992o.setVisibility((this.f23997t.getVisibility() != 0 || m27556I()) ? 8 : 0);
        setVisibility((m27555H() || m27556I() || ((this.f23983C == null || this.f23985E) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: y0 */
    private void m27550y0() {
        this.f23993p.setVisibility(m27601u() != null && this.f23991n.m27463O() && this.f23991n.m27469d0() ? 0 : 8);
        m27549x0();
        m27606z0();
        if (m27553C()) {
            return;
        }
        this.f23991n.m27473p0();
    }

    /* JADX INFO: renamed from: A */
    int m27551A() {
        return getPaddingEnd() + this.f23984D.getPaddingEnd() + ((m27555H() || m27556I()) ? this.f23997t.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f23997t.getLayoutParams()).getMarginStart() : 0);
    }

    /* JADX INFO: renamed from: B */
    TextView m27552B() {
        return this.f23984D;
    }

    /* JADX INFO: renamed from: C */
    boolean m27553C() {
        return this.f23999v != 0;
    }

    /* JADX INFO: renamed from: G */
    boolean m27554G() {
        return m27553C() && this.f23997t.isChecked();
    }

    /* JADX INFO: renamed from: H */
    boolean m27555H() {
        return this.f23992o.getVisibility() == 0 && this.f23997t.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: I */
    boolean m27556I() {
        return this.f23993p.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: J */
    void m27557J(boolean z8) {
        this.f23985E = z8;
        m27528A0();
    }

    /* JADX INFO: renamed from: K */
    void m27558K() {
        m27550y0();
        m27560M();
        m27559L();
        if (m27589o().mo27526t()) {
            m27548w0(this.f23991n.m27469d0());
        }
    }

    /* JADX INFO: renamed from: L */
    void m27559L() {
        AbstractC5542x.m27615d(this.f23991n, this.f23997t, this.f24001x);
    }

    /* JADX INFO: renamed from: M */
    void m27560M() {
        AbstractC5542x.m27615d(this.f23991n, this.f23993p, this.f23994q);
    }

    /* JADX INFO: renamed from: N */
    void m27561N(boolean z8) {
        boolean z9;
        boolean zIsActivated;
        boolean zIsChecked;
        AbstractC5540v abstractC5540vM27589o = m27589o();
        boolean z10 = true;
        if (!abstractC5540vM27589o.mo27352l() || (zIsChecked = this.f23997t.isChecked()) == abstractC5540vM27589o.mo27353m()) {
            z9 = false;
        } else {
            this.f23997t.setChecked(!zIsChecked);
            z9 = true;
        }
        if (!abstractC5540vM27589o.mo27522j() || (zIsActivated = this.f23997t.isActivated()) == abstractC5540vM27589o.mo27523k()) {
            z10 = z9;
        } else {
            m27562P(!zIsActivated);
        }
        if (z8 || z10) {
            m27559L();
        }
    }

    /* JADX INFO: renamed from: P */
    void m27562P(boolean z8) {
        this.f23997t.setActivated(z8);
    }

    /* JADX INFO: renamed from: Q */
    void m27563Q(boolean z8) {
        this.f23997t.setCheckable(z8);
    }

    /* JADX INFO: renamed from: R */
    void m27564R(int i8) {
        m27565S(i8 != 0 ? getResources().getText(i8) : null);
    }

    /* JADX INFO: renamed from: S */
    void m27565S(CharSequence charSequence) {
        if (m27587n() != charSequence) {
            this.f23997t.setContentDescription(charSequence);
            AbstractC5542x.m27622k(this.f23997t, this.f23982B, charSequence);
        }
    }

    /* JADX INFO: renamed from: T */
    void m27566T(int i8) {
        m27567U(i8 != 0 ? AbstractC6285a.m31210b(getContext(), i8) : null);
    }

    /* JADX INFO: renamed from: U */
    void m27567U(Drawable drawable) {
        this.f23997t.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC5542x.m27612a(this.f23991n, this.f23997t, this.f24001x, this.f24002y);
            m27559L();
        }
    }

    /* JADX INFO: renamed from: V */
    void m27568V(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i8 != this.f24003z) {
            this.f24003z = i8;
            AbstractC5542x.m27618g(this.f23997t, i8);
            AbstractC5542x.m27618g(this.f23993p, i8);
        }
    }

    /* JADX INFO: renamed from: W */
    void m27569W(int i8) {
        if (this.f23999v == i8) {
            return;
        }
        m27547v0(m27589o());
        int i9 = this.f23999v;
        this.f23999v = i8;
        m27544l(i9);
        m27575c0(i8 != 0);
        AbstractC5540v abstractC5540vM27589o = m27589o();
        m27566T(m27546v(abstractC5540vM27589o));
        m27563Q(abstractC5540vM27589o.mo27352l());
        if (!abstractC5540vM27589o.mo27521i(this.f23991n.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f23991n.getBoxBackgroundMode() + " is not supported by the end icon mode " + i8);
        }
        m27545u0(abstractC5540vM27589o);
        m27570X(abstractC5540vM27589o.mo27351f());
        m27564R(abstractC5540vM27589o.mo27349c());
        EditText editText = this.f23986F;
        if (editText != null) {
            abstractC5540vM27589o.mo27354n(editText);
            m27542j0(abstractC5540vM27589o);
        }
        AbstractC5542x.m27612a(this.f23991n, this.f23997t, this.f24001x, this.f24002y);
        m27561N(true);
    }

    /* JADX INFO: renamed from: X */
    void m27570X(View.OnClickListener onClickListener) {
        AbstractC5542x.m27619h(this.f23997t, onClickListener, this.f23982B);
    }

    /* JADX INFO: renamed from: Y */
    void m27571Y(View.OnLongClickListener onLongClickListener) {
        this.f23982B = onLongClickListener;
        AbstractC5542x.m27620i(this.f23997t, onLongClickListener);
    }

    /* JADX INFO: renamed from: Z */
    void m27572Z(ImageView.ScaleType scaleType) {
        this.f23981A = scaleType;
        AbstractC5542x.m27621j(this.f23997t, scaleType);
        AbstractC5542x.m27621j(this.f23993p, scaleType);
    }

    /* JADX INFO: renamed from: a0 */
    void m27573a0(ColorStateList colorStateList) {
        if (this.f24001x != colorStateList) {
            this.f24001x = colorStateList;
            AbstractC5542x.m27612a(this.f23991n, this.f23997t, colorStateList, this.f24002y);
        }
    }

    /* JADX INFO: renamed from: b0 */
    void m27574b0(PorterDuff.Mode mode) {
        if (this.f24002y != mode) {
            this.f24002y = mode;
            AbstractC5542x.m27612a(this.f23991n, this.f23997t, this.f24001x, mode);
        }
    }

    /* JADX INFO: renamed from: c0 */
    void m27575c0(boolean z8) {
        EditText editText;
        if (m27555H() != z8) {
            if (!z8 && this.f23997t.hasFocus() && (editText = this.f23986F) != null) {
                editText.requestFocus();
            }
            this.f23997t.setVisibility(z8 ? 0 : 8);
            m27549x0();
            m27606z0();
            this.f23991n.m27473p0();
        }
    }

    /* JADX INFO: renamed from: d0 */
    void m27576d0(int i8) {
        m27577e0(i8 != 0 ? AbstractC6285a.m31210b(getContext(), i8) : null);
        m27560M();
    }

    /* JADX INFO: renamed from: e0 */
    void m27577e0(Drawable drawable) {
        this.f23993p.setImageDrawable(drawable);
        m27550y0();
        AbstractC5542x.m27612a(this.f23991n, this.f23993p, this.f23994q, this.f23995r);
    }

    /* JADX INFO: renamed from: f0 */
    void m27578f0(View.OnClickListener onClickListener) {
        AbstractC5542x.m27619h(this.f23993p, onClickListener, this.f23996s);
    }

    /* JADX INFO: renamed from: g0 */
    void m27579g0(View.OnLongClickListener onLongClickListener) {
        this.f23996s = onLongClickListener;
        AbstractC5542x.m27620i(this.f23993p, onLongClickListener);
    }

    /* JADX INFO: renamed from: h0 */
    void m27580h0(ColorStateList colorStateList) {
        if (this.f23994q != colorStateList) {
            this.f23994q = colorStateList;
            AbstractC5542x.m27612a(this.f23991n, this.f23993p, colorStateList, this.f23995r);
        }
    }

    /* JADX INFO: renamed from: i0 */
    void m27581i0(PorterDuff.Mode mode) {
        if (this.f23995r != mode) {
            this.f23995r = mode;
            AbstractC5542x.m27612a(this.f23991n, this.f23993p, this.f23994q, mode);
        }
    }

    /* JADX INFO: renamed from: j */
    void m27582j() {
        this.f23997t.performClick();
        this.f23997t.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: renamed from: k0 */
    void m27583k0(int i8) {
        m27584l0(i8 != 0 ? getResources().getText(i8) : null);
    }

    /* JADX INFO: renamed from: l0 */
    void m27584l0(CharSequence charSequence) {
        this.f23997t.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: m */
    CheckableImageButton m27585m() {
        if (m27556I()) {
            return this.f23993p;
        }
        if (m27553C() && m27555H()) {
            return this.f23997t;
        }
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    void m27586m0(int i8) {
        m27588n0(i8 != 0 ? AbstractC6285a.m31210b(getContext(), i8) : null);
    }

    /* JADX INFO: renamed from: n */
    CharSequence m27587n() {
        return this.f23997t.getContentDescription();
    }

    /* JADX INFO: renamed from: n0 */
    void m27588n0(Drawable drawable) {
        this.f23997t.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: o */
    AbstractC5540v m27589o() {
        return this.f23998u.m27609c(this.f23999v);
    }

    /* JADX INFO: renamed from: o0 */
    void m27590o0(boolean z8) {
        if (z8 && this.f23999v != 1) {
            m27569W(1);
        } else {
            if (z8) {
                return;
            }
            m27569W(0);
        }
    }

    /* JADX INFO: renamed from: p */
    Drawable m27591p() {
        return this.f23997t.getDrawable();
    }

    /* JADX INFO: renamed from: p0 */
    void m27592p0(ColorStateList colorStateList) {
        this.f24001x = colorStateList;
        AbstractC5542x.m27612a(this.f23991n, this.f23997t, colorStateList, this.f24002y);
    }

    /* JADX INFO: renamed from: q */
    int m27593q() {
        return this.f24003z;
    }

    /* JADX INFO: renamed from: q0 */
    void m27594q0(PorterDuff.Mode mode) {
        this.f24002y = mode;
        AbstractC5542x.m27612a(this.f23991n, this.f23997t, this.f24001x, mode);
    }

    /* JADX INFO: renamed from: r */
    int m27595r() {
        return this.f23999v;
    }

    /* JADX INFO: renamed from: r0 */
    void m27596r0(CharSequence charSequence) {
        this.f23983C = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f23984D.setText(charSequence);
        m27528A0();
    }

    /* JADX INFO: renamed from: s */
    ImageView.ScaleType m27597s() {
        return this.f23981A;
    }

    /* JADX INFO: renamed from: s0 */
    void m27598s0(int i8) {
        AbstractC3486g.m15991m(this.f23984D, i8);
    }

    /* JADX INFO: renamed from: t */
    CheckableImageButton m27599t() {
        return this.f23997t;
    }

    /* JADX INFO: renamed from: t0 */
    void m27600t0(ColorStateList colorStateList) {
        this.f23984D.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: u */
    Drawable m27601u() {
        return this.f23993p.getDrawable();
    }

    /* JADX INFO: renamed from: w */
    CharSequence m27602w() {
        return this.f23997t.getContentDescription();
    }

    /* JADX INFO: renamed from: x */
    Drawable m27603x() {
        return this.f23997t.getDrawable();
    }

    /* JADX INFO: renamed from: y */
    CharSequence m27604y() {
        return this.f23983C;
    }

    /* JADX INFO: renamed from: z */
    ColorStateList m27605z() {
        return this.f23984D.getTextColors();
    }

    /* JADX INFO: renamed from: z0 */
    void m27606z0() {
        if (this.f23991n.f23912r == null) {
            return;
        }
        this.f23984D.setPaddingRelative(getContext().getResources().getDimensionPixelSize(AbstractC6953c.f30107F), this.f23991n.f23912r.getPaddingTop(), (m27555H() || m27556I()) ? 0 : this.f23991n.f23912r.getPaddingEnd(), this.f23991n.f23912r.getPaddingBottom());
    }
}
