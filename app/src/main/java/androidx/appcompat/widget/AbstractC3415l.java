package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.widget.AbstractC3486g;
import androidx.core.widget.C3487h;
import androidx.core.widget.InterfaceC3488i;
import p126O.InterfaceC1763a;
import p135P.AbstractC1883a0;
import p135P.C1891d;
import p135P.InterfaceC1849J;
import p162S.AbstractC2308c;
import p162S.AbstractC2310e;

/* JADX INFO: renamed from: androidx.appcompat.widget.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3415l extends EditText implements InterfaceC1849J, InterfaceC3488i {

    /* JADX INFO: renamed from: n */
    private final C3403e f14109n;

    /* JADX INFO: renamed from: o */
    private final C3427x f14110o;

    /* JADX INFO: renamed from: p */
    private final C3426w f14111p;

    /* JADX INFO: renamed from: q */
    private final C3487h f14112q;

    /* JADX INFO: renamed from: r */
    private final C3416m f14113r;

    /* JADX INFO: renamed from: s */
    private a f14114s;

    /* JADX INFO: renamed from: t */
    private C3427x.f f14115t;

    /* JADX INFO: renamed from: androidx.appcompat.widget.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a {
        a() {
        }

        /* JADX INFO: renamed from: a */
        public TextClassifier m15457a() {
            return AbstractC3415l.super.getTextClassifier();
        }

        /* JADX INFO: renamed from: b */
        public void m15458b(TextClassifier textClassifier) {
            AbstractC3415l.super.setTextClassifier(textClassifier);
        }
    }

    public AbstractC3415l(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        AbstractC3391W.m15331a(this, getContext());
        C3403e c3403e = new C3403e(this);
        this.f14109n = c3403e;
        c3403e.m15406e(attributeSet, i8);
        C3427x c3427x = new C3427x(this);
        this.f14110o = c3427x;
        c3427x.m15525p(attributeSet, i8);
        c3427x.m15515c();
        this.f14111p = new C3426w(this);
        this.f14112q = new C3487h();
        C3416m c3416m = new C3416m(this);
        this.f14113r = c3416m;
        c3416m.m15461c(attributeSet, i8);
        m15456f(c3416m);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m15452b(AbstractC3415l abstractC3415l, Typeface typeface) {
        abstractC3415l.getClass();
        super.setTypeface(typeface);
    }

    private a getSuperCaller() {
        if (this.f14114s == null) {
            this.f14114s = new a();
        }
        return this.f14114s;
    }

    @Override // p135P.InterfaceC1849J
    /* JADX INFO: renamed from: a */
    public C1891d mo8898a(C1891d c1891d) {
        return this.f14112q.mo8896a(this, c1891d);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3403e c3403e = this.f14109n;
        if (c3403e != null) {
            c3403e.m15403b();
        }
        C3427x c3427x = this.f14110o;
        if (c3427x != null) {
            c3427x.m15515c();
        }
    }

    /* JADX INFO: renamed from: f */
    void m15456f(C3416m c3416m) {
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

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3486g.m15993o(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().m15547a();
    }

    C3427x.f getFontVariationSettingsManager() {
        if (this.f14115t == null) {
            this.f14115t = new C3427x.f(this, new InterfaceC1763a() { // from class: androidx.appcompat.widget.k
                @Override // p126O.InterfaceC1763a
                public final void accept(Object obj) {
                    AbstractC3415l.m15452b(this.f14108a, (Typeface) obj);
                }
            });
        }
        return this.f14115t;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3403e c3403e = this.f14109n;
        if (c3403e != null) {
            return c3403e.m15404c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3403e c3403e = this.f14109n;
        if (c3403e != null) {
            return c3403e.m15405d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f14110o.m15522m();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f14110o.m15523n();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C3426w c3426w;
        return (Build.VERSION.SDK_INT >= 28 || (c3426w = this.f14111p) == null) ? getSuperCaller().m15457a() : c3426w.m15499a();
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().m15549c() : super.getTypeface();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrM9030z;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f14110o.m15530v(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionM15470a = AbstractC3418o.m15470a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionM15470a != null && Build.VERSION.SDK_INT <= 30 && (strArrM9030z = AbstractC1883a0.m9030z(this)) != null) {
            AbstractC2308c.m10772d(editorInfo, strArrM9030z);
            inputConnectionM15470a = AbstractC2310e.m10781c(this, inputConnectionM15470a, editorInfo);
        }
        return this.f14113r.m15462d(inputConnectionM15470a, editorInfo);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 || i8 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (AbstractC3424u.m15489a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i8) {
        if (AbstractC3424u.m15490b(this, i8)) {
            return true;
        }
        return super.onTextContextMenuItem(i8);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3403e c3403e = this.f14109n;
        if (c3403e != null) {
            c3403e.m15407f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C3403e c3403e = this.f14109n;
        if (c3403e != null) {
            c3403e.m15408g(i8);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f14110o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f14110o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3486g.m15994p(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        this.f14113r.m15463e(z8);
    }

    @Override // android.widget.TextView
    public boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().m15550d(str);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f14113r.m15459a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3403e c3403e = this.f14109n;
        if (c3403e != null) {
            c3403e.m15410i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3403e c3403e = this.f14109n;
        if (c3403e != null) {
            c3403e.m15411j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f14110o.m15512A(colorStateList);
        this.f14110o.m15515c();
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f14110o.m15513B(mode);
        this.f14110o.m15515c();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C3427x c3427x = this.f14110o;
        if (c3427x != null) {
            c3427x.m15529u(context, i8);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C3426w c3426w;
        if (Build.VERSION.SDK_INT >= 28 || (c3426w = this.f14111p) == null) {
            getSuperCaller().m15458b(textClassifier);
        } else {
            c3426w.m15500b(textClassifier);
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

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
