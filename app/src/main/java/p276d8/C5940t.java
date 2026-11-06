package p276d8;

import java.io.RandomAccessFile;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5940t extends AbstractC5930j {

    /* JADX INFO: renamed from: r */
    private final RandomAccessFile f26487r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5940t(boolean z8, RandomAccessFile randomAccessFile) {
        super(z8);
        AbstractC6232n.m31003e(randomAccessFile, "randomAccessFile");
        this.f26487r = randomAccessFile;
    }

    @Override // p276d8.AbstractC5930j
    /* JADX INFO: renamed from: J */
    protected synchronized int mo29823J(long j8, byte[] bArr, int i8, int i9) {
        AbstractC6232n.m31003e(bArr, "array");
        this.f26487r.seek(j8);
        int i10 = 0;
        while (i10 < i9) {
            int i11 = this.f26487r.read(bArr, i8, i9 - i10);
            if (i11 == -1) {
                if (i10 != 0) {
                    break;
                }
                return -1;
            }
            i10 += i11;
        }
        return i10;
    }

    @Override // p276d8.AbstractC5930j
    /* JADX INFO: renamed from: O */
    protected synchronized long mo29824O() {
        return this.f26487r.length();
    }

    @Override // p276d8.AbstractC5930j
    /* JADX INFO: renamed from: V */
    protected synchronized void mo29825V(long j8, byte[] bArr, int i8, int i9) {
        AbstractC6232n.m31003e(bArr, "array");
        this.f26487r.seek(j8);
        this.f26487r.write(bArr, i8, i9);
    }

    @Override // p276d8.AbstractC5930j
    /* JADX INFO: renamed from: r */
    protected synchronized void mo29829r() {
        this.f26487r.close();
    }

    @Override // p276d8.AbstractC5930j
    /* JADX INFO: renamed from: v */
    protected synchronized void mo29830v() {
        this.f26487r.getFD().sync();
    }
}
