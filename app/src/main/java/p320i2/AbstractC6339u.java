package p320i2;

import androidx.concurrent.futures.AbstractC3438c;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7052k;
import p398q7.EnumC7005Q;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: i2.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6339u {

    /* JADX INFO: renamed from: i2.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f28167n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f28168o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC6127p f28169p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ AbstractC3438c.a f28170q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC6127p interfaceC6127p, AbstractC3438c.a aVar, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f28169p = interfaceC6127p;
            this.f28170q = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f28169p, this.f28170q, interfaceC2717e);
            aVar.f28168o = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f28167n;
            try {
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC7001O interfaceC7001O = (InterfaceC7001O) this.f28168o;
                    InterfaceC6127p interfaceC6127p = this.f28169p;
                    this.f28167n = 1;
                    obj = interfaceC6127p.invoke(interfaceC7001O, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                }
                this.f28170q.m15617c(obj);
            } catch (CancellationException unused) {
                this.f28170q.m15618d();
            } catch (Throwable th) {
                this.f28170q.m15619f(th);
            }
            return C2267A.f9604a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceFutureC5571h m31321f(final Executor executor, final String str, final InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(executor, "<this>");
        AbstractC6232n.m31003e(str, "debugTag");
        AbstractC6232n.m31003e(interfaceC6112a, "block");
        InterfaceFutureC5571h interfaceFutureC5571hM15613a = AbstractC3438c.m15613a(new AbstractC3438c.c() { // from class: i2.r
            @Override // androidx.concurrent.futures.AbstractC3438c.c
            /* JADX INFO: renamed from: a */
            public final Object mo8290a(AbstractC3438c.a aVar) {
                return AbstractC6339u.m31322g(executor, str, interfaceC6112a, aVar);
            }
        });
        AbstractC6232n.m31002d(interfaceFutureC5571hM15613a, "getFuture { completer ->… }\n        debugTag\n    }");
        return interfaceFutureC5571hM15613a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Object m31322g(Executor executor, String str, final InterfaceC6112a interfaceC6112a, final AbstractC3438c.a aVar) {
        AbstractC6232n.m31003e(aVar, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        aVar.m15615a(new Runnable() { // from class: i2.s
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6339u.m31323h(atomicBoolean);
            }
        }, EnumC6326h.INSTANCE);
        executor.execute(new Runnable() { // from class: i2.t
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6339u.m31324i(atomicBoolean, aVar, interfaceC6112a);
            }
        });
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m31323h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m31324i(AtomicBoolean atomicBoolean, AbstractC3438c.a aVar, InterfaceC6112a interfaceC6112a) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.m15617c(interfaceC6112a.mo1354c());
        } catch (Throwable th) {
            aVar.m15619f(th);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceFutureC5571h m31325j(final InterfaceC2721i interfaceC2721i, final EnumC7005Q enumC7005Q, final InterfaceC6127p interfaceC6127p) {
        AbstractC6232n.m31003e(interfaceC2721i, "context");
        AbstractC6232n.m31003e(enumC7005Q, "start");
        AbstractC6232n.m31003e(interfaceC6127p, "block");
        InterfaceFutureC5571h interfaceFutureC5571hM15613a = AbstractC3438c.m15613a(new AbstractC3438c.c() { // from class: i2.p
            @Override // androidx.concurrent.futures.AbstractC3438c.c
            /* JADX INFO: renamed from: a */
            public final Object mo8290a(AbstractC3438c.a aVar) {
                return AbstractC6339u.m31327l(interfaceC2721i, enumC7005Q, interfaceC6127p, aVar);
            }
        });
        AbstractC6232n.m31002d(interfaceFutureC5571hM15613a, "getFuture { completer ->…owable)\n        }\n    }\n}");
        return interfaceFutureC5571hM15613a;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ InterfaceFutureC5571h m31326k(InterfaceC2721i interfaceC2721i, EnumC7005Q enumC7005Q, InterfaceC6127p interfaceC6127p, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            interfaceC2721i = C2722j.f11421n;
        }
        if ((i8 & 2) != 0) {
            enumC7005Q = EnumC7005Q.DEFAULT;
        }
        return m31325j(interfaceC2721i, enumC7005Q, interfaceC6127p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Object m31327l(InterfaceC2721i interfaceC2721i, EnumC7005Q enumC7005Q, InterfaceC6127p interfaceC6127p, AbstractC3438c.a aVar) {
        AbstractC6232n.m31003e(aVar, "completer");
        final InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) interfaceC2721i.mo10367c(InterfaceC6976B0.f30661l);
        aVar.m15615a(new Runnable() { // from class: i2.q
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6339u.m31328m(interfaceC6976B0);
            }
        }, EnumC6326h.INSTANCE);
        return AbstractC7052k.m33295d(AbstractC7003P.m33195a(interfaceC2721i), null, enumC7005Q, new a(interfaceC6127p, aVar, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final void m31328m(InterfaceC6976B0 interfaceC6976B0) {
        if (interfaceC6976B0 != null) {
            InterfaceC6976B0.a.m33052a(interfaceC6976B0, null, 1, null);
        }
    }
}
