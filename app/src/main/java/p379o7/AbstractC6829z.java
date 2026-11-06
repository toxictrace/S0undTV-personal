package p379o7;

import java.util.Comparator;
import p169S6.AbstractC2358d;
import p305g7.AbstractC6232n;
import p305g7.C6217E;
import p352l7.AbstractC6584d;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6829z extends AbstractC6828y {
    /* JADX INFO: renamed from: A */
    public static boolean m32620A(String str, String str2, boolean z8) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "suffix");
        return !z8 ? str.endsWith(str2) : m32624E(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ boolean m32621B(String str, String str2, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m32620A(str, str2, z8);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m32622C(String str, String str2, boolean z8) {
        if (str == null) {
            return str2 == null;
        }
        return !z8 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: D */
    public static Comparator m32623D(C6217E c6217e) {
        AbstractC6232n.m31003e(c6217e, "<this>");
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        AbstractC6232n.m31002d(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m32624E(String str, int i8, String str2, int i9, int i10, boolean z8) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "other");
        return !z8 ? str.regionMatches(i8, str2, i9, i10) : str.regionMatches(z8, i8, str2, i9, i10);
    }

    /* JADX INFO: renamed from: F */
    public static String m32625F(CharSequence charSequence, int i8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i8 + '.').toString());
        }
        if (i8 == 0) {
            return "";
        }
        int i9 = 1;
        if (i8 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i8];
            for (int i10 = 0; i10 < i8; i10++) {
                cArr[i10] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i8);
        if (1 <= i8) {
            while (true) {
                sb.append(charSequence);
                if (i9 == i8) {
                    break;
                }
                i9++;
            }
        }
        String string = sb.toString();
        AbstractC6232n.m31000b(string);
        return string;
    }

    /* JADX INFO: renamed from: G */
    public static final String m32626G(String str, char c9, char c10, boolean z8) {
        AbstractC6232n.m31003e(str, "<this>");
        if (!z8) {
            String strReplace = str.replace(c9, c10);
            AbstractC6232n.m31002d(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i8 = 0; i8 < str.length(); i8++) {
            char cCharAt = str.charAt(i8);
            if (AbstractC6806c.m32567d(cCharAt, c9, z8)) {
                cCharAt = c10;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: H */
    public static final String m32627H(String str, String str2, String str3, boolean z8) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "oldValue");
        AbstractC6232n.m31003e(str3, "newValue");
        int i8 = 0;
        int iM32536b0 = AbstractC6801C.m32536b0(str, str2, 0, z8);
        if (iM32536b0 < 0) {
            return str;
        }
        int length = str2.length();
        int iB = AbstractC6584d.m32088b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i8, iM32536b0);
            sb.append(str3);
            i8 = iM32536b0 + length;
            if (iM32536b0 >= str.length()) {
                break;
            }
            iM32536b0 = AbstractC6801C.m32536b0(str, str2, iM32536b0 + iB, z8);
        } while (iM32536b0 > 0);
        sb.append((CharSequence) str, i8, str.length());
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ String m32628I(String str, char c9, char c10, boolean z8, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            z8 = false;
        }
        return m32626G(str, c9, c10, z8);
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ String m32629J(String str, String str2, String str3, boolean z8, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            z8 = false;
        }
        return m32627H(str, str2, str3, z8);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m32630K(String str, String str2, int i8, boolean z8) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "prefix");
        return !z8 ? str.startsWith(str2, i8) : m32624E(str, i8, str2, 0, str2.length(), z8);
    }

    /* JADX INFO: renamed from: L */
    public static boolean m32631L(String str, String str2, boolean z8) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "prefix");
        return !z8 ? str.startsWith(str2) : m32624E(str, 0, str2, 0, str2.length(), z8);
    }

    /* JADX INFO: renamed from: M */
    public static /* synthetic */ boolean m32632M(String str, String str2, int i8, boolean z8, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z8 = false;
        }
        return m32630K(str, str2, i8, z8);
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ boolean m32633N(String str, String str2, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m32631L(str, str2, z8);
    }

    /* JADX INFO: renamed from: w */
    public static String m32634w(char[] cArr) {
        AbstractC6232n.m31003e(cArr, "<this>");
        return new String(cArr);
    }

    /* JADX INFO: renamed from: x */
    public static String m32635x(char[] cArr, int i8, int i9) {
        AbstractC6232n.m31003e(cArr, "<this>");
        AbstractC2358d.f9757n.m10951a(i8, i9, cArr.length);
        return new String(cArr, i8, i9 - i8);
    }

    /* JADX INFO: renamed from: y */
    public static String m32636y(byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "<this>");
        return new String(bArr, C6807d.f29674b);
    }

    /* JADX INFO: renamed from: z */
    public static byte[] m32637z(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        byte[] bytes = str.getBytes(C6807d.f29674b);
        AbstractC6232n.m31002d(bytes, "getBytes(...)");
        return bytes;
    }
}
