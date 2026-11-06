package p294f6;

import java.util.EnumMap;
import java.util.Map;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1991r;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6107v {

    /* JADX INFO: renamed from: a */
    private final int[] f27274a = new int[4];

    /* JADX INFO: renamed from: b */
    private final StringBuilder f27275b = new StringBuilder();

    C6107v() {
    }

    /* JADX INFO: renamed from: a */
    private int m30698a(C2697a c2697a, int[] iArr, StringBuilder sb) throws C1986m {
        int[] iArr2 = this.f27274a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM12687o = c2697a.m12687o();
        int iM12686l = iArr[1];
        int i8 = 0;
        for (int i9 = 0; i9 < 2 && iM12686l < iM12687o; i9++) {
            int iM30709j = AbstractC6110y.m30709j(c2697a, iArr2, iM12686l, AbstractC6110y.f27286h);
            sb.append((char) ((iM30709j % 10) + 48));
            for (int i10 : iArr2) {
                iM12686l += i10;
            }
            if (iM30709j >= 10) {
                i8 |= 1 << (1 - i9);
            }
            if (i9 != 1) {
                iM12686l = c2697a.m12686l(c2697a.m12685j(iM12686l));
            }
        }
        if (sb.length() != 2) {
            throw C1986m.m9436a();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i8) {
            return iM12686l;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: c */
    private static Map m30699c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC1991r.class);
        enumMap.put(EnumC1991r.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    /* JADX INFO: renamed from: b */
    C1990q m30700b(int i8, C2697a c2697a, int[] iArr) throws C1986m {
        StringBuilder sb = this.f27275b;
        sb.setLength(0);
        int iM30698a = m30698a(c2697a, iArr, sb);
        String string = sb.toString();
        Map mapM30699c = m30699c(string);
        float f9 = i8;
        C1990q c1990q = new C1990q(string, null, new C1992s[]{new C1992s((iArr[0] + iArr[1]) / 2.0f, f9), new C1992s(iM30698a, f9)}, EnumC1974a.UPC_EAN_EXTENSION);
        if (mapM30699c != null) {
            c1990q.m9444g(mapM30699c);
        }
        return c1990q;
    }
}
