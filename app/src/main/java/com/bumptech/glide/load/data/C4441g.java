package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4441g extends FilterInputStream {

    /* JADX INFO: renamed from: p */
    private static final byte[] f20683p;

    /* JADX INFO: renamed from: q */
    private static final int f20684q;

    /* JADX INFO: renamed from: r */
    private static final int f20685r;

    /* JADX INFO: renamed from: n */
    private final byte f20686n;

    /* JADX INFO: renamed from: o */
    private int f20687o;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f20683p = bArr;
        int length = bArr.length;
        f20684q = length;
        f20685r = length + 2;
    }

    public C4441g(InputStream inputStream, int i8) {
        super(inputStream);
        if (i8 >= -1 && i8 <= 8) {
            this.f20686n = (byte) i8;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i8);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i8;
        int i9;
        int i10 = this.f20687o;
        if (i10 < 2 || i10 > (i9 = f20685r)) {
            i8 = super.read();
        } else {
            i8 = i10 == i9 ? this.f20686n : f20683p[i10 - 2] & 255;
        }
        if (i8 != -1) {
            this.f20687o++;
        }
        return i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j8) throws IOException {
        long jSkip = super.skip(j8);
        if (jSkip > 0) {
            this.f20687o = (int) (((long) this.f20687o) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        int i10;
        int i11 = this.f20687o;
        int i12 = f20685r;
        if (i11 > i12) {
            i10 = super.read(bArr, i8, i9);
        } else if (i11 == i12) {
            bArr[i8] = this.f20686n;
            i10 = 1;
        } else if (i11 < 2) {
            i10 = super.read(bArr, i8, 2 - i11);
        } else {
            int iMin = Math.min(i12 - i11, i9);
            System.arraycopy(f20683p, this.f20687o - 2, bArr, i8, iMin);
            i10 = iMin;
        }
        if (i10 > 0) {
            this.f20687o += i10;
        }
        return i10;
    }
}
