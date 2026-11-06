package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.C3345A;
import androidx.core.widget.AbstractC3486g;
import java.util.ArrayList;
import java.util.List;
import p023C4.AbstractC0264d;
import p032D4.AbstractC0342c;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6955e;
import p404r4.AbstractC7133a;
import p404r4.AbstractC7134b;

/* JADX INFO: renamed from: com.google.android.material.textfield.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5543y {

    /* JADX INFO: renamed from: A */
    private ColorStateList f24015A;

    /* JADX INFO: renamed from: B */
    private Typeface f24016B;

    /* JADX INFO: renamed from: a */
    private final int f24017a;

    /* JADX INFO: renamed from: b */
    private final int f24018b;

    /* JADX INFO: renamed from: c */
    private final int f24019c;

    /* JADX INFO: renamed from: d */
    private final TimeInterpolator f24020d;

    /* JADX INFO: renamed from: e */
    private final TimeInterpolator f24021e;

    /* JADX INFO: renamed from: f */
    private final TimeInterpolator f24022f;

    /* JADX INFO: renamed from: g */
    private final Context f24023g;

    /* JADX INFO: renamed from: h */
    private final TextInputLayout f24024h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f24025i;

    /* JADX INFO: renamed from: j */
    private int f24026j;

    /* JADX INFO: renamed from: k */
    private FrameLayout f24027k;

    /* JADX INFO: renamed from: l */
    private Animator f24028l;

    /* JADX INFO: renamed from: m */
    private final float f24029m;

    /* JADX INFO: renamed from: n */
    private int f24030n;

    /* JADX INFO: renamed from: o */
    private int f24031o;

    /* JADX INFO: renamed from: p */
    private CharSequence f24032p;

    /* JADX INFO: renamed from: q */
    private boolean f24033q;

    /* JADX INFO: renamed from: r */
    private TextView f24034r;

    /* JADX INFO: renamed from: s */
    private CharSequence f24035s;

    /* JADX INFO: renamed from: t */
    private int f24036t;

    /* JADX INFO: renamed from: u */
    private int f24037u;

    /* JADX INFO: renamed from: v */
    private ColorStateList f24038v;

    /* JADX INFO: renamed from: w */
    private CharSequence f24039w;

    /* JADX INFO: renamed from: x */
    private boolean f24040x;

    /* JADX INFO: renamed from: y */
    private TextView f24041y;

    /* JADX INFO: renamed from: z */
    private int f24042z;

    /* JADX INFO: renamed from: com.google.android.material.textfield.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24043a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextView f24044b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f24045c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TextView f24046d;

        a(int i8, TextView textView, int i9, TextView textView2) {
            this.f24043a = i8;
            this.f24044b = textView;
            this.f24045c = i9;
            this.f24046d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5543y.this.f24030n = this.f24043a;
            C5543y.this.f24028l = null;
            TextView textView = this.f24044b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f24045c == 1 && C5543y.this.f24034r != null) {
                    C5543y.this.f24034r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f24046d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f24046d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f24046d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f24046d.setAlpha(0.0f);
            }
        }
    }

    public C5543y(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f24023g = context;
        this.f24024h = textInputLayout;
        this.f24029m = context.getResources().getDimensionPixelSize(AbstractC6953c.f30136e);
        this.f24017a = AbstractC0264d.m1116f(context, AbstractC6951a.f30059A, 217);
        this.f24018b = AbstractC0264d.m1116f(context, AbstractC6951a.f30093x, 167);
        this.f24019c = AbstractC0264d.m1116f(context, AbstractC6951a.f30059A, 167);
        this.f24020d = AbstractC0264d.m1117g(context, AbstractC6951a.f30060B, AbstractC7133a.f31094d);
        int i8 = AbstractC6951a.f30060B;
        TimeInterpolator timeInterpolator = AbstractC7133a.f31091a;
        this.f24021e = AbstractC0264d.m1117g(context, i8, timeInterpolator);
        this.f24022f = AbstractC0264d.m1117g(context, AbstractC6951a.f30062D, timeInterpolator);
    }

    /* JADX INFO: renamed from: D */
    private void m27623D(int i8, int i9) {
        TextView textViewM27635l;
        TextView textViewM27635l2;
        if (i8 == i9) {
            return;
        }
        if (i9 != 0 && (textViewM27635l2 = m27635l(i9)) != null) {
            textViewM27635l2.setVisibility(0);
            textViewM27635l2.setAlpha(1.0f);
        }
        if (i8 != 0 && (textViewM27635l = m27635l(i8)) != null) {
            textViewM27635l.setVisibility(4);
            if (i8 == 1) {
                textViewM27635l.setText((CharSequence) null);
            }
        }
        this.f24030n = i9;
    }

    /* JADX INFO: renamed from: M */
    private void m27624M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: renamed from: O */
    private void m27625O(ViewGroup viewGroup, int i8) {
        if (i8 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: P */
    private boolean m27626P(TextView textView, CharSequence charSequence) {
        if (this.f24024h.isLaidOut() && this.f24024h.isEnabled()) {
            return (this.f24031o == this.f24030n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    private void m27627S(int i8, int i9, boolean z8) {
        C5543y c5543y;
        if (i8 == i9) {
            return;
        }
        if (z8) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f24028l = animatorSet;
            ArrayList arrayList = new ArrayList();
            c5543y = this;
            c5543y.m27632h(arrayList, this.f24040x, this.f24041y, 2, i8, i9);
            c5543y.m27632h(arrayList, c5543y.f24033q, c5543y.f24034r, 1, i8, i9);
            AbstractC7134b.m33632a(animatorSet, arrayList);
            animatorSet.addListener(c5543y.new a(i9, m27635l(i8), i8, m27635l(i9)));
            animatorSet.start();
        } else {
            c5543y = this;
            m27623D(i8, i9);
        }
        c5543y.f24024h.m27474q0();
        c5543y.f24024h.m27476w0(z8);
        c5543y.f24024h.m27461C0();
    }

    /* JADX INFO: renamed from: f */
    private boolean m27631f() {
        return (this.f24025i == null || this.f24024h.getEditText() == null) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    private void m27632h(List list, boolean z8, TextView textView, int i8, int i9, int i10) {
        if (textView == null || !z8) {
            return;
        }
        if (i8 == i10 || i8 == i9) {
            ObjectAnimator objectAnimatorM27633i = m27633i(textView, i10 == i8);
            if (i8 == i10 && i9 != 0) {
                objectAnimatorM27633i.setStartDelay(this.f24019c);
            }
            list.add(objectAnimatorM27633i);
            if (i10 != i8 || i9 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorM27634j = m27634j(textView);
            objectAnimatorM27634j.setStartDelay(this.f24019c);
            list.add(objectAnimatorM27634j);
        }
    }

    /* JADX INFO: renamed from: i */
    private ObjectAnimator m27633i(TextView textView, boolean z8) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z8 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z8 ? this.f24018b : this.f24019c);
        objectAnimatorOfFloat.setInterpolator(z8 ? this.f24021e : this.f24022f);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: j */
    private ObjectAnimator m27634j(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f24029m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f24017a);
        objectAnimatorOfFloat.setInterpolator(this.f24020d);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: l */
    private TextView m27635l(int i8) {
        if (i8 == 1) {
            return this.f24034r;
        }
        if (i8 != 2) {
            return null;
        }
        return this.f24041y;
    }

    /* JADX INFO: renamed from: t */
    private int m27636t(boolean z8, int i8, int i9) {
        return z8 ? this.f24023g.getResources().getDimensionPixelSize(i8) : i9;
    }

    /* JADX INFO: renamed from: x */
    private boolean m27637x(int i8) {
        return (i8 != 1 || this.f24034r == null || TextUtils.isEmpty(this.f24032p)) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    private boolean m27638y(int i8) {
        return (i8 != 2 || this.f24041y == null || TextUtils.isEmpty(this.f24039w)) ? false : true;
    }

    /* JADX INFO: renamed from: A */
    boolean m27639A() {
        return this.f24033q;
    }

    /* JADX INFO: renamed from: B */
    boolean m27640B() {
        return this.f24040x;
    }

    /* JADX INFO: renamed from: C */
    void m27641C(TextView textView, int i8) {
        FrameLayout frameLayout;
        if (this.f24025i == null) {
            return;
        }
        if (!m27667z(i8) || (frameLayout = this.f24027k) == null) {
            this.f24025i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i9 = this.f24026j - 1;
        this.f24026j = i9;
        m27625O(this.f24025i, i9);
    }

    /* JADX INFO: renamed from: E */
    void m27642E(int i8) {
        this.f24036t = i8;
        TextView textView = this.f24034r;
        if (textView != null) {
            textView.setAccessibilityLiveRegion(i8);
        }
    }

    /* JADX INFO: renamed from: F */
    void m27643F(CharSequence charSequence) {
        this.f24035s = charSequence;
        TextView textView = this.f24034r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: G */
    void m27644G(boolean z8) {
        if (this.f24033q == z8) {
            return;
        }
        m27655g();
        if (z8) {
            C3345A c3345a = new C3345A(this.f24023g);
            this.f24034r = c3345a;
            c3345a.setId(AbstractC6955e.f30173J);
            this.f24034r.setTextAlignment(5);
            Typeface typeface = this.f24016B;
            if (typeface != null) {
                this.f24034r.setTypeface(typeface);
            }
            m27645H(this.f24037u);
            m27646I(this.f24038v);
            m27643F(this.f24035s);
            m27642E(this.f24036t);
            this.f24034r.setVisibility(4);
            m27653d(this.f24034r, 0);
        } else {
            m27665v();
            m27641C(this.f24034r, 0);
            this.f24034r = null;
            this.f24024h.m27474q0();
            this.f24024h.m27461C0();
        }
        this.f24033q = z8;
    }

    /* JADX INFO: renamed from: H */
    void m27645H(int i8) {
        this.f24037u = i8;
        TextView textView = this.f24034r;
        if (textView != null) {
            this.f24024h.m27468c0(textView, i8);
        }
    }

    /* JADX INFO: renamed from: I */
    void m27646I(ColorStateList colorStateList) {
        this.f24038v = colorStateList;
        TextView textView = this.f24034r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: J */
    void m27647J(int i8) {
        this.f24042z = i8;
        TextView textView = this.f24041y;
        if (textView != null) {
            AbstractC3486g.m15991m(textView, i8);
        }
    }

    /* JADX INFO: renamed from: K */
    void m27648K(boolean z8) {
        if (this.f24040x == z8) {
            return;
        }
        m27655g();
        if (z8) {
            C3345A c3345a = new C3345A(this.f24023g);
            this.f24041y = c3345a;
            c3345a.setId(AbstractC6955e.f30174K);
            this.f24041y.setTextAlignment(5);
            Typeface typeface = this.f24016B;
            if (typeface != null) {
                this.f24041y.setTypeface(typeface);
            }
            this.f24041y.setVisibility(4);
            this.f24041y.setImportantForAccessibility(2);
            m27647J(this.f24042z);
            m27649L(this.f24015A);
            m27653d(this.f24041y, 1);
        } else {
            m27666w();
            m27641C(this.f24041y, 1);
            this.f24041y = null;
            this.f24024h.m27474q0();
            this.f24024h.m27461C0();
        }
        this.f24040x = z8;
    }

    /* JADX INFO: renamed from: L */
    void m27649L(ColorStateList colorStateList) {
        this.f24015A = colorStateList;
        TextView textView = this.f24041y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: N */
    void m27650N(Typeface typeface) {
        if (typeface != this.f24016B) {
            this.f24016B = typeface;
            m27624M(this.f24034r, typeface);
            m27624M(this.f24041y, typeface);
        }
    }

    /* JADX INFO: renamed from: Q */
    void m27651Q(CharSequence charSequence) {
        m27655g();
        this.f24032p = charSequence;
        this.f24034r.setText(charSequence);
        int i8 = this.f24030n;
        if (i8 != 1) {
            this.f24031o = 1;
        }
        m27627S(i8, this.f24031o, m27626P(this.f24034r, charSequence));
    }

    /* JADX INFO: renamed from: R */
    void m27652R(CharSequence charSequence) {
        m27655g();
        this.f24039w = charSequence;
        this.f24041y.setText(charSequence);
        int i8 = this.f24030n;
        if (i8 != 2) {
            this.f24031o = 2;
        }
        m27627S(i8, this.f24031o, m27626P(this.f24041y, charSequence));
    }

    /* JADX INFO: renamed from: d */
    void m27653d(TextView textView, int i8) {
        if (this.f24025i == null && this.f24027k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f24023g);
            this.f24025i = linearLayout;
            linearLayout.setOrientation(0);
            this.f24024h.addView(this.f24025i, -1, -2);
            this.f24027k = new FrameLayout(this.f24023g);
            this.f24025i.addView(this.f24027k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f24024h.getEditText() != null) {
                m27654e();
            }
        }
        if (m27667z(i8)) {
            this.f24027k.setVisibility(0);
            this.f24027k.addView(textView);
        } else {
            this.f24025i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f24025i.setVisibility(0);
        this.f24026j++;
    }

    /* JADX INFO: renamed from: e */
    void m27654e() {
        if (m27631f()) {
            EditText editText = this.f24024h.getEditText();
            boolean zM1404f = AbstractC0342c.m1404f(this.f24023g);
            this.f24025i.setPaddingRelative(m27636t(zM1404f, AbstractC6953c.f30105D, editText.getPaddingStart()), m27636t(zM1404f, AbstractC6953c.f30106E, this.f24023g.getResources().getDimensionPixelSize(AbstractC6953c.f30104C)), m27636t(zM1404f, AbstractC6953c.f30105D, editText.getPaddingEnd()), 0);
        }
    }

    /* JADX INFO: renamed from: g */
    void m27655g() {
        Animator animator = this.f24028l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: k */
    boolean m27656k() {
        return m27637x(this.f24031o);
    }

    /* JADX INFO: renamed from: m */
    int m27657m() {
        return this.f24036t;
    }

    /* JADX INFO: renamed from: n */
    CharSequence m27658n() {
        return this.f24035s;
    }

    /* JADX INFO: renamed from: o */
    CharSequence m27659o() {
        return this.f24032p;
    }

    /* JADX INFO: renamed from: p */
    int m27660p() {
        TextView textView = this.f24034r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    ColorStateList m27661q() {
        TextView textView = this.f24034r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    CharSequence m27662r() {
        return this.f24039w;
    }

    /* JADX INFO: renamed from: s */
    int m27663s() {
        TextView textView = this.f24041y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: u */
    boolean m27664u() {
        return m27638y(this.f24031o);
    }

    /* JADX INFO: renamed from: v */
    void m27665v() {
        this.f24032p = null;
        m27655g();
        if (this.f24030n == 1) {
            if (!this.f24040x || TextUtils.isEmpty(this.f24039w)) {
                this.f24031o = 0;
            } else {
                this.f24031o = 2;
            }
        }
        m27627S(this.f24030n, this.f24031o, m27626P(this.f24034r, ""));
    }

    /* JADX INFO: renamed from: w */
    void m27666w() {
        m27655g();
        int i8 = this.f24030n;
        if (i8 == 2) {
            this.f24031o = 0;
        }
        m27627S(i8, this.f24031o, m27626P(this.f24041y, ""));
    }

    /* JADX INFO: renamed from: z */
    boolean m27667z(int i8) {
        return i8 == 0 || i8 == 1;
    }
}
