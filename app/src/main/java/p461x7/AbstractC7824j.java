package p461x7;

import java.util.concurrent.TimeUnit;
import p352l7.AbstractC6584d;
import p443v7.AbstractC7616F;
import p443v7.AbstractC7618H;

/* JADX INFO: renamed from: x7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7824j {

    /* JADX INFO: renamed from: a */
    public static final String f34074a = AbstractC7616F.m35187e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    /* JADX INFO: renamed from: b */
    public static final long f34075b = AbstractC7618H.m35198f("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* JADX INFO: renamed from: c */
    public static final int f34076c = AbstractC7618H.m35197e("kotlinx.coroutines.scheduler.core.pool.size", AbstractC6584d.m32088b(AbstractC7616F.m35183a(), 2), 1, 0, 8, null);

    /* JADX INFO: renamed from: d */
    public static final int f34077d = AbstractC7618H.m35197e("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);

    /* JADX INFO: renamed from: e */
    public static final long f34078e = TimeUnit.SECONDS.toNanos(AbstractC7618H.m35198f("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* JADX INFO: renamed from: f */
    public static AbstractC7821g f34079f = C7819e.f34065a;

    /* JADX INFO: renamed from: b */
    public static final AbstractRunnableC7822h m36501b(Runnable runnable, long j8, boolean z8) {
        return new C7823i(runnable, j8, z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final String m36502c(boolean z8) {
        return z8 ? "Blocking" : "Non-blocking";
    }
}
