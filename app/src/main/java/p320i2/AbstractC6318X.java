package p320i2;

import androidx.concurrent.futures.AbstractC3438c;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6318X {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceFutureC5571h m31267e(final Executor executor, final InterfaceC6112a interfaceC6112a) {
        InterfaceFutureC5571h interfaceFutureC5571hM15613a = AbstractC3438c.m15613a(new AbstractC3438c.c() { // from class: i2.U
            @Override // androidx.concurrent.futures.AbstractC3438c.c
            /* JADX INFO: renamed from: a */
            public final Object mo8290a(AbstractC3438c.a aVar) {
                return AbstractC6318X.m31268f(executor, interfaceC6112a, aVar);
            }
        });
        AbstractC6232n.m31002d(interfaceFutureC5571hM15613a, "getFuture {\n        val …        }\n        }\n    }");
        return interfaceFutureC5571hM15613a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final C2267A m31268f(Executor executor, final InterfaceC6112a interfaceC6112a, final AbstractC3438c.a aVar) {
        AbstractC6232n.m31003e(aVar, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.m15615a(new Runnable() { // from class: i2.V
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6318X.m31269g(atomicBoolean);
            }
        }, EnumC6326h.INSTANCE);
        executor.execute(new Runnable() { // from class: i2.W
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6318X.m31270h(atomicBoolean, aVar, interfaceC6112a);
            }
        });
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m31269g(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m31270h(AtomicBoolean atomicBoolean, AbstractC3438c.a aVar, InterfaceC6112a interfaceC6112a) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.m15617c(interfaceC6112a.mo1354c());
        } catch (Throwable th) {
            aVar.m15619f(th);
        }
    }
}
