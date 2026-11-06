package p276d8;

import java.io.IOException;
import java.io.InputStream;
import p286e8.AbstractC6044t;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
class C5939s implements InterfaceC5921e0 {

    /* JADX INFO: renamed from: n */
    private final InputStream f26485n;

    /* JADX INFO: renamed from: o */
    private final C5923f0 f26486o;

    public C5939s(InputStream inputStream, C5923f0 c5923f0) {
        AbstractC6232n.m31003e(inputStream, "input");
        AbstractC6232n.m31003e(c5923f0, "timeout");
        this.f26485n = inputStream;
        this.f26486o = c5923f0;
    }

    @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f26485n.close();
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo6869e() {
        return this.f26486o;
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    public long mo6870p(C5920e c5920e, long j8) throws IOException {
        AbstractC6232n.m31003e(c5920e, "sink");
        if (j8 == 0) {
            return 0L;
        }
        if (j8 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        }
        try {
            this.f26486o.mo29769f();
            C5911Z c5911zM29741e1 = c5920e.m29741e1(1);
            int i8 = this.f26485n.read(c5911zM29741e1.f26394a, c5911zM29741e1.f26396c, (int) Math.min(j8, 8192 - c5911zM29741e1.f26396c));
            if (i8 != -1) {
                c5911zM29741e1.f26396c += i8;
                long j9 = i8;
                c5920e.m29729S0(c5920e.size() + j9);
                return j9;
            }
            if (c5911zM29741e1.f26395b != c5911zM29741e1.f26396c) {
                return -1L;
            }
            c5920e.f26420n = c5911zM29741e1.m29658b();
            C5913a0.m29668b(c5911zM29741e1);
            return -1L;
        } catch (AssertionError e9) {
            if (AbstractC6044t.m30508b(e9)) {
                throw new IOException(e9);
            }
            throw e9;
        }
    }

    public String toString() {
        return "source(" + this.f26485n + ')';
    }
}
