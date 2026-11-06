package pl.droidsonroids.gif;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import p045F.AbstractC0441f;

/* JADX INFO: renamed from: pl.droidsonroids.gif.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6929c extends ScheduledThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: pl.droidsonroids.gif.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private static final C6929c f30017a = new C6929c();
    }

    /* JADX INFO: renamed from: a */
    static C6929c m32946a() {
        return b.f30017a;
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        AbstractC0441f.m2032a(this);
    }

    private C6929c() {
        super(1, new ThreadPoolExecutor.DiscardPolicy());
    }
}
