package p386p4;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p340k4.HandlerC6533a;

/* JADX INFO: renamed from: p4.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class ExecutorC6881O implements Executor {

    /* JADX INFO: renamed from: n */
    private final Handler f29865n = new HandlerC6533a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f29865n.post(runnable);
    }
}
