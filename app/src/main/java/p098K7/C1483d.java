package p098K7;

import p089J7.AbstractC1337I;
import p089J7.C1331C;
import p276d8.AbstractC5900N;
import p276d8.C5920e;
import p276d8.C5923f0;
import p276d8.InterfaceC5921e0;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: K7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1483d extends AbstractC1337I implements InterfaceC5921e0 {

    /* JADX INFO: renamed from: p */
    private final C1331C f6140p;

    /* JADX INFO: renamed from: q */
    private final long f6141q;

    public C1483d(C1331C c1331c, long j8) {
        this.f6140p = c1331c;
        this.f6141q = j8;
    }

    @Override // p089J7.AbstractC1337I
    /* JADX INFO: renamed from: c */
    public long mo5952c() {
        return this.f6141q;
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo6869e() {
        return C5923f0.f26432e;
    }

    @Override // p089J7.AbstractC1337I
    /* JADX INFO: renamed from: k */
    public C1331C mo5953k() {
        return this.f6140p;
    }

    @Override // p089J7.AbstractC1337I
    /* JADX INFO: renamed from: m */
    public InterfaceC5924g mo5954m() {
        return AbstractC5900N.m29563c(this);
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    public long mo6870p(C5920e c5920e, long j8) {
        AbstractC6232n.m31003e(c5920e, "sink");
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // p089J7.AbstractC1337I, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
