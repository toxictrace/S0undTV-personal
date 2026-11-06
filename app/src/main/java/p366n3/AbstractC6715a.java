package p366n3;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p183U2.InterfaceC2529b;

/* JADX INFO: renamed from: n3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6715a {

    /* JADX INFO: renamed from: a */
    private static final AtomicReference f29477a = new AtomicReference();

    /* JADX INFO: renamed from: n3.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: a */
        final int f29480a;

        /* JADX INFO: renamed from: b */
        final int f29481b;

        /* JADX INFO: renamed from: c */
        final byte[] f29482c;

        b(byte[] bArr, int i8, int i9) {
            this.f29482c = bArr;
            this.f29480a = i8;
            this.f29481b = i9;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ByteBuffer m32264a(File file) throws Throwable {
        Throwable th;
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                    try {
                        channel.close();
                    } catch (IOException unused) {
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                    return mappedByteBufferLoad;
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (randomAccessFile == null) {
                        throw th;
                    }
                    try {
                        randomAccessFile.close();
                        throw th;
                    } catch (IOException unused4) {
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static ByteBuffer m32265b(InputStream inputStream) {
        return m32266c(inputStream, false);
    }

    /* JADX INFO: renamed from: c */
    public static ByteBuffer m32266c(InputStream inputStream, boolean z8) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] bArr = (byte[]) f29477a.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[16384];
        }
        while (true) {
            try {
                int i8 = inputStream.read(bArr);
                if (i8 < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i8);
            } catch (Throwable th) {
                f29477a.set(bArr);
                throw th;
            }
        }
        f29477a.set(bArr);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return z8 ? ByteBuffer.wrap(byteArray) : m32269f(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071 A[LOOP:3: B:36:0x006f->B:37:0x0071, LOOP_END] */
    /* JADX INFO: renamed from: d */
    public static ByteBuffer m32267d(InputStream inputStream, boolean z8, InterfaceC2529b interfaceC2529b) throws Throwable {
        Object obj;
        boolean z9;
        int size;
        int i8;
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = 0;
        do {
            obj = null;
            try {
                byte[] bArr = (byte[]) interfaceC2529b.mo12055e(16384, byte[].class);
                i8 = 0;
                while (i8 < 16384) {
                    try {
                        int i11 = inputStream.read(bArr, i8, 16384 - i8);
                        if (i11 == -1) {
                            break;
                        }
                        i8 += i11;
                    } catch (Throwable th) {
                        th = th;
                        z9 = false;
                        obj = bArr;
                        if (!z9) {
                            if (obj != null) {
                                interfaceC2529b.put(obj);
                            }
                            size = arrayList.size();
                            while (i9 < size) {
                                Object obj2 = arrayList.get(i9);
                                i9++;
                                interfaceC2529b.put((byte[]) obj2);
                            }
                        }
                        throw th;
                    }
                }
                if (i8 == 0) {
                    interfaceC2529b.put(bArr);
                    break;
                }
                arrayList.add(bArr);
                i10 += i8;
            } catch (Throwable th2) {
                th = th2;
                z9 = false;
            }
        } while (i8 >= 16384);
        ByteBuffer byteBufferAllocate = z8 ? ByteBuffer.allocate(i10) : ByteBuffer.allocateDirect(i10);
        int size2 = arrayList.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj3 = arrayList.get(i12);
            i12++;
            byte[] bArr2 = (byte[]) obj3;
            int iMin = Math.min(i10, 16384);
            byteBufferAllocate.put(bArr2, 0, iMin);
            i10 -= iMin;
            interfaceC2529b.put(bArr2);
        }
        arrayList.clear();
        try {
            return m32269f(byteBufferAllocate);
        } catch (Throwable th3) {
            th = th3;
            z9 = true;
            if (!z9) {
                if (obj != null) {
                    interfaceC2529b.put(obj);
                }
                size = arrayList.size();
                while (i9 < size) {
                    Object obj4 = arrayList.get(i9);
                    i9++;
                    interfaceC2529b.put((byte[]) obj4);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private static b m32268e(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: f */
    public static ByteBuffer m32269f(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m32270g(ByteBuffer byteBuffer) {
        b bVarM32268e = m32268e(byteBuffer);
        if (bVarM32268e != null && bVarM32268e.f29480a == 0 && bVarM32268e.f29481b == bVarM32268e.f29482c.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        m32269f(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: h */
    public static void m32271h(ByteBuffer byteBuffer, File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        m32269f(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                channel.write(byteBuffer);
                channel.force(false);
                channel.close();
                randomAccessFile.close();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static InputStream m32272i(ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }

    /* JADX INFO: renamed from: n3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends InputStream {

        /* JADX INFO: renamed from: n */
        private final ByteBuffer f29478n;

        /* JADX INFO: renamed from: o */
        private int f29479o = -1;

        a(ByteBuffer byteBuffer) {
            this.f29478n = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f29478n.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i8) {
            this.f29479o = this.f29478n.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f29478n.hasRemaining()) {
                return this.f29478n.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i8 = this.f29479o;
            if (i8 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f29478n.position(i8);
        }

        @Override // java.io.InputStream
        public long skip(long j8) {
            if (!this.f29478n.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j8, available());
            ByteBuffer byteBuffer = this.f29478n;
            byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
            return jMin;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) {
            if (!this.f29478n.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i9, available());
            this.f29478n.get(bArr, i8, iMin);
            return iMin;
        }
    }
}
