package p199W0;

import java.util.concurrent.Executor;
import p010B0.InterfaceC0157l;

/* JADX INFO: renamed from: W0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC2652a {

    /* JADX INFO: renamed from: W0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceExecutorC2653b {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Executor f11181n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC0157l f11182o;

        a(Executor executor, InterfaceC0157l interfaceC0157l) {
            this.f11181n = executor;
            this.f11182o = interfaceC0157l;
        }

        @Override // p199W0.InterfaceExecutorC2653b
        /* JADX INFO: renamed from: b */
        public void mo12541b() {
            this.f11182o.accept(this.f11181n);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f11181n.execute(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceExecutorC2653b m12540a(Executor executor, InterfaceC0157l interfaceC0157l) {
        return new a(executor, interfaceC0157l);
    }
}
