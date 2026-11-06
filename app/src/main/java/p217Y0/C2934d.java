package p217Y0;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: renamed from: Y0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2934d implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    private final float[] f12290a = new float[16];

    /* JADX INFO: renamed from: b */
    private final float[] f12291b = new float[16];

    /* JADX INFO: renamed from: c */
    private final float[] f12292c = new float[16];

    /* JADX INFO: renamed from: d */
    private final float[] f12293d = new float[3];

    /* JADX INFO: renamed from: e */
    private final Display f12294e;

    /* JADX INFO: renamed from: f */
    private final a[] f12295f;

    /* JADX INFO: renamed from: g */
    private boolean f12296g;

    /* JADX INFO: renamed from: Y0.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo13634a(float[] fArr, float f9);
    }

    public C2934d(Display display, a... aVarArr) {
        this.f12294e = display;
        this.f12295f = aVarArr;
    }

    /* JADX INFO: renamed from: a */
    private float m13629a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.f12291b);
        SensorManager.getOrientation(this.f12291b, this.f12293d);
        return this.f12293d[2];
    }

    /* JADX INFO: renamed from: b */
    private void m13630b(float[] fArr, float f9) {
        for (a aVar : this.f12295f) {
            aVar.mo13634a(fArr, f9);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m13631c(float[] fArr) {
        if (!this.f12296g) {
            C2933c.m13624a(this.f12292c, fArr);
            this.f12296g = true;
        }
        float[] fArr2 = this.f12291b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.f12291b, 0, this.f12292c, 0);
    }

    /* JADX INFO: renamed from: d */
    private void m13632d(float[] fArr, int i8) {
        if (i8 != 0) {
            int i9 = 129;
            int i10 = 1;
            if (i8 == 1) {
                i10 = 129;
                i9 = 2;
            } else if (i8 == 2) {
                i10 = 130;
            } else {
                if (i8 != 3) {
                    throw new IllegalStateException();
                }
                i9 = 130;
            }
            float[] fArr2 = this.f12291b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.f12291b, i9, i10, fArr);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m13633e(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.f12290a, sensorEvent.values);
        m13632d(this.f12290a, this.f12294e.getRotation());
        float fM13629a = m13629a(this.f12290a);
        m13633e(this.f12290a);
        m13631c(this.f12290a);
        m13630b(this.f12290a, fM13629a);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i8) {
    }
}
