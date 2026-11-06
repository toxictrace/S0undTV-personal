package p208X0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import p010B0.AbstractC0165p;
import p010B0.AbstractC0172u;
import p010B0.RunnableC0161n;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: X0.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2773s extends Surface {

    /* JADX INFO: renamed from: q */
    private static int f11633q;

    /* JADX INFO: renamed from: r */
    private static boolean f11634r;

    /* JADX INFO: renamed from: n */
    public final boolean f11635n;

    /* JADX INFO: renamed from: o */
    private final b f11636o;

    /* JADX INFO: renamed from: p */
    private boolean f11637p;

    /* JADX INFO: renamed from: X0.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: n */
        private RunnableC0161n f11638n;

        /* JADX INFO: renamed from: o */
        private Handler f11639o;

        /* JADX INFO: renamed from: p */
        private Error f11640p;

        /* JADX INFO: renamed from: q */
        private RuntimeException f11641q;

        /* JADX INFO: renamed from: r */
        private C2773s f11642r;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        /* JADX INFO: renamed from: b */
        private void m13101b(int i8) throws AbstractC0165p.a {
            AbstractC1315o.m5662p(this.f11638n);
            this.f11638n.m539h(i8);
            this.f11642r = new C2773s(this, this.f11638n.m538g(), i8 != 0);
        }

        /* JADX INFO: renamed from: d */
        private void m13102d() {
            AbstractC1315o.m5662p(this.f11638n);
            this.f11638n.m540i();
        }

        /* JADX INFO: renamed from: a */
        public C2773s m13103a(int i8) {
            boolean z8;
            start();
            this.f11639o = new Handler(getLooper(), this);
            this.f11638n = new RunnableC0161n(this.f11639o);
            synchronized (this) {
                z8 = false;
                this.f11639o.obtainMessage(1, i8, 0).sendToTarget();
                while (this.f11642r == null && this.f11641q == null && this.f11640p == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z8 = true;
                    }
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f11641q;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f11640p;
            if (error == null) {
                return (C2773s) AbstractC1315o.m5662p(this.f11642r);
            }
            throw error;
        }

        /* JADX INFO: renamed from: c */
        public void m13104c() {
            AbstractC1315o.m5662p(this.f11639o);
            this.f11639o.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            try {
                if (i8 != 1) {
                    if (i8 != 2) {
                        return true;
                    }
                    try {
                        m13102d();
                    } catch (Throwable th) {
                        try {
                            AbstractC0172u.m609d("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    m13101b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (AbstractC0165p.a e9) {
                    AbstractC0172u.m609d("PlaceholderSurface", "Failed to initialize placeholder surface", e9);
                    this.f11641q = new IllegalStateException(e9);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e10) {
                    AbstractC0172u.m609d("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f11640p = e10;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e11) {
                    AbstractC0172u.m609d("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f11641q = e11;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m13098a(Context context) {
        try {
            if (AbstractC0165p.m566n(context)) {
                return AbstractC0165p.m567o() ? 1 : 2;
            }
            return 0;
        } catch (AbstractC0165p.a e9) {
            AbstractC0172u.m608c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e9.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static synchronized boolean m13099c(Context context) {
        try {
            if (!f11634r) {
                f11633q = m13098a(context);
                f11634r = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f11633q != 0;
    }

    /* JADX INFO: renamed from: d */
    public static C2773s m13100d(Context context, boolean z8) {
        AbstractC1315o.m5667u(!z8 || m13099c(context));
        return new b().m13103a(z8 ? f11633q : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f11636o) {
            try {
                if (!this.f11637p) {
                    this.f11636o.m13104c();
                    this.f11637p = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private C2773s(b bVar, SurfaceTexture surfaceTexture, boolean z8) {
        super(surfaceTexture);
        this.f11636o = bVar;
        this.f11635n = z8;
    }
}
