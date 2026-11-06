package p458x4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import p027D.AbstractC0274b;
import p032D4.AbstractC0341b;
import p054G.AbstractC0577c;

/* JADX INFO: renamed from: x4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7778a {
    /* JADX INFO: renamed from: a */
    public static int m36081a(int i8, int i9) {
        return AbstractC0577c.m2717p(i8, (Color.alpha(i8) * i9) / 255);
    }

    /* JADX INFO: renamed from: b */
    public static int m36082b(Context context, int i8, int i9) {
        Integer numM36086f = m36086f(context, i8);
        return numM36086f != null ? numM36086f.intValue() : i9;
    }

    /* JADX INFO: renamed from: c */
    public static int m36083c(Context context, int i8, String str) {
        return m36092l(context, AbstractC0341b.m1397l(context, i8, str));
    }

    /* JADX INFO: renamed from: d */
    public static int m36084d(View view, int i8) {
        return m36092l(view.getContext(), AbstractC0341b.m1398m(view, i8));
    }

    /* JADX INFO: renamed from: e */
    public static int m36085e(View view, int i8, int i9) {
        return m36082b(view.getContext(), i8, i9);
    }

    /* JADX INFO: renamed from: f */
    public static Integer m36086f(Context context, int i8) {
        TypedValue typedValueM1386a = AbstractC0341b.m1386a(context, i8);
        if (typedValueM1386a != null) {
            return Integer.valueOf(m36092l(context, typedValueM1386a));
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m36087g(Context context, int i8) {
        TypedValue typedValueM1386a = AbstractC0341b.m1386a(context, i8);
        if (typedValueM1386a == null) {
            return null;
        }
        int i9 = typedValueM1386a.resourceId;
        if (i9 != 0) {
            return AbstractC0274b.m1181d(context, i9);
        }
        int i10 = typedValueM1386a.data;
        if (i10 != 0) {
            return ColorStateList.valueOf(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m36088h(int i8) {
        return i8 != 0 && AbstractC0577c.m2707f(i8) > 0.5d;
    }

    /* JADX INFO: renamed from: i */
    public static int m36089i(int i8, int i9) {
        return AbstractC0577c.m2712k(i9, i8);
    }

    /* JADX INFO: renamed from: j */
    public static int m36090j(int i8, int i9, float f9) {
        return m36089i(i8, AbstractC0577c.m2717p(i9, Math.round(Color.alpha(i9) * f9)));
    }

    /* JADX INFO: renamed from: k */
    public static int m36091k(View view, int i8, int i9, float f9) {
        return m36090j(m36084d(view, i8), m36084d(view, i9), f9);
    }

    /* JADX INFO: renamed from: l */
    private static int m36092l(Context context, TypedValue typedValue) {
        int i8 = typedValue.resourceId;
        return i8 != 0 ? AbstractC0274b.m1180c(context, i8) : typedValue.data;
    }
}
