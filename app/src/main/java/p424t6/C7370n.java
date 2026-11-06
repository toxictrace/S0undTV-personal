package p424t6;

import android.graphics.Rect;
import android.util.Log;
import p415s6.C7266q;

/* JADX INFO: renamed from: t6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7370n extends AbstractC7373q {

    /* JADX INFO: renamed from: b */
    private static final String f31902b = "n";

    @Override // p424t6.AbstractC7373q
    /* JADX INFO: renamed from: c */
    protected float mo34695c(C7266q c7266q, C7266q c7266q2) {
        if (c7266q.f31439n <= 0 || c7266q.f31440o <= 0) {
            return 0.0f;
        }
        C7266q c7266qM34083j = c7266q.m34083j(c7266q2);
        float fPow = (c7266qM34083j.f31439n * 1.0f) / c7266q.f31439n;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f9 = ((c7266q2.f31439n * 1.0f) / c7266qM34083j.f31439n) * ((c7266q2.f31440o * 1.0f) / c7266qM34083j.f31440o);
        return fPow * (((1.0f / f9) / f9) / f9);
    }

    @Override // p424t6.AbstractC7373q
    /* JADX INFO: renamed from: d */
    public Rect mo34696d(C7266q c7266q, C7266q c7266q2) {
        C7266q c7266qM34083j = c7266q.m34083j(c7266q2);
        Log.i(f31902b, "Preview: " + c7266q + "; Scaled: " + c7266qM34083j + "; Want: " + c7266q2);
        int i8 = (c7266qM34083j.f31439n - c7266q2.f31439n) / 2;
        int i9 = (c7266qM34083j.f31440o - c7266q2.f31440o) / 2;
        return new Rect(-i8, -i9, c7266qM34083j.f31439n - i8, c7266qM34083j.f31440o - i9);
    }
}
