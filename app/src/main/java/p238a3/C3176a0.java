package p238a3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p183U2.InterfaceC2529b;

/* JADX INFO: renamed from: a3.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3176a0 extends FilterInputStream {

    /* JADX INFO: renamed from: n */
    private volatile byte[] f12992n;

    /* JADX INFO: renamed from: o */
    private int f12993o;

    /* JADX INFO: renamed from: p */
    private int f12994p;

    /* JADX INFO: renamed from: q */
    private int f12995q;

    /* JADX INFO: renamed from: r */
    private int f12996r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC2529b f12997s;

    /* JADX INFO: renamed from: a3.a0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    public C3176a0(InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        this(inputStream, interfaceC2529b, 65536);
    }

    /* JADX INFO: renamed from: a */
    private int m14355a(InputStream inputStream, byte[] bArr) throws IOException {
        int i8 = this.f12995q;
        if (i8 != -1) {
            int i9 = this.f12996r - i8;
            int i10 = this.f12994p;
            if (i9 < i10) {
                if (i8 == 0 && i10 > bArr.length && this.f12993o == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i10) {
                        i10 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f12997s.mo12055e(i10, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f12992n = bArr2;
                    this.f12997s.put(bArr);
                    bArr = bArr2;
                } else if (i8 > 0) {
                    System.arraycopy(bArr, i8, bArr, 0, bArr.length - i8);
                }
                int i11 = this.f12996r - this.f12995q;
                this.f12996r = i11;
                this.f12995q = 0;
                this.f12993o = 0;
                int i12 = inputStream.read(bArr, i11, bArr.length - i11);
                int i13 = this.f12996r;
                if (i12 > 0) {
                    i13 += i12;
                }
                this.f12993o = i13;
                return i12;
            }
        }
        int i14 = inputStream.read(bArr);
        if (i14 > 0) {
            this.f12995q = -1;
            this.f12996r = 0;
            this.f12993o = i14;
        }
        return i14;
    }

    /* JADX INFO: renamed from: k */
    private static IOException m14356k() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f12992n == null || inputStream == null) {
            throw m14356k();
        }
        return (this.f12993o - this.f12996r) + inputStream.available();
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m14357b() {
        this.f12994p = this.f12992n.length;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m14358c() {
        if (this.f12992n != null) {
            this.f12997s.put(this.f12992n);
            this.f12992n = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f12992n != null) {
            this.f12997s.put(this.f12992n);
            this.f12992n = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i8) {
        this.f12994p = Math.max(this.f12994p, i8);
        this.f12995q = this.f12996r;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f12992n;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m14356k();
        }
        if (this.f12996r >= this.f12993o && m14355a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f12992n && (bArr = this.f12992n) == null) {
            throw m14356k();
        }
        int i8 = this.f12993o;
        int i9 = this.f12996r;
        if (i8 - i9 <= 0) {
            return -1;
        }
        this.f12996r = i9 + 1;
        return bArr[i9] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f12992n == null) {
            throw new IOException("Stream is closed");
        }
        int i8 = this.f12995q;
        if (-1 == i8) {
            throw new a("Mark has been invalidated, pos: " + this.f12996r + " markLimit: " + this.f12994p);
        }
        this.f12996r = i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j8) {
        if (j8 < 1) {
            return 0L;
        }
        byte[] bArr = this.f12992n;
        if (bArr == null) {
            throw m14356k();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m14356k();
        }
        int i8 = this.f12993o;
        int i9 = this.f12996r;
        if (i8 - i9 >= j8) {
            this.f12996r = (int) (((long) i9) + j8);
            return j8;
        }
        long j9 = ((long) i8) - ((long) i9);
        this.f12996r = i8;
        if (this.f12995q == -1 || j8 > this.f12994p) {
            long jSkip = inputStream.skip(j8 - j9);
            if (jSkip > 0) {
                this.f12995q = -1;
            }
            return j9 + jSkip;
        }
        if (m14355a(inputStream, bArr) == -1) {
            return j9;
        }
        int i10 = this.f12993o;
        int i11 = this.f12996r;
        if (i10 - i11 >= j8 - j9) {
            this.f12996r = (int) ((((long) i11) + j8) - j9);
            return j8;
        }
        long j10 = (j9 + ((long) i10)) - ((long) i11);
        this.f12996r = i10;
        return j10;
    }

    C3176a0(InputStream inputStream, InterfaceC2529b interfaceC2529b, int i8) {
        super(inputStream);
        this.f12995q = -1;
        this.f12997s = interfaceC2529b;
        this.f12992n = (byte[]) interfaceC2529b.mo12055e(i8, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i8, int i9) {
        int i10;
        int i11;
        byte[] bArr2 = this.f12992n;
        if (bArr2 == null) {
            throw m14356k();
        }
        if (i9 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i12 = this.f12996r;
            int i13 = this.f12993o;
            if (i12 < i13) {
                int i14 = i13 - i12 >= i9 ? i9 : i13 - i12;
                System.arraycopy(bArr2, i12, bArr, i8, i14);
                this.f12996r += i14;
                if (i14 == i9 || inputStream.available() == 0) {
                    return i14;
                }
                i8 += i14;
                i10 = i9 - i14;
            } else {
                i10 = i9;
            }
            while (true) {
                if (this.f12995q == -1 && i10 >= bArr2.length) {
                    i11 = inputStream.read(bArr, i8, i10);
                    if (i11 == -1) {
                        return i10 != i9 ? i9 - i10 : -1;
                    }
                } else {
                    if (m14355a(inputStream, bArr2) == -1) {
                        return i10 != i9 ? i9 - i10 : -1;
                    }
                    if (bArr2 != this.f12992n && (bArr2 = this.f12992n) == null) {
                        throw m14356k();
                    }
                    int i15 = this.f12993o;
                    int i16 = this.f12996r;
                    i11 = i15 - i16 >= i10 ? i10 : i15 - i16;
                    System.arraycopy(bArr2, i16, bArr, i8, i11);
                    this.f12996r += i11;
                }
                i10 -= i11;
                if (i10 == 0) {
                    return i9;
                }
                if (inputStream.available() == 0) {
                    return i9 - i10;
                }
                i8 += i11;
            }
        } else {
            throw m14356k();
        }
    }
}
