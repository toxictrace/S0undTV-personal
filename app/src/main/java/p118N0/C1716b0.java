package p118N0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import p010B0.AbstractC0129U;
import p010B0.InterfaceC0126Q;
import p046F0.C0453c;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: N0.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1716b0 implements InterfaceC1739x {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f7517a;

    /* JADX INFO: renamed from: b */
    private final C1735t f7518b;

    /* JADX INFO: renamed from: N0.b0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements InterfaceC1739x.b {
        /* JADX WARN: Code duplicated, block: B:22:0x0045  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [N0.b0$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // p118N0.InterfaceC1739x.b
        /* JADX INFO: renamed from: a */
        public InterfaceC1739x mo8210a(InterfaceC1739x.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecM8211b = m8211b(aVar);
                try {
                    AbstractC0129U.m294a("configureCodec");
                    Surface surface = aVar.f7585d;
                    mediaCodecM8211b.configure(aVar.f7583b, surface, aVar.f7586e, (surface == null && aVar.f7582a.f7407k && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    AbstractC0129U.m295b();
                    AbstractC0129U.m294a("startCodec");
                    mediaCodecM8211b.start();
                    AbstractC0129U.m295b();
                    return new C1716b0(mediaCodecM8211b, aVar.f7587f);
                } catch (IOException e9) {
                    e = e9;
                    mediaCodec = mediaCodecM8211b;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                } catch (RuntimeException e10) {
                    e = e10;
                    mediaCodec = mediaCodecM8211b;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (RuntimeException e12) {
                e = e12;
            }
        }

        /* JADX INFO: renamed from: b */
        protected MediaCodec m8211b(InterfaceC1739x.a aVar) throws IOException {
            AbstractC1315o.m5662p(aVar.f7582a);
            String str = aVar.f7582a.f7397a;
            AbstractC0129U.m294a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            AbstractC0129U.m295b();
            return mediaCodecCreateByCodecName;
        }
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m8189u(C1716b0 c1716b0, InterfaceC1739x.d dVar, MediaCodec mediaCodec, long j8, long j9) {
        c1716b0.getClass();
        dVar.mo8288a(c1716b0, j8, j9);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: a */
    public void mo8190a(int i8, int i9, C0453c c0453c, long j8, int i10) {
        this.f7517a.queueSecureInputBuffer(i8, i9, c0453c.m2120a(), j8, i10);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: b */
    public void mo8191b() {
        C1735t c1735t;
        try {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 30 && i8 < 33) {
                this.f7517a.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && (c1735t = this.f7518b) != null) {
                c1735t.m8280d(this.f7517a);
            }
            this.f7517a.release();
        }
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: c */
    public void mo8192c(Bundle bundle) {
        this.f7517a.setParameters(bundle);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: d */
    public void mo8193d(int i8, int i9, int i10, long j8, int i11) {
        this.f7517a.queueInputBuffer(i8, i9, i10, j8, i11);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: e */
    public boolean mo8194e() {
        return false;
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: f */
    public void mo8195f(List list) {
        this.f7517a.subscribeToVendorParameters(list);
    }

    @Override // p118N0.InterfaceC1739x
    public void flush() {
        this.f7517a.flush();
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: g */
    public MediaFormat mo8196g() {
        return this.f7517a.getOutputFormat();
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: h */
    public void mo8197h() {
        this.f7517a.detachOutputSurface();
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: i */
    public /* synthetic */ boolean mo8198i(InterfaceC1739x.c cVar) {
        return AbstractC1738w.m8284a(this, cVar);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: j */
    public void mo8199j(List list) {
        this.f7517a.unsubscribeFromVendorParameters(list);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: k */
    public void mo8200k(int i8, long j8) {
        this.f7517a.releaseOutputBuffer(i8, j8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: l */
    public int mo8201l() {
        return this.f7517a.dequeueInputBuffer(0L);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: m */
    public int mo8202m(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f7517a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: n */
    public void mo8203n(int i8, boolean z8) {
        this.f7517a.releaseOutputBuffer(i8, z8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: o */
    public void mo8204o(int i8) {
        this.f7517a.setVideoScalingMode(i8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: p */
    public ByteBuffer mo8205p(int i8) {
        return this.f7517a.getInputBuffer(i8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: q */
    public void mo8206q(Surface surface) {
        this.f7517a.setOutputSurface(surface);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: r */
    public ByteBuffer mo8207r(int i8) {
        return this.f7517a.getOutputBuffer(i8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: s */
    public void mo8208s(final InterfaceC1739x.d dVar, Handler handler) {
        this.f7517a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: N0.a0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j8, long j9) {
                C1716b0.m8189u(this.f7515a, dVar, mediaCodec, j8, j9);
            }
        }, handler);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void mo8209t(InterfaceC0126Q interfaceC0126Q) {
        AbstractC1738w.m8285b(this, interfaceC0126Q);
    }

    private C1716b0(MediaCodec mediaCodec, C1735t c1735t) {
        this.f7517a = mediaCodec;
        this.f7518b = c1735t;
        if (Build.VERSION.SDK_INT < 35 || c1735t == null) {
            return;
        }
        c1735t.m8278b(mediaCodec);
    }
}
