package p320i2;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p290f2.AbstractC6061a;
import p305g7.AbstractC6232n;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7073u0;

/* JADX INFO: renamed from: i2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6321c {

    /* JADX INFO: renamed from: i2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f28123a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f28124b;

        a(boolean z8) {
            this.f28124b = z8;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            AbstractC6232n.m31003e(runnable, "runnable");
            return new Thread(runnable, (this.f28124b ? "WM.task-" : "androidx.work-") + this.f28123a.incrementAndGet());
        }
    }

    /* JADX INFO: renamed from: i2.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC6306K {
        b() {
        }

        @Override // p320i2.InterfaceC6306K
        /* JADX INFO: renamed from: a */
        public void mo31231a(String str) {
            AbstractC6232n.m31003e(str, "label");
            AbstractC6061a.m30567c(str);
        }

        @Override // p320i2.InterfaceC6306K
        /* JADX INFO: renamed from: b */
        public void mo31232b() {
            AbstractC6061a.m30570f();
        }

        @Override // p320i2.InterfaceC6306K
        /* JADX INFO: renamed from: c */
        public void mo31233c(String str, int i8) {
            AbstractC6232n.m31003e(str, "methodName");
            AbstractC6061a.m30568d(str, i8);
        }

        @Override // p320i2.InterfaceC6306K
        /* JADX INFO: renamed from: d */
        public void mo31234d(String str, int i8) {
            AbstractC6232n.m31003e(str, "methodName");
            AbstractC6061a.m30565a(str, i8);
        }

        @Override // p320i2.InterfaceC6306K
        public boolean isEnabled() {
            return AbstractC6061a.m30572h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Executor m31275d(InterfaceC2721i interfaceC2721i) {
        InterfaceC2718f interfaceC2718f = interfaceC2721i != null ? (InterfaceC2718f) interfaceC2721i.mo10367c(InterfaceC2718f.f11419a) : null;
        AbstractC6993K abstractC6993K = interfaceC2718f instanceof AbstractC6993K ? (AbstractC6993K) interfaceC2718f : null;
        if (abstractC6993K != null) {
            return AbstractC7073u0.m33389a(abstractC6993K);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Executor m31276e(boolean z8) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(z8));
        AbstractC6232n.m31002d(executorServiceNewFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return executorServiceNewFixedThreadPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final InterfaceC6306K m31277f() {
        return new b();
    }
}
