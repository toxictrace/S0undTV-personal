package com.bumptech.glide.integration.webp;

/* JADX INFO: renamed from: com.bumptech.glide.integration.webp.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4426a {

    /* JADX INFO: renamed from: a */
    public final int f20612a;

    /* JADX INFO: renamed from: b */
    public final int f20613b;

    /* JADX INFO: renamed from: c */
    public final int f20614c;

    /* JADX INFO: renamed from: d */
    public final int f20615d;

    /* JADX INFO: renamed from: e */
    public final int f20616e;

    /* JADX INFO: renamed from: f */
    public final int f20617f;

    /* JADX INFO: renamed from: g */
    public final boolean f20618g;

    /* JADX INFO: renamed from: h */
    public final boolean f20619h;

    C4426a(int i8, WebpFrame webpFrame) {
        this.f20612a = i8;
        this.f20613b = webpFrame.getXOffest();
        this.f20614c = webpFrame.getYOffest();
        this.f20615d = webpFrame.getWidth();
        this.f20616e = webpFrame.getHeight();
        this.f20617f = webpFrame.getDurationMs();
        this.f20618g = webpFrame.isBlendWithPreviousFrame();
        this.f20619h = webpFrame.shouldDisposeToBackgroundColor();
    }

    public String toString() {
        return "frameNumber=" + this.f20612a + ", xOffset=" + this.f20613b + ", yOffset=" + this.f20614c + ", width=" + this.f20615d + ", height=" + this.f20616e + ", duration=" + this.f20617f + ", blendPreviousFrame=" + this.f20618g + ", disposeBackgroundColor=" + this.f20619h;
    }
}
