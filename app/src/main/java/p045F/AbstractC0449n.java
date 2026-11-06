package p045F;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: F.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0449n {
    /* JADX INFO: renamed from: a */
    public static int m2079a(Context context, int i8, int i9) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i8, typedValue, true);
        return typedValue.resourceId != 0 ? i8 : i9;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2080b(TypedArray typedArray, int i8, int i9, boolean z8) {
        return typedArray.getBoolean(i8, typedArray.getBoolean(i9, z8));
    }

    /* JADX INFO: renamed from: c */
    public static Drawable m2081c(TypedArray typedArray, int i8, int i9) {
        Drawable drawable = typedArray.getDrawable(i8);
        return drawable == null ? typedArray.getDrawable(i9) : drawable;
    }

    /* JADX INFO: renamed from: d */
    public static int m2082d(TypedArray typedArray, int i8, int i9, int i10) {
        return typedArray.getInt(i8, typedArray.getInt(i9, i10));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2083e(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i8, boolean z8) {
        return !m2096r(xmlPullParser, str) ? z8 : typedArray.getBoolean(i8, z8);
    }

    /* JADX INFO: renamed from: f */
    public static int m2084f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i8, int i9) {
        return !m2096r(xmlPullParser, str) ? i9 : typedArray.getColor(i8, i9);
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m2085g(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i8) {
        if (!m2096r(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i8, typedValue);
        int i9 = typedValue.type;
        if (i9 != 2) {
            return (i9 < 28 || i9 > 31) ? AbstractC0438c.m2014d(typedArray.getResources(), typedArray.getResourceId(i8, 0), theme) : m2086h(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i8 + ": " + typedValue);
    }

    /* JADX INFO: renamed from: h */
    private static ColorStateList m2086h(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* JADX INFO: renamed from: i */
    public static C0439d m2087i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i8, int i9) {
        if (m2096r(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i8, typedValue);
            int i10 = typedValue.type;
            if (i10 >= 28 && i10 <= 31) {
                return C0439d.m2020b(typedValue.data);
            }
            C0439d c0439dM2023g = C0439d.m2023g(typedArray.getResources(), typedArray.getResourceId(i8, 0), theme);
            if (c0439dM2023g != null) {
                return c0439dM2023g;
            }
        }
        return C0439d.m2020b(i9);
    }

    /* JADX INFO: renamed from: j */
    public static float m2088j(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i8, float f9) {
        return !m2096r(xmlPullParser, str) ? f9 : typedArray.getFloat(i8, f9);
    }

    /* JADX INFO: renamed from: k */
    public static int m2089k(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i8, int i9) {
        return !m2096r(xmlPullParser, str) ? i9 : typedArray.getInt(i8, i9);
    }

    /* JADX INFO: renamed from: l */
    public static int m2090l(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i8, int i9) {
        return !m2096r(xmlPullParser, str) ? i9 : typedArray.getResourceId(i8, i9);
    }

    /* JADX INFO: renamed from: m */
    public static String m2091m(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i8) {
        if (m2096r(xmlPullParser, str)) {
            return typedArray.getString(i8);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static int m2092n(TypedArray typedArray, int i8, int i9, int i10) {
        return typedArray.getResourceId(i8, typedArray.getResourceId(i9, i10));
    }

    /* JADX INFO: renamed from: o */
    public static String m2093o(TypedArray typedArray, int i8, int i9) {
        String string = typedArray.getString(i8);
        return string == null ? typedArray.getString(i9) : string;
    }

    /* JADX INFO: renamed from: p */
    public static CharSequence m2094p(TypedArray typedArray, int i8, int i9) {
        CharSequence text = typedArray.getText(i8);
        return text == null ? typedArray.getText(i9) : text;
    }

    /* JADX INFO: renamed from: q */
    public static CharSequence[] m2095q(TypedArray typedArray, int i8, int i9) {
        CharSequence[] textArray = typedArray.getTextArray(i8);
        return textArray == null ? typedArray.getTextArray(i9) : textArray;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m2096r(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX INFO: renamed from: s */
    public static TypedArray m2097s(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX INFO: renamed from: t */
    public static TypedValue m2098t(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i8) {
        if (m2096r(xmlPullParser, str)) {
            return typedArray.peekValue(i8);
        }
        return null;
    }
}
