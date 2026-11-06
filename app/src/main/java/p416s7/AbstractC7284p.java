package p416s7;

import java.util.concurrent.CancellationException;
import p398q7.AbstractC7065q0;

/* JADX INFO: renamed from: s7.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7284p {
    /* JADX INFO: renamed from: a */
    public static final void m34287a(InterfaceC7292x interfaceC7292x, Throwable th) {
        CancellationException cancellationExceptionM33378a = null;
        if (th != null) {
            cancellationExceptionM33378a = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionM33378a == null) {
                cancellationExceptionM33378a = AbstractC7065q0.m33378a("Channel was consumed, consumer had failed", th);
            }
        }
        interfaceC7292x.mo34201m(cancellationExceptionM33378a);
    }
}
