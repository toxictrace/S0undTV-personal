package p276d8;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p169S6.AbstractC2364j;
import p286e8.AbstractC6025a;
import p286e8.AbstractC6045u;
import p305g7.AbstractC6232n;
import p379o7.C6807d;

/* JADX INFO: renamed from: d8.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5920e implements InterfaceC5924g, InterfaceC5922f, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: n */
    public C5911Z f26420n;

    /* JADX INFO: renamed from: o */
    private long f26421o;

    /* JADX INFO: renamed from: d8.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: n */
        public C5920e f26422n;

        /* JADX INFO: renamed from: o */
        public boolean f26423o;

        /* JADX INFO: renamed from: p */
        private C5911Z f26424p;

        /* JADX INFO: renamed from: r */
        public byte[] f26426r;

        /* JADX INFO: renamed from: q */
        public long f26425q = -1;

        /* JADX INFO: renamed from: s */
        public int f26427s = -1;

        /* JADX INFO: renamed from: t */
        public int f26428t = -1;

        /* JADX INFO: renamed from: a */
        public final C5911Z m29759a() {
            return this.f26424p;
        }

        /* JADX INFO: renamed from: b */
        public final int m29760b() {
            long j8 = this.f26425q;
            C5920e c5920e = this.f26422n;
            AbstractC6232n.m31000b(c5920e);
            if (j8 == c5920e.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j9 = this.f26425q;
            return m29762k(j9 == -1 ? 0L : j9 + ((long) (this.f26428t - this.f26427s)));
        }

        /* JADX INFO: renamed from: c */
        public final long m29761c(long j8) {
            C5920e c5920e = this.f26422n;
            if (c5920e == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f26423o) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = c5920e.size();
            if (j8 <= size) {
                if (j8 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j8).toString());
                }
                long j9 = size - j8;
                while (j9 > 0) {
                    C5911Z c5911z = c5920e.f26420n;
                    AbstractC6232n.m31000b(c5911z);
                    C5911Z c5911z2 = c5911z.f26400g;
                    AbstractC6232n.m31000b(c5911z2);
                    int i8 = c5911z2.f26396c;
                    long j10 = i8 - c5911z2.f26395b;
                    if (j10 > j9) {
                        c5911z2.f26396c = i8 - ((int) j9);
                        break;
                    }
                    c5920e.f26420n = c5911z2.m29658b();
                    C5913a0.m29668b(c5911z2);
                    j9 -= j10;
                }
                m29763m(null);
                this.f26425q = j8;
                this.f26426r = null;
                this.f26427s = -1;
                this.f26428t = -1;
            } else if (j8 > size) {
                long j11 = j8 - size;
                boolean z8 = true;
                while (j11 > 0) {
                    C5911Z c5911zM29741e1 = c5920e.m29741e1(1);
                    int iMin = (int) Math.min(j11, 8192 - c5911zM29741e1.f26396c);
                    c5911zM29741e1.f26396c += iMin;
                    j11 -= (long) iMin;
                    if (z8) {
                        m29763m(c5911zM29741e1);
                        this.f26425q = size;
                        this.f26426r = c5911zM29741e1.f26394a;
                        int i9 = c5911zM29741e1.f26396c;
                        this.f26427s = i9 - iMin;
                        this.f26428t = i9;
                        z8 = false;
                    }
                }
            }
            c5920e.m29729S0(j8);
            return size;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f26422n == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f26422n = null;
            m29763m(null);
            this.f26425q = -1L;
            this.f26426r = null;
            this.f26427s = -1;
            this.f26428t = -1;
        }

        /* JADX INFO: renamed from: k */
        public final int m29762k(long j8) {
            C5911Z c5911zM29659c;
            C5920e c5920e = this.f26422n;
            if (c5920e == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j8 < -1 || j8 > c5920e.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j8 + " > size=" + c5920e.size());
            }
            if (j8 == -1 || j8 == c5920e.size()) {
                m29763m(null);
                this.f26425q = j8;
                this.f26426r = null;
                this.f26427s = -1;
                this.f26428t = -1;
                return -1;
            }
            long size = c5920e.size();
            C5911Z c5911zM29759a = c5920e.f26420n;
            long j9 = 0;
            if (m29759a() != null) {
                long j10 = this.f26425q;
                int i8 = this.f26427s;
                C5911Z c5911zM29759a2 = m29759a();
                AbstractC6232n.m31000b(c5911zM29759a2);
                long j11 = j10 - ((long) (i8 - c5911zM29759a2.f26395b));
                if (j11 > j8) {
                    c5911zM29659c = c5911zM29759a;
                    c5911zM29759a = m29759a();
                    size = j11;
                } else {
                    c5911zM29659c = m29759a();
                    j9 = j11;
                }
            } else {
                c5911zM29659c = c5911zM29759a;
            }
            if (size - j8 > j8 - j9) {
                while (true) {
                    AbstractC6232n.m31000b(c5911zM29659c);
                    int i9 = c5911zM29659c.f26396c;
                    int i10 = c5911zM29659c.f26395b;
                    if (j8 < ((long) (i9 - i10)) + j9) {
                        break;
                    }
                    j9 += (long) (i9 - i10);
                    c5911zM29659c = c5911zM29659c.f26399f;
                }
            } else {
                while (size > j8) {
                    AbstractC6232n.m31000b(c5911zM29759a);
                    c5911zM29759a = c5911zM29759a.f26400g;
                    AbstractC6232n.m31000b(c5911zM29759a);
                    size -= (long) (c5911zM29759a.f26396c - c5911zM29759a.f26395b);
                }
                j9 = size;
                c5911zM29659c = c5911zM29759a;
            }
            if (this.f26423o) {
                AbstractC6232n.m31000b(c5911zM29659c);
                if (c5911zM29659c.f26397d) {
                    C5911Z c5911zM29662f = c5911zM29659c.m29662f();
                    if (c5920e.f26420n == c5911zM29659c) {
                        c5920e.f26420n = c5911zM29662f;
                    }
                    c5911zM29659c = c5911zM29659c.m29659c(c5911zM29662f);
                    C5911Z c5911z = c5911zM29659c.f26400g;
                    AbstractC6232n.m31000b(c5911z);
                    c5911z.m29658b();
                }
            }
            m29763m(c5911zM29659c);
            this.f26425q = j8;
            AbstractC6232n.m31000b(c5911zM29659c);
            this.f26426r = c5911zM29659c.f26394a;
            int i11 = c5911zM29659c.f26395b + ((int) (j8 - j9));
            this.f26427s = i11;
            int i12 = c5911zM29659c.f26396c;
            this.f26428t = i12;
            return i12 - i11;
        }

        /* JADX INFO: renamed from: m */
        public final void m29763m(C5911Z c5911z) {
            this.f26424p = c5911z;
        }
    }

    /* JADX INFO: renamed from: d8.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return C5920e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i8) {
            C5920e.this.writeByte(i8);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i8, int i9) {
            AbstractC6232n.m31003e(bArr, "data");
            C5920e.this.write(bArr, i8, i9);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static /* synthetic */ a m29719A0(C5920e c5920e, a aVar, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            aVar = new a();
        }
        return c5920e.m29758y0(aVar);
    }

    /* JADX INFO: renamed from: q1 */
    public static /* synthetic */ C5920e m29720q1(C5920e c5920e, OutputStream outputStream, long j8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            j8 = c5920e.f26421o;
        }
        return c5920e.m29754p1(outputStream, j8);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: B0 */
    public boolean mo29632B0(long j8) {
        return this.f26421o >= j8;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: C0 */
    public void mo29633C0(C5920e c5920e, long j8) throws EOFException {
        AbstractC6232n.m31003e(c5920e, "sink");
        if (size() >= j8) {
            c5920e.mo7943K0(this, j8);
        } else {
            c5920e.mo7943K0(this, size());
            throw new EOFException();
        }
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: D */
    public long mo29634D(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        return m29734Z(c5926h, 0L);
    }

    /* JADX INFO: renamed from: D0 */
    public byte[] m29721D0() {
        return m29722F0(size());
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: E0 */
    public String mo29635E0() {
        return mo29645a0(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: F0 */
    public byte[] m29722F0(long j8) throws EOFException {
        if (j8 < 0 || j8 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j8).toString());
        }
        if (size() < j8) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j8];
        readFully(bArr);
        return bArr;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: G0 */
    public int mo29636G0() {
        return AbstractC5914b.m29672c(readInt());
    }

    /* JADX INFO: renamed from: H0 */
    public C5926h m29723H0() {
        return mo29656y(size());
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: I0 */
    public int mo29637I0(C5903Q c5903q) throws EOFException {
        AbstractC6232n.m31003e(c5903q, "options");
        int iM30421j = AbstractC6025a.m30421j(this, c5903q, false, 2, null);
        if (iM30421j == -1) {
            return -1;
        }
        skip(c5903q.m29588m()[iM30421j].size());
        return iM30421j;
    }

    /* JADX INFO: renamed from: J */
    public final C5920e m29724J() {
        C5920e c5920e = new C5920e();
        if (size() == 0) {
            return c5920e;
        }
        C5911Z c5911z = this.f26420n;
        AbstractC6232n.m31000b(c5911z);
        C5911Z c5911zM29660d = c5911z.m29660d();
        c5920e.f26420n = c5911zM29660d;
        c5911zM29660d.f26400g = c5911zM29660d;
        c5911zM29660d.f26399f = c5911zM29660d;
        for (C5911Z c5911z2 = c5911z.f26399f; c5911z2 != c5911z; c5911z2 = c5911z2.f26399f) {
            C5911Z c5911z3 = c5911zM29660d.f26400g;
            AbstractC6232n.m31000b(c5911z3);
            AbstractC6232n.m31000b(c5911z2);
            c5911z3.m29659c(c5911z2.m29660d());
        }
        c5920e.m29729S0(size());
        return c5920e;
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: K0 */
    public void mo7943K0(C5920e c5920e, long j8) {
        C5911Z c5911z;
        AbstractC6232n.m31003e(c5920e, "source");
        if (c5920e == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC5914b.m29671b(c5920e.size(), 0L, j8);
        while (j8 > 0) {
            C5911Z c5911z2 = c5920e.f26420n;
            AbstractC6232n.m31000b(c5911z2);
            int i8 = c5911z2.f26396c;
            C5911Z c5911z3 = c5920e.f26420n;
            AbstractC6232n.m31000b(c5911z3);
            if (j8 < i8 - c5911z3.f26395b) {
                C5911Z c5911z4 = this.f26420n;
                if (c5911z4 != null) {
                    AbstractC6232n.m31000b(c5911z4);
                    c5911z = c5911z4.f26400g;
                } else {
                    c5911z = null;
                }
                if (c5911z != null && c5911z.f26398e) {
                    if ((((long) c5911z.f26396c) + j8) - ((long) (c5911z.f26397d ? 0 : c5911z.f26395b)) <= 8192) {
                        C5911Z c5911z5 = c5920e.f26420n;
                        AbstractC6232n.m31000b(c5911z5);
                        c5911z5.m29663g(c5911z, (int) j8);
                        c5920e.m29729S0(c5920e.size() - j8);
                        m29729S0(size() + j8);
                        return;
                    }
                }
                C5911Z c5911z6 = c5920e.f26420n;
                AbstractC6232n.m31000b(c5911z6);
                c5920e.f26420n = c5911z6.m29661e((int) j8);
            }
            C5911Z c5911z7 = c5920e.f26420n;
            AbstractC6232n.m31000b(c5911z7);
            long j9 = c5911z7.f26396c - c5911z7.f26395b;
            c5920e.f26420n = c5911z7.m29658b();
            C5911Z c5911z8 = this.f26420n;
            if (c5911z8 == null) {
                this.f26420n = c5911z7;
                c5911z7.f26400g = c5911z7;
                c5911z7.f26399f = c5911z7;
            } else {
                AbstractC6232n.m31000b(c5911z8);
                C5911Z c5911z9 = c5911z8.f26400g;
                AbstractC6232n.m31000b(c5911z9);
                c5911z9.m29659c(c5911z7).m29657a();
            }
            c5920e.m29729S0(c5920e.size() - j9);
            m29729S0(size() + j9);
            j8 -= j9;
        }
    }

    /* JADX INFO: renamed from: L0 */
    public String m29725L0(long j8, Charset charset) throws EOFException {
        AbstractC6232n.m31003e(charset, "charset");
        if (j8 < 0 || j8 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j8).toString());
        }
        if (this.f26421o < j8) {
            throw new EOFException();
        }
        if (j8 == 0) {
            return "";
        }
        C5911Z c5911z = this.f26420n;
        AbstractC6232n.m31000b(c5911z);
        int i8 = c5911z.f26395b;
        if (((long) i8) + j8 > c5911z.f26396c) {
            return new String(m29722F0(j8), charset);
        }
        int i9 = (int) j8;
        String str = new String(c5911z.f26394a, i8, i9, charset);
        int i10 = c5911z.f26395b + i9;
        c5911z.f26395b = i10;
        this.f26421o -= j8;
        if (i10 == c5911z.f26396c) {
            this.f26420n = c5911z.m29658b();
            C5913a0.m29668b(c5911z);
        }
        return str;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: M */
    public boolean mo29638M() {
        return this.f26421o == 0;
    }

    /* JADX INFO: renamed from: M0 */
    public String m29726M0() {
        return m29725L0(this.f26421o, C6807d.f29674b);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: N0 */
    public short mo29639N0() {
        return AbstractC5914b.m29674e(readShort());
    }

    /* JADX INFO: renamed from: O */
    public final C5920e m29727O(C5920e c5920e, long j8, long j9) {
        AbstractC6232n.m31003e(c5920e, "out");
        long j10 = j8;
        AbstractC5914b.m29671b(size(), j10, j9);
        if (j9 != 0) {
            c5920e.m29729S0(c5920e.size() + j9);
            C5911Z c5911z = this.f26420n;
            while (true) {
                AbstractC6232n.m31000b(c5911z);
                int i8 = c5911z.f26396c;
                int i9 = c5911z.f26395b;
                if (j10 < i8 - i9) {
                    break;
                }
                j10 -= (long) (i8 - i9);
                c5911z = c5911z.f26399f;
            }
            C5911Z c5911z2 = c5911z;
            long j11 = j9;
            while (j11 > 0) {
                AbstractC6232n.m31000b(c5911z2);
                C5911Z c5911zM29660d = c5911z2.m29660d();
                int i10 = c5911zM29660d.f26395b + ((int) j10);
                c5911zM29660d.f26395b = i10;
                c5911zM29660d.f26396c = Math.min(i10 + ((int) j11), c5911zM29660d.f26396c);
                C5911Z c5911z3 = c5920e.f26420n;
                if (c5911z3 == null) {
                    c5911zM29660d.f26400g = c5911zM29660d;
                    c5911zM29660d.f26399f = c5911zM29660d;
                    c5920e.f26420n = c5911zM29660d;
                } else {
                    AbstractC6232n.m31000b(c5911z3);
                    C5911Z c5911z4 = c5911z3.f26400g;
                    AbstractC6232n.m31000b(c5911z4);
                    c5911z4.m29659c(c5911zM29660d);
                }
                j11 -= (long) (c5911zM29660d.f26396c - c5911zM29660d.f26395b);
                c5911z2 = c5911z2.f26399f;
                j10 = 0;
            }
        }
        return this;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: O0 */
    public long mo29640O0(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "targetBytes");
        return m29739d0(c5926h, 0L);
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: P */
    public long mo29624P(InterfaceC5921e0 interfaceC5921e0) {
        AbstractC6232n.m31003e(interfaceC5921e0, "source");
        long j8 = 0;
        while (true) {
            long jMo6870p = interfaceC5921e0.mo6870p(this, 8192L);
            if (jMo6870p == -1) {
                return j8;
            }
            j8 += jMo6870p;
        }
    }

    /* JADX INFO: renamed from: P0 */
    public int m29728P0() throws EOFException {
        int i8;
        int i9;
        int i10;
        if (size() == 0) {
            throw new EOFException();
        }
        byte bM29732X = m29732X(0L);
        if ((bM29732X & 128) == 0) {
            i8 = bM29732X & 127;
            i10 = 0;
            i9 = 1;
        } else if ((bM29732X & 224) == 192) {
            i8 = bM29732X & 31;
            i9 = 2;
            i10 = 128;
        } else if ((bM29732X & 240) == 224) {
            i8 = bM29732X & 15;
            i9 = 3;
            i10 = 2048;
        } else {
            if ((bM29732X & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i8 = bM29732X & 7;
            i9 = 4;
            i10 = 65536;
        }
        long j8 = i9;
        if (size() < j8) {
            throw new EOFException("size < " + i9 + ": " + size() + " (to read code point prefixed 0x" + AbstractC5914b.m29675f(bM29732X) + ')');
        }
        for (int i11 = 1; i11 < i9; i11++) {
            long j9 = i11;
            byte bM29732X2 = m29732X(j9);
            if ((bM29732X2 & 192) != 128) {
                skip(j9);
                return 65533;
            }
            i8 = (i8 << 6) | (bM29732X2 & 63);
        }
        skip(j8);
        if (i8 > 1114111) {
            return 65533;
        }
        if ((55296 > i8 || i8 >= 57344) && i8 >= i10) {
            return i8;
        }
        return 65533;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: R0 */
    public long mo29641R0() {
        return AbstractC5914b.m29673d(readLong());
    }

    /* JADX INFO: renamed from: S0 */
    public final void m29729S0(long j8) {
        this.f26421o = j8;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: U */
    public long mo29642U() throws EOFException {
        long j8;
        byte b9;
        long j9 = 0;
        if (size() == 0) {
            throw new EOFException();
        }
        int i8 = 0;
        boolean z8 = false;
        long j10 = 0;
        long j11 = -7;
        boolean z9 = false;
        loop0: while (true) {
            C5911Z c5911z = this.f26420n;
            AbstractC6232n.m31000b(c5911z);
            byte[] bArr = c5911z.f26394a;
            int i9 = c5911z.f26395b;
            int i10 = c5911z.f26396c;
            while (true) {
                if (i9 >= i10) {
                    j8 = j9;
                    break;
                }
                b9 = bArr[i9];
                if (b9 >= 48 && b9 <= 57) {
                    int i11 = 48 - b9;
                    if (j10 < -922337203685477580L) {
                        break loop0;
                    }
                    j8 = j9;
                    if (j10 == -922337203685477580L && i11 < j11) {
                        break loop0;
                    }
                    j10 = (j10 * 10) + ((long) i11);
                } else {
                    j8 = j9;
                    if (b9 != 45 || i8 != 0) {
                        z9 = true;
                        break;
                    }
                    j11--;
                    z8 = true;
                }
                i9++;
                i8++;
                j9 = j8;
            }
            if (i9 == i10) {
                this.f26420n = c5911z.m29658b();
                C5913a0.m29668b(c5911z);
            } else {
                c5911z.f26395b = i9;
            }
            if (z9 || this.f26420n == null) {
                m29729S0(size() - ((long) i8));
                if (i8 >= (z8 ? 2 : 1)) {
                    return z8 ? j10 : -j10;
                }
                if (size() == j8) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z8 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + AbstractC5914b.m29675f(m29732X(j8)));
            }
            j9 = j8;
        }
        C5920e c5920eWriteByte = new C5920e().mo29626X0(j10).writeByte(b9);
        if (!z8) {
            c5920eWriteByte.readByte();
        }
        throw new NumberFormatException("Number too large: " + c5920eWriteByte.m29726M0());
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: V0 */
    public void mo29643V0(long j8) throws EOFException {
        if (this.f26421o < j8) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: W0 */
    public final C5926h m29731W0() {
        if (size() <= 2147483647L) {
            return m29740d1((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    /* JADX INFO: renamed from: X */
    public final byte m29732X(long j8) {
        AbstractC5914b.m29671b(size(), j8, 1L);
        C5911Z c5911z = this.f26420n;
        if (c5911z == null) {
            AbstractC6232n.m31000b(null);
            throw null;
        }
        if (size() - j8 < j8) {
            long size = size();
            while (size > j8) {
                c5911z = c5911z.f26400g;
                AbstractC6232n.m31000b(c5911z);
                size -= (long) (c5911z.f26396c - c5911z.f26395b);
            }
            AbstractC6232n.m31000b(c5911z);
            return c5911z.f26394a[(int) ((((long) c5911z.f26395b) + j8) - size)];
        }
        long j9 = 0;
        while (true) {
            long j10 = ((long) (c5911z.f26396c - c5911z.f26395b)) + j9;
            if (j10 > j8) {
                AbstractC6232n.m31000b(c5911z);
                return c5911z.f26394a[(int) ((((long) c5911z.f26395b) + j8) - j9)];
            }
            c5911z = c5911z.f26399f;
            AbstractC6232n.m31000b(c5911z);
            j9 = j10;
        }
    }

    /* JADX INFO: renamed from: Y */
    public long m29733Y(byte b9, long j8, long j9) {
        C5911Z c5911z;
        int i8;
        long size = 0;
        if (0 > j8 || j8 > j9) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j8 + " toIndex=" + j9).toString());
        }
        if (j9 > size()) {
            j9 = size();
        }
        if (j8 == j9 || (c5911z = this.f26420n) == null) {
            return -1L;
        }
        if (size() - j8 < j8) {
            size = size();
            while (size > j8) {
                c5911z = c5911z.f26400g;
                AbstractC6232n.m31000b(c5911z);
                size -= (long) (c5911z.f26396c - c5911z.f26395b);
            }
            while (size < j9) {
                byte[] bArr = c5911z.f26394a;
                int iMin = (int) Math.min(c5911z.f26396c, (((long) c5911z.f26395b) + j9) - size);
                i8 = (int) ((((long) c5911z.f26395b) + j8) - size);
                while (i8 < iMin) {
                    if (bArr[i8] != b9) {
                        i8++;
                    }
                }
                size += (long) (c5911z.f26396c - c5911z.f26395b);
                c5911z = c5911z.f26399f;
                AbstractC6232n.m31000b(c5911z);
                j8 = size;
            }
            return -1L;
        }
        while (true) {
            long j10 = ((long) (c5911z.f26396c - c5911z.f26395b)) + size;
            if (j10 > j8) {
                break;
            }
            c5911z = c5911z.f26399f;
            AbstractC6232n.m31000b(c5911z);
            size = j10;
        }
        while (size < j9) {
            byte[] bArr2 = c5911z.f26394a;
            int iMin2 = (int) Math.min(c5911z.f26396c, (((long) c5911z.f26395b) + j9) - size);
            i8 = (int) ((((long) c5911z.f26395b) + j8) - size);
            while (i8 < iMin2) {
                if (bArr2[i8] != b9) {
                    i8++;
                }
            }
            size += (long) (c5911z.f26396c - c5911z.f26395b);
            c5911z = c5911z.f26399f;
            AbstractC6232n.m31000b(c5911z);
            j8 = size;
        }
        return -1L;
        return ((long) (i8 - c5911z.f26395b)) + size;
    }

    /* JADX INFO: renamed from: Z */
    public long m29734Z(C5926h c5926h, long j8) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        return m29738c0(c5926h, j8, Long.MAX_VALUE);
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: Z0 */
    public OutputStream mo29627Z0() {
        return new c();
    }

    /* JADX INFO: renamed from: a */
    public final void m29735a() throws EOFException {
        skip(size());
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: a0 */
    public String mo29645a0(long j8) throws EOFException {
        if (j8 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j8).toString());
        }
        long j9 = j8 != Long.MAX_VALUE ? j8 + 1 : Long.MAX_VALUE;
        long jM29733Y = m29733Y((byte) 10, 0L, j9);
        if (jM29733Y != -1) {
            return AbstractC6025a.m30419h(this, jM29733Y);
        }
        if (j9 < size() && m29732X(j9 - 1) == 13 && m29732X(j9) == 10) {
            return AbstractC6025a.m30419h(this, j9);
        }
        C5920e c5920e = new C5920e();
        m29727O(c5920e, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j8) + " content=" + c5920e.m29723H0().mo29690s() + (char) 8230);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: a1 */
    public long mo29646a1() throws EOFException {
        int i8;
        if (size() == 0) {
            throw new EOFException();
        }
        int i9 = 0;
        boolean z8 = false;
        long j8 = 0;
        do {
            C5911Z c5911z = this.f26420n;
            AbstractC6232n.m31000b(c5911z);
            byte[] bArr = c5911z.f26394a;
            int i10 = c5911z.f26395b;
            int i11 = c5911z.f26396c;
            while (i10 < i11) {
                byte b9 = bArr[i10];
                if (b9 >= 48 && b9 <= 57) {
                    i8 = b9 - 48;
                } else if (b9 >= 97 && b9 <= 102) {
                    i8 = b9 - 87;
                } else {
                    if (b9 < 65 || b9 > 70) {
                        if (i9 != 0) {
                            z8 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + AbstractC5914b.m29675f(b9));
                    }
                    i8 = b9 - 55;
                }
                if (((-1152921504606846976L) & j8) != 0) {
                    throw new NumberFormatException("Number too large: " + new C5920e().mo29631w0(j8).writeByte(b9).m29726M0());
                }
                j8 = (j8 << 4) | ((long) i8);
                i10++;
                i9++;
            }
            if (i10 == i11) {
                this.f26420n = c5911z.m29658b();
                C5913a0.m29668b(c5911z);
            } else {
                c5911z.f26395b = i10;
            }
            if (z8) {
                break;
            }
        } while (this.f26420n != null);
        m29729S0(size() - ((long) i9));
        return j8;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5920e clone() {
        return m29724J();
    }

    /* JADX INFO: renamed from: c */
    public final long m29737c() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        C5911Z c5911z = this.f26420n;
        AbstractC6232n.m31000b(c5911z);
        C5911Z c5911z2 = c5911z.f26400g;
        AbstractC6232n.m31000b(c5911z2);
        int i8 = c5911z2.f26396c;
        return (i8 >= 8192 || !c5911z2.f26398e) ? size : size - ((long) (i8 - c5911z2.f26395b));
    }

    /* JADX INFO: renamed from: c0 */
    public long m29738c0(C5926h c5926h, long j8, long j9) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        return AbstractC6025a.m30414c(this, c5926h, j8, j9, 0, 0, 24, null);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: c1 */
    public InputStream mo29649c1() {
        return new b();
    }

    /* JADX INFO: renamed from: d0 */
    public long m29739d0(C5926h c5926h, long j8) {
        int i8;
        int i9;
        AbstractC6232n.m31003e(c5926h, "targetBytes");
        long size = 0;
        if (j8 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j8).toString());
        }
        C5911Z c5911z = this.f26420n;
        if (c5911z == null) {
            return -1L;
        }
        if (size() - j8 < j8) {
            size = size();
            while (size > j8) {
                c5911z = c5911z.f26400g;
                AbstractC6232n.m31000b(c5911z);
                size -= (long) (c5911z.f26396c - c5911z.f26395b);
            }
            if (c5926h.size() == 2) {
                byte bM29788n = c5926h.m29788n(0);
                byte bM29788n2 = c5926h.m29788n(1);
                while (size < size()) {
                    byte[] bArr = c5911z.f26394a;
                    i8 = (int) ((((long) c5911z.f26395b) + j8) - size);
                    int i10 = c5911z.f26396c;
                    while (true) {
                        if (i8 >= i10) {
                            size += (long) (c5911z.f26396c - c5911z.f26395b);
                            c5911z = c5911z.f26399f;
                            AbstractC6232n.m31000b(c5911z);
                            j8 = size;
                        } else {
                            byte b9 = bArr[i8];
                            if (b9 == bM29788n || b9 == bM29788n2) {
                                i9 = c5911z.f26395b;
                            } else {
                                i8++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrMo29692w = c5926h.mo29692w();
                while (size < size()) {
                    byte[] bArr2 = c5911z.f26394a;
                    i8 = (int) ((((long) c5911z.f26395b) + j8) - size);
                    int i11 = c5911z.f26396c;
                    while (true) {
                        if (i8 < i11) {
                            byte b10 = bArr2[i8];
                            int length = bArrMo29692w.length;
                            int i12 = 0;
                            while (true) {
                                if (i12 >= length) {
                                    i8++;
                                } else if (b10 == bArrMo29692w[i12]) {
                                    i9 = c5911z.f26395b;
                                } else {
                                    i12++;
                                }
                            }
                        } else {
                            size += (long) (c5911z.f26396c - c5911z.f26395b);
                            c5911z = c5911z.f26399f;
                            AbstractC6232n.m31000b(c5911z);
                            j8 = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j9 = ((long) (c5911z.f26396c - c5911z.f26395b)) + size;
            if (j9 > j8) {
                break;
            }
            c5911z = c5911z.f26399f;
            AbstractC6232n.m31000b(c5911z);
            size = j9;
        }
        if (c5926h.size() == 2) {
            byte bM29788n3 = c5926h.m29788n(0);
            byte bM29788n4 = c5926h.m29788n(1);
            while (size < size()) {
                byte[] bArr3 = c5911z.f26394a;
                i8 = (int) ((((long) c5911z.f26395b) + j8) - size);
                int i13 = c5911z.f26396c;
                while (true) {
                    if (i8 >= i13) {
                        size += (long) (c5911z.f26396c - c5911z.f26395b);
                        c5911z = c5911z.f26399f;
                        AbstractC6232n.m31000b(c5911z);
                        j8 = size;
                    } else {
                        byte b11 = bArr3[i8];
                        if (b11 == bM29788n3 || b11 == bM29788n4) {
                            i9 = c5911z.f26395b;
                        } else {
                            i8++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrMo29692w2 = c5926h.mo29692w();
            while (size < size()) {
                byte[] bArr4 = c5911z.f26394a;
                i8 = (int) ((((long) c5911z.f26395b) + j8) - size);
                int i14 = c5911z.f26396c;
                while (true) {
                    if (i8 < i14) {
                        byte b12 = bArr4[i8];
                        int length2 = bArrMo29692w2.length;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= length2) {
                                i8++;
                            } else if (b12 == bArrMo29692w2[i15]) {
                                i9 = c5911z.f26395b;
                            } else {
                                i15++;
                            }
                        }
                    } else {
                        size += (long) (c5911z.f26396c - c5911z.f26395b);
                        c5911z = c5911z.f26399f;
                        AbstractC6232n.m31000b(c5911z);
                        j8 = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i8 - i9)) + size;
    }

    /* JADX INFO: renamed from: d1 */
    public final C5926h m29740d1(int i8) {
        if (i8 == 0) {
            return C5926h.f26437r;
        }
        AbstractC5914b.m29671b(size(), 0L, i8);
        C5911Z c5911z = this.f26420n;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i8) {
            AbstractC6232n.m31000b(c5911z);
            int i12 = c5911z.f26396c;
            int i13 = c5911z.f26395b;
            if (i12 == i13) {
                throw new AssertionError("s.limit == s.pos");
            }
            i10 += i12 - i13;
            i11++;
            c5911z = c5911z.f26399f;
        }
        byte[][] bArr = new byte[i11][];
        int[] iArr = new int[i11 * 2];
        C5911Z c5911z2 = this.f26420n;
        int i14 = 0;
        while (i9 < i8) {
            AbstractC6232n.m31000b(c5911z2);
            bArr[i14] = c5911z2.f26394a;
            i9 += c5911z2.f26396c - c5911z2.f26395b;
            iArr[i14] = Math.min(i9, i8);
            iArr[i14 + i11] = c5911z2.f26395b;
            c5911z2.f26397d = true;
            i14++;
            c5911z2 = c5911z2.f26399f;
        }
        return new C5915b0(bArr, iArr);
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo6869e() {
        return C5923f0.f26432e;
    }

    /* JADX INFO: renamed from: e1 */
    public final C5911Z m29741e1(int i8) {
        if (i8 < 1 || i8 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C5911Z c5911z = this.f26420n;
        if (c5911z != null) {
            AbstractC6232n.m31000b(c5911z);
            C5911Z c5911z2 = c5911z.f26400g;
            AbstractC6232n.m31000b(c5911z2);
            return (c5911z2.f26396c + i8 > 8192 || !c5911z2.f26398e) ? c5911z2.m29659c(C5913a0.m29669c()) : c5911z2;
        }
        C5911Z c5911zM29669c = C5913a0.m29669c();
        this.f26420n = c5911zM29669c;
        c5911zM29669c.f26400g = c5911zM29669c;
        c5911zM29669c.f26399f = c5911zM29669c;
        return c5911zM29669c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5920e)) {
            return false;
        }
        C5920e c5920e = (C5920e) obj;
        if (size() != c5920e.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        C5911Z c5911z = this.f26420n;
        AbstractC6232n.m31000b(c5911z);
        C5911Z c5911z2 = c5920e.f26420n;
        AbstractC6232n.m31000b(c5911z2);
        int i8 = c5911z.f26395b;
        int i9 = c5911z2.f26395b;
        long j8 = 0;
        while (j8 < size()) {
            long jMin = Math.min(c5911z.f26396c - i8, c5911z2.f26396c - i9);
            long j9 = 0;
            while (j9 < jMin) {
                int i10 = i8 + 1;
                int i11 = i9 + 1;
                if (c5911z.f26394a[i8] != c5911z2.f26394a[i9]) {
                    return false;
                }
                j9++;
                i8 = i10;
                i9 = i11;
            }
            if (i8 == c5911z.f26396c) {
                c5911z = c5911z.f26399f;
                AbstractC6232n.m31000b(c5911z);
                i8 = c5911z.f26395b;
            }
            if (i9 == c5911z2.f26396c) {
                c5911z2 = c5911z2.f26399f;
                AbstractC6232n.m31000b(c5911z2);
                i9 = c5911z2.f26395b;
            }
            j8 += jMin;
        }
        return true;
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public C5920e mo29623N(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "byteString");
        c5926h.mo29684P(this, 0, c5926h.size());
        return this;
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public C5920e write(byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C5920e write(byte[] bArr, int i8, int i9) {
        AbstractC6232n.m31003e(bArr, "source");
        long j8 = i9;
        AbstractC5914b.m29671b(bArr.length, i8, j8);
        int i10 = i9 + i8;
        while (i8 < i10) {
            C5911Z c5911zM29741e1 = m29741e1(1);
            int iMin = Math.min(i10 - i8, 8192 - c5911zM29741e1.f26396c);
            int i11 = i8 + iMin;
            AbstractC2364j.m10983f(bArr, c5911zM29741e1.f26394a, c5911zM29741e1.f26396c, i8, i11);
            c5911zM29741e1.f26396c += iMin;
            i8 = i11;
        }
        m29729S0(size() + j8);
        return this;
    }

    public int hashCode() {
        C5911Z c5911z = this.f26420n;
        if (c5911z == null) {
            return 0;
        }
        int i8 = 1;
        do {
            int i9 = c5911z.f26396c;
            for (int i10 = c5911z.f26395b; i10 < i9; i10++) {
                i8 = (i8 * 31) + c5911z.f26394a[i10];
            }
            c5911z = c5911z.f26399f;
            AbstractC6232n.m31000b(c5911z);
        } while (c5911z != this.f26420n);
        return i8;
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public C5920e writeByte(int i8) {
        C5911Z c5911zM29741e1 = m29741e1(1);
        byte[] bArr = c5911zM29741e1.f26394a;
        int i9 = c5911zM29741e1.f26396c;
        c5911zM29741e1.f26396c = i9 + 1;
        bArr[i9] = (byte) i8;
        m29729S0(size() + 1);
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public C5920e mo29626X0(long j8) {
        boolean z8;
        if (j8 == 0) {
            return writeByte(48);
        }
        if (j8 < 0) {
            j8 = -j8;
            if (j8 < 0) {
                return mo29629m0("-9223372036854775808");
            }
            z8 = true;
        } else {
            z8 = false;
        }
        int iM30416e = AbstractC6025a.m30416e(j8);
        if (z8) {
            iM30416e++;
        }
        C5911Z c5911zM29741e1 = m29741e1(iM30416e);
        byte[] bArr = c5911zM29741e1.f26394a;
        int i8 = c5911zM29741e1.f26396c + iM30416e;
        while (j8 != 0) {
            long j9 = 10;
            i8--;
            bArr[i8] = AbstractC6025a.m30417f()[(int) (j8 % j9)];
            j8 /= j9;
        }
        if (z8) {
            bArr[i8 - 1] = 45;
        }
        c5911zM29741e1.f26396c += iM30416e;
        m29729S0(size() + ((long) iM30416e));
        return this;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m29747k0(long j8, C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        return m29751n0(j8, c5926h, 0, c5926h.size());
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public C5920e mo29631w0(long j8) {
        if (j8 == 0) {
            return writeByte(48);
        }
        long j9 = (j8 >>> 1) | j8;
        long j10 = j9 | (j9 >>> 2);
        long j11 = j10 | (j10 >>> 4);
        long j12 = j11 | (j11 >>> 8);
        long j13 = j12 | (j12 >>> 16);
        long j14 = j13 | (j13 >>> 32);
        long j15 = j14 - ((j14 >>> 1) & 6148914691236517205L);
        long j16 = ((j15 >>> 2) & 3689348814741910323L) + (j15 & 3689348814741910323L);
        long j17 = ((j16 >>> 4) + j16) & 1085102592571150095L;
        long j18 = j17 + (j17 >>> 8);
        long j19 = j18 + (j18 >>> 16);
        int i8 = (int) ((((j19 & 63) + ((j19 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C5911Z c5911zM29741e1 = m29741e1(i8);
        byte[] bArr = c5911zM29741e1.f26394a;
        int i9 = c5911zM29741e1.f26396c;
        for (int i10 = (i9 + i8) - 1; i10 >= i9; i10--) {
            bArr[i10] = AbstractC6025a.m30417f()[(int) (15 & j8)];
            j8 >>>= 4;
        }
        c5911zM29741e1.f26396c += i8;
        m29729S0(size() + ((long) i8));
        return this;
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public C5920e writeInt(int i8) {
        C5911Z c5911zM29741e1 = m29741e1(4);
        byte[] bArr = c5911zM29741e1.f26394a;
        int i9 = c5911zM29741e1.f26396c;
        bArr[i9] = (byte) ((i8 >>> 24) & 255);
        bArr[i9 + 1] = (byte) ((i8 >>> 16) & 255);
        bArr[i9 + 2] = (byte) ((i8 >>> 8) & 255);
        bArr[i9 + 3] = (byte) (i8 & 255);
        c5911zM29741e1.f26396c = i9 + 4;
        m29729S0(size() + 4);
        return this;
    }

    /* JADX INFO: renamed from: m1 */
    public C5920e m29750m1(long j8) {
        C5911Z c5911zM29741e1 = m29741e1(8);
        byte[] bArr = c5911zM29741e1.f26394a;
        int i8 = c5911zM29741e1.f26396c;
        bArr[i8] = (byte) ((j8 >>> 56) & 255);
        bArr[i8 + 1] = (byte) ((j8 >>> 48) & 255);
        bArr[i8 + 2] = (byte) ((j8 >>> 40) & 255);
        bArr[i8 + 3] = (byte) ((j8 >>> 32) & 255);
        bArr[i8 + 4] = (byte) ((j8 >>> 24) & 255);
        bArr[i8 + 5] = (byte) ((j8 >>> 16) & 255);
        bArr[i8 + 6] = (byte) ((j8 >>> 8) & 255);
        bArr[i8 + 7] = (byte) (j8 & 255);
        c5911zM29741e1.f26396c = i8 + 8;
        m29729S0(size() + 8);
        return this;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m29751n0(long j8, C5926h c5926h, int i8, int i9) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        return i9 >= 0 && j8 >= 0 && ((long) i9) + j8 <= size() && i8 >= 0 && i8 + i9 <= c5926h.size() && (i9 == 0 || AbstractC6025a.m30413b(this, c5926h, j8, j8 + 1, i8, i9) != -1);
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public C5920e writeShort(int i8) {
        C5911Z c5911zM29741e1 = m29741e1(2);
        byte[] bArr = c5911zM29741e1.f26394a;
        int i9 = c5911zM29741e1.f26396c;
        bArr[i9] = (byte) ((i8 >>> 8) & 255);
        bArr[i9 + 1] = (byte) (i8 & 255);
        c5911zM29741e1.f26396c = i9 + 2;
        m29729S0(size() + 2);
        return this;
    }

    /* JADX INFO: renamed from: o1 */
    public C5920e m29753o1(String str, int i8, int i9, Charset charset) {
        AbstractC6232n.m31003e(str, "string");
        AbstractC6232n.m31003e(charset, "charset");
        if (i8 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i8).toString());
        }
        if (i9 < i8) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i9 + " < " + i8).toString());
        }
        if (i9 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i9 + " > " + str.length()).toString());
        }
        if (AbstractC6232n.m30999a(charset, C6807d.f29674b)) {
            return mo29630v0(str, i8, i9);
        }
        String strSubstring = str.substring(i8, i9);
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        AbstractC6232n.m31002d(bytes, "getBytes(...)");
        return write(bytes, 0, bytes.length);
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    public long mo6870p(C5920e c5920e, long j8) {
        AbstractC6232n.m31003e(c5920e, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j8 > size()) {
            j8 = size();
        }
        c5920e.mo7943K0(this, j8);
        return j8;
    }

    /* JADX INFO: renamed from: p1 */
    public final C5920e m29754p1(OutputStream outputStream, long j8) throws IOException {
        AbstractC6232n.m31003e(outputStream, "out");
        AbstractC5914b.m29671b(this.f26421o, 0L, j8);
        C5911Z c5911z = this.f26420n;
        long j9 = j8;
        while (j9 > 0) {
            AbstractC6232n.m31000b(c5911z);
            int iMin = (int) Math.min(j9, c5911z.f26396c - c5911z.f26395b);
            outputStream.write(c5911z.f26394a, c5911z.f26395b, iMin);
            int i8 = c5911z.f26395b + iMin;
            c5911z.f26395b = i8;
            long j10 = iMin;
            this.f26421o -= j10;
            j9 -= j10;
            if (i8 == c5911z.f26396c) {
                C5911Z c5911zM29658b = c5911z.m29658b();
                this.f26420n = c5911zM29658b;
                C5913a0.m29668b(c5911z);
                c5911z = c5911zM29658b;
            }
        }
        return this;
    }

    @Override // p276d8.InterfaceC5924g
    public InterfaceC5924g peek() {
        return AbstractC5900N.m29563c(new C5907V(this));
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C5920e mo29629m0(String str) {
        AbstractC6232n.m31003e(str, "string");
        return mo29630v0(str, 0, str.length());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        AbstractC6232n.m31003e(byteBuffer, "sink");
        C5911Z c5911z = this.f26420n;
        if (c5911z == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c5911z.f26396c - c5911z.f26395b);
        byteBuffer.put(c5911z.f26394a, c5911z.f26395b, iMin);
        int i8 = c5911z.f26395b + iMin;
        c5911z.f26395b = i8;
        this.f26421o -= (long) iMin;
        if (i8 == c5911z.f26396c) {
            this.f26420n = c5911z.m29658b();
            C5913a0.m29668b(c5911z);
        }
        return iMin;
    }

    @Override // p276d8.InterfaceC5924g
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        C5911Z c5911z = this.f26420n;
        AbstractC6232n.m31000b(c5911z);
        int i8 = c5911z.f26395b;
        int i9 = c5911z.f26396c;
        int i10 = i8 + 1;
        byte b9 = c5911z.f26394a[i8];
        m29729S0(size() - 1);
        if (i10 != i9) {
            c5911z.f26395b = i10;
            return b9;
        }
        this.f26420n = c5911z.m29658b();
        C5913a0.m29668b(c5911z);
        return b9;
    }

    @Override // p276d8.InterfaceC5924g
    public void readFully(byte[] bArr) throws EOFException {
        AbstractC6232n.m31003e(bArr, "sink");
        int i8 = 0;
        while (i8 < bArr.length) {
            int i9 = read(bArr, i8, bArr.length - i8);
            if (i9 == -1) {
                throw new EOFException();
            }
            i8 += i9;
        }
    }

    @Override // p276d8.InterfaceC5924g
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        C5911Z c5911z = this.f26420n;
        AbstractC6232n.m31000b(c5911z);
        int i8 = c5911z.f26395b;
        int i9 = c5911z.f26396c;
        if (i9 - i8 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c5911z.f26394a;
        int i10 = i8 + 3;
        int i11 = ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 2] & 255) << 8);
        int i12 = i8 + 4;
        int i13 = (bArr[i10] & 255) | i11;
        m29729S0(size() - 4);
        if (i12 != i9) {
            c5911z.f26395b = i12;
            return i13;
        }
        this.f26420n = c5911z.m29658b();
        C5913a0.m29668b(c5911z);
        return i13;
    }

    @Override // p276d8.InterfaceC5924g
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        C5911Z c5911z = this.f26420n;
        AbstractC6232n.m31000b(c5911z);
        int i8 = c5911z.f26395b;
        int i9 = c5911z.f26396c;
        if (i9 - i8 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = c5911z.f26394a;
        int i10 = i8 + 7;
        long j8 = ((((long) bArr[i8 + 3]) & 255) << 32) | ((((long) bArr[i8]) & 255) << 56) | ((((long) bArr[i8 + 1]) & 255) << 48) | ((((long) bArr[i8 + 2]) & 255) << 40) | ((((long) bArr[i8 + 4]) & 255) << 24) | ((((long) bArr[i8 + 5]) & 255) << 16) | ((((long) bArr[i8 + 6]) & 255) << 8);
        int i11 = i8 + 8;
        long j9 = j8 | (((long) bArr[i10]) & 255);
        m29729S0(size() - 8);
        if (i11 != i9) {
            c5911z.f26395b = i11;
            return j9;
        }
        this.f26420n = c5911z.m29658b();
        C5913a0.m29668b(c5911z);
        return j9;
    }

    @Override // p276d8.InterfaceC5924g
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        C5911Z c5911z = this.f26420n;
        AbstractC6232n.m31000b(c5911z);
        int i8 = c5911z.f26395b;
        int i9 = c5911z.f26396c;
        if (i9 - i8 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = c5911z.f26394a;
        int i10 = i8 + 1;
        int i11 = (bArr[i8] & 255) << 8;
        int i12 = i8 + 2;
        int i13 = (bArr[i10] & 255) | i11;
        m29729S0(size() - 2);
        if (i12 == i9) {
            this.f26420n = c5911z.m29658b();
            C5913a0.m29668b(c5911z);
        } else {
            c5911z.f26395b = i12;
        }
        return (short) i13;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: s0 */
    public String mo29653s0(Charset charset) {
        AbstractC6232n.m31003e(charset, "charset");
        return m29725L0(this.f26421o, charset);
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public C5920e mo29630v0(String str, int i8, int i9) {
        char cCharAt;
        AbstractC6232n.m31003e(str, "string");
        if (i8 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i8).toString());
        }
        if (i9 < i8) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i9 + " < " + i8).toString());
        }
        if (i9 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i9 + " > " + str.length()).toString());
        }
        while (i8 < i9) {
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 < 128) {
                C5911Z c5911zM29741e1 = m29741e1(1);
                byte[] bArr = c5911zM29741e1.f26394a;
                int i10 = c5911zM29741e1.f26396c - i8;
                int iMin = Math.min(i9, 8192 - i10);
                int i11 = i8 + 1;
                bArr[i8 + i10] = (byte) cCharAt2;
                while (true) {
                    i8 = i11;
                    if (i8 >= iMin || (cCharAt = str.charAt(i8)) >= 128) {
                        break;
                    }
                    i11 = i8 + 1;
                    bArr[i8 + i10] = (byte) cCharAt;
                }
                int i12 = c5911zM29741e1.f26396c;
                int i13 = (i10 + i8) - i12;
                c5911zM29741e1.f26396c = i12 + i13;
                m29729S0(size() + ((long) i13));
            } else {
                if (cCharAt2 < 2048) {
                    C5911Z c5911zM29741e2 = m29741e1(2);
                    byte[] bArr2 = c5911zM29741e2.f26394a;
                    int i14 = c5911zM29741e2.f26396c;
                    bArr2[i14] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i14 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c5911zM29741e2.f26396c = i14 + 2;
                    m29729S0(size() + 2);
                } else if (55296 <= cCharAt2 && cCharAt2 < 56320) {
                    int i15 = i8 + 1;
                    char cCharAt3 = i15 < i9 ? str.charAt(i15) : (char) 0;
                    if (56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i8 = i15;
                    } else {
                        int iM30509a = AbstractC6045u.m30509a(cCharAt2, cCharAt3);
                        C5911Z c5911zM29741e3 = m29741e1(4);
                        byte[] bArr3 = c5911zM29741e3.f26394a;
                        int i16 = c5911zM29741e3.f26396c;
                        bArr3[i16] = (byte) ((iM30509a >> 18) | 240);
                        bArr3[i16 + 1] = (byte) (((iM30509a >> 12) & 63) | 128);
                        bArr3[i16 + 2] = (byte) (((iM30509a >> 6) & 63) | 128);
                        bArr3[i16 + 3] = (byte) ((iM30509a & 63) | 128);
                        c5911zM29741e3.f26396c = i16 + 4;
                        m29729S0(size() + 4);
                        i8 += 2;
                    }
                } else if (56320 > cCharAt2 || cCharAt2 >= 57344) {
                    C5911Z c5911zM29741e4 = m29741e1(3);
                    byte[] bArr4 = c5911zM29741e4.f26394a;
                    int i17 = c5911zM29741e4.f26396c;
                    bArr4[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr4[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr4[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c5911zM29741e4.f26396c = i17 + 3;
                    m29729S0(size() + 3);
                } else {
                    writeByte(63);
                }
                i8++;
            }
        }
        return this;
    }

    public final long size() {
        return this.f26421o;
    }

    @Override // p276d8.InterfaceC5924g
    public void skip(long j8) throws EOFException {
        while (j8 > 0) {
            C5911Z c5911z = this.f26420n;
            if (c5911z == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j8, c5911z.f26396c - c5911z.f26395b);
            long j9 = iMin;
            m29729S0(size() - j9);
            j8 -= j9;
            int i8 = c5911z.f26395b + iMin;
            c5911z.f26395b = i8;
            if (i8 == c5911z.f26396c) {
                this.f26420n = c5911z.m29658b();
                C5913a0.m29668b(c5911z);
            }
        }
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: t */
    public String mo29654t(long j8) throws EOFException {
        return m29725L0(j8, C6807d.f29674b);
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public C5920e mo29622F(int i8) {
        if (i8 < 128) {
            writeByte(i8);
            return this;
        }
        if (i8 < 2048) {
            C5911Z c5911zM29741e1 = m29741e1(2);
            byte[] bArr = c5911zM29741e1.f26394a;
            int i9 = c5911zM29741e1.f26396c;
            bArr[i9] = (byte) ((i8 >> 6) | 192);
            bArr[i9 + 1] = (byte) ((i8 & 63) | 128);
            c5911zM29741e1.f26396c = i9 + 2;
            m29729S0(size() + 2);
            return this;
        }
        if (55296 <= i8 && i8 < 57344) {
            writeByte(63);
            return this;
        }
        if (i8 < 65536) {
            C5911Z c5911zM29741e2 = m29741e1(3);
            byte[] bArr2 = c5911zM29741e2.f26394a;
            int i10 = c5911zM29741e2.f26396c;
            bArr2[i10] = (byte) ((i8 >> 12) | 224);
            bArr2[i10 + 1] = (byte) (((i8 >> 6) & 63) | 128);
            bArr2[i10 + 2] = (byte) ((i8 & 63) | 128);
            c5911zM29741e2.f26396c = i10 + 3;
            m29729S0(size() + 3);
            return this;
        }
        if (i8 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + AbstractC5914b.m29676g(i8));
        }
        C5911Z c5911zM29741e3 = m29741e1(4);
        byte[] bArr3 = c5911zM29741e3.f26394a;
        int i11 = c5911zM29741e3.f26396c;
        bArr3[i11] = (byte) ((i8 >> 18) | 240);
        bArr3[i11 + 1] = (byte) (((i8 >> 12) & 63) | 128);
        bArr3[i11 + 2] = (byte) (((i8 >> 6) & 63) | 128);
        bArr3[i11 + 3] = (byte) ((i8 & 63) | 128);
        c5911zM29741e3.f26396c = i11 + 4;
        m29729S0(size() + 4);
        return this;
    }

    public String toString() {
        return m29731W0().toString();
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: y */
    public C5926h mo29656y(long j8) throws EOFException {
        if (j8 < 0 || j8 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j8).toString());
        }
        if (size() < j8) {
            throw new EOFException();
        }
        if (j8 < 4096) {
            return new C5926h(m29722F0(j8));
        }
        C5926h c5926hM29740d1 = m29740d1((int) j8);
        skip(j8);
        return c5926hM29740d1;
    }

    /* JADX INFO: renamed from: y0 */
    public final a m29758y0(a aVar) {
        AbstractC6232n.m31003e(aVar, "unsafeCursor");
        return AbstractC6025a.m30415d(this, aVar);
    }

    /* JADX INFO: renamed from: d8.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C5920e.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (C5920e.this.size() > 0) {
                return C5920e.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C5920e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) {
            AbstractC6232n.m31003e(bArr, "sink");
            return C5920e.this.read(bArr, i8, i9);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        AbstractC6232n.m31003e(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i8 = iRemaining;
        while (i8 > 0) {
            C5911Z c5911zM29741e1 = m29741e1(1);
            int iMin = Math.min(i8, 8192 - c5911zM29741e1.f26396c);
            byteBuffer.get(c5911zM29741e1.f26394a, c5911zM29741e1.f26396c, iMin);
            i8 -= iMin;
            c5911zM29741e1.f26396c += iMin;
        }
        this.f26421o += (long) iRemaining;
        return iRemaining;
    }

    public int read(byte[] bArr, int i8, int i9) {
        AbstractC6232n.m31003e(bArr, "sink");
        AbstractC5914b.m29671b(bArr.length, i8, i9);
        C5911Z c5911z = this.f26420n;
        if (c5911z == null) {
            return -1;
        }
        int iMin = Math.min(i9, c5911z.f26396c - c5911z.f26395b);
        byte[] bArr2 = c5911z.f26394a;
        int i10 = c5911z.f26395b;
        AbstractC2364j.m10983f(bArr2, bArr, i8, i10, i10 + iMin);
        c5911z.f26395b += iMin;
        m29729S0(size() - ((long) iMin));
        if (c5911z.f26395b == c5911z.f26396c) {
            this.f26420n = c5911z.m29658b();
            C5913a0.m29668b(c5911z);
        }
        return iMin;
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public C5920e mo29625T() {
        return this;
    }

    @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: d */
    public C5920e mo29650d() {
        return this;
    }

    @Override // p276d8.InterfaceC5922f, p276d8.InterfaceC5917c0, java.io.Flushable
    public void flush() {
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: x */
    public C5920e mo29655x() {
        return this;
    }
}
