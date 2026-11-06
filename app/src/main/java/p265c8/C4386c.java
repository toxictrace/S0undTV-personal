package p265c8;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import p276d8.C5920e;
import p276d8.C5938r;
import p276d8.InterfaceC5921e0;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c8.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4386c implements Closeable {

    /* JADX INFO: renamed from: n */
    private final boolean f20339n;

    /* JADX INFO: renamed from: o */
    private final C5920e f20340o = new C5920e();

    /* JADX INFO: renamed from: p */
    private Inflater f20341p;

    /* JADX INFO: renamed from: q */
    private C5938r f20342q;

    public C4386c(boolean z8) {
        this.f20339n = z8;
    }

    /* JADX INFO: renamed from: a */
    public final void m22962a(C5920e c5920e) throws IOException {
        AbstractC6232n.m31003e(c5920e, "buffer");
        if (this.f20340o.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Inflater inflater = this.f20341p;
        if (inflater == null) {
            inflater = new Inflater(true);
            this.f20341p = inflater;
        }
        C5938r c5938r = this.f20342q;
        if (c5938r == null) {
            c5938r = new C5938r((InterfaceC5921e0) this.f20340o, inflater);
            this.f20342q = c5938r;
        }
        if (this.f20339n) {
            inflater.reset();
        }
        this.f20340o.mo29624P(c5920e);
        this.f20340o.writeInt(65535);
        long bytesRead = inflater.getBytesRead() + this.f20340o.size();
        do {
            c5938r.m29855a(c5920e, Long.MAX_VALUE);
            if (inflater.getBytesRead() >= bytesRead) {
                break;
            }
        } while (!inflater.finished());
        if (inflater.getBytesRead() < bytesRead) {
            this.f20340o.m29735a();
            c5938r.close();
            this.f20342q = null;
            this.f20341p = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C5938r c5938r = this.f20342q;
        if (c5938r != null) {
            c5938r.close();
        }
        this.f20342q = null;
        this.f20341p = null;
    }
}
