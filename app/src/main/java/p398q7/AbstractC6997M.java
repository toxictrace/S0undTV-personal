package p398q7;

import p160R6.AbstractC2269a;
import p205W6.InterfaceC2721i;
import p443v7.AbstractC7636g;

/* JADX INFO: renamed from: q7.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6997M {
    /* JADX INFO: renamed from: a */
    public static final void m33191a(InterfaceC2721i interfaceC2721i, Throwable th) {
        if (th instanceof C7025a0) {
            th = ((C7025a0) th).getCause();
        }
        try {
            InterfaceC6995L interfaceC6995L = (InterfaceC6995L) interfaceC2721i.mo10367c(InterfaceC6995L.f30691k);
            if (interfaceC6995L != null) {
                interfaceC6995L.mo33188c0(interfaceC2721i, th);
            } else {
                AbstractC7636g.m35246a(interfaceC2721i, th);
            }
        } catch (Throwable th2) {
            AbstractC7636g.m35246a(interfaceC2721i, m33192b(th, th2));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Throwable m33192b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        AbstractC2269a.m10681a(runtimeException, th);
        return runtimeException;
    }
}
