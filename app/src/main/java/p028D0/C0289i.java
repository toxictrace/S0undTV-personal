package p028D0;

import java.io.InputStream;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0289i extends InputStream {

    /* JADX INFO: renamed from: n */
    private final InterfaceC0287g f1085n;

    /* JADX INFO: renamed from: o */
    private final C0291k f1086o;

    /* JADX INFO: renamed from: s */
    private long f1090s;

    /* JADX INFO: renamed from: q */
    private boolean f1088q = false;

    /* JADX INFO: renamed from: r */
    private boolean f1089r = false;

    /* JADX INFO: renamed from: p */
    private final byte[] f1087p = new byte[1];

    public C0289i(InterfaceC0287g interfaceC0287g, C0291k c0291k) {
        this.f1085n = interfaceC0287g;
        this.f1086o = c0291k;
    }

    /* JADX INFO: renamed from: a */
    private void m1231a() {
        if (this.f1088q) {
            return;
        }
        this.f1085n.mo1221o(this.f1086o);
        this.f1088q = true;
    }

    /* JADX INFO: renamed from: b */
    public void m1232b() {
        m1231a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f1089r) {
            return;
        }
        this.f1085n.close();
        this.f1089r = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f1087p) == -1) {
            return -1;
        }
        return this.f1087p[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) {
        AbstractC1315o.m5667u(!this.f1089r);
        m1231a();
        int i10 = this.f1085n.read(bArr, i8, i9);
        if (i10 == -1) {
            return -1;
        }
        this.f1090s += (long) i10;
        return i10;
    }
}
