package p398q7;

import java.util.concurrent.Executor;
import p205W6.C2722j;
import p443v7.AbstractC7639j;

/* JADX INFO: renamed from: q7.e0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class ExecutorC7037e0 implements Executor {

    /* JADX INFO: renamed from: n */
    public final AbstractC6993K f30730n;

    public ExecutorC7037e0(AbstractC6993K abstractC6993K) {
        this.f30730n = abstractC6993K;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        AbstractC6993K abstractC6993K = this.f30730n;
        C2722j c2722j = C2722j.f11421n;
        if (AbstractC7639j.m35259d(abstractC6993K, c2722j)) {
            AbstractC7639j.m35258c(this.f30730n, c2722j, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.f30730n.toString();
    }
}
