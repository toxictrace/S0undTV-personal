package p294f6;

import java.util.Collection;
import java.util.Collections;
import p141P5.EnumC1974a;

/* JADX INFO: renamed from: f6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6093h extends AbstractC6104s {
    /* JADX INFO: renamed from: i */
    private static int m30674i(boolean[] zArr, int i8, int i9) {
        for (int i10 = 0; i10 < 9; i10++) {
            boolean z8 = true;
            int i11 = i8 + i10;
            if (((1 << (8 - i10)) & i9) == 0) {
                z8 = false;
            }
            zArr[i11] = z8;
        }
        return 9;
    }

    /* JADX INFO: renamed from: j */
    private static int m30675j(String str, int i8) {
        int iIndexOf = 0;
        int i9 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i9;
            i9++;
            if (i9 > i8) {
                i9 = 1;
            }
        }
        return iIndexOf % 47;
    }

    /* JADX INFO: renamed from: k */
    static String m30676k(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length * 2);
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (cCharAt == 0) {
                sb.append("bU");
            } else if (cCharAt <= 26) {
                sb.append('a');
                sb.append((char) (cCharAt + '@'));
            } else if (cCharAt <= 31) {
                sb.append('b');
                sb.append((char) (cCharAt + '&'));
            } else if (cCharAt == ' ' || cCharAt == '$' || cCharAt == '%' || cCharAt == '+') {
                sb.append(cCharAt);
            } else if (cCharAt <= ',') {
                sb.append('c');
                sb.append((char) (cCharAt + ' '));
            } else if (cCharAt <= '9') {
                sb.append(cCharAt);
            } else if (cCharAt == ':') {
                sb.append("cZ");
            } else if (cCharAt <= '?') {
                sb.append('b');
                sb.append((char) (cCharAt + 11));
            } else if (cCharAt == '@') {
                sb.append("bV");
            } else if (cCharAt <= 'Z') {
                sb.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb.append('b');
                sb.append((char) (cCharAt - 16));
            } else if (cCharAt == '`') {
                sb.append("bW");
            } else if (cCharAt <= 'z') {
                sb.append('d');
                sb.append((char) (cCharAt - ' '));
            } else {
                if (cCharAt > 127) {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt + "'");
                }
                sb.append('b');
                sb.append((char) (cCharAt - '+'));
            }
        }
        return sb.toString();
    }

    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: d */
    public boolean[] mo30636d(String str) {
        String strM30676k = m30676k(str);
        int length = strM30676k.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long after converting to extended encoding, but got " + length);
        }
        boolean[] zArr = new boolean[((strM30676k.length() + 4) * 9) + 1];
        int iM30674i = m30674i(zArr, 0, C6092g.f27251e);
        for (int i8 = 0; i8 < length; i8++) {
            iM30674i += m30674i(zArr, iM30674i, C6092g.f27250d["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(strM30676k.charAt(i8))]);
        }
        int iM30675j = m30675j(strM30676k, 20);
        int[] iArr = C6092g.f27250d;
        int iM30674i2 = iM30674i + m30674i(zArr, iM30674i, iArr[iM30675j]);
        int iM30674i3 = iM30674i2 + m30674i(zArr, iM30674i2, iArr[m30675j(strM30676k + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iM30675j), 15)]);
        zArr[iM30674i3 + m30674i(zArr, iM30674i3, C6092g.f27251e)] = true;
        return zArr;
    }

    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: g */
    protected Collection mo30637g() {
        return Collections.singleton(EnumC1974a.CODE_93);
    }
}
