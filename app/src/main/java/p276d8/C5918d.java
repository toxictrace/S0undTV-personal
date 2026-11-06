package p276d8;

import java.io.EOFException;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C5918d implements InterfaceC5917c0 {
    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: K0 */
    public void mo7943K0(C5920e c5920e, long j8) throws EOFException {
        AbstractC6232n.m31003e(c5920e, "source");
        c5920e.skip(j8);
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo11118e() {
        return C5923f0.f26432e;
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Flushable
    public void flush() {
    }
}
