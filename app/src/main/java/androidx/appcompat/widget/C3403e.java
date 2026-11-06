package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import p135P.AbstractC1883a0;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: androidx.appcompat.widget.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3403e {

    /* JADX INFO: renamed from: a */
    private final View f14056a;

    /* JADX INFO: renamed from: d */
    private C3392X f14059d;

    /* JADX INFO: renamed from: e */
    private C3392X f14060e;

    /* JADX INFO: renamed from: f */
    private C3392X f14061f;

    /* JADX INFO: renamed from: c */
    private int f14058c = -1;

    /* JADX INFO: renamed from: b */
    private final C3413j f14057b = C3413j.m15437b();

    C3403e(View view) {
        this.f14056a = view;
    }

    /* JADX INFO: renamed from: a */
    private boolean m15401a(Drawable drawable) {
        if (this.f14061f == null) {
            this.f14061f = new C3392X();
        }
        C3392X c3392x = this.f14061f;
        c3392x.m15337a();
        ColorStateList colorStateListM9014p = AbstractC1883a0.m9014p(this.f14056a);
        if (colorStateListM9014p != null) {
            c3392x.f13989d = true;
            c3392x.f13986a = colorStateListM9014p;
        }
        PorterDuff.Mode modeM9016q = AbstractC1883a0.m9016q(this.f14056a);
        if (modeM9016q != null) {
            c3392x.f13988c = true;
            c3392x.f13987b = modeM9016q;
        }
        if (!c3392x.f13989d && !c3392x.f13988c) {
            return false;
        }
        C3413j.m15440h(drawable, c3392x, this.f14056a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: k */
    private boolean m15402k() {
        return this.f14059d != null;
    }

    /* JADX INFO: renamed from: b */
    void m15403b() {
        Drawable background = this.f14056a.getBackground();
        if (background != null) {
            if (m15402k() && m15401a(background)) {
                return;
            }
            C3392X c3392x = this.f14060e;
            if (c3392x != null) {
                C3413j.m15440h(background, c3392x, this.f14056a.getDrawableState());
                return;
            }
            C3392X c3392x2 = this.f14059d;
            if (c3392x2 != null) {
                C3413j.m15440h(background, c3392x2, this.f14056a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    ColorStateList m15404c() {
        C3392X c3392x = this.f14060e;
        if (c3392x != null) {
            return c3392x.f13986a;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    PorterDuff.Mode m15405d() {
        C3392X c3392x = this.f14060e;
        if (c3392x != null) {
            return c3392x.f13987b;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    void m15406e(AttributeSet attributeSet, int i8) {
        C3393Y c3393yM15340u = C3393Y.m15340u(this.f14056a.getContext(), attributeSet, AbstractC6160i.f27573R2, i8, 0);
        View view = this.f14056a;
        AbstractC1883a0.m8987b0(view, view.getContext(), AbstractC6160i.f27573R2, attributeSet, c3393yM15340u.m15357q(), i8, 0);
        try {
            if (c3393yM15340u.m15358r(AbstractC6160i.f27577S2)) {
                this.f14058c = c3393yM15340u.m15354n(AbstractC6160i.f27577S2, -1);
                ColorStateList colorStateListM15443f = this.f14057b.m15443f(this.f14056a.getContext(), this.f14058c);
                if (colorStateListM15443f != null) {
                    m15409h(colorStateListM15443f);
                }
            }
            if (c3393yM15340u.m15358r(AbstractC6160i.f27581T2)) {
                AbstractC1883a0.m8999h0(this.f14056a, c3393yM15340u.m15343c(AbstractC6160i.f27581T2));
            }
            if (c3393yM15340u.m15358r(AbstractC6160i.f27585U2)) {
                AbstractC1883a0.m9001i0(this.f14056a, AbstractC3366J.m15136e(c3393yM15340u.m15351k(AbstractC6160i.f27585U2, -1), null));
            }
        } finally {
            c3393yM15340u.m15360w();
        }
    }

    /* JADX INFO: renamed from: f */
    void m15407f(Drawable drawable) {
        this.f14058c = -1;
        m15409h(null);
        m15403b();
    }

    /* JADX INFO: renamed from: g */
    void m15408g(int i8) {
        this.f14058c = i8;
        C3413j c3413j = this.f14057b;
        m15409h(c3413j != null ? c3413j.m15443f(this.f14056a.getContext(), i8) : null);
        m15403b();
    }

    /* JADX INFO: renamed from: h */
    void m15409h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f14059d == null) {
                this.f14059d = new C3392X();
            }
            C3392X c3392x = this.f14059d;
            c3392x.f13986a = colorStateList;
            c3392x.f13989d = true;
        } else {
            this.f14059d = null;
        }
        m15403b();
    }

    /* JADX INFO: renamed from: i */
    void m15410i(ColorStateList colorStateList) {
        if (this.f14060e == null) {
            this.f14060e = new C3392X();
        }
        C3392X c3392x = this.f14060e;
        c3392x.f13986a = colorStateList;
        c3392x.f13989d = true;
        m15403b();
    }

    /* JADX INFO: renamed from: j */
    void m15411j(PorterDuff.Mode mode) {
        if (this.f14060e == null) {
            this.f14060e = new C3392X();
        }
        C3392X c3392x = this.f14060e;
        c3392x.f13987b = mode;
        c3392x.f13988c = true;
        m15403b();
    }
}
