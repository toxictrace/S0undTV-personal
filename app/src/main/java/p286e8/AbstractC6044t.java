package p286e8;

import java.util.logging.Logger;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: e8.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6044t {

    /* JADX INFO: renamed from: a */
    private static final Logger f27153a = Logger.getLogger("okio.Okio");

    /* JADX INFO: renamed from: b */
    public static final boolean m30508b(AssertionError assertionError) {
        AbstractC6232n.m31003e(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? AbstractC6817n.m32523T(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }
}
