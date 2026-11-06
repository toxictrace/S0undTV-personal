package p405r5;

import java.io.OutputStream;

/* JADX INFO: renamed from: r5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7138b extends OutputStream {

    /* JADX INFO: renamed from: n */
    private long f31107n = 0;

    C7138b() {
    }

    /* JADX INFO: renamed from: a */
    long m33648a() {
        return this.f31107n;
    }

    @Override // java.io.OutputStream
    public void write(int i8) {
        this.f31107n++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f31107n += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i8, int i9) {
        int i10;
        if (i8 >= 0 && i8 <= bArr.length && i9 >= 0 && (i10 = i8 + i9) <= bArr.length && i10 >= 0) {
            this.f31107n += (long) i9;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
