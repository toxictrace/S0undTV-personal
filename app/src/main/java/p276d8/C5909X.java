package p276d8;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5909X implements InterfaceC5922f {

    /* JADX INFO: renamed from: n */
    public final InterfaceC5917c0 f26385n;

    /* JADX INFO: renamed from: o */
    public final C5920e f26386o;

    /* JADX INFO: renamed from: p */
    public boolean f26387p;

    public C5909X(InterfaceC5917c0 interfaceC5917c0) {
        AbstractC6232n.m31003e(interfaceC5917c0, "sink");
        this.f26385n = interfaceC5917c0;
        this.f26386o = new C5920e();
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: F */
    public InterfaceC5922f mo29622F(int i8) {
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.mo29622F(i8);
        return mo29625T();
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: K0 */
    public void mo7943K0(C5920e c5920e, long j8) {
        AbstractC6232n.m31003e(c5920e, "source");
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.mo7943K0(c5920e, j8);
        mo29625T();
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: N */
    public InterfaceC5922f mo29623N(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "byteString");
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.mo29623N(c5926h);
        return mo29625T();
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: P */
    public long mo29624P(InterfaceC5921e0 interfaceC5921e0) {
        AbstractC6232n.m31003e(interfaceC5921e0, "source");
        long j8 = 0;
        while (true) {
            long jMo6870p = interfaceC5921e0.mo6870p(this.f26386o, 8192L);
            if (jMo6870p == -1) {
                return j8;
            }
            j8 += jMo6870p;
            mo29625T();
        }
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: T */
    public InterfaceC5922f mo29625T() {
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        long jM29737c = this.f26386o.m29737c();
        if (jM29737c > 0) {
            this.f26385n.mo7943K0(this.f26386o, jM29737c);
        }
        return this;
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: X0 */
    public InterfaceC5922f mo29626X0(long j8) {
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.mo29626X0(j8);
        return mo29625T();
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: Z0 */
    public OutputStream mo29627Z0() {
        return new a();
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f26387p) {
            return;
        }
        if (this.f26386o.size() > 0) {
            InterfaceC5917c0 interfaceC5917c0 = this.f26385n;
            C5920e c5920e = this.f26386o;
            interfaceC5917c0.mo7943K0(c5920e, c5920e.size());
        }
        th = null;
        try {
            this.f26385n.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f26387p = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: d */
    public C5920e mo29628d() {
        return this.f26386o;
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo11118e() {
        return this.f26385n.mo11118e();
    }

    @Override // p276d8.InterfaceC5922f, p276d8.InterfaceC5917c0, java.io.Flushable
    public void flush() {
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        if (this.f26386o.size() > 0) {
            InterfaceC5917c0 interfaceC5917c0 = this.f26385n;
            C5920e c5920e = this.f26386o;
            interfaceC5917c0.mo7943K0(c5920e, c5920e.size());
        }
        this.f26385n.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f26387p;
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: m0 */
    public InterfaceC5922f mo29629m0(String str) {
        AbstractC6232n.m31003e(str, "string");
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.mo29629m0(str);
        return mo29625T();
    }

    public String toString() {
        return "buffer(" + this.f26385n + ')';
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: v0 */
    public InterfaceC5922f mo29630v0(String str, int i8, int i9) {
        AbstractC6232n.m31003e(str, "string");
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.mo29630v0(str, i8, i9);
        return mo29625T();
    }

    @Override // p276d8.InterfaceC5922f
    /* JADX INFO: renamed from: w0 */
    public InterfaceC5922f mo29631w0(long j8) {
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.mo29631w0(j8);
        return mo29625T();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        AbstractC6232n.m31003e(byteBuffer, "source");
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f26386o.write(byteBuffer);
        mo29625T();
        return iWrite;
    }

    @Override // p276d8.InterfaceC5922f
    public InterfaceC5922f writeByte(int i8) {
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.writeByte(i8);
        return mo29625T();
    }

    @Override // p276d8.InterfaceC5922f
    public InterfaceC5922f writeInt(int i8) {
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.writeInt(i8);
        return mo29625T();
    }

    @Override // p276d8.InterfaceC5922f
    public InterfaceC5922f writeShort(int i8) {
        if (this.f26387p) {
            throw new IllegalStateException("closed");
        }
        this.f26386o.writeShort(i8);
        return mo29625T();
    }

    /* JADX INFO: renamed from: d8.X$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            C5909X.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            C5909X c5909x = C5909X.this;
            if (c5909x.f26387p) {
                return;
            }
            c5909x.flush();
        }

        public String toString() {
            return C5909X.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i8) throws IOException {
            C5909X c5909x = C5909X.this;
            if (c5909x.f26387p) {
                throw new IOException("closed");
            }
            c5909x.f26386o.writeByte((byte) i8);
            C5909X.this.mo29625T();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i8, int i9) throws IOException {
            AbstractC6232n.m31003e(bArr, "data");
            C5909X c5909x = C5909X.this;
            if (!c5909x.f26387p) {
                c5909x.f26386o.write(bArr, i8, i9);
                C5909X.this.mo29625T();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // p276d8.InterfaceC5922f
    public InterfaceC5922f write(byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "source");
        if (!this.f26387p) {
            this.f26386o.write(bArr);
            return mo29625T();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p276d8.InterfaceC5922f
    public InterfaceC5922f write(byte[] bArr, int i8, int i9) {
        AbstractC6232n.m31003e(bArr, "source");
        if (!this.f26387p) {
            this.f26386o.write(bArr, i8, i9);
            return mo29625T();
        }
        throw new IllegalStateException("closed");
    }
}
