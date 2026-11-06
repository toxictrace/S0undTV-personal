package androidx.concurrent.futures;

import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.ExecutionException;
import p160R6.AbstractC2284p;
import p160R6.C2283o;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: androidx.concurrent.futures.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC3442g implements Runnable {

    /* JADX INFO: renamed from: n */
    private final InterfaceFutureC5571h f14235n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC7058n f14236o;

    public RunnableC3442g(InterfaceFutureC5571h interfaceFutureC5571h, InterfaceC7058n interfaceC7058n) {
        this.f14235n = interfaceFutureC5571h;
        this.f14236o = interfaceC7058n;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f14235n.isCancelled()) {
            InterfaceC7058n.a.m33339a(this.f14236o, null, 1, null);
            return;
        }
        try {
            InterfaceC7058n interfaceC7058n = this.f14236o;
            C2283o.a aVar = C2283o.f9622o;
            interfaceC7058n.resumeWith(C2283o.m10694b(AbstractC3436a.m15594q(this.f14235n)));
        } catch (ExecutionException e9) {
            InterfaceC7058n interfaceC7058n2 = this.f14236o;
            C2283o.a aVar2 = C2283o.f9622o;
            interfaceC7058n2.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(AbstractC3440e.m15625b(e9))));
        }
    }
}
