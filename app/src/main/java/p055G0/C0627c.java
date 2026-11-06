package p055G0;

import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: G0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0627c {

    /* JADX INFO: renamed from: a */
    public int f2523a;

    /* JADX INFO: renamed from: b */
    public int f2524b;

    /* JADX INFO: renamed from: c */
    public int f2525c;

    /* JADX INFO: renamed from: d */
    public int f2526d;

    /* JADX INFO: renamed from: e */
    public int f2527e;

    /* JADX INFO: renamed from: f */
    public int f2528f;

    /* JADX INFO: renamed from: g */
    public int f2529g;

    /* JADX INFO: renamed from: h */
    public int f2530h;

    /* JADX INFO: renamed from: i */
    public int f2531i;

    /* JADX INFO: renamed from: j */
    public int f2532j;

    /* JADX INFO: renamed from: k */
    public long f2533k;

    /* JADX INFO: renamed from: l */
    public int f2534l;

    /* JADX INFO: renamed from: b */
    private void m2870b(long j8, int i8) {
        this.f2533k += j8;
        this.f2534l += i8;
    }

    /* JADX INFO: renamed from: a */
    public void m2871a(long j8) {
        m2870b(j8, 1);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m2872c() {
    }

    public String toString() {
        return AbstractC0144e0.m332G("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f2523a), Integer.valueOf(this.f2524b), Integer.valueOf(this.f2525c), Integer.valueOf(this.f2526d), Integer.valueOf(this.f2527e), Integer.valueOf(this.f2528f), Integer.valueOf(this.f2529g), Integer.valueOf(this.f2530h), Integer.valueOf(this.f2531i), Integer.valueOf(this.f2532j), Long.valueOf(this.f2533k), Integer.valueOf(this.f2534l));
    }
}
