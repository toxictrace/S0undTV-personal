package p010B0;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: B0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0135a {

    /* JADX INFO: renamed from: a */
    private static Executor f454a;

    /* JADX INFO: renamed from: a */
    public static synchronized Executor m305a() {
        try {
            if (f454a == null) {
                f454a = AbstractC0144e0.m367X0("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f454a;
    }
}
