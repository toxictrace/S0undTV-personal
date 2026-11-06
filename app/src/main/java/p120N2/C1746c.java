package p120N2;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: N2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1746c implements Closeable {

    /* JADX INFO: renamed from: n */
    private final InputStream f7626n;

    /* JADX INFO: renamed from: o */
    private final Charset f7627o;

    /* JADX INFO: renamed from: p */
    private byte[] f7628p;

    /* JADX INFO: renamed from: q */
    private int f7629q;

    /* JADX INFO: renamed from: r */
    private int f7630r;

    /* JADX INFO: renamed from: N2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends ByteArrayOutputStream {
        a(int i8) {
            super(i8);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i8 = ((ByteArrayOutputStream) this).count;
            if (i8 > 0 && ((ByteArrayOutputStream) this).buf[i8 - 1] == 13) {
                i8--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i8, C1746c.this.f7627o.name());
            } catch (UnsupportedEncodingException e9) {
                throw new AssertionError(e9);
            }
        }
    }

    C1746c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    /* JADX INFO: renamed from: b */
    private void m8347b() throws IOException {
        InputStream inputStream = this.f7626n;
        byte[] bArr = this.f7628p;
        int i8 = inputStream.read(bArr, 0, bArr.length);
        if (i8 == -1) {
            throw new EOFException();
        }
        this.f7629q = 0;
        this.f7630r = i8;
    }

    /* JADX INFO: renamed from: c */
    boolean m8348c() {
        return this.f7630r == -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f7626n) {
            try {
                if (this.f7628p != null) {
                    this.f7628p = null;
                    this.f7626n.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX INFO: renamed from: k */
    String m8349k() {
        int i8;
        byte[] bArr;
        int i9;
        synchronized (this.f7626n) {
            try {
                if (this.f7628p == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f7629q >= this.f7630r) {
                    m8347b();
                }
                for (int i10 = this.f7629q; i10 != this.f7630r; i10++) {
                    byte[] bArr2 = this.f7628p;
                    if (bArr2[i10] == 10) {
                        int i11 = this.f7629q;
                        if (i10 != i11) {
                            i9 = i10 - 1;
                            if (bArr2[i9] != 13) {
                                i9 = i10;
                            }
                        } else {
                            i9 = i10;
                        }
                        String str = new String(bArr2, i11, i9 - i11, this.f7627o.name());
                        this.f7629q = i10 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f7630r - this.f7629q) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f7628p;
                    int i12 = this.f7629q;
                    aVar.write(bArr3, i12, this.f7630r - i12);
                    this.f7630r = -1;
                    m8347b();
                    i8 = this.f7629q;
                    while (i8 != this.f7630r) {
                        bArr = this.f7628p;
                        if (bArr[i8] == 10) {
                            break loop1;
                        }
                        i8++;
                    }
                }
                int i13 = this.f7629q;
                if (i8 != i13) {
                    aVar.write(bArr, i13, i8 - i13);
                }
                this.f7629q = i8 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    C1746c(InputStream inputStream, int i8, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(AbstractC1747d.f7632a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f7626n = inputStream;
        this.f7627o = charset;
        this.f7628p = new byte[i8];
    }
}
