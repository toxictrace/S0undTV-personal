package p363n0;

import android.animation.TimeInterpolator;

/* JADX INFO: renamed from: n0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6687b implements TimeInterpolator {

    /* JADX INFO: renamed from: a */
    int f29382a;

    /* JADX INFO: renamed from: b */
    int f29383b;

    /* JADX INFO: renamed from: c */
    final float f29384c;

    public C6687b(int i8, int i9) {
        this.f29382a = i8;
        this.f29383b = i9;
        this.f29384c = 1.0f / m32194a(1.0f, i8, i9);
    }

    /* JADX INFO: renamed from: a */
    static float m32194a(float f9, int i8, int i9) {
        return ((float) (-Math.pow(i8, -f9))) + 1.0f + (i9 * f9);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f9) {
        return m32194a(f9, this.f29382a, this.f29383b) * this.f29384c;
    }
}
