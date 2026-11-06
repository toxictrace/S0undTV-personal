package p252b5;

import android.os.Process;

/* JADX INFO: renamed from: b5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC4288e implements Runnable {
    /* JADX INFO: renamed from: a */
    protected abstract void mo22420a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        mo22420a();
    }
}
