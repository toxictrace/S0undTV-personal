package p041E4;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;

/* JADX INFO: renamed from: E4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0408a {

    /* JADX INFO: renamed from: a */
    private static final int[] f1706a = {R.attr.state_pressed};

    /* JADX INFO: renamed from: b */
    private static final int[] f1707b = {R.attr.state_focused};

    /* JADX INFO: renamed from: c */
    private static final int[] f1708c = {R.attr.state_selected, R.attr.state_pressed};

    /* JADX INFO: renamed from: d */
    private static final int[] f1709d = {R.attr.state_selected};

    /* JADX INFO: renamed from: e */
    private static final int[] f1710e = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: f */
    static final String f1711f = AbstractC0408a.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m1883a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f1710e, 0)) != 0) {
            Log.w(f1711f, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1884b(int[] iArr) {
        boolean z8 = false;
        boolean z9 = false;
        for (int i8 : iArr) {
            if (i8 == 16842910) {
                z8 = true;
            } else if (i8 == 16842908 || i8 == 16842919 || i8 == 16843623) {
                z9 = true;
            }
        }
        return z8 && z9;
    }
}
