package p273d5;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: d5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5876h implements Closeable {

    /* JADX INFO: renamed from: t */
    private static final Logger f26320t = Logger.getLogger(C5876h.class.getName());

    /* JADX INFO: renamed from: n */
    private final RandomAccessFile f26321n;

    /* JADX INFO: renamed from: o */
    int f26322o;

    /* JADX INFO: renamed from: p */
    private int f26323p;

    /* JADX INFO: renamed from: q */
    private b f26324q;

    /* JADX INFO: renamed from: r */
    private b f26325r;

    /* JADX INFO: renamed from: s */
    private final byte[] f26326s = new byte[16];

    /* JADX INFO: renamed from: d5.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements d {

        /* JADX INFO: renamed from: a */
        boolean f26327a = true;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StringBuilder f26328b;

        a(StringBuilder sb) {
            this.f26328b = sb;
        }

        @Override // p273d5.C5876h.d
        /* JADX INFO: renamed from: a */
        public void mo29509a(InputStream inputStream, int i8) {
            if (this.f26327a) {
                this.f26327a = false;
            } else {
                this.f26328b.append(", ");
            }
            this.f26328b.append(i8);
        }
    }

    /* JADX INFO: renamed from: d5.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: c */
        static final b f26330c = new b(0, 0);

        /* JADX INFO: renamed from: a */
        final int f26331a;

        /* JADX INFO: renamed from: b */
        final int f26332b;

        b(int i8, int i9) {
            this.f26331a = i8;
            this.f26332b = i9;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f26331a + ", length = " + this.f26332b + "]";
        }
    }

    /* JADX INFO: renamed from: d5.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class c extends InputStream {

        /* JADX INFO: renamed from: n */
        private int f26333n;

        /* JADX INFO: renamed from: o */
        private int f26334o;

        /* synthetic */ c(C5876h c5876h, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) throws IOException {
            C5876h.m29490X(bArr, "buffer");
            if ((i8 | i9) < 0 || i9 > bArr.length - i8) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i10 = this.f26334o;
            if (i10 <= 0) {
                return -1;
            }
            if (i9 > i10) {
                i9 = i10;
            }
            C5876h.this.m29501y0(this.f26333n, bArr, i8, i9);
            this.f26333n = C5876h.this.m29485H0(this.f26333n + i9);
            this.f26334o -= i9;
            return i9;
        }

        private c(b bVar) {
            this.f26333n = C5876h.this.m29485H0(bVar.f26331a + 4);
            this.f26334o = bVar.f26332b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f26334o == 0) {
                return -1;
            }
            C5876h.this.f26321n.seek(this.f26333n);
            int i8 = C5876h.this.f26321n.read();
            this.f26333n = C5876h.this.m29485H0(this.f26333n + 1);
            this.f26334o--;
            return i8;
        }
    }

    /* JADX INFO: renamed from: d5.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo29509a(InputStream inputStream, int i8);
    }

    public C5876h(File file) throws IOException {
        if (!file.exists()) {
            m29488O(file);
        }
        this.f26321n = m29491Y(file);
        m29496c0();
    }

    /* JADX INFO: renamed from: A0 */
    private void m29483A0(int i8, byte[] bArr, int i9, int i10) throws IOException {
        int iM29485H0 = m29485H0(i8);
        int i11 = iM29485H0 + i10;
        int i12 = this.f26322o;
        if (i11 <= i12) {
            this.f26321n.seek(iM29485H0);
            this.f26321n.write(bArr, i9, i10);
            return;
        }
        int i13 = i12 - iM29485H0;
        this.f26321n.seek(iM29485H0);
        this.f26321n.write(bArr, i9, i13);
        this.f26321n.seek(16L);
        this.f26321n.write(bArr, i9 + i13, i10 - i13);
    }

    /* JADX INFO: renamed from: D0 */
    private void m29484D0(int i8) throws IOException {
        this.f26321n.setLength(i8);
        this.f26321n.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public int m29485H0(int i8) {
        int i9 = this.f26322o;
        return i8 < i9 ? i8 : (i8 + 16) - i9;
    }

    /* JADX INFO: renamed from: L0 */
    private void m29486L0(int i8, int i9, int i10, int i11) throws IOException {
        m29489P0(this.f26326s, i8, i9, i10, i11);
        this.f26321n.seek(0L);
        this.f26321n.write(this.f26326s);
    }

    /* JADX INFO: renamed from: M0 */
    private static void m29487M0(byte[] bArr, int i8, int i9) {
        bArr[i8] = (byte) (i9 >> 24);
        bArr[i8 + 1] = (byte) (i9 >> 16);
        bArr[i8 + 2] = (byte) (i9 >> 8);
        bArr[i8 + 3] = (byte) i9;
    }

    /* JADX INFO: renamed from: O */
    private static void m29488O(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileM29491Y = m29491Y(file2);
        try {
            randomAccessFileM29491Y.setLength(4096L);
            randomAccessFileM29491Y.seek(0L);
            byte[] bArr = new byte[16];
            m29489P0(bArr, 4096, 0, 0, 0);
            randomAccessFileM29491Y.write(bArr);
            randomAccessFileM29491Y.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileM29491Y.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: P0 */
    private static void m29489P0(byte[] bArr, int... iArr) {
        int i8 = 0;
        for (int i9 : iArr) {
            m29487M0(bArr, i8, i9);
            i8 += 4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static Object m29490X(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: Y */
    private static RandomAccessFile m29491Y(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    /* JADX INFO: renamed from: Z */
    private b m29492Z(int i8) throws IOException {
        if (i8 == 0) {
            return b.f26330c;
        }
        this.f26321n.seek(i8);
        return new b(i8, this.f26321n.readInt());
    }

    /* JADX INFO: renamed from: c0 */
    private void m29496c0() throws IOException {
        this.f26321n.seek(0L);
        this.f26321n.readFully(this.f26326s);
        int iM29497d0 = m29497d0(this.f26326s, 0);
        this.f26322o = iM29497d0;
        if (iM29497d0 <= this.f26321n.length()) {
            this.f26323p = m29497d0(this.f26326s, 4);
            int iM29497d1 = m29497d0(this.f26326s, 8);
            int iM29497d2 = m29497d0(this.f26326s, 12);
            this.f26324q = m29492Z(iM29497d1);
            this.f26325r = m29492Z(iM29497d2);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f26322o + ", Actual length: " + this.f26321n.length());
    }

    /* JADX INFO: renamed from: d0 */
    private static int m29497d0(byte[] bArr, int i8) {
        return ((bArr[i8] & 255) << 24) + ((bArr[i8 + 1] & 255) << 16) + ((bArr[i8 + 2] & 255) << 8) + (bArr[i8 + 3] & 255);
    }

    /* JADX INFO: renamed from: k0 */
    private int m29499k0() {
        return this.f26322o - m29502F0();
    }

    /* JADX INFO: renamed from: v */
    private void m29500v(int i8) throws IOException {
        int i9 = i8 + 4;
        int iM29499k0 = m29499k0();
        if (iM29499k0 >= i9) {
            return;
        }
        int i10 = this.f26322o;
        do {
            iM29499k0 += i10;
            i10 <<= 1;
        } while (iM29499k0 < i9);
        m29484D0(i10);
        b bVar = this.f26325r;
        int iM29485H0 = m29485H0(bVar.f26331a + 4 + bVar.f26332b);
        if (iM29485H0 < this.f26324q.f26331a) {
            FileChannel channel = this.f26321n.getChannel();
            channel.position(this.f26322o);
            long j8 = iM29485H0 - 4;
            if (channel.transferTo(16L, j8, channel) != j8) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i11 = this.f26325r.f26331a;
        int i12 = this.f26324q.f26331a;
        if (i11 < i12) {
            int i13 = (this.f26322o + i11) - 16;
            m29486L0(i10, this.f26323p, i12, i13);
            this.f26325r = new b(i13, this.f26325r.f26332b);
        } else {
            m29486L0(i10, this.f26323p, i12, i11);
        }
        this.f26322o = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public void m29501y0(int i8, byte[] bArr, int i9, int i10) throws IOException {
        int iM29485H0 = m29485H0(i8);
        int i11 = iM29485H0 + i10;
        int i12 = this.f26322o;
        if (i11 <= i12) {
            this.f26321n.seek(iM29485H0);
            this.f26321n.readFully(bArr, i9, i10);
            return;
        }
        int i13 = i12 - iM29485H0;
        this.f26321n.seek(iM29485H0);
        this.f26321n.readFully(bArr, i9, i13);
        this.f26321n.seek(16L);
        this.f26321n.readFully(bArr, i9 + i13, i10 - i13);
    }

    /* JADX INFO: renamed from: F0 */
    public int m29502F0() {
        if (this.f26323p == 0) {
            return 16;
        }
        b bVar = this.f26325r;
        int i8 = bVar.f26331a;
        int i9 = this.f26324q.f26331a;
        return i8 >= i9 ? (i8 - i9) + 4 + bVar.f26332b + 16 : (((i8 + 4) + bVar.f26332b) + this.f26322o) - i9;
    }

    /* JADX INFO: renamed from: J */
    public synchronized void m29503J(d dVar) {
        int iM29485H0 = this.f26324q.f26331a;
        for (int i8 = 0; i8 < this.f26323p; i8++) {
            b bVarM29492Z = m29492Z(iM29485H0);
            dVar.mo29509a(new c(this, bVarM29492Z, null), bVarM29492Z.f26332b);
            iM29485H0 = m29485H0(bVarM29492Z.f26331a + 4 + bVarM29492Z.f26332b);
        }
    }

    /* JADX INFO: renamed from: V */
    public synchronized boolean m29504V() {
        return this.f26323p == 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f26321n.close();
    }

    /* JADX INFO: renamed from: m */
    public void m29505m(byte[] bArr) {
        m29506n(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: n */
    public synchronized void m29506n(byte[] bArr, int i8, int i9) {
        int iM29485H0;
        try {
            m29490X(bArr, "buffer");
            if ((i8 | i9) < 0 || i9 > bArr.length - i8) {
                throw new IndexOutOfBoundsException();
            }
            m29500v(i9);
            boolean zM29504V = m29504V();
            if (zM29504V) {
                iM29485H0 = 16;
            } else {
                b bVar = this.f26325r;
                iM29485H0 = m29485H0(bVar.f26331a + 4 + bVar.f26332b);
            }
            b bVar2 = new b(iM29485H0, i9);
            m29487M0(this.f26326s, 0, i9);
            m29483A0(bVar2.f26331a, this.f26326s, 0, 4);
            m29483A0(bVar2.f26331a + 4, bArr, i8, i9);
            m29486L0(this.f26322o, this.f26323p + 1, zM29504V ? bVar2.f26331a : this.f26324q.f26331a, bVar2.f26331a);
            this.f26325r = bVar2;
            this.f26323p++;
            if (zM29504V) {
                this.f26324q = bVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public synchronized void m29507n0() {
        try {
            if (m29504V()) {
                throw new NoSuchElementException();
            }
            if (this.f26323p == 1) {
                m29508r();
            } else {
                b bVar = this.f26324q;
                int iM29485H0 = m29485H0(bVar.f26331a + 4 + bVar.f26332b);
                m29501y0(iM29485H0, this.f26326s, 0, 4);
                int iM29497d0 = m29497d0(this.f26326s, 0);
                m29486L0(this.f26322o, this.f26323p - 1, iM29485H0, this.f26325r.f26331a);
                this.f26323p--;
                this.f26324q = new b(iM29485H0, iM29497d0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: r */
    public synchronized void m29508r() {
        try {
            m29486L0(4096, 0, 0, 0);
            this.f26323p = 0;
            b bVar = b.f26330c;
            this.f26324q = bVar;
            this.f26325r = bVar;
            if (this.f26322o > 4096) {
                m29484D0(4096);
            }
            this.f26322o = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f26322o);
        sb.append(", size=");
        sb.append(this.f26323p);
        sb.append(", first=");
        sb.append(this.f26324q);
        sb.append(", last=");
        sb.append(this.f26325r);
        sb.append(", element lengths=[");
        try {
            m29503J(new a(sb));
        } catch (IOException e9) {
            f26320t.log(Level.WARNING, "read error", (Throwable) e9);
        }
        sb.append("]]");
        return sb.toString();
    }
}
