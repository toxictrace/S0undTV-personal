package p118N0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;
import p010B0.AbstractC0129U;
import p010B0.InterfaceC0126Q;
import p046F0.C0453c;
import p086J4.InterfaceC1321u;

/* JADX INFO: renamed from: N0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1721f implements InterfaceC1739x {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f7524a;

    /* JADX INFO: renamed from: b */
    private final C1728m f7525b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1741z f7526c;

    /* JADX INFO: renamed from: d */
    private final C1735t f7527d;

    /* JADX INFO: renamed from: e */
    private boolean f7528e;

    /* JADX INFO: renamed from: f */
    private int f7529f;

    /* JADX INFO: renamed from: N0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC1739x.b {

        /* JADX INFO: renamed from: b */
        private final InterfaceC1321u f7530b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC1321u f7531c;

        /* JADX INFO: renamed from: d */
        private boolean f7532d;

        /* JADX INFO: renamed from: e */
        private boolean f7533e;

        public b(final int i8) {
            this(new InterfaceC1321u() { // from class: N0.g
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return C1721f.b.m8227c(i8);
                }
            }, new InterfaceC1321u() { // from class: N0.h
                @Override // p086J4.InterfaceC1321u
                public final Object get() {
                    return C1721f.b.m8226b(i8);
                }
            });
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ HandlerThread m8226b(int i8) {
            return new HandlerThread(C1721f.m8217A(i8));
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ HandlerThread m8227c(int i8) {
            return new HandlerThread(C1721f.m8225z(i8));
        }

        /* JADX INFO: renamed from: g */
        private static boolean m8228g() {
            return Build.VERSION.SDK_INT >= 36;
        }

        @Override // p118N0.InterfaceC1739x.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C1721f mo8210a(InterfaceC1739x.a aVar) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            InterfaceC1741z c1726k;
            int i8;
            String str = aVar.f7582a.f7397a;
            C1721f c1721f = null;
            try {
                AbstractC0129U.m294a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (this.f7532d && m8228g()) {
                        c1726k = new C1718c0(mediaCodecCreateByCodecName);
                        i8 = 4;
                    } else {
                        c1726k = new C1726k(mediaCodecCreateByCodecName, (HandlerThread) this.f7531c.get(), this.f7533e);
                        i8 = 0;
                    }
                    C1721f c1721f2 = new C1721f(mediaCodecCreateByCodecName, (HandlerThread) this.f7530b.get(), c1726k, aVar.f7587f);
                    try {
                        AbstractC0129U.m295b();
                        Surface surface = aVar.f7585d;
                        if (surface == null && aVar.f7582a.f7407k && Build.VERSION.SDK_INT >= 35) {
                            i8 |= 8;
                        }
                        c1721f2.m8219C(aVar.f7583b, surface, aVar.f7586e, i8);
                        return c1721f2;
                    } catch (Exception e9) {
                        exc = e9;
                        c1721f = c1721f2;
                        if (c1721f != null) {
                            c1721f.mo8191b();
                            throw exc;
                        }
                        if (mediaCodecCreateByCodecName == null) {
                            throw exc;
                        }
                        mediaCodecCreateByCodecName.release();
                        throw exc;
                    }
                } catch (Exception e10) {
                    exc = e10;
                }
            } catch (Exception e11) {
                exc = e11;
                mediaCodecCreateByCodecName = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m8230e(boolean z8) {
            this.f7532d = z8;
        }

        /* JADX INFO: renamed from: f */
        public void m8231f(boolean z8) {
            this.f7533e = z8;
        }

        public b(InterfaceC1321u interfaceC1321u, InterfaceC1321u interfaceC1321u2) {
            this.f7530b = interfaceC1321u;
            this.f7531c = interfaceC1321u2;
            this.f7532d = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static String m8217A(int i8) {
        return m8218B(i8, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* JADX INFO: renamed from: B */
    private static String m8218B(int i8, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i8 == 1) {
            sb.append("Audio");
        } else if (i8 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i8);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m8219C(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i8) {
        C1735t c1735t;
        this.f7525b.m8261h(this.f7524a);
        AbstractC0129U.m294a("configureCodec");
        this.f7524a.configure(mediaFormat, surface, mediaCrypto, i8);
        AbstractC0129U.m295b();
        this.f7526c.start();
        AbstractC0129U.m294a("startCodec");
        this.f7524a.start();
        AbstractC0129U.m295b();
        if (Build.VERSION.SDK_INT >= 35 && (c1735t = this.f7527d) != null) {
            c1735t.m8278b(this.f7524a);
        }
        this.f7529f = 1;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m8220u(C1721f c1721f, InterfaceC1739x.d dVar, MediaCodec mediaCodec, long j8, long j9) {
        c1721f.getClass();
        dVar.mo8288a(c1721f, j8, j9);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m8221v(C1721f c1721f, InterfaceC0126Q interfaceC0126Q) {
        c1721f.f7526c.mo8214b();
        interfaceC0126Q.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static String m8225z(int i8) {
        return m8218B(i8, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: a */
    public void mo8190a(int i8, int i9, C0453c c0453c, long j8, int i10) {
        this.f7526c.mo8213a(i8, i9, c0453c, j8, i10);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: b */
    public void mo8191b() {
        C1735t c1735t;
        C1735t c1735t2;
        try {
            if (this.f7529f == 1) {
                this.f7526c.shutdown();
                this.f7525b.m8263q();
            }
            this.f7529f = 2;
            if (this.f7528e) {
                return;
            }
            try {
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 30 && i8 < 33) {
                    this.f7524a.stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (c1735t2 = this.f7527d) != null) {
                    c1735t2.m8280d(this.f7524a);
                }
                this.f7524a.release();
                this.f7528e = true;
            }
        } catch (Throwable th) {
            if (!this.f7528e) {
                try {
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 30 && i9 < 33) {
                        this.f7524a.stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (c1735t = this.f7527d) != null) {
                        c1735t.m8280d(this.f7524a);
                    }
                    this.f7524a.release();
                    this.f7528e = true;
                }
            }
            throw th;
        }
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: c */
    public void mo8192c(Bundle bundle) {
        this.f7526c.mo8215c(bundle);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: d */
    public void mo8193d(int i8, int i9, int i10, long j8, int i11) {
        this.f7526c.mo8216d(i8, i9, i10, j8, i11);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: e */
    public boolean mo8194e() {
        return false;
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: f */
    public void mo8195f(List list) {
        this.f7524a.subscribeToVendorParameters(list);
    }

    @Override // p118N0.InterfaceC1739x
    public void flush() {
        this.f7526c.flush();
        this.f7524a.flush();
        this.f7525b.m8259e();
        this.f7524a.start();
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: g */
    public MediaFormat mo8196g() {
        return this.f7525b.m8260g();
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: h */
    public void mo8197h() {
        this.f7524a.detachOutputSurface();
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: i */
    public boolean mo8198i(InterfaceC1739x.c cVar) {
        this.f7525b.m8262p(cVar);
        return true;
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: j */
    public void mo8199j(List list) {
        this.f7524a.unsubscribeFromVendorParameters(list);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: k */
    public void mo8200k(int i8, long j8) {
        this.f7524a.releaseOutputBuffer(i8, j8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: l */
    public int mo8201l() {
        this.f7526c.mo8214b();
        return this.f7525b.m8257c();
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: m */
    public int mo8202m(MediaCodec.BufferInfo bufferInfo) {
        this.f7526c.mo8214b();
        return this.f7525b.m8258d(bufferInfo);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: n */
    public void mo8203n(int i8, boolean z8) {
        this.f7524a.releaseOutputBuffer(i8, z8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: o */
    public void mo8204o(int i8) {
        this.f7524a.setVideoScalingMode(i8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: p */
    public ByteBuffer mo8205p(int i8) {
        return this.f7524a.getInputBuffer(i8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: q */
    public void mo8206q(Surface surface) {
        this.f7524a.setOutputSurface(surface);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: r */
    public ByteBuffer mo8207r(int i8) {
        return this.f7524a.getOutputBuffer(i8);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: s */
    public void mo8208s(final InterfaceC1739x.d dVar, Handler handler) {
        this.f7524a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: N0.d
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j8, long j9) {
                C1721f.m8220u(this.f7520a, dVar, mediaCodec, j8, j9);
            }
        }, handler);
    }

    @Override // p118N0.InterfaceC1739x
    /* JADX INFO: renamed from: t */
    public void mo8209t(final InterfaceC0126Q interfaceC0126Q) {
        this.f7525b.m8264r(new InterfaceC0126Q() { // from class: N0.e
            @Override // p010B0.InterfaceC0126Q
            public final void run() {
                C1721f.m8221v(this.f7522a, interfaceC0126Q);
            }
        });
    }

    private C1721f(MediaCodec mediaCodec, HandlerThread handlerThread, InterfaceC1741z interfaceC1741z, C1735t c1735t) {
        this.f7524a = mediaCodec;
        this.f7525b = new C1728m(handlerThread);
        this.f7526c = interfaceC1741z;
        this.f7527d = c1735t;
        this.f7529f = 0;
    }
}
