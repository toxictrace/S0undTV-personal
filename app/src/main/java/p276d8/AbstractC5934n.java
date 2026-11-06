package p276d8;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5934n implements InterfaceC5917c0 {

    /* JADX INFO: renamed from: n */
    private final InterfaceC5917c0 f26473n;

    public AbstractC5934n(InterfaceC5917c0 interfaceC5917c0) {
        AbstractC6232n.m31003e(interfaceC5917c0, "delegate");
        this.f26473n = interfaceC5917c0;
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: K0 */
    public void mo7943K0(C5920e c5920e, long j8) {
        AbstractC6232n.m31003e(c5920e, "source");
        this.f26473n.mo7943K0(c5920e, j8);
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f26473n.close();
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo11118e() {
        return this.f26473n.mo11118e();
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Flushable
    public void flush() {
        this.f26473n.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f26473n + ')';
    }
}
