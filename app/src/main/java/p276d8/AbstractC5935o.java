package p276d8;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5935o implements InterfaceC5921e0 {

    /* JADX INFO: renamed from: n */
    private final InterfaceC5921e0 f26474n;

    public AbstractC5935o(InterfaceC5921e0 interfaceC5921e0) {
        AbstractC6232n.m31003e(interfaceC5921e0, "delegate");
        this.f26474n = interfaceC5921e0;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC5921e0 m29847a() {
        return this.f26474n;
    }

    @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f26474n.close();
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo6869e() {
        return this.f26474n.mo6869e();
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    public long mo6870p(C5920e c5920e, long j8) {
        AbstractC6232n.m31003e(c5920e, "sink");
        return this.f26474n.mo6870p(c5920e, j8);
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f26474n + ')';
    }
}
