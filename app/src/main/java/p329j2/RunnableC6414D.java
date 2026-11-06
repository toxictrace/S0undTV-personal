package p329j2;

import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.ExecutionException;
import p160R6.AbstractC2284p;
import p160R6.C2283o;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: j2.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6414D implements Runnable {

    /* JADX INFO: renamed from: n */
    private final InterfaceFutureC5571h f28363n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC7058n f28364o;

    public RunnableC6414D(InterfaceFutureC5571h interfaceFutureC5571h, InterfaceC7058n interfaceC7058n) {
        AbstractC6232n.m31003e(interfaceFutureC5571h, "futureToObserve");
        AbstractC6232n.m31003e(interfaceC7058n, "continuation");
        this.f28363n = interfaceFutureC5571h;
        this.f28364o = interfaceC7058n;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f28363n.isCancelled()) {
            InterfaceC7058n.a.m33339a(this.f28364o, null, 1, null);
            return;
        }
        try {
            InterfaceC7058n interfaceC7058n = this.f28364o;
            C2283o.a aVar = C2283o.f9622o;
            interfaceC7058n.resumeWith(C2283o.m10694b(AbstractC6439b0.m31640e(this.f28363n)));
        } catch (ExecutionException e9) {
            InterfaceC7058n interfaceC7058n2 = this.f28364o;
            C2283o.a aVar2 = C2283o.f9622o;
            interfaceC7058n2.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(AbstractC6439b0.m31641f(e9))));
        }
    }
}
