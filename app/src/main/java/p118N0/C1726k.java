package p118N0;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p010B0.AbstractC0144e0;
import p010B0.C0155k;
import p046F0.AbstractC0454d;
import p046F0.C0453c;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: N0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1726k implements InterfaceC1741z {

    /* JADX INFO: renamed from: h */
    private static final ArrayDeque f7536h = new ArrayDeque();

    /* JADX INFO: renamed from: i */
    private static final Object f7537i = new Object();

    /* JADX INFO: renamed from: a */
    private final MediaCodec f7538a;

    /* JADX INFO: renamed from: b */
    private final HandlerThread f7539b;

    /* JADX INFO: renamed from: c */
    private Handler f7540c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference f7541d;

    /* JADX INFO: renamed from: e */
    private final C0155k f7542e;

    /* JADX INFO: renamed from: f */
    private final boolean f7543f;

    /* JADX INFO: renamed from: g */
    private boolean f7544g;

    /* JADX INFO: renamed from: N0.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1726k.this.m8239j(message);
        }
    }

    /* JADX INFO: renamed from: N0.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        public int f7546a;

        /* JADX INFO: renamed from: b */
        public int f7547b;

        /* JADX INFO: renamed from: c */
        public int f7548c;

        /* JADX INFO: renamed from: d */
        public final MediaCodec.CryptoInfo f7549d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e */
        public long f7550e;

        /* JADX INFO: renamed from: f */
        public int f7551f;

        b() {
        }

        /* JADX INFO: renamed from: a */
        public void m8246a(int i8, int i9, int i10, long j8, int i11) {
            this.f7546a = i8;
            this.f7547b = i9;
            this.f7548c = i10;
            this.f7550e = j8;
            this.f7551f = i11;
        }
    }

    public C1726k(MediaCodec mediaCodec, HandlerThread handlerThread, boolean z8) {
        this(mediaCodec, handlerThread, new C0155k(), z8);
    }

    /* JADX INFO: renamed from: f */
    private void m8235f() {
        this.f7542e.m522d();
        ((Handler) AbstractC1315o.m5662p(this.f7540c)).obtainMessage(3).sendToTarget();
        this.f7542e.m519a();
    }

    /* JADX INFO: renamed from: g */
    private static void m8236g(C0453c c0453c, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c0453c.f1832f;
        cryptoInfo.numBytesOfClearData = m8238i(c0453c.f1830d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m8238i(c0453c.f1831e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) AbstractC1315o.m5662p(m8237h(c0453c.f1828b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) AbstractC1315o.m5662p(m8237h(c0453c.f1827a, cryptoInfo.iv));
        cryptoInfo.mode = c0453c.f1829c;
        if (Build.VERSION.SDK_INT >= 24) {
            AbstractC1724i.m8232a();
            cryptoInfo.setPattern(AbstractC0454d.m2125a(c0453c.f1833g, c0453c.f1834h));
        }
    }

    /* JADX INFO: renamed from: h */
    private static byte[] m8237h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: i */
    private static int[] m8238i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public void m8239j(Message message) {
        b bVar;
        b bVar2;
        int i8 = message.what;
        if (i8 != 1) {
            if (i8 != 2) {
                bVar2 = null;
                if (i8 == 3) {
                    this.f7542e.m524f();
                } else if (i8 != 4) {
                    AbstractC1725j.m8233a(this.f7541d, null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    m8242m((Bundle) message.obj);
                }
            } else {
                bVar = (b) message.obj;
                m8241l(bVar.f7546a, bVar.f7547b, bVar.f7549d, bVar.f7550e, bVar.f7551f);
            }
            if (bVar2 != null) {
                m8245p(bVar2);
            }
        }
        bVar = (b) message.obj;
        m8240k(bVar.f7546a, bVar.f7547b, bVar.f7548c, bVar.f7550e, bVar.f7551f);
        bVar2 = bVar;
        if (bVar2 != null) {
            m8245p(bVar2);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m8240k(int i8, int i9, int i10, long j8, int i11) {
        try {
            this.f7538a.queueInputBuffer(i8, i9, i10, j8, i11);
        } catch (RuntimeException e9) {
            AbstractC1725j.m8233a(this.f7541d, null, e9);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m8241l(int i8, int i9, MediaCodec.CryptoInfo cryptoInfo, long j8, int i10) {
        try {
            if (Build.VERSION.SDK_INT >= 31 && !this.f7543f) {
                this.f7538a.queueSecureInputBuffer(i8, i9, cryptoInfo, j8, i10);
                return;
            }
            synchronized (f7537i) {
                this.f7538a.queueSecureInputBuffer(i8, i9, cryptoInfo, j8, i10);
            }
        } catch (RuntimeException e9) {
            AbstractC1725j.m8233a(this.f7541d, null, e9);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m8242m(Bundle bundle) {
        try {
            this.f7538a.setParameters(bundle);
        } catch (RuntimeException e9) {
            AbstractC1725j.m8233a(this.f7541d, null, e9);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m8243n() {
        ((Handler) AbstractC1315o.m5662p(this.f7540c)).removeCallbacksAndMessages(null);
        m8235f();
    }

    /* JADX INFO: renamed from: o */
    private static b m8244o() {
        ArrayDeque arrayDeque = f7536h;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return (b) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m8245p(b bVar) {
        ArrayDeque arrayDeque = f7536h;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // p118N0.InterfaceC1741z
    /* JADX INFO: renamed from: a */
    public void mo8213a(int i8, int i9, C0453c c0453c, long j8, int i10) {
        mo8214b();
        b bVarM8244o = m8244o();
        bVarM8244o.m8246a(i8, i9, 0, j8, i10);
        m8236g(c0453c, bVarM8244o.f7549d);
        ((Handler) AbstractC0144e0.m396i(this.f7540c)).obtainMessage(2, bVarM8244o).sendToTarget();
    }

    @Override // p118N0.InterfaceC1741z
    /* JADX INFO: renamed from: b */
    public void mo8214b() {
        RuntimeException runtimeException = (RuntimeException) this.f7541d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // p118N0.InterfaceC1741z
    /* JADX INFO: renamed from: c */
    public void mo8215c(Bundle bundle) {
        mo8214b();
        ((Handler) AbstractC0144e0.m396i(this.f7540c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // p118N0.InterfaceC1741z
    /* JADX INFO: renamed from: d */
    public void mo8216d(int i8, int i9, int i10, long j8, int i11) {
        mo8214b();
        b bVarM8244o = m8244o();
        bVarM8244o.m8246a(i8, i9, i10, j8, i11);
        ((Handler) AbstractC0144e0.m396i(this.f7540c)).obtainMessage(1, bVarM8244o).sendToTarget();
    }

    @Override // p118N0.InterfaceC1741z
    public void flush() {
        if (this.f7544g) {
            try {
                m8243n();
            } catch (InterruptedException e9) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e9);
            }
        }
    }

    @Override // p118N0.InterfaceC1741z
    public void shutdown() {
        if (this.f7544g) {
            flush();
            this.f7539b.quit();
        }
        this.f7544g = false;
    }

    @Override // p118N0.InterfaceC1741z
    public void start() {
        if (this.f7544g) {
            return;
        }
        this.f7539b.start();
        this.f7540c = new a(this.f7539b.getLooper());
        this.f7544g = true;
    }

    C1726k(MediaCodec mediaCodec, HandlerThread handlerThread, C0155k c0155k, boolean z8) {
        this.f7538a = mediaCodec;
        this.f7539b = handlerThread;
        this.f7542e = c0155k;
        this.f7543f = z8;
        this.f7541d = new AtomicReference();
    }
}
