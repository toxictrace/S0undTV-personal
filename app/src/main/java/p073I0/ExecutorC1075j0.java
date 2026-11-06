package p073I0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: I0.j0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC1075j0 implements Executor {

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Handler f4271n;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f4271n.post(runnable);
    }
}
