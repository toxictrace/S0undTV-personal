package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AbstractC3366J;
import androidx.appcompat.widget.C3345A;
import androidx.appcompat.widget.C3393Y;
import androidx.appcompat.widget.C3413j;
import androidx.core.widget.AbstractC3486g;
import androidx.transition.AbstractC4169t;
import androidx.transition.C4152c;
import com.google.android.material.internal.AbstractC5471b;
import com.google.android.material.internal.AbstractC5480k;
import com.google.android.material.internal.AbstractC5483n;
import com.google.android.material.internal.C5470a;
import com.google.android.material.internal.C5476g;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.InterfaceC5477h;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p023C4.AbstractC0264d;
import p027D.AbstractC0274b;
import p032D4.AbstractC0342c;
import p059G4.C0718h;
import p059G4.C0723m;
import p063H.AbstractC0746a;
import p077I4.AbstractC1137a;
import p117N.C1672a;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p189V.AbstractC2569a;
import p297g.AbstractC6152a;
import p297g.AbstractC6159h;
import p317i.AbstractC6285a;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6952b;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6955e;
import p395q4.AbstractC6958h;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;
import p404r4.AbstractC7133a;
import p458x4.AbstractC7778a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: Q0 */
    private static final int f23850Q0 = AbstractC6959i.f30256d;

    /* JADX INFO: renamed from: R0 */
    private static final int[][] f23851R0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A */
    private boolean f23852A;

    /* JADX INFO: renamed from: A0 */
    private int f23853A0;

    /* JADX INFO: renamed from: B */
    private InterfaceC5516f f23854B;

    /* JADX INFO: renamed from: B0 */
    private ColorStateList f23855B0;

    /* JADX INFO: renamed from: C */
    private TextView f23856C;

    /* JADX INFO: renamed from: C0 */
    private int f23857C0;

    /* JADX INFO: renamed from: D */
    private int f23858D;

    /* JADX INFO: renamed from: D0 */
    private int f23859D0;

    /* JADX INFO: renamed from: E */
    private int f23860E;

    /* JADX INFO: renamed from: E0 */
    private int f23861E0;

    /* JADX INFO: renamed from: F */
    private CharSequence f23862F;

    /* JADX INFO: renamed from: F0 */
    private int f23863F0;

    /* JADX INFO: renamed from: G */
    private boolean f23864G;

    /* JADX INFO: renamed from: G0 */
    private int f23865G0;

    /* JADX INFO: renamed from: H */
    private TextView f23866H;

    /* JADX INFO: renamed from: H0 */
    int f23867H0;

    /* JADX INFO: renamed from: I */
    private ColorStateList f23868I;

    /* JADX INFO: renamed from: I0 */
    private boolean f23869I0;

    /* JADX INFO: renamed from: J */
    private int f23870J;

    /* JADX INFO: renamed from: J0 */
    final C5470a f23871J0;

    /* JADX INFO: renamed from: K */
    private C4152c f23872K;

    /* JADX INFO: renamed from: K0 */
    private boolean f23873K0;

    /* JADX INFO: renamed from: L */
    private C4152c f23874L;

    /* JADX INFO: renamed from: L0 */
    private boolean f23875L0;

    /* JADX INFO: renamed from: M */
    private ColorStateList f23876M;

    /* JADX INFO: renamed from: M0 */
    private ValueAnimator f23877M0;

    /* JADX INFO: renamed from: N */
    private ColorStateList f23878N;

    /* JADX INFO: renamed from: N0 */
    private boolean f23879N0;

    /* JADX INFO: renamed from: O */
    private ColorStateList f23880O;

    /* JADX INFO: renamed from: O0 */
    private boolean f23881O0;

    /* JADX INFO: renamed from: P */
    private ColorStateList f23882P;

    /* JADX INFO: renamed from: P0 */
    private boolean f23883P0;

    /* JADX INFO: renamed from: Q */
    private boolean f23884Q;

    /* JADX INFO: renamed from: R */
    private CharSequence f23885R;

    /* JADX INFO: renamed from: S */
    private boolean f23886S;

    /* JADX INFO: renamed from: T */
    private C0718h f23887T;

    /* JADX INFO: renamed from: U */
    private C0718h f23888U;

    /* JADX INFO: renamed from: V */
    private StateListDrawable f23889V;

    /* JADX INFO: renamed from: W */
    private boolean f23890W;

    /* JADX INFO: renamed from: a0 */
    private C0718h f23891a0;

    /* JADX INFO: renamed from: b0 */
    private C0718h f23892b0;

    /* JADX INFO: renamed from: c0 */
    private C0723m f23893c0;

    /* JADX INFO: renamed from: d0 */
    private boolean f23894d0;

    /* JADX INFO: renamed from: e0 */
    private final int f23895e0;

    /* JADX INFO: renamed from: f0 */
    private int f23896f0;

    /* JADX INFO: renamed from: g0 */
    private int f23897g0;

    /* JADX INFO: renamed from: h0 */
    private int f23898h0;

    /* JADX INFO: renamed from: i0 */
    private int f23899i0;

    /* JADX INFO: renamed from: j0 */
    private int f23900j0;

    /* JADX INFO: renamed from: k0 */
    private int f23901k0;

    /* JADX INFO: renamed from: l0 */
    private int f23902l0;

    /* JADX INFO: renamed from: m0 */
    private final Rect f23903m0;

    /* JADX INFO: renamed from: n */
    private final FrameLayout f23904n;

    /* JADX INFO: renamed from: n0 */
    private final Rect f23905n0;

    /* JADX INFO: renamed from: o */
    private final C5500D f23906o;

    /* JADX INFO: renamed from: o0 */
    private final RectF f23907o0;

    /* JADX INFO: renamed from: p */
    private final C5539u f23908p;

    /* JADX INFO: renamed from: p0 */
    private Typeface f23909p0;

    /* JADX INFO: renamed from: q */
    private final int f23910q;

    /* JADX INFO: renamed from: q0 */
    private Drawable f23911q0;

    /* JADX INFO: renamed from: r */
    EditText f23912r;

    /* JADX INFO: renamed from: r0 */
    private int f23913r0;

    /* JADX INFO: renamed from: s */
    private CharSequence f23914s;

    /* JADX INFO: renamed from: s0 */
    private final LinkedHashSet f23915s0;

    /* JADX INFO: renamed from: t */
    private int f23916t;

    /* JADX INFO: renamed from: t0 */
    private Drawable f23917t0;

    /* JADX INFO: renamed from: u */
    private int f23918u;

    /* JADX INFO: renamed from: u0 */
    private int f23919u0;

    /* JADX INFO: renamed from: v */
    private int f23920v;

    /* JADX INFO: renamed from: v0 */
    private Drawable f23921v0;

    /* JADX INFO: renamed from: w */
    private int f23922w;

    /* JADX INFO: renamed from: w0 */
    private ColorStateList f23923w0;

    /* JADX INFO: renamed from: x */
    private final C5543y f23924x;

    /* JADX INFO: renamed from: x0 */
    private ColorStateList f23925x0;

    /* JADX INFO: renamed from: y */
    boolean f23926y;

    /* JADX INFO: renamed from: y0 */
    private int f23927y0;

    /* JADX INFO: renamed from: z */
    private int f23928z;

    /* JADX INFO: renamed from: z0 */
    private int f23929z0;

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5512b extends C1882a {
        C5512b() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            c2031y.m9542Q0(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC5513c implements Runnable {
        RunnableC5513c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f23908p.m27582j();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5514d implements ValueAnimator.AnimatorUpdateListener {
        C5514d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f23871J0.m27172j0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C5515e extends C1882a {

        /* JADX INFO: renamed from: d */
        private final TextInputLayout f23936d;

        public C5515e(TextInputLayout textInputLayout) {
            this.f23936d = textInputLayout;
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            EditText editText = this.f23936d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f23936d.getHint();
            CharSequence helperText = this.f23936d.getHelperText();
            CharSequence error = this.f23936d.getError();
            CharSequence placeholderText = this.f23936d.getPlaceholderText();
            int counterMaxLength = this.f23936d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f23936d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zM27465Q = this.f23936d.m27465Q();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z8 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            if (!TextUtils.isEmpty(helperText) && this.f23936d.f23924x.m27664u()) {
                if (TextUtils.isEmpty(string)) {
                    string = helperText.toString();
                } else {
                    string = string + ", " + ((Object) helperText);
                }
            }
            this.f23936d.f23906o.m27362B(c2031y);
            if (!zIsEmpty) {
                c2031y.m9538O0(text);
            } else if (!TextUtils.isEmpty(string)) {
                c2031y.m9538O0(string);
                if (!zM27465Q && placeholderText != null) {
                    c2031y.m9538O0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c2031y.m9538O0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    c2031y.m9515B0(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    c2031y.m9538O0(string);
                }
                c2031y.m9532L0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c2031y.m9518D0(counterMaxLength);
            if (z8) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                c2031y.m9586w0(error);
            }
            this.f23936d.f23908p.m27589o().mo27524o(view, c2031y);
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: h */
        public void mo8954h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo8954h(view, accessibilityEvent);
            this.f23936d.f23908p.m27589o().mo27525p(view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC5516f {
        /* JADX INFO: renamed from: a */
        int mo27394a(Editable editable);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC5517g {
        /* JADX INFO: renamed from: a */
        void mo27477a(TextInputLayout textInputLayout);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C5518h extends AbstractC2569a {
        public static final Parcelable.Creator<C5518h> CREATOR = new a();

        /* JADX INFO: renamed from: p */
        CharSequence f23937p;

        /* JADX INFO: renamed from: q */
        boolean f23938q;

        /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$h$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5518h createFromParcel(Parcel parcel) {
                return new C5518h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5518h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5518h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5518h[] newArray(int i8) {
                return new C5518h[i8];
            }
        }

        C5518h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f23937p) + "}";
        }

        @Override // p189V.AbstractC2569a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            TextUtils.writeToParcel(this.f23937p, parcel, i8);
            parcel.writeInt(this.f23938q ? 1 : 0);
        }

        C5518h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f23937p = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f23938q = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6951a.f30068J);
    }

    /* JADX INFO: renamed from: A */
    private void m27396A(boolean z8) {
        ValueAnimator valueAnimator = this.f23877M0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f23877M0.cancel();
        }
        if (z8 && this.f23875L0) {
            m27472m(1.0f);
        } else {
            this.f23871J0.m27172j0(1.0f);
        }
        this.f23869I0 = false;
        if (m27400C()) {
            m27415W();
        }
        m27460z0();
        this.f23906o.m27373m(false);
        this.f23908p.m27557J(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public void m27397A0(Editable editable) {
        if (this.f23854B.mo27394a(editable) != 0 || this.f23869I0) {
            m27410M();
        } else {
            m27429g0();
        }
    }

    /* JADX INFO: renamed from: B */
    private C4152c m27398B() {
        C4152c c4152c = new C4152c();
        c4152c.mo21826c0(AbstractC0264d.m1116f(getContext(), AbstractC6951a.f30094y, 87));
        c4152c.mo21829e0(AbstractC0264d.m1117g(getContext(), AbstractC6951a.f30062D, AbstractC7133a.f31091a));
        return c4152c;
    }

    /* JADX INFO: renamed from: B0 */
    private void m27399B0(boolean z8, boolean z9) {
        int defaultColor = this.f23855B0.getDefaultColor();
        int colorForState = this.f23855B0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f23855B0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z8) {
            this.f23901k0 = colorForState2;
        } else if (z9) {
            this.f23901k0 = colorForState;
        } else {
            this.f23901k0 = defaultColor;
        }
    }

    /* JADX INFO: renamed from: C */
    private boolean m27400C() {
        return this.f23884Q && !TextUtils.isEmpty(this.f23885R) && (this.f23887T instanceof AbstractC5526h);
    }

    /* JADX INFO: renamed from: D */
    private void m27401D() {
        Iterator it = this.f23915s0.iterator();
        while (it.hasNext()) {
            ((InterfaceC5517g) it.next()).mo27477a(this);
        }
    }

    /* JADX INFO: renamed from: E */
    private void m27402E(Canvas canvas) {
        C0718h c0718h;
        if (this.f23892b0 == null || (c0718h = this.f23891a0) == null) {
            return;
        }
        c0718h.draw(canvas);
        if (this.f23912r.isFocused()) {
            Rect bounds = this.f23892b0.getBounds();
            Rect bounds2 = this.f23891a0.getBounds();
            float fM27152B = this.f23871J0.m27152B();
            int iCenterX = bounds2.centerX();
            bounds.left = AbstractC7133a.m33631c(iCenterX, bounds2.left, fM27152B);
            bounds.right = AbstractC7133a.m33631c(iCenterX, bounds2.right, fM27152B);
            this.f23892b0.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m27403F(Canvas canvas) {
        if (this.f23884Q) {
            this.f23871J0.m27173k(canvas);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m27404G(boolean z8) {
        ValueAnimator valueAnimator = this.f23877M0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f23877M0.cancel();
        }
        if (z8 && this.f23875L0) {
            m27472m(0.0f);
        } else {
            this.f23871J0.m27172j0(0.0f);
        }
        if (m27400C() && ((AbstractC5526h) this.f23887T).m27500y0()) {
            m27459z();
        }
        this.f23869I0 = true;
        m27410M();
        this.f23906o.m27373m(true);
        this.f23908p.m27557J(true);
    }

    /* JADX INFO: renamed from: H */
    private C0718h m27405H(boolean z8) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(AbstractC6953c.f30126Y);
        float f9 = z8 ? dimensionPixelOffset : 0.0f;
        float dimensionPixelOffset2 = getResources().getDimensionPixelOffset(AbstractC6953c.f30147p);
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(AbstractC6953c.f30121T);
        C0723m c0723mM3326m = C0723m.m3278f().m3320C(f9).m3324G(f9).m3333u(dimensionPixelOffset).m3337y(dimensionPixelOffset).m3326m();
        C0718h c0718hM3213s = C0718h.m3213s(getContext(), dimensionPixelOffset2, null);
        c0718hM3213s.setShapeAppearanceModel(c0723mM3326m);
        c0718hM3213s.m3244g0(0, dimensionPixelOffset3, 0, dimensionPixelOffset3);
        return c0718hM3213s;
    }

    /* JADX INFO: renamed from: I */
    private static Drawable m27406I(C0718h c0718h, int i8, int i9, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{AbstractC7778a.m36090j(i9, i8, 0.1f), i8}), c0718h, c0718h);
    }

    /* JADX INFO: renamed from: J */
    private int m27407J(int i8, boolean z8) {
        int compoundPaddingLeft;
        if (z8 || getPrefixText() == null) {
            compoundPaddingLeft = (!z8 || getSuffixText() == null) ? this.f23912r.getCompoundPaddingLeft() : this.f23908p.m27551A();
        } else {
            compoundPaddingLeft = this.f23906o.m27366d();
        }
        return i8 + compoundPaddingLeft;
    }

    /* JADX INFO: renamed from: K */
    private int m27408K(int i8, boolean z8) {
        int compoundPaddingRight;
        if (z8 || getSuffixText() == null) {
            compoundPaddingRight = (!z8 || getPrefixText() == null) ? this.f23912r.getCompoundPaddingRight() : this.f23906o.m27366d();
        } else {
            compoundPaddingRight = this.f23908p.m27551A();
        }
        return i8 - compoundPaddingRight;
    }

    /* JADX INFO: renamed from: L */
    private static Drawable m27409L(Context context, C0718h c0718h, int i8, int[][] iArr) {
        int iM36083c = AbstractC7778a.m36083c(context, AbstractC6951a.f30074e, "TextInputLayout");
        C0718h c0718h2 = new C0718h(c0718h.m3229I());
        int iM36090j = AbstractC7778a.m36090j(i8, iM36083c, 0.1f);
        c0718h2.m3241d0(new ColorStateList(iArr, new int[]{iM36090j, 0}));
        c0718h2.setTint(iM36083c);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM36090j, iM36083c});
        C0718h c0718h3 = new C0718h(c0718h.m3229I());
        c0718h3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c0718h2, c0718h3), c0718h});
    }

    /* JADX INFO: renamed from: M */
    private void m27410M() {
        TextView textView = this.f23866H;
        if (textView == null || !this.f23864G) {
            return;
        }
        textView.setText((CharSequence) null);
        AbstractC4169t.m21852a(this.f23904n, this.f23874L);
        this.f23866H.setVisibility(4);
    }

    /* JADX INFO: renamed from: R */
    private boolean m27411R() {
        return getHintMaxLines() == 1;
    }

    /* JADX INFO: renamed from: S */
    private boolean m27412S() {
        if (m27469d0()) {
            return true;
        }
        return this.f23856C != null && this.f23852A;
    }

    /* JADX INFO: renamed from: U */
    private boolean m27413U() {
        return this.f23896f0 == 1 && this.f23912r.getMinLines() <= 1;
    }

    /* JADX INFO: renamed from: V */
    private void m27414V() {
        m27444q();
        m27475s0();
        m27461C0();
        m27431h0();
        m27437l();
        if (this.f23896f0 != 0) {
            m27453v0();
        }
        m27421b0();
    }

    /* JADX INFO: renamed from: W */
    private void m27415W() {
        if (m27400C()) {
            RectF rectF = this.f23907o0;
            this.f23871J0.m27179o(rectF, this.f23912r.getWidth(), this.f23912r.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            m27443p(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f23898h0);
            rectF.top = 0.0f;
            ((AbstractC5526h) this.f23887T).m27499B0(rectF);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m27416X() {
        if (!m27400C() || this.f23869I0) {
            return;
        }
        m27459z();
        m27415W();
    }

    /* JADX INFO: renamed from: Y */
    private static void m27417Y(ViewGroup viewGroup, boolean z8) {
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            childAt.setEnabled(z8);
            if (childAt instanceof ViewGroup) {
                m27417Y((ViewGroup) childAt, z8);
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m27419a0() {
        TextView textView = this.f23866H;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m27421b0() {
        EditText editText = this.f23912r;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i8 = this.f23896f0;
                if (i8 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i8 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m27422c(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m27425e0() {
        return (this.f23908p.m27556I() || ((this.f23908p.m27553C() && m27462N()) || this.f23908p.m27604y() != null)) && this.f23908p.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m27427f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f23906o.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: g0 */
    private void m27429g0() {
        if (this.f23866H == null || !this.f23864G || TextUtils.isEmpty(this.f23862F)) {
            return;
        }
        this.f23866H.setText(this.f23862F);
        AbstractC4169t.m21852a(this.f23904n, this.f23872K);
        this.f23866H.setVisibility(0);
        this.f23866H.bringToFront();
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f23912r;
        if (!(editText instanceof AutoCompleteTextView) || AbstractC5536r.m27527a(editText)) {
            return this.f23887T;
        }
        int iM36084d = AbstractC7778a.m36084d(this.f23912r, AbstractC6152a.f27384k);
        int i8 = this.f23896f0;
        if (i8 == 2) {
            return m27409L(getContext(), this.f23887T, iM36084d, f23851R0);
        }
        if (i8 == 1) {
            return m27406I(this.f23887T, this.f23902l0, iM36084d, f23851R0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f23889V == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f23889V = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f23889V.addState(new int[0], m27405H(false));
        }
        return this.f23889V;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f23888U == null) {
            this.f23888U = m27405H(true);
        }
        return this.f23888U;
    }

    /* JADX INFO: renamed from: h0 */
    private void m27431h0() {
        if (this.f23896f0 == 1) {
            if (AbstractC0342c.m1405g(getContext())) {
                this.f23897g0 = getResources().getDimensionPixelSize(AbstractC6953c.f30103B);
            } else if (AbstractC0342c.m1404f(getContext())) {
                this.f23897g0 = getResources().getDimensionPixelSize(AbstractC6953c.f30102A);
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m27433i0(Rect rect) {
        C0718h c0718h = this.f23891a0;
        if (c0718h != null) {
            int i8 = rect.bottom;
            c0718h.setBounds(rect.left, i8 - this.f23899i0, rect.right, i8);
        }
        C0718h c0718h2 = this.f23892b0;
        if (c0718h2 != null) {
            int i9 = rect.bottom;
            c0718h2.setBounds(rect.left, i9 - this.f23900j0, rect.right, i9);
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m27434j0(int i8) {
        this.f23871J0.m27184s0(i8);
        Rect rect = this.f23903m0;
        AbstractC5471b.m27190a(this, this.f23912r, rect);
        this.f23871J0.m27159S(m27447s(rect));
        m27453v0();
        m27437l();
        m27449t0(i8);
    }

    /* JADX INFO: renamed from: k */
    private void m27435k() {
        TextView textView = this.f23866H;
        if (textView != null) {
            this.f23904n.addView(textView);
            this.f23866H.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: k0 */
    private void m27436k0() {
        if (this.f23856C != null) {
            EditText editText = this.f23912r;
            m27471l0(editText == null ? null : editText.getText());
        }
    }

    /* JADX INFO: renamed from: l */
    private void m27437l() {
        if (this.f23912r == null || this.f23896f0 != 1) {
            return;
        }
        if (!m27411R()) {
            EditText editText = this.f23912r;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.f23871J0.m27183q() + this.f23910q), this.f23912r.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC6953c.f30154w));
        } else if (AbstractC0342c.m1405g(getContext())) {
            EditText editText2 = this.f23912r;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(AbstractC6953c.f30157z), this.f23912r.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC6953c.f30156y));
        } else if (AbstractC0342c.m1404f(getContext())) {
            EditText editText3 = this.f23912r;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(AbstractC6953c.f30155x), this.f23912r.getPaddingEnd(), getResources().getDimensionPixelSize(AbstractC6953c.f30154w));
        }
    }

    /* JADX INFO: renamed from: m0 */
    private static void m27438m0(Context context, TextView textView, int i8, int i9, boolean z8) {
        textView.setContentDescription(context.getString(z8 ? AbstractC6958h.f30231e : AbstractC6958h.f30230d, Integer.valueOf(i8), Integer.valueOf(i9)));
    }

    /* JADX INFO: renamed from: n */
    private void m27439n() {
        C0718h c0718h = this.f23887T;
        if (c0718h == null) {
            return;
        }
        C0723m c0723mM3229I = c0718h.m3229I();
        C0723m c0723m = this.f23893c0;
        if (c0723mM3229I != c0723m) {
            this.f23887T.setShapeAppearanceModel(c0723m);
        }
        if (m27455x()) {
            this.f23887T.m3247k0(this.f23898h0, this.f23901k0);
        }
        int iM27445r = m27445r();
        this.f23902l0 = iM27445r;
        this.f23887T.m3241d0(ColorStateList.valueOf(iM27445r));
        m27441o();
        m27475s0();
    }

    /* JADX INFO: renamed from: n0 */
    private void m27440n0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f23856C;
        if (textView != null) {
            m27468c0(textView, this.f23852A ? this.f23858D : this.f23860E);
            if (!this.f23852A && (colorStateList2 = this.f23876M) != null) {
                this.f23856C.setTextColor(colorStateList2);
            }
            if (!this.f23852A || (colorStateList = this.f23878N) == null) {
                return;
            }
            this.f23856C.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m27441o() {
        if (this.f23891a0 == null || this.f23892b0 == null) {
            return;
        }
        if (m27457y()) {
            this.f23891a0.m3241d0(this.f23912r.isFocused() ? ColorStateList.valueOf(this.f23927y0) : ColorStateList.valueOf(this.f23901k0));
            this.f23892b0.m3241d0(ColorStateList.valueOf(this.f23901k0));
        }
        invalidate();
    }

    /* JADX INFO: renamed from: o0 */
    private void m27442o0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListM36087g = this.f23880O;
        if (colorStateListM36087g == null) {
            colorStateListM36087g = AbstractC7778a.m36087g(getContext(), AbstractC6152a.f27383j);
        }
        EditText editText = this.f23912r;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = AbstractC0746a.m3526r(this.f23912r.getTextCursorDrawable()).mutate();
        if (m27412S() && (colorStateList = this.f23882P) != null) {
            colorStateListM36087g = colorStateList;
        }
        drawableMutate.setTintList(colorStateListM36087g);
    }

    /* JADX INFO: renamed from: p */
    private void m27443p(RectF rectF) {
        float f9 = rectF.left;
        int i8 = this.f23895e0;
        rectF.left = f9 - i8;
        rectF.right += i8;
    }

    /* JADX INFO: renamed from: q */
    private void m27444q() {
        int i8 = this.f23896f0;
        if (i8 == 0) {
            this.f23887T = null;
            this.f23891a0 = null;
            this.f23892b0 = null;
            return;
        }
        if (i8 == 1) {
            this.f23887T = new C0718h(this.f23893c0);
            this.f23891a0 = new C0718h();
            this.f23892b0 = new C0718h();
        } else {
            if (i8 != 2) {
                throw new IllegalArgumentException(this.f23896f0 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f23884Q || (this.f23887T instanceof AbstractC5526h)) {
                this.f23887T = new C0718h(this.f23893c0);
            } else {
                this.f23887T = AbstractC5526h.m27496w0(this.f23893c0);
            }
            this.f23891a0 = null;
            this.f23892b0 = null;
        }
    }

    /* JADX INFO: renamed from: r */
    private int m27445r() {
        return this.f23896f0 == 1 ? AbstractC7778a.m36089i(AbstractC7778a.m36085e(this, AbstractC6951a.f30074e, 0), this.f23902l0) : this.f23902l0;
    }

    /* JADX INFO: renamed from: r0 */
    private void m27446r0() {
        this.f23912r.setBackground(getEditTextBoxBackground());
    }

    /* JADX INFO: renamed from: s */
    private Rect m27447s(Rect rect) {
        if (this.f23912r == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f23905n0;
        boolean zM27247g = AbstractC5483n.m27247g(this);
        rect2.bottom = rect.bottom;
        int i8 = this.f23896f0;
        if (i8 == 1) {
            rect2.left = m27407J(rect.left, zM27247g);
            rect2.top = rect.top + this.f23897g0;
            rect2.right = m27408K(rect.right, zM27247g);
            return rect2;
        }
        if (i8 != 2) {
            rect2.left = m27407J(rect.left, zM27247g);
            rect2.top = getPaddingTop();
            rect2.right = m27408K(rect.right, zM27247g);
            return rect2;
        }
        rect2.left = rect.left + this.f23912r.getPaddingLeft();
        rect2.top = rect.top - m27454w();
        rect2.right = rect.right - this.f23912r.getPaddingRight();
        return rect2;
    }

    private void setEditText(EditText editText) {
        if (this.f23912r != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f23912r = editText;
        int i8 = this.f23916t;
        if (i8 != -1) {
            setMinEms(i8);
        } else {
            setMinWidth(this.f23920v);
        }
        int i9 = this.f23918u;
        if (i9 != -1) {
            setMaxEms(i9);
        } else {
            setMaxWidth(this.f23922w);
        }
        this.f23890W = false;
        m27414V();
        setTextInputAccessibilityDelegate(new C5515e(this));
        this.f23871J0.m27182p0(this.f23912r.getTypeface());
        this.f23871J0.m27171h0(this.f23912r.getTextSize());
        this.f23871J0.m27168d0(this.f23912r.getLetterSpacing());
        int gravity = this.f23912r.getGravity();
        this.f23871J0.m27163X((gravity & (-113)) | 48);
        this.f23871J0.m27170g0(gravity);
        this.f23867H0 = editText.getMinimumHeight();
        this.f23912r.addTextChangedListener(new C5511a(editText));
        if (this.f23923w0 == null) {
            this.f23923w0 = this.f23912r.getHintTextColors();
        }
        if (this.f23884Q) {
            if (TextUtils.isEmpty(this.f23885R)) {
                CharSequence hint = this.f23912r.getHint();
                this.f23914s = hint;
                setHint(hint);
                this.f23912r.setHint((CharSequence) null);
            }
            this.f23886S = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m27442o0();
        }
        if (this.f23856C != null) {
            m27471l0(this.f23912r.getText());
        }
        m27474q0();
        this.f23924x.m27654e();
        this.f23906o.bringToFront();
        this.f23908p.bringToFront();
        m27401D();
        this.f23908p.m27606z0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m27456x0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f23885R)) {
            return;
        }
        this.f23885R = charSequence;
        this.f23871J0.m27178n0(charSequence);
        if (this.f23869I0) {
            return;
        }
        m27415W();
    }

    private void setPlaceholderTextEnabled(boolean z8) {
        if (this.f23864G == z8) {
            return;
        }
        if (z8) {
            m27435k();
        } else {
            m27419a0();
            this.f23866H = null;
        }
        this.f23864G = z8;
    }

    /* JADX INFO: renamed from: t */
    private int m27448t(Rect rect, Rect rect2, float f9) {
        return m27413U() ? (int) (rect2.top + f9) : rect.bottom - this.f23912r.getCompoundPaddingBottom();
    }

    /* JADX INFO: renamed from: t0 */
    private void m27449t0(int i8) {
        if (this.f23912r == null) {
            return;
        }
        float fM27189z = this.f23871J0.m27189z();
        float height = 0.0f;
        if (this.f23862F != null) {
            TextPaint textPaint = new TextPaint(129);
            textPaint.set(this.f23866H.getPaint());
            textPaint.setTextSize(this.f23866H.getTextSize());
            textPaint.setTypeface(this.f23866H.getTypeface());
            textPaint.setLetterSpacing(this.f23866H.getLetterSpacing());
            StaticLayout staticLayoutM27204a = C5476g.m27203b(this.f23862F, textPaint, i8).m27209g(getLayoutDirection() == 1).m27208f(true).m27210h(this.f23866H.getLineSpacingExtra(), this.f23866H.getLineSpacingMultiplier()).m27212j(new InterfaceC5477h() { // from class: com.google.android.material.textfield.N
                @Override // com.google.android.material.internal.InterfaceC5477h
                /* JADX INFO: renamed from: a */
                public final void mo27213a(StaticLayout.Builder builder) {
                    builder.setBreakStrategy(this.f23847a.f23866H.getBreakStrategy());
                }
            }).m27204a();
            if (this.f23896f0 == 1) {
                height = this.f23910q + this.f23871J0.m27183q() + this.f23897g0;
            }
            height += staticLayoutM27204a.getHeight();
        }
        float fMax = Math.max(fM27189z, height);
        if (this.f23912r.getMeasuredHeight() < fMax) {
            this.f23912r.setMinimumHeight(Math.round(fMax));
        }
    }

    /* JADX INFO: renamed from: u */
    private int m27450u(Rect rect, float f9) {
        if (m27413U()) {
            return (int) (rect.centerY() - (f9 / 2.0f));
        }
        return (rect.top + this.f23912r.getCompoundPaddingTop()) - ((this.f23896f0 != 0 || m27411R()) ? 0 : (int) (this.f23871J0.m27151A() / 2.0f));
    }

    /* JADX INFO: renamed from: u0 */
    private boolean m27451u0() {
        int iMax;
        if (this.f23912r == null || this.f23912r.getMeasuredHeight() >= (iMax = Math.max(this.f23908p.getMeasuredHeight(), this.f23906o.getMeasuredHeight()))) {
            return false;
        }
        this.f23912r.setMinimumHeight(iMax);
        return true;
    }

    /* JADX INFO: renamed from: v */
    private Rect m27452v(Rect rect) {
        if (this.f23912r == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f23905n0;
        float fM27151A = m27411R() ? this.f23871J0.m27151A() : this.f23871J0.m27188y() * this.f23871J0.m27186w();
        rect2.left = rect.left + this.f23912r.getCompoundPaddingLeft();
        rect2.top = m27450u(rect, fM27151A);
        rect2.right = rect.right - this.f23912r.getCompoundPaddingRight();
        rect2.bottom = m27448t(rect, rect2, fM27151A);
        return rect2;
    }

    /* JADX INFO: renamed from: v0 */
    private void m27453v0() {
        if (this.f23896f0 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f23904n.getLayoutParams();
            int iM27454w = m27454w();
            if (iM27454w != layoutParams.topMargin) {
                layoutParams.topMargin = iM27454w;
                this.f23904n.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private int m27454w() {
        if (!this.f23884Q) {
            return 0;
        }
        int i8 = this.f23896f0;
        if (i8 == 0) {
            return (int) this.f23871J0.m27183q();
        }
        if (i8 != 2) {
            return 0;
        }
        return m27411R() ? (int) (this.f23871J0.m27183q() / 2.0f) : Math.max(0, (int) (this.f23871J0.m27183q() - (this.f23871J0.m27177n() / 2.0f)));
    }

    /* JADX INFO: renamed from: x */
    private boolean m27455x() {
        return this.f23896f0 == 2 && m27457y();
    }

    /* JADX INFO: renamed from: x0 */
    private void m27456x0(boolean z8, boolean z9) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f23912r;
        boolean z10 = false;
        boolean z11 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f23912r;
        if (editText2 != null && editText2.hasFocus()) {
            z10 = true;
        }
        ColorStateList colorStateList2 = this.f23923w0;
        if (colorStateList2 != null) {
            this.f23871J0.m27157Q(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f23923w0;
            this.f23871J0.m27157Q(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f23865G0) : this.f23865G0));
        } else if (m27469d0()) {
            this.f23871J0.m27157Q(this.f23924x.m27661q());
        } else if (this.f23852A && (textView = this.f23856C) != null) {
            this.f23871J0.m27157Q(textView.getTextColors());
        } else if (z10 && (colorStateList = this.f23925x0) != null) {
            this.f23871J0.m27162W(colorStateList);
        }
        if (z11 || !this.f23873K0 || (isEnabled() && z10)) {
            if (z9 || this.f23869I0) {
                m27396A(z8);
                return;
            }
            return;
        }
        if (z9 || !this.f23869I0) {
            m27404G(z8);
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m27457y() {
        return this.f23898h0 > -1 && this.f23901k0 != 0;
    }

    /* JADX INFO: renamed from: y0 */
    private void m27458y0() {
        EditText editText;
        if (this.f23866H == null || (editText = this.f23912r) == null) {
            return;
        }
        this.f23866H.setGravity(editText.getGravity());
        this.f23866H.setPadding(this.f23912r.getCompoundPaddingLeft(), this.f23912r.getCompoundPaddingTop(), this.f23912r.getCompoundPaddingRight(), this.f23912r.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: z */
    private void m27459z() {
        if (m27400C()) {
            ((AbstractC5526h) this.f23887T).m27501z0();
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m27460z0() {
        EditText editText = this.f23912r;
        m27397A0(editText == null ? null : editText.getText());
    }

    /* JADX INFO: renamed from: C0 */
    void m27461C0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f23887T == null || this.f23896f0 == 0) {
            return;
        }
        boolean z8 = isFocused() || ((editText2 = this.f23912r) != null && editText2.hasFocus());
        boolean z9 = isHovered() || ((editText = this.f23912r) != null && editText.isHovered());
        if (!isEnabled()) {
            this.f23901k0 = this.f23865G0;
        } else if (m27469d0()) {
            if (this.f23855B0 != null) {
                m27399B0(z8, z9);
            } else {
                this.f23901k0 = getErrorCurrentTextColors();
            }
        } else if (!this.f23852A || (textView = this.f23856C) == null) {
            if (z8) {
                this.f23901k0 = this.f23853A0;
            } else if (z9) {
                this.f23901k0 = this.f23929z0;
            } else {
                this.f23901k0 = this.f23927y0;
            }
        } else if (this.f23855B0 != null) {
            m27399B0(z8, z9);
        } else {
            this.f23901k0 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m27442o0();
        }
        this.f23908p.m27558K();
        m27467Z();
        if (this.f23896f0 == 2) {
            int i8 = this.f23898h0;
            if (z8 && isEnabled()) {
                this.f23898h0 = this.f23900j0;
            } else {
                this.f23898h0 = this.f23899i0;
            }
            if (this.f23898h0 != i8) {
                m27416X();
            }
        }
        if (this.f23896f0 == 1) {
            if (!isEnabled()) {
                this.f23902l0 = this.f23859D0;
            } else if (z9 && !z8) {
                this.f23902l0 = this.f23863F0;
            } else if (z8) {
                this.f23902l0 = this.f23861E0;
            } else {
                this.f23902l0 = this.f23857C0;
            }
        }
        m27439n();
        if (getEndIconMode() == 3) {
            EditText editText3 = this.f23912r;
            if (!(editText3 instanceof AutoCompleteTextView) || AbstractC5536r.m27527a(editText3)) {
                getEndIconView().setFocusable(true);
                getEndIconView().setClickable(true);
            } else {
                getEndIconView().setFocusable(false);
                getEndIconView().setClickable(false);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public boolean m27462N() {
        return this.f23908p.m27555H();
    }

    /* JADX INFO: renamed from: O */
    public boolean m27463O() {
        return this.f23924x.m27639A();
    }

    /* JADX INFO: renamed from: P */
    public boolean m27464P() {
        return this.f23924x.m27640B();
    }

    /* JADX INFO: renamed from: Q */
    final boolean m27465Q() {
        return this.f23869I0;
    }

    /* JADX INFO: renamed from: T */
    public boolean m27466T() {
        return this.f23886S;
    }

    /* JADX INFO: renamed from: Z */
    public void m27467Z() {
        this.f23906o.m27374n();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i8, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f23904n.addView(view, layoutParams2);
        this.f23904n.setLayoutParams(layoutParams);
        m27453v0();
        setEditText((EditText) view);
    }

    /* JADX INFO: renamed from: c0 */
    void m27468c0(TextView textView, int i8) {
        try {
            AbstractC3486g.m15991m(textView, i8);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        AbstractC3486g.m15991m(textView, AbstractC6159h.f27500b);
        textView.setTextColor(AbstractC0274b.m1180c(getContext(), AbstractC6952b.f30096a));
    }

    /* JADX INFO: renamed from: d0 */
    boolean m27469d0() {
        return this.f23924x.m27656k();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i8) {
        EditText editText = this.f23912r;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i8);
            return;
        }
        if (this.f23914s != null) {
            boolean z8 = this.f23886S;
            this.f23886S = false;
            CharSequence hint = editText.getHint();
            this.f23912r.setHint(this.f23914s);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i8);
                return;
            } finally {
                this.f23912r.setHint(hint);
                this.f23886S = z8;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i8);
        onProvideAutofillVirtualStructure(viewStructure, i8);
        viewStructure.setChildCount(this.f23904n.getChildCount());
        for (int i9 = 0; i9 < this.f23904n.getChildCount(); i9++) {
            View childAt = this.f23904n.getChildAt(i9);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i9);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i8);
            if (childAt == this.f23912r) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f23881O0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f23881O0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        m27403F(canvas);
        m27402E(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f23879N0) {
            return;
        }
        this.f23879N0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C5470a c5470a = this.f23871J0;
        boolean zM27176m0 = c5470a != null ? c5470a.m27176m0(drawableState) : false;
        if (this.f23912r != null) {
            m27476w0(isLaidOut() && isEnabled());
        }
        m27474q0();
        m27461C0();
        if (zM27176m0) {
            invalidate();
        }
        this.f23879N0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f23912r;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m27454w() : super.getBaseline();
    }

    C0718h getBoxBackground() {
        int i8 = this.f23896f0;
        if (i8 == 1 || i8 == 2) {
            return this.f23887T;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f23902l0;
    }

    public int getBoxBackgroundMode() {
        return this.f23896f0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f23897g0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return AbstractC5483n.m27247g(this) ? this.f23893c0.m3297r().mo3178a(this.f23907o0) : this.f23893c0.m3299t().mo3178a(this.f23907o0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return AbstractC5483n.m27247g(this) ? this.f23893c0.m3299t().mo3178a(this.f23907o0) : this.f23893c0.m3297r().mo3178a(this.f23907o0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return AbstractC5483n.m27247g(this) ? this.f23893c0.m3304z().mo3178a(this.f23907o0) : this.f23893c0.m3290B().mo3178a(this.f23907o0);
    }

    public float getBoxCornerRadiusTopStart() {
        return AbstractC5483n.m27247g(this) ? this.f23893c0.m3290B().mo3178a(this.f23907o0) : this.f23893c0.m3304z().mo3178a(this.f23907o0);
    }

    public int getBoxStrokeColor() {
        return this.f23853A0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f23855B0;
    }

    public int getBoxStrokeWidth() {
        return this.f23899i0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f23900j0;
    }

    public int getCounterMaxLength() {
        return this.f23928z;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f23926y && this.f23852A && (textView = this.f23856C) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f23878N;
    }

    public ColorStateList getCounterTextColor() {
        return this.f23876M;
    }

    public ColorStateList getCursorColor() {
        return this.f23880O;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f23882P;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f23923w0;
    }

    public EditText getEditText() {
        return this.f23912r;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f23908p.m27587n();
    }

    public Drawable getEndIconDrawable() {
        return this.f23908p.m27591p();
    }

    public int getEndIconMinSize() {
        return this.f23908p.m27593q();
    }

    public int getEndIconMode() {
        return this.f23908p.m27595r();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f23908p.m27597s();
    }

    CheckableImageButton getEndIconView() {
        return this.f23908p.m27599t();
    }

    public CharSequence getError() {
        if (this.f23924x.m27639A()) {
            return this.f23924x.m27659o();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f23924x.m27657m();
    }

    public CharSequence getErrorContentDescription() {
        return this.f23924x.m27658n();
    }

    public int getErrorCurrentTextColors() {
        return this.f23924x.m27660p();
    }

    public Drawable getErrorIconDrawable() {
        return this.f23908p.m27601u();
    }

    public CharSequence getHelperText() {
        if (this.f23924x.m27640B()) {
            return this.f23924x.m27662r();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f23924x.m27663s();
    }

    public CharSequence getHint() {
        if (this.f23884Q) {
            return this.f23885R;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f23871J0.m27183q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f23871J0.m27185t();
    }

    public int getHintMaxLines() {
        return this.f23871J0.m27187x();
    }

    public ColorStateList getHintTextColor() {
        return this.f23925x0;
    }

    public InterfaceC5516f getLengthCounter() {
        return this.f23854B;
    }

    public int getMaxEms() {
        return this.f23918u;
    }

    public int getMaxWidth() {
        return this.f23922w;
    }

    public int getMinEms() {
        return this.f23916t;
    }

    public int getMinWidth() {
        return this.f23920v;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f23908p.m27602w();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f23908p.m27603x();
    }

    public CharSequence getPlaceholderText() {
        if (this.f23864G) {
            return this.f23862F;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f23870J;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f23868I;
    }

    public CharSequence getPrefixText() {
        return this.f23906o.m27364b();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f23906o.m27365c();
    }

    public TextView getPrefixTextView() {
        return this.f23906o.m27367e();
    }

    public C0723m getShapeAppearanceModel() {
        return this.f23893c0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f23906o.m27368f();
    }

    public Drawable getStartIconDrawable() {
        return this.f23906o.m27369g();
    }

    public int getStartIconMinSize() {
        return this.f23906o.m27370h();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f23906o.m27371i();
    }

    public CharSequence getSuffixText() {
        return this.f23908p.m27604y();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f23908p.m27605z();
    }

    public TextView getSuffixTextView() {
        return this.f23908p.m27552B();
    }

    public Typeface getTypeface() {
        return this.f23909p0;
    }

    /* JADX INFO: renamed from: j */
    public void m27470j(InterfaceC5517g interfaceC5517g) {
        this.f23915s0.add(interfaceC5517g);
        if (this.f23912r != null) {
            interfaceC5517g.mo27477a(this);
        }
    }

    /* JADX INFO: renamed from: l0 */
    void m27471l0(Editable editable) {
        int iMo27394a = this.f23854B.mo27394a(editable);
        boolean z8 = this.f23852A;
        int i8 = this.f23928z;
        if (i8 == -1) {
            this.f23856C.setText(String.valueOf(iMo27394a));
            this.f23856C.setContentDescription(null);
            this.f23852A = false;
        } else {
            this.f23852A = iMo27394a > i8;
            m27438m0(getContext(), this.f23856C, iMo27394a, this.f23928z, this.f23852A);
            if (z8 != this.f23852A) {
                m27440n0();
            }
            this.f23856C.setText(C1672a.m7946c().m7953j(getContext().getString(AbstractC6958h.f30232f, Integer.valueOf(iMo27394a), Integer.valueOf(this.f23928z))));
        }
        if (this.f23912r == null || z8 == this.f23852A) {
            return;
        }
        m27476w0(false);
        m27461C0();
        m27474q0();
    }

    /* JADX INFO: renamed from: m */
    void m27472m(float f9) {
        if (this.f23871J0.m27152B() == f9) {
            return;
        }
        if (this.f23877M0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f23877M0 = valueAnimator;
            valueAnimator.setInterpolator(AbstractC0264d.m1117g(getContext(), AbstractC6951a.f30061C, AbstractC7133a.f31092b));
            this.f23877M0.setDuration(AbstractC0264d.m1116f(getContext(), AbstractC6951a.f30093x, 167));
            this.f23877M0.addUpdateListener(new C5514d());
        }
        this.f23877M0.setFloatValues(this.f23871J0.m27152B(), f9);
        this.f23877M0.start();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f23871J0.m27154L(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f23908p.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f23883P0 = false;
        boolean zM27451u0 = m27451u0();
        boolean zM27473p0 = m27473p0();
        if (zM27451u0 || zM27473p0) {
            this.f23912r.post(new Runnable() { // from class: com.google.android.material.textfield.L
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23846n.f23912r.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        EditText editText = this.f23912r;
        if (editText != null) {
            Rect rect = this.f23903m0;
            AbstractC5471b.m27190a(this, editText, rect);
            m27433i0(rect);
            if (this.f23884Q) {
                this.f23871J0.m27171h0(this.f23912r.getTextSize());
                int gravity = this.f23912r.getGravity();
                this.f23871J0.m27163X((gravity & (-113)) | 48);
                this.f23871J0.m27170g0(gravity);
                this.f23871J0.m27159S(m27447s(rect));
                this.f23871J0.m27167c0(m27452v(rect));
                this.f23871J0.m27155N();
                if (!m27400C() || this.f23869I0) {
                    return;
                }
                m27415W();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (!this.f23883P0) {
            this.f23908p.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f23883P0 = true;
        }
        m27458y0();
        this.f23908p.m27606z0();
        if (m27411R()) {
            return;
        }
        m27434j0((this.f23912r.getMeasuredWidth() - this.f23912r.getCompoundPaddingLeft()) - this.f23912r.getCompoundPaddingRight());
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C5518h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5518h c5518h = (C5518h) parcelable;
        super.onRestoreInstanceState(c5518h.m12162a());
        setError(c5518h.f23937p);
        if (c5518h.f23938q) {
            post(new RunnableC5513c());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i8) {
        super.onRtlPropertiesChanged(i8);
        boolean z8 = i8 == 1;
        if (z8 != this.f23894d0) {
            float fMo3178a = this.f23893c0.m3304z().mo3178a(this.f23907o0);
            float fMo3178a2 = this.f23893c0.m3290B().mo3178a(this.f23907o0);
            C0723m c0723mM3326m = C0723m.m3278f().m3319B(this.f23893c0.m3289A()).m3323F(this.f23893c0.m3303y()).m3332t(this.f23893c0.m3298s()).m3336x(this.f23893c0.m3296q()).m3320C(fMo3178a2).m3324G(fMo3178a).m3333u(this.f23893c0.m3299t().mo3178a(this.f23907o0)).m3337y(this.f23893c0.m3297r().mo3178a(this.f23907o0)).m3326m();
            this.f23894d0 = z8;
            setShapeAppearanceModel(c0723mM3326m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C5518h c5518h = new C5518h(super.onSaveInstanceState());
        if (m27469d0()) {
            c5518h.f23937p = getError();
        }
        c5518h.f23938q = this.f23908p.m27554G();
        return c5518h;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX INFO: renamed from: p0 */
    boolean m27473p0() {
        boolean z8;
        if (this.f23912r == null) {
            return false;
        }
        boolean z9 = true;
        if (m27427f0()) {
            int iMax = Math.max(0, this.f23906o.getMeasuredWidth() - this.f23912r.getPaddingLeft());
            if (this.f23911q0 == null || this.f23913r0 != iMax) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f23911q0 = colorDrawable;
                this.f23913r0 = iMax;
                colorDrawable.setBounds(0, 0, iMax, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f23912r.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.f23911q0;
            if (drawable != drawable2) {
                this.f23912r.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z8 = true;
            } else {
                z8 = false;
            }
        } else if (this.f23911q0 != null) {
            Drawable[] compoundDrawablesRelative2 = this.f23912r.getCompoundDrawablesRelative();
            this.f23912r.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
            this.f23911q0 = null;
            z8 = true;
        } else {
            z8 = false;
        }
        if (m27425e0()) {
            int measuredWidth = this.f23908p.m27552B().getMeasuredWidth() - this.f23912r.getPaddingRight();
            CheckableImageButton checkableImageButtonM27585m = this.f23908p.m27585m();
            if (checkableImageButtonM27585m != null) {
                measuredWidth = measuredWidth + checkableImageButtonM27585m.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) checkableImageButtonM27585m.getLayoutParams()).getMarginStart();
            }
            int iMax2 = Math.max(0, measuredWidth);
            Drawable[] compoundDrawablesRelative3 = this.f23912r.getCompoundDrawablesRelative();
            Drawable drawable3 = this.f23917t0;
            if (drawable3 != null && this.f23919u0 != iMax2) {
                this.f23919u0 = iMax2;
                drawable3.setBounds(0, 0, iMax2, 1);
                this.f23912r.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.f23917t0, compoundDrawablesRelative3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f23917t0 = colorDrawable2;
                this.f23919u0 = iMax2;
                colorDrawable2.setBounds(0, 0, iMax2, 1);
            }
            Drawable drawable4 = compoundDrawablesRelative3[2];
            Drawable drawable5 = this.f23917t0;
            if (drawable4 != drawable5) {
                this.f23921v0 = drawable4;
                this.f23912r.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.f23917t0 != null) {
            Drawable[] compoundDrawablesRelative4 = this.f23912r.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.f23917t0) {
                this.f23912r.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.f23921v0, compoundDrawablesRelative4[3]);
            } else {
                z9 = z8;
            }
            this.f23917t0 = null;
            return z9;
        }
        return z8;
    }

    /* JADX INFO: renamed from: q0 */
    void m27474q0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f23912r;
        if (editText == null || this.f23896f0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (AbstractC3366J.m15132a(background)) {
            background = background.mutate();
        }
        if (m27469d0()) {
            background.setColorFilter(C3413j.m15438e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f23852A && (textView = this.f23856C) != null) {
            background.setColorFilter(C3413j.m15438e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            AbstractC0746a.m3511c(background);
            this.f23912r.refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: s0 */
    void m27475s0() {
        EditText editText = this.f23912r;
        if (editText == null || this.f23887T == null) {
            return;
        }
        if ((this.f23890W || editText.getBackground() == null) && this.f23896f0 != 0) {
            m27446r0();
            this.f23890W = true;
        }
    }

    public void setBoxBackgroundColor(int i8) {
        if (this.f23902l0 != i8) {
            this.f23902l0 = i8;
            this.f23857C0 = i8;
            this.f23861E0 = i8;
            this.f23863F0 = i8;
            m27439n();
        }
    }

    public void setBoxBackgroundColorResource(int i8) {
        setBoxBackgroundColor(AbstractC0274b.m1180c(getContext(), i8));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f23857C0 = defaultColor;
        this.f23902l0 = defaultColor;
        this.f23859D0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f23861E0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f23863F0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m27439n();
    }

    public void setBoxBackgroundMode(int i8) {
        if (i8 == this.f23896f0) {
            return;
        }
        this.f23896f0 = i8;
        if (this.f23912r != null) {
            m27414V();
        }
    }

    public void setBoxCollapsedPaddingTop(int i8) {
        this.f23897g0 = i8;
    }

    public void setBoxCornerFamily(int i8) {
        this.f23893c0 = this.f23893c0.m3293E().m3318A(i8, this.f23893c0.m3304z()).m3322E(i8, this.f23893c0.m3290B()).m3331s(i8, this.f23893c0.m3297r()).m3335w(i8, this.f23893c0.m3299t()).m3326m();
        m27439n();
    }

    public void setBoxStrokeColor(int i8) {
        if (this.f23853A0 != i8) {
            this.f23853A0 = i8;
            m27461C0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f23927y0 = colorStateList.getDefaultColor();
            this.f23865G0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f23929z0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f23853A0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f23853A0 != colorStateList.getDefaultColor()) {
            this.f23853A0 = colorStateList.getDefaultColor();
        }
        m27461C0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f23855B0 != colorStateList) {
            this.f23855B0 = colorStateList;
            m27461C0();
        }
    }

    public void setBoxStrokeWidth(int i8) {
        this.f23899i0 = i8;
        m27461C0();
    }

    public void setBoxStrokeWidthFocused(int i8) {
        this.f23900j0 = i8;
        m27461C0();
    }

    public void setBoxStrokeWidthFocusedResource(int i8) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i8));
    }

    public void setBoxStrokeWidthResource(int i8) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i8));
    }

    public void setCounterEnabled(boolean z8) {
        if (this.f23926y != z8) {
            if (z8) {
                C3345A c3345a = new C3345A(getContext());
                this.f23856C = c3345a;
                c3345a.setId(AbstractC6955e.f30172I);
                Typeface typeface = this.f23909p0;
                if (typeface != null) {
                    this.f23856C.setTypeface(typeface);
                }
                this.f23856C.setMaxLines(1);
                this.f23924x.m27653d(this.f23856C, 2);
                ((ViewGroup.MarginLayoutParams) this.f23856C.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(AbstractC6953c.f30135d0));
                m27440n0();
                m27436k0();
            } else {
                this.f23924x.m27641C(this.f23856C, 2);
                this.f23856C = null;
            }
            this.f23926y = z8;
        }
    }

    public void setCounterMaxLength(int i8) {
        if (this.f23928z != i8) {
            if (i8 > 0) {
                this.f23928z = i8;
            } else {
                this.f23928z = -1;
            }
            if (this.f23926y) {
                m27436k0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i8) {
        if (this.f23858D != i8) {
            this.f23858D = i8;
            m27440n0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f23878N != colorStateList) {
            this.f23878N = colorStateList;
            m27440n0();
        }
    }

    public void setCounterTextAppearance(int i8) {
        if (this.f23860E != i8) {
            this.f23860E = i8;
            m27440n0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f23876M != colorStateList) {
            this.f23876M = colorStateList;
            m27440n0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f23880O != colorStateList) {
            this.f23880O = colorStateList;
            m27442o0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f23882P != colorStateList) {
            this.f23882P = colorStateList;
            if (m27412S()) {
                m27442o0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f23923w0 = colorStateList;
        this.f23925x0 = colorStateList;
        if (this.f23912r != null) {
            m27476w0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z8) {
        m27417Y(this, z8);
        super.setEnabled(z8);
    }

    public void setEndIconActivated(boolean z8) {
        this.f23908p.m27562P(z8);
    }

    public void setEndIconCheckable(boolean z8) {
        this.f23908p.m27563Q(z8);
    }

    public void setEndIconContentDescription(int i8) {
        this.f23908p.m27564R(i8);
    }

    public void setEndIconDrawable(int i8) {
        this.f23908p.m27566T(i8);
    }

    public void setEndIconMinSize(int i8) {
        this.f23908p.m27568V(i8);
    }

    public void setEndIconMode(int i8) {
        this.f23908p.m27569W(i8);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f23908p.m27570X(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f23908p.m27571Y(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f23908p.m27572Z(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f23908p.m27573a0(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f23908p.m27574b0(mode);
    }

    public void setEndIconVisible(boolean z8) {
        this.f23908p.m27575c0(z8);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f23924x.m27639A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f23924x.m27665v();
        } else {
            this.f23924x.m27651Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i8) {
        this.f23924x.m27642E(i8);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f23924x.m27643F(charSequence);
    }

    public void setErrorEnabled(boolean z8) {
        this.f23924x.m27644G(z8);
    }

    public void setErrorIconDrawable(int i8) {
        this.f23908p.m27576d0(i8);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f23908p.m27578f0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f23908p.m27579g0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f23908p.m27580h0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f23908p.m27581i0(mode);
    }

    public void setErrorTextAppearance(int i8) {
        this.f23924x.m27645H(i8);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f23924x.m27646I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z8) {
        if (this.f23873K0 != z8) {
            this.f23873K0 = z8;
            m27476w0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m27464P()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m27464P()) {
                setHelperTextEnabled(true);
            }
            this.f23924x.m27652R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f23924x.m27649L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z8) {
        this.f23924x.m27648K(z8);
    }

    public void setHelperTextTextAppearance(int i8) {
        this.f23924x.m27647J(i8);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f23884Q) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z8) {
        this.f23875L0 = z8;
    }

    public void setHintEnabled(boolean z8) {
        if (z8 != this.f23884Q) {
            this.f23884Q = z8;
            if (z8) {
                CharSequence hint = this.f23912r.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f23885R)) {
                        setHint(hint);
                    }
                    this.f23912r.setHint((CharSequence) null);
                }
                this.f23886S = true;
            } else {
                this.f23886S = false;
                if (!TextUtils.isEmpty(this.f23885R) && TextUtils.isEmpty(this.f23912r.getHint())) {
                    this.f23912r.setHint(this.f23885R);
                }
                setHintInternal(null);
            }
            if (this.f23912r != null) {
                m27453v0();
            }
        }
    }

    public void setHintMaxLines(int i8) {
        this.f23871J0.m27160T(i8);
        this.f23871J0.m27169e0(i8);
        requestLayout();
    }

    public void setHintTextAppearance(int i8) {
        this.f23871J0.m27161U(i8);
        this.f23925x0 = this.f23871J0.m27181p();
        if (this.f23912r != null) {
            m27476w0(false);
            m27453v0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f23925x0 != colorStateList) {
            if (this.f23923w0 == null) {
                this.f23871J0.m27162W(colorStateList);
            }
            this.f23925x0 = colorStateList;
            if (this.f23912r != null) {
                m27476w0(false);
            }
        }
    }

    public void setLengthCounter(InterfaceC5516f interfaceC5516f) {
        this.f23854B = interfaceC5516f;
    }

    public void setMaxEms(int i8) {
        this.f23918u = i8;
        EditText editText = this.f23912r;
        if (editText == null || i8 == -1) {
            return;
        }
        editText.setMaxEms(i8);
    }

    public void setMaxWidth(int i8) {
        this.f23922w = i8;
        EditText editText = this.f23912r;
        if (editText == null || i8 == -1) {
            return;
        }
        editText.setMaxWidth(i8);
    }

    public void setMaxWidthResource(int i8) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i8));
    }

    public void setMinEms(int i8) {
        this.f23916t = i8;
        EditText editText = this.f23912r;
        if (editText == null || i8 == -1) {
            return;
        }
        editText.setMinEms(i8);
    }

    public void setMinWidth(int i8) {
        this.f23920v = i8;
        EditText editText = this.f23912r;
        if (editText == null || i8 == -1) {
            return;
        }
        editText.setMinWidth(i8);
    }

    public void setMinWidthResource(int i8) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i8));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i8) {
        this.f23908p.m27583k0(i8);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i8) {
        this.f23908p.m27586m0(i8);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z8) {
        this.f23908p.m27590o0(z8);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f23908p.m27592p0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f23908p.m27594q0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f23866H == null) {
            C3345A c3345a = new C3345A(getContext());
            this.f23866H = c3345a;
            c3345a.setId(AbstractC6955e.f30175L);
            this.f23866H.setImportantForAccessibility(1);
            this.f23866H.setAccessibilityLiveRegion(1);
            C4152c c4152cM27398B = m27398B();
            this.f23872K = c4152cM27398B;
            c4152cM27398B.mo21832h0(67L);
            this.f23874L = m27398B();
            setPlaceholderTextAppearance(this.f23870J);
            setPlaceholderTextColor(this.f23868I);
            AbstractC1883a0.m8991d0(this.f23866H, new C5512b());
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f23864G) {
                setPlaceholderTextEnabled(true);
            }
            this.f23862F = charSequence;
        }
        m27460z0();
    }

    public void setPlaceholderTextAppearance(int i8) {
        this.f23870J = i8;
        TextView textView = this.f23866H;
        if (textView != null) {
            AbstractC3486g.m15991m(textView, i8);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f23868I != colorStateList) {
            this.f23868I = colorStateList;
            TextView textView = this.f23866H;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f23906o.m27375o(charSequence);
    }

    public void setPrefixTextAppearance(int i8) {
        this.f23906o.m27376p(i8);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f23906o.m27377q(colorStateList);
    }

    public void setShapeAppearanceModel(C0723m c0723m) {
        C0718h c0718h = this.f23887T;
        if (c0718h == null || c0718h.m3229I() == c0723m) {
            return;
        }
        this.f23893c0 = c0723m;
        m27439n();
    }

    public void setStartIconCheckable(boolean z8) {
        this.f23906o.m27378r(z8);
    }

    public void setStartIconContentDescription(int i8) {
        setStartIconContentDescription(i8 != 0 ? getResources().getText(i8) : null);
    }

    public void setStartIconDrawable(int i8) {
        setStartIconDrawable(i8 != 0 ? AbstractC6285a.m31210b(getContext(), i8) : null);
    }

    public void setStartIconMinSize(int i8) {
        this.f23906o.m27381u(i8);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f23906o.m27382v(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f23906o.m27383w(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f23906o.m27384x(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f23906o.m27385y(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f23906o.m27386z(mode);
    }

    public void setStartIconVisible(boolean z8) {
        this.f23906o.m27361A(z8);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f23908p.m27596r0(charSequence);
    }

    public void setSuffixTextAppearance(int i8) {
        this.f23908p.m27598s0(i8);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f23908p.m27600t0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C5515e c5515e) {
        EditText editText = this.f23912r;
        if (editText != null) {
            AbstractC1883a0.m8991d0(editText, c5515e);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f23909p0) {
            this.f23909p0 = typeface;
            this.f23871J0.m27182p0(typeface);
            this.f23924x.m27650N(typeface);
            TextView textView = this.f23856C;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    void m27476w0(boolean z8) {
        m27456x0(z8, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i8) {
        int i9 = f23850Q0;
        super(AbstractC1137a.m5083d(context, attributeSet, i8, i9), attributeSet, i8);
        this.f23916t = -1;
        this.f23918u = -1;
        this.f23920v = -1;
        this.f23922w = -1;
        this.f23924x = new C5543y(this);
        this.f23854B = new InterfaceC5516f() { // from class: com.google.android.material.textfield.M
            @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC5516f
            /* JADX INFO: renamed from: a */
            public final int mo27394a(Editable editable) {
                return TextInputLayout.m27422c(editable);
            }
        };
        this.f23903m0 = new Rect();
        this.f23905n0 = new Rect();
        this.f23907o0 = new RectF();
        this.f23915s0 = new LinkedHashSet();
        C5470a c5470a = new C5470a(this);
        this.f23871J0 = c5470a;
        this.f23883P0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f23904n = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = AbstractC7133a.f31091a;
        c5470a.m27180o0(timeInterpolator);
        c5470a.m27174l0(timeInterpolator);
        c5470a.m27163X(8388659);
        C3393Y c3393yM27234i = AbstractC5480k.m27234i(context2, attributeSet, AbstractC6960j.f30501j4, i8, i9, AbstractC6960j.f30314G4, AbstractC6960j.f30300E4, AbstractC6960j.f30426Y4, AbstractC6960j.f30460d5, AbstractC6960j.f30495i5);
        C5500D c5500d = new C5500D(this, c3393yM27234i);
        this.f23906o = c5500d;
        this.f23884Q = c3393yM27234i.m15341a(AbstractC6960j.f30481g5, true);
        setHint(c3393yM27234i.m15356p(AbstractC6960j.f30536o4));
        this.f23875L0 = c3393yM27234i.m15341a(AbstractC6960j.f30474f5, true);
        this.f23873K0 = c3393yM27234i.m15341a(AbstractC6960j.f30439a5, true);
        if (c3393yM27234i.m15358r(AbstractC6960j.f30550q4)) {
            setMinEms(c3393yM27234i.m15351k(AbstractC6960j.f30550q4, -1));
        } else if (c3393yM27234i.m15358r(AbstractC6960j.f30529n4)) {
            setMinWidth(c3393yM27234i.m15346f(AbstractC6960j.f30529n4, -1));
        }
        if (c3393yM27234i.m15358r(AbstractC6960j.f30543p4)) {
            setMaxEms(c3393yM27234i.m15351k(AbstractC6960j.f30543p4, -1));
        } else if (c3393yM27234i.m15358r(AbstractC6960j.f30522m4)) {
            setMaxWidth(c3393yM27234i.m15346f(AbstractC6960j.f30522m4, -1));
        }
        this.f23893c0 = C0723m.m3282j(context2, attributeSet, i8, i9).m3326m();
        this.f23895e0 = context2.getResources().getDimensionPixelOffset(AbstractC6953c.f30129a0);
        this.f23897g0 = c3393yM27234i.m15345e(AbstractC6960j.f30571t4, 0);
        this.f23910q = getResources().getDimensionPixelSize(AbstractC6953c.f30148q);
        this.f23899i0 = c3393yM27234i.m15346f(AbstractC6960j.f30272A4, context2.getResources().getDimensionPixelSize(AbstractC6953c.f30131b0));
        this.f23900j0 = c3393yM27234i.m15346f(AbstractC6960j.f30279B4, context2.getResources().getDimensionPixelSize(AbstractC6953c.f30133c0));
        this.f23898h0 = this.f23899i0;
        float fM15344d = c3393yM27234i.m15344d(AbstractC6960j.f30599x4, -1.0f);
        float fM15344d2 = c3393yM27234i.m15344d(AbstractC6960j.f30592w4, -1.0f);
        float fM15344d3 = c3393yM27234i.m15344d(AbstractC6960j.f30578u4, -1.0f);
        float fM15344d4 = c3393yM27234i.m15344d(AbstractC6960j.f30585v4, -1.0f);
        C0723m.b bVarM3293E = this.f23893c0.m3293E();
        if (fM15344d >= 0.0f) {
            bVarM3293E.m3320C(fM15344d);
        }
        if (fM15344d2 >= 0.0f) {
            bVarM3293E.m3324G(fM15344d2);
        }
        if (fM15344d3 >= 0.0f) {
            bVarM3293E.m3337y(fM15344d3);
        }
        if (fM15344d4 >= 0.0f) {
            bVarM3293E.m3333u(fM15344d4);
        }
        this.f23893c0 = bVarM3293E.m3326m();
        ColorStateList colorStateListM1400b = AbstractC0342c.m1400b(context2, c3393yM27234i, AbstractC6960j.f30557r4);
        if (colorStateListM1400b != null) {
            int defaultColor = colorStateListM1400b.getDefaultColor();
            this.f23857C0 = defaultColor;
            this.f23902l0 = defaultColor;
            if (colorStateListM1400b.isStateful()) {
                this.f23859D0 = colorStateListM1400b.getColorForState(new int[]{-16842910}, -1);
                this.f23861E0 = colorStateListM1400b.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f23863F0 = colorStateListM1400b.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f23861E0 = this.f23857C0;
                ColorStateList colorStateListM31209a = AbstractC6285a.m31209a(context2, AbstractC6952b.f30098c);
                this.f23859D0 = colorStateListM31209a.getColorForState(new int[]{-16842910}, -1);
                this.f23863F0 = colorStateListM31209a.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f23902l0 = 0;
            this.f23857C0 = 0;
            this.f23859D0 = 0;
            this.f23861E0 = 0;
            this.f23863F0 = 0;
        }
        if (c3393yM27234i.m15358r(AbstractC6960j.f30515l4)) {
            ColorStateList colorStateListM15343c = c3393yM27234i.m15343c(AbstractC6960j.f30515l4);
            this.f23925x0 = colorStateListM15343c;
            this.f23923w0 = colorStateListM15343c;
        }
        ColorStateList colorStateListM1400b2 = AbstractC0342c.m1400b(context2, c3393yM27234i, AbstractC6960j.f30606y4);
        this.f23853A0 = c3393yM27234i.m15342b(AbstractC6960j.f30606y4, 0);
        this.f23927y0 = AbstractC0274b.m1180c(context2, AbstractC6952b.f30099d);
        this.f23865G0 = AbstractC0274b.m1180c(context2, AbstractC6952b.f30100e);
        this.f23929z0 = AbstractC0274b.m1180c(context2, AbstractC6952b.f30101f);
        if (colorStateListM1400b2 != null) {
            setBoxStrokeColorStateList(colorStateListM1400b2);
        }
        if (c3393yM27234i.m15358r(AbstractC6960j.f30613z4)) {
            setBoxStrokeErrorColor(AbstractC0342c.m1400b(context2, c3393yM27234i, AbstractC6960j.f30613z4));
        }
        if (c3393yM27234i.m15354n(AbstractC6960j.f30495i5, -1) != -1) {
            setHintTextAppearance(c3393yM27234i.m15354n(AbstractC6960j.f30495i5, 0));
        }
        this.f23880O = c3393yM27234i.m15343c(AbstractC6960j.f30328I4);
        this.f23882P = c3393yM27234i.m15343c(AbstractC6960j.f30335J4);
        int iM15354n = c3393yM27234i.m15354n(AbstractC6960j.f30426Y4, 0);
        CharSequence charSequenceM15356p = c3393yM27234i.m15356p(AbstractC6960j.f30396T4);
        int iM15351k = c3393yM27234i.m15351k(AbstractC6960j.f30390S4, 1);
        boolean zM15341a = c3393yM27234i.m15341a(AbstractC6960j.f30402U4, false);
        int iM15354n2 = c3393yM27234i.m15354n(AbstractC6960j.f30460d5, 0);
        boolean zM15341a2 = c3393yM27234i.m15341a(AbstractC6960j.f30453c5, false);
        CharSequence charSequenceM15356p2 = c3393yM27234i.m15356p(AbstractC6960j.f30446b5);
        int iM15354n3 = c3393yM27234i.m15354n(AbstractC6960j.f30551q5, 0);
        CharSequence charSequenceM15356p3 = c3393yM27234i.m15356p(AbstractC6960j.f30544p5);
        boolean zM15341a3 = c3393yM27234i.m15341a(AbstractC6960j.f30286C4, false);
        setCounterMaxLength(c3393yM27234i.m15351k(AbstractC6960j.f30293D4, -1));
        this.f23860E = c3393yM27234i.m15354n(AbstractC6960j.f30314G4, 0);
        this.f23858D = c3393yM27234i.m15354n(AbstractC6960j.f30300E4, 0);
        setBoxBackgroundMode(c3393yM27234i.m15351k(AbstractC6960j.f30564s4, 0));
        setErrorContentDescription(charSequenceM15356p);
        setErrorAccessibilityLiveRegion(iM15351k);
        setCounterOverflowTextAppearance(this.f23858D);
        setHelperTextTextAppearance(iM15354n2);
        setErrorTextAppearance(iM15354n);
        setCounterTextAppearance(this.f23860E);
        setPlaceholderText(charSequenceM15356p3);
        setPlaceholderTextAppearance(iM15354n3);
        if (c3393yM27234i.m15358r(AbstractC6960j.f30432Z4)) {
            setErrorTextColor(c3393yM27234i.m15343c(AbstractC6960j.f30432Z4));
        }
        if (c3393yM27234i.m15358r(AbstractC6960j.f30467e5)) {
            setHelperTextColor(c3393yM27234i.m15343c(AbstractC6960j.f30467e5));
        }
        if (c3393yM27234i.m15358r(AbstractC6960j.f30502j5)) {
            setHintTextColor(c3393yM27234i.m15343c(AbstractC6960j.f30502j5));
        }
        if (c3393yM27234i.m15358r(AbstractC6960j.f30321H4)) {
            setCounterTextColor(c3393yM27234i.m15343c(AbstractC6960j.f30321H4));
        }
        if (c3393yM27234i.m15358r(AbstractC6960j.f30307F4)) {
            setCounterOverflowTextColor(c3393yM27234i.m15343c(AbstractC6960j.f30307F4));
        }
        if (c3393yM27234i.m15358r(AbstractC6960j.f30558r5)) {
            setPlaceholderTextColor(c3393yM27234i.m15343c(AbstractC6960j.f30558r5));
        }
        C5539u c5539u = new C5539u(this, c3393yM27234i);
        this.f23908p = c5539u;
        boolean zM15341a4 = c3393yM27234i.m15341a(AbstractC6960j.f30508k4, true);
        setHintMaxLines(c3393yM27234i.m15351k(AbstractC6960j.f30488h5, 1));
        c3393yM27234i.m15360w();
        setImportantForAccessibility(2);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
        frameLayout.addView(c5500d);
        frameLayout.addView(c5539u);
        addView(frameLayout);
        setEnabled(zM15341a4);
        setHelperTextEnabled(zM15341a2);
        setErrorEnabled(zM15341a);
        setCounterEnabled(zM15341a3);
        setHelperText(charSequenceM15356p2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f23908p.m27565S(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f23908p.m27567U(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f23908p.m27577e0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f23908p.m27584l0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f23908p.m27588n0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f23906o.m27379s(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f23906o.m27380t(drawable);
    }

    public void setHint(int i8) {
        setHint(i8 != 0 ? getResources().getText(i8) : null);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5511a implements TextWatcher {

        /* JADX INFO: renamed from: n */
        int f23930n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ EditText f23931o;

        C5511a(EditText editText) {
            this.f23931o = editText;
            this.f23930n = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m27476w0(!textInputLayout.f23881O0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f23926y) {
                textInputLayout2.m27471l0(editable);
            }
            if (TextInputLayout.this.f23864G) {
                TextInputLayout.this.m27397A0(editable);
            }
            int lineCount = this.f23931o.getLineCount();
            int i8 = this.f23930n;
            if (lineCount != i8) {
                if (lineCount < i8) {
                    int minimumHeight = this.f23931o.getMinimumHeight();
                    int i9 = TextInputLayout.this.f23867H0;
                    if (minimumHeight != i9) {
                        this.f23931o.setMinimumHeight(i9);
                    }
                }
                this.f23930n = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        }
    }
}
