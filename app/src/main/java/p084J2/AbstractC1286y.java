package p084J2;

import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: renamed from: J2.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1286y {
    /* JADX INFO: renamed from: a */
    public static void m5530a(Matrix matrix, float f9, float f10, float f11, float f12, float f13) {
        if (f11 != 0.0f) {
            matrix.preRotate(f11);
        }
        if (f10 != 0.0f) {
            m5533d(matrix, f13);
        }
        if (f9 != 0.0f) {
            m5532c(matrix, f12);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5531b(Matrix matrix, PointF pointF, PointF pointF2, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        matrix.reset();
        if (pointF2 != null) {
            float f16 = pointF2.x;
            if (f16 != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f16, pointF2.y);
            }
        }
        if (f13 != 0.0f) {
            matrix.preRotate(f13);
        }
        if (f12 != 0.0f) {
            m5533d(matrix, f15);
        }
        if (f11 != 0.0f) {
            m5532c(matrix, f14);
        }
        if (f9 != 1.0f || f10 != 1.0f) {
            matrix.preScale(f9, f10);
        }
        if (pointF != null) {
            float f17 = pointF.x;
            if (f17 == 0.0f && pointF.y == 0.0f) {
                return;
            }
            matrix.preTranslate(-f17, -pointF.y);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m5532c(Matrix matrix, float f9) {
        matrix.preScale(1.0f, f9);
    }

    /* JADX INFO: renamed from: d */
    private static void m5533d(Matrix matrix, float f9) {
        matrix.preScale(f9, 1.0f);
    }
}
