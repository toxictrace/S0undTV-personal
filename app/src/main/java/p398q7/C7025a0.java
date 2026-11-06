package p398q7;

import p205W6.InterfaceC2721i;

/* JADX INFO: renamed from: q7.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7025a0 extends Exception {

    /* JADX INFO: renamed from: n */
    private final Throwable f30715n;

    public C7025a0(Throwable th, AbstractC6993K abstractC6993K, InterfaceC2721i interfaceC2721i) {
        super("Coroutine dispatcher " + abstractC6993K + " threw an exception, context = " + interfaceC2721i, th);
        this.f30715n = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f30715n;
    }
}
