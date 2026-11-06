package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p399r.AbstractC7084a;
import p399r.AbstractC7085b;
import p399r.AbstractC7086c;
import p399r.AbstractC7087d;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: u */
    private static final int[] f14177u = {R.attr.colorBackground};

    /* JADX INFO: renamed from: v */
    private static final InterfaceC3433c f14178v;

    /* JADX INFO: renamed from: n */
    private boolean f14179n;

    /* JADX INFO: renamed from: o */
    private boolean f14180o;

    /* JADX INFO: renamed from: p */
    int f14181p;

    /* JADX INFO: renamed from: q */
    int f14182q;

    /* JADX INFO: renamed from: r */
    final Rect f14183r;

    /* JADX INFO: renamed from: s */
    final Rect f14184s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC3432b f14185t;

    /* JADX INFO: renamed from: androidx.cardview.widget.CardView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3430a implements InterfaceC3432b {

        /* JADX INFO: renamed from: a */
        private Drawable f14186a;

        C3430a() {
        }

        @Override // androidx.cardview.widget.InterfaceC3432b
        /* JADX INFO: renamed from: a */
        public void mo15554a(Drawable drawable) {
            this.f14186a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.InterfaceC3432b
        /* JADX INFO: renamed from: b */
        public boolean mo15555b() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.InterfaceC3432b
        /* JADX INFO: renamed from: c */
        public boolean mo15556c() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.InterfaceC3432b
        /* JADX INFO: renamed from: d */
        public Drawable mo15557d() {
            return this.f14186a;
        }

        @Override // androidx.cardview.widget.InterfaceC3432b
        /* JADX INFO: renamed from: e */
        public View mo15558e() {
            return CardView.this;
        }

        @Override // androidx.cardview.widget.InterfaceC3432b
        /* JADX INFO: renamed from: f */
        public void mo15559f(int i8, int i9, int i10, int i11) {
            CardView.this.f14184s.set(i8, i9, i10, i11);
            CardView cardView = CardView.this;
            Rect rect = cardView.f14183r;
            CardView.super.setPadding(i8 + rect.left, i9 + rect.top, i10 + rect.right, i11 + rect.bottom);
        }
    }

    static {
        C3431a c3431a = new C3431a();
        f14178v = c3431a;
        c3431a.mo15569i();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC7084a.f30777a);
    }

    public ColorStateList getCardBackgroundColor() {
        return f14178v.mo15568h(this.f14185t);
    }

    public float getCardElevation() {
        return f14178v.mo15563c(this.f14185t);
    }

    public int getContentPaddingBottom() {
        return this.f14183r.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f14183r.left;
    }

    public int getContentPaddingRight() {
        return this.f14183r.right;
    }

    public int getContentPaddingTop() {
        return this.f14183r.top;
    }

    public float getMaxCardElevation() {
        return f14178v.mo15567g(this.f14185t);
    }

    public boolean getPreventCornerOverlap() {
        return this.f14180o;
    }

    public float getRadius() {
        return f14178v.mo15564d(this.f14185t);
    }

    public boolean getUseCompatPadding() {
        return this.f14179n;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        InterfaceC3433c interfaceC3433c = f14178v;
        if (interfaceC3433c instanceof C3431a) {
            super.onMeasure(i8, i9);
            return;
        }
        int mode = View.MeasureSpec.getMode(i8);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i8 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC3433c.mo15571k(this.f14185t)), View.MeasureSpec.getSize(i8)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i9);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i9 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC3433c.mo15570j(this.f14185t)), View.MeasureSpec.getSize(i9)), mode2);
        }
        super.onMeasure(i8, i9);
    }

    public void setCardBackgroundColor(int i8) {
        f14178v.mo15573m(this.f14185t, ColorStateList.valueOf(i8));
    }

    public void setCardElevation(float f9) {
        f14178v.mo15566f(this.f14185t, f9);
    }

    public void setMaxCardElevation(float f9) {
        f14178v.mo15574n(this.f14185t, f9);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i8) {
        this.f14182q = i8;
        super.setMinimumHeight(i8);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i8) {
        this.f14181p = i8;
        super.setMinimumWidth(i8);
    }

    public void setPreventCornerOverlap(boolean z8) {
        if (z8 != this.f14180o) {
            this.f14180o = z8;
            f14178v.mo15572l(this.f14185t);
        }
    }

    public void setRadius(float f9) {
        f14178v.mo15562b(this.f14185t, f9);
    }

    public void setUseCompatPadding(boolean z8) {
        if (this.f14179n != z8) {
            this.f14179n = z8;
            f14178v.mo15565e(this.f14185t);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i8) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i8);
        Rect rect = new Rect();
        this.f14183r = rect;
        this.f14184s = new Rect();
        C3430a c3430a = new C3430a();
        this.f14185t = c3430a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7087d.f30781a, i8, AbstractC7086c.f30780a);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC7087d.f30784d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(AbstractC7087d.f30784d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f14177u);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(AbstractC7085b.f30779b) : getResources().getColor(AbstractC7085b.f30778a));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC7087d.f30785e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(AbstractC7087d.f30786f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(AbstractC7087d.f30787g, 0.0f);
        this.f14179n = typedArrayObtainStyledAttributes.getBoolean(AbstractC7087d.f30789i, false);
        this.f14180o = typedArrayObtainStyledAttributes.getBoolean(AbstractC7087d.f30788h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC7087d.f30790j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC7087d.f30792l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC7087d.f30794n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC7087d.f30793m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC7087d.f30791k, dimensionPixelSize);
        float f9 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f14181p = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC7087d.f30782b, 0);
        this.f14182q = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC7087d.f30783c, 0);
        typedArrayObtainStyledAttributes.recycle();
        f14178v.mo15561a(c3430a, context, colorStateList, dimension, dimension2, f9);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f14178v.mo15573m(this.f14185t, colorStateList);
    }

    @Override // android.view.View
    public void setPadding(int i8, int i9, int i10, int i11) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i8, int i9, int i10, int i11) {
    }
}
