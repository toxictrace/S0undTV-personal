package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;
import p183U2.InterfaceC2529b;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4437c extends OutputStream {

    /* JADX INFO: renamed from: n */
    private final OutputStream f20676n;

    /* JADX INFO: renamed from: o */
    private byte[] f20677o;

    /* JADX INFO: renamed from: p */
    private InterfaceC2529b f20678p;

    /* JADX INFO: renamed from: q */
    private int f20679q;

    public C4437c(OutputStream outputStream, InterfaceC2529b interfaceC2529b) {
        this(outputStream, interfaceC2529b, 65536);
    }

    /* JADX INFO: renamed from: a */
    private void m23280a() throws IOException {
        int i8 = this.f20679q;
        if (i8 > 0) {
            this.f20676n.write(this.f20677o, 0, i8);
            this.f20679q = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23281b() throws IOException {
        if (this.f20679q == this.f20677o.length) {
            m23280a();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m23282c() {
        byte[] bArr = this.f20677o;
        if (bArr != null) {
            this.f20678p.put(bArr);
            this.f20677o = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f20676n.close();
            m23282c();
        } catch (Throwable th) {
            this.f20676n.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m23280a();
        this.f20676n.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i8) throws IOException {
        byte[] bArr = this.f20677o;
        int i9 = this.f20679q;
        this.f20679q = i9 + 1;
        bArr[i9] = (byte) i8;
        m23281b();
    }

    C4437c(OutputStream outputStream, InterfaceC2529b interfaceC2529b, int i8) {
        this.f20676n = outputStream;
        this.f20678p = interfaceC2529b;
        this.f20677o = (byte[]) interfaceC2529b.mo12055e(i8, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i8, int i9) throws IOException {
        int i10 = 0;
        do {
            int i11 = i9 - i10;
            int i12 = i8 + i10;
            int i13 = this.f20679q;
            if (i13 == 0 && i11 >= this.f20677o.length) {
                this.f20676n.write(bArr, i12, i11);
                return;
            }
            int iMin = Math.min(i11, this.f20677o.length - i13);
            System.arraycopy(bArr, i12, this.f20677o, this.f20679q, iMin);
            this.f20679q += iMin;
            i10 += iMin;
            m23281b();
        } while (i10 < i9);
    }
}
