package p386p4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6908y implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractC6895l f29895n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C6909z f29896o;

    RunnableC6908y(C6909z c6909z, AbstractC6895l abstractC6895l) {
        this.f29896o = c6909z;
        this.f29895n = abstractC6895l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC6895l abstractC6895l = (AbstractC6895l) this.f29896o.f29898b.mo736a(this.f29895n);
            if (abstractC6895l == null) {
                this.f29896o.mo13408d(new NullPointerException("Continuation returned null"));
                return;
            }
            C6909z c6909z = this.f29896o;
            Executor executor = AbstractC6897n.f29877b;
            abstractC6895l.mo32763f(executor, c6909z);
            abstractC6895l.mo32761d(executor, this.f29896o);
            abstractC6895l.mo32758a(executor, this.f29896o);
        } catch (C6893j e9) {
            if (e9.getCause() instanceof Exception) {
                this.f29896o.f29899c.m32773p((Exception) e9.getCause());
            } else {
                this.f29896o.f29899c.m32773p(e9);
            }
        } catch (Exception e10) {
            this.f29896o.f29899c.m32773p(e10);
        }
    }
}
