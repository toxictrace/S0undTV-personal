package p230Z4;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p221Y4.C2969g;

/* JADX INFO: renamed from: Z4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3115c implements InterfaceC3114b, InterfaceC3113a {

    /* JADX INFO: renamed from: a */
    private final C3117e f12845a;

    /* JADX INFO: renamed from: b */
    private final int f12846b;

    /* JADX INFO: renamed from: c */
    private final TimeUnit f12847c;

    /* JADX INFO: renamed from: e */
    private CountDownLatch f12849e;

    /* JADX INFO: renamed from: d */
    private final Object f12848d = new Object();

    /* JADX INFO: renamed from: f */
    private boolean f12850f = false;

    public C3115c(C3117e c3117e, int i8, TimeUnit timeUnit) {
        this.f12845a = c3117e;
        this.f12846b = i8;
        this.f12847c = timeUnit;
    }

    @Override // p230Z4.InterfaceC3113a
    /* JADX INFO: renamed from: a */
    public void mo13396a(String str, Bundle bundle) {
        synchronized (this.f12848d) {
            try {
                C2969g.m13753f().m13760i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f12849e = new CountDownLatch(1);
                this.f12850f = false;
                this.f12845a.mo13396a(str, bundle);
                C2969g.m13753f().m13760i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f12849e.await(this.f12846b, this.f12847c)) {
                        this.f12850f = true;
                        C2969g.m13753f().m13760i("App exception callback received from Analytics listener.");
                    } else {
                        C2969g.m13753f().m13762k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    C2969g.m13753f().m13756d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f12849e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p230Z4.InterfaceC3114b
    /* JADX INFO: renamed from: b */
    public void mo14219b(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f12849e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
