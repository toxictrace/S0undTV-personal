package p294f6;

import java.util.EnumMap;
import java.util.Map;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1991r;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6108w {

    /* JADX INFO: renamed from: c */
    private static final int[] f27276c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: a */
    private final int[] f27277a = new int[4];

    /* JADX INFO: renamed from: b */
    private final StringBuilder f27278b = new StringBuilder();

    C6108w() {
    }

    /* JADX INFO: renamed from: a */
    private int m30701a(C2697a c2697a, int[] iArr, StringBuilder sb) throws C1986m {
        int[] iArr2 = this.f27277a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM12687o = c2697a.m12687o();
        int iM12686l = iArr[1];
        int i8 = 0;
        for (int i9 = 0; i9 < 5 && iM12686l < iM12687o; i9++) {
            int iM30709j = AbstractC6110y.m30709j(c2697a, iArr2, iM12686l, AbstractC6110y.f27286h);
            sb.append((char) ((iM30709j % 10) + 48));
            for (int i10 : iArr2) {
                iM12686l += i10;
            }
            if (iM30709j >= 10) {
                i8 |= 1 << (4 - i9);
            }
            if (i9 != 4) {
                iM12686l = c2697a.m12686l(c2697a.m12685j(iM12686l));
            }
        }
        if (sb.length() != 5) {
            throw C1986m.m9436a();
        }
        if (m30703d(sb.toString()) == m30702c(i8)) {
            return iM12686l;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: c */
    private static int m30702c(int i8) throws C1986m {
        for (int i9 = 0; i9 < 10; i9++) {
            if (i8 == f27276c[i9]) {
                return i9;
            }
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: d */
    private static int m30703d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i8 = length - 2; i8 >= 0; i8 -= 2) {
            iCharAt += charSequence.charAt(i8) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i9 = length - 1; i9 >= 0; i9 -= 2) {
            iCharAt2 += charSequence.charAt(i9) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    /* JADX INFO: renamed from: e */
    private static String m30704e(String str) {
        String str2;
        byte b9 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                switch (str.hashCode()) {
                    case 54118329:
                        if (!str.equals("90000")) {
                            b9 = -1;
                        }
                        break;
                    case 54395376:
                        b9 = !str.equals("99990") ? (byte) -1 : (byte) 1;
                        break;
                    case 54395377:
                        b9 = !str.equals("99991") ? (byte) -1 : (byte) 2;
                        break;
                    default:
                        b9 = -1;
                        break;
                }
                switch (b9) {
                    case 0:
                        return null;
                    case 1:
                        return "Used";
                    case 2:
                        return "0.00";
                }
            }
        } else {
            str2 = "$";
        }
        int i8 = Integer.parseInt(str.substring(1));
        String strValueOf = String.valueOf(i8 / 100);
        int i9 = i8 % 100;
        return str2 + strValueOf + '.' + (i9 < 10 ? "0" + i9 : String.valueOf(i9));
    }

    /* JADX INFO: renamed from: f */
    private static Map m30705f(String str) {
        String strM30704e;
        if (str.length() != 5 || (strM30704e = m30704e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC1991r.class);
        enumMap.put(EnumC1991r.SUGGESTED_PRICE, strM30704e);
        return enumMap;
    }

    /* JADX INFO: renamed from: b */
    C1990q m30706b(int i8, C2697a c2697a, int[] iArr) throws C1986m {
        StringBuilder sb = this.f27278b;
        sb.setLength(0);
        int iM30701a = m30701a(c2697a, iArr, sb);
        String string = sb.toString();
        Map mapM30705f = m30705f(string);
        float f9 = i8;
        C1990q c1990q = new C1990q(string, null, new C1992s[]{new C1992s((iArr[0] + iArr[1]) / 2.0f, f9), new C1992s(iM30701a, f9)}, EnumC1974a.UPC_EAN_EXTENSION);
        if (mapM30705f != null) {
            c1990q.m9444g(mapM30705f);
        }
        return c1990q;
    }
}
