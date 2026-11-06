package p217Y0;

import android.opengl.Matrix;
import p010B0.AbstractC0165p;
import p010B0.C0127S;

/* JADX INFO: renamed from: Y0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2933c {

    /* JADX INFO: renamed from: a */
    private final float[] f12286a = new float[16];

    /* JADX INFO: renamed from: b */
    private final float[] f12287b = new float[16];

    /* JADX INFO: renamed from: c */
    private final C0127S f12288c = new C0127S();

    /* JADX INFO: renamed from: d */
    private boolean f12289d;

    /* JADX INFO: renamed from: a */
    public static void m13624a(float[] fArr, float[] fArr2) {
        AbstractC0165p.m568p(fArr);
        float f9 = fArr2[10];
        float f10 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f9 * f9) + (f10 * f10));
        float f11 = fArr2[10];
        fArr[0] = f11 / fSqrt;
        float f12 = fArr2[8];
        fArr[2] = f12 / fSqrt;
        fArr[8] = (-f12) / fSqrt;
        fArr[10] = f11 / fSqrt;
    }

    /* JADX INFO: renamed from: b */
    private static void m13625b(float[] fArr, float[] fArr2) {
        float f9 = fArr2[0];
        float f10 = -fArr2[1];
        float f11 = -fArr2[2];
        float length = Matrix.length(f9, f10, f11);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f9 / length, f10 / length, f11 / length);
        } else {
            AbstractC0165p.m568p(fArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m13626c(float[] fArr, long j8) {
        float[] fArr2 = (float[]) this.f12288c.m280j(j8);
        if (fArr2 == null) {
            return false;
        }
        m13625b(this.f12287b, fArr2);
        if (!this.f12289d) {
            m13624a(this.f12286a, this.f12287b);
            this.f12289d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f12286a, 0, this.f12287b, 0);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m13627d() {
        this.f12288c.m277c();
        this.f12289d = false;
    }

    /* JADX INFO: renamed from: e */
    public void m13628e(long j8, float[] fArr) {
        this.f12288c.m276a(j8, fArr);
    }
}
