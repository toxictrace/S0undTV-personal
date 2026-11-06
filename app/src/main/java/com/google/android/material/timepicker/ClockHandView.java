package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.internal.AbstractC5483n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p014B4.AbstractC0186a;
import p023C4.AbstractC0264d;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;
import p404r4.AbstractC7133a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: A */
    private final RectF f24076A;

    /* JADX INFO: renamed from: B */
    private final int f24077B;

    /* JADX INFO: renamed from: C */
    private float f24078C;

    /* JADX INFO: renamed from: D */
    private boolean f24079D;

    /* JADX INFO: renamed from: E */
    private double f24080E;

    /* JADX INFO: renamed from: F */
    private int f24081F;

    /* JADX INFO: renamed from: G */
    private int f24082G;

    /* JADX INFO: renamed from: n */
    private final int f24083n;

    /* JADX INFO: renamed from: o */
    private final TimeInterpolator f24084o;

    /* JADX INFO: renamed from: p */
    private final ValueAnimator f24085p;

    /* JADX INFO: renamed from: q */
    private boolean f24086q;

    /* JADX INFO: renamed from: r */
    private float f24087r;

    /* JADX INFO: renamed from: s */
    private float f24088s;

    /* JADX INFO: renamed from: t */
    private boolean f24089t;

    /* JADX INFO: renamed from: u */
    private final int f24090u;

    /* JADX INFO: renamed from: v */
    private boolean f24091v;

    /* JADX INFO: renamed from: w */
    private final List f24092w;

    /* JADX INFO: renamed from: x */
    private final int f24093x;

    /* JADX INFO: renamed from: y */
    private final float f24094y;

    /* JADX INFO: renamed from: z */
    private final Paint f24095z;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5550a extends AnimatorListenerAdapter {
        C5550a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC5551b {
        /* JADX INFO: renamed from: a */
        void mo27689a(float f9, boolean z8);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6951a.f30086q);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m27691a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.m27699r(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    /* JADX INFO: renamed from: c */
    private void m27692c(float f9, float f10) {
        this.f24082G = AbstractC0186a.m730b((float) (getWidth() / 2), (float) (getHeight() / 2), f9, f10) > ((float) m27695i(2)) + AbstractC5483n.m27243c(getContext(), 12) ? 1 : 2;
    }

    /* JADX INFO: renamed from: d */
    private void m27693d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iM27695i = m27695i(this.f24082G);
        float f9 = width;
        float f10 = iM27695i;
        float fCos = (((float) Math.cos(this.f24080E)) * f10) + f9;
        float f11 = height;
        float fSin = (f10 * ((float) Math.sin(this.f24080E))) + f11;
        this.f24095z.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f24093x, this.f24095z);
        double dSin = Math.sin(this.f24080E);
        double dCos = Math.cos(this.f24080E);
        double d9 = iM27695i - this.f24093x;
        this.f24095z.setStrokeWidth(this.f24077B);
        canvas.drawLine(f9, f11, width + ((int) (dCos * d9)), height + ((int) (d9 * dSin)), this.f24095z);
        canvas.drawCircle(f9, f11, this.f24094y, this.f24095z);
    }

    /* JADX INFO: renamed from: g */
    private int m27694g(float f9, float f10) {
        int degrees = (int) Math.toDegrees(Math.atan2(f10 - (getHeight() / 2), f9 - (getWidth() / 2)));
        int i8 = degrees + 90;
        return i8 < 0 ? degrees + 450 : i8;
    }

    /* JADX INFO: renamed from: i */
    private int m27695i(int i8) {
        return i8 == 2 ? Math.round(this.f24081F * 0.66f) : this.f24081F;
    }

    /* JADX INFO: renamed from: k */
    private Pair m27696k(float f9) {
        float fM27703h = m27703h();
        if (Math.abs(fM27703h - f9) > 180.0f) {
            if (fM27703h > 180.0f && f9 < 180.0f) {
                f9 += 360.0f;
            }
            if (fM27703h < 180.0f && f9 > 180.0f) {
                fM27703h += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fM27703h), Float.valueOf(f9));
    }

    /* JADX INFO: renamed from: l */
    private boolean m27697l(float f9, float f10, boolean z8, boolean z9, boolean z10) {
        float fM27694g = m27694g(f9, f10);
        boolean z11 = false;
        boolean z12 = m27703h() != fM27694g;
        if (z9 && z12) {
            return true;
        }
        if (!z12 && !z8) {
            return false;
        }
        if (z10 && this.f24086q) {
            z11 = true;
        }
        m27708q(fM27694g, z11);
        return true;
    }

    /* JADX INFO: renamed from: m */
    private void m27698m() {
        this.f24085p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClockHandView.m27691a(this.f24107a, valueAnimator);
            }
        });
        this.f24085p.addListener(new C5550a());
    }

    /* JADX INFO: renamed from: r */
    private void m27699r(float f9, boolean z8) {
        float f10 = f9 % 360.0f;
        this.f24078C = f10;
        this.f24080E = Math.toRadians(f10 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM27695i = m27695i(this.f24082G);
        float fCos = width + (((float) Math.cos(this.f24080E)) * fM27695i);
        float fSin = height + (fM27695i * ((float) Math.sin(this.f24080E)));
        RectF rectF = this.f24076A;
        int i8 = this.f24093x;
        rectF.set(fCos - i8, fSin - i8, fCos + i8, fSin + i8);
        Iterator it = this.f24092w.iterator();
        while (it.hasNext()) {
            ((InterfaceC5551b) it.next()).mo27689a(f10, z8);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public void m27700b(InterfaceC5551b interfaceC5551b) {
        this.f24092w.add(interfaceC5551b);
    }

    /* JADX INFO: renamed from: e */
    int m27701e() {
        return this.f24082G;
    }

    /* JADX INFO: renamed from: f */
    public RectF m27702f() {
        return this.f24076A;
    }

    /* JADX INFO: renamed from: h */
    public float m27703h() {
        return this.f24078C;
    }

    /* JADX INFO: renamed from: j */
    public int m27704j() {
        return this.f24093x;
    }

    /* JADX INFO: renamed from: n */
    public void m27705n(int i8) {
        this.f24081F = i8;
        invalidate();
    }

    /* JADX INFO: renamed from: o */
    void m27706o(int i8) {
        this.f24082G = i8;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m27693d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        if (this.f24085p.isRunning()) {
            return;
        }
        m27707p(m27703h());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        boolean z9;
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        float x8 = motionEvent.getX();
        float y8 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f24087r = x8;
            this.f24088s = y8;
            this.f24089t = true;
            this.f24079D = false;
            z8 = true;
            z9 = false;
            z10 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i8 = (int) (x8 - this.f24087r);
            int i9 = (int) (y8 - this.f24088s);
            this.f24089t = (i8 * i8) + (i9 * i9) > this.f24090u;
            z9 = this.f24079D;
            boolean z11 = actionMasked == 1;
            if (this.f24091v) {
                m27692c(x8, y8);
            }
            z10 = z11;
            z8 = false;
        } else {
            z9 = false;
            z8 = false;
            z10 = false;
        }
        this.f24079D |= m27697l(x8, y8, z9, z8, z10);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m27707p(float f9) {
        m27708q(f9, false);
    }

    /* JADX INFO: renamed from: q */
    public void m27708q(float f9, boolean z8) {
        this.f24085p.cancel();
        if (!z8) {
            m27699r(f9, false);
            return;
        }
        Pair pairM27696k = m27696k(f9);
        this.f24085p.setFloatValues(((Float) pairM27696k.first).floatValue(), ((Float) pairM27696k.second).floatValue());
        this.f24085p.setDuration(this.f24083n);
        this.f24085p.setInterpolator(this.f24084o);
        this.f24085p.start();
    }

    /* JADX INFO: renamed from: s */
    void m27709s(boolean z8) {
        if (this.f24091v && !z8) {
            this.f24082G = 1;
        }
        this.f24091v = z8;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f24085p = new ValueAnimator();
        this.f24092w = new ArrayList();
        Paint paint = new Paint();
        this.f24095z = paint;
        this.f24076A = new RectF();
        this.f24082G = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30310G0, i8, AbstractC6959i.f30265m);
        this.f24083n = AbstractC0264d.m1116f(context, AbstractC6951a.f30091v, 200);
        this.f24084o = AbstractC0264d.m1117g(context, AbstractC6951a.f30061C, AbstractC7133a.f31092b);
        this.f24081F = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30324I0, 0);
        this.f24093x = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30331J0, 0);
        Resources resources = getResources();
        this.f24077B = resources.getDimensionPixelSize(AbstractC6953c.f30151t);
        this.f24094y = resources.getDimensionPixelSize(AbstractC6953c.f30149r);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC6960j.f30317H0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m27707p(0.0f);
        this.f24090u = ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        m27698m();
    }
}
