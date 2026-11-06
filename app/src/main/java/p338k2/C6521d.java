package p338k2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p320i2.InterfaceC6304I;
import p329j2.C6462y;
import p329j2.InterfaceC6423M;

/* JADX INFO: renamed from: k2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6521d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6304I f28761a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6423M f28762b;

    /* JADX INFO: renamed from: c */
    private final long f28763c;

    /* JADX INFO: renamed from: d */
    private final Object f28764d;

    /* JADX INFO: renamed from: e */
    private final Map f28765e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6521d(InterfaceC6304I interfaceC6304I, InterfaceC6423M interfaceC6423M) {
        this(interfaceC6304I, interfaceC6423M, 0L, 4, null);
        AbstractC6232n.m31003e(interfaceC6304I, "runnableScheduler");
        AbstractC6232n.m31003e(interfaceC6423M, "launcher");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m31877d(C6521d c6521d, C6462y c6462y) {
        c6521d.f28762b.mo31557c(c6462y, 3);
    }

    /* JADX INFO: renamed from: b */
    public final void m31878b(C6462y c6462y) {
        Runnable runnable;
        AbstractC6232n.m31003e(c6462y, "token");
        synchronized (this.f28764d) {
            runnable = (Runnable) this.f28765e.remove(c6462y);
        }
        if (runnable != null) {
            this.f28761a.mo31229b(runnable);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m31879c(final C6462y c6462y) {
        AbstractC6232n.m31003e(c6462y, "token");
        Runnable runnable = new Runnable() { // from class: k2.c
            @Override // java.lang.Runnable
            public final void run() {
                C6521d.m31877d(this.f28759n, c6462y);
            }
        };
        synchronized (this.f28764d) {
        }
        this.f28761a.mo31228a(this.f28763c, runnable);
    }

    public C6521d(InterfaceC6304I interfaceC6304I, InterfaceC6423M interfaceC6423M, long j8) {
        AbstractC6232n.m31003e(interfaceC6304I, "runnableScheduler");
        AbstractC6232n.m31003e(interfaceC6423M, "launcher");
        this.f28761a = interfaceC6304I;
        this.f28762b = interfaceC6423M;
        this.f28763c = j8;
        this.f28764d = new Object();
        this.f28765e = new LinkedHashMap();
    }

    public /* synthetic */ C6521d(InterfaceC6304I interfaceC6304I, InterfaceC6423M interfaceC6423M, long j8, int i8, AbstractC6226h abstractC6226h) {
        this(interfaceC6304I, interfaceC6423M, (i8 & 4) != 0 ? TimeUnit.MINUTES.toMillis(90L) : j8);
    }
}
