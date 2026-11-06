package p294f6;

import p141P5.C1986m;
import p141P5.EnumC1974a;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6084A extends AbstractC6110y {

    /* JADX INFO: renamed from: j */
    private static final int[] f27212j = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: k */
    static final int[][] f27213k = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* JADX INFO: renamed from: i */
    private final int[] f27214i = new int[4];

    /* JADX INFO: renamed from: s */
    public static String m30630s(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb = new StringBuilder(12);
        sb.append(str.charAt(0));
        char c9 = cArr[5];
        switch (c9) {
            case '0':
            case '1':
            case '2':
                sb.append(cArr, 0, 2);
                sb.append(c9);
                sb.append("0000");
                sb.append(cArr, 2, 3);
                break;
            case '3':
                sb.append(cArr, 0, 3);
                sb.append("00000");
                sb.append(cArr, 3, 2);
                break;
            case '4':
                sb.append(cArr, 0, 4);
                sb.append("00000");
                sb.append(cArr[4]);
                break;
            default:
                sb.append(cArr, 0, 5);
                sb.append("0000");
                sb.append(c9);
                break;
        }
        if (str.length() >= 8) {
            sb.append(str.charAt(7));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: t */
    private static void m30631t(StringBuilder sb, int i8) throws C1986m {
        for (int i9 = 0; i9 <= 1; i9++) {
            for (int i10 = 0; i10 < 10; i10++) {
                if (i8 == f27213k[i9][i10]) {
                    sb.insert(0, (char) (i9 + 48));
                    sb.append((char) (i10 + 48));
                    return;
                }
            }
        }
        throw C1986m.m9436a();
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: h */
    protected boolean mo30632h(String str) {
        return super.mo30632h(m30630s(str));
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: k */
    protected int[] mo30633k(C2697a c2697a, int i8) {
        return AbstractC6110y.m30710n(c2697a, i8, true, f27212j);
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: l */
    protected int mo30634l(C2697a c2697a, int[] iArr, StringBuilder sb) throws C1986m {
        int[] iArr2 = this.f27214i;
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
        m30631t(sb, i9);
        return i8;
    }

    @Override // p294f6.AbstractC6110y
    /* JADX INFO: renamed from: q */
    EnumC1974a mo30635q() {
        return EnumC1974a.UPC_E;
    }
}
