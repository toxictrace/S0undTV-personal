package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import p063H.AbstractC0746a;
import p135P.AbstractC1883a0;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: androidx.appcompat.widget.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3425v extends AbstractC3423t {

    /* JADX INFO: renamed from: d */
    private final SeekBar f14135d;

    /* JADX INFO: renamed from: e */
    private Drawable f14136e;

    /* JADX INFO: renamed from: f */
    private ColorStateList f14137f;

    /* JADX INFO: renamed from: g */
    private PorterDuff.Mode f14138g;

    /* JADX INFO: renamed from: h */
    private boolean f14139h;

    /* JADX INFO: renamed from: i */
    private boolean f14140i;

    C3425v(SeekBar seekBar) {
        super(seekBar);
        this.f14137f = null;
        this.f14138g = null;
        this.f14139h = false;
        this.f14140i = false;
        this.f14135d = seekBar;
    }

    /* JADX INFO: renamed from: e */
    private void m15494e() {
        Drawable drawable = this.f14136e;
        if (drawable != null) {
            if (this.f14139h || this.f14140i) {
                Drawable drawableM3526r = AbstractC0746a.m3526r(drawable.mutate());
                this.f14136e = drawableM3526r;
                if (this.f14139h) {
                    AbstractC0746a.m3523o(drawableM3526r, this.f14137f);
                }
                if (this.f14140i) {
                    AbstractC0746a.m3524p(this.f14136e, this.f14138g);
                }
                if (this.f14136e.isStateful()) {
                    this.f14136e.setState(this.f14135d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3423t
    /* JADX INFO: renamed from: b */
    void mo15487b(AttributeSet attributeSet, int i8) {
        super.mo15487b(attributeSet, i8);
        C3393Y c3393yM15340u = C3393Y.m15340u(this.f14135d.getContext(), attributeSet, AbstractC6160i.f27538J, i8, 0);
        SeekBar seekBar = this.f14135d;
        AbstractC1883a0.m8987b0(seekBar, seekBar.getContext(), AbstractC6160i.f27538J, attributeSet, c3393yM15340u.m15357q(), i8, 0);
        Drawable drawableM15348h = c3393yM15340u.m15348h(AbstractC6160i.f27542K);
        if (drawableM15348h != null) {
            this.f14135d.setThumb(drawableM15348h);
        }
        m15498i(c3393yM15340u.m15347g(AbstractC6160i.f27546L));
        if (c3393yM15340u.m15358r(AbstractC6160i.f27554N)) {
            this.f14138g = AbstractC3366J.m15136e(c3393yM15340u.m15351k(AbstractC6160i.f27554N, -1), this.f14138g);
            this.f14140i = true;
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27550M)) {
            this.f14137f = c3393yM15340u.m15343c(AbstractC6160i.f27550M);
            this.f14139h = true;
        }
        c3393yM15340u.m15360w();
        m15494e();
    }

    /* JADX INFO: renamed from: f */
    void m15495f(Canvas canvas) {
        if (this.f14136e != null) {
            int max = this.f14135d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f14136e.getIntrinsicWidth();
                int intrinsicHeight = this.f14136e.getIntrinsicHeight();
                int i8 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i9 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f14136e.setBounds(-i8, -i9, i8, i9);
                float width = ((this.f14135d.getWidth() - this.f14135d.getPaddingLeft()) - this.f14135d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f14135d.getPaddingLeft(), this.f14135d.getHeight() / 2);
                for (int i10 = 0; i10 <= max; i10++) {
                    this.f14136e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m15496g() {
        Drawable drawable = this.f14136e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f14135d.getDrawableState())) {
            this.f14135d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: h */
    void m15497h() {
        Drawable drawable = this.f14136e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: i */
    void m15498i(Drawable drawable) {
        Drawable drawable2 = this.f14136e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f14136e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f14135d);
            AbstractC0746a.m3521m(drawable, this.f14135d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f14135d.getDrawableState());
            }
            m15494e();
        }
        this.f14135d.invalidate();
    }
}
