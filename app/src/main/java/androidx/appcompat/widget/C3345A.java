package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.AbstractC3307b;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.widget.AbstractC3486g;
import androidx.core.widget.InterfaceC3488i;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p054G.AbstractC0595u;
import p117N.AbstractC1684m;
import p126O.InterfaceC1763a;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.appcompat.widget.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3345A extends TextView implements InterfaceC3488i {

    /* JADX INFO: renamed from: n */
    private final C3403e f13620n;

    /* JADX INFO: renamed from: o */
    private final C3427x f13621o;

    /* JADX INFO: renamed from: p */
    private final C3426w f13622p;

    /* JADX INFO: renamed from: q */
    private C3417n f13623q;

    /* JADX INFO: renamed from: r */
    private boolean f13624r;

    /* JADX INFO: renamed from: s */
    private a f13625s;

    /* JADX INFO: renamed from: t */
    private Future f13626t;

    /* JADX INFO: renamed from: u */
    private C3427x.f f13627u;

    /* JADX INFO: renamed from: androidx.appcompat.widget.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface a {
        /* JADX INFO: renamed from: a */
        void mo15042a(int[] iArr, int i8);

        /* JADX INFO: renamed from: b */
        int[] mo15043b();

        /* JADX INFO: renamed from: c */
        TextClassifier mo15044c();

        /* JADX INFO: renamed from: d */
        int mo15045d();

        /* JADX INFO: renamed from: e */
        void mo15046e(TextClassifier textClassifier);

        /* JADX INFO: renamed from: f */
        void mo15047f(int i8);

        /* JADX INFO: renamed from: g */
        void mo15048g(int i8, int i9, int i10, int i11);

        /* JADX INFO: renamed from: h */
        int mo15049h();

        /* JADX INFO: renamed from: i */
        int mo15050i();

        /* JADX INFO: renamed from: j */
        void mo15051j(int i8);

        /* JADX INFO: renamed from: k */
        int mo15052k();

        /* JADX INFO: renamed from: l */
        void mo15053l(int i8);

        /* JADX INFO: renamed from: m */
        void mo15054m(int i8, float f9);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.A$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends b {
        c() {
            super();
        }

        @Override // androidx.appcompat.widget.C3345A.b, androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: f */
        public void mo15047f(int i8) {
            C3345A.super.setLastBaselineToBottomHeight(i8);
        }

        @Override // androidx.appcompat.widget.C3345A.b, androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: j */
        public void mo15051j(int i8) {
            C3345A.super.setFirstBaselineToTopHeight(i8);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.A$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends c {
        d() {
            super();
        }

        @Override // androidx.appcompat.widget.C3345A.b, androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: m */
        public void mo15054m(int i8, float f9) {
            C3345A.super.setLineHeight(i8, f9);
        }
    }

    public C3345A(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m15026e(C3345A c3345a, Typeface typeface) {
        c3345a.getClass();
        super.setTypeface(typeface);
    }

    private C3417n getEmojiTextViewHelper() {
        if (this.f13623q == null) {
            this.f13623q = new C3417n(this);
        }
        return this.f13623q;
    }

    /* JADX INFO: renamed from: t */
    private void m15041t() {
        Future future = this.f13626t;
        if (future != null) {
            try {
                this.f13626t = null;
                AbstractC3307b.m14783a(future.get());
                AbstractC3486g.m15990l(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3403e c3403e = this.f13620n;
        if (c3403e != null) {
            c3403e.m15403b();
        }
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15515c();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC3412i0.f14098a) {
            return getSuperCaller().mo15045d();
        }
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            return c3427x.m15517h();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC3412i0.f14098a) {
            return getSuperCaller().mo15050i();
        }
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            return c3427x.m15518i();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC3412i0.f14098a) {
            return getSuperCaller().mo15052k();
        }
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            return c3427x.m15519j();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC3412i0.f14098a) {
            return getSuperCaller().mo15043b();
        }
        C3427x c3427x = this.f13621o;
        return c3427x != null ? c3427x.m15520k() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC3412i0.f14098a) {
            return getSuperCaller().mo15049h() == 1 ? 1 : 0;
        }
        C3427x c3427x = this.f13621o;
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
    public int getFirstBaselineToTopHeight() {
        return AbstractC3486g.m15979a(this);
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().m15547a();
    }

    C3427x.f getFontVariationSettingsManager() {
        if (this.f13627u == null) {
            this.f13627u = new C3427x.f(this, new InterfaceC1763a() { // from class: androidx.appcompat.widget.z
                @Override // p126O.InterfaceC1763a
                public final void accept(Object obj) {
                    C3345A.m15026e(this.f14176a, (Typeface) obj);
                }
            });
        }
        return this.f13627u;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return AbstractC3486g.m15980b(this);
    }

    a getSuperCaller() {
        if (this.f13625s == null) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 34) {
                this.f13625s = new d();
            } else if (i8 >= 28) {
                this.f13625s = new c();
            } else if (i8 >= 26) {
                this.f13625s = new b();
            }
        }
        return this.f13625s;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3403e c3403e = this.f13620n;
        if (c3403e != null) {
            return c3403e.m15404c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3403e c3403e = this.f13620n;
        if (c3403e != null) {
            return c3403e.m15405d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f13621o.m15522m();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f13621o.m15523n();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m15041t();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C3426w c3426w;
        return (Build.VERSION.SDK_INT >= 28 || (c3426w = this.f13622p) == null) ? getSuperCaller().mo15044c() : c3426w.m15499a();
    }

    public AbstractC1684m.a getTextMetricsParamsCompat() {
        return AbstractC3486g.m15983e(this);
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().m15549c() : super.getTypeface();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f13621o.m15530v(this, inputConnectionOnCreateInputConnection, editorInfo);
        return AbstractC3418o.m15470a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 30 || i8 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15527s(z8, i8, i9, i10, i11);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i8, int i9) {
        m15041t();
        super.onMeasure(i8, i9);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        super.onTextChanged(charSequence, i8, i9, i10);
        C3427x c3427x = this.f13621o;
        if (c3427x == null || AbstractC3412i0.f14098a || !c3427x.m15524o()) {
            return;
        }
        this.f13621o.m15516f();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().m15467d(z8);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i8, int i9, int i10, int i11) {
        if (AbstractC3412i0.f14098a) {
            getSuperCaller().mo15048g(i8, i9, i10, i11);
            return;
        }
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15532x(i8, i9, i10, i11);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i8) {
        if (AbstractC3412i0.f14098a) {
            getSuperCaller().mo15042a(iArr, i8);
            return;
        }
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15533y(iArr, i8);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i8) {
        if (AbstractC3412i0.f14098a) {
            getSuperCaller().mo15053l(i8);
            return;
        }
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15534z(i8);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3403e c3403e = this.f13620n;
        if (c3403e != null) {
            c3403e.m15407f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C3403e c3403e = this.f13620n;
        if (c3403e != null) {
            c3403e.m15408g(i8);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15528t();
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
    public void setFirstBaselineToTopHeight(int i8) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo15051j(i8);
        } else {
            AbstractC3486g.m15986h(this, i8);
        }
    }

    @Override // android.widget.TextView
    public boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().m15550d(str);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i8) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo15047f(i8);
        } else {
            AbstractC3486g.m15987i(this, i8);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i8) {
        AbstractC3486g.m15988j(this, i8);
    }

    public void setPrecomputedText(AbstractC1684m abstractC1684m) {
        AbstractC3486g.m15990l(this, abstractC1684m);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3403e c3403e = this.f13620n;
        if (c3403e != null) {
            c3403e.m15410i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3403e c3403e = this.f13620n;
        if (c3403e != null) {
            c3403e.m15411j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f13621o.m15512A(colorStateList);
        this.f13621o.m15515c();
    }

    @Override // androidx.core.widget.InterfaceC3488i
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f13621o.m15513B(mode);
        this.f13621o.m15515c();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15529u(context, i8);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C3426w c3426w;
        if (Build.VERSION.SDK_INT >= 28 || (c3426w = this.f13622p) == null) {
            getSuperCaller().mo15046e(textClassifier);
        } else {
            c3426w.m15500b(textClassifier);
        }
    }

    public void setTextFuture(Future<AbstractC1684m> future) {
        this.f13626t = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(AbstractC1684m.a aVar) {
        AbstractC3486g.m15992n(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i8, float f9) {
        if (AbstractC3412i0.f14098a) {
            super.setTextSize(i8, f9);
            return;
        }
        C3427x c3427x = this.f13621o;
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

    public C3345A(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i8, float f9) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().mo15054m(i8, f9);
        } else {
            AbstractC3486g.m15989k(this, i8, f9);
        }
    }

    public C3345A(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f13624r = false;
        this.f13625s = null;
        AbstractC3391W.m15331a(this, getContext());
        C3403e c3403e = new C3403e(this);
        this.f13620n = c3403e;
        c3403e.m15406e(attributeSet, i8);
        C3427x c3427x = new C3427x(this);
        this.f13621o = c3427x;
        c3427x.m15525p(attributeSet, i8);
        c3427x.m15515c();
        this.f13622p = new C3426w(this);
        getEmojiTextViewHelper().m15466c(attributeSet, i8);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i8, int i9, int i10, int i11) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i8 != 0 ? AbstractC6285a.m31210b(context, i8) : null, i9 != 0 ? AbstractC6285a.m31210b(context, i9) : null, i10 != 0 ? AbstractC6285a.m31210b(context, i10) : null, i11 != 0 ? AbstractC6285a.m31210b(context, i11) : null);
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i8, int i9, int i10, int i11) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i8 != 0 ? AbstractC6285a.m31210b(context, i8) : null, i9 != 0 ? AbstractC6285a.m31210b(context, i9) : null, i10 != 0 ? AbstractC6285a.m31210b(context, i10) : null, i11 != 0 ? AbstractC6285a.m31210b(context, i11) : null);
        C3427x c3427x = this.f13621o;
        if (c3427x != null) {
            c3427x.m15528t();
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i8) {
        if (this.f13624r) {
            return;
        }
        if (typeface != null && i8 > 0) {
            typeface = AbstractC0595u.m2762a(getContext(), typeface, i8);
        }
        this.f13624r = true;
        try {
            super.setTypeface(typeface, i8);
        } finally {
            this.f13624r = false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements a {
        b() {
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: a */
        public void mo15042a(int[] iArr, int i8) {
            C3345A.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i8);
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: b */
        public int[] mo15043b() {
            return C3345A.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: c */
        public TextClassifier mo15044c() {
            return C3345A.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: d */
        public int mo15045d() {
            return C3345A.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: e */
        public void mo15046e(TextClassifier textClassifier) {
            C3345A.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: g */
        public void mo15048g(int i8, int i9, int i10, int i11) {
            C3345A.super.setAutoSizeTextTypeUniformWithConfiguration(i8, i9, i10, i11);
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: h */
        public int mo15049h() {
            return C3345A.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: i */
        public int mo15050i() {
            return C3345A.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: k */
        public int mo15052k() {
            return C3345A.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: l */
        public void mo15053l(int i8) {
            C3345A.super.setAutoSizeTextTypeWithDefaults(i8);
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: f */
        public void mo15047f(int i8) {
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: j */
        public void mo15051j(int i8) {
        }

        @Override // androidx.appcompat.widget.C3345A.a
        /* JADX INFO: renamed from: m */
        public void mo15054m(int i8, float f9) {
        }
    }
}
