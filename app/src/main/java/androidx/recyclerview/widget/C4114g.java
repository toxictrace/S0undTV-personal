package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4114g extends RecyclerView.AbstractC4091p implements RecyclerView.InterfaceC4095t {

    /* JADX INFO: renamed from: D */
    private static final int[] f19175D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E */
    private static final int[] f19176E = new int[0];

    /* JADX INFO: renamed from: A */
    int f19177A;

    /* JADX INFO: renamed from: B */
    private final Runnable f19178B;

    /* JADX INFO: renamed from: C */
    private final RecyclerView.AbstractC4096u f19179C;

    /* JADX INFO: renamed from: a */
    private final int f19180a;

    /* JADX INFO: renamed from: b */
    private final int f19181b;

    /* JADX INFO: renamed from: c */
    final StateListDrawable f19182c;

    /* JADX INFO: renamed from: d */
    final Drawable f19183d;

    /* JADX INFO: renamed from: e */
    private final int f19184e;

    /* JADX INFO: renamed from: f */
    private final int f19185f;

    /* JADX INFO: renamed from: g */
    private final StateListDrawable f19186g;

    /* JADX INFO: renamed from: h */
    private final Drawable f19187h;

    /* JADX INFO: renamed from: i */
    private final int f19188i;

    /* JADX INFO: renamed from: j */
    private final int f19189j;

    /* JADX INFO: renamed from: k */
    int f19190k;

    /* JADX INFO: renamed from: l */
    int f19191l;

    /* JADX INFO: renamed from: m */
    float f19192m;

    /* JADX INFO: renamed from: n */
    int f19193n;

    /* JADX INFO: renamed from: o */
    int f19194o;

    /* JADX INFO: renamed from: p */
    float f19195p;

    /* JADX INFO: renamed from: s */
    private RecyclerView f19198s;

    /* JADX INFO: renamed from: z */
    final ValueAnimator f19205z;

    /* JADX INFO: renamed from: q */
    private int f19196q = 0;

    /* JADX INFO: renamed from: r */
    private int f19197r = 0;

    /* JADX INFO: renamed from: t */
    private boolean f19199t = false;

    /* JADX INFO: renamed from: u */
    private boolean f19200u = false;

    /* JADX INFO: renamed from: v */
    private int f19201v = 0;

    /* JADX INFO: renamed from: w */
    private int f19202w = 0;

    /* JADX INFO: renamed from: x */
    private final int[] f19203x = new int[2];

    /* JADX INFO: renamed from: y */
    private final int[] f19204y = new int[2];

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4114g.this.m21519q(500);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends RecyclerView.AbstractC4096u {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
        /* JADX INFO: renamed from: b */
        public void mo9354b(RecyclerView recyclerView, int i8, int i9) {
            C4114g.this.m21517B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        private boolean f19208a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f19208a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f19208a) {
                this.f19208a = false;
                return;
            }
            if (((Float) C4114g.this.f19205z.getAnimatedValue()).floatValue() == 0.0f) {
                C4114g c4114g = C4114g.this;
                c4114g.f19177A = 0;
                c4114g.m21523y(0);
            } else {
                C4114g c4114g2 = C4114g.this;
                c4114g2.f19177A = 2;
                c4114g2.m21522v();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C4114g.this.f19182c.setAlpha(iFloatValue);
            C4114g.this.f19183d.setAlpha(iFloatValue);
            C4114g.this.m21522v();
        }
    }

    C4114g(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i8, int i9, int i10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f19205z = valueAnimatorOfFloat;
        this.f19177A = 0;
        this.f19178B = new a();
        this.f19179C = new b();
        this.f19182c = stateListDrawable;
        this.f19183d = drawable;
        this.f19186g = stateListDrawable2;
        this.f19187h = drawable2;
        this.f19184e = Math.max(i8, stateListDrawable.getIntrinsicWidth());
        this.f19185f = Math.max(i8, drawable.getIntrinsicWidth());
        this.f19188i = Math.max(i8, stateListDrawable2.getIntrinsicWidth());
        this.f19189j = Math.max(i8, drawable2.getIntrinsicWidth());
        this.f19180a = i9;
        this.f19181b = i10;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        m21518j(recyclerView);
    }

    /* JADX INFO: renamed from: C */
    private void m21504C(float f9) {
        int[] iArrM21510p = m21510p();
        float fMax = Math.max(iArrM21510p[0], Math.min(iArrM21510p[1], f9));
        if (Math.abs(this.f19191l - fMax) < 2.0f) {
            return;
        }
        int iM21514x = m21514x(this.f19192m, fMax, iArrM21510p, this.f19198s.computeVerticalScrollRange(), this.f19198s.computeVerticalScrollOffset(), this.f19197r);
        if (iM21514x != 0) {
            this.f19198s.scrollBy(0, iM21514x);
        }
        this.f19192m = fMax;
    }

    /* JADX INFO: renamed from: k */
    private void m21505k() {
        this.f19198s.removeCallbacks(this.f19178B);
    }

    /* JADX INFO: renamed from: l */
    private void m21506l() {
        this.f19198s.m20947l1(this);
        this.f19198s.m20950m1(this);
        this.f19198s.m20953n1(this.f19179C);
        m21505k();
    }

    /* JADX INFO: renamed from: m */
    private void m21507m(Canvas canvas) {
        int i8 = this.f19197r;
        int i9 = this.f19188i;
        int i10 = i8 - i9;
        int i11 = this.f19194o;
        int i12 = this.f19193n;
        int i13 = i11 - (i12 / 2);
        this.f19186g.setBounds(0, 0, i12, i9);
        this.f19187h.setBounds(0, 0, this.f19196q, this.f19189j);
        canvas.translate(0.0f, i10);
        this.f19187h.draw(canvas);
        canvas.translate(i13, 0.0f);
        this.f19186g.draw(canvas);
        canvas.translate(-i13, -i10);
    }

    /* JADX INFO: renamed from: n */
    private void m21508n(Canvas canvas) {
        int i8 = this.f19196q;
        int i9 = this.f19184e;
        int i10 = i8 - i9;
        int i11 = this.f19191l;
        int i12 = this.f19190k;
        int i13 = i11 - (i12 / 2);
        this.f19182c.setBounds(0, 0, i9, i12);
        this.f19183d.setBounds(0, 0, this.f19185f, this.f19197r);
        if (!m21512s()) {
            canvas.translate(i10, 0.0f);
            this.f19183d.draw(canvas);
            canvas.translate(0.0f, i13);
            this.f19182c.draw(canvas);
            canvas.translate(-i10, -i13);
            return;
        }
        this.f19183d.draw(canvas);
        canvas.translate(this.f19184e, i13);
        canvas.scale(-1.0f, 1.0f);
        this.f19182c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f19184e, -i13);
    }

    /* JADX INFO: renamed from: o */
    private int[] m21509o() {
        int[] iArr = this.f19204y;
        int i8 = this.f19181b;
        iArr[0] = i8;
        iArr[1] = this.f19196q - i8;
        return iArr;
    }

    /* JADX INFO: renamed from: p */
    private int[] m21510p() {
        int[] iArr = this.f19203x;
        int i8 = this.f19181b;
        iArr[0] = i8;
        iArr[1] = this.f19197r - i8;
        return iArr;
    }

    /* JADX INFO: renamed from: r */
    private void m21511r(float f9) {
        int[] iArrM21509o = m21509o();
        float fMax = Math.max(iArrM21509o[0], Math.min(iArrM21509o[1], f9));
        if (Math.abs(this.f19194o - fMax) < 2.0f) {
            return;
        }
        int iM21514x = m21514x(this.f19195p, fMax, iArrM21509o, this.f19198s.computeHorizontalScrollRange(), this.f19198s.computeHorizontalScrollOffset(), this.f19196q);
        if (iM21514x != 0) {
            this.f19198s.scrollBy(iM21514x, 0);
        }
        this.f19195p = fMax;
    }

    /* JADX INFO: renamed from: s */
    private boolean m21512s() {
        return this.f19198s.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: w */
    private void m21513w(int i8) {
        m21505k();
        this.f19198s.postDelayed(this.f19178B, i8);
    }

    /* JADX INFO: renamed from: x */
    private int m21514x(float f9, float f10, int[] iArr, int i8, int i9, int i10) {
        int i11 = iArr[1] - iArr[0];
        if (i11 == 0) {
            return 0;
        }
        int i12 = i8 - i10;
        int i13 = (int) (((f10 - f9) / i11) * i12);
        int i14 = i9 + i13;
        if (i14 >= i12 || i14 < 0) {
            return 0;
        }
        return i13;
    }

    /* JADX INFO: renamed from: z */
    private void m21515z() {
        this.f19198s.m20937i(this);
        this.f19198s.m20942k(this);
        this.f19198s.m20945l(this.f19179C);
    }

    /* JADX INFO: renamed from: A */
    public void m21516A() {
        int i8 = this.f19177A;
        if (i8 != 0) {
            if (i8 != 3) {
                return;
            } else {
                this.f19205z.cancel();
            }
        }
        this.f19177A = 1;
        ValueAnimator valueAnimator = this.f19205z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f19205z.setDuration(500L);
        this.f19205z.setStartDelay(0L);
        this.f19205z.start();
    }

    /* JADX INFO: renamed from: B */
    void m21517B(int i8, int i9) {
        int iComputeVerticalScrollRange = this.f19198s.computeVerticalScrollRange();
        int i10 = this.f19197r;
        this.f19199t = iComputeVerticalScrollRange - i10 > 0 && i10 >= this.f19180a;
        int iComputeHorizontalScrollRange = this.f19198s.computeHorizontalScrollRange();
        int i11 = this.f19196q;
        boolean z8 = iComputeHorizontalScrollRange - i11 > 0 && i11 >= this.f19180a;
        this.f19200u = z8;
        boolean z9 = this.f19199t;
        if (!z9 && !z8) {
            if (this.f19201v != 0) {
                m21523y(0);
                return;
            }
            return;
        }
        if (z9) {
            float f9 = i10;
            this.f19191l = (int) ((f9 * (i9 + (f9 / 2.0f))) / iComputeVerticalScrollRange);
            this.f19190k = Math.min(i10, (i10 * i10) / iComputeVerticalScrollRange);
        }
        if (this.f19200u) {
            float f10 = i11;
            this.f19194o = (int) ((f10 * (i8 + (f10 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f19193n = Math.min(i11, (i11 * i11) / iComputeHorizontalScrollRange);
        }
        int i12 = this.f19201v;
        if (i12 == 0 || i12 == 1) {
            m21523y(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4095t
    /* JADX INFO: renamed from: a */
    public void mo21235a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f19201v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM21521u = m21521u(motionEvent.getX(), motionEvent.getY());
            boolean zM21520t = m21520t(motionEvent.getX(), motionEvent.getY());
            if (zM21521u || zM21520t) {
                if (zM21520t) {
                    this.f19202w = 1;
                    this.f19195p = (int) motionEvent.getX();
                } else if (zM21521u) {
                    this.f19202w = 2;
                    this.f19192m = (int) motionEvent.getY();
                }
                m21523y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f19201v == 2) {
            this.f19192m = 0.0f;
            this.f19195p = 0.0f;
            m21523y(1);
            this.f19202w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f19201v == 2) {
            m21516A();
            if (this.f19202w == 1) {
                m21511r(motionEvent.getX());
            }
            if (this.f19202w == 2) {
                m21504C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4095t
    /* JADX INFO: renamed from: b */
    public boolean mo21236b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i8 = this.f19201v;
        if (i8 != 1) {
            return i8 == 2;
        }
        boolean zM21521u = m21521u(motionEvent.getX(), motionEvent.getY());
        boolean zM21520t = m21520t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zM21521u && !zM21520t)) {
            return false;
        }
        if (zM21520t) {
            this.f19202w = 1;
            this.f19195p = (int) motionEvent.getX();
        } else if (zM21521u) {
            this.f19202w = 2;
            this.f19192m = (int) motionEvent.getY();
        }
        m21523y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4091p
    /* JADX INFO: renamed from: i */
    public void mo20516i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C4071B c4071b) {
        if (this.f19196q != this.f19198s.getWidth() || this.f19197r != this.f19198s.getHeight()) {
            this.f19196q = this.f19198s.getWidth();
            this.f19197r = this.f19198s.getHeight();
            m21523y(0);
        } else if (this.f19177A != 0) {
            if (this.f19199t) {
                m21508n(canvas);
            }
            if (this.f19200u) {
                m21507m(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m21518j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f19198s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m21506l();
        }
        this.f19198s = recyclerView;
        if (recyclerView != null) {
            m21515z();
        }
    }

    /* JADX INFO: renamed from: q */
    void m21519q(int i8) {
        int i9 = this.f19177A;
        if (i9 == 1) {
            this.f19205z.cancel();
        } else if (i9 != 2) {
            return;
        }
        this.f19177A = 3;
        ValueAnimator valueAnimator = this.f19205z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f19205z.setDuration(i8);
        this.f19205z.start();
    }

    /* JADX INFO: renamed from: t */
    boolean m21520t(float f9, float f10) {
        if (f10 < this.f19197r - this.f19188i) {
            return false;
        }
        int i8 = this.f19194o;
        int i9 = this.f19193n;
        return f9 >= ((float) (i8 - (i9 / 2))) && f9 <= ((float) (i8 + (i9 / 2)));
    }

    /* JADX INFO: renamed from: u */
    boolean m21521u(float f9, float f10) {
        if (m21512s()) {
            if (f9 > this.f19184e) {
                return false;
            }
        } else if (f9 < this.f19196q - this.f19184e) {
            return false;
        }
        int i8 = this.f19191l;
        int i9 = this.f19190k;
        return f10 >= ((float) (i8 - (i9 / 2))) && f10 <= ((float) (i8 + (i9 / 2)));
    }

    /* JADX INFO: renamed from: v */
    void m21522v() {
        this.f19198s.invalidate();
    }

    /* JADX INFO: renamed from: y */
    void m21523y(int i8) {
        if (i8 == 2 && this.f19201v != 2) {
            this.f19182c.setState(f19175D);
            m21505k();
        }
        if (i8 == 0) {
            m21522v();
        } else {
            m21516A();
        }
        if (this.f19201v == 2 && i8 != 2) {
            this.f19182c.setState(f19176E);
            m21513w(1200);
        } else if (i8 == 1) {
            m21513w(1500);
        }
        this.f19201v = i8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4095t
    /* JADX INFO: renamed from: c */
    public void mo21237c(boolean z8) {
    }
}
