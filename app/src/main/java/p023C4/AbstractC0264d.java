package p023C4;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import p032D4.AbstractC0341b;
import p054G.AbstractC0580f;
import p278e0.C5964l;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: C4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0264d {
    /* JADX INFO: renamed from: a */
    private static float m1111a(String[] strArr, int i8) {
        float f9 = Float.parseFloat(strArr[i8]);
        if (f9 >= 0.0f && f9 <= 1.0f) {
            return f9;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f9);
    }

    /* JADX INFO: renamed from: b */
    private static String m1112b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* JADX INFO: renamed from: c */
    private static TimeInterpolator m1113c(String str) {
        if (!m1115e(str, "cubic-bezier")) {
            if (m1115e(str, "path")) {
                return new PathInterpolator(AbstractC0580f.m2732e(m1112b(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] strArrSplit = m1112b(str, "cubic-bezier").split(",");
        if (strArrSplit.length == 4) {
            return new PathInterpolator(m1111a(strArrSplit, 0), m1111a(strArrSplit, 1), m1111a(strArrSplit, 2), m1111a(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m1114d(String str) {
        return m1115e(str, "cubic-bezier") || m1115e(str, "path");
    }

    /* JADX INFO: renamed from: e */
    private static boolean m1115e(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("(");
        return str.startsWith(sb.toString()) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: f */
    public static int m1116f(Context context, int i8, int i9) {
        return AbstractC0341b.m1392g(context, i8, i9);
    }

    /* JADX INFO: renamed from: g */
    public static TimeInterpolator m1117g(Context context, int i8, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i8, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return m1114d(strValueOf) ? m1113c(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }

    /* JADX INFO: renamed from: h */
    public static C5964l m1118h(Context context, int i8, int i9) {
        TypedValue typedValueM1386a = AbstractC0341b.m1386a(context, i8);
        TypedArray typedArrayObtainStyledAttributes = typedValueM1386a == null ? context.obtainStyledAttributes(null, AbstractC6960j.f30394T2, 0, i9) : context.obtainStyledAttributes(typedValueM1386a.resourceId, AbstractC6960j.f30394T2);
        C5964l c5964l = new C5964l();
        try {
            float f9 = typedArrayObtainStyledAttributes.getFloat(AbstractC6960j.f30406V2, Float.MIN_VALUE);
            if (f9 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f10 = typedArrayObtainStyledAttributes.getFloat(AbstractC6960j.f30400U2, Float.MIN_VALUE);
            if (f10 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            c5964l.m29966h(f9);
            c5964l.m29964f(f10);
            typedArrayObtainStyledAttributes.recycle();
            return c5964l;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
