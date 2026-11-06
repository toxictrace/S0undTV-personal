package p125N7;

import java.util.Arrays;
import java.util.logging.Logger;
import org.joda.time.DateTimeConstants;
import p305g7.AbstractC6232n;
import p305g7.C6217E;

/* JADX INFO: renamed from: N7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1760b {
    /* JADX INFO: renamed from: b */
    public static final String m8393b(long j8) {
        String str;
        if (j8 <= -999500000) {
            str = ((j8 - ((long) 500000000)) / ((long) 1000000000)) + " s ";
        } else if (j8 <= -999500) {
            str = ((j8 - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j8 <= 0) {
            str = ((j8 - ((long) 500)) / ((long) DateTimeConstants.MILLIS_PER_SECOND)) + " µs";
        } else if (j8 < 999500) {
            str = ((j8 + ((long) 500)) / ((long) DateTimeConstants.MILLIS_PER_SECOND)) + " µs";
        } else if (j8 < 999500000) {
            str = ((j8 + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j8 + ((long) 500000000)) / ((long) 1000000000)) + " s ";
        }
        C6217E c6217e = C6217E.f27852a;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        AbstractC6232n.m31002d(str2, "format(...)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m8394c(Logger logger, AbstractC1759a abstractC1759a, C1761c c1761c, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(c1761c.m8403h());
        sb.append(' ');
        C6217E c6217e = C6217E.f27852a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        AbstractC6232n.m31002d(str2, "format(...)");
        sb.append(str2);
        sb.append(": ");
        sb.append(abstractC1759a.m8387d());
        logger.fine(sb.toString());
    }
}
