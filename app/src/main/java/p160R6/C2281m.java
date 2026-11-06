package p160R6;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R6.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2281m extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2281m(String str) {
        super(str);
        AbstractC6232n.m31003e(str, "message");
    }

    public /* synthetic */ C2281m(String str, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? "An operation is not implemented." : str);
    }
}
