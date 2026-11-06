package p216Y;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2902N extends OutputStream {

    /* JADX INFO: renamed from: n */
    private final FileOutputStream f12015n;

    public C2902N(FileOutputStream fileOutputStream) {
        AbstractC6232n.m31003e(fileOutputStream, "fileOutputStream");
        this.f12015n = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f12015n.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i8) throws IOException {
        this.f12015n.write(i8);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        AbstractC6232n.m31003e(bArr, "b");
        this.f12015n.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i8, int i9) throws IOException {
        AbstractC6232n.m31003e(bArr, "bytes");
        this.f12015n.write(bArr, i8, i9);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
