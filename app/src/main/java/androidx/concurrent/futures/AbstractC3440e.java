package androidx.concurrent.futures;

import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.ExecutionException;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p398q7.C7062p;

/* JADX INFO: renamed from: androidx.concurrent.futures.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3440e {

    /* JADX INFO: renamed from: androidx.concurrent.futures.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceFutureC5571h f14234o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceFutureC5571h interfaceFutureC5571h) {
            super(1);
            this.f14234o = interfaceFutureC5571h;
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m15626b((Throwable) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m15626b(Throwable th) {
            this.f14234o.cancel(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m15624a(InterfaceFutureC5571h interfaceFutureC5571h, InterfaceC2717e interfaceC2717e) throws Throwable {
        try {
            if (interfaceFutureC5571h.isDone()) {
                return AbstractC3436a.m15594q(interfaceFutureC5571h);
            }
            C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
            c7062p.m33365G();
            interfaceFutureC5571h.mo15598f(new RunnableC3442g(interfaceFutureC5571h, c7062p), EnumC3439d.INSTANCE);
            c7062p.mo33333n(new a(interfaceFutureC5571h));
            Object objM33363A = c7062p.m33363A();
            if (objM33363A == AbstractC2870b.m13422e()) {
                AbstractC6557h.m32030c(interfaceC2717e);
            }
            return objM33363A;
        } catch (ExecutionException e9) {
            throw m15625b(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Throwable m15625b(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        AbstractC6232n.m31000b(cause);
        return cause;
    }
}
