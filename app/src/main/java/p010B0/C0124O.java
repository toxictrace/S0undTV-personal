package p010B0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: B0.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0124O implements InterfaceC0149h {
    protected C0124O() {
    }

    @Override // p010B0.InterfaceC0149h
    /* JADX INFO: renamed from: a */
    public long mo243a() {
        return System.currentTimeMillis();
    }

    @Override // p010B0.InterfaceC0149h
    /* JADX INFO: renamed from: b */
    public long mo244b() {
        return System.nanoTime();
    }

    @Override // p010B0.InterfaceC0149h
    /* JADX INFO: renamed from: c */
    public long mo245c() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p010B0.InterfaceC0149h
    /* JADX INFO: renamed from: d */
    public long mo246d() {
        return SystemClock.uptimeMillis();
    }

    @Override // p010B0.InterfaceC0149h
    /* JADX INFO: renamed from: e */
    public InterfaceC0167q mo247e(Looper looper, Handler.Callback callback) {
        return new C0125P(new Handler(looper, callback));
    }

    @Override // p010B0.InterfaceC0149h
    /* JADX INFO: renamed from: f */
    public void mo248f() {
    }
}
