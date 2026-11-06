package p265c8;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import org.joda.time.DateTimeConstants;
import p098K7.AbstractC1489j;
import p098K7.AbstractC1492m;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c8.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4394k implements Closeable {

    /* JADX INFO: renamed from: A */
    private final C5920e f20392A;

    /* JADX INFO: renamed from: B */
    private C4386c f20393B;

    /* JADX INFO: renamed from: C */
    private final byte[] f20394C;

    /* JADX INFO: renamed from: D */
    private final C5920e.a f20395D;

    /* JADX INFO: renamed from: n */
    private final boolean f20396n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC5924g f20397o;

    /* JADX INFO: renamed from: p */
    private final a f20398p;

    /* JADX INFO: renamed from: q */
    private final boolean f20399q;

    /* JADX INFO: renamed from: r */
    private final boolean f20400r;

    /* JADX INFO: renamed from: s */
    private boolean f20401s;

    /* JADX INFO: renamed from: t */
    private boolean f20402t;

    /* JADX INFO: renamed from: u */
    private int f20403u;

    /* JADX INFO: renamed from: v */
    private long f20404v;

    /* JADX INFO: renamed from: w */
    private boolean f20405w;

    /* JADX INFO: renamed from: x */
    private boolean f20406x;

    /* JADX INFO: renamed from: y */
    private boolean f20407y;

    /* JADX INFO: renamed from: z */
    private final C5920e f20408z;

    /* JADX INFO: renamed from: c8.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo22982b(C5926h c5926h);

        /* JADX INFO: renamed from: c */
        void mo22983c(C5926h c5926h);

        /* JADX INFO: renamed from: d */
        void mo22984d(String str);

        /* JADX INFO: renamed from: f */
        void mo22985f(C5926h c5926h);

        /* JADX INFO: renamed from: g */
        void mo22986g(int i8, String str);
    }

    public C4394k(boolean z8, InterfaceC5924g interfaceC5924g, a aVar, boolean z9, boolean z10) {
        AbstractC6232n.m31003e(interfaceC5924g, "source");
        AbstractC6232n.m31003e(aVar, "frameCallback");
        this.f20396n = z8;
        this.f20397o = interfaceC5924g;
        this.f20398p = aVar;
        this.f20399q = z9;
        this.f20400r = z10;
        this.f20408z = new C5920e();
        this.f20392A = new C5920e();
        this.f20394C = z8 ? null : new byte[4];
        this.f20395D = z8 ? null : new C5920e.a();
    }

    /* JADX INFO: renamed from: b */
    private final void m23003b() throws ProtocolException, EOFException {
        short s8;
        String strM29726M0;
        long j8 = this.f20404v;
        if (j8 > 0) {
            this.f20397o.mo29633C0(this.f20408z, j8);
            if (!this.f20396n) {
                C5920e c5920e = this.f20408z;
                C5920e.a aVar = this.f20395D;
                AbstractC6232n.m31000b(aVar);
                c5920e.m29758y0(aVar);
                this.f20395D.m29762k(0L);
                C4393j c4393j = C4393j.f20391a;
                C5920e.a aVar2 = this.f20395D;
                byte[] bArr = this.f20394C;
                AbstractC6232n.m31000b(bArr);
                c4393j.m23001b(aVar2, bArr);
                this.f20395D.close();
            }
        }
        switch (this.f20403u) {
            case 8:
                long size = this.f20408z.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s8 = this.f20408z.readShort();
                    strM29726M0 = this.f20408z.m29726M0();
                    String strM23000a = C4393j.f20391a.m23000a(s8);
                    if (strM23000a != null) {
                        throw new ProtocolException(strM23000a);
                    }
                } else {
                    s8 = 1005;
                    strM29726M0 = "";
                }
                this.f20398p.mo22986g(s8, strM29726M0);
                this.f20402t = true;
                return;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                this.f20398p.mo22985f(this.f20408z.m29723H0());
                return;
            case DateTimeConstants.OCTOBER /* 10 */:
                this.f20398p.mo22983c(this.f20408z.m29723H0());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + AbstractC1492m.m6966u(this.f20403u));
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m23004c() throws IOException {
        boolean z8;
        if (this.f20402t) {
            throw new IOException("closed");
        }
        long jMo29771h = this.f20397o.mo6869e().mo29771h();
        this.f20397o.mo6869e().mo29765b();
        try {
            int iM6921b = AbstractC1489j.m6921b(this.f20397o.readByte(), 255);
            this.f20397o.mo6869e().mo29770g(jMo29771h, TimeUnit.NANOSECONDS);
            int i8 = iM6921b & 15;
            this.f20403u = i8;
            boolean z9 = (iM6921b & 128) != 0;
            this.f20405w = z9;
            boolean z10 = (iM6921b & 8) != 0;
            this.f20406x = z10;
            if (z10 && !z9) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z11 = (iM6921b & 64) != 0;
            if (i8 == 1 || i8 == 2) {
                if (!z11) {
                    z8 = false;
                } else {
                    if (!this.f20399q) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z8 = true;
                }
                this.f20407y = z8;
            } else if (z11) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iM6921b & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iM6921b & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iM6921b2 = AbstractC1489j.m6921b(this.f20397o.readByte(), 255);
            boolean z12 = (iM6921b2 & 128) != 0;
            if (z12 == this.f20396n) {
                throw new ProtocolException(this.f20396n ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j8 = iM6921b2 & 127;
            this.f20404v = j8;
            if (j8 == 126) {
                this.f20404v = AbstractC1489j.m6922c(this.f20397o.readShort(), 65535);
            } else if (j8 == 127) {
                long j9 = this.f20397o.readLong();
                this.f20404v = j9;
                if (j9 < 0) {
                    throw new ProtocolException("Frame length 0x" + AbstractC1492m.m6967v(this.f20404v) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f20406x && this.f20404v > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z12) {
                InterfaceC5924g interfaceC5924g = this.f20397o;
                byte[] bArr = this.f20394C;
                AbstractC6232n.m31000b(bArr);
                interfaceC5924g.readFully(bArr);
            }
        } catch (Throwable th) {
            this.f20397o.mo6869e().mo29770g(jMo29771h, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m23005k() throws IOException {
        while (!this.f20402t) {
            long j8 = this.f20404v;
            if (j8 > 0) {
                this.f20397o.mo29633C0(this.f20392A, j8);
                if (!this.f20396n) {
                    C5920e c5920e = this.f20392A;
                    C5920e.a aVar = this.f20395D;
                    AbstractC6232n.m31000b(aVar);
                    c5920e.m29758y0(aVar);
                    this.f20395D.m29762k(this.f20392A.size() - this.f20404v);
                    C4393j c4393j = C4393j.f20391a;
                    C5920e.a aVar2 = this.f20395D;
                    byte[] bArr = this.f20394C;
                    AbstractC6232n.m31000b(bArr);
                    c4393j.m23001b(aVar2, bArr);
                    this.f20395D.close();
                }
            }
            if (this.f20405w) {
                return;
            }
            m23007n();
            if (this.f20403u != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + AbstractC1492m.m6966u(this.f20403u));
            }
        }
        throw new IOException("closed");
    }

    /* JADX INFO: renamed from: m */
    private final void m23006m() throws IOException {
        int i8 = this.f20403u;
        if (i8 != 1 && i8 != 2) {
            throw new ProtocolException("Unknown opcode: " + AbstractC1492m.m6966u(i8));
        }
        m23005k();
        if (this.f20407y) {
            C4386c c4386c = this.f20393B;
            if (c4386c == null) {
                c4386c = new C4386c(this.f20400r);
                this.f20393B = c4386c;
            }
            c4386c.m22962a(this.f20392A);
        }
        if (i8 == 1) {
            this.f20398p.mo22984d(this.f20392A.m29726M0());
        } else {
            this.f20398p.mo22982b(this.f20392A.m29723H0());
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m23007n() throws IOException {
        while (!this.f20402t) {
            m23004c();
            if (!this.f20406x) {
                return;
            } else {
                m23003b();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m23008a() throws IOException {
        if (this.f20401s) {
            throw new IllegalStateException("closed");
        }
        m23004c();
        if (this.f20406x) {
            m23003b();
        } else {
            m23006m();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f20401s) {
            return;
        }
        this.f20401s = true;
        C4386c c4386c = this.f20393B;
        if (c4386c != null) {
            AbstractC1489j.m6925f(c4386c);
        }
        AbstractC1489j.m6925f(this.f20397o);
    }
}
