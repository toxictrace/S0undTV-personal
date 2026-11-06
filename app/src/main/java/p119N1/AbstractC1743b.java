package p119N1;

import androidx.concurrent.futures.AbstractC3438c;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.CancellationException;
import p160R6.C2267A;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p398q7.InterfaceC7016W;

/* JADX INFO: renamed from: N1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1743b {

    /* JADX INFO: renamed from: N1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AbstractC3438c.a f7591o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC7016W f7592p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC3438c.a aVar, InterfaceC7016W interfaceC7016W) {
            super(1);
            this.f7591o = aVar;
            this.f7592p = interfaceC7016W;
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m8295b((Throwable) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m8295b(Throwable th) {
            if (th == null) {
                this.f7591o.m15617c(this.f7592p.mo33222v());
            } else if (th instanceof CancellationException) {
                this.f7591o.m15618d();
            } else {
                this.f7591o.m15619f(th);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceFutureC5571h m8292b(final InterfaceC7016W interfaceC7016W, final Object obj) {
        AbstractC6232n.m31003e(interfaceC7016W, "<this>");
        InterfaceFutureC5571h interfaceFutureC5571hM15613a = AbstractC3438c.m15613a(new AbstractC3438c.c() { // from class: N1.a
            @Override // androidx.concurrent.futures.AbstractC3438c.c
            /* JADX INFO: renamed from: a */
            public final Object mo8290a(AbstractC3438c.a aVar) {
                return AbstractC1743b.m8294d(interfaceC7016W, obj, aVar);
            }
        });
        AbstractC6232n.m31002d(interfaceFutureC5571hM15613a, "getFuture { completer ->…      }\n        tag\n    }");
        return interfaceFutureC5571hM15613a;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceFutureC5571h m8293c(InterfaceC7016W interfaceC7016W, Object obj, int i8, Object obj2) {
        if ((i8 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return m8292b(interfaceC7016W, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Object m8294d(InterfaceC7016W interfaceC7016W, Object obj, AbstractC3438c.a aVar) {
        AbstractC6232n.m31003e(interfaceC7016W, "$this_asListenableFuture");
        AbstractC6232n.m31003e(aVar, "completer");
        interfaceC7016W.mo33051y0(new a(aVar, interfaceC7016W));
        return obj;
    }
}
