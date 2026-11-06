package p286e8;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
import p160R6.C2267A;
import p276d8.AbstractC5914b;
import p276d8.C5911Z;
import p276d8.C5913a0;
import p276d8.C5920e;
import p276d8.InterfaceC5917c0;
import p276d8.InterfaceC5919d0;
import p276d8.InterfaceC5921e0;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6032h implements InterfaceC5919d0 {

    /* JADX INFO: renamed from: a */
    private final Socket f27099a;

    /* JADX INFO: renamed from: b */
    private AtomicInteger f27100b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5921e0 f27101c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC5917c0 f27102d;

    /* JADX INFO: renamed from: e8.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public final class a implements InterfaceC5917c0 {

        /* JADX INFO: renamed from: n */
        private final OutputStream f27103n;

        /* JADX INFO: renamed from: o */
        private final C6037m f27104o;

        public a() {
            this.f27103n = C6032h.this.m30456d().getOutputStream();
            this.f27104o = new C6037m(C6032h.this.m30456d());
        }

        @Override // p276d8.InterfaceC5917c0
        /* JADX INFO: renamed from: K0 */
        public void mo7943K0(C5920e c5920e, long j8) throws IOException {
            AbstractC6232n.m31003e(c5920e, "source");
            AbstractC5914b.m29671b(c5920e.size(), 0L, j8);
            while (j8 > 0) {
                this.f27104o.mo29769f();
                C5911Z c5911z = c5920e.f26420n;
                AbstractC6232n.m31000b(c5911z);
                int iMin = (int) Math.min(j8, c5911z.f26396c - c5911z.f26395b);
                C6037m c6037m = this.f27104o;
                c6037m.m29706s();
                try {
                    try {
                        this.f27103n.write(c5911z.f26394a, c5911z.f26395b, iMin);
                        C2267A c2267a = C2267A.f9604a;
                        if (c6037m.m29707t()) {
                            throw c6037m.m29705p(null);
                        }
                        c5911z.f26395b += iMin;
                        long j9 = iMin;
                        j8 -= j9;
                        c5920e.m29729S0(c5920e.size() - j9);
                        if (c5911z.f26395b == c5911z.f26396c) {
                            c5920e.f26420n = c5911z.m29658b();
                            C5913a0.m29668b(c5911z);
                        }
                    } catch (IOException e9) {
                        if (!c6037m.m29707t()) {
                            throw e9;
                        }
                        throw c6037m.m29705p(e9);
                    }
                } catch (Throwable th) {
                    c6037m.m29707t();
                    throw th;
                }
            }
        }

        @Override // p276d8.InterfaceC5917c0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C6037m mo11118e() {
            return this.f27104o;
        }

        @Override // p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C6037m c6037m = this.f27104o;
            C6032h c6032h = C6032h.this;
            c6037m.m29706s();
            try {
                try {
                    int iM30506a = AbstractC6043s.m30506a(c6032h.f27100b, 1);
                    if (iM30506a == 0) {
                        c6037m.m29707t();
                        return;
                    }
                    if (iM30506a != 3) {
                        if (!c6032h.m30456d().isClosed() && !c6032h.m30456d().isOutputShutdown()) {
                            this.f27103n.flush();
                            try {
                                c6032h.m30456d().shutdownOutput();
                            } catch (UnsupportedOperationException unused) {
                                this.f27103n.close();
                            }
                        }
                        c6037m.m29707t();
                        return;
                    }
                    c6032h.m30456d().close();
                    C2267A c2267a = C2267A.f9604a;
                    if (c6037m.m29707t()) {
                        throw c6037m.m29705p(null);
                    }
                    return;
                } catch (IOException e9) {
                    if (!c6037m.m29707t()) {
                        throw e9;
                    }
                    throw c6037m.m29705p(e9);
                }
            } catch (Throwable th) {
                c6037m.m29707t();
                throw th;
            }
            c6037m.m29707t();
            throw th;
        }

        @Override // p276d8.InterfaceC5917c0, java.io.Flushable
        public void flush() throws IOException {
            C6037m c6037m = this.f27104o;
            c6037m.m29706s();
            try {
                try {
                    this.f27103n.flush();
                    C2267A c2267a = C2267A.f9604a;
                    if (c6037m.m29707t()) {
                        throw c6037m.m29705p(null);
                    }
                } catch (IOException e9) {
                    if (!c6037m.m29707t()) {
                        throw e9;
                    }
                    throw c6037m.m29705p(e9);
                }
            } catch (Throwable th) {
                c6037m.m29707t();
                throw th;
            }
        }

        public String toString() {
            return "sink(" + C6032h.this.m30456d() + ')';
        }
    }

    /* JADX INFO: renamed from: e8.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public final class b implements InterfaceC5921e0 {

        /* JADX INFO: renamed from: n */
        private final InputStream f27106n;

        /* JADX INFO: renamed from: o */
        private final C6037m f27107o;

        public b() {
            this.f27106n = C6032h.this.m30456d().getInputStream();
            this.f27107o = new C6037m(C6032h.this.m30456d());
        }

        @Override // p276d8.InterfaceC5921e0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C6037m mo6869e() {
            return this.f27107o;
        }

        @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C6037m c6037m = this.f27107o;
            C6032h c6032h = C6032h.this;
            c6037m.m29706s();
            try {
                try {
                    int iM30506a = AbstractC6043s.m30506a(c6032h.f27100b, 2);
                    if (iM30506a == 0) {
                        c6037m.m29707t();
                        return;
                    }
                    if (iM30506a == 3) {
                        c6032h.m30456d().close();
                    } else if (c6032h.m30456d().isClosed() || c6032h.m30456d().isInputShutdown()) {
                        c6037m.m29707t();
                        return;
                    } else {
                        try {
                            c6032h.m30456d().shutdownInput();
                        } catch (UnsupportedOperationException unused) {
                            this.f27106n.close();
                        }
                    }
                    C2267A c2267a = C2267A.f9604a;
                    if (c6037m.m29707t()) {
                        throw c6037m.m29705p(null);
                    }
                } catch (Throwable th) {
                    c6037m.m29707t();
                    throw th;
                }
            } catch (IOException e9) {
                if (!c6037m.m29707t()) {
                    throw e9;
                }
                throw c6037m.m29705p(e9);
            }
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
            this.f27107o.mo29769f();
            C5911Z c5911zM29741e1 = c5920e.m29741e1(1);
            int iMin = (int) Math.min(j8, 8192 - c5911zM29741e1.f26396c);
            try {
                C6037m c6037m = this.f27107o;
                c6037m.m29706s();
                try {
                    try {
                        int i8 = this.f27106n.read(c5911zM29741e1.f26394a, c5911zM29741e1.f26396c, iMin);
                        if (c6037m.m29707t()) {
                            throw c6037m.m29705p(null);
                        }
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
                    } catch (IOException e9) {
                        if (c6037m.m29707t()) {
                            throw c6037m.m29705p(e9);
                        }
                        throw e9;
                    }
                } catch (Throwable th) {
                    c6037m.m29707t();
                    throw th;
                }
            } catch (AssertionError e10) {
                if (AbstractC6044t.m30508b(e10)) {
                    throw new IOException(e10);
                }
                throw e10;
            }
        }

        public String toString() {
            return "source(" + C6032h.this.m30456d() + ')';
        }
    }

    public C6032h(Socket socket) {
        AbstractC6232n.m31003e(socket, "socket");
        this.f27099a = socket;
        this.f27100b = new AtomicInteger();
        this.f27101c = new b();
        this.f27102d = new a();
    }

    @Override // p276d8.InterfaceC5919d0
    /* JADX INFO: renamed from: a */
    public InterfaceC5921e0 mo8655a() {
        return this.f27101c;
    }

    @Override // p276d8.InterfaceC5919d0
    /* JADX INFO: renamed from: b */
    public InterfaceC5917c0 mo8656b() {
        return this.f27102d;
    }

    @Override // p276d8.InterfaceC5919d0
    public void cancel() throws IOException {
        this.f27099a.close();
    }

    /* JADX INFO: renamed from: d */
    public final Socket m30456d() {
        return this.f27099a;
    }

    public String toString() {
        String string = this.f27099a.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }
}
