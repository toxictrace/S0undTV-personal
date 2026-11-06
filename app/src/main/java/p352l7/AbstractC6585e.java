package p352l7;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: l7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC6585e {
    /* JADX INFO: renamed from: a */
    public static final void m32087a(boolean z8, Number number) {
        AbstractC6232n.m31003e(number, "step");
        if (z8) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }
}
