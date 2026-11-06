package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.cardview.widget.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3435e extends Drawable {

    /* JADX INFO: renamed from: a */
    private static final double f14199a = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    static float m15585a(float f9, float f10, boolean z8) {
        return z8 ? (float) (((double) f9) + ((1.0d - f14199a) * ((double) f10))) : f9;
    }

    /* JADX INFO: renamed from: b */
    static float m15586b(float f9, float f10, boolean z8) {
        return z8 ? (float) (((double) (f9 * 1.5f)) + ((1.0d - f14199a) * ((double) f10))) : f9 * 1.5f;
    }
}
