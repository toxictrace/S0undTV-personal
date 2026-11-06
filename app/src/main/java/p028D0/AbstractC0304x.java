package p028D0;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0304x {

    /* JADX INFO: renamed from: a */
    private static final Pattern f1165a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b */
    private static final Pattern f1166b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* JADX INFO: renamed from: a */
    public static String m1283a(long j8, long j9) {
        if (j8 == 0 && j9 == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(j8);
        sb.append("-");
        if (j9 != -1) {
            sb.append((j8 + j9) - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static long m1284b(String str, String str2) {
        long j8;
        if (TextUtils.isEmpty(str)) {
            j8 = -1;
        } else {
            try {
                j8 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                AbstractC0172u.m608c("HttpUtil", "Unexpected Content-Length [" + str + "]");
                j8 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j8;
        }
        Matcher matcher = f1165a.matcher(str2);
        if (!matcher.matches()) {
            return j8;
        }
        try {
            long j9 = (Long.parseLong((String) AbstractC1315o.m5662p(matcher.group(2))) - Long.parseLong((String) AbstractC1315o.m5662p(matcher.group(1)))) + 1;
            if (j8 < 0) {
                return j9;
            }
            if (j8 == j9) {
                return j8;
            }
            AbstractC0172u.m613h("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
            return Math.max(j8, j9);
        } catch (NumberFormatException unused2) {
            AbstractC0172u.m608c("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
            return j8;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m1285c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f1166b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) AbstractC1315o.m5662p(matcher.group(1)));
        }
        return -1L;
    }
}
