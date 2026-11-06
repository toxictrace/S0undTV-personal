package p099L;

import android.p244os.OutcomeReceiver;
import java.util.concurrent.atomic.AtomicBoolean;
import p160R6.AbstractC2284p;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;

/* JADX INFO: renamed from: L.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1499g extends AtomicBoolean implements OutcomeReceiver {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2717e f6161n;

    public C1499g(InterfaceC2717e interfaceC2717e) {
        super(false);
        this.f6161n = interfaceC2717e;
    }

    public void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            InterfaceC2717e interfaceC2717e = this.f6161n;
            C2283o.a aVar = C2283o.f9622o;
            interfaceC2717e.resumeWith(C2283o.m10694b(AbstractC2284p.m10702a(th)));
        }
    }

    public void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f6161n.resumeWith(C2283o.m10694b(obj));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
