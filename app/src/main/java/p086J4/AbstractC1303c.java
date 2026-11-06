package p086J4;

/* JADX INFO: renamed from: J4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1303c {
    /* JADX INFO: renamed from: a */
    public static boolean m5591a(CharSequence charSequence, CharSequence charSequence2) {
        int iM5592b;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = charSequence.charAt(i8);
            char cCharAt2 = charSequence2.charAt(i8);
            if (cCharAt != cCharAt2 && ((iM5592b = m5592b(cCharAt)) >= 26 || iM5592b != m5592b(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static int m5592b(char c9) {
        return (char) ((c9 | ' ') - 97);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5593c(char c9) {
        return c9 >= 'a' && c9 <= 'z';
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5594d(char c9) {
        return c9 >= 'A' && c9 <= 'Z';
    }

    /* JADX INFO: renamed from: e */
    public static char m5595e(char c9) {
        return m5594d(c9) ? (char) (c9 ^ ' ') : c9;
    }

    /* JADX INFO: renamed from: f */
    public static String m5596f(String str) {
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            if (m5594d(str.charAt(i8))) {
                char[] charArray = str.toCharArray();
                while (i8 < length) {
                    char c9 = charArray[i8];
                    if (m5594d(c9)) {
                        charArray[i8] = (char) (c9 ^ ' ');
                    }
                    i8++;
                }
                return String.valueOf(charArray);
            }
            i8++;
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    public static String m5597g(String str) {
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            if (m5593c(str.charAt(i8))) {
                char[] charArray = str.toCharArray();
                while (i8 < length) {
                    char c9 = charArray[i8];
                    if (m5593c(c9)) {
                        charArray[i8] = (char) (c9 ^ ' ');
                    }
                    i8++;
                }
                return String.valueOf(charArray);
            }
            i8++;
        }
        return str;
    }
}
