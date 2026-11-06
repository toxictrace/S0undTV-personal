package p118N0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p010B0.AbstractC0144e0;
import p010B0.C0147g;
import p010B0.InterfaceC0126Q;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: N0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1728m extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b */
    private final HandlerThread f7554b;

    /* JADX INFO: renamed from: c */
    private Handler f7555c;

    /* JADX INFO: renamed from: h */
    private MediaFormat f7560h;

    /* JADX INFO: renamed from: i */
    private MediaFormat f7561i;

    /* JADX INFO: renamed from: j */
    private MediaCodec.CodecException f7562j;

    /* JADX INFO: renamed from: k */
    private MediaCodec.CryptoException f7563k;

    /* JADX INFO: renamed from: l */
    private long f7564l;

    /* JADX INFO: renamed from: m */
    private boolean f7565m;

    /* JADX INFO: renamed from: n */
    private IllegalStateException f7566n;

    /* JADX INFO: renamed from: o */
    private InterfaceC1739x.c f7567o;

    /* JADX INFO: renamed from: a */
    private final Object f7553a = new Object();

    /* JADX INFO: renamed from: d */
    private final C0147g f7556d = new C0147g();

    /* JADX INFO: renamed from: e */
    private final C0147g f7557e = new C0147g();

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f7558f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    private final ArrayDeque f7559g = new ArrayDeque();

    C1728m(HandlerThread handlerThread) {
        this.f7554b = handlerThread;
    }

    /* JADX INFO: renamed from: b */
    private void m8248b(MediaFormat mediaFormat) {
        this.f7557e.m453a(-2);
        this.f7559g.add(mediaFormat);
    }

    /* JADX INFO: renamed from: f */
    private void m8249f() {
        if (!this.f7559g.isEmpty()) {
            this.f7561i = (MediaFormat) this.f7559g.getLast();
        }
        this.f7556d.m454b();
        this.f7557e.m454b();
        this.f7558f.clear();
        this.f7559g.clear();
    }

    /* JADX INFO: renamed from: i */
    private boolean m8250i() {
        return this.f7564l > 0 || this.f7565m;
    }

    /* JADX INFO: renamed from: j */
    private void m8251j() {
        m8252k();
        m8254m();
        m8253l();
    }

    /* JADX INFO: renamed from: k */
    private void m8252k() {
        IllegalStateException illegalStateException = this.f7566n;
        if (illegalStateException == null) {
            return;
        }
        this.f7566n = null;
        throw illegalStateException;
    }

    /* JADX INFO: renamed from: l */
    private void m8253l() {
        MediaCodec.CryptoException cryptoException = this.f7563k;
        if (cryptoException == null) {
            return;
        }
        this.f7563k = null;
        throw cryptoException;
    }

    /* JADX INFO: renamed from: m */
    private void m8254m() {
        MediaCodec.CodecException codecException = this.f7562j;
        if (codecException == null) {
            return;
        }
        this.f7562j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m8255n() {
        synchronized (this.f7553a) {
            try {
                if (this.f7565m) {
                    return;
                }
                long j8 = this.f7564l - 1;
                this.f7564l = j8;
                if (j8 > 0) {
                    return;
                }
                if (j8 < 0) {
                    m8256o(new IllegalStateException());
                } else {
                    m8249f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private void m8256o(IllegalStateException illegalStateException) {
        synchronized (this.f7553a) {
            this.f7566n = illegalStateException;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m8257c() {
        synchronized (this.f7553a) {
            try {
                m8251j();
                int iM456e = -1;
                if (m8250i()) {
                    return -1;
                }
                if (!this.f7556d.m455d()) {
                    iM456e = this.f7556d.m456e();
                }
                return iM456e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public int m8258d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f7553a) {
            try {
                m8251j();
                if (m8250i()) {
                    return -1;
                }
                if (this.f7557e.m455d()) {
                    return -1;
                }
                int iM456e = this.f7557e.m456e();
                if (iM456e >= 0) {
                    AbstractC1315o.m5662p(this.f7560h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f7558f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iM456e == -2) {
                    this.f7560h = (MediaFormat) this.f7559g.remove();
                }
                return iM456e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m8259e() {
        synchronized (this.f7553a) {
            this.f7564l++;
            ((Handler) AbstractC0144e0.m396i(this.f7555c)).post(new Runnable() { // from class: N0.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7552n.m8255n();
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public MediaFormat m8260g() {
        MediaFormat mediaFormat;
        synchronized (this.f7553a) {
            try {
                mediaFormat = this.f7560h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: h */
    public void m8261h(MediaCodec mediaCodec) {
        AbstractC1315o.m5667u(this.f7555c == null);
        this.f7554b.start();
        Handler handler = new Handler(this.f7554b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f7555c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f7553a) {
            this.f7563k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f7553a) {
            this.f7562j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i8) {
        synchronized (this.f7553a) {
            try {
                this.f7556d.m453a(i8);
                InterfaceC1739x.c cVar = this.f7567o;
                if (cVar != null) {
                    cVar.mo8130b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i8, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f7553a) {
            try {
                MediaFormat mediaFormat = this.f7561i;
                if (mediaFormat != null) {
                    m8248b(mediaFormat);
                    this.f7561i = null;
                }
                this.f7557e.m453a(i8);
                this.f7558f.add(bufferInfo);
                InterfaceC1739x.c cVar = this.f7567o;
                if (cVar != null) {
                    cVar.mo8129a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f7553a) {
            m8248b(mediaFormat);
            this.f7561i = null;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m8262p(InterfaceC1739x.c cVar) {
        synchronized (this.f7553a) {
            this.f7567o = cVar;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m8263q() {
        synchronized (this.f7553a) {
            this.f7565m = true;
            this.f7554b.quit();
            m8249f();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m8264r(InterfaceC0126Q interfaceC0126Q) {
        synchronized (this.f7553a) {
            m8251j();
            interfaceC0126Q.run();
        }
    }
}
