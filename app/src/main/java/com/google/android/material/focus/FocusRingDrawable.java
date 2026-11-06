package com.google.android.material.focus;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.animation.OvershootInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p032D4.AbstractC0341b;
import p059G4.C0718h;
import p059G4.C0723m;
import p059G4.C0724n;
import p059G4.C0728r;
import p059G4.InterfaceC0722l;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class FocusRingDrawable extends DrawableWrapper {

    /* JADX INFO: renamed from: C */
    private static final Drawable f23579C = new ColorDrawable(0);

    /* JADX INFO: renamed from: D */
    private static final int[] f23580D = {R.attr.state_focused, R.attr.state_window_focused};

    /* JADX INFO: renamed from: E */
    private static final TimeInterpolator f23581E = new OvershootInterpolator(4.0f);

    /* JADX INFO: renamed from: F */
    private static final FloatProperty f23582F = new C5459a("interpolation");

    /* JADX INFO: renamed from: A */
    private boolean f23583A;

    /* JADX INFO: renamed from: B */
    private C5461c f23584B;

    /* JADX INFO: renamed from: n */
    private final Paint f23585n;

    /* JADX INFO: renamed from: o */
    private final RectF f23586o;

    /* JADX INFO: renamed from: p */
    private final Rect f23587p;

    /* JADX INFO: renamed from: q */
    private final Path f23588q;

    /* JADX INFO: renamed from: r */
    private final Path f23589r;

    /* JADX INFO: renamed from: s */
    private final Matrix f23590s;

    /* JADX INFO: renamed from: t */
    private final C0724n f23591t;

    /* JADX INFO: renamed from: u */
    private WeakReference f23592u;

    /* JADX INFO: renamed from: v */
    private float f23593v;

    /* JADX INFO: renamed from: w */
    private ObjectAnimator f23594w;

    /* JADX INFO: renamed from: x */
    private float f23595x;

    /* JADX INFO: renamed from: y */
    private boolean f23596y;

    /* JADX INFO: renamed from: z */
    private boolean f23597z;

    /* JADX INFO: renamed from: com.google.android.material.focus.FocusRingDrawable$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5459a extends FloatProperty {
        C5459a(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(FocusRingDrawable focusRingDrawable) {
            return Float.valueOf(focusRingDrawable.f23595x);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(FocusRingDrawable focusRingDrawable, float f9) {
            focusRingDrawable.f23595x = f9;
            focusRingDrawable.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.focus.FocusRingDrawable$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5460b extends AnimatorListenerAdapter {
        C5460b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            FocusRingDrawable.this.f23595x = 1.0f;
            FocusRingDrawable.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.focus.FocusRingDrawable$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class C5461c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        Drawable.ConstantState f23599a;

        /* JADX INFO: renamed from: b */
        int f23600b;

        /* JADX INFO: renamed from: c */
        private boolean f23601c;

        /* JADX INFO: renamed from: d */
        private int f23602d;

        /* JADX INFO: renamed from: e */
        private boolean f23603e;

        /* JADX INFO: renamed from: f */
        private int f23604f;

        /* JADX INFO: renamed from: g */
        private int f23605g;

        /* JADX INFO: renamed from: h */
        private int f23606h;

        /* JADX INFO: renamed from: i */
        private int f23607i;

        /* JADX INFO: renamed from: j */
        private float f23608j;

        /* JADX INFO: renamed from: k */
        private int f23609k;

        /* JADX INFO: renamed from: l */
        private float f23610l;

        /* JADX INFO: renamed from: m */
        private int f23611m;

        /* JADX INFO: renamed from: n */
        private float f23612n;

        /* JADX INFO: renamed from: o */
        private int f23613o;

        /* JADX INFO: renamed from: p */
        private float f23614p;

        /* JADX INFO: renamed from: q */
        private int f23615q;

        /* JADX INFO: renamed from: r */
        private float f23616r;

        /* JADX INFO: renamed from: s */
        private int f23617s;

        /* JADX INFO: renamed from: t */
        private InterfaceC0722l f23618t;

        /* JADX INFO: renamed from: u */
        private int f23619u;

        /* JADX INFO: renamed from: v */
        private int f23620v;

        /* JADX INFO: renamed from: w */
        private Rect f23621w;

        /* JADX INFO: renamed from: x */
        private int[] f23622x;

        C5461c(C5461c c5461c) {
            this.f23600b = 0;
            this.f23601c = false;
            this.f23602d = Integer.MIN_VALUE;
            this.f23603e = false;
            this.f23604f = Integer.MIN_VALUE;
            this.f23605g = Integer.MIN_VALUE;
            this.f23606h = Integer.MIN_VALUE;
            this.f23607i = Integer.MIN_VALUE;
            this.f23608j = Float.NaN;
            this.f23609k = Integer.MIN_VALUE;
            this.f23610l = Float.NaN;
            this.f23611m = Integer.MIN_VALUE;
            this.f23612n = Float.NaN;
            this.f23613o = Integer.MIN_VALUE;
            this.f23614p = Float.NaN;
            this.f23615q = Integer.MIN_VALUE;
            this.f23616r = Float.NaN;
            this.f23617s = Integer.MIN_VALUE;
            this.f23618t = null;
            this.f23619u = Integer.MIN_VALUE;
            this.f23620v = Integer.MIN_VALUE;
            this.f23621w = null;
            this.f23622x = FocusRingDrawable.f23580D;
            if (c5461c != null) {
                this.f23599a = c5461c.f23599a;
                this.f23600b = c5461c.f23600b;
                this.f23601c = c5461c.f23601c;
                this.f23602d = c5461c.f23602d;
                this.f23603e = c5461c.f23603e;
                this.f23604f = c5461c.f23604f;
                this.f23605g = c5461c.f23605g;
                this.f23606h = c5461c.f23606h;
                this.f23607i = c5461c.f23607i;
                this.f23608j = c5461c.f23608j;
                this.f23609k = c5461c.f23609k;
                this.f23610l = c5461c.f23610l;
                this.f23611m = c5461c.f23611m;
                this.f23612n = c5461c.f23612n;
                this.f23613o = c5461c.f23613o;
                this.f23614p = c5461c.f23614p;
                this.f23615q = c5461c.f23615q;
                this.f23616r = c5461c.f23616r;
                this.f23617s = c5461c.f23617s;
                this.f23619u = c5461c.f23619u;
                this.f23620v = c5461c.f23620v;
                InterfaceC0722l interfaceC0722l = c5461c.f23618t;
                if (interfaceC0722l instanceof C0723m) {
                    this.f23618t = ((C0723m) interfaceC0722l).m3293E().m3326m();
                } else if (interfaceC0722l instanceof C0728r) {
                    this.f23618t = ((C0728r) interfaceC0722l).m3417l().m3429j();
                } else {
                    this.f23618t = interfaceC0722l;
                }
                if (c5461c.f23621w != null) {
                    this.f23621w = new Rect(c5461c.f23621w);
                }
                int[] iArr = c5461c.f23622x;
                this.f23622x = Arrays.copyOf(iArr, iArr.length);
            }
        }

        /* JADX INFO: renamed from: Q */
        boolean m27105Q() {
            return this.f23599a != null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            Drawable.ConstantState constantState = this.f23599a;
            return (constantState != null ? constantState.getChangingConfigurations() : 0) | this.f23600b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new FocusRingDrawable(this, null, 0 == true ? 1 : 0);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new FocusRingDrawable(this, resources, null);
        }
    }

    /* synthetic */ FocusRingDrawable(C5461c c5461c, Resources resources, C5459a c5459a) {
        this(c5461c, resources);
    }

    /* JADX INFO: renamed from: B */
    private static boolean m27024B(Context context) {
        return Build.VERSION.SDK_INT >= 24 && AbstractC0341b.m1389d(context.getTheme(), AbstractC6951a.f30079j, false);
    }

    /* JADX INFO: renamed from: C */
    private InterfaceC0722l m27025C(Drawable drawable) {
        if (drawable instanceof ShapeDrawable) {
            return m27027E((ShapeDrawable) drawable);
        }
        if (drawable instanceof GradientDrawable) {
            return m27026D((GradientDrawable) drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    private InterfaceC0722l m27026D(GradientDrawable gradientDrawable) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        float[] fArrM27046n = m27046n(gradientDrawable);
        if (fArrM27046n != null) {
            return C0723m.m3278f().m3320C(Math.min(fArrM27046n[0], fArrM27046n[1])).m3324G(Math.min(fArrM27046n[2], fArrM27046n[3])).m3337y(Math.min(fArrM27046n[4], fArrM27046n[5])).m3333u(Math.min(fArrM27046n[6], fArrM27046n[7])).m3326m();
        }
        float fM27047o = m27047o(gradientDrawable);
        if (fM27047o > 0.0f) {
            return C0723m.m3278f().m3327o(fM27047o).m3326m();
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    private InterfaceC0722l m27027E(ShapeDrawable shapeDrawable) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        Outline outline = new Outline();
        shapeDrawable.getOutline(outline);
        if (outline.getRadius() > 0.0f) {
            return C0723m.m3278f().m3327o(outline.getRadius()).m3326m();
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    private void m27028G() {
        this.f23585n.setStyle(Paint.Style.STROKE);
        if (Float.isNaN(this.f23584B.f23608j)) {
            return;
        }
        this.f23585n.setStrokeWidth(this.f23584B.f23608j);
    }

    /* JADX INFO: renamed from: H */
    private void m27029H(InterfaceC0722l interfaceC0722l) {
        m27036d(this.f23586o);
        C0723m c0723mMo3274b = interfaceC0722l.mo3274b(f23580D);
        if (!c0723mMo3274b.m3292D(this.f23586o)) {
            this.f23591t.m3351d(c0723mMo3274b, null, 1.0f, this.f23586o, null, this.f23589r);
            this.f23593v = -1.0f;
        } else {
            float fM27039g = m27039g();
            this.f23586o.inset(fM27039g, fM27039g);
            this.f23593v = c0723mMo3274b.m3304z().mo3178a(this.f23586o);
            this.f23589r.reset();
        }
    }

    /* JADX INFO: renamed from: I */
    private void m27030I(TypedArray typedArray, Resources.Theme theme) {
        TypedValue typedValueM1387b;
        if (this.f23584B.f23602d != Integer.MIN_VALUE && (typedValueM1387b = AbstractC0341b.m1387b(theme, this.f23584B.f23602d)) != null) {
            this.f23584B.f23601c = typedValueM1387b.data != 0;
            this.f23584B.f23603e = true;
        }
        if (!this.f23584B.f23603e) {
            C5461c c5461c = this.f23584B;
            c5461c.f23601c = AbstractC0341b.m1389d(theme, AbstractC6951a.f30079j, c5461c.f23601c);
        }
        if (this.f23584B.f23601c) {
            C5461c c5461c2 = this.f23584B;
            c5461c2.f23604f = m27056x(c5461c2.f23604f, theme, this.f23584B.f23605g, typedArray, AbstractC6960j.f30449c1, -16777216);
            C5461c c5461c3 = this.f23584B;
            c5461c3.f23606h = m27056x(c5461c3.f23606h, theme, this.f23584B.f23607i, typedArray, AbstractC6960j.f30422Y0, -1);
            C5461c c5461c4 = this.f23584B;
            c5461c4.f23608j = m27057y(c5461c4.f23608j, theme, this.f23584B.f23609k, typedArray, AbstractC6960j.f30456d1, AbstractC6953c.f30124W);
            C5461c c5461c5 = this.f23584B;
            c5461c5.f23610l = m27057y(c5461c5.f23610l, theme, this.f23584B.f23611m, typedArray, AbstractC6960j.f30435a1, AbstractC6953c.f30123V);
            C5461c c5461c6 = this.f23584B;
            c5461c6.f23612n = m27057y(c5461c6.f23612n, theme, this.f23584B.f23613o, typedArray, AbstractC6960j.f30463e1, 0);
            C5461c c5461c7 = this.f23584B;
            c5461c7.f23614p = m27057y(c5461c7.f23614p, theme, this.f23584B.f23615q, typedArray, AbstractC6960j.f30442b1, 0);
            if (Float.isNaN(this.f23584B.f23614p)) {
                this.f23584B.f23614p = 0.0f;
            }
            C5461c c5461c8 = this.f23584B;
            c5461c8.f23616r = m27057y(c5461c8.f23616r, theme, this.f23584B.f23617s, typedArray, AbstractC6960j.f30428Z0, AbstractC6953c.f30122U);
            if (this.f23584B.f23619u != Integer.MIN_VALUE) {
                C5461c c5461c9 = this.f23584B;
                c5461c9.f23618t = C0723m.m3285m(theme, c5461c9.f23619u).m3326m();
            } else {
                TypedValue typedValueM1387b2 = AbstractC0341b.m1387b(theme, this.f23584B.f23620v != Integer.MIN_VALUE ? this.f23584B.f23620v : AbstractC6951a.f30080k);
                if (typedValueM1387b2 != null) {
                    this.f23584B.f23618t = C0723m.m3285m(theme, typedValueM1387b2.resourceId).m3326m();
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private void m27031J(TypedArray typedArray) {
        this.f23584B.f23602d = m27050r(typedArray, AbstractC6960j.f30416X0);
        if (this.f23584B.f23602d == Integer.MIN_VALUE && typedArray.hasValue(AbstractC6960j.f30416X0)) {
            C5461c c5461c = this.f23584B;
            c5461c.f23601c = typedArray.getBoolean(AbstractC6960j.f30416X0, c5461c.f23601c);
            this.f23584B.f23603e = true;
        }
        this.f23584B.f23605g = m27050r(typedArray, AbstractC6960j.f30449c1);
        if (this.f23584B.f23605g == Integer.MIN_VALUE) {
            this.f23584B.f23604f = typedArray.getColor(AbstractC6960j.f30449c1, Integer.MIN_VALUE);
        }
        this.f23584B.f23607i = m27050r(typedArray, AbstractC6960j.f30422Y0);
        if (this.f23584B.f23607i == Integer.MIN_VALUE) {
            this.f23584B.f23606h = typedArray.getColor(AbstractC6960j.f30422Y0, Integer.MIN_VALUE);
        }
        this.f23584B.f23609k = m27050r(typedArray, AbstractC6960j.f30456d1);
        if (this.f23584B.f23609k == Integer.MIN_VALUE) {
            this.f23584B.f23608j = typedArray.getDimension(AbstractC6960j.f30456d1, Float.NaN);
        }
        this.f23584B.f23611m = m27050r(typedArray, AbstractC6960j.f30435a1);
        if (this.f23584B.f23611m == Integer.MIN_VALUE) {
            this.f23584B.f23610l = typedArray.getDimension(AbstractC6960j.f30435a1, Float.NaN);
        }
        this.f23584B.f23611m = m27050r(typedArray, AbstractC6960j.f30435a1);
        if (this.f23584B.f23611m == Integer.MIN_VALUE) {
            this.f23584B.f23610l = typedArray.getDimension(AbstractC6960j.f30435a1, Float.NaN);
        }
        this.f23584B.f23613o = m27050r(typedArray, AbstractC6960j.f30463e1);
        if (this.f23584B.f23613o == Integer.MIN_VALUE) {
            this.f23584B.f23612n = typedArray.getDimension(AbstractC6960j.f30463e1, Float.NaN);
        }
        this.f23584B.f23615q = m27050r(typedArray, AbstractC6960j.f30442b1);
        if (this.f23584B.f23615q == Integer.MIN_VALUE) {
            this.f23584B.f23614p = typedArray.getDimension(AbstractC6960j.f30442b1, Float.NaN);
        }
        this.f23584B.f23617s = m27050r(typedArray, AbstractC6960j.f30428Z0);
        if (this.f23584B.f23617s == Integer.MIN_VALUE) {
            this.f23584B.f23616r = typedArray.getDimension(AbstractC6960j.f30428Z0, Float.NaN);
        }
        this.f23584B.f23620v = m27050r(typedArray, AbstractC6960j.f30470f1);
        this.f23584B.f23619u = m27049q(typedArray, AbstractC6960j.f30470f1);
    }

    /* JADX INFO: renamed from: K */
    public static Drawable m27032K(Context context, Drawable drawable) {
        return !m27024B(context) ? drawable : new FocusRingDrawable(context, drawable);
    }

    /* JADX INFO: renamed from: d */
    private void m27036d(RectF rectF) {
        if (this.f23584B.f23621w != null) {
            rectF.set(this.f23584B.f23621w);
            return;
        }
        WeakReference weakReference = this.f23592u;
        if (weakReference != null && weakReference.get() != null) {
            rectF.set(((C0718h) this.f23592u.get()).getBounds());
            return;
        }
        if (!(getDrawable() instanceof RippleDrawable)) {
            rectF.set(getBounds());
            return;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) getDrawable();
        rippleDrawable.getHotspotBounds(this.f23587p);
        int radius = rippleDrawable.getRadius();
        if (radius > 0) {
            this.f23587p.inset(Math.max(0, (this.f23587p.width() / 2) - radius), Math.max(0, (this.f23587p.height() / 2) - radius));
        }
        rectF.set(this.f23587p);
    }

    /* JADX INFO: renamed from: e */
    private float m27037e() {
        return this.f23584B.f23614p + this.f23584B.f23616r + ((this.f23584B.f23610l / 2.0f) * this.f23595x);
    }

    /* JADX INFO: renamed from: f */
    private float m27038f(float f9) {
        return Math.max(0.0f, f9 - (this.f23584B.f23608j / 2.0f));
    }

    /* JADX INFO: renamed from: g */
    private float m27039g() {
        return this.f23584B.f23614p + ((this.f23584B.f23608j / 2.0f) * this.f23595x);
    }

    /* JADX INFO: renamed from: h */
    private float m27040h() {
        int radius;
        if (!Float.isNaN(this.f23584B.f23612n)) {
            return this.f23584B.f23612n;
        }
        float f9 = this.f23593v;
        if (f9 >= 0.0f) {
            return f9;
        }
        WeakReference weakReference = this.f23592u;
        if (weakReference != null && weakReference.get() != null) {
            float fM3250m = ((C0718h) this.f23592u.get()).m3250m();
            if (fM3250m >= 0.0f) {
                return Math.max(0.0f, fM3250m - (this.f23584B.f23608j / 2.0f));
            }
        }
        Drawable drawable = getDrawable();
        if (!(drawable instanceof RippleDrawable) || (radius = ((RippleDrawable) drawable).getRadius()) < 0) {
            return 0.0f;
        }
        return radius;
    }

    /* JADX INFO: renamed from: i */
    private void m27041i() {
        if (this.f23584B.f23618t != null) {
            m27029H(this.f23584B.f23618t);
        } else {
            if (m27059F()) {
                return;
            }
            this.f23593v = -1.0f;
            this.f23589r.reset();
        }
    }

    /* JADX INFO: renamed from: j */
    private ObjectAnimator m27042j() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f23582F, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(f23581E);
        objectAnimatorOfFloat.addListener(new C5460b());
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: k */
    private void m27043k(Canvas canvas, Path path, float f9, float f10, int i8) {
        m27036d(this.f23586o);
        float f11 = f9 * 2.0f;
        float fWidth = 1.0f - (f11 / this.f23586o.width());
        float fHeight = 1.0f - (f11 / this.f23586o.height());
        this.f23590s.reset();
        this.f23590s.postScale(fWidth, fHeight, this.f23586o.centerX(), this.f23586o.centerY());
        path.transform(this.f23590s, this.f23588q);
        this.f23585n.setStrokeWidth(f10 * this.f23595x);
        this.f23585n.setColor(i8);
        canvas.drawPath(this.f23588q, this.f23585n);
    }

    /* JADX INFO: renamed from: l */
    private void m27044l(Canvas canvas, float f9, float f10, float f11, int i8) {
        m27036d(this.f23586o);
        this.f23586o.inset(f10, f10);
        this.f23585n.setStrokeWidth(f11 * this.f23595x);
        this.f23585n.setColor(i8);
        canvas.drawRoundRect(this.f23586o, f9, f9, this.f23585n);
    }

    /* JADX INFO: renamed from: m */
    public static FocusRingDrawable m27045m(Drawable drawable) {
        if (drawable instanceof FocusRingDrawable) {
            return (FocusRingDrawable) drawable;
        }
        if (drawable instanceof DrawableWrapper) {
            Drawable drawable2 = ((DrawableWrapper) drawable).getDrawable();
            if (drawable2 instanceof FocusRingDrawable) {
                return (FocusRingDrawable) drawable2;
            }
        }
        if (!(drawable instanceof LayerDrawable)) {
            return null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        for (int i8 = 0; i8 < layerDrawable.getNumberOfLayers(); i8++) {
            Drawable drawable3 = layerDrawable.getDrawable(i8);
            if (drawable3 instanceof FocusRingDrawable) {
                return (FocusRingDrawable) drawable3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private float[] m27046n(GradientDrawable gradientDrawable) {
        try {
            return gradientDrawable.getCornerRadii();
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private float m27047o(GradientDrawable gradientDrawable) {
        try {
            return gradientDrawable.getCornerRadius();
        } catch (NullPointerException unused) {
            return -1.0f;
        }
    }

    /* JADX INFO: renamed from: p */
    private Path m27048p() {
        if (!this.f23589r.isEmpty()) {
            return this.f23589r;
        }
        WeakReference weakReference = this.f23592u;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        Path pathM3226F = ((C0718h) this.f23592u.get()).m3226F();
        if (pathM3226F.isEmpty()) {
            return null;
        }
        return pathM3226F;
    }

    /* JADX INFO: renamed from: q */
    private int m27049q(TypedArray typedArray, int i8) {
        if (typedArray.getType(i8) == 1) {
            return typedArray.getResourceId(i8, Integer.MIN_VALUE);
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: r */
    private int m27050r(TypedArray typedArray, int i8) {
        if (typedArray.getType(i8) != 2) {
            return Integer.MIN_VALUE;
        }
        TypedValue typedValue = new TypedValue();
        if (typedArray.getValue(i8, typedValue)) {
            return typedValue.data;
        }
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: s */
    private void m27051s(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        Drawable drawableCreateFromXmlInner = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            } else if (next == 2) {
                drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawableCreateFromXmlInner != null) {
            setDrawable(drawableCreateFromXmlInner);
            this.f23584B.f23599a = drawableCreateFromXmlInner.getConstantState();
        } else {
            Drawable drawable = f23579C;
            setDrawable(drawable);
            this.f23584B.f23599a = drawable.getConstantState();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m27052t(Resources.Theme theme) {
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(AbstractC6960j.f30410W0);
        m27030I(typedArrayObtainStyledAttributes, theme);
        typedArrayObtainStyledAttributes.recycle();
        m27028G();
    }

    /* JADX INFO: renamed from: u */
    public static FocusRingDrawable m27053u(Context context, LayerDrawable layerDrawable) {
        return m27054v(context, layerDrawable, null);
    }

    /* JADX INFO: renamed from: v */
    public static FocusRingDrawable m27054v(Context context, LayerDrawable layerDrawable, C0718h c0718h) {
        if (!m27024B(context)) {
            return null;
        }
        FocusRingDrawable focusRingDrawable = new FocusRingDrawable(context, f23579C);
        if (c0718h != null) {
            focusRingDrawable.m27060z(c0718h);
        }
        layerDrawable.addLayer(focusRingDrawable);
        focusRingDrawable.setCallback(layerDrawable);
        return focusRingDrawable;
    }

    /* JADX INFO: renamed from: w */
    private void m27055w(boolean z8) {
        ObjectAnimator objectAnimator = this.f23594w;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.f23594w = null;
        }
        if (!z8) {
            this.f23595x = 1.0f;
        } else if (Build.VERSION.SDK_INT >= 24) {
            ObjectAnimator objectAnimatorM27042j = m27042j();
            this.f23594w = objectAnimatorM27042j;
            objectAnimatorM27042j.start();
        }
    }

    /* JADX INFO: renamed from: x */
    private int m27056x(int i8, Resources.Theme theme, int i9, TypedArray typedArray, int i10, int i11) {
        if (i8 != Integer.MIN_VALUE) {
            return i8;
        }
        if (i9 != Integer.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i9, typedValue, true)) {
                return typedValue.data;
            }
        }
        return typedArray.getColor(i10, i11);
    }

    /* JADX INFO: renamed from: y */
    private float m27057y(float f9, Resources.Theme theme, int i8, TypedArray typedArray, int i9, int i10) {
        if (!Float.isNaN(f9)) {
            return f9;
        }
        Resources resources = theme.getResources();
        if (i8 != Float.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i8, typedValue, true)) {
                return typedValue.getDimension(resources.getDisplayMetrics());
            }
        }
        float dimension = typedArray.getDimension(i9, Float.NaN);
        if (!Float.isNaN(dimension)) {
            return dimension;
        }
        if (i10 == 0) {
            return Float.NaN;
        }
        return resources.getDimension(i10);
    }

    /* JADX INFO: renamed from: A */
    public void m27058A(InterfaceC0722l interfaceC0722l) {
        this.f23584B.f23618t = interfaceC0722l;
    }

    /* JADX INFO: renamed from: F */
    public boolean m27059F() {
        InterfaceC0722l interfaceC0722lM27025C = m27025C(getDrawable());
        if (interfaceC0722lM27025C == null) {
            return false;
        }
        m27029H(interfaceC0722lM27025C);
        return true;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        m27052t(theme);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return true;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f23584B.f23601c && this.f23597z) {
            float fM27039g = m27039g();
            float fM27037e = m27037e();
            Path pathM27048p = m27048p();
            if (pathM27048p != null) {
                m27043k(canvas, pathM27048p, fM27037e, this.f23584B.f23610l, this.f23584B.f23606h);
                m27043k(canvas, pathM27048p, fM27039g, this.f23584B.f23608j, this.f23584B.f23604f);
            } else {
                float fM27040h = m27040h();
                m27044l(canvas, m27038f(fM27040h), fM27037e, this.f23584B.f23610l, this.f23584B.f23606h);
                m27044l(canvas, fM27040h, fM27039g, this.f23584B.f23608j, this.f23584B.f23604f);
            }
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (!this.f23584B.m27105Q()) {
            return null;
        }
        this.f23584B.f23600b = getChangingConfigurations();
        return this.f23584B;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean hasFocusStateSpecified() {
        try {
            return super.hasFocusStateSpecified() || this.f23584B.f23601c;
        } catch (NoSuchMethodError unused) {
            return this.f23584B.f23601c;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Drawable drawable = getDrawable();
        return drawable != null && drawable.isProjected();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return super.isStateful() || this.f23584B.f23601c;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        ObjectAnimator objectAnimator = this.f23594w;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.f23594w = null;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f23583A && super.mutate() == this) {
            this.f23584B = new C5461c(this.f23584B);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                this.f23584B.f23599a = drawable.getConstantState();
            }
            this.f23583A = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f23584B.f23601c) {
            m27041i();
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (!this.f23584B.f23601c) {
            this.f23597z = false;
            return super.onStateChange(iArr);
        }
        boolean zStateSetMatches = StateSet.stateSetMatches(this.f23584B.f23622x, iArr);
        boolean z8 = this.f23597z != zStateSetMatches;
        this.f23597z = zStateSetMatches;
        if (z8 && iArr.length > 0 && !this.f23596y) {
            m27055w(zStateSetMatches);
        }
        this.f23596y = iArr.length == 0;
        return super.onStateChange(iArr) || z8;
    }

    /* JADX INFO: renamed from: z */
    public void m27060z(C0718h c0718h) {
        this.f23592u = new WeakReference(c0718h);
    }

    public FocusRingDrawable() {
        super(null);
        this.f23585n = new Paint(1);
        this.f23586o = new RectF();
        this.f23587p = new Rect();
        this.f23588q = new Path();
        this.f23589r = new Path();
        this.f23590s = new Matrix();
        this.f23591t = C0724n.m3347k();
        this.f23593v = -1.0f;
        this.f23595x = 1.0f;
        this.f23597z = false;
        this.f23583A = false;
        this.f23584B = new C5461c(null);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, AbstractC6960j.f30410W0, 0, 0) : resources.obtainAttributes(attributeSet, AbstractC6960j.f30410W0);
        m27031J(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        m27051s(resources, xmlPullParser, attributeSet, theme);
    }

    public FocusRingDrawable(Context context, Drawable drawable) {
        super(drawable);
        this.f23585n = new Paint(1);
        this.f23586o = new RectF();
        this.f23587p = new Rect();
        this.f23588q = new Path();
        this.f23589r = new Path();
        this.f23590s = new Matrix();
        this.f23591t = C0724n.m3347k();
        this.f23593v = -1.0f;
        this.f23595x = 1.0f;
        this.f23597z = false;
        this.f23583A = false;
        C5461c c5461c = new C5461c(null);
        this.f23584B = c5461c;
        if (drawable != null) {
            c5461c.f23599a = drawable.getConstantState();
        }
        m27052t(context.getTheme());
    }

    private FocusRingDrawable(C5461c c5461c, Resources resources) {
        Drawable drawableNewDrawable;
        super(null);
        this.f23585n = new Paint(1);
        this.f23586o = new RectF();
        this.f23587p = new Rect();
        this.f23588q = new Path();
        this.f23589r = new Path();
        this.f23590s = new Matrix();
        this.f23591t = C0724n.m3347k();
        this.f23593v = -1.0f;
        this.f23595x = 1.0f;
        this.f23597z = false;
        this.f23583A = false;
        C5461c c5461c2 = new C5461c(c5461c);
        this.f23584B = c5461c2;
        Drawable.ConstantState constantState = c5461c2.f23599a;
        if (constantState != null) {
            if (resources != null) {
                drawableNewDrawable = constantState.newDrawable(resources);
            } else {
                drawableNewDrawable = constantState.newDrawable();
            }
            setDrawable(drawableNewDrawable);
        }
        m27028G();
    }
}
