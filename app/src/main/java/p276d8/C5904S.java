package p276d8;

import java.io.IOException;
import java.io.OutputStream;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C5904S implements InterfaceC5917c0 {

    /* JADX INFO: renamed from: n */
    private final OutputStream f26372n;

    /* JADX INFO: renamed from: o */
    private final C5923f0 f26373o;

    public C5904S(OutputStream outputStream, C5923f0 c5923f0) {
        AbstractC6232n.m31003e(outputStream, "out");
        AbstractC6232n.m31003e(c5923f0, "timeout");
        this.f26372n = outputStream;
        this.f26373o = c5923f0;
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: K0 */
    public void mo7943K0(C5920e c5920e, long j8) throws IOException {
        AbstractC6232n.m31003e(c5920e, "source");
        AbstractC5914b.m29671b(c5920e.size(), 0L, j8);
        while (j8 > 0) {
            this.f26373o.mo29769f();
            C5911Z c5911z = c5920e.f26420n;
            AbstractC6232n.m31000b(c5911z);
            int iMin = (int) Math.min(j8, c5911z.f26396c - c5911z.f26395b);
            this.f26372n.write(c5911z.f26394a, c5911z.f26395b, iMin);
            c5911z.f26395b += iMin;
            long j9 = iMin;
            j8 -= j9;
            c5920e.m29729S0(c5920e.size() - j9);
            if (c5911z.f26395b == c5911z.f26396c) {
                c5920e.f26420n = c5911z.m29658b();
                C5913a0.m29668b(c5911z);
            }
        }
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26372n.close();
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo11118e() {
        return this.f26373o;
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Flushable
    public void flush() throws IOException {
        this.f26372n.flush();
    }

    public String toString() {
        return "sink(" + this.f26372n + ')';
    }
}
