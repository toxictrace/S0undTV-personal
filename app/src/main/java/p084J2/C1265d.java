package p084J2;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;

/* JADX INFO: renamed from: J2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1265d {

    /* JADX INFO: renamed from: a */
    private float f5053a;

    /* JADX INFO: renamed from: b */
    private float f5054b;

    /* JADX INFO: renamed from: c */
    private float f5055c;

    /* JADX INFO: renamed from: d */
    private int f5056d;

    /* JADX INFO: renamed from: e */
    private float[] f5057e = null;

    public C1265d(float f9, float f10, float f11, int i8) {
        this.f5053a = f9;
        this.f5054b = f10;
        this.f5055c = f11;
        this.f5056d = i8;
    }

    /* JADX INFO: renamed from: a */
    public void m5440a(C1285x.b bVar) {
        if (Color.alpha(this.f5056d) > 0) {
            bVar.f5114d = this;
        } else {
            bVar.f5114d = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5441b(Paint paint) {
        if (Color.alpha(this.f5056d) > 0) {
            paint.setShadowLayer(Math.max(this.f5053a, Float.MIN_VALUE), this.f5054b, this.f5055c, this.f5056d);
        } else {
            paint.clearShadowLayer();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m5442c(int i8, C1285x.b bVar) {
        C1265d c1265d = new C1265d(this);
        bVar.f5114d = c1265d;
        c1265d.m5448i(i8);
    }

    /* JADX INFO: renamed from: d */
    public void m5443d(int i8, Paint paint) {
        int iM5545l = AbstractC1287z.m5545l(Color.alpha(this.f5056d), AbstractC1273l.m5493c(i8, 0, 255));
        if (iM5545l <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f5053a, Float.MIN_VALUE), this.f5054b, this.f5055c, Color.argb(iM5545l, Color.red(this.f5056d), Color.green(this.f5056d), Color.blue(this.f5056d)));
        }
    }

    /* JADX INFO: renamed from: e */
    public int m5444e() {
        return this.f5056d;
    }

    /* JADX INFO: renamed from: f */
    public float m5445f() {
        return this.f5054b;
    }

    /* JADX INFO: renamed from: g */
    public float m5446g() {
        return this.f5055c;
    }

    /* JADX INFO: renamed from: h */
    public float m5447h() {
        return this.f5053a;
    }

    /* JADX INFO: renamed from: i */
    public void m5448i(int i8) {
        this.f5056d = Color.argb(Math.round((Color.alpha(this.f5056d) * AbstractC1273l.m5493c(i8, 0, 255)) / 255.0f), Color.red(this.f5056d), Color.green(this.f5056d), Color.blue(this.f5056d));
    }

    /* JADX INFO: renamed from: j */
    public boolean m5449j(C1265d c1265d) {
        return this.f5053a == c1265d.f5053a && this.f5054b == c1265d.f5054b && this.f5055c == c1265d.f5055c && this.f5056d == c1265d.f5056d;
    }

    /* JADX INFO: renamed from: k */
    public void m5450k(Matrix matrix) {
        if (this.f5057e == null) {
            this.f5057e = new float[2];
        }
        float[] fArr = this.f5057e;
        fArr[0] = this.f5054b;
        fArr[1] = this.f5055c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f5057e;
        this.f5054b = fArr2[0];
        this.f5055c = fArr2[1];
        this.f5053a = matrix.mapRadius(this.f5053a);
    }

    public C1265d(C1265d c1265d) {
        this.f5053a = 0.0f;
        this.f5054b = 0.0f;
        this.f5055c = 0.0f;
        this.f5056d = 0;
        this.f5053a = c1265d.f5053a;
        this.f5054b = c1265d.f5054b;
        this.f5055c = c1265d.f5055c;
        this.f5056d = c1265d.f5056d;
    }
}
