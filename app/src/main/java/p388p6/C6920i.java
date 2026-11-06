package p388p6;

import p141P5.C1992s;

/* JADX INFO: renamed from: p6.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6920i {

    /* JADX INFO: renamed from: a */
    private final boolean f29941a;

    C6920i(boolean z8) {
        this.f29941a = z8;
    }

    /* JADX INFO: renamed from: a */
    public void m32844a(C1992s[] c1992sArr) {
        if (!this.f29941a || c1992sArr == null || c1992sArr.length < 3) {
            return;
        }
        C1992s c1992s = c1992sArr[0];
        c1992sArr[0] = c1992sArr[2];
        c1992sArr[2] = c1992s;
    }
}
