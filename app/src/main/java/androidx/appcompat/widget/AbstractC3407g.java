package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.widget.AbstractC3486g;
import androidx.core.widget.InterfaceC3488i;
import p126O.InterfaceC1763a;

/* JADX INFO: renamed from: androidx.appcompat.widget.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3407g extends Button implements InterfaceC3488i {

    /* JADX INFO: renamed from: n */
    private final C3403e f14065n;

    /* JADX INFO: renamed from: o */
    private final C3427x f14066o;

    /* JADX INFO: renamed from: p */
    private C3417n f14067p;

    /* JADX INFO: renamed from: q */
    private C3427x.f f14068q;

    public AbstractC3407g(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        AbstractC3391W.m15331a(this, getContext());
        C3403e c3403e = new C3403e(this);
        this.f14065n = c3403e;
        c3403e.m15406e(attributeSet, i8);
        C3427x c3427x = new C3427x(this);
        this.f14066o = c3427x;
        c3427x.m15525p(attributeSet, i8);
        c3427x.m15515c();
        getEmojiTextViewHelper().m15466c(attributeSet, i8);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15412a(AbstractC3407g abstractC3407g, Typeface typeface) {
        abstractC3407g.getClass();
        super.setTypeface(typeface);
    }

    private C3417n getEmojiTextViewHelper() {
        if (this.f14067p == null) {
            this.f14067p = new C3417n(this);
        }
        return this.f14067p;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3403e c3403e = this.f14065n;
        if (c3403e != null) {
            c3403e.m15403b();
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            c3427x.m15515c();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC3412i0.f14098a) {
            return super.getAutoSizeMaxTextSize();
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            return c3427x.m15517h();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC3412i0.f14098a) {
            return super.getAutoSizeMinTextSize();
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            return c3427x.m15518i();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC3412i0.f14098a) {
            return super.getAutoSizeStepGranularity();
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            return c3427x.m15519j();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC3412i0.f14098a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C3427x c3427x = this.f14066o;
        return c3427x != null ? c3427x.m15520k() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC3412i0.f14098a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            return c3427x.m15521l();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3486g.m15993o(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().m15547a();
    }

    C3427x.f getFontVariationSettingsManager() {
        if (this.f14068q == null) {
            this.f14068q = new C3427x.f(this, new InterfaceC1763a() { // from class: androidx.appcompat.widget.f
                @Override // p126O.InterfaceC1763a
                public final void accept(Object obj) {
                    AbstractC3407g.m15412a(this.f14063a, (Typeface) obj);
                }
            });
        }
        return this.f14068q;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3403e c3403e = this.f14065n;
        if (c3403e != null) {
            return c3403e.m15404c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3403e c3403e = this.f14065n;
        if (c3403e != null) {
            return c3403e.m15405d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f14066o.m15522m();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f14066o.m15523n();
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().m15549c() : super.getTypeface();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            c3427x.m15527s(z8, i8, i9, i10, i11);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        super.onTextChanged(charSequence, i8, i9, i10);
        C3427x c3427x = this.f14066o;
        if (c3427x == null || AbstractC3412i0.f14098a || !c3427x.m15524o()) {
            return;
        }
        this.f14066o.m15516f();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().m15467d(z8);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i8, int i9, int i10, int i11) {
        if (AbstractC3412i0.f14098a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i8, i9, i10, i11);
            return;
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            c3427x.m15532x(i8, i9, i10, i11);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i8) {
        if (AbstractC3412i0.f14098a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i8);
            return;
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            c3427x.m15533y(iArr, i8);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i8) {
        if (AbstractC3412i0.f14098a) {
            super.setAutoSizeTextTypeWithDefaults(i8);
            return;
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            c3427x.m15534z(i8);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3403e c3403e = this.f14065n;
        if (c3403e != null) {
            c3403e.m15407f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C3403e c3403e = this.f14065n;
        if (c3403e != null) {
            c3403e.m15408g(i8);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3486g.m15994p(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        getEmojiTextViewHelper().m15468e(z8);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m15464a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().m15550d(str);
    }

    public void setSupportAllCaps(boolean z8) {
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            c3427x.m15531w(z8);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3403e c3403e = this.f14065n;
        if (c3403e != null) {
            c3403e.m15410i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3403e c3403e = this.f14065n;
        if (c3403e != null) {
            c3403e.m15411j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f14066o.m15512A(colorStateList);
        this.f14066o.m15515c();
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f14066o.m15513B(mode);
        this.f14066o.m15515c();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            c3427x.m15529u(context, i8);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i8, float f9) {
        if (AbstractC3412i0.f14098a) {
            super.setTextSize(i8, f9);
            return;
        }
        C3427x c3427x = this.f14066o;
        if (c3427x != null) {
            c3427x.m15514E(i8, f9);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT >= 26) {
            getFontVariationSettingsManager().m15551e(typeface);
        } else {
            super.setTypeface(typeface);
        }
    }
}
