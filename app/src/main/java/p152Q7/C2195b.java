package p152Q7;

import javax.net.ssl.SSLException;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Q7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2195b extends SSLException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2195b(String str, SSLException sSLException) {
        super(str, sSLException);
        AbstractC6232n.m31003e(str, "message");
        AbstractC6232n.m31003e(sSLException, "cause");
    }
}
