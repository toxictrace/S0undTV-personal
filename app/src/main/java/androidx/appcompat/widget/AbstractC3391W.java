package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p054G.AbstractC0577c;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: androidx.appcompat.widget.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3391W {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f13976a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    static final int[] f13977b = {-16842910};

    /* JADX INFO: renamed from: c */
    static final int[] f13978c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    static final int[] f13979d = {R.attr.state_activated};

    /* JADX INFO: renamed from: e */
    static final int[] f13980e = {R.attr.state_pressed};

    /* JADX INFO: renamed from: f */
    static final int[] f13981f = {R.attr.state_checked};

    /* JADX INFO: renamed from: g */
    static final int[] f13982g = {R.attr.state_selected};

    /* JADX INFO: renamed from: h */
    static final int[] f13983h = {-16842919, -16842908};

    /* JADX INFO: renamed from: i */
    static final int[] f13984i = new int[0];

    /* JADX INFO: renamed from: j */
    private static final int[] f13985j = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m15331a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC6160i.f27662o0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(AbstractC6160i.f27666p0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m15332b(Context context, int i8) {
        ColorStateList colorStateListM15335e = m15335e(context, i8);
        if (colorStateListM15335e != null && colorStateListM15335e.isStateful()) {
            return colorStateListM15335e.getColorForState(f13977b, colorStateListM15335e.getDefaultColor());
        }
        TypedValue typedValueM15336f = m15336f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueM15336f, true);
        return m15334d(context, i8, typedValueM15336f.getFloat());
    }

    /* JADX INFO: renamed from: c */
    public static int m15333c(Context context, int i8) {
        int[] iArr = f13985j;
        iArr[0] = i8;
        C3393Y c3393yM15339t = C3393Y.m15339t(context, null, iArr);
        try {
            return c3393yM15339t.m15342b(0, 0);
        } finally {
            c3393yM15339t.m15360w();
        }
    }

    /* JADX INFO: renamed from: d */
    static int m15334d(Context context, int i8, float f9) {
        int iM15333c = m15333c(context, i8);
        return AbstractC0577c.m2717p(iM15333c, Math.round(Color.alpha(iM15333c) * f9));
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m15335e(Context context, int i8) {
        int[] iArr = f13985j;
        iArr[0] = i8;
        C3393Y c3393yM15339t = C3393Y.m15339t(context, null, iArr);
        try {
            return c3393yM15339t.m15343c(0);
        } finally {
            c3393yM15339t.m15360w();
        }
    }

    /* JADX INFO: renamed from: f */
    private static TypedValue m15336f() {
        ThreadLocal threadLocal = f13976a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
