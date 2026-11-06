package p424t6;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: renamed from: t6.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
class C7367k {

    /* JADX INFO: renamed from: e */
    private static C7367k f31892e;

    /* JADX INFO: renamed from: a */
    private Handler f31893a;

    /* JADX INFO: renamed from: b */
    private HandlerThread f31894b;

    /* JADX INFO: renamed from: c */
    private int f31895c = 0;

    /* JADX INFO: renamed from: d */
    private final Object f31896d = new Object();

    private C7367k() {
    }

    /* JADX INFO: renamed from: a */
    private void m34689a() {
        synchronized (this.f31896d) {
            try {
                if (this.f31893a == null) {
                    if (this.f31895c <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.f31894b = handlerThread;
                    handlerThread.start();
                    this.f31893a = new Handler(this.f31894b.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static C7367k m34690d() {
        if (f31892e == null) {
            f31892e = new C7367k();
        }
        return f31892e;
    }

    /* JADX INFO: renamed from: f */
    private void m34691f() {
        synchronized (this.f31896d) {
            this.f31894b.quit();
            this.f31894b = null;
            this.f31893a = null;
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m34692b() {
        synchronized (this.f31896d) {
            try {
                int i8 = this.f31895c - 1;
                this.f31895c = i8;
                if (i8 == 0) {
                    m34691f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m34693c(Runnable runnable) {
        synchronized (this.f31896d) {
            m34689a();
            this.f31893a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: e */
    protected void m34694e(Runnable runnable) {
        synchronized (this.f31896d) {
            this.f31895c++;
            m34693c(runnable);
        }
    }
}
