package p398q7;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: q7.q0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7065q0 {
    /* JADX INFO: renamed from: a */
    public static final CancellationException m33378a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
