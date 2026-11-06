package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.widget.AbstractC3481b;
import p063H.AbstractC0746a;
import p135P.AbstractC1883a0;
import p297g.AbstractC6160i;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.appcompat.widget.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3411i {

    /* JADX INFO: renamed from: a */
    private final CompoundButton f14092a;

    /* JADX INFO: renamed from: b */
    private ColorStateList f14093b = null;

    /* JADX INFO: renamed from: c */
    private PorterDuff.Mode f14094c = null;

    /* JADX INFO: renamed from: d */
    private boolean f14095d = false;

    /* JADX INFO: renamed from: e */
    private boolean f14096e = false;

    /* JADX INFO: renamed from: f */
    private boolean f14097f;

    C3411i(CompoundButton compoundButton) {
        this.f14092a = compoundButton;
    }

    /* JADX INFO: renamed from: a */
    void m15428a() {
        Drawable drawableM15962a = AbstractC3481b.m15962a(this.f14092a);
        if (drawableM15962a != null) {
            if (this.f14095d || this.f14096e) {
                Drawable drawableMutate = AbstractC0746a.m3526r(drawableM15962a).mutate();
                if (this.f14095d) {
                    AbstractC0746a.m3523o(drawableMutate, this.f14093b);
                }
                if (this.f14096e) {
                    AbstractC0746a.m3524p(drawableMutate, this.f14094c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f14092a.getDrawableState());
                }
                this.f14092a.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    ColorStateList m15429b() {
        return this.f14093b;
    }

    /* JADX INFO: renamed from: c */
    PorterDuff.Mode m15430c() {
        return this.f14094c;
    }

    /* JADX INFO: renamed from: d */
    void m15431d(AttributeSet attributeSet, int i8) {
        int iM15354n;
        int iM15354n2;
        C3393Y c3393yM15340u = C3393Y.m15340u(this.f14092a.getContext(), attributeSet, AbstractC6160i.f27682t0, i8, 0);
        CompoundButton compoundButton = this.f14092a;
        AbstractC1883a0.m8987b0(compoundButton, compoundButton.getContext(), AbstractC6160i.f27682t0, attributeSet, c3393yM15340u.m15357q(), i8, 0);
        try {
            if (c3393yM15340u.m15358r(AbstractC6160i.f27690v0) && (iM15354n2 = c3393yM15340u.m15354n(AbstractC6160i.f27690v0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f14092a;
                    compoundButton2.setButtonDrawable(AbstractC6285a.m31210b(compoundButton2.getContext(), iM15354n2));
                } catch (Resources.NotFoundException unused) {
                    if (c3393yM15340u.m15358r(AbstractC6160i.f27686u0)) {
                        CompoundButton compoundButton3 = this.f14092a;
                        compoundButton3.setButtonDrawable(AbstractC6285a.m31210b(compoundButton3.getContext(), iM15354n));
                    }
                }
            } else if (c3393yM15340u.m15358r(AbstractC6160i.f27686u0) && (iM15354n = c3393yM15340u.m15354n(AbstractC6160i.f27686u0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f14092a;
                compoundButton4.setButtonDrawable(AbstractC6285a.m31210b(compoundButton4.getContext(), iM15354n));
            }
            if (c3393yM15340u.m15358r(AbstractC6160i.f27694w0)) {
                AbstractC3481b.m15963b(this.f14092a, c3393yM15340u.m15343c(AbstractC6160i.f27694w0));
            }
            if (c3393yM15340u.m15358r(AbstractC6160i.f27698x0)) {
                AbstractC3481b.m15964c(this.f14092a, AbstractC3366J.m15136e(c3393yM15340u.m15351k(AbstractC6160i.f27698x0, -1), null));
            }
        } finally {
            c3393yM15340u.m15360w();
        }
    }

    /* JADX INFO: renamed from: e */
    void m15432e() {
        if (this.f14097f) {
            this.f14097f = false;
        } else {
            this.f14097f = true;
            m15428a();
        }
    }

    /* JADX INFO: renamed from: f */
    void m15433f(ColorStateList colorStateList) {
        this.f14093b = colorStateList;
        this.f14095d = true;
        m15428a();
    }

    /* JADX INFO: renamed from: g */
    void m15434g(PorterDuff.Mode mode) {
        this.f14094c = mode;
        this.f14096e = true;
        m15428a();
    }
}
