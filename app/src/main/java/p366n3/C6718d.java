package p366n3;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: renamed from: n3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6718d extends InputStream {

    /* JADX INFO: renamed from: p */
    private static final Queue f29486p = AbstractC6726l.m32310g(0);

    /* JADX INFO: renamed from: n */
    private InputStream f29487n;

    /* JADX INFO: renamed from: o */
    private IOException f29488o;

    C6718d() {
    }

    /* JADX INFO: renamed from: b */
    public static C6718d m32278b(InputStream inputStream) {
        C6718d c6718d;
        Queue queue = f29486p;
        synchronized (queue) {
            c6718d = (C6718d) queue.poll();
        }
        if (c6718d == null) {
            c6718d = new C6718d();
        }
        c6718d.m32281k(inputStream);
        return c6718d;
    }

    /* JADX INFO: renamed from: a */
    public IOException m32279a() {
        return this.f29488o;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f29487n.available();
    }

    /* JADX INFO: renamed from: c */
    public void m32280c() {
        this.f29488o = null;
        this.f29487n = null;
        Queue queue = f29486p;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f29487n.close();
    }

    /* JADX INFO: renamed from: k */
    void m32281k(InputStream inputStream) {
        this.f29487n = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i8) {
        this.f29487n.mark(i8);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f29487n.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f29487n.read();
        } catch (IOException e9) {
            this.f29488o = e9;
            throw e9;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f29487n.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j8) throws IOException {
        try {
            return this.f29487n.skip(j8);
        } catch (IOException e9) {
            this.f29488o = e9;
            throw e9;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f29487n.read(bArr);
        } catch (IOException e9) {
            this.f29488o = e9;
            throw e9;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        try {
            return this.f29487n.read(bArr, i8, i9);
        } catch (IOException e9) {
            this.f29488o = e9;
            throw e9;
        }
    }
}
