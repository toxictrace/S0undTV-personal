package p398q7;

import p443v7.C7615E;

/* JADX INFO: renamed from: q7.p0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7063p0 {

    /* JADX INFO: renamed from: a */
    private static final C7615E f30764a = new C7615E("REMOVED_TASK");

    /* JADX INFO: renamed from: b */
    private static final C7615E f30765b = new C7615E("CLOSED_EMPTY");

    /* JADX INFO: renamed from: c */
    public static final long m33377c(long j8) {
        if (j8 <= 0) {
            return 0L;
        }
        if (j8 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j8 * 1000000;
    }
}
