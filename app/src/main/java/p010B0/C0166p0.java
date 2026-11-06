package p010B0;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: B0.p0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0166p0 {

    /* JADX INFO: renamed from: a */
    private final a f564a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0167q f565b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0167q f566c;

    /* JADX INFO: renamed from: d */
    private boolean f567d;

    /* JADX INFO: renamed from: e */
    private boolean f568e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0.p0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final Context f569a;

        /* JADX INFO: renamed from: b */
        private WifiManager.WifiLock f570b;

        public a(Context context) {
            this.f569a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m579c(final AtomicBoolean atomicBoolean) {
            if (atomicBoolean.get()) {
                new Thread(new Runnable() { // from class: B0.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f556n.m580d(atomicBoolean);
                    }
                }, "ExoPlayer:WifiLockManager").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public synchronized void m580d(AtomicBoolean atomicBoolean) {
            WifiManager.WifiLock wifiLock;
            if (atomicBoolean.get() && (wifiLock = this.f570b) != null) {
                wifiLock.release();
            }
        }

        /* JADX INFO: renamed from: e */
        public void m581e(boolean z8, boolean z9) {
            if (z8 && this.f570b == null) {
                if (this.f569a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    AbstractC0172u.m613h("WifiLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                WifiManager wifiManager = (WifiManager) this.f569a.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    AbstractC0172u.m613h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.f570b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            if (this.f570b == null) {
                return;
            }
            if (C0166p0.m574h(z8, z9)) {
                this.f570b.acquire();
            } else {
                this.f570b.release();
            }
        }
    }

    public C0166p0(Context context, Looper looper, InterfaceC0149h interfaceC0149h) {
        this.f564a = new a(context.getApplicationContext());
        this.f565b = interfaceC0149h.mo247e(looper, null);
        this.f566c = interfaceC0149h.mo247e(Looper.getMainLooper(), null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m569a(C0166p0 c0166p0, AtomicBoolean atomicBoolean, boolean z8, boolean z9) {
        c0166p0.getClass();
        atomicBoolean.set(false);
        c0166p0.f564a.m581e(z8, z9);
    }

    /* JADX INFO: renamed from: e */
    private void m573e(final boolean z8, final boolean z9) {
        if (m574h(z8, z9)) {
            this.f565b.mo252a(new Runnable() { // from class: B0.l0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f523n.f564a.m581e(z8, z9);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f566c.mo257f(new Runnable() { // from class: B0.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f530n.f564a.m579c(atomicBoolean);
            }
        }, 1000L);
        this.f565b.mo252a(new Runnable() { // from class: B0.n0
            @Override // java.lang.Runnable
            public final void run() {
                C0166p0.m569a(this.f539n, atomicBoolean, z8, z9);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static boolean m574h(boolean z8, boolean z9) {
        return z8 && z9;
    }

    /* JADX INFO: renamed from: f */
    public void m575f(boolean z8) {
        if (this.f567d == z8) {
            return;
        }
        this.f567d = z8;
        m573e(z8, this.f568e);
    }

    /* JADX INFO: renamed from: g */
    public void m576g(boolean z8) {
        if (this.f568e == z8) {
            return;
        }
        this.f568e = z8;
        if (this.f567d) {
            m573e(true, z8);
        }
    }
}
