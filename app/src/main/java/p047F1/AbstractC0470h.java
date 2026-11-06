package p047F1;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p463y0.C7849G;

/* JADX INFO: renamed from: F1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0470h {

    /* JADX INFO: renamed from: a */
    private static final Pattern f1921a = Pattern.compile("^NOTE([ \t].*)?$");

    /* JADX INFO: renamed from: a */
    public static Matcher m2242a(C0118I c0118i) {
        String strM144E;
        while (true) {
            String strM144E2 = c0118i.m144E();
            if (strM144E2 == null) {
                return null;
            }
            if (f1921a.matcher(strM144E2).matches()) {
                do {
                    strM144E = c0118i.m144E();
                    if (strM144E == null) {
                        break;
                    }
                } while (!strM144E.isEmpty());
            } else {
                Matcher matcher = AbstractC0467e.f1895a.matcher(strM144E2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2243b(C0118I c0118i) {
        String strM144E = c0118i.m144E();
        return strM144E != null && strM144E.startsWith("WEBVTT");
    }

    /* JADX INFO: renamed from: c */
    public static float m2244c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX INFO: renamed from: d */
    public static long m2245d(String str) {
        String[] strArrM431t1 = AbstractC0144e0.m431t1(str, "\\.");
        long j8 = 0;
        for (String str2 : AbstractC0144e0.m428s1(strArrM431t1[0], ":")) {
            j8 = (j8 * 60) + Long.parseLong(str2);
        }
        long j9 = j8 * 1000;
        if (strArrM431t1.length == 2) {
            String strTrim = strArrM431t1[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: " + strTrim);
            }
            j9 += Long.parseLong(strTrim);
        }
        return j9 * 1000;
    }

    /* JADX INFO: renamed from: e */
    public static void m2246e(C0118I c0118i) {
        int iM177h = c0118i.m177h();
        if (m2243b(c0118i)) {
            return;
        }
        c0118i.m179i0(iM177h);
        throw C7849G.m36770a("Expected WEBVTT. Got " + c0118i.m144E(), null);
    }
}
