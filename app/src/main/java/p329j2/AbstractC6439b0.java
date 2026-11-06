package p329j2;

import androidx.work.AbstractC4194c;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p320i2.AbstractC6340v;
import p320i2.EnumC6326h;
import p398q7.C7062p;

/* JADX INFO: renamed from: j2.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6439b0 {

    /* JADX INFO: renamed from: a */
    private static final String f28475a;

    /* JADX INFO: renamed from: j2.b0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AbstractC4194c f28476o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceFutureC5571h f28477p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC4194c abstractC4194c, InterfaceFutureC5571h interfaceFutureC5571h) {
            super(1);
            this.f28476o = abstractC4194c;
            this.f28477p = interfaceFutureC5571h;
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m31642b((Throwable) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m31642b(Throwable th) {
            if (th instanceof C6430U) {
                this.f28476o.m22077m(((C6430U) th).m31582a());
            }
            this.f28477p.cancel(false);
        }
    }

    static {
        String strM31331i = AbstractC6340v.m31331i("WorkerWrapper");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"WorkerWrapper\")");
        f28475a = strM31331i;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m31639d(InterfaceFutureC5571h interfaceFutureC5571h, AbstractC4194c abstractC4194c, InterfaceC2717e interfaceC2717e) throws Throwable {
        try {
            if (interfaceFutureC5571h.isDone()) {
                return m31640e(interfaceFutureC5571h);
            }
            C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
            c7062p.m33365G();
            interfaceFutureC5571h.mo15598f(new RunnableC6414D(interfaceFutureC5571h, c7062p), EnumC6326h.INSTANCE);
            c7062p.mo33333n(new a(abstractC4194c, interfaceFutureC5571h));
            Object objM33363A = c7062p.m33363A();
            if (objM33363A == AbstractC2870b.m13422e()) {
                AbstractC6557h.m32030c(interfaceC2717e);
            }
            return objM33363A;
        } catch (ExecutionException e9) {
            throw m31641f(e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Object m31640e(Future future) {
        Object obj;
        boolean z8 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z8 = true;
            } catch (Throwable th) {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Throwable m31641f(ExecutionException executionException) {
        Throwable cause = executionException.getCause();
        AbstractC6232n.m31000b(cause);
        return cause;
    }
}
