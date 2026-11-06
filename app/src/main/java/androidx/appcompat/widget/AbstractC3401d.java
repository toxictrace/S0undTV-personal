package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import androidx.core.widget.AbstractC3486g;
import androidx.core.widget.InterfaceC3488i;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.appcompat.widget.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3401d extends AutoCompleteTextView implements InterfaceC3488i {

    /* JADX INFO: renamed from: q */
    private static final int[] f14052q = {R.attr.popupBackground};

    /* JADX INFO: renamed from: n */
    private final C3403e f14053n;

    /* JADX INFO: renamed from: o */
    private final C3427x f14054o;

    /* JADX INFO: renamed from: p */
    private final C3416m f14055p;

    public AbstractC3401d(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        AbstractC3391W.m15331a(this, getContext());
        C3393Y c3393yM15340u = C3393Y.m15340u(getContext(), attributeSet, f14052q, i8, 0);
        if (c3393yM15340u.m15358r(0)) {
            setDropDownBackgroundDrawable(c3393yM15340u.m15347g(0));
        }
        c3393yM15340u.m15360w();
        C3403e c3403e = new C3403e(this);
        this.f14053n = c3403e;
        c3403e.m15406e(attributeSet, i8);
        C3427x c3427x = new C3427x(this);
        this.f14054o = c3427x;
        c3427x.m15525p(attributeSet, i8);
        c3427x.m15515c();
        C3416m c3416m = new C3416m(this);
        this.f14055p = c3416m;
        c3416m.m15461c(attributeSet, i8);
        m15398a(c3416m);
    }

    /* JADX INFO: renamed from: a */
    void m15398a(C3416m c3416m) {
        KeyListener keyListener = getKeyListener();
        if (c3416m.m15460b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM15459a = c3416m.m15459a(keyListener);
            if (keyListenerM15459a == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerM15459a);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3403e c3403e = this.f14053n;
        if (c3403e != null) {
            c3403e.m15403b();
        }
        C3427x c3427x = this.f14054o;
        if (c3427x != null) {
            c3427x.m15515c();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3486g.m15993o(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3403e c3403e = this.f14053n;
        if (c3403e != null) {
            return c3403e.m15404c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3403e c3403e = this.f14053n;
        if (c3403e != null) {
            return c3403e.m15405d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f14054o.m15522m();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f14054o.m15523n();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f14055p.m15462d(AbstractC3418o.m15470a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3403e c3403e = this.f14053n;
        if (c3403e != null) {
            c3403e.m15407f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C3403e c3403e = this.f14053n;
        if (c3403e != null) {
            c3403e.m15408g(i8);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f14054o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f14054o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3486g.m15994p(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i8) {
        setDropDownBackgroundDrawable(AbstractC6285a.m31210b(getContext(), i8));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        this.f14055p.m15463e(z8);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f14055p.m15459a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3403e c3403e = this.f14053n;
        if (c3403e != null) {
            c3403e.m15410i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3403e c3403e = this.f14053n;
        if (c3403e != null) {
            c3403e.m15411j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f14054o.m15512A(colorStateList);
        this.f14054o.m15515c();
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f14054o.m15513B(mode);
        this.f14054o.m15515c();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C3427x c3427x = this.f14054o;
        if (c3427x != null) {
            c3427x.m15529u(context, i8);
        }
    }
}
