package p105L5;

/* JADX INFO: renamed from: L5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1554e {

    /* JADX INFO: renamed from: a */
    private static final int f6747a = m7336a();

    /* JADX INFO: renamed from: a */
    private static int m7336a() {
        return m7340e(System.getProperty("java.version"));
    }

    /* JADX INFO: renamed from: b */
    private static int m7337b(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i8 = 0; i8 < str.length(); i8++) {
                char cCharAt = str.charAt(i8);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb.append(cCharAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7338c() {
        return f6747a >= 9;
    }

    /* JADX INFO: renamed from: d */
    private static int m7339d(String str) {
        try {
            String[] strArrSplit = str.split("[._]", 3);
            int i8 = Integer.parseInt(strArrSplit[0]);
            return (i8 != 1 || strArrSplit.length <= 1) ? i8 : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    static int m7340e(String str) {
        int iM7339d = m7339d(str);
        if (iM7339d == -1) {
            iM7339d = m7337b(str);
        }
        if (iM7339d == -1) {
            return 6;
        }
        return iM7339d;
    }
}
