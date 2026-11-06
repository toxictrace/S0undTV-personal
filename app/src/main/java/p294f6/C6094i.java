package p294f6;

import p141P5.C1986m;
import p141P5.EnumC1974a;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6094i extends AbstractC6110y {

    /* JADX INFO: renamed from: j */
    static final int[] f27254j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* JADX INFO: renamed from: i */
    private final int[] f27255i = new int[4];

    /* JADX INFO: renamed from: s */
    private static void m30677s(StringBuilder sb, int i8) throws C1986m {
        for (int i9 = 0; i9 < 10; i9++) {
            if (i8 == f27254j[i9]) {
                sb.insert(0, (char) (i9 + 48));
                return;
            }
        }
        throw C1986m.m9436a();
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: l */
    protected int mo30634l(C2697a c2697a, int[] iArr, StringBuilder sb) throws C1986m {
        int[] iArr2 = this.f27255i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM12687o = c2697a.m12687o();
        int i8 = iArr[1];
        int i9 = 0;
        for (int i10 = 0; i10 < 6 && i8 < iM12687o; i10++) {
            int iM30709j = AbstractC6110y.m30709j(c2697a, iArr2, i8, AbstractC6110y.f27286h);
            sb.append((char) ((iM30709j % 10) + 48));
            for (int i11 : iArr2) {
                i8 += i11;
            }
            if (iM30709j >= 10) {
                i9 |= 1 << (5 - i10);
            }
        }
        m30677s(sb, i9);
        int i12 = AbstractC6110y.m30710n(c2697a, i8, true, AbstractC6110y.f27283e)[1];
        for (int i13 = 0; i13 < 6 && i12 < iM12687o; i13++) {
            sb.append((char) (AbstractC6110y.m30709j(c2697a, iArr2, i12, AbstractC6110y.f27285g) + 48));
            for (int i14 : iArr2) {
                i12 += i14;
            }
        }
        return i12;
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: q */
    EnumC1974a mo30635q() {
        return EnumC1974a.EAN_13;
    }
}
