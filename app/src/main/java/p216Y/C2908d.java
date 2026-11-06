package p216Y;

import java.io.IOException;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2908d extends IOException {
    public /* synthetic */ C2908d(String str, Throwable th, int i8, AbstractC6226h abstractC6226h) {
        this(str, (i8 & 2) != 0 ? null : th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2908d(String str, Throwable th) {
        super(str, th);
        AbstractC6232n.m31003e(str, "message");
    }
}
