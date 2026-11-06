package p363n0;

import android.animation.TimeInterpolator;

/* JADX INFO: renamed from: n0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6686a implements TimeInterpolator {

    /* JADX INFO: renamed from: a */
    int f29379a;

    /* JADX INFO: renamed from: b */
    int f29380b;

    /* JADX INFO: renamed from: c */
    final float f29381c;

    public C6686a(int i8, int i9) {
        this.f29379a = i8;
        this.f29380b = i9;
        this.f29381c = 1.0f / m32193a(1.0f, i8, i9);
    }

    /* JADX INFO: renamed from: a */
    static float m32193a(float f9, int i8, int i9) {
        return ((float) (-Math.pow(i8, -f9))) + 1.0f + (i9 * f9);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f9) {
        return 1.0f - (m32193a(1.0f - f9, this.f29379a, this.f29380b) * this.f29381c);
    }
}
