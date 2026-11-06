package p366n3;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: n3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6723i extends FilterInputStream {

    /* JADX INFO: renamed from: n */
    private int f29501n;

    public C6723i(InputStream inputStream) {
        super(inputStream);
        this.f29501n = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: a */
    private long m32295a(long j8) {
        int i8 = this.f29501n;
        if (i8 == 0) {
            return -1L;
        }
        return (i8 == Integer.MIN_VALUE || j8 <= ((long) i8)) ? j8 : i8;
    }

    /* JADX INFO: renamed from: b */
    private void m32296b(long j8) {
        int i8 = this.f29501n;
        if (i8 == Integer.MIN_VALUE || j8 == -1) {
            return;
        }
        this.f29501n = (int) (((long) i8) - j8);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i8 = this.f29501n;
        return i8 == Integer.MIN_VALUE ? super.available() : Math.min(i8, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i8) {
        super.mark(i8);
        this.f29501n = i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m32295a(1L) == -1) {
            return -1;
        }
        int i8 = super.read();
        m32296b(1L);
        return i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f29501n = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j8) throws IOException {
        long jM32295a = m32295a(j8);
        if (jM32295a == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM32295a);
        m32296b(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        int iM32295a = (int) m32295a(i9);
        if (iM32295a == -1) {
            return -1;
        }
        int i10 = super.read(bArr, i8, iM32295a);
        m32296b(i10);
        return i10;
    }
}
