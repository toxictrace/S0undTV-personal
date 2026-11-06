package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import p160R6.AbstractC2284p;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6550a implements InterfaceC2717e, InterfaceC6554e, Serializable {
    private final InterfaceC2717e completion;

    public AbstractC6550a(InterfaceC2717e interfaceC2717e) {
        this.completion = interfaceC2717e;
    }

    public InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
        AbstractC6232n.m31003e(interfaceC2717e, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC6554e
    public InterfaceC6554e getCallerFrame() {
        InterfaceC2717e interfaceC2717e = this.completion;
        if (interfaceC2717e instanceof InterfaceC6554e) {
            return (InterfaceC6554e) interfaceC2717e;
        }
        return null;
    }

    public final InterfaceC2717e getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return AbstractC6556g.m32027c(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    @Override // p205W6.InterfaceC2717e
    public final void resumeWith(Object obj) {
        InterfaceC2717e interfaceC2717e = this;
        while (true) {
            AbstractC6557h.m32029b(interfaceC2717e);
            AbstractC6550a abstractC6550a = (AbstractC6550a) interfaceC2717e;
            InterfaceC2717e interfaceC2717e2 = abstractC6550a.completion;
            AbstractC6232n.m31000b(interfaceC2717e2);
            try {
                Object objInvokeSuspend = abstractC6550a.invokeSuspend(obj);
                if (objInvokeSuspend == AbstractC2870b.m13422e()) {
                    return;
                } else {
                    obj = C2283o.m10694b(objInvokeSuspend);
                }
            } catch (Throwable th) {
                C2283o.a aVar = C2283o.f9622o;
                obj = C2283o.m10694b(AbstractC2284p.m10702a(th));
            }
            abstractC6550a.releaseIntercepted();
            if (!(interfaceC2717e2 instanceof AbstractC6550a)) {
                interfaceC2717e2.resumeWith(obj);
                return;
            }
            interfaceC2717e = interfaceC2717e2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
        AbstractC6232n.m31003e(interfaceC2717e, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    protected void releaseIntercepted() {
    }
}
