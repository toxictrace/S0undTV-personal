package p294f6;

import java.util.Arrays;
import java.util.Map;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1978e;
import p141P5.EnumC1991r;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6086a extends AbstractC6103r {

    /* JADX INFO: renamed from: d */
    static final char[] f27215d = "0123456789-$:/.+ABCD".toCharArray();

    /* JADX INFO: renamed from: e */
    static final int[] f27216e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* JADX INFO: renamed from: f */
    private static final char[] f27217f = {'A', 'B', 'C', 'D'};

    /* JADX INFO: renamed from: a */
    private final StringBuilder f27218a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    private int[] f27219b = new int[80];

    /* JADX INFO: renamed from: c */
    private int f27220c = 0;

    /* JADX INFO: renamed from: h */
    static boolean m30638h(char[] cArr, char c9) {
        if (cArr != null) {
            for (char c10 : cArr) {
                if (c10 == c9) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private void m30639i(int i8) {
        int[] iArr = this.f27219b;
        int i9 = this.f27220c;
        iArr[i9] = i8;
        int i10 = i9 + 1;
        this.f27220c = i10;
        if (i10 >= iArr.length) {
            int[] iArr2 = new int[i10 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.f27219b = iArr2;
        }
    }

    /* JADX INFO: renamed from: j */
    private int m30640j() throws C1986m {
        for (int i8 = 1; i8 < this.f27220c; i8 += 2) {
            int iM30642l = m30642l(i8);
            if (iM30642l != -1 && m30638h(f27217f, f27215d[iM30642l])) {
                int i9 = 0;
                for (int i10 = i8; i10 < i8 + 7; i10++) {
                    i9 += this.f27219b[i10];
                }
                if (i8 == 1 || this.f27219b[i8 - 1] >= i9 / 2) {
                    return i8;
                }
            }
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: k */
    private void m30641k(C2697a c2697a) throws C1986m {
        int i8 = 0;
        this.f27220c = 0;
        int iM12686l = c2697a.m12686l(0);
        int iM12687o = c2697a.m12687o();
        if (iM12686l >= iM12687o) {
            throw C1986m.m9436a();
        }
        boolean z8 = true;
        while (iM12686l < iM12687o) {
            if (c2697a.m12683h(iM12686l) != z8) {
                i8++;
            } else {
                m30639i(i8);
                z8 = !z8;
                i8 = 1;
            }
            iM12686l++;
        }
        m30639i(i8);
    }

    /* JADX INFO: renamed from: l */
    private int m30642l(int i8) {
        int i9 = i8 + 7;
        if (i9 >= this.f27220c) {
            return -1;
        }
        int[] iArr = this.f27219b;
        int i10 = Integer.MAX_VALUE;
        int i11 = 0;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        for (int i14 = i8; i14 < i9; i14 += 2) {
            int i15 = iArr[i14];
            if (i15 < i12) {
                i12 = i15;
            }
            if (i15 > i13) {
                i13 = i15;
            }
        }
        int i16 = (i12 + i13) / 2;
        int i17 = 0;
        for (int i18 = i8 + 1; i18 < i9; i18 += 2) {
            int i19 = iArr[i18];
            if (i19 < i10) {
                i10 = i19;
            }
            if (i19 > i17) {
                i17 = i19;
            }
        }
        int i20 = (i10 + i17) / 2;
        int i21 = 128;
        int i22 = 0;
        for (int i23 = 0; i23 < 7; i23++) {
            i21 >>= 1;
            if (iArr[i8 + i23] > ((i23 & 1) == 0 ? i16 : i20)) {
                i22 |= i21;
            }
        }
        while (true) {
            int[] iArr2 = f27216e;
            if (i11 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i11] == i22) {
                return i11;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m30643m(int i8) throws C1986m {
        int[] iArr = new int[4];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int[] iArr2 = new int[4];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int length = this.f27218a.length() - 1;
        int i9 = i8;
        int i10 = 0;
        while (true) {
            if (i10 > length) {
                break;
            }
            int i11 = f27216e[this.f27218a.charAt(i10)];
            for (int i12 = 6; i12 >= 0; i12--) {
                int i13 = (i12 & 1) + ((i11 & 1) * 2);
                iArr[i13] = iArr[i13] + this.f27219b[i9 + i12];
                iArr2[i13] = iArr2[i13] + 1;
                i11 >>= 1;
            }
            i9 += 8;
            i10++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i14 = 0; i14 < 2; i14++) {
            fArr2[i14] = 0.0f;
            int i15 = i14 + 2;
            float f9 = iArr[i14] / iArr2[i14];
            int i16 = iArr[i15];
            int i17 = iArr2[i15];
            float f10 = (f9 + (i16 / i17)) / 2.0f;
            fArr2[i15] = f10;
            fArr[i14] = f10;
            fArr[i15] = ((i16 * 2.0f) + 1.5f) / i17;
        }
        int i18 = i8;
        for (int i19 = 0; i19 <= length; i19++) {
            int i20 = f27216e[this.f27218a.charAt(i19)];
            for (int i21 = 6; i21 >= 0; i21--) {
                int i22 = (i21 & 1) + ((i20 & 1) * 2);
                float f11 = this.f27219b[i18 + i21];
                if (f11 < fArr2[i22] || f11 > fArr[i22]) {
                    throw C1986m.m9436a();
                }
                i20 >>= 1;
            }
            i18 += 8;
        }
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) throws C1986m {
        int i9;
        Arrays.fill(this.f27219b, 0);
        m30641k(c2697a);
        int iM30640j = m30640j();
        this.f27218a.setLength(0);
        int i10 = iM30640j;
        while (true) {
            int iM30642l = m30642l(i10);
            if (iM30642l == -1) {
                throw C1986m.m9436a();
            }
            this.f27218a.append((char) iM30642l);
            i9 = i10 + 8;
            if ((this.f27218a.length() > 1 && m30638h(f27217f, f27215d[iM30642l])) || i9 >= this.f27220c) {
                break;
            }
            i10 = i9;
        }
        int i11 = i10 + 7;
        int i12 = this.f27219b[i11];
        int i13 = 0;
        for (int i14 = -8; i14 < -1; i14++) {
            i13 += this.f27219b[i9 + i14];
        }
        if (i9 < this.f27220c && i12 < i13 / 2) {
            throw C1986m.m9436a();
        }
        m30643m(iM30640j);
        for (int i15 = 0; i15 < this.f27218a.length(); i15++) {
            StringBuilder sb = this.f27218a;
            sb.setCharAt(i15, f27215d[sb.charAt(i15)]);
        }
        char cCharAt = this.f27218a.charAt(0);
        char[] cArr = f27217f;
        if (!m30638h(cArr, cCharAt)) {
            throw C1986m.m9436a();
        }
        StringBuilder sb2 = this.f27218a;
        if (!m30638h(cArr, sb2.charAt(sb2.length() - 1))) {
            throw C1986m.m9436a();
        }
        if (this.f27218a.length() <= 3) {
            throw C1986m.m9436a();
        }
        if (map == null || !map.containsKey(EnumC1978e.RETURN_CODABAR_START_END)) {
            StringBuilder sb3 = this.f27218a;
            sb3.deleteCharAt(sb3.length() - 1);
            this.f27218a.deleteCharAt(0);
        }
        int i16 = 0;
        for (int i17 = 0; i17 < iM30640j; i17++) {
            i16 += this.f27219b[i17];
        }
        float f9 = i16;
        while (iM30640j < i11) {
            i16 += this.f27219b[iM30640j];
            iM30640j++;
        }
        float f10 = i8;
        C1990q c1990q = new C1990q(this.f27218a.toString(), null, new C1992s[]{new C1992s(f9, f10), new C1992s(i16, f10)}, EnumC1974a.CODABAR);
        c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]F0");
        return c1990q;
    }
}
