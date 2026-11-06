package p404r4;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p345l0.C6564a;
import p345l0.C6565b;
import p345l0.C6566c;

/* JADX INFO: renamed from: r4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7133a {

    /* JADX INFO: renamed from: a */
    public static final TimeInterpolator f31091a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final TimeInterpolator f31092b = new C6565b();

    /* JADX INFO: renamed from: c */
    public static final TimeInterpolator f31093c = new C6564a();

    /* JADX INFO: renamed from: d */
    public static final TimeInterpolator f31094d = new C6566c();

    /* JADX INFO: renamed from: e */
    public static final TimeInterpolator f31095e = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public static float m33629a(float f9, float f10, float f11) {
        return f9 + (f11 * (f10 - f9));
    }

    /* JADX INFO: renamed from: b */
    public static float m33630b(float f9, float f10, float f11, float f12, float f13) {
        if (f13 <= f11) {
            return f9;
        }
        return f13 >= f12 ? f10 : m33629a(f9, f10, (f13 - f11) / (f12 - f11));
    }

    /* JADX INFO: renamed from: c */
    public static int m33631c(int i8, int i9, float f9) {
        return i8 + Math.round(f9 * (i9 - i8));
    }
}
