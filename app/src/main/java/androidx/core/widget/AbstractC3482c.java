package androidx.core.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: androidx.core.widget.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3482c {

    /* JADX INFO: renamed from: androidx.core.widget.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: renamed from: a */
        public static EdgeEffect m15969a(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        /* JADX INFO: renamed from: b */
        public static float m15970b(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return 0.0f;
            }
        }

        /* JADX INFO: renamed from: c */
        public static float m15971c(EdgeEffect edgeEffect, float f9, float f10) {
            try {
                return edgeEffect.onPullDistance(f9, f10);
            } catch (Throwable unused) {
                edgeEffect.onPull(f9, f10);
                return 0.0f;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static EdgeEffect m15965a(Context context, AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? a.m15969a(context, attributeSet) : new EdgeEffect(context);
    }

    /* JADX INFO: renamed from: b */
    public static float m15966b(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return a.m15970b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public static void m15967c(EdgeEffect edgeEffect, float f9, float f10) {
        edgeEffect.onPull(f9, f10);
    }

    /* JADX INFO: renamed from: d */
    public static float m15968d(EdgeEffect edgeEffect, float f9, float f10) {
        if (Build.VERSION.SDK_INT >= 31) {
            return a.m15971c(edgeEffect, f9, f10);
        }
        m15967c(edgeEffect, f9, f10);
        return f9;
    }
}
