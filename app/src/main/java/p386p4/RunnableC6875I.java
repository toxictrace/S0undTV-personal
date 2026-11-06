package p386p4;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6875I implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractC6895l f29856n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C6876J f29857o;

    RunnableC6875I(C6876J c6876j, AbstractC6895l abstractC6895l) {
        this.f29857o = c6876j;
        this.f29856n = abstractC6895l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC6895l abstractC6895lMo735a = this.f29857o.f29859b.mo735a(this.f29856n.mo32767j());
            if (abstractC6895lMo735a == null) {
                this.f29857o.mo13408d(new NullPointerException("Continuation returned null"));
                return;
            }
            C6876J c6876j = this.f29857o;
            Executor executor = AbstractC6897n.f29877b;
            abstractC6895lMo735a.mo32763f(executor, c6876j);
            abstractC6895lMo735a.mo32761d(executor, this.f29857o);
            abstractC6895lMo735a.mo32758a(executor, this.f29857o);
        } catch (CancellationException unused) {
            this.f29857o.mo27964b();
        } catch (C6893j e9) {
            if (e9.getCause() instanceof Exception) {
                this.f29857o.mo13408d((Exception) e9.getCause());
            } else {
                this.f29857o.mo13408d(e9);
            }
        } catch (Exception e10) {
            this.f29857o.mo13408d(e10);
        }
    }
}
