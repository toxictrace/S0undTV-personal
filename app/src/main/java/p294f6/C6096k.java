package p294f6;

import p141P5.EnumC1974a;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6096k extends AbstractC6110y {

    /* JADX INFO: renamed from: i */
    private final int[] f27256i = new int[4];

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: l */
    protected int mo30634l(C2697a c2697a, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.f27256i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM12687o = c2697a.m12687o();
        int i8 = iArr[1];
        for (int i9 = 0; i9 < 4 && i8 < iM12687o; i9++) {
            sb.append((char) (AbstractC6110y.m30709j(c2697a, iArr2, i8, AbstractC6110y.f27285g) + 48));
            for (int i10 : iArr2) {
                i8 += i10;
            }
        }
        int i11 = AbstractC6110y.m30710n(c2697a, i8, true, AbstractC6110y.f27283e)[1];
        for (int i12 = 0; i12 < 4 && i11 < iM12687o; i12++) {
            sb.append((char) (AbstractC6110y.m30709j(c2697a, iArr2, i11, AbstractC6110y.f27285g) + 48));
            for (int i13 : iArr2) {
                i11 += i13;
            }
        }
        return i11;
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: q */
    EnumC1974a mo30635q() {
        return EnumC1974a.EAN_8;
    }
}
