package pl.droidsonroids.gif;

/* JADX INFO: renamed from: pl.droidsonroids.gif.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractRunnableC6934h implements Runnable {

    /* JADX INFO: renamed from: n */
    final C6927a f30022n;

    AbstractRunnableC6934h(C6927a c6927a) {
        this.f30022n = c6927a;
    }

    /* JADX INFO: renamed from: a */
    abstract void mo32942a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f30022n.m32938e()) {
                return;
            }
            mo32942a();
        } catch (Throwable th) {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
            }
            throw th;
        }
    }
}
