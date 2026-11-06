package p276d8;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p286e8.AbstractC6025a;
import p286e8.AbstractC6030f;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6804a;

/* JADX INFO: renamed from: d8.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5910Y implements InterfaceC5924g {

    /* JADX INFO: renamed from: n */
    public final InterfaceC5921e0 f26389n;

    /* JADX INFO: renamed from: o */
    public final C5920e f26390o;

    /* JADX INFO: renamed from: p */
    public boolean f26391p;

    public C5910Y(InterfaceC5921e0 interfaceC5921e0) {
        AbstractC6232n.m31003e(interfaceC5921e0, "source");
        this.f26389n = interfaceC5921e0;
        this.f26390o = new C5920e();
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: B0 */
    public boolean mo29632B0(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        }
        if (this.f26391p) {
            throw new IllegalStateException("closed");
        }
        while (this.f26390o.size() < j8) {
            if (this.f26389n.mo6870p(this.f26390o, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: C0 */
    public void mo29633C0(C5920e c5920e, long j8) throws EOFException {
        AbstractC6232n.m31003e(c5920e, "sink");
        try {
            mo29643V0(j8);
            this.f26390o.mo29633C0(c5920e, j8);
        } catch (EOFException e9) {
            c5920e.mo29624P(this.f26390o);
            throw e9;
        }
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: D */
    public long mo29634D(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        return m29648c(c5926h, 0L);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: E0 */
    public String mo29635E0() {
        return mo29645a0(Long.MAX_VALUE);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: G0 */
    public int mo29636G0() throws EOFException {
        mo29643V0(4L);
        return this.f26390o.mo29636G0();
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: I0 */
    public int mo29637I0(C5903Q c5903q) throws EOFException {
        AbstractC6232n.m31003e(c5903q, "options");
        if (this.f26391p) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM30420i = AbstractC6025a.m30420i(this.f26390o, c5903q, true);
            if (iM30420i != -2) {
                if (iM30420i == -1) {
                    return -1;
                }
                this.f26390o.skip(c5903q.m29588m()[iM30420i].size());
                return iM30420i;
            }
        } while (this.f26389n.mo6870p(this.f26390o, 8192L) != -1);
        return -1;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: M */
    public boolean mo29638M() {
        if (this.f26391p) {
            throw new IllegalStateException("closed");
        }
        return this.f26390o.mo29638M() && this.f26389n.mo6870p(this.f26390o, 8192L) == -1;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: N0 */
    public short mo29639N0() throws EOFException {
        mo29643V0(2L);
        return this.f26390o.mo29639N0();
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: O0 */
    public long mo29640O0(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "targetBytes");
        return m29652m(c5926h, 0L);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: R0 */
    public long mo29641R0() throws EOFException {
        mo29643V0(8L);
        return this.f26390o.mo29641R0();
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: U */
    public long mo29642U() throws EOFException {
        mo29643V0(1L);
        long j8 = 0;
        while (true) {
            long j9 = j8 + 1;
            if (!mo29632B0(j9)) {
                break;
            }
            byte bM29732X = this.f26390o.m29732X(j8);
            if ((bM29732X < 48 || bM29732X > 57) && !(j8 == 0 && bM29732X == 45)) {
                if (j8 != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected a digit or '-' but was 0x");
                String string = Integer.toString(bM29732X, AbstractC6804a.m32564a(16));
                AbstractC6232n.m31002d(string, "toString(...)");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            j8 = j9;
        }
        return this.f26390o.mo29642U();
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: V0 */
    public void mo29643V0(long j8) throws EOFException {
        if (!mo29632B0(j8)) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: a */
    public long m29644a(byte b9) {
        return m29647b(b9, 0L, Long.MAX_VALUE);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: a0 */
    public String mo29645a0(long j8) throws EOFException {
        if (j8 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j8).toString());
        }
        long j9 = j8 == Long.MAX_VALUE ? Long.MAX_VALUE : j8 + 1;
        long jM29647b = m29647b((byte) 10, 0L, j9);
        if (jM29647b != -1) {
            return AbstractC6025a.m30419h(this.f26390o, jM29647b);
        }
        if (j9 < Long.MAX_VALUE && mo29632B0(j9) && this.f26390o.m29732X(j9 - 1) == 13 && mo29632B0(j9 + 1) && this.f26390o.m29732X(j9) == 10) {
            return AbstractC6025a.m30419h(this.f26390o, j9);
        }
        C5920e c5920e = new C5920e();
        C5920e c5920e2 = this.f26390o;
        c5920e2.m29727O(c5920e, 0L, Math.min(32, c5920e2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f26390o.size(), j8) + " content=" + c5920e.m29723H0().mo29690s() + (char) 8230);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: a1 */
    public long mo29646a1() throws EOFException {
        mo29643V0(1L);
        int i8 = 0;
        while (true) {
            int i9 = i8 + 1;
            if (!mo29632B0(i9)) {
                break;
            }
            byte bM29732X = this.f26390o.m29732X(i8);
            if ((bM29732X < 48 || bM29732X > 57) && ((bM29732X < 97 || bM29732X > 102) && (bM29732X < 65 || bM29732X > 70))) {
                if (i8 != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bM29732X, AbstractC6804a.m32564a(16));
                AbstractC6232n.m31002d(string, "toString(...)");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            i8 = i9;
        }
        return this.f26390o.mo29646a1();
    }

    /* JADX INFO: renamed from: b */
    public long m29647b(byte b9, long j8, long j9) {
        if (this.f26391p) {
            throw new IllegalStateException("closed");
        }
        if (0 > j8 || j8 > j9) {
            throw new IllegalArgumentException(("fromIndex=" + j8 + " toIndex=" + j9).toString());
        }
        long jMax = j8;
        while (jMax < j9) {
            byte b10 = b9;
            long j10 = j9;
            long jM29733Y = this.f26390o.m29733Y(b10, jMax, j10);
            if (jM29733Y != -1) {
                return jM29733Y;
            }
            long size = this.f26390o.size();
            if (size >= j10 || this.f26389n.mo6870p(this.f26390o, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b9 = b10;
            j9 = j10;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: c */
    public long m29648c(C5926h c5926h, long j8) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        return m29651k(c5926h, j8, Long.MAX_VALUE);
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: c1 */
    public InputStream mo29649c1() {
        return new a();
    }

    @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.f26391p) {
            return;
        }
        this.f26391p = true;
        this.f26389n.close();
        this.f26390o.m29735a();
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: d */
    public C5920e mo29650d() {
        return this.f26390o;
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo6869e() {
        return this.f26389n.mo6869e();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f26391p;
    }

    /* JADX INFO: renamed from: k */
    public long m29651k(C5926h c5926h, long j8, long j9) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        return AbstractC6030f.m30451b(this, c5926h, 0, 0, j8, j9, 6, null);
    }

    /* JADX INFO: renamed from: m */
    public long m29652m(C5926h c5926h, long j8) {
        AbstractC6232n.m31003e(c5926h, "targetBytes");
        if (this.f26391p) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jM29739d0 = this.f26390o.m29739d0(c5926h, j8);
            if (jM29739d0 != -1) {
                return jM29739d0;
            }
            long size = this.f26390o.size();
            if (this.f26389n.mo6870p(this.f26390o, 8192L) == -1) {
                return -1L;
            }
            j8 = Math.max(j8, size);
        }
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    public long mo6870p(C5920e c5920e, long j8) {
        AbstractC6232n.m31003e(c5920e, "sink");
        if (j8 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        }
        if (this.f26391p) {
            throw new IllegalStateException("closed");
        }
        if (this.f26390o.size() == 0) {
            if (j8 == 0) {
                return 0L;
            }
            if (this.f26389n.mo6870p(this.f26390o, 8192L) == -1) {
                return -1L;
            }
        }
        return this.f26390o.mo6870p(c5920e, Math.min(j8, this.f26390o.size()));
    }

    @Override // p276d8.InterfaceC5924g
    public InterfaceC5924g peek() {
        return AbstractC5900N.m29563c(new C5907V(this));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        AbstractC6232n.m31003e(byteBuffer, "sink");
        if (this.f26390o.size() == 0 && this.f26389n.mo6870p(this.f26390o, 8192L) == -1) {
            return -1;
        }
        return this.f26390o.read(byteBuffer);
    }

    @Override // p276d8.InterfaceC5924g
    public byte readByte() throws EOFException {
        mo29643V0(1L);
        return this.f26390o.readByte();
    }

    @Override // p276d8.InterfaceC5924g
    public void readFully(byte[] bArr) throws EOFException {
        AbstractC6232n.m31003e(bArr, "sink");
        try {
            mo29643V0(bArr.length);
            this.f26390o.readFully(bArr);
        } catch (EOFException e9) {
            int i8 = 0;
            while (this.f26390o.size() > 0) {
                C5920e c5920e = this.f26390o;
                int i9 = c5920e.read(bArr, i8, (int) c5920e.size());
                if (i9 == -1) {
                    throw new AssertionError();
                }
                i8 += i9;
            }
            throw e9;
        }
    }

    @Override // p276d8.InterfaceC5924g
    public int readInt() throws EOFException {
        mo29643V0(4L);
        return this.f26390o.readInt();
    }

    @Override // p276d8.InterfaceC5924g
    public long readLong() throws EOFException {
        mo29643V0(8L);
        return this.f26390o.readLong();
    }

    @Override // p276d8.InterfaceC5924g
    public short readShort() throws EOFException {
        mo29643V0(2L);
        return this.f26390o.readShort();
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: s0 */
    public String mo29653s0(Charset charset) {
        AbstractC6232n.m31003e(charset, "charset");
        this.f26390o.mo29624P(this.f26389n);
        return this.f26390o.mo29653s0(charset);
    }

    @Override // p276d8.InterfaceC5924g
    public void skip(long j8) throws EOFException {
        if (this.f26391p) {
            throw new IllegalStateException("closed");
        }
        while (j8 > 0) {
            if (this.f26390o.size() == 0 && this.f26389n.mo6870p(this.f26390o, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j8, this.f26390o.size());
            this.f26390o.skip(jMin);
            j8 -= jMin;
        }
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: t */
    public String mo29654t(long j8) throws EOFException {
        mo29643V0(j8);
        return this.f26390o.mo29654t(j8);
    }

    public String toString() {
        return "buffer(" + this.f26389n + ')';
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: x */
    public C5920e mo29655x() {
        return this.f26390o;
    }

    @Override // p276d8.InterfaceC5924g
    /* JADX INFO: renamed from: y */
    public C5926h mo29656y(long j8) throws EOFException {
        mo29643V0(j8);
        return this.f26390o.mo29656y(j8);
    }

    /* JADX INFO: renamed from: d8.Y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            C5910Y c5910y = C5910Y.this;
            if (c5910y.f26391p) {
                throw new IOException("closed");
            }
            return (int) Math.min(c5910y.f26390o.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            C5910Y.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            C5910Y c5910y = C5910Y.this;
            if (c5910y.f26391p) {
                throw new IOException("closed");
            }
            if (c5910y.f26390o.size() == 0) {
                C5910Y c5910y2 = C5910Y.this;
                if (c5910y2.f26389n.mo6870p(c5910y2.f26390o, 8192L) == -1) {
                    return -1;
                }
            }
            return C5910Y.this.f26390o.readByte() & 255;
        }

        public String toString() {
            return C5910Y.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public long transferTo(OutputStream outputStream) throws IOException {
            AbstractC6232n.m31003e(outputStream, "out");
            if (C5910Y.this.f26391p) {
                throw new IOException("closed");
            }
            long size = 0;
            while (true) {
                if (C5910Y.this.f26390o.size() == 0) {
                    C5910Y c5910y = C5910Y.this;
                    if (c5910y.f26389n.mo6870p(c5910y.f26390o, 8192L) == -1) {
                        return size;
                    }
                }
                size += C5910Y.this.f26390o.size();
                C5920e.m29720q1(C5910Y.this.f26390o, outputStream, 0L, 2, null);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) throws IOException {
            AbstractC6232n.m31003e(bArr, "data");
            if (!C5910Y.this.f26391p) {
                AbstractC5914b.m29671b(bArr.length, i8, i9);
                if (C5910Y.this.f26390o.size() == 0) {
                    C5910Y c5910y = C5910Y.this;
                    if (c5910y.f26389n.mo6870p(c5910y.f26390o, 8192L) == -1) {
                        return -1;
                    }
                }
                return C5910Y.this.f26390o.read(bArr, i8, i9);
            }
            throw new IOException("closed");
        }
    }
}
