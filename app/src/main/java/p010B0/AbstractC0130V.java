package p010B0;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: B0.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0130V {
    /* JADX INFO: renamed from: a */
    private static int[] m296a(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i8 = iIndexOf5 + 2;
        if (i8 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i8) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m297b(String str) {
        return (str == null || m296a(str)[0] == -1) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    private static String m298c(StringBuilder sb, int i8, int i9) {
        int i10;
        int iLastIndexOf;
        if (i8 >= i9) {
            return sb.toString();
        }
        if (sb.charAt(i8) == '/') {
            i8++;
        }
        int i11 = i8;
        int i12 = i11;
        while (i11 <= i9) {
            if (i11 == i9) {
                i10 = i11;
            } else if (sb.charAt(i11) == '/') {
                i10 = i11 + 1;
            } else {
                i11++;
            }
            int i13 = i12 + 1;
            if (i11 == i13 && sb.charAt(i12) == '.') {
                sb.delete(i12, i10);
                i9 -= i10 - i12;
            } else {
                if (i11 == i12 + 2 && sb.charAt(i12) == '.' && sb.charAt(i13) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i12 - 2) + 1;
                    int i14 = iLastIndexOf > i8 ? iLastIndexOf : i8;
                    sb.delete(i14, i10);
                    i9 -= i10 - i14;
                } else {
                    iLastIndexOf = i11 + 1;
                }
                i12 = iLastIndexOf;
            }
            i11 = i12;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m299d(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrM296a = m296a(str2);
        if (iArrM296a[0] != -1) {
            sb.append(str2);
            m298c(sb, iArrM296a[1], iArrM296a[2]);
            return sb.toString();
        }
        int[] iArrM296a2 = m296a(str);
        if (iArrM296a[3] == 0) {
            sb.append((CharSequence) str, 0, iArrM296a2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrM296a[2] == 0) {
            sb.append((CharSequence) str, 0, iArrM296a2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i8 = iArrM296a[1];
        if (i8 != 0) {
            int i9 = iArrM296a2[0] + 1;
            sb.append((CharSequence) str, 0, i9);
            sb.append(str2);
            return m298c(sb, iArrM296a[1] + i9, i9 + iArrM296a[2]);
        }
        if (str2.charAt(i8) == '/') {
            sb.append((CharSequence) str, 0, iArrM296a2[1]);
            sb.append(str2);
            int i10 = iArrM296a2[1];
            return m298c(sb, i10, iArrM296a[2] + i10);
        }
        int i11 = iArrM296a2[0] + 2;
        int i12 = iArrM296a2[1];
        if (i11 >= i12 || i12 != iArrM296a2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrM296a2[2] - 1);
            int i13 = iLastIndexOf == -1 ? iArrM296a2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i13);
            sb.append(str2);
            return m298c(sb, iArrM296a2[1], i13 + iArrM296a[2]);
        }
        sb.append((CharSequence) str, 0, i12);
        sb.append('/');
        sb.append(str2);
        int i14 = iArrM296a2[1];
        return m298c(sb, i14, iArrM296a[2] + i14 + 1);
    }

    /* JADX INFO: renamed from: e */
    public static Uri m300e(String str, String str2) {
        return Uri.parse(m299d(str, str2));
    }
}
