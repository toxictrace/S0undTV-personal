package androidx.leanback.app;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import androidx.leanback.widget.AbstractC3719Z;
import androidx.leanback.widget.AbstractC3721a0;
import androidx.leanback.widget.AbstractC3723b0;
import androidx.leanback.widget.C3740k;
import p382p0.AbstractC6840a;

/* JADX INFO: renamed from: androidx.leanback.app.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3618g {

    /* JADX INFO: renamed from: a */
    private final C3740k f16098a;

    /* JADX INFO: renamed from: b */
    private AbstractC3721a0 f16099b;

    /* JADX INFO: renamed from: d */
    ValueAnimator f16101d;

    /* JADX INFO: renamed from: e */
    Drawable f16102e;

    /* JADX INFO: renamed from: c */
    private int f16100c = 0;

    /* JADX INFO: renamed from: g */
    d f16104g = new d();

    /* JADX INFO: renamed from: f */
    private boolean f16103f = true;

    /* JADX INFO: renamed from: androidx.leanback.app.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC3723b0 {
        a() {
        }

        @Override // androidx.leanback.widget.AbstractC3723b0
        /* JADX INFO: renamed from: c */
        public void mo17724c(float f9) {
            if (f9 == 1.0f) {
                C3618g.this.m17723g(2);
            } else {
                C3618g.this.m17723g(1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C3618g.this.f16102e.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f));
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.g$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class d extends AbstractC6840a.a {
        d() {
        }
    }

    C3618g(AbstractC6840a abstractC6840a, C3740k c3740k, Drawable drawable) {
        this.f16098a = c3740k;
        this.f16102e = drawable;
        drawable.setAlpha(255);
        m17721e();
    }

    /* JADX INFO: renamed from: a */
    private void m17717a() {
        int i8 = this.f16100c;
        if (i8 == 1) {
            m17718b(false);
        } else {
            if (i8 != 2) {
                return;
            }
            m17718b(false);
        }
    }

    /* JADX INFO: renamed from: b */
    void m17718b(boolean z8) {
        m17719c(z8, false);
    }

    /* JADX INFO: renamed from: c */
    void m17719c(boolean z8, boolean z9) {
        boolean z10 = !z8;
        if (this.f16103f == z10) {
            if (z9) {
                ValueAnimator valueAnimator = this.f16101d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.f16101d = null;
                }
                Drawable drawable = this.f16102e;
                if (drawable != null) {
                    drawable.setAlpha(z8 ? 0 : 255);
                    return;
                }
                return;
            }
            return;
        }
        this.f16103f = z10;
        ValueAnimator valueAnimator2 = this.f16101d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f16101d = null;
        }
        float f9 = z8 ? 1.0f : 0.0f;
        float f10 = z8 ? 0.0f : 1.0f;
        Drawable drawable2 = this.f16102e;
        if (drawable2 == null) {
            return;
        }
        if (z9) {
            drawable2.setAlpha(z8 ? 0 : 255);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f9, f10);
        this.f16101d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f16101d.addUpdateListener(new b());
        this.f16101d.addListener(new c());
        this.f16101d.start();
    }

    /* JADX INFO: renamed from: d */
    boolean m17720d() {
        return this.f16100c == 1;
    }

    /* JADX INFO: renamed from: e */
    void m17721e() {
        if (this.f16099b != null) {
            return;
        }
        AbstractC3719Z.a aVarM18622p = this.f16098a.m18622p();
        this.f16099b = this.f16098a.m18505a(aVarM18622p.m18518b(1.0f), aVarM18622p.m18518b(0.0f)).m18539f(new a());
        this.f16098a.mo18514j();
    }

    /* JADX INFO: renamed from: f */
    void m17722f() {
        this.f16098a.m18512h(this.f16099b);
    }

    /* JADX INFO: renamed from: g */
    void m17723g(int i8) {
        if (i8 == this.f16100c) {
            return;
        }
        this.f16100c = i8;
        m17717a();
    }

    /* JADX INFO: renamed from: androidx.leanback.app.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Animator.AnimatorListener {
        c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3618g.this.f16101d = null;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
