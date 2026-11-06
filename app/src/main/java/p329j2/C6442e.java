package p329j2;

import android.os.Handler;
import android.os.Looper;
import p099L.AbstractC1500h;
import p320i2.InterfaceC6304I;

/* JADX INFO: renamed from: j2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6442e implements InterfaceC6304I {

    /* JADX INFO: renamed from: a */
    private final Handler f28479a = AbstractC1500h.m6982a(Looper.getMainLooper());

    @Override // p320i2.InterfaceC6304I
    /* JADX INFO: renamed from: a */
    public void mo31228a(long j8, Runnable runnable) {
        this.f28479a.postDelayed(runnable, j8);
    }

    @Override // p320i2.InterfaceC6304I
    /* JADX INFO: renamed from: b */
    public void mo31229b(Runnable runnable) {
        this.f28479a.removeCallbacks(runnable);
    }
}
