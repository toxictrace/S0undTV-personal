package p345l0;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: l0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractInterpolatorC6567d implements Interpolator {

    /* JADX INFO: renamed from: a */
    private final float[] f28858a;

    /* JADX INFO: renamed from: b */
    private final float f28859b;

    protected AbstractInterpolatorC6567d(float[] fArr) {
        this.f28858a = fArr;
        this.f28859b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f9) {
        if (f9 >= 1.0f) {
            return 1.0f;
        }
        if (f9 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f28858a;
        int iMin = Math.min((int) ((fArr.length - 1) * f9), fArr.length - 2);
        float f10 = this.f28859b;
        float f11 = (f9 - (iMin * f10)) / f10;
        float[] fArr2 = this.f28858a;
        float f12 = fArr2[iMin];
        return f12 + (f11 * (fArr2[iMin + 1] - f12));
    }
}
