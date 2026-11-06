package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p086J4.AbstractC1309i;
import p086J4.AbstractC1315o;
import p140P4.AbstractC1972a;
import p140P4.AbstractC1973b;

/* JADX INFO: renamed from: com.google.common.util.concurrent.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5568e extends AbstractC5569f {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final Future f24159n;

        /* JADX INFO: renamed from: o */
        final InterfaceC5567d f24160o;

        a(Future future, InterfaceC5567d interfaceC5567d) {
            this.f24159n = future;
            this.f24160o = interfaceC5567d;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM9403a;
            Object obj = this.f24159n;
            if ((obj instanceof AbstractC1972a) && (thM9403a = AbstractC1973b.m9403a((AbstractC1972a) obj)) != null) {
                this.f24160o.mo20134b(thM9403a);
                return;
            }
            try {
                this.f24160o.mo20133a(AbstractC5568e.m27765b(this.f24159n));
            } catch (ExecutionException e9) {
                this.f24160o.mo20134b(e9.getCause());
            } catch (Throwable th) {
                this.f24160o.mo20134b(th);
            }
        }

        public String toString() {
            return AbstractC1309i.m5631b(this).m5635c(this.f24160o).toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m27764a(InterfaceFutureC5571h interfaceFutureC5571h, InterfaceC5567d interfaceC5567d, Executor executor) {
        AbstractC1315o.m5662p(interfaceC5567d);
        interfaceFutureC5571h.mo15598f(new a(interfaceFutureC5571h, interfaceC5567d), executor);
    }

    /* JADX INFO: renamed from: b */
    public static Object m27765b(Future future) {
        AbstractC1315o.m5645A(future.isDone(), "Future was expected to be done: %s", future);
        return AbstractC5576m.m27771a(future);
    }
}
