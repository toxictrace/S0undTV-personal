package p070H6;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.leanback.widget.AbstractC3726d;
import androidx.media3.p245ui.PlayerView;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6601l;
import p354m0.AbstractC6602m;

/* JADX INFO: renamed from: H6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0966h extends AbstractC3726d {

    /* JADX INFO: renamed from: F */
    private ImageView f3835F;

    /* JADX INFO: renamed from: G */
    private ViewGroup f3836G;

    /* JADX INFO: renamed from: H */
    private TextView f3837H;

    /* JADX INFO: renamed from: I */
    private TextView f3838I;

    /* JADX INFO: renamed from: J */
    private TextView f3839J;

    /* JADX INFO: renamed from: K */
    private ImageView f3840K;

    /* JADX INFO: renamed from: L */
    private boolean f3841L;

    /* JADX INFO: renamed from: M */
    ObjectAnimator f3842M;

    /* JADX INFO: renamed from: N */
    private PlayerView f3843N;

    /* JADX INFO: renamed from: O */
    private ImageView f3844O;

    /* JADX INFO: renamed from: P */
    private TextView f3845P;

    /* JADX INFO: renamed from: Q */
    private TextView f3846Q;

    /* JADX INFO: renamed from: R */
    private TextView f3847R;

    /* JADX INFO: renamed from: S */
    private ProgressBar f3848S;

    public AbstractC0966h(Context context, AttributeSet attributeSet, int i8, boolean z8) {
        super(context, attributeSet, i8);
        m4199o(attributeSet, i8, AbstractC6601l.f29216b, z8);
    }

    /* JADX INFO: renamed from: o */
    private void m4199o(AttributeSet attributeSet, int i8, int i9, boolean z8) {
        setFocusable(true);
        setFocusableInTouchMode(true);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        layoutInflaterFrom.inflate(z8 ? AbstractC5843o.f25999t : AbstractC5843o.f25998s, this);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC6602m.f29224H, i8, i9);
        int i10 = typedArrayObtainStyledAttributes.getInt(AbstractC6602m.f29226J, 0);
        boolean z9 = i10 == 0;
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        this.f3835F = (ImageView) findViewById(AbstractC5842n.f25936v1);
        this.f3843N = (PlayerView) findViewById(AbstractC5842n.f25790F0);
        this.f3844O = (ImageView) findViewById(AbstractC5842n.f25934v);
        this.f3845P = (TextView) findViewById(AbstractC5842n.f25937w);
        this.f3846Q = (TextView) findViewById(AbstractC5842n.f25940x);
        this.f3847R = (TextView) findViewById(AbstractC5842n.f25931u);
        this.f3848S = (ProgressBar) findViewById(AbstractC5842n.f25802J0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f3835F, "alpha", 1.0f);
        this.f3842M = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(this.f3835F.getResources().getInteger(R.integer.config_shortAnimTime));
        ViewGroup viewGroup = (ViewGroup) findViewById(AbstractC6596g.f29102X);
        this.f3836G = viewGroup;
        if (z9) {
            removeView(viewGroup);
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (z10) {
            TextView textView = (TextView) layoutInflaterFrom.inflate(AbstractC5843o.f26003x, viewGroup, false);
            this.f3837H = textView;
            this.f3836G.addView(textView);
        }
        TextView textView2 = (TextView) layoutInflaterFrom.inflate(AbstractC5843o.f26001v, this.f3836G, false);
        this.f3838I = textView2;
        this.f3836G.addView(textView2);
        if (z11) {
            TextView textView3 = (TextView) layoutInflaterFrom.inflate(AbstractC5843o.f26002w, this.f3836G, false);
            this.f3839J = textView3;
            this.f3836G.addView(textView3);
        }
        ImageView imageView = (ImageView) layoutInflaterFrom.inflate(AbstractC5843o.f26000u, this.f3836G, false);
        this.f3840K = imageView;
        this.f3836G.addView(imageView);
        if (z10 && this.f3840K != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f3837H.getLayoutParams();
            layoutParams.removeRule(16);
            layoutParams.removeRule(20);
            layoutParams.addRule(17, this.f3840K.getId());
            this.f3837H.setLayoutParams(layoutParams);
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f3838I.getLayoutParams();
        if (!z10) {
            layoutParams2.addRule(10);
        }
        layoutParams2.removeRule(16);
        layoutParams2.removeRule(20);
        layoutParams2.addRule(17, this.f3840K.getId());
        this.f3838I.setLayoutParams(layoutParams2);
        if (z11) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f3839J.getLayoutParams();
            if (!z10) {
                layoutParams3.addRule(10);
            }
            layoutParams3.removeRule(16);
            layoutParams3.removeRule(20);
            layoutParams3.addRule(17, this.f3840K.getId());
            this.f3839J.setLayoutParams(layoutParams3);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC6602m.f29225I);
        if (drawable != null) {
            setInfoAreaBackground(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: p */
    private void m4200p() {
        this.f3835F.setAlpha(0.0f);
        if (this.f3841L) {
            this.f3842M.start();
        }
    }

    public ImageView getBadgeImage() {
        return this.f3840K;
    }

    public CharSequence getContentText() {
        TextView textView = this.f3839J;
        if (textView == null) {
            return null;
        }
        return textView.getText();
    }

    public Drawable getInfoAreaBackground() {
        ViewGroup viewGroup = this.f3836G;
        if (viewGroup != null) {
            return viewGroup.getBackground();
        }
        return null;
    }

    public TextView getLanguage() {
        return this.f3847R;
    }

    public Drawable getMainImage() {
        ImageView imageView = this.f3835F;
        if (imageView == null) {
            return null;
        }
        return imageView.getDrawable();
    }

    public ImageView getMainImageView() {
        return this.f3835F;
    }

    public PlayerView getPlayerView() {
        return this.f3843N;
    }

    public ProgressBar getProgressbar() {
        return this.f3848S;
    }

    public ImageView getStreamStatus() {
        ImageView imageView = this.f3844O;
        if (imageView == null) {
            return null;
        }
        return imageView;
    }

    public CharSequence getTitleText() {
        TextView textView = this.f3837H;
        if (textView == null) {
            return null;
        }
        return textView.getText();
    }

    public TextView getUpTime() {
        return this.f3845P;
    }

    public TextView getViewerCount() {
        return this.f3846Q;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3841L = true;
        if (this.f3835F.getAlpha() == 0.0f) {
            m4200p();
        }
    }

    @Override // androidx.leanback.widget.AbstractC3726d, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f3841L = false;
        this.f3842M.cancel();
        this.f3835F.setAlpha(1.0f);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: renamed from: q */
    public void m4201q(Drawable drawable, boolean z8) {
        ImageView imageView = this.f3835F;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            this.f3842M.cancel();
            this.f3835F.setAlpha(1.0f);
        } else if (z8) {
            m4200p();
        } else {
            this.f3842M.cancel();
            this.f3835F.setAlpha(1.0f);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m4202r(int i8, int i9) {
        ViewGroup.LayoutParams layoutParams = this.f3835F.getLayoutParams();
        layoutParams.width = i8;
        layoutParams.height = i9;
        this.f3835F.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: s */
    public void m4203s(int i8, int i9) {
        ViewGroup.LayoutParams layoutParams = this.f3843N.getLayoutParams();
        layoutParams.width = i8;
        layoutParams.height = i9;
        this.f3843N.setLayoutParams(layoutParams);
    }

    @Override // androidx.leanback.widget.AbstractC3726d, android.view.View
    public void setActivated(boolean z8) {
        super.setActivated(z8);
        if (z8) {
            this.f3844O.setVisibility(0);
            this.f3845P.setVisibility(0);
            this.f3846Q.setVisibility(0);
            this.f3847R.setVisibility(0);
            this.f3848S.setVisibility(8);
            return;
        }
        this.f3844O.setVisibility(8);
        this.f3845P.setVisibility(8);
        this.f3846Q.setVisibility(8);
        this.f3847R.setVisibility(8);
        this.f3848S.setVisibility(8);
    }

    public void setBadgeImage(Drawable drawable) {
        ImageView imageView = this.f3840K;
        if (imageView == null || drawable == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    public void setCategoryText(CharSequence charSequence) {
        TextView textView = this.f3838I;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public void setContentText(CharSequence charSequence) {
        TextView textView = this.f3839J;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public void setInfoAreaBackground(Drawable drawable) {
        ViewGroup viewGroup = this.f3836G;
        if (viewGroup != null) {
            viewGroup.setBackground(drawable);
        }
    }

    public void setInfoAreaBackgroundColor(int i8) {
        ViewGroup viewGroup = this.f3836G;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(i8);
        }
    }

    public void setMainImage(Drawable drawable) {
        m4201q(drawable, true);
    }

    public void setMainImageAdjustViewBounds(boolean z8) {
        ImageView imageView = this.f3835F;
        if (imageView != null) {
            imageView.setAdjustViewBounds(z8);
        }
    }

    public void setMainImageScaleType(ImageView.ScaleType scaleType) {
        ImageView imageView = this.f3835F;
        if (imageView != null) {
            imageView.setScaleType(scaleType);
        }
    }

    public void setTitleText(CharSequence charSequence) {
        TextView textView = this.f3837H;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public void setViewerCountText(CharSequence charSequence) {
        TextView textView = this.f3846Q;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public void setmProgressbarWidth(int i8) {
        ViewGroup.LayoutParams layoutParams = this.f3848S.getLayoutParams();
        layoutParams.width = i8;
        this.f3843N.setLayoutParams(layoutParams);
    }

    public AbstractC0966h(Context context, boolean z8) {
        this(context, null, z8);
    }

    public AbstractC0966h(Context context, AttributeSet attributeSet, boolean z8) {
        this(context, attributeSet, AbstractC6591b.f28982p, z8);
    }
}
