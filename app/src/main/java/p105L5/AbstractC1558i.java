package p105L5;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: L5.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1558i {
    /* JADX INFO: renamed from: a */
    private static void m7358a(String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    /* JADX INFO: renamed from: b */
    public static BigDecimal m7359b(String str) {
        m7358a(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: " + str);
    }

    /* JADX INFO: renamed from: c */
    public static BigInteger m7360c(String str) {
        m7358a(str);
        return new BigInteger(str);
    }
}
