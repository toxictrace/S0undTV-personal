package p149Q4;

import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: Q4.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2185m extends Exception {
    protected AbstractC2185m() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2185m(String str) {
        super(str);
        AbstractC3261n.m14638e(str, "Detail message must not be empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2185m(String str, Throwable th) {
        super(str, th);
        AbstractC3261n.m14638e(str, "Detail message must not be empty");
    }
}
