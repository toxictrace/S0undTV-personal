package p032D4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.C3393Y;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: D4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0342c {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m1399a(Context context, TypedArray typedArray, int i8) {
        int resourceId;
        ColorStateList colorStateListM31209a;
        return (!typedArray.hasValue(i8) || (resourceId = typedArray.getResourceId(i8, 0)) == 0 || (colorStateListM31209a = AbstractC6285a.m31209a(context, resourceId)) == null) ? typedArray.getColorStateList(i8) : colorStateListM31209a;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m1400b(Context context, C3393Y c3393y, int i8) {
        int iM15354n;
        ColorStateList colorStateListM31209a;
        return (!c3393y.m15358r(i8) || (iM15354n = c3393y.m15354n(i8, 0)) == 0 || (colorStateListM31209a = AbstractC6285a.m31209a(context, iM15354n)) == null) ? c3393y.m15343c(i8) : colorStateListM31209a;
    }

    /* JADX INFO: renamed from: c */
    public static Drawable m1401c(Context context, TypedArray typedArray, int i8) {
        int resourceId;
        Drawable drawableM31210b;
        return (!typedArray.hasValue(i8) || (resourceId = typedArray.getResourceId(i8, 0)) == 0 || (drawableM31210b = AbstractC6285a.m31210b(context, resourceId)) == null) ? typedArray.getDrawable(i8) : drawableM31210b;
    }

    /* JADX INFO: renamed from: d */
    public static int m1402d(TypedArray typedArray, int i8, int i9) {
        return typedArray.hasValue(i8) ? i8 : i9;
    }

    /* JADX INFO: renamed from: e */
    public static C0344e m1403e(Context context, TypedArray typedArray, int i8) {
        int resourceId;
        if (!typedArray.hasValue(i8) || (resourceId = typedArray.getResourceId(i8, 0)) == 0) {
            return null;
        }
        return new C0344e(context, resourceId);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m1404f(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m1405g(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
