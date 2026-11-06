package p366n3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: n3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6717c extends FilterInputStream {

    /* JADX INFO: renamed from: n */
    private final long f29484n;

    /* JADX INFO: renamed from: o */
    private int f29485o;

    private C6717c(InputStream inputStream, long j8) {
        super(inputStream);
        this.f29484n = j8;
    }

    /* JADX INFO: renamed from: a */
    private int m32276a(int i8) throws IOException {
        if (i8 >= 0) {
            this.f29485o += i8;
            return i8;
        }
        if (this.f29484n - ((long) this.f29485o) <= 0) {
            return i8;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f29484n + ", but read: " + this.f29485o);
    }

    /* JADX INFO: renamed from: b */
    public static InputStream m32277b(InputStream inputStream, long j8) {
        return new C6717c(inputStream, j8);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f29484n - ((long) this.f29485o), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i8;
        i8 = super.read();
        m32276a(i8 >= 0 ? 1 : -1);
        return i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i8, int i9) {
        return m32276a(super.read(bArr, i8, i9));
    }
}
