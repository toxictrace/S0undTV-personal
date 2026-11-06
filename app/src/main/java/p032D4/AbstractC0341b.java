package p032D4;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;

/* JADX INFO: renamed from: D4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0341b {
    /* JADX INFO: renamed from: a */
    public static TypedValue m1386a(Context context, int i8) {
        return m1387b(context.getTheme(), i8);
    }

    /* JADX INFO: renamed from: b */
    public static TypedValue m1387b(Resources.Theme theme, int i8) {
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(i8, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1388c(Context context, int i8, boolean z8) {
        return m1389d(context.getTheme(), i8, z8);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m1389d(Resources.Theme theme, int i8, boolean z8) {
        TypedValue typedValueM1387b = m1387b(theme, i8);
        if (typedValueM1387b == null || typedValueM1387b.type != 18) {
            return z8;
        }
        return typedValueM1387b.data != 0;
    }

    /* JADX INFO: renamed from: e */
    public static float m1390e(Resources.Theme theme, int i8, float f9) {
        TypedValue typedValueM1387b = m1387b(theme, i8);
        return (typedValueM1387b == null || typedValueM1387b.type != 5) ? f9 : typedValueM1387b.getDimension(theme.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: f */
    public static int m1391f(Context context, int i8, int i9) {
        float fM1390e = m1390e(context.getTheme(), i8, Float.NaN);
        return Float.isNaN(fM1390e) ? (int) context.getResources().getDimension(i9) : (int) fM1390e;
    }

    /* JADX INFO: renamed from: g */
    public static int m1392g(Context context, int i8, int i9) {
        return m1393h(context.getTheme(), i8, i9);
    }

    /* JADX INFO: renamed from: h */
    public static int m1393h(Resources.Theme theme, int i8, int i9) {
        TypedValue typedValueM1387b = m1387b(theme, i8);
        return (typedValueM1387b == null || typedValueM1387b.type != 16) ? i9 : typedValueM1387b.data;
    }

    /* JADX INFO: renamed from: i */
    public static int m1394i(Context context) {
        return m1391f(context, AbstractC6951a.f30090u, AbstractC6953c.f30125X);
    }

    /* JADX INFO: renamed from: j */
    public static int m1395j(Context context, int i8, String str) {
        return m1397l(context, i8, str).data;
    }

    /* JADX INFO: renamed from: k */
    public static int m1396k(View view, int i8) {
        return m1398m(view, i8).data;
    }

    /* JADX INFO: renamed from: l */
    public static TypedValue m1397l(Context context, int i8, String str) {
        TypedValue typedValueM1386a = m1386a(context, i8);
        if (typedValueM1386a != null) {
            return typedValueM1386a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i8)));
    }

    /* JADX INFO: renamed from: m */
    public static TypedValue m1398m(View view, int i8) {
        return m1397l(view.getContext(), i8, view.getClass().getCanonicalName());
    }
}
