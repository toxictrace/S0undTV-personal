package androidx.leanback.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import p135P.AbstractC1883a0;
import p354m0.AbstractC6592c;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6594e;
import p354m0.AbstractC6602m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class PagingIndicator extends View {

    /* JADX INFO: renamed from: N */
    private static final TimeInterpolator f16663N = new DecelerateInterpolator();

    /* JADX INFO: renamed from: O */
    private static final Property f16664O = new C3689a(Float.class, "alpha");

    /* JADX INFO: renamed from: P */
    private static final Property f16665P = new C3690b(Float.class, "diameter");

    /* JADX INFO: renamed from: Q */
    private static final Property f16666Q = new C3691c(Float.class, "translation_x");

    /* JADX INFO: renamed from: A */
    private int f16667A;

    /* JADX INFO: renamed from: B */
    private int f16668B;

    /* JADX INFO: renamed from: C */
    private int f16669C;

    /* JADX INFO: renamed from: D */
    int f16670D;

    /* JADX INFO: renamed from: E */
    final Paint f16671E;

    /* JADX INFO: renamed from: F */
    final Paint f16672F;

    /* JADX INFO: renamed from: G */
    private final AnimatorSet f16673G;

    /* JADX INFO: renamed from: H */
    private final AnimatorSet f16674H;

    /* JADX INFO: renamed from: I */
    private final AnimatorSet f16675I;

    /* JADX INFO: renamed from: J */
    Bitmap f16676J;

    /* JADX INFO: renamed from: K */
    Paint f16677K;

    /* JADX INFO: renamed from: L */
    final Rect f16678L;

    /* JADX INFO: renamed from: M */
    final float f16679M;

    /* JADX INFO: renamed from: n */
    boolean f16680n;

    /* JADX INFO: renamed from: o */
    final int f16681o;

    /* JADX INFO: renamed from: p */
    final int f16682p;

    /* JADX INFO: renamed from: q */
    private final int f16683q;

    /* JADX INFO: renamed from: r */
    final int f16684r;

    /* JADX INFO: renamed from: s */
    final int f16685s;

    /* JADX INFO: renamed from: t */
    private final int f16686t;

    /* JADX INFO: renamed from: u */
    private final int f16687u;

    /* JADX INFO: renamed from: v */
    private C3692d[] f16688v;

    /* JADX INFO: renamed from: w */
    private int[] f16689w;

    /* JADX INFO: renamed from: x */
    private int[] f16690x;

    /* JADX INFO: renamed from: y */
    private int[] f16691y;

    /* JADX INFO: renamed from: z */
    int f16692z;

    /* JADX INFO: renamed from: androidx.leanback.widget.PagingIndicator$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3689a extends Property {
        C3689a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C3692d c3692d) {
            return Float.valueOf(c3692d.m18434d());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C3692d c3692d, Float f9) {
            c3692d.m18439i(f9.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.PagingIndicator$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3690b extends Property {
        C3690b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C3692d c3692d) {
            return Float.valueOf(c3692d.m18435e());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C3692d c3692d, Float f9) {
            c3692d.m18440j(f9.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.PagingIndicator$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3691c extends Property {
        C3691c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C3692d c3692d) {
            return Float.valueOf(c3692d.m18436f());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C3692d c3692d, Float f9) {
            c3692d.m18441k(f9.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.PagingIndicator$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class C3692d {

        /* JADX INFO: renamed from: a */
        float f16693a;

        /* JADX INFO: renamed from: b */
        int f16694b;

        /* JADX INFO: renamed from: c */
        float f16695c;

        /* JADX INFO: renamed from: d */
        float f16696d;

        /* JADX INFO: renamed from: e */
        float f16697e;

        /* JADX INFO: renamed from: f */
        float f16698f;

        /* JADX INFO: renamed from: g */
        float f16699g;

        /* JADX INFO: renamed from: h */
        float f16700h = 1.0f;

        /* JADX INFO: renamed from: i */
        float f16701i;

        public C3692d() {
            this.f16701i = PagingIndicator.this.f16680n ? 1.0f : -1.0f;
        }

        /* JADX INFO: renamed from: a */
        public void m18431a() {
            this.f16694b = Color.argb(Math.round(this.f16693a * 255.0f), Color.red(PagingIndicator.this.f16670D), Color.green(PagingIndicator.this.f16670D), Color.blue(PagingIndicator.this.f16670D));
        }

        /* JADX INFO: renamed from: b */
        void m18432b() {
            this.f16695c = 0.0f;
            this.f16696d = 0.0f;
            PagingIndicator pagingIndicator = PagingIndicator.this;
            this.f16697e = pagingIndicator.f16681o;
            float f9 = pagingIndicator.f16682p;
            this.f16698f = f9;
            this.f16699g = f9 * pagingIndicator.f16679M;
            this.f16693a = 0.0f;
            m18431a();
        }

        /* JADX INFO: renamed from: c */
        void m18433c(Canvas canvas) {
            float f9 = this.f16696d + this.f16695c;
            PagingIndicator pagingIndicator = PagingIndicator.this;
            canvas.drawCircle(f9, pagingIndicator.f16692z, this.f16698f, pagingIndicator.f16671E);
            if (this.f16693a > 0.0f) {
                PagingIndicator.this.f16672F.setColor(this.f16694b);
                PagingIndicator pagingIndicator2 = PagingIndicator.this;
                canvas.drawCircle(f9, pagingIndicator2.f16692z, this.f16698f, pagingIndicator2.f16672F);
                PagingIndicator pagingIndicator3 = PagingIndicator.this;
                Bitmap bitmap = pagingIndicator3.f16676J;
                Rect rect = pagingIndicator3.f16678L;
                float f10 = this.f16699g;
                int i8 = PagingIndicator.this.f16692z;
                canvas.drawBitmap(bitmap, rect, new Rect((int) (f9 - f10), (int) (i8 - f10), (int) (f9 + f10), (int) (i8 + f10)), PagingIndicator.this.f16677K);
            }
        }

        /* JADX INFO: renamed from: d */
        public float m18434d() {
            return this.f16693a;
        }

        /* JADX INFO: renamed from: e */
        public float m18435e() {
            return this.f16697e;
        }

        /* JADX INFO: renamed from: f */
        public float m18436f() {
            return this.f16695c;
        }

        /* JADX INFO: renamed from: g */
        void m18437g() {
            this.f16701i = PagingIndicator.this.f16680n ? 1.0f : -1.0f;
        }

        /* JADX INFO: renamed from: h */
        void m18438h() {
            this.f16695c = 0.0f;
            this.f16696d = 0.0f;
            PagingIndicator pagingIndicator = PagingIndicator.this;
            this.f16697e = pagingIndicator.f16684r;
            float f9 = pagingIndicator.f16685s;
            this.f16698f = f9;
            this.f16699g = f9 * pagingIndicator.f16679M;
            this.f16693a = 1.0f;
            m18431a();
        }

        /* JADX INFO: renamed from: i */
        public void m18439i(float f9) {
            this.f16693a = f9;
            m18431a();
            PagingIndicator.this.invalidate();
        }

        /* JADX INFO: renamed from: j */
        public void m18440j(float f9) {
            this.f16697e = f9;
            float f10 = f9 / 2.0f;
            this.f16698f = f10;
            PagingIndicator pagingIndicator = PagingIndicator.this;
            this.f16699g = f10 * pagingIndicator.f16679M;
            pagingIndicator.invalidate();
        }

        /* JADX INFO: renamed from: k */
        public void m18441k(float f9) {
            this.f16695c = f9 * this.f16700h * this.f16701i;
            PagingIndicator.this.invalidate();
        }
    }

    public PagingIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m18416a() {
        int i8;
        int i9 = 0;
        while (true) {
            i8 = this.f16668B;
            float f9 = -1.0f;
            if (i9 >= i8) {
                break;
            }
            this.f16688v[i9].m18432b();
            C3692d c3692d = this.f16688v[i9];
            if (i9 != this.f16669C) {
                f9 = 1.0f;
            }
            c3692d.f16700h = f9;
            c3692d.f16696d = this.f16690x[i9];
            i9++;
        }
        this.f16688v[i8].m18438h();
        C3692d[] c3692dArr = this.f16688v;
        int i10 = this.f16668B;
        C3692d c3692d2 = c3692dArr[i10];
        c3692d2.f16700h = this.f16669C >= i10 ? 1.0f : -1.0f;
        c3692d2.f16696d = this.f16689w[i10];
        while (true) {
            i10++;
            if (i10 >= this.f16667A) {
                return;
            }
            this.f16688v[i10].m18432b();
            C3692d c3692d3 = this.f16688v[i10];
            c3692d3.f16700h = 1.0f;
            c3692d3.f16696d = this.f16691y[i10];
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18417b() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int requiredWidth = getRequiredWidth();
        int i8 = (paddingLeft + width) / 2;
        int i9 = this.f16667A;
        int[] iArr = new int[i9];
        this.f16689w = iArr;
        int[] iArr2 = new int[i9];
        this.f16690x = iArr2;
        int[] iArr3 = new int[i9];
        this.f16691y = iArr3;
        int i10 = 1;
        if (this.f16680n) {
            int i11 = i8 - (requiredWidth / 2);
            int i12 = this.f16682p;
            int i13 = this.f16683q;
            int i14 = this.f16686t;
            iArr[0] = ((i11 + i12) - i13) + i14;
            iArr2[0] = i11 + i12;
            iArr3[0] = ((i11 + i12) - (i13 * 2)) + (i14 * 2);
            while (i10 < this.f16667A) {
                int[] iArr4 = this.f16689w;
                int[] iArr5 = this.f16690x;
                int i15 = i10 - 1;
                int i16 = iArr5[i15];
                int i17 = this.f16686t;
                iArr4[i10] = i16 + i17;
                iArr5[i10] = iArr5[i15] + this.f16683q;
                this.f16691y[i10] = iArr4[i15] + i17;
                i10++;
            }
        } else {
            int i18 = i8 + (requiredWidth / 2);
            int i19 = this.f16682p;
            int i20 = this.f16683q;
            int i21 = this.f16686t;
            iArr[0] = ((i18 - i19) + i20) - i21;
            iArr2[0] = i18 - i19;
            iArr3[0] = ((i18 - i19) + (i20 * 2)) - (i21 * 2);
            while (i10 < this.f16667A) {
                int[] iArr6 = this.f16689w;
                int[] iArr7 = this.f16690x;
                int i22 = i10 - 1;
                int i23 = iArr7[i22];
                int i24 = this.f16686t;
                iArr6[i10] = i23 - i24;
                iArr7[i10] = iArr7[i22] - this.f16683q;
                this.f16691y[i10] = iArr6[i22] - i24;
                i10++;
            }
        }
        this.f16692z = paddingTop + this.f16685s;
        m18416a();
    }

    /* JADX INFO: renamed from: c */
    private Animator m18418c(float f9, float f10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) f16664O, f9, f10);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(f16663N);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: d */
    private Animator m18419d(float f9, float f10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) f16665P, f9, f10);
        objectAnimatorOfFloat.setDuration(417L);
        objectAnimatorOfFloat.setInterpolator(f16663N);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: e */
    private Animator m18420e() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) f16666Q, (-this.f16686t) + this.f16683q, 0.0f);
        objectAnimatorOfFloat.setDuration(417L);
        objectAnimatorOfFloat.setInterpolator(f16663N);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: f */
    private int m18421f(TypedArray typedArray, int i8, int i9) {
        return typedArray.getColor(i8, getResources().getColor(i9));
    }

    /* JADX INFO: renamed from: g */
    private int m18422g(TypedArray typedArray, int i8, int i9) {
        return typedArray.getDimensionPixelOffset(i8, getResources().getDimensionPixelOffset(i9));
    }

    private int getDesiredHeight() {
        return getPaddingTop() + this.f16684r + getPaddingBottom() + this.f16687u;
    }

    private int getDesiredWidth() {
        return getPaddingLeft() + getRequiredWidth() + getPaddingRight();
    }

    private int getRequiredWidth() {
        return (this.f16682p * 2) + (this.f16686t * 2) + ((this.f16667A - 3) * this.f16683q);
    }

    /* JADX INFO: renamed from: h */
    private Bitmap m18423h() {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), AbstractC6594e.f29057c);
        if (this.f16680n) {
            return bitmapDecodeResource;
        }
        Matrix matrix = new Matrix();
        matrix.preScale(-1.0f, 1.0f);
        return Bitmap.createBitmap(bitmapDecodeResource, 0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), matrix, false);
    }

    private void setSelectedPage(int i8) {
        if (i8 == this.f16668B) {
            return;
        }
        this.f16668B = i8;
        m18416a();
    }

    int[] getDotSelectedLeftX() {
        return this.f16690x;
    }

    int[] getDotSelectedRightX() {
        return this.f16691y;
    }

    int[] getDotSelectedX() {
        return this.f16689w;
    }

    int getPageCount() {
        return this.f16667A;
    }

    /* JADX INFO: renamed from: i */
    public void m18424i(int i8, boolean z8) {
        if (this.f16668B == i8) {
            return;
        }
        if (this.f16675I.isStarted()) {
            this.f16675I.end();
        }
        int i9 = this.f16668B;
        this.f16669C = i9;
        if (z8) {
            this.f16674H.setTarget(this.f16688v[i9]);
            this.f16673G.setTarget(this.f16688v[i8]);
            this.f16675I.start();
        }
        setSelectedPage(i8);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i8 = 0; i8 < this.f16667A; i8++) {
            this.f16688v[i8].m18433c(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int desiredHeight = getDesiredHeight();
        int mode = View.MeasureSpec.getMode(i9);
        if (mode == Integer.MIN_VALUE) {
            desiredHeight = Math.min(desiredHeight, View.MeasureSpec.getSize(i9));
        } else if (mode == 1073741824) {
            desiredHeight = View.MeasureSpec.getSize(i9);
        }
        int desiredWidth = getDesiredWidth();
        int mode2 = View.MeasureSpec.getMode(i8);
        if (mode2 == Integer.MIN_VALUE) {
            desiredWidth = Math.min(desiredWidth, View.MeasureSpec.getSize(i8));
        } else if (mode2 == 1073741824) {
            desiredWidth = View.MeasureSpec.getSize(i8);
        }
        setMeasuredDimension(desiredWidth, desiredHeight);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i8) {
        super.onRtlPropertiesChanged(i8);
        boolean z8 = i8 == 0;
        if (this.f16680n != z8) {
            this.f16680n = z8;
            this.f16676J = m18423h();
            C3692d[] c3692dArr = this.f16688v;
            if (c3692dArr != null) {
                for (C3692d c3692d : c3692dArr) {
                    c3692d.m18437g();
                }
            }
            m18417b();
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        setMeasuredDimension(i8, i9);
        m18417b();
    }

    public void setArrowBackgroundColor(int i8) {
        this.f16670D = i8;
    }

    public void setArrowColor(int i8) {
        if (this.f16677K == null) {
            this.f16677K = new Paint();
        }
        this.f16677K.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
    }

    public void setDotBackgroundColor(int i8) {
        this.f16671E.setColor(i8);
    }

    public void setPageCount(int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("The page count should be a positive integer");
        }
        this.f16667A = i8;
        this.f16688v = new C3692d[i8];
        for (int i9 = 0; i9 < this.f16667A; i9++) {
            this.f16688v[i9] = new C3692d();
        }
        m18417b();
        setSelectedPage(0);
    }

    public PagingIndicator(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f16675I = animatorSet;
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29259k, i8, 0);
        AbstractC1883a0.m8987b0(this, context, AbstractC6602m.f29259k, attributeSet, typedArrayObtainStyledAttributes, i8, 0);
        int iM18422g = m18422g(typedArrayObtainStyledAttributes, AbstractC6602m.f29266r, AbstractC6593d.f29010F);
        this.f16682p = iM18422g;
        this.f16681o = iM18422g * 2;
        int iM18422g2 = m18422g(typedArrayObtainStyledAttributes, AbstractC6602m.f29262n, AbstractC6593d.f29006B);
        this.f16685s = iM18422g2;
        int i9 = iM18422g2 * 2;
        this.f16684r = i9;
        this.f16683q = m18422g(typedArrayObtainStyledAttributes, AbstractC6602m.f29265q, AbstractC6593d.f29009E);
        this.f16686t = m18422g(typedArrayObtainStyledAttributes, AbstractC6602m.f29264p, AbstractC6593d.f29005A);
        int iM18421f = m18421f(typedArrayObtainStyledAttributes, AbstractC6602m.f29263o, AbstractC6592c.f28992e);
        Paint paint = new Paint(1);
        this.f16671E = paint;
        paint.setColor(iM18421f);
        this.f16670D = m18421f(typedArrayObtainStyledAttributes, AbstractC6602m.f29260l, AbstractC6592c.f28990c);
        if (this.f16677K == null && typedArrayObtainStyledAttributes.hasValue(AbstractC6602m.f29261m)) {
            setArrowColor(typedArrayObtainStyledAttributes.getColor(AbstractC6602m.f29261m, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f16680n = resources.getConfiguration().getLayoutDirection() == 0;
        int color = resources.getColor(AbstractC6592c.f28991d);
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC6593d.f29008D);
        this.f16687u = dimensionPixelSize;
        Paint paint2 = new Paint(1);
        this.f16672F = paint2;
        float dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC6593d.f29007C);
        paint2.setShadowLayer(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize2, color);
        this.f16676J = m18423h();
        this.f16678L = new Rect(0, 0, this.f16676J.getWidth(), this.f16676J.getHeight());
        this.f16679M = this.f16676J.getWidth() / i9;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f16673G = animatorSet2;
        animatorSet2.playTogether(m18418c(0.0f, 1.0f), m18419d(iM18422g * 2, iM18422g2 * 2), m18420e());
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f16674H = animatorSet3;
        animatorSet3.playTogether(m18418c(1.0f, 0.0f), m18419d(iM18422g2 * 2, iM18422g * 2), m18420e());
        animatorSet.playTogether(animatorSet2, animatorSet3);
        setLayerType(1, null);
    }
}
