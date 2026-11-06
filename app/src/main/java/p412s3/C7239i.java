package p412s3;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: s3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7239i implements Closeable {

    /* JADX INFO: renamed from: n */
    private final int f31398n = 1179403647;

    /* JADX INFO: renamed from: o */
    private final FileChannel f31399o;

    public C7239i(File file) {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.f31399o = new FileInputStream(file).getChannel();
    }

    /* JADX INFO: renamed from: a */
    private long m34031a(AbstractC7234d abstractC7234d, long j8, long j9) {
        for (long j10 = 0; j10 < j8; j10++) {
            AbstractC7235e abstractC7235eMo34029b = abstractC7234d.mo34029b(j10);
            if (abstractC7235eMo34029b.f31391a == 1) {
                long j11 = abstractC7235eMo34029b.f31393c;
                if (j11 <= j9 && j9 <= abstractC7235eMo34029b.f31394d + j11) {
                    return (j9 - j11) + abstractC7235eMo34029b.f31392b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    /* JADX INFO: renamed from: J */
    protected long m34032J(ByteBuffer byteBuffer, long j8) throws IOException {
        m34035k(byteBuffer, j8, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC7234d m34033b() throws IOException {
        this.f31399o.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (m34032J(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sM34036m = m34036m(byteBufferAllocate, 4L);
        boolean z8 = m34036m(byteBufferAllocate, 5L) == 2;
        if (sM34036m == 1) {
            return new C7237g(z8, this);
        }
        if (sM34036m == 2) {
            return new C7238h(z8, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    /* JADX INFO: renamed from: c */
    public List m34034c() throws IOException {
        long j8;
        this.f31399o.position(0L);
        ArrayList arrayList = new ArrayList();
        AbstractC7234d abstractC7234dM34033b = m34033b();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(abstractC7234dM34033b.f31382a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j9 = abstractC7234dM34033b.f31387f;
        if (j9 == 65535) {
            j9 = abstractC7234dM34033b.mo34030c(0).f31395a;
        }
        long j10 = 0;
        while (true) {
            if (j10 >= j9) {
                j8 = 0;
                break;
            }
            AbstractC7235e abstractC7235eMo34029b = abstractC7234dM34033b.mo34029b(j10);
            if (abstractC7235eMo34029b.f31391a == 2) {
                j8 = abstractC7235eMo34029b.f31392b;
                break;
            }
            j10++;
        }
        if (j8 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j11 = 0;
        int i8 = 0;
        while (true) {
            AbstractC7233c abstractC7233cMo34028a = abstractC7234dM34033b.mo34028a(j8, i8);
            long j12 = j8;
            long j13 = abstractC7233cMo34028a.f31380a;
            if (j13 == 1) {
                arrayList2.add(Long.valueOf(abstractC7233cMo34028a.f31381b));
            } else if (j13 == 5) {
                j11 = abstractC7233cMo34028a.f31381b;
            }
            i8++;
            if (abstractC7233cMo34028a.f31380a == 0) {
                break;
            }
            j8 = j12;
            j9 = j9;
        }
        if (j11 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jM34031a = m34031a(abstractC7234dM34033b, j9, j11);
        int size = arrayList2.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList2.get(i9);
            i9++;
            arrayList.add(m34039v(byteBufferAllocate, ((Long) obj).longValue() + jM34031a));
        }
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f31399o.close();
    }

    /* JADX INFO: renamed from: k */
    protected void m34035k(ByteBuffer byteBuffer, long j8, int i8) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i8);
        long j9 = 0;
        while (j9 < i8) {
            int i9 = this.f31399o.read(byteBuffer, j8 + j9);
            if (i9 == -1) {
                throw new EOFException();
            }
            j9 += (long) i9;
        }
        byteBuffer.position(0);
    }

    /* JADX INFO: renamed from: m */
    protected short m34036m(ByteBuffer byteBuffer, long j8) throws IOException {
        m34035k(byteBuffer, j8, 1);
        return (short) (byteBuffer.get() & 255);
    }

    /* JADX INFO: renamed from: n */
    protected int m34037n(ByteBuffer byteBuffer, long j8) throws IOException {
        m34035k(byteBuffer, j8, 2);
        return byteBuffer.getShort() & 65535;
    }

    /* JADX INFO: renamed from: r */
    protected long m34038r(ByteBuffer byteBuffer, long j8) throws IOException {
        m34035k(byteBuffer, j8, 8);
        return byteBuffer.getLong();
    }

    /* JADX INFO: renamed from: v */
    protected String m34039v(ByteBuffer byteBuffer, long j8) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j9 = 1 + j8;
            short sM34036m = m34036m(byteBuffer, j8);
            if (sM34036m == 0) {
                return sb.toString();
            }
            sb.append((char) sM34036m);
            j8 = j9;
        }
    }
}
