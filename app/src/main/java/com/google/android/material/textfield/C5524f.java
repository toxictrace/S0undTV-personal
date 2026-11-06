package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import p023C4.AbstractC0264d;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6954d;
import p395q4.AbstractC6958h;
import p404r4.AbstractC7133a;

/* JADX INFO: renamed from: com.google.android.material.textfield.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5524f extends AbstractC5540v {

    /* JADX INFO: renamed from: e */
    private final int f23944e;

    /* JADX INFO: renamed from: f */
    private final int f23945f;

    /* JADX INFO: renamed from: g */
    private final TimeInterpolator f23946g;

    /* JADX INFO: renamed from: h */
    private final TimeInterpolator f23947h;

    /* JADX INFO: renamed from: i */
    private EditText f23948i;

    /* JADX INFO: renamed from: j */
    private final View.OnClickListener f23949j;

    /* JADX INFO: renamed from: k */
    private final View.OnFocusChangeListener f23950k;

    /* JADX INFO: renamed from: l */
    private AnimatorSet f23951l;

    /* JADX INFO: renamed from: m */
    private ValueAnimator f23952m;

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C5524f.this.f24012b.m27575c0(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C5524f.this.f24012b.m27575c0(false);
        }
    }

    C5524f(C5539u c5539u) {
        super(c5539u);
        this.f23949j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5524f.m27486v(this.f23939n, view);
            }
        };
        this.f23950k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z8) {
                C5524f c5524f = this.f23940a;
                c5524f.m27481A(c5524f.m27485E());
            }
        };
        this.f23944e = AbstractC0264d.m1116f(c5539u.getContext(), AbstractC6951a.f30095z, 100);
        this.f23945f = AbstractC0264d.m1116f(c5539u.getContext(), AbstractC6951a.f30095z, 150);
        this.f23946g = AbstractC0264d.m1117g(c5539u.getContext(), AbstractC6951a.f30062D, AbstractC7133a.f31091a);
        this.f23947h = AbstractC0264d.m1117g(c5539u.getContext(), AbstractC6951a.f30061C, AbstractC7133a.f31094d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m27481A(boolean z8) {
        boolean z9 = this.f24012b.m27555H() == z8;
        if (z8 && !this.f23951l.isRunning()) {
            this.f23952m.cancel();
            this.f23951l.start();
            if (z9) {
                this.f23951l.end();
                return;
            }
            return;
        }
        if (z8) {
            return;
        }
        this.f23951l.cancel();
        this.f23952m.start();
        if (z9) {
            this.f23952m.end();
        }
    }

    /* JADX INFO: renamed from: B */
    private ValueAnimator m27482B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f23946g);
        valueAnimatorOfFloat.setDuration(this.f23944e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5524f.m27488x(this.f23941a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: C */
    private ValueAnimator m27483C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f23947h);
        valueAnimatorOfFloat.setDuration(this.f23945f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5524f.m27489y(this.f23943a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: D */
    private void m27484D() {
        ValueAnimator valueAnimatorM27483C = m27483C();
        ValueAnimator valueAnimatorM27482B = m27482B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f23951l = animatorSet;
        animatorSet.playTogether(valueAnimatorM27483C, valueAnimatorM27482B);
        this.f23951l.addListener(new a());
        ValueAnimator valueAnimatorM27482B2 = m27482B(1.0f, 0.0f);
        this.f23952m = valueAnimatorM27482B2;
        valueAnimatorM27482B2.addListener(new b());
    }

    /* JADX INFO: renamed from: E */
    private boolean m27485E() {
        EditText editText = this.f23948i;
        if (editText == null) {
            return false;
        }
        return (editText.hasFocus() || this.f24014d.hasFocus()) && ((this.f23948i.getText().length() > 0) || (this.f24012b.m27604y() != null));
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m27486v(C5524f c5524f, View view) {
        EditText editText = c5524f.f23948i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (view.hasFocus()) {
            c5524f.f23948i.requestFocus();
        }
        if (text != null) {
            text.clear();
        }
        c5524f.m27610r();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m27488x(C5524f c5524f, ValueAnimator valueAnimator) {
        c5524f.getClass();
        c5524f.f24014d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m27489y(C5524f c5524f, ValueAnimator valueAnimator) {
        c5524f.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c5524f.f24014d.setScaleX(fFloatValue);
        c5524f.f24014d.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: a */
    void mo27491a(Editable editable) {
        if (this.f24012b.m27604y() != null) {
            return;
        }
        m27481A(m27485E());
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: c */
    int mo27349c() {
        return AbstractC6958h.f30233g;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: d */
    int mo27350d() {
        return AbstractC6954d.f30162e;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: e */
    View.OnFocusChangeListener mo27492e() {
        return this.f23950k;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: f */
    View.OnClickListener mo27351f() {
        return this.f23949j;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: g */
    View.OnFocusChangeListener mo27493g() {
        return this.f23950k;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: n */
    public void mo27354n(EditText editText) {
        this.f23948i = editText;
        this.f24011a.setEndIconVisible(m27485E());
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: q */
    void mo27494q(boolean z8) {
        if (this.f24012b.m27604y() == null) {
            return;
        }
        m27481A(z8);
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: s */
    void mo27355s() {
        m27484D();
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: u */
    void mo27356u() {
        EditText editText = this.f23948i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23942n.m27481A(true);
                }
            });
        }
    }
}
