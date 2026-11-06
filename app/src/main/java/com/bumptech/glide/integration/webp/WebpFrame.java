package com.bumptech.glide.integration.webp;

import android.graphics.Bitmap;
import androidx.annotation.Keep;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class WebpFrame {
    static final int FRAME_DURATION_MS_FOR_MIN = 100;
    static final int MIN_FRAME_DURATION_MS = 11;
    boolean blendPreviousFrame;
    int delay;
    boolean disposeBackgroundColor;

    /* JADX INFO: renamed from: ih */
    int f20608ih;

    /* JADX INFO: renamed from: iw */
    int f20609iw;

    /* JADX INFO: renamed from: ix */
    int f20610ix;

    /* JADX INFO: renamed from: iy */
    int f20611iy;

    @Keep
    private long mNativePtr;

    WebpFrame(long j8, int i8, int i9, int i10, int i11, int i12, boolean z8, boolean z9) {
        this.mNativePtr = j8;
        this.f20610ix = i8;
        this.f20611iy = i9;
        this.f20609iw = i10;
        this.f20608ih = i11;
        this.delay = i12;
        this.blendPreviousFrame = z8;
        this.disposeBackgroundColor = z9;
        fixFrameDuration();
    }

    private void fixFrameDuration() {
        if (this.delay < 11) {
            this.delay = FRAME_DURATION_MS_FOR_MIN;
        }
    }

    private native void nativeDispose();

    private native void nativeFinalize();

    private native void nativeRenderFrame(int i8, int i9, Bitmap bitmap);

    public void dispose() {
        nativeDispose();
    }

    protected void finalize() {
        nativeFinalize();
    }

    public int getDurationMs() {
        return this.delay;
    }

    public int getHeight() {
        return this.f20608ih;
    }

    public int getWidth() {
        return this.f20609iw;
    }

    public int getXOffest() {
        return this.f20610ix;
    }

    public int getYOffest() {
        return this.f20611iy;
    }

    public boolean isBlendWithPreviousFrame() {
        return this.blendPreviousFrame;
    }

    public void renderFrame(int i8, int i9, Bitmap bitmap) {
        nativeRenderFrame(i8, i9, bitmap);
    }

    public boolean shouldDisposeToBackgroundColor() {
        return this.disposeBackgroundColor;
    }
}
