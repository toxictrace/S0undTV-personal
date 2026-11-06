package p010B0;

import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: B0.j0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0154j0 {

    /* JADX INFO: renamed from: a */
    private final a f514a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0167q f515b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0167q f516c;

    /* JADX INFO: renamed from: d */
    private boolean f517d;

    /* JADX INFO: renamed from: e */
    private boolean f518e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0.j0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final Context f519a;

        /* JADX INFO: renamed from: b */
        private PowerManager.WakeLock f520b;

        public a(Context context) {
            this.f519a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m516d(final AtomicBoolean atomicBoolean) {
            if (atomicBoolean.get()) {
                new Thread(new Runnable() { // from class: B0.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f508n.m517e(atomicBoolean);
                    }
                }, "ExoPlayer:WakeLockManager").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public synchronized void m517e(AtomicBoolean atomicBoolean) {
            PowerManager.WakeLock wakeLock;
            if (atomicBoolean.get() && (wakeLock = this.f520b) != null) {
                wakeLock.release();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public synchronized void m518f(boolean z8, boolean z9) {
            if (z8) {
                if (this.f520b == null) {
                    if (this.f519a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                        AbstractC0172u.m613h("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                        return;
                    }
                    PowerManager powerManager = (PowerManager) this.f519a.getSystemService("power");
                    if (powerManager == null) {
                        AbstractC0172u.m613h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                        return;
                    } else {
                        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                        this.f520b = wakeLockNewWakeLock;
                        wakeLockNewWakeLock.setReferenceCounted(false);
                    }
                }
            }
            if (this.f520b == null) {
                return;
            }
            if (C0154j0.m510h(z8, z9)) {
                this.f520b.acquire();
            } else {
                this.f520b.release();
            }
        }
    }

    public C0154j0(Context context, Looper looper, InterfaceC0149h interfaceC0149h) {
        this.f514a = new a(context.getApplicationContext());
        this.f515b = interfaceC0149h.mo247e(looper, null);
        this.f516c = interfaceC0149h.mo247e(Looper.getMainLooper(), null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m505a(C0154j0 c0154j0, AtomicBoolean atomicBoolean, boolean z8, boolean z9) {
        c0154j0.getClass();
        atomicBoolean.set(false);
        c0154j0.f514a.m518f(z8, z9);
    }

    /* JADX INFO: renamed from: e */
    private void m509e(final boolean z8, final boolean z9) {
        if (m510h(z8, z9)) {
            this.f515b.mo252a(new Runnable() { // from class: B0.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f486n.f514a.m518f(z8, z9);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f516c.mo257f(new Runnable() { // from class: B0.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f493n.f514a.m516d(atomicBoolean);
            }
        }, 1000L);
        this.f515b.mo252a(new Runnable() { // from class: B0.h0
            @Override // java.lang.Runnable
            public final void run() {
                C0154j0.m505a(this.f496n, atomicBoolean, z8, z9);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static boolean m510h(boolean z8, boolean z9) {
        return z8 && z9;
    }

    /* JADX INFO: renamed from: f */
    public void m511f(boolean z8) {
        if (this.f517d == z8) {
            return;
        }
        this.f517d = z8;
        m509e(z8, this.f518e);
    }

    /* JADX INFO: renamed from: g */
    public void m512g(boolean z8) {
        if (this.f518e == z8) {
            return;
        }
        this.f518e = z8;
        if (this.f517d) {
            m509e(true, z8);
        }
    }
}
