package androidx.leanback.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p135P.AbstractC1883a0;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;
import p354m0.AbstractC6601l;
import p354m0.AbstractC6602m;

/* JADX INFO: renamed from: androidx.leanback.widget.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3667G extends AbstractC3726d {

    /* JADX INFO: renamed from: F */
    private ImageView f16470F;

    /* JADX INFO: renamed from: G */
    private ViewGroup f16471G;

    /* JADX INFO: renamed from: H */
    private TextView f16472H;

    /* JADX INFO: renamed from: I */
    private TextView f16473I;

    /* JADX INFO: renamed from: J */
    private ImageView f16474J;

    /* JADX INFO: renamed from: K */
    private boolean f16475K;

    /* JADX INFO: renamed from: L */
    ObjectAnimator f16476L;

    public C3667G(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        m18053o(attributeSet, i8, AbstractC6601l.f29216b);
    }

    /* JADX INFO: renamed from: o */
    private void m18053o(AttributeSet attributeSet, int i8, int i9) {
        setFocusable(true);
        setFocusableInTouchMode(true);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        layoutInflaterFrom.inflate(AbstractC6598i.f29196r, this);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC6602m.f29224H, i8, i9);
        AbstractC1883a0.m8987b0(this, getContext(), AbstractC6602m.f29224H, attributeSet, typedArrayObtainStyledAttributes, i8, i9);
        int i10 = typedArrayObtainStyledAttributes.getInt(AbstractC6602m.f29226J, 0);
        boolean z8 = i10 == 0;
        boolean z9 = (i10 & 1) == 1;
        boolean z10 = (i10 & 2) == 2;
        boolean z11 = (i10 & 4) == 4;
        boolean z12 = !z11 && (i10 & 8) == 8;
        ImageView imageView = (ImageView) findViewById(AbstractC6596g.f29136p0);
        this.f16470F = imageView;
        if (imageView.getDrawable() == null) {
            this.f16470F.setVisibility(4);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f16470F, "alpha", 1.0f);
        this.f16476L = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(this.f16470F.getResources().getInteger(R.integer.config_shortAnimTime));
        ViewGroup viewGroup = (ViewGroup) findViewById(AbstractC6596g.f29102X);
        this.f16471G = viewGroup;
        if (z8) {
            removeView(viewGroup);
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (z9) {
            TextView textView = (TextView) layoutInflaterFrom.inflate(AbstractC6598i.f29200v, viewGroup, false);
            this.f16472H = textView;
            this.f16471G.addView(textView);
        }
        if (z10) {
            TextView textView2 = (TextView) layoutInflaterFrom.inflate(AbstractC6598i.f29199u, this.f16471G, false);
            this.f16473I = textView2;
            this.f16471G.addView(textView2);
        }
        if (z11 || z12) {
            int i11 = AbstractC6598i.f29198t;
            if (z12) {
                i11 = AbstractC6598i.f29197s;
            }
            ImageView imageView2 = (ImageView) layoutInflaterFrom.inflate(i11, this.f16471G, false);
            this.f16474J = imageView2;
            this.f16471G.addView(imageView2);
        }
        if (z9 && !z10 && this.f16474J != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f16472H.getLayoutParams();
            if (z12) {
                layoutParams.addRule(17, this.f16474J.getId());
            } else {
                layoutParams.addRule(16, this.f16474J.getId());
            }
            this.f16472H.setLayoutParams(layoutParams);
        }
        if (z10) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f16473I.getLayoutParams();
            if (!z9) {
                layoutParams2.addRule(10);
            }
            if (z12) {
                layoutParams2.removeRule(16);
                layoutParams2.removeRule(20);
                layoutParams2.addRule(17, this.f16474J.getId());
            }
            this.f16473I.setLayoutParams(layoutParams2);
        }
        ImageView imageView3 = this.f16474J;
        if (imageView3 != null) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) imageView3.getLayoutParams();
            if (z10) {
                layoutParams3.addRule(8, this.f16473I.getId());
            } else if (z9) {
                layoutParams3.addRule(8, this.f16472H.getId());
            }
            this.f16474J.setLayoutParams(layoutParams3);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC6602m.f29225I);
        if (drawable != null) {
            setInfoAreaBackground(drawable);
        }
        ImageView imageView4 = this.f16474J;
        if (imageView4 != null && imageView4.getDrawable() == null) {
            this.f16474J.setVisibility(8);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: p */
    private void m18054p() {
        this.f16470F.setAlpha(0.0f);
        if (this.f16475K) {
            this.f16476L.start();
        }
    }

    public Drawable getBadgeImage() {
        ImageView imageView = this.f16474J;
        if (imageView == null) {
            return null;
        }
        return imageView.getDrawable();
    }

    public CharSequence getContentText() {
        TextView textView = this.f16473I;
        if (textView == null) {
            return null;
        }
        return textView.getText();
    }

    public Drawable getInfoAreaBackground() {
        ViewGroup viewGroup = this.f16471G;
        if (viewGroup != null) {
            return viewGroup.getBackground();
        }
        return null;
    }

    public Drawable getMainImage() {
        ImageView imageView = this.f16470F;
        if (imageView == null) {
            return null;
        }
        return imageView.getDrawable();
    }

    public final ImageView getMainImageView() {
        return this.f16470F;
    }

    public CharSequence getTitleText() {
        TextView textView = this.f16472H;
        if (textView == null) {
            return null;
        }
        return textView.getText();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16475K = true;
        if (this.f16470F.getAlpha() == 0.0f) {
            m18054p();
        }
    }

    @Override // androidx.leanback.widget.AbstractC3726d, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f16475K = false;
        this.f16476L.cancel();
        this.f16470F.setAlpha(1.0f);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: renamed from: q */
    public void m18055q(Drawable drawable, boolean z8) {
        ImageView imageView = this.f16470F;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            this.f16476L.cancel();
            this.f16470F.setAlpha(1.0f);
            this.f16470F.setVisibility(4);
        } else {
            this.f16470F.setVisibility(0);
            if (z8) {
                m18054p();
            } else {
                this.f16476L.cancel();
                this.f16470F.setAlpha(1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m18056r(int i8, int i9) {
        ViewGroup.LayoutParams layoutParams = this.f16470F.getLayoutParams();
        layoutParams.width = i8;
        layoutParams.height = i9;
        this.f16470F.setLayoutParams(layoutParams);
    }

    public void setBadgeImage(Drawable drawable) {
        ImageView imageView = this.f16474J;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        if (drawable != null) {
            this.f16474J.setVisibility(0);
        } else {
            this.f16474J.setVisibility(8);
        }
    }

    public void setContentText(CharSequence charSequence) {
        TextView textView = this.f16473I;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public void setInfoAreaBackground(Drawable drawable) {
        ViewGroup viewGroup = this.f16471G;
        if (viewGroup != null) {
            viewGroup.setBackground(drawable);
        }
    }

    public void setInfoAreaBackgroundColor(int i8) {
        ViewGroup viewGroup = this.f16471G;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(i8);
        }
    }

    public void setMainImage(Drawable drawable) {
        m18055q(drawable, true);
    }

    public void setMainImageAdjustViewBounds(boolean z8) {
        ImageView imageView = this.f16470F;
        if (imageView != null) {
            imageView.setAdjustViewBounds(z8);
        }
    }

    public void setMainImageScaleType(ImageView.ScaleType scaleType) {
        ImageView imageView = this.f16470F;
        if (imageView != null) {
            imageView.setScaleType(scaleType);
        }
    }

    public void setTitleText(CharSequence charSequence) {
        TextView textView = this.f16472H;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public C3667G(Context context) {
        this(context, null);
    }

    public C3667G(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6591b.f28982p);
    }
}
