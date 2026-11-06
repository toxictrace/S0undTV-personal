package androidx.leanback.widget;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p135P.AbstractC1883a0;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6592c;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6594e;
import p354m0.AbstractC6595f;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6597h;
import p354m0.AbstractC6598i;
import p354m0.AbstractC6602m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SearchOrbView extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: A */
    private boolean f16765A;

    /* JADX INFO: renamed from: B */
    private final ArgbEvaluator f16766B;

    /* JADX INFO: renamed from: C */
    private final ValueAnimator.AnimatorUpdateListener f16767C;

    /* JADX INFO: renamed from: D */
    private ValueAnimator f16768D;

    /* JADX INFO: renamed from: E */
    private final ValueAnimator.AnimatorUpdateListener f16769E;

    /* JADX INFO: renamed from: n */
    private View.OnClickListener f16770n;

    /* JADX INFO: renamed from: o */
    private final View f16771o;

    /* JADX INFO: renamed from: p */
    private final View f16772p;

    /* JADX INFO: renamed from: q */
    private final ImageView f16773q;

    /* JADX INFO: renamed from: r */
    private Drawable f16774r;

    /* JADX INFO: renamed from: s */
    private C3710a f16775s;

    /* JADX INFO: renamed from: t */
    private final float f16776t;

    /* JADX INFO: renamed from: u */
    private final int f16777u;

    /* JADX INFO: renamed from: v */
    private final int f16778v;

    /* JADX INFO: renamed from: w */
    private final float f16779w;

    /* JADX INFO: renamed from: x */
    private final float f16780x;

    /* JADX INFO: renamed from: y */
    private ValueAnimator f16781y;

    /* JADX INFO: renamed from: z */
    private boolean f16782z;

    /* JADX INFO: renamed from: androidx.leanback.widget.SearchOrbView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C3710a {

        /* JADX INFO: renamed from: a */
        public int f16783a;

        /* JADX INFO: renamed from: b */
        public int f16784b;

        /* JADX INFO: renamed from: c */
        public int f16785c;

        public C3710a(int i8) {
            this(i8, i8);
        }

        /* JADX INFO: renamed from: a */
        public static int m18471a(int i8) {
            return Color.argb((int) ((Color.alpha(i8) * 0.85f) + 38.25f), (int) ((Color.red(i8) * 0.85f) + 38.25f), (int) ((Color.green(i8) * 0.85f) + 38.25f), (int) ((Color.blue(i8) * 0.85f) + 38.25f));
        }

        public C3710a(int i8, int i9) {
            this(i8, i9, 0);
        }

        public C3710a(int i8, int i9, int i10) {
            this.f16783a = i8;
            this.f16784b = i9 == i8 ? m18471a(i8) : i9;
            this.f16785c = i10;
        }
    }

    public SearchOrbView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6591b.f28987u);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m18464a(SearchOrbView searchOrbView, ValueAnimator valueAnimator) {
        searchOrbView.getClass();
        searchOrbView.setSearchOrbZ(valueAnimator.getAnimatedFraction());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m18465b(SearchOrbView searchOrbView, ValueAnimator valueAnimator) {
        searchOrbView.getClass();
        searchOrbView.setOrbViewColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* JADX INFO: renamed from: f */
    private void m18466f(boolean z8, int i8) {
        if (this.f16768D == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f16768D = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(this.f16769E);
        }
        if (z8) {
            this.f16768D.start();
        } else {
            this.f16768D.reverse();
        }
        this.f16768D.setDuration(i8);
    }

    /* JADX INFO: renamed from: g */
    private void m18467g() {
        ValueAnimator valueAnimator = this.f16781y;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f16781y = null;
        }
        if (this.f16782z && this.f16765A) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.f16766B, Integer.valueOf(this.f16775s.f16783a), Integer.valueOf(this.f16775s.f16784b), Integer.valueOf(this.f16775s.f16783a));
            this.f16781y = valueAnimatorOfObject;
            valueAnimatorOfObject.setRepeatCount(-1);
            this.f16781y.setDuration(this.f16777u * 2);
            this.f16781y.addUpdateListener(this.f16767C);
            this.f16781y.start();
        }
    }

    /* JADX INFO: renamed from: c */
    void m18468c(boolean z8) {
        float f9 = z8 ? this.f16776t : 1.0f;
        this.f16771o.animate().scaleX(f9).scaleY(f9).setDuration(this.f16778v).start();
        m18466f(z8, this.f16778v);
        m18469d(z8);
    }

    /* JADX INFO: renamed from: d */
    public void m18469d(boolean z8) {
        this.f16782z = z8;
        m18467g();
    }

    /* JADX INFO: renamed from: e */
    void m18470e(float f9) {
        this.f16772p.setScaleX(f9);
        this.f16772p.setScaleY(f9);
    }

    float getFocusedZoom() {
        return this.f16776t;
    }

    int getLayoutResourceId() {
        return AbstractC6598i.f29174J;
    }

    public int getOrbColor() {
        return this.f16775s.f16783a;
    }

    public C3710a getOrbColors() {
        return this.f16775s;
    }

    public Drawable getOrbIcon() {
        return this.f16774r;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16765A = true;
        m18467g();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f16770n;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f16765A = false;
        m18467g();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z8, int i8, Rect rect) {
        super.onFocusChanged(z8, i8, rect);
        m18468c(z8);
    }

    public void setOnOrbClickedListener(View.OnClickListener onClickListener) {
        this.f16770n = onClickListener;
    }

    public void setOrbColor(int i8) {
        setOrbColors(new C3710a(i8, i8, 0));
    }

    public void setOrbColors(C3710a c3710a) {
        this.f16775s = c3710a;
        this.f16773q.setColorFilter(c3710a.f16785c);
        if (this.f16781y == null) {
            setOrbViewColor(this.f16775s.f16783a);
        } else {
            m18469d(true);
        }
    }

    public void setOrbIcon(Drawable drawable) {
        this.f16774r = drawable;
        this.f16773q.setImageDrawable(drawable);
    }

    void setOrbViewColor(int i8) {
        if (this.f16772p.getBackground() instanceof GradientDrawable) {
            ((GradientDrawable) this.f16772p.getBackground()).setColor(i8);
        }
    }

    void setSearchOrbZ(float f9) {
        View view = this.f16772p;
        float f10 = this.f16779w;
        AbstractC1883a0.m9021s0(view, f10 + (f9 * (this.f16780x - f10)));
    }

    public SearchOrbView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16766B = new ArgbEvaluator();
        this.f16767C = new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.leanback.widget.o0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SearchOrbView.m18465b(this.f16986a, valueAnimator);
            }
        };
        this.f16769E = new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.leanback.widget.p0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SearchOrbView.m18464a(this.f16987a, valueAnimator);
            }
        };
        Resources resources = context.getResources();
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(getLayoutResourceId(), (ViewGroup) this, true);
        this.f16771o = viewInflate;
        this.f16772p = viewInflate.findViewById(AbstractC6596g.f29073A0);
        ImageView imageView = (ImageView) viewInflate.findViewById(AbstractC6596g.f29101W);
        this.f16773q = imageView;
        this.f16776t = context.getResources().getFraction(AbstractC6595f.f29069h, 1, 1);
        this.f16777u = context.getResources().getInteger(AbstractC6597h.f29163g);
        this.f16778v = context.getResources().getInteger(AbstractC6597h.f29164h);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(AbstractC6593d.f29026V);
        this.f16780x = dimensionPixelSize;
        this.f16779w = context.getResources().getDimensionPixelSize(AbstractC6593d.f29027W);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29238V, i8, 0);
        AbstractC1883a0.m8987b0(this, context, AbstractC6602m.f29238V, attributeSet, typedArrayObtainStyledAttributes, i8, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC6602m.f29241Y);
        setOrbIcon(drawable == null ? resources.getDrawable(AbstractC6594e.f29056b) : drawable);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC6602m.f29240X, resources.getColor(AbstractC6592c.f28989b));
        setOrbColors(new C3710a(color, typedArrayObtainStyledAttributes.getColor(AbstractC6602m.f29239W, color), typedArrayObtainStyledAttributes.getColor(AbstractC6602m.f29242Z, 0)));
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClipChildren(false);
        setOnClickListener(this);
        setSoundEffectsEnabled(false);
        setSearchOrbZ(0.0f);
        AbstractC1883a0.m9021s0(imageView, dimensionPixelSize);
    }
}
