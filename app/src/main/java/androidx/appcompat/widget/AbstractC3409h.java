package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.core.widget.InterfaceC3488i;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.appcompat.widget.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3409h extends CheckBox implements InterfaceC3488i {

    /* JADX INFO: renamed from: n */
    private final C3411i f14081n;

    /* JADX INFO: renamed from: o */
    private final C3403e f14082o;

    /* JADX INFO: renamed from: p */
    private final C3427x f14083p;

    /* JADX INFO: renamed from: q */
    private C3417n f14084q;

    public AbstractC3409h(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        AbstractC3391W.m15331a(this, getContext());
        C3411i c3411i = new C3411i(this);
        this.f14081n = c3411i;
        c3411i.m15431d(attributeSet, i8);
        C3403e c3403e = new C3403e(this);
        this.f14082o = c3403e;
        c3403e.m15406e(attributeSet, i8);
        C3427x c3427x = new C3427x(this);
        this.f14083p = c3427x;
        c3427x.m15525p(attributeSet, i8);
        getEmojiTextViewHelper().m15466c(attributeSet, i8);
    }

    private C3417n getEmojiTextViewHelper() {
        if (this.f14084q == null) {
            this.f14084q = new C3417n(this);
        }
        return this.f14084q;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3403e c3403e = this.f14082o;
        if (c3403e != null) {
            c3403e.m15403b();
        }
        C3427x c3427x = this.f14083p;
        if (c3427x != null) {
            c3427x.m15515c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3403e c3403e = this.f14082o;
        if (c3403e != null) {
            return c3403e.m15404c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3403e c3403e = this.f14082o;
        if (c3403e != null) {
            return c3403e.m15405d();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C3411i c3411i = this.f14081n;
        if (c3411i != null) {
            return c3411i.m15429b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C3411i c3411i = this.f14081n;
        if (c3411i != null) {
            return c3411i.m15430c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f14083p.m15522m();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f14083p.m15523n();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().m15467d(z8);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3403e c3403e = this.f14082o;
        if (c3403e != null) {
            c3403e.m15407f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C3403e c3403e = this.f14082o;
        if (c3403e != null) {
            c3403e.m15408g(i8);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C3411i c3411i = this.f14081n;
        if (c3411i != null) {
            c3411i.m15432e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f14083p;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f14083p;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    public void setEmojiCompatEnabled(boolean z8) {
        getEmojiTextViewHelper().m15468e(z8);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m15464a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3403e c3403e = this.f14082o;
        if (c3403e != null) {
            c3403e.m15410i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3403e c3403e = this.f14082o;
        if (c3403e != null) {
            c3403e.m15411j(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C3411i c3411i = this.f14081n;
        if (c3411i != null) {
            c3411i.m15433f(colorStateList);
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C3411i c3411i = this.f14081n;
        if (c3411i != null) {
            c3411i.m15434g(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f14083p.m15512A(colorStateList);
        this.f14083p.m15515c();
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f14083p.m15513B(mode);
        this.f14083p.m15515c();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i8) {
        setButtonDrawable(AbstractC6285a.m31210b(getContext(), i8));
    }
}
