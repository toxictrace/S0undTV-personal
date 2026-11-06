package p320i2;

import androidx.concurrent.futures.AbstractC3438c;
import androidx.lifecycle.C3776A;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.Executor;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6299D {
    /* JADX INFO: renamed from: c */
    public static final InterfaceC6344z m31220c(final InterfaceC6306K interfaceC6306K, final String str, final Executor executor, final InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC6306K, "tracer");
        AbstractC6232n.m31003e(str, "label");
        AbstractC6232n.m31003e(executor, "executor");
        AbstractC6232n.m31003e(interfaceC6112a, "block");
        final C3776A c3776a = new C3776A(InterfaceC6344z.f28185b);
        InterfaceFutureC5571h interfaceFutureC5571hM15613a = AbstractC3438c.m15613a(new AbstractC3438c.c() { // from class: i2.B
            @Override // androidx.concurrent.futures.AbstractC3438c.c
            /* JADX INFO: renamed from: a */
            public final Object mo8290a(AbstractC3438c.a aVar) {
                return AbstractC6299D.m31221d(executor, interfaceC6306K, str, interfaceC6112a, c3776a, aVar);
            }
        });
        AbstractC6232n.m31002d(interfaceFutureC5571hM15613a, "getFuture { completer ->…}\n            }\n        }");
        return new C6296A(c3776a, interfaceFutureC5571hM15613a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final C2267A m31221d(Executor executor, final InterfaceC6306K interfaceC6306K, final String str, final InterfaceC6112a interfaceC6112a, final C3776A c3776a, final AbstractC3438c.a aVar) {
        AbstractC6232n.m31003e(aVar, "completer");
        executor.execute(new Runnable() { // from class: i2.C
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6299D.m31222e(interfaceC6306K, str, interfaceC6112a, c3776a, aVar);
            }
        });
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m31222e(InterfaceC6306K interfaceC6306K, String str, InterfaceC6112a interfaceC6112a, C3776A c3776a, AbstractC3438c.a aVar) {
        boolean zIsEnabled = interfaceC6306K.isEnabled();
        if (zIsEnabled) {
            try {
                interfaceC6306K.mo31231a(str);
            } catch (Throwable th) {
                if (zIsEnabled) {
                    interfaceC6306K.mo31232b();
                }
                throw th;
            }
        }
        try {
            interfaceC6112a.mo1354c();
            InterfaceC6344z.b.c cVar = InterfaceC6344z.f28184a;
            c3776a.mo18897h(cVar);
            aVar.m15617c(cVar);
        } catch (Throwable th2) {
            c3776a.mo18897h(new InterfaceC6344z.b.a(th2));
            aVar.m15619f(th2);
        }
        C2267A c2267a = C2267A.f9604a;
        if (zIsEnabled) {
            interfaceC6306K.mo31232b();
        }
    }
}
