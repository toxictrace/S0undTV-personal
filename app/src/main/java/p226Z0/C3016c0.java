package p226Z0;

import java.util.List;
import java.util.Locale;
import p010B0.C0118I;
import p019C0.AbstractC0235h;
import p095K4.AbstractC1451w;
import p463y0.C7849G;

/* JADX INFO: renamed from: Z0.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3016c0 {

    /* JADX INFO: renamed from: a */
    public final List f12598a;

    /* JADX INFO: renamed from: b */
    public final int f12599b;

    /* JADX INFO: renamed from: c */
    public final String f12600c;

    /* JADX INFO: renamed from: d */
    public final int f12601d;

    private C3016c0(List list, int i8, String str, int i9) {
        this.f12598a = list;
        this.f12599b = i8;
        this.f12600c = str;
        this.f12601d = i9;
    }

    /* JADX INFO: renamed from: a */
    public static C3016c0 m13908a(C0118I c0118i) throws C7849G {
        int iM159T;
        int iM159T2;
        int i8;
        int i9;
        int i10;
        try {
            if (c0118i.m142C() != 0) {
                throw C7849G.m36770a("Unsupported VVC version", null);
            }
            int iM159T3 = c0118i.m159T();
            int i11 = 1;
            int i12 = ((iM159T3 >> 1) & 3) + 1;
            String str = "L";
            if ((iM159T3 & 1) != 0) {
                c0118i.m180j0(1);
                int iM159T4 = (c0118i.m159T() >> 4) & 7;
                iM159T = (c0118i.m159T() >> 5) & 7;
                int iM159T5 = c0118i.m159T() & 63;
                int iM159T6 = c0118i.m159T();
                i8 = (iM159T6 >> 1) & 127;
                str = (iM159T6 & 1) != 0 ? "H" : "L";
                iM159T2 = c0118i.m159T();
                c0118i.m180j0(iM159T5);
                if (iM159T4 > 1) {
                    int iM159T7 = c0118i.m159T();
                    for (int i13 = 0; i13 < iM159T4 - 1; i13++) {
                        if (((iM159T7 >> (7 - i13)) & 1) != 0) {
                            c0118i.m180j0(1);
                        }
                    }
                }
                c0118i.m180j0(c0118i.m159T() * 4);
                c0118i.m180j0(6);
            } else {
                iM159T = 0;
                iM159T2 = 0;
                i8 = 0;
            }
            int iM159T8 = c0118i.m159T();
            int iM177h = c0118i.m177h();
            int i14 = 0;
            int i15 = 0;
            while (true) {
                i9 = 12;
                i10 = 13;
                if (i14 >= iM159T8) {
                    break;
                }
                int i16 = i11;
                int iM159T9 = c0118i.m159T() & 31;
                int iM168b0 = (iM159T9 == 13 || iM159T9 == 12) ? i16 : c0118i.m168b0();
                for (int i17 = 0; i17 < iM168b0; i17++) {
                    int iM168b1 = c0118i.m168b0();
                    i15 += iM168b1 + 4;
                    c0118i.m180j0(iM168b1);
                }
                i14++;
                i11 = i16;
            }
            int i18 = i11;
            c0118i.m179i0(iM177h);
            byte[] bArr = new byte[i15];
            int i19 = 0;
            int i20 = 0;
            while (i19 < iM159T8) {
                int iM159T10 = c0118i.m159T() & 31;
                int iM168b2 = (iM159T10 == i10 || iM159T10 == i9) ? i18 : c0118i.m168b0();
                for (int i21 = 0; i21 < iM168b2; i21++) {
                    int iM168b3 = c0118i.m168b0();
                    System.arraycopy(AbstractC0235h.f760a, 0, bArr, i20, 4);
                    int i22 = i20 + 4;
                    c0118i.m189x(bArr, i22, iM168b3);
                    i20 = i22 + iM168b3;
                }
                i19++;
                i9 = 12;
                i10 = 13;
            }
            Locale locale = Locale.US;
            Integer numValueOf = Integer.valueOf(i8);
            Integer numValueOf2 = Integer.valueOf(iM159T2);
            Object[] objArr = new Object[3];
            objArr[0] = numValueOf;
            objArr[i18] = str;
            objArr[2] = numValueOf2;
            return new C3016c0(AbstractC1451w.m6716C(bArr), i12, String.format(locale, "vvc1.%d.%s%d", objArr), iM159T + 8);
        } catch (ArrayIndexOutOfBoundsException e9) {
            throw C7849G.m36770a("Error parsing VVC configuration", e9);
        }
    }
}
