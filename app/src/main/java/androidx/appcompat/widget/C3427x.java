package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.widget.AbstractC3486g;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Objects;
import p045F.AbstractC0446k;
import p126O.AbstractC1772j;
import p126O.InterfaceC1763a;
import p135P.AbstractC1883a0;
import p162S.AbstractC2308c;
import p297g.AbstractC6160i;
import p408s.C7171k;

/* JADX INFO: renamed from: androidx.appcompat.widget.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3427x {

    /* JADX INFO: renamed from: a */
    private final TextView f14143a;

    /* JADX INFO: renamed from: b */
    private C3392X f14144b;

    /* JADX INFO: renamed from: c */
    private C3392X f14145c;

    /* JADX INFO: renamed from: d */
    private C3392X f14146d;

    /* JADX INFO: renamed from: e */
    private C3392X f14147e;

    /* JADX INFO: renamed from: f */
    private C3392X f14148f;

    /* JADX INFO: renamed from: g */
    private C3392X f14149g;

    /* JADX INFO: renamed from: h */
    private C3392X f14150h;

    /* JADX INFO: renamed from: i */
    private final C3357B f14151i;

    /* JADX INFO: renamed from: l */
    private Typeface f14154l;

    /* JADX INFO: renamed from: n */
    private boolean f14156n;

    /* JADX INFO: renamed from: j */
    private int f14152j = 0;

    /* JADX INFO: renamed from: k */
    private int f14153k = -1;

    /* JADX INFO: renamed from: m */
    private String f14155m = null;

    /* JADX INFO: renamed from: androidx.appcompat.widget.x$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ TextView f14161n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Typeface f14162o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ int f14163p;

        b(TextView textView, Typeface typeface, int i8) {
            this.f14161n = textView;
            this.f14162o = typeface;
            this.f14163p = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3427x.m15509e(this.f14161n, this.f14162o, this.f14163p);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.x$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        /* JADX INFO: renamed from: a */
        static LocaleList m15535a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        /* JADX INFO: renamed from: b */
        static void m15536b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.x$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d {

        /* JADX INFO: renamed from: a */
        private static final C7171k f14165a = new C7171k(30);

        /* JADX INFO: renamed from: b */
        private static Paint f14166b;

        /* JADX INFO: renamed from: androidx.appcompat.widget.x$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class a {

            /* JADX INFO: renamed from: a */
            private final Typeface f14167a;

            /* JADX INFO: renamed from: b */
            private final String f14168b;

            /* JADX INFO: renamed from: c */
            private final int f14169c;

            a(Typeface typeface, String str, int i8) {
                this.f14167a = typeface;
                this.f14168b = str;
                this.f14169c = i8;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f14169c == aVar.f14169c && Objects.equals(this.f14167a, aVar.f14167a) && Objects.equals(this.f14168b, aVar.f14168b);
            }

            public int hashCode() {
                return Objects.hash(this.f14167a, this.f14168b, Integer.valueOf(this.f14169c));
            }
        }

        /* JADX INFO: renamed from: a */
        static String m15537a(String str, int i8) {
            FontVariationAxis[] fontVariationAxisArr;
            if (i8 != 0) {
                if (TextUtils.isEmpty(str)) {
                    fontVariationAxisArr = new FontVariationAxis[0];
                } else {
                    FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(str);
                    if (fontVariationAxisArrFromFontVariationSettings != null) {
                        fontVariationAxisArr = fontVariationAxisArrFromFontVariationSettings;
                    }
                }
                boolean z8 = false;
                for (int i9 = 0; i9 < fontVariationAxisArr.length; i9++) {
                    FontVariationAxis fontVariationAxis = fontVariationAxisArr[i9];
                    if ("wght".equals(fontVariationAxis.getTag())) {
                        fontVariationAxisArr[i9] = new FontVariationAxis("wght", m15538b(fontVariationAxis.getStyleValue() + i8));
                        z8 = true;
                    }
                }
                if (!z8) {
                    FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[fontVariationAxisArr.length + 1];
                    System.arraycopy(fontVariationAxisArr, 0, fontVariationAxisArr2, 0, fontVariationAxisArr.length);
                    fontVariationAxisArr2[fontVariationAxisArr.length] = new FontVariationAxis("wght", m15538b(i8 + 400));
                    fontVariationAxisArr = fontVariationAxisArr2;
                }
                return FontVariationAxis.toFontVariationSettings(fontVariationAxisArr);
            }
            return str;
        }

        /* JADX INFO: renamed from: b */
        private static float m15538b(float f9) {
            if (f9 < 1.0f) {
                return 1.0f;
            }
            return Math.min(f9, 1000.0f);
        }

        /* JADX INFO: renamed from: c */
        static Typeface m15539c(Typeface typeface, String str, int i8) {
            a aVar = new a(typeface, str, i8);
            C7171k c7171k = f14165a;
            Typeface typeface2 = (Typeface) c7171k.m33843d(aVar);
            if (typeface2 != null) {
                return typeface2;
            }
            Paint paint = f14166b;
            if (paint == null) {
                paint = new Paint();
                f14166b = paint;
            }
            String strM15537a = m15537a(str, i8);
            if (Objects.equals(paint.getFontVariationSettings(), strM15537a)) {
                paint.setFontVariationSettings(null);
            }
            paint.setTypeface(typeface);
            if (!paint.setFontVariationSettings(strM15537a)) {
                return null;
            }
            Typeface typeface3 = paint.getTypeface();
            c7171k.m33845f(aVar, typeface3);
            return typeface3;
        }

        /* JADX INFO: renamed from: d */
        static int m15540d(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        /* JADX INFO: renamed from: e */
        static String m15541e(TextView textView) {
            return textView.getFontVariationSettings();
        }

        /* JADX INFO: renamed from: f */
        static void m15542f(TextView textView, int i8, int i9, int i10, int i11) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i8, i9, i10, i11);
        }

        /* JADX INFO: renamed from: g */
        static void m15543g(TextView textView, int[] iArr, int i8) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i8);
        }

        /* JADX INFO: renamed from: h */
        static boolean m15544h(TextView textView, String str) {
            if (Objects.equals(textView.getFontVariationSettings(), str)) {
                textView.setFontVariationSettings("");
            }
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.x$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class e {
        /* JADX INFO: renamed from: a */
        static Typeface m15545a(Typeface typeface, int i8, boolean z8) {
            return Typeface.create(typeface, i8, z8);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.x$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class f {

        /* JADX INFO: renamed from: a */
        private final TextView f14170a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC1763a f14171b;

        /* JADX INFO: renamed from: c */
        private Typeface f14172c;

        /* JADX INFO: renamed from: d */
        private Typeface f14173d;

        /* JADX INFO: renamed from: e */
        private String f14174e;

        /* JADX INFO: renamed from: f */
        private int f14175f = -1;

        f(TextView textView, InterfaceC1763a interfaceC1763a) {
            this.f14170a = textView;
            this.f14171b = interfaceC1763a;
        }

        /* JADX INFO: renamed from: f */
        private void m15546f(Typeface typeface) {
            this.f14173d = typeface;
            this.f14171b.accept(typeface);
        }

        /* JADX INFO: renamed from: a */
        public String m15547a() {
            return this.f14174e;
        }

        /* JADX INFO: renamed from: b */
        int m15548b() {
            int i8;
            int i9 = this.f14175f;
            if (i9 != -1) {
                return i9;
            }
            if (Build.VERSION.SDK_INT < 31 || (i8 = this.f14170a.getContext().getResources().getConfiguration().fontWeightAdjustment) == Integer.MAX_VALUE) {
                return 0;
            }
            return i8;
        }

        /* JADX INFO: renamed from: c */
        public Typeface m15549c() {
            return this.f14172c;
        }

        /* JADX INFO: renamed from: d */
        public boolean m15550d(String str) {
            Typeface typeface = this.f14172c;
            TextPaint paint = this.f14170a.getPaint();
            if (this.f14173d != paint.getTypeface()) {
                Log.w("FontVarSettings", "getPaint().getTypeface() changed unexpectedly. App code should not modify the result of getPaint().");
                typeface = paint.getTypeface();
            }
            int iM15548b = m15548b();
            if (iM15548b == Integer.MAX_VALUE) {
                iM15548b = 0;
            }
            Typeface typefaceM15539c = d.m15539c(typeface, str, iM15548b);
            if (typefaceM15539c == null) {
                return false;
            }
            m15546f(typefaceM15539c);
            this.f14174e = str;
            return true;
        }

        /* JADX INFO: renamed from: e */
        public void m15551e(Typeface typeface) {
            this.f14172c = typeface;
            m15546f(typeface);
        }
    }

    C3427x(TextView textView) {
        this.f14143a = textView;
        this.f14151i = new C3357B(textView);
    }

    /* JADX INFO: renamed from: C */
    private void m15502C(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f14143a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f14143a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f14143a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f14143a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f14143a.getCompoundDrawables();
        TextView textView2 = this.f14143a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: D */
    private void m15503D() {
        C3392X c3392x = this.f14150h;
        this.f14144b = c3392x;
        this.f14145c = c3392x;
        this.f14146d = c3392x;
        this.f14147e = c3392x;
        this.f14148f = c3392x;
        this.f14149g = c3392x;
    }

    /* JADX INFO: renamed from: F */
    private void m15504F(int i8, float f9) {
        this.f14151i.m15117t(i8, f9);
    }

    /* JADX INFO: renamed from: G */
    private boolean m15505G(Context context, C3393Y c3393y) {
        String strM15355o;
        int i8;
        Typeface typeface;
        this.f14152j = c3393y.m15351k(AbstractC6160i.f27600Y1, this.f14152j);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            int iM15351k = c3393y.m15351k(AbstractC6160i.f27636h2, -1);
            this.f14153k = iM15351k;
            if (iM15351k != -1) {
                this.f14152j &= 2;
            }
        }
        if (i9 >= 26 && c3393y.m15358r(AbstractC6160i.f27644j2)) {
            this.f14155m = c3393y.m15355o(AbstractC6160i.f27644j2);
        }
        if (!c3393y.m15358r(AbstractC6160i.f27632g2) && !c3393y.m15358r(AbstractC6160i.f27640i2)) {
            if (!c3393y.m15358r(AbstractC6160i.f27596X1)) {
                if (i9 < 28 || (i8 = this.f14153k) == -1 || (typeface = this.f14154l) == null) {
                    return false;
                }
                this.f14154l = e.m15545a(typeface, i8, (this.f14152j & 2) != 0);
                return true;
            }
            this.f14156n = false;
            int iM15351k2 = c3393y.m15351k(AbstractC6160i.f27596X1, 1);
            if (iM15351k2 == 1) {
                this.f14154l = Typeface.SANS_SERIF;
            } else if (iM15351k2 == 2) {
                this.f14154l = Typeface.SERIF;
            } else if (iM15351k2 == 3) {
                this.f14154l = Typeface.MONOSPACE;
            }
            return true;
        }
        this.f14154l = null;
        int i10 = c3393y.m15358r(AbstractC6160i.f27640i2) ? AbstractC6160i.f27640i2 : AbstractC6160i.f27632g2;
        int i11 = this.f14153k;
        int i12 = this.f14152j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM15350j = c3393y.m15350j(i10, this.f14152j, m15511q(i11, i12));
                if (typefaceM15350j != null) {
                    if (i9 < 28 || this.f14153k == -1) {
                        this.f14154l = typefaceM15350j;
                    } else {
                        this.f14154l = e.m15545a(Typeface.create(typefaceM15350j, 0), this.f14153k, (this.f14152j & 2) != 0);
                    }
                }
                this.f14156n = this.f14154l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f14154l == null && (strM15355o = c3393y.m15355o(i10)) != null) {
            if (Build.VERSION.SDK_INT < 28 || this.f14153k == -1) {
                this.f14154l = Typeface.create(strM15355o, this.f14152j);
            } else {
                this.f14154l = e.m15545a(Typeface.create(strM15355o, 0), this.f14153k, (this.f14152j & 2) != 0);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m15507b(Drawable drawable, C3392X c3392x) {
        if (drawable == null || c3392x == null) {
            return;
        }
        C3413j.m15440h(drawable, c3392x, this.f14143a.getDrawableState());
    }

    /* JADX INFO: renamed from: d */
    private void m15508d(boolean z8) {
        Typeface typeface = this.f14154l;
        if (typeface != null) {
            if (this.f14153k == -1) {
                this.f14143a.setTypeface(typeface, this.f14152j);
            } else {
                this.f14143a.setTypeface(typeface);
            }
        } else if (z8) {
            this.f14143a.setTypeface(null);
        }
        String str = this.f14155m;
        if (str == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        d.m15544h(this.f14143a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static void m15509e(TextView textView, Typeface typeface, int i8) {
        int i9 = Build.VERSION.SDK_INT;
        String str = null;
        if (i9 >= 26) {
            String strM15541e = d.m15541e(textView);
            if (!TextUtils.isEmpty(strM15541e)) {
                d.m15544h(textView, null);
            }
            str = strM15541e;
        }
        textView.setTypeface(typeface, i8);
        if (i9 < 26 || TextUtils.isEmpty(str)) {
            return;
        }
        d.m15544h(textView, str);
    }

    /* JADX INFO: renamed from: g */
    private static C3392X m15510g(Context context, C3413j c3413j, int i8) {
        ColorStateList colorStateListM15443f = c3413j.m15443f(context, i8);
        if (colorStateListM15443f == null) {
            return null;
        }
        C3392X c3392x = new C3392X();
        c3392x.f13989d = true;
        c3392x.f13986a = colorStateListM15443f;
        return c3392x;
    }

    /* JADX INFO: renamed from: q */
    private AbstractC0446k.c m15511q(int i8, int i9) {
        return new a(i8, i9, new WeakReference(this.f14143a));
    }

    /* JADX INFO: renamed from: A */
    void m15512A(ColorStateList colorStateList) {
        if (this.f14150h == null) {
            this.f14150h = new C3392X();
        }
        C3392X c3392x = this.f14150h;
        c3392x.f13986a = colorStateList;
        c3392x.f13989d = colorStateList != null;
        m15503D();
    }

    /* JADX INFO: renamed from: B */
    void m15513B(PorterDuff.Mode mode) {
        if (this.f14150h == null) {
            this.f14150h = new C3392X();
        }
        C3392X c3392x = this.f14150h;
        c3392x.f13987b = mode;
        c3392x.f13988c = mode != null;
        m15503D();
    }

    /* JADX INFO: renamed from: E */
    void m15514E(int i8, float f9) {
        if (AbstractC3412i0.f14098a || m15524o()) {
            return;
        }
        m15504F(i8, f9);
    }

    /* JADX INFO: renamed from: c */
    void m15515c() {
        if (this.f14144b != null || this.f14145c != null || this.f14146d != null || this.f14147e != null) {
            Drawable[] compoundDrawables = this.f14143a.getCompoundDrawables();
            m15507b(compoundDrawables[0], this.f14144b);
            m15507b(compoundDrawables[1], this.f14145c);
            m15507b(compoundDrawables[2], this.f14146d);
            m15507b(compoundDrawables[3], this.f14147e);
        }
        if (this.f14148f == null && this.f14149g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f14143a.getCompoundDrawablesRelative();
        m15507b(compoundDrawablesRelative[0], this.f14148f);
        m15507b(compoundDrawablesRelative[2], this.f14149g);
    }

    /* JADX INFO: renamed from: f */
    void m15516f() {
        this.f14151i.m15104a();
    }

    /* JADX INFO: renamed from: h */
    int m15517h() {
        return this.f14151i.m15106f();
    }

    /* JADX INFO: renamed from: i */
    int m15518i() {
        return this.f14151i.m15107g();
    }

    /* JADX INFO: renamed from: j */
    int m15519j() {
        return this.f14151i.m15108h();
    }

    /* JADX INFO: renamed from: k */
    int[] m15520k() {
        return this.f14151i.m15109i();
    }

    /* JADX INFO: renamed from: l */
    int m15521l() {
        return this.f14151i.m15110j();
    }

    /* JADX INFO: renamed from: m */
    ColorStateList m15522m() {
        C3392X c3392x = this.f14150h;
        if (c3392x != null) {
            return c3392x.f13986a;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    PorterDuff.Mode m15523n() {
        C3392X c3392x = this.f14150h;
        if (c3392x != null) {
            return c3392x.f13987b;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    boolean m15524o() {
        return this.f14151i.m15112n();
    }

    /* JADX INFO: renamed from: p */
    void m15525p(AttributeSet attributeSet, int i8) {
        boolean zM15341a;
        boolean z8;
        String strM15355o;
        int iM8446a;
        float fM15346f;
        Context context = this.f14143a.getContext();
        C3413j c3413jM15437b = C3413j.m15437b();
        C3393Y c3393yM15340u = C3393Y.m15340u(context, attributeSet, AbstractC6160i.f27558O, i8, 0);
        TextView textView = this.f14143a;
        AbstractC1883a0.m8987b0(textView, textView.getContext(), AbstractC6160i.f27558O, attributeSet, c3393yM15340u.m15357q(), i8, 0);
        int iM15354n = c3393yM15340u.m15354n(AbstractC6160i.f27562P, -1);
        if (c3393yM15340u.m15358r(AbstractC6160i.f27574S)) {
            this.f14144b = m15510g(context, c3413jM15437b, c3393yM15340u.m15354n(AbstractC6160i.f27574S, 0));
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27566Q)) {
            this.f14145c = m15510g(context, c3413jM15437b, c3393yM15340u.m15354n(AbstractC6160i.f27566Q, 0));
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27578T)) {
            this.f14146d = m15510g(context, c3413jM15437b, c3393yM15340u.m15354n(AbstractC6160i.f27578T, 0));
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27570R)) {
            this.f14147e = m15510g(context, c3413jM15437b, c3393yM15340u.m15354n(AbstractC6160i.f27570R, 0));
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27582U)) {
            this.f14148f = m15510g(context, c3413jM15437b, c3393yM15340u.m15354n(AbstractC6160i.f27582U, 0));
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27586V)) {
            this.f14149g = m15510g(context, c3413jM15437b, c3393yM15340u.m15354n(AbstractC6160i.f27586V, 0));
        }
        c3393yM15340u.m15360w();
        boolean z9 = this.f14143a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z10 = true;
        if (iM15354n != -1) {
            C3393Y c3393yM15338s = C3393Y.m15338s(context, iM15354n, AbstractC6160i.f27588V1);
            if (z9 || !c3393yM15338s.m15358r(AbstractC6160i.f27648k2)) {
                zM15341a = false;
                z8 = false;
            } else {
                zM15341a = c3393yM15338s.m15341a(AbstractC6160i.f27648k2, false);
                z8 = true;
            }
            m15505G(context, c3393yM15338s);
            strM15355o = c3393yM15338s.m15358r(AbstractC6160i.f27652l2) ? c3393yM15338s.m15355o(AbstractC6160i.f27652l2) : null;
            c3393yM15338s.m15360w();
        } else {
            zM15341a = false;
            z8 = false;
            strM15355o = null;
        }
        C3393Y c3393yM15340u2 = C3393Y.m15340u(context, attributeSet, AbstractC6160i.f27588V1, i8, 0);
        if (z9 || !c3393yM15340u2.m15358r(AbstractC6160i.f27648k2)) {
            z10 = z8;
        } else {
            zM15341a = c3393yM15340u2.m15341a(AbstractC6160i.f27648k2, false);
        }
        if (c3393yM15340u2.m15358r(AbstractC6160i.f27652l2)) {
            strM15355o = c3393yM15340u2.m15355o(AbstractC6160i.f27652l2);
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28 && c3393yM15340u2.m15358r(AbstractC6160i.f27592W1) && c3393yM15340u2.m15346f(AbstractC6160i.f27592W1, -1) == 0) {
            this.f14143a.setTextSize(0, 0.0f);
        }
        m15505G(context, c3393yM15340u2);
        c3393yM15340u2.m15360w();
        if (!z9 && z10) {
            m15531w(zM15341a);
        }
        m15508d(false);
        if (strM15355o != null) {
            if (i9 >= 24) {
                c.m15536b(this.f14143a, c.m15535a(strM15355o));
            } else {
                this.f14143a.setTextLocale(Locale.forLanguageTag(strM15355o.split(",")[0]));
            }
        }
        this.f14151i.m15113o(attributeSet, i8);
        if (AbstractC3412i0.f14098a && this.f14151i.m15110j() != 0) {
            int[] iArrM15109i = this.f14151i.m15109i();
            if (iArrM15109i.length > 0) {
                if (d.m15540d(this.f14143a) != -1.0f) {
                    d.m15542f(this.f14143a, this.f14151i.m15107g(), this.f14151i.m15106f(), this.f14151i.m15108h(), 0);
                } else {
                    d.m15543g(this.f14143a, iArrM15109i, 0);
                }
            }
        }
        C3393Y c3393yM15339t = C3393Y.m15339t(context, attributeSet, AbstractC6160i.f27590W);
        int iM15354n2 = c3393yM15339t.m15354n(AbstractC6160i.f27622e0, -1);
        Drawable drawableM15441c = iM15354n2 != -1 ? c3413jM15437b.m15441c(context, iM15354n2) : null;
        int iM15354n3 = c3393yM15339t.m15354n(AbstractC6160i.f27642j0, -1);
        Drawable drawableM15441c2 = iM15354n3 != -1 ? c3413jM15437b.m15441c(context, iM15354n3) : null;
        int iM15354n4 = c3393yM15339t.m15354n(AbstractC6160i.f27626f0, -1);
        Drawable drawableM15441c3 = iM15354n4 != -1 ? c3413jM15437b.m15441c(context, iM15354n4) : null;
        int iM15354n5 = c3393yM15339t.m15354n(AbstractC6160i.f27614c0, -1);
        Drawable drawableM15441c4 = iM15354n5 != -1 ? c3413jM15437b.m15441c(context, iM15354n5) : null;
        int iM15354n6 = c3393yM15339t.m15354n(AbstractC6160i.f27630g0, -1);
        Drawable drawableM15441c5 = iM15354n6 != -1 ? c3413jM15437b.m15441c(context, iM15354n6) : null;
        int iM15354n7 = c3393yM15339t.m15354n(AbstractC6160i.f27618d0, -1);
        m15502C(drawableM15441c, drawableM15441c2, drawableM15441c3, drawableM15441c4, drawableM15441c5, iM15354n7 != -1 ? c3413jM15437b.m15441c(context, iM15354n7) : null);
        if (c3393yM15339t.m15358r(AbstractC6160i.f27634h0)) {
            AbstractC3486g.m15984f(this.f14143a, c3393yM15339t.m15343c(AbstractC6160i.f27634h0));
        }
        if (c3393yM15339t.m15358r(AbstractC6160i.f27638i0)) {
            AbstractC3486g.m15985g(this.f14143a, AbstractC3366J.m15136e(c3393yM15339t.m15351k(AbstractC6160i.f27638i0, -1), null));
        }
        int iM15346f = c3393yM15339t.m15346f(AbstractC6160i.f27650l0, -1);
        int iM15346f2 = c3393yM15339t.m15346f(AbstractC6160i.f27654m0, -1);
        if (c3393yM15339t.m15358r(AbstractC6160i.f27658n0)) {
            TypedValue typedValueM15359v = c3393yM15339t.m15359v(AbstractC6160i.f27658n0);
            if (typedValueM15359v == null || typedValueM15359v.type != 5) {
                fM15346f = c3393yM15339t.m15346f(AbstractC6160i.f27658n0, -1);
                iM8446a = -1;
            } else {
                iM8446a = AbstractC1772j.m8446a(typedValueM15359v.data);
                fM15346f = TypedValue.complexToFloat(typedValueM15359v.data);
            }
        } else {
            iM8446a = -1;
            fM15346f = -1.0f;
        }
        c3393yM15339t.m15360w();
        if (iM15346f != -1) {
            AbstractC3486g.m15986h(this.f14143a, iM15346f);
        }
        if (iM15346f2 != -1) {
            AbstractC3486g.m15987i(this.f14143a, iM15346f2);
        }
        if (fM15346f != -1.0f) {
            if (iM8446a == -1) {
                AbstractC3486g.m15988j(this.f14143a, (int) fM15346f);
            } else {
                AbstractC3486g.m15989k(this.f14143a, iM8446a, fM15346f);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    void m15526r(WeakReference weakReference, Typeface typeface) {
        if (this.f14156n) {
            this.f14154l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f14152j));
                } else {
                    m15509e(textView, typeface, this.f14152j);
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    void m15527s(boolean z8, int i8, int i9, int i10, int i11) {
        if (AbstractC3412i0.f14098a) {
            return;
        }
        m15516f();
    }

    /* JADX INFO: renamed from: t */
    void m15528t() {
        m15515c();
    }

    /* JADX INFO: renamed from: u */
    void m15529u(Context context, int i8) {
        C3393Y c3393yM15338s = C3393Y.m15338s(context, i8, AbstractC6160i.f27588V1);
        if (c3393yM15338s.m15358r(AbstractC6160i.f27648k2)) {
            m15531w(c3393yM15338s.m15341a(AbstractC6160i.f27648k2, false));
        }
        if (c3393yM15338s.m15358r(AbstractC6160i.f27592W1) && c3393yM15338s.m15346f(AbstractC6160i.f27592W1, -1) == 0) {
            this.f14143a.setTextSize(0, 0.0f);
        }
        boolean zM15505G = m15505G(context, c3393yM15338s);
        c3393yM15338s.m15360w();
        m15508d(zM15505G);
    }

    /* JADX INFO: renamed from: v */
    void m15530v(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        AbstractC2308c.m10774f(editorInfo, textView.getText());
    }

    /* JADX INFO: renamed from: w */
    void m15531w(boolean z8) {
        this.f14143a.setAllCaps(z8);
    }

    /* JADX INFO: renamed from: x */
    void m15532x(int i8, int i9, int i10, int i11) {
        this.f14151i.m15114p(i8, i9, i10, i11);
    }

    /* JADX INFO: renamed from: y */
    void m15533y(int[] iArr, int i8) {
        this.f14151i.m15115q(iArr, i8);
    }

    /* JADX INFO: renamed from: z */
    void m15534z(int i8) {
        this.f14151i.m15116r(i8);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC0446k.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f14157a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f14158b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ WeakReference f14159c;

        a(int i8, int i9, WeakReference weakReference) {
            this.f14157a = i8;
            this.f14158b = i9;
            this.f14159c = weakReference;
        }

        @Override // p045F.AbstractC0446k.c
        /* JADX INFO: renamed from: g */
        public void mo1428g(Typeface typeface) {
            int i8;
            if (Build.VERSION.SDK_INT >= 28 && (i8 = this.f14157a) != -1) {
                typeface = e.m15545a(typeface, i8, (this.f14158b & 2) != 0);
            }
            C3427x.this.m15526r(this.f14159c, typeface);
        }

        @Override // p045F.AbstractC0446k.c
        /* JADX INFO: renamed from: f */
        public void mo1427f(int i8) {
        }
    }
}
