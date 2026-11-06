package p276d8;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5938r implements InterfaceC5921e0 {

    /* JADX INFO: renamed from: n */
    private final InterfaceC5924g f26481n;

    /* JADX INFO: renamed from: o */
    private final Inflater f26482o;

    /* JADX INFO: renamed from: p */
    private int f26483p;

    /* JADX INFO: renamed from: q */
    private boolean f26484q;

    public C5938r(InterfaceC5924g interfaceC5924g, Inflater inflater) {
        AbstractC6232n.m31003e(interfaceC5924g, "source");
        AbstractC6232n.m31003e(inflater, "inflater");
        this.f26481n = interfaceC5924g;
        this.f26482o = inflater;
    }

    /* JADX INFO: renamed from: c */
    private final void m29854c() {
        int i8 = this.f26483p;
        if (i8 == 0) {
            return;
        }
        int remaining = i8 - this.f26482o.getRemaining();
        this.f26483p -= remaining;
        this.f26481n.skip(remaining);
    }

    /* JADX INFO: renamed from: a */
    public final long m29855a(C5920e c5920e, long j8) throws IOException {
        AbstractC6232n.m31003e(c5920e, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        }
        if (this.f26484q) {
            throw new IllegalStateException("closed");
        }
        if (j8 == 0) {
            return 0L;
        }
        try {
            C5911Z c5911zM29741e1 = c5920e.m29741e1(1);
            int iMin = (int) Math.min(j8, 8192 - c5911zM29741e1.f26396c);
            m29856b();
            int iInflate = this.f26482o.inflate(c5911zM29741e1.f26394a, c5911zM29741e1.f26396c, iMin);
            m29854c();
            if (iInflate > 0) {
                c5911zM29741e1.f26396c += iInflate;
                long j9 = iInflate;
                c5920e.m29729S0(c5920e.size() + j9);
                return j9;
            }
            if (c5911zM29741e1.f26395b == c5911zM29741e1.f26396c) {
                c5920e.f26420n = c5911zM29741e1.m29658b();
                C5913a0.m29668b(c5911zM29741e1);
            }
            return 0L;
        } catch (DataFormatException e9) {
            throw new IOException(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29856b() {
        if (!this.f26482o.needsInput()) {
            return false;
        }
        if (this.f26481n.mo29638M()) {
            return true;
        }
        C5911Z c5911z = this.f26481n.mo29650d().f26420n;
        AbstractC6232n.m31000b(c5911z);
        int i8 = c5911z.f26396c;
        int i9 = c5911z.f26395b;
        int i10 = i8 - i9;
        this.f26483p = i10;
        this.f26482o.setInput(c5911z.f26394a, i9, i10);
        return false;
    }

    @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f26484q) {
            return;
        }
        this.f26482o.end();
        this.f26484q = true;
        this.f26481n.close();
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo6869e() {
        return this.f26481n.mo6869e();
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    public long mo6870p(C5920e c5920e, long j8) throws IOException {
        AbstractC6232n.m31003e(c5920e, "sink");
        do {
            long jM29855a = m29855a(c5920e, j8);
            if (jM29855a > 0) {
                return jM29855a;
            }
            if (this.f26482o.finished() || this.f26482o.needsDictionary()) {
                return -1L;
            }
        } while (!this.f26481n.mo29638M());
        throw new EOFException("source exhausted prematurely");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5938r(InterfaceC5921e0 interfaceC5921e0, Inflater inflater) {
        this(AbstractC5900N.m29563c(interfaceC5921e0), inflater);
        AbstractC6232n.m31003e(interfaceC5921e0, "source");
        AbstractC6232n.m31003e(inflater, "inflater");
    }
}
