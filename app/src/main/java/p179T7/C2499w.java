package p179T7;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p098K7.AbstractC1489j;
import p098K7.AbstractC1492m;
import p160R6.C2267A;
import p276d8.C5920e;
import p276d8.InterfaceC5922f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T7.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2499w implements Closeable {

    /* JADX INFO: renamed from: t */
    public static final a f10659t = new a(null);

    /* JADX INFO: renamed from: u */
    private static final Logger f10660u = Logger.getLogger(C2482f.class.getName());

    /* JADX INFO: renamed from: n */
    private final InterfaceC5922f f10661n;

    /* JADX INFO: renamed from: o */
    private final boolean f10662o;

    /* JADX INFO: renamed from: p */
    private final C5920e f10663p;

    /* JADX INFO: renamed from: q */
    private int f10664q;

    /* JADX INFO: renamed from: r */
    private boolean f10665r;

    /* JADX INFO: renamed from: s */
    private final C2481e.b f10666s;

    /* JADX INFO: renamed from: T7.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C2499w(InterfaceC5922f interfaceC5922f, boolean z8) {
        AbstractC6232n.m31003e(interfaceC5922f, "sink");
        this.f10661n = interfaceC5922f;
        this.f10662o = z8;
        C5920e c5920e = new C5920e();
        this.f10663p = c5920e;
        this.f10664q = 16384;
        this.f10666s = new C2481e.b(0, false, c5920e, 3, null);
    }

    /* JADX INFO: renamed from: Z */
    private final void m11921Z(int i8, long j8) {
        while (j8 > 0) {
            long jMin = Math.min(this.f10664q, j8);
            j8 -= jMin;
            m11931m(i8, (int) jMin, 9, j8 == 0 ? 4 : 0);
            this.f10661n.mo7943K0(this.f10663p, jMin);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m11922J(boolean z8, int i8, int i9) {
        synchronized (this) {
            if (this.f10665r) {
                throw new IOException("closed");
            }
            m11931m(0, 8, 6, z8 ? 1 : 0);
            this.f10661n.writeInt(i8);
            this.f10661n.writeInt(i9);
            this.f10661n.flush();
            C2267A c2267a = C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m11923O(int i8, int i9, List list) {
        AbstractC6232n.m31003e(list, "requestHeaders");
        synchronized (this) {
            try {
                if (this.f10665r) {
                    throw new IOException("closed");
                }
                this.f10666s.m11746g(list);
                long size = this.f10663p.size();
                int iMin = (int) Math.min(((long) this.f10664q) - 4, size);
                long j8 = iMin;
                m11931m(i8, iMin + 4, 5, size == j8 ? 4 : 0);
                this.f10661n.writeInt(i9 & Integer.MAX_VALUE);
                this.f10661n.mo7943K0(this.f10663p, j8);
                if (size > j8) {
                    m11921Z(i8, size - j8);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m11924V(int i8, EnumC2478b enumC2478b) {
        AbstractC6232n.m31003e(enumC2478b, "errorCode");
        synchronized (this) {
            if (this.f10665r) {
                throw new IOException("closed");
            }
            if (enumC2478b.m11712f() == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            m11931m(i8, 4, 3, 0);
            this.f10661n.writeInt(enumC2478b.m11712f());
            this.f10661n.flush();
            C2267A c2267a = C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m11925X(C2502z c2502z) {
        AbstractC6232n.m31003e(c2502z, "settings");
        synchronized (this) {
            try {
                if (this.f10665r) {
                    throw new IOException("closed");
                }
                m11931m(0, c2502z.m11954i() * 6, 4, 0);
                for (int i8 = 0; i8 < 10; i8++) {
                    if (c2502z.m11951f(i8)) {
                        this.f10661n.writeShort(i8);
                        this.f10661n.writeInt(c2502z.m11946a(i8));
                    }
                }
                this.f10661n.flush();
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m11926Y(int i8, long j8) {
        int i9;
        long j9;
        synchronized (this) {
            try {
                if (this.f10665r) {
                    throw new IOException("closed");
                }
                if (j8 == 0 || j8 > 2147483647L) {
                    throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j8).toString());
                }
                Logger logger = f10660u;
                if (logger.isLoggable(Level.FINE)) {
                    i9 = i8;
                    j9 = j8;
                    logger.fine(C2482f.f10531a.m11751d(false, i9, 4, j9));
                } else {
                    i9 = i8;
                    j9 = j8;
                }
                m11931m(i9, 4, 8, 0);
                this.f10661n.writeInt((int) j9);
                this.f10661n.flush();
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11927a(C2502z c2502z) {
        AbstractC6232n.m31003e(c2502z, "peerSettings");
        synchronized (this) {
            try {
                if (this.f10665r) {
                    throw new IOException("closed");
                }
                this.f10664q = c2502z.m11950e(this.f10664q);
                if (c2502z.m11947b() != -1) {
                    this.f10666s.m11744e(c2502z.m11947b());
                }
                m11931m(0, 0, 4, 1);
                this.f10661n.flush();
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11928b() {
        synchronized (this) {
            try {
                if (this.f10665r) {
                    throw new IOException("closed");
                }
                if (this.f10662o) {
                    Logger logger = f10660u;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(AbstractC1492m.m6955j(">> CONNECTION " + C2482f.f10532b.mo29690s(), new Object[0]));
                    }
                    this.f10661n.mo29623N(C2482f.f10532b);
                    this.f10661n.flush();
                    C2267A c2267a = C2267A.f9604a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11929c(boolean z8, int i8, C5920e c5920e, int i9) {
        synchronized (this) {
            if (this.f10665r) {
                throw new IOException("closed");
            }
            m11930k(i8, z8 ? 1 : 0, c5920e, i9);
            C2267A c2267a = C2267A.f9604a;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            this.f10665r = true;
            this.f10661n.close();
            C2267A c2267a = C2267A.f9604a;
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.f10665r) {
                throw new IOException("closed");
            }
            this.f10661n.flush();
            C2267A c2267a = C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m11930k(int i8, int i9, C5920e c5920e, int i10) {
        m11931m(i8, i10, 0, i9);
        if (i10 > 0) {
            InterfaceC5922f interfaceC5922f = this.f10661n;
            AbstractC6232n.m31000b(c5920e);
            interfaceC5922f.mo7943K0(c5920e, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: m */
    public final void m11931m(int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        if (i10 != 8) {
            Logger logger = f10660u;
            if (logger.isLoggable(Level.FINE)) {
                i12 = i8;
                i13 = i9;
                i14 = i10;
                i15 = i11;
                logger.fine(C2482f.f10531a.m11750c(false, i12, i13, i14, i15));
            } else {
                i12 = i8;
                i13 = i9;
                i14 = i10;
                i15 = i11;
            }
        } else {
            i12 = i8;
            i13 = i9;
            i14 = i10;
            i15 = i11;
        }
        if (i13 > this.f10664q) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f10664q + ": " + i13).toString());
        }
        if ((Integer.MIN_VALUE & i12) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i12).toString());
        }
        AbstractC1489j.m6919H(this.f10661n, i13);
        this.f10661n.writeByte(i14 & 255);
        this.f10661n.writeByte(i15 & 255);
        this.f10661n.writeInt(Integer.MAX_VALUE & i12);
    }

    /* JADX INFO: renamed from: n */
    public final void m11932n(int i8, EnumC2478b enumC2478b, byte[] bArr) {
        AbstractC6232n.m31003e(enumC2478b, "errorCode");
        AbstractC6232n.m31003e(bArr, "debugData");
        synchronized (this) {
            try {
                if (this.f10665r) {
                    throw new IOException("closed");
                }
                if (enumC2478b.m11712f() == -1) {
                    throw new IllegalArgumentException("errorCode.httpCode == -1");
                }
                m11931m(0, bArr.length + 8, 7, 0);
                this.f10661n.writeInt(i8);
                this.f10661n.writeInt(enumC2478b.m11712f());
                if (!(bArr.length == 0)) {
                    this.f10661n.write(bArr);
                }
                this.f10661n.flush();
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m11933r(boolean z8, int i8, List list) {
        AbstractC6232n.m31003e(list, "headerBlock");
        synchronized (this) {
            try {
                if (this.f10665r) {
                    throw new IOException("closed");
                }
                this.f10666s.m11746g(list);
                long size = this.f10663p.size();
                long jMin = Math.min(this.f10664q, size);
                int i9 = size == jMin ? 4 : 0;
                if (z8) {
                    i9 |= 1;
                }
                m11931m(i8, (int) jMin, 1, i9);
                this.f10661n.mo7943K0(this.f10663p, jMin);
                if (size > jMin) {
                    m11921Z(i8, size - jMin);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final int m11934v() {
        return this.f10664q;
    }
}
