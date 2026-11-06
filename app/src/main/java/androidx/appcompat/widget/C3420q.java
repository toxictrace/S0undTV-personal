package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.AbstractC3483d;
import p135P.AbstractC1883a0;
import p297g.AbstractC6160i;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.appcompat.widget.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3420q {

    /* JADX INFO: renamed from: a */
    private final ImageView f14124a;

    /* JADX INFO: renamed from: b */
    private C3392X f14125b;

    /* JADX INFO: renamed from: c */
    private C3392X f14126c;

    /* JADX INFO: renamed from: d */
    private C3392X f14127d;

    /* JADX INFO: renamed from: e */
    private int f14128e = 0;

    public C3420q(ImageView imageView) {
        this.f14124a = imageView;
    }

    /* JADX INFO: renamed from: a */
    private boolean m15471a(Drawable drawable) {
        if (this.f14127d == null) {
            this.f14127d = new C3392X();
        }
        C3392X c3392x = this.f14127d;
        c3392x.m15337a();
        ColorStateList colorStateListM15972a = AbstractC3483d.m15972a(this.f14124a);
        if (colorStateListM15972a != null) {
            c3392x.f13989d = true;
            c3392x.f13986a = colorStateListM15972a;
        }
        PorterDuff.Mode modeM15973b = AbstractC3483d.m15973b(this.f14124a);
        if (modeM15973b != null) {
            c3392x.f13988c = true;
            c3392x.f13987b = modeM15973b;
        }
        if (!c3392x.f13989d && !c3392x.f13988c) {
            return false;
        }
        C3413j.m15440h(drawable, c3392x, this.f14124a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: l */
    private boolean m15472l() {
        return this.f14125b != null;
    }

    /* JADX INFO: renamed from: b */
    void m15473b() {
        if (this.f14124a.getDrawable() != null) {
            this.f14124a.getDrawable().setLevel(this.f14128e);
        }
    }

    /* JADX INFO: renamed from: c */
    void m15474c() {
        Drawable drawable = this.f14124a.getDrawable();
        if (drawable != null) {
            AbstractC3366J.m15133b(drawable);
        }
        if (drawable != null) {
            if (m15472l() && m15471a(drawable)) {
                return;
            }
            C3392X c3392x = this.f14126c;
            if (c3392x != null) {
                C3413j.m15440h(drawable, c3392x, this.f14124a.getDrawableState());
                return;
            }
            C3392X c3392x2 = this.f14125b;
            if (c3392x2 != null) {
                C3413j.m15440h(drawable, c3392x2, this.f14124a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    ColorStateList m15475d() {
        C3392X c3392x = this.f14126c;
        if (c3392x != null) {
            return c3392x.f13986a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    PorterDuff.Mode m15476e() {
        C3392X c3392x = this.f14126c;
        if (c3392x != null) {
            return c3392x.f13987b;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    boolean m15477f() {
        return !(this.f14124a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: renamed from: g */
    public void m15478g(AttributeSet attributeSet, int i8) {
        int iM15354n;
        C3393Y c3393yM15340u = C3393Y.m15340u(this.f14124a.getContext(), attributeSet, AbstractC6160i.f27522F, i8, 0);
        ImageView imageView = this.f14124a;
        AbstractC1883a0.m8987b0(imageView, imageView.getContext(), AbstractC6160i.f27522F, attributeSet, c3393yM15340u.m15357q(), i8, 0);
        try {
            Drawable drawable = this.f14124a.getDrawable();
            if (drawable == null && (iM15354n = c3393yM15340u.m15354n(AbstractC6160i.f27526G, -1)) != -1 && (drawable = AbstractC6285a.m31210b(this.f14124a.getContext(), iM15354n)) != null) {
                this.f14124a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC3366J.m15133b(drawable);
            }
            if (c3393yM15340u.m15358r(AbstractC6160i.f27530H)) {
                AbstractC3483d.m15974c(this.f14124a, c3393yM15340u.m15343c(AbstractC6160i.f27530H));
            }
            if (c3393yM15340u.m15358r(AbstractC6160i.f27534I)) {
                AbstractC3483d.m15975d(this.f14124a, AbstractC3366J.m15136e(c3393yM15340u.m15351k(AbstractC6160i.f27534I, -1), null));
            }
        } finally {
            c3393yM15340u.m15360w();
        }
    }

    /* JADX INFO: renamed from: h */
    void m15479h(Drawable drawable) {
        this.f14128e = drawable.getLevel();
    }

    /* JADX INFO: renamed from: i */
    public void m15480i(int i8) {
        if (i8 != 0) {
            Drawable drawableM31210b = AbstractC6285a.m31210b(this.f14124a.getContext(), i8);
            if (drawableM31210b != null) {
                AbstractC3366J.m15133b(drawableM31210b);
            }
            this.f14124a.setImageDrawable(drawableM31210b);
        } else {
            this.f14124a.setImageDrawable(null);
        }
        m15474c();
    }

    /* JADX INFO: renamed from: j */
    void m15481j(ColorStateList colorStateList) {
        if (this.f14126c == null) {
            this.f14126c = new C3392X();
        }
        C3392X c3392x = this.f14126c;
        c3392x.f13986a = colorStateList;
        c3392x.f13989d = true;
        m15474c();
    }

    /* JADX INFO: renamed from: k */
    void m15482k(PorterDuff.Mode mode) {
        if (this.f14126c == null) {
            this.f14126c = new C3392X();
        }
        C3392X c3392x = this.f14126c;
        c3392x.f13987b = mode;
        c3392x.f13988c = true;
        m15474c();
    }
}
