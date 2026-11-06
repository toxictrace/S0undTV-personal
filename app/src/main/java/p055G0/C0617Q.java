package p055G0;

import android.os.HandlerThread;
import android.os.Looper;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: G0.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0617Q {

    /* JADX INFO: renamed from: a */
    private final Object f2483a;

    /* JADX INFO: renamed from: b */
    private Looper f2484b;

    /* JADX INFO: renamed from: c */
    private HandlerThread f2485c;

    /* JADX INFO: renamed from: d */
    private int f2486d;

    public C0617Q() {
        this(null);
    }

    /* JADX INFO: renamed from: a */
    public Looper m2816a() {
        Looper looper;
        synchronized (this.f2483a) {
            try {
                if (this.f2484b == null) {
                    AbstractC1315o.m5667u(this.f2486d == 0 && this.f2485c == null);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.f2485c = handlerThread;
                    handlerThread.start();
                    this.f2484b = this.f2485c.getLooper();
                }
                this.f2486d++;
                looper = this.f2484b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    /* JADX INFO: renamed from: b */
    public void m2817b() {
        HandlerThread handlerThread;
        synchronized (this.f2483a) {
            try {
                AbstractC1315o.m5667u(this.f2486d > 0);
                int i8 = this.f2486d - 1;
                this.f2486d = i8;
                if (i8 == 0 && (handlerThread = this.f2485c) != null) {
                    handlerThread.quit();
                    this.f2485c = null;
                    this.f2484b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C0617Q(Looper looper) {
        this.f2483a = new Object();
        this.f2484b = looper;
        this.f2485c = null;
        this.f2486d = 0;
    }
}
