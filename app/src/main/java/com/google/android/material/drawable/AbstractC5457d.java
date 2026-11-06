package com.google.android.material.drawable;

import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: renamed from: com.google.android.material.drawable.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5457d {

    /* JADX INFO: renamed from: com.google.android.material.drawable.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static void m27008a(Outline outline, Path path) {
            outline.setConvexPath(path);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.drawable.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {
        /* JADX INFO: renamed from: a */
        static void m27009a(Outline outline, Path path) {
            outline.setPath(path);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ColorStateList m27005a(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !AbstractC5454a.m27002a(drawable)) {
            return null;
        }
        return AbstractC5455b.m27003a(drawable).getColorStateList();
    }

    /* JADX INFO: renamed from: b */
    public static void m27006b(Outline outline, Path path) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            b.m27009a(outline, path);
            return;
        }
        if (i8 >= 29) {
            try {
                a.m27008a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            a.m27008a(outline, path);
        }
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuffColorFilter m27007c(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }
}
