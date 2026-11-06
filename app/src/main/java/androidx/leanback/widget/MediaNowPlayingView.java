package androidx.leanback.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class MediaNowPlayingView extends LinearLayout {

    /* JADX INFO: renamed from: n */
    private final ImageView f16615n;

    /* JADX INFO: renamed from: o */
    private final ImageView f16616o;

    /* JADX INFO: renamed from: p */
    private final ImageView f16617p;

    /* JADX INFO: renamed from: q */
    private final ObjectAnimator f16618q;

    /* JADX INFO: renamed from: r */
    private final ObjectAnimator f16619r;

    /* JADX INFO: renamed from: s */
    private final ObjectAnimator f16620s;

    /* JADX INFO: renamed from: t */
    protected final LinearInterpolator f16621t;

    public MediaNowPlayingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        this.f16621t = linearInterpolator;
        LayoutInflater.from(context).inflate(AbstractC6598i.f29168D, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(AbstractC6596g.f29115f);
        this.f16615n = imageView;
        ImageView imageView2 = (ImageView) findViewById(AbstractC6596g.f29117g);
        this.f16616o = imageView2;
        ImageView imageView3 = (ImageView) findViewById(AbstractC6596g.f29119h);
        this.f16617p = imageView3;
        imageView.setPivotY(imageView.getDrawable().getIntrinsicHeight());
        imageView2.setPivotY(imageView2.getDrawable().getIntrinsicHeight());
        imageView3.setPivotY(imageView3.getDrawable().getIntrinsicHeight());
        setDropScale(imageView);
        setDropScale(imageView2);
        setDropScale(imageView3);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleY", 0.41666666f, 0.25f, 0.41666666f, 0.5833333f, 0.75f, 0.8333333f, 0.9166667f, 1.0f, 0.9166667f, 1.0f, 0.8333333f, 0.6666667f, 0.5f, 0.33333334f, 0.16666667f, 0.33333334f, 0.5f, 0.5833333f, 0.75f, 0.9166667f, 0.75f, 0.5833333f, 0.41666666f, 0.25f, 0.41666666f, 0.6666667f, 0.41666666f, 0.25f, 0.33333334f, 0.41666666f);
        this.f16618q = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(2320L);
        objectAnimatorOfFloat.setInterpolator(linearInterpolator);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "scaleY", 1.0f, 0.9166667f, 0.8333333f, 0.9166667f, 1.0f, 0.9166667f, 0.75f, 0.5833333f, 0.75f, 0.9166667f, 1.0f, 0.8333333f, 0.6666667f, 0.8333333f, 1.0f, 0.9166667f, 0.75f, 0.41666666f, 0.25f, 0.41666666f, 0.6666667f, 0.8333333f, 1.0f, 0.8333333f, 0.75f, 0.6666667f, 1.0f);
        this.f16619r = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setDuration(2080L);
        objectAnimatorOfFloat2.setInterpolator(linearInterpolator);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView3, "scaleY", 0.6666667f, 0.75f, 0.8333333f, 1.0f, 0.9166667f, 0.75f, 0.5833333f, 0.41666666f, 0.5833333f, 0.6666667f, 0.75f, 1.0f, 0.9166667f, 1.0f, 0.75f, 0.5833333f, 0.75f, 0.9166667f, 1.0f, 0.8333333f, 0.6666667f, 0.75f, 0.5833333f, 0.41666666f, 0.25f, 0.6666667f);
        this.f16620s = objectAnimatorOfFloat3;
        objectAnimatorOfFloat3.setRepeatCount(-1);
        objectAnimatorOfFloat3.setDuration(2000L);
        objectAnimatorOfFloat3.setInterpolator(linearInterpolator);
    }

    /* JADX INFO: renamed from: a */
    private void m18372a() {
        m18373b(this.f16618q);
        m18373b(this.f16619r);
        m18373b(this.f16620s);
        this.f16615n.setVisibility(0);
        this.f16616o.setVisibility(0);
        this.f16617p.setVisibility(0);
    }

    /* JADX INFO: renamed from: b */
    private void m18373b(Animator animator) {
        if (animator.isStarted()) {
            return;
        }
        animator.start();
    }

    /* JADX INFO: renamed from: c */
    private void m18374c() {
        m18375d(this.f16618q, this.f16615n);
        m18375d(this.f16619r, this.f16616o);
        m18375d(this.f16620s, this.f16617p);
        this.f16615n.setVisibility(8);
        this.f16616o.setVisibility(8);
        this.f16617p.setVisibility(8);
    }

    /* JADX INFO: renamed from: d */
    private void m18375d(Animator animator, View view) {
        if (animator.isStarted()) {
            animator.cancel();
            setDropScale(view);
        }
    }

    static void setDropScale(View view) {
        view.setScaleY(0.083333336f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            m18372a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m18374c();
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        if (i8 == 8) {
            m18374c();
        } else {
            m18372a();
        }
    }
}
