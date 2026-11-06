package p320i2;

import androidx.work.WorkerParameters;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6312Q {

    /* JADX INFO: renamed from: a */
    private final String f28110a;

    /* JADX INFO: renamed from: b */
    private final WorkerParameters f28111b;

    /* JADX INFO: renamed from: c */
    private final Throwable f28112c;

    public C6312Q(String str, WorkerParameters workerParameters, Throwable th) {
        AbstractC6232n.m31003e(str, "workerClassName");
        AbstractC6232n.m31003e(workerParameters, "workerParameters");
        AbstractC6232n.m31003e(th, "throwable");
        this.f28110a = str;
        this.f28111b = workerParameters;
        this.f28112c = th;
    }
}
