package p049F3;

import android.graphics.Matrix;
import android.graphics.Path;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0486e {

    /* JADX INFO: renamed from: a */
    private final C0488g f2086a;

    /* JADX INFO: renamed from: b */
    private final Matrix f2087b;

    /* JADX INFO: renamed from: c */
    private final Matrix f2088c;

    /* JADX INFO: renamed from: d */
    private final Matrix f2089d;

    /* JADX INFO: renamed from: e */
    private final float[] f2090e;

    /* JADX INFO: renamed from: f */
    private final Matrix f2091f;

    /* JADX INFO: renamed from: g */
    private final Matrix f2092g;

    public C0486e(C0488g c0488g) {
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        this.f2086a = c0488g;
        this.f2087b = new Matrix();
        this.f2088c = new Matrix();
        this.f2089d = new Matrix();
        this.f2090e = new float[2];
        this.f2091f = new Matrix();
        this.f2092g = new Matrix();
    }

    /* JADX INFO: renamed from: a */
    public final C0483b m2363a(float f9, float f10) {
        float[] fArr = this.f2090e;
        fArr[0] = f9;
        fArr[1] = f10;
        m2368f(fArr);
        float[] fArr2 = this.f2090e;
        return new C0483b(fArr2[0], fArr2[1]);
    }

    /* JADX INFO: renamed from: b */
    public final C0483b m2364b(float f9, float f10) {
        C0483b c0483b = new C0483b(0.0d, 0.0d);
        m2365c(f9, f10, c0483b);
        return c0483b;
    }

    /* JADX INFO: renamed from: c */
    public final void m2365c(float f9, float f10, C0483b c0483b) {
        AbstractC6232n.m31003e(c0483b, "outputPoint");
        float[] fArr = this.f2090e;
        fArr[0] = f9;
        fArr[1] = f10;
        m2367e(fArr);
        float[] fArr2 = this.f2090e;
        c0483b.f2070p = fArr2[0];
        c0483b.f2071q = fArr2[1];
    }

    /* JADX INFO: renamed from: d */
    public final void m2366d(Path path) {
        AbstractC6232n.m31003e(path, "path");
        path.transform(this.f2087b);
        path.transform(this.f2086a.m2435s());
        path.transform(this.f2088c);
    }

    /* JADX INFO: renamed from: e */
    public final void m2367e(float[] fArr) {
        AbstractC6232n.m31003e(fArr, "pixels");
        Matrix matrix = this.f2089d;
        matrix.reset();
        this.f2088c.invert(matrix);
        matrix.mapPoints(fArr);
        this.f2086a.m2435s().invert(matrix);
        matrix.mapPoints(fArr);
        this.f2087b.invert(matrix);
        matrix.mapPoints(fArr);
    }

    /* JADX INFO: renamed from: f */
    public final void m2368f(float[] fArr) {
        AbstractC6232n.m31003e(fArr, "pts");
        this.f2087b.mapPoints(fArr);
        this.f2086a.m2435s().mapPoints(fArr);
        this.f2088c.mapPoints(fArr);
    }

    /* JADX INFO: renamed from: g */
    public final void m2369g(float[] fArr, int i8) {
        AbstractC6232n.m31003e(fArr, "pts");
        int i9 = i8 / 2;
        this.f2087b.mapPoints(fArr, 0, fArr, 0, i9);
        this.f2086a.m2435s().mapPoints(fArr, 0, fArr, 0, i9);
        this.f2088c.mapPoints(fArr, 0, fArr, 0, i9);
    }

    /* JADX INFO: renamed from: h */
    public void m2370h(boolean z8) {
        this.f2088c.reset();
        if (!z8) {
            this.f2088c.postTranslate(this.f2086a.m2441y(), this.f2086a.m2422f() - this.f2086a.m2440x());
        } else {
            this.f2088c.setTranslate(this.f2086a.m2441y(), -this.f2086a.m2395A());
            this.f2088c.postScale(1.0f, -1.0f);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m2371i(float f9, float f10, float f11, float f12) {
        float fM2431o = this.f2086a.m2431o() / f10;
        float fM2426j = this.f2086a.m2426j() / f11;
        if (Float.isInfinite(fM2431o) || Float.isNaN(fM2431o)) {
            fM2431o = 0.0f;
        }
        if (Float.isInfinite(fM2426j) || Float.isNaN(fM2426j)) {
            fM2426j = 0.0f;
        }
        this.f2087b.reset();
        this.f2087b.postTranslate(-f9, -f12);
        this.f2087b.postScale(fM2431o, -fM2426j);
    }
}
