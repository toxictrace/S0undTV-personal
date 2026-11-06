package p424t6;

import android.graphics.Rect;
import p415s6.C7266q;

/* JADX INFO: renamed from: t6.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7371o extends AbstractC7373q {
    /* JADX INFO: renamed from: e */
    private static float m34702e(float f9) {
        return f9 < 1.0f ? 1.0f / f9 : f9;
    }

    @Override // p424t6.AbstractC7373q
    /* JADX INFO: renamed from: c */
    protected float mo34695c(C7266q c7266q, C7266q c7266q2) {
        int i8 = c7266q.f31439n;
        if (i8 <= 0 || c7266q.f31440o <= 0) {
            return 0.0f;
        }
        float fM34702e = (1.0f / m34702e((i8 * 1.0f) / c7266q2.f31439n)) / m34702e((c7266q.f31440o * 1.0f) / c7266q2.f31440o);
        float fM34702e2 = m34702e(((c7266q.f31439n * 1.0f) / c7266q.f31440o) / ((c7266q2.f31439n * 1.0f) / c7266q2.f31440o));
        return fM34702e * (((1.0f / fM34702e2) / fM34702e2) / fM34702e2);
    }

    @Override // p424t6.AbstractC7373q
    /* JADX INFO: renamed from: d */
    public Rect mo34696d(C7266q c7266q, C7266q c7266q2) {
        return new Rect(0, 0, c7266q2.f31439n, c7266q2.f31440o);
    }
}
