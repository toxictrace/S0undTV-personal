package pl.droidsonroids.gif;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class GifInfoHandle {

    /* JADX INFO: renamed from: a */
    private volatile long f29971a;

    static {
        AbstractC6931e.m32949b();
    }

    GifInfoHandle(byte[] bArr) {
        this.f29971a = openByteArray(bArr);
    }

    private static native void free(long j8);

    private static native int getCurrentFrameIndex(long j8);

    private static native int getCurrentLoop(long j8);

    private static native int getCurrentPosition(long j8);

    private static native int getDuration(long j8);

    private static native int getHeight(long j8);

    private static native int getLoopCount(long j8);

    private static native int getNativeErrorCode(long j8);

    private static native int getNumberOfFrames(long j8);

    private static native int getWidth(long j8);

    private static native boolean isOpaque(long j8);

    static native long openByteArray(byte[] bArr);

    private static native long renderFrame(long j8, Bitmap bitmap);

    private static native boolean reset(long j8);

    private static native long restoreRemainder(long j8);

    private static native void saveRemainder(long j8);

    private static native void seekToTime(long j8, int i8, Bitmap bitmap);

    private static native void setLoopCount(long j8, char c9);

    /* JADX INFO: renamed from: a */
    synchronized int m32913a() {
        return getCurrentFrameIndex(this.f29971a);
    }

    /* JADX INFO: renamed from: b */
    synchronized int m32914b() {
        return getCurrentLoop(this.f29971a);
    }

    /* JADX INFO: renamed from: c */
    synchronized int m32915c() {
        return getCurrentPosition(this.f29971a);
    }

    /* JADX INFO: renamed from: d */
    synchronized int m32916d() {
        return getDuration(this.f29971a);
    }

    /* JADX INFO: renamed from: e */
    synchronized int m32917e() {
        return getHeight(this.f29971a);
    }

    /* JADX INFO: renamed from: f */
    synchronized int m32918f() {
        return getLoopCount(this.f29971a);
    }

    protected void finalize() throws Throwable {
        try {
            m32924l();
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: g */
    synchronized int m32919g() {
        return getNativeErrorCode(this.f29971a);
    }

    /* JADX INFO: renamed from: h */
    synchronized int m32920h() {
        return getNumberOfFrames(this.f29971a);
    }

    /* JADX INFO: renamed from: i */
    synchronized int m32921i() {
        return getWidth(this.f29971a);
    }

    /* JADX INFO: renamed from: j */
    synchronized boolean m32922j() {
        return isOpaque(this.f29971a);
    }

    /* JADX INFO: renamed from: k */
    synchronized boolean m32923k() {
        return this.f29971a == 0;
    }

    /* JADX INFO: renamed from: l */
    synchronized void m32924l() {
        free(this.f29971a);
        this.f29971a = 0L;
    }

    /* JADX INFO: renamed from: m */
    synchronized long m32925m(Bitmap bitmap) {
        return renderFrame(this.f29971a, bitmap);
    }

    /* JADX INFO: renamed from: n */
    synchronized boolean m32926n() {
        return reset(this.f29971a);
    }

    /* JADX INFO: renamed from: o */
    synchronized long m32927o() {
        return restoreRemainder(this.f29971a);
    }

    /* JADX INFO: renamed from: p */
    synchronized void m32928p() {
        saveRemainder(this.f29971a);
    }

    /* JADX INFO: renamed from: q */
    synchronized void m32929q(int i8, Bitmap bitmap) {
        seekToTime(this.f29971a, i8, bitmap);
    }

    /* JADX INFO: renamed from: r */
    void m32930r(int i8) {
        if (i8 < 0 || i8 > 65535) {
            throw new IllegalArgumentException("Loop count of range <0, 65535>");
        }
        synchronized (this) {
            setLoopCount(this.f29971a, (char) i8);
        }
    }
}
