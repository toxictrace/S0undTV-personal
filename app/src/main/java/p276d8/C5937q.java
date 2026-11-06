package p276d8;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: d8.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5937q implements InterfaceC5921e0 {

    /* JADX INFO: renamed from: n */
    private byte f26476n;

    /* JADX INFO: renamed from: o */
    private final C5910Y f26477o;

    /* JADX INFO: renamed from: p */
    private final Inflater f26478p;

    /* JADX INFO: renamed from: q */
    private final C5938r f26479q;

    /* JADX INFO: renamed from: r */
    private final CRC32 f26480r;

    public C5937q(InterfaceC5921e0 interfaceC5921e0) {
        AbstractC6232n.m31003e(interfaceC5921e0, "source");
        C5910Y c5910y = new C5910Y(interfaceC5921e0);
        this.f26477o = c5910y;
        Inflater inflater = new Inflater(true);
        this.f26478p = inflater;
        this.f26479q = new C5938r((InterfaceC5924g) c5910y, inflater);
        this.f26480r = new CRC32();
    }

    /* JADX INFO: renamed from: a */
    private final void m29850a(String str, int i8, int i9) throws IOException {
        if (i9 == i8) {
            return;
        }
        throw new IOException(str + ": actual 0x" + AbstractC6817n.m32551q0(AbstractC5914b.m29676g(i9), 8, '0') + " != expected 0x" + AbstractC6817n.m32551q0(AbstractC5914b.m29676g(i8), 8, '0'));
    }

    /* JADX INFO: renamed from: b */
    private final void m29851b() throws IOException {
        this.f26477o.mo29643V0(10L);
        byte bM29732X = this.f26477o.f26390o.m29732X(3L);
        boolean z8 = ((bM29732X >> 1) & 1) == 1;
        if (z8) {
            m29853k(this.f26477o.f26390o, 0L, 10L);
        }
        m29850a("ID1ID2", 8075, this.f26477o.readShort());
        this.f26477o.skip(8L);
        if (((bM29732X >> 2) & 1) == 1) {
            this.f26477o.mo29643V0(2L);
            if (z8) {
                m29853k(this.f26477o.f26390o, 0L, 2L);
            }
            long jMo29639N0 = this.f26477o.f26390o.mo29639N0() & 65535;
            this.f26477o.mo29643V0(jMo29639N0);
            if (z8) {
                m29853k(this.f26477o.f26390o, 0L, jMo29639N0);
            }
            this.f26477o.skip(jMo29639N0);
        }
        if (((bM29732X >> 3) & 1) == 1) {
            long jM29644a = this.f26477o.m29644a((byte) 0);
            if (jM29644a == -1) {
                throw new EOFException();
            }
            if (z8) {
                m29853k(this.f26477o.f26390o, 0L, jM29644a + 1);
            }
            this.f26477o.skip(jM29644a + 1);
        }
        if (((bM29732X >> 4) & 1) == 1) {
            long jM29644a2 = this.f26477o.m29644a((byte) 0);
            if (jM29644a2 == -1) {
                throw new EOFException();
            }
            if (z8) {
                m29853k(this.f26477o.f26390o, 0L, jM29644a2 + 1);
            }
            this.f26477o.skip(jM29644a2 + 1);
        }
        if (z8) {
            m29850a("FHCRC", this.f26477o.mo29639N0(), (short) this.f26480r.getValue());
            this.f26480r.reset();
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m29852c() throws IOException {
        m29850a("CRC", this.f26477o.mo29636G0(), (int) this.f26480r.getValue());
        m29850a("ISIZE", this.f26477o.mo29636G0(), (int) this.f26478p.getBytesWritten());
    }

    /* JADX INFO: renamed from: k */
    private final void m29853k(C5920e c5920e, long j8, long j9) {
        C5911Z c5911z = c5920e.f26420n;
        AbstractC6232n.m31000b(c5911z);
        while (true) {
            int i8 = c5911z.f26396c;
            int i9 = c5911z.f26395b;
            if (j8 < i8 - i9) {
                break;
            }
            j8 -= (long) (i8 - i9);
            c5911z = c5911z.f26399f;
            AbstractC6232n.m31000b(c5911z);
        }
        while (j9 > 0) {
            int i10 = (int) (((long) c5911z.f26395b) + j8);
            int iMin = (int) Math.min(c5911z.f26396c - i10, j9);
            this.f26480r.update(c5911z.f26394a, i10, iMin);
            j9 -= (long) iMin;
            c5911z = c5911z.f26399f;
            AbstractC6232n.m31000b(c5911z);
            j8 = 0;
        }
    }

    @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f26479q.close();
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo6869e() {
        return this.f26477o.mo6869e();
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    public long mo6870p(C5920e c5920e, long j8) throws IOException {
        C5937q c5937q;
        AbstractC6232n.m31003e(c5920e, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        }
        if (j8 == 0) {
            return 0L;
        }
        if (this.f26476n == 0) {
            m29851b();
            this.f26476n = (byte) 1;
        }
        if (this.f26476n == 1) {
            long size = c5920e.size();
            long jMo6870p = this.f26479q.mo6870p(c5920e, j8);
            if (jMo6870p != -1) {
                m29853k(c5920e, size, jMo6870p);
                return jMo6870p;
            }
            c5937q = this;
            c5937q.f26476n = (byte) 2;
        } else {
            c5937q = this;
        }
        if (c5937q.f26476n == 2) {
            m29852c();
            c5937q.f26476n = (byte) 3;
            if (!c5937q.f26477o.mo29638M()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
