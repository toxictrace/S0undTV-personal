package p115M6;

import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: M6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1643f {
    /* JADX INFO: renamed from: a */
    public static String m7757a(long j8, boolean z8) {
        return m7758b(j8, z8, false);
    }

    /* JADX INFO: renamed from: b */
    public static String m7758b(long j8, boolean z8, boolean z9) {
        int i8 = !z8 ? DateTimeConstants.MILLIS_PER_SECOND : 1024;
        if (j8 < i8) {
            return j8 + " KB";
        }
        double d9 = j8;
        double d10 = i8;
        int iLog = (int) (Math.log(d9) / Math.log(d10));
        StringBuilder sb = new StringBuilder();
        sb.append((z8 ? "kMGTPE" : "KMGTPE").charAt(iLog - 1));
        sb.append(z8 ? "" : "i");
        String string = sb.toString();
        Double dValueOf = Double.valueOf(d9 / Math.pow(d10, iLog));
        Object[] objArr = new Object[2];
        if (z9) {
            objArr[0] = dValueOf;
            objArr[1] = string;
            return String.format("%.1f %sb", objArr);
        }
        objArr[0] = dValueOf;
        objArr[1] = string;
        return String.format("%.1f %sB", objArr);
    }
}
