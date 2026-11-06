package p204W5;

import p141P5.C1986m;

/* JADX INFO: renamed from: W5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2702f extends AbstractC2708l {
    @Override // p204W5.AbstractC2708l
    /* JADX INFO: renamed from: c */
    public C2698b mo12740c(C2698b c2698b, int i8, int i9, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24) {
        return mo12741d(c2698b, i8, i9, C2711o.m12781b(f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24));
    }

    @Override // p204W5.AbstractC2708l
    /* JADX INFO: renamed from: d */
    public C2698b mo12741d(C2698b c2698b, int i8, int i9, C2711o c2711o) throws C1986m {
        if (i8 <= 0 || i9 <= 0) {
            throw C1986m.m9436a();
        }
        C2698b c2698b2 = new C2698b(i8, i9);
        int i10 = i8 * 2;
        float[] fArr = new float[i10];
        for (int i11 = 0; i11 < i9; i11++) {
            float f9 = i11 + 0.5f;
            for (int i12 = 0; i12 < i10; i12 += 2) {
                fArr[i12] = (i12 / 2) + 0.5f;
                fArr[i12 + 1] = f9;
            }
            c2711o.m12786f(fArr);
            AbstractC2708l.m12764a(c2698b, fArr);
            for (int i13 = 0; i13 < i10; i13 += 2) {
                try {
                    if (c2698b.m12700g((int) fArr[i13], (int) fArr[i13 + 1])) {
                        c2698b2.m12710u(i13 / 2, i11);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw C1986m.m9436a();
                }
            }
        }
        return c2698b2;
    }
}
