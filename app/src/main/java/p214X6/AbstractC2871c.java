package p214X6;

import kotlin.coroutines.jvm.internal.AbstractC6550a;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import kotlin.coroutines.jvm.internal.AbstractC6559j;
import p160R6.AbstractC2284p;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6218F;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: X6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2871c {

    /* JADX INFO: renamed from: X6.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6559j {

        /* JADX INFO: renamed from: n */
        private int f11929n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6127p f11930o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Object f11931p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2717e interfaceC2717e, InterfaceC6127p interfaceC6127p, Object obj) {
            super(interfaceC2717e);
            this.f11930o = interfaceC6127p;
            this.f11931p = obj;
            AbstractC6232n.m31001c(interfaceC2717e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        protected Object invokeSuspend(Object obj) {
            int i8 = this.f11929n;
            if (i8 == 0) {
                this.f11929n = 1;
                AbstractC2284p.m10703b(obj);
                AbstractC6232n.m31001c(this.f11930o, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((InterfaceC6127p) AbstractC6218F.m30968a(this.f11930o, 2)).invoke(this.f11931p, this);
            }
            if (i8 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f11929n = 2;
            AbstractC2284p.m10703b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: X6.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        private int f11932n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6127p f11933o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Object f11934p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2717e interfaceC2717e, InterfaceC2721i interfaceC2721i, InterfaceC6127p interfaceC6127p, Object obj) {
            super(interfaceC2717e, interfaceC2721i);
            this.f11933o = interfaceC6127p;
            this.f11934p = obj;
            AbstractC6232n.m31001c(interfaceC2717e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        protected Object invokeSuspend(Object obj) {
            int i8 = this.f11932n;
            if (i8 == 0) {
                this.f11932n = 1;
                AbstractC2284p.m10703b(obj);
                AbstractC6232n.m31001c(this.f11933o, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((InterfaceC6127p) AbstractC6218F.m30968a(this.f11933o, 2)).invoke(this.f11934p, this);
            }
            if (i8 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f11932n = 2;
            AbstractC2284p.m10703b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: X6.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends AbstractC6559j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
            AbstractC6232n.m31001c(interfaceC2717e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        protected Object invokeSuspend(Object obj) {
            AbstractC2284p.m10703b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: X6.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d extends AbstractC6553d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(InterfaceC2717e interfaceC2717e, InterfaceC2721i interfaceC2721i) {
            super(interfaceC2717e, interfaceC2721i);
            AbstractC6232n.m31001c(interfaceC2717e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        protected Object invokeSuspend(Object obj) {
            AbstractC2284p.m10703b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static InterfaceC2717e m13418a(InterfaceC6127p interfaceC6127p, Object obj, InterfaceC2717e interfaceC2717e) {
        AbstractC6232n.m31003e(interfaceC6127p, "<this>");
        AbstractC6232n.m31003e(interfaceC2717e, "completion");
        InterfaceC2717e interfaceC2717eM32028a = AbstractC6557h.m32028a(interfaceC2717e);
        if (interfaceC6127p instanceof AbstractC6550a) {
            return ((AbstractC6550a) interfaceC6127p).create(obj, interfaceC2717eM32028a);
        }
        InterfaceC2721i context = interfaceC2717eM32028a.getContext();
        return context == C2722j.f11421n ? new a(interfaceC2717eM32028a, interfaceC6127p, obj) : new b(interfaceC2717eM32028a, context, interfaceC6127p, obj);
    }

    /* JADX INFO: renamed from: b */
    private static final InterfaceC2717e m13419b(InterfaceC2717e interfaceC2717e) {
        InterfaceC2721i context = interfaceC2717e.getContext();
        return context == C2722j.f11421n ? new c(interfaceC2717e) : new d(interfaceC2717e, context);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2717e m13420c(InterfaceC2717e interfaceC2717e) {
        InterfaceC2717e interfaceC2717eIntercepted;
        AbstractC6232n.m31003e(interfaceC2717e, "<this>");
        AbstractC6553d abstractC6553d = interfaceC2717e instanceof AbstractC6553d ? (AbstractC6553d) interfaceC2717e : null;
        return (abstractC6553d == null || (interfaceC2717eIntercepted = abstractC6553d.intercepted()) == null) ? interfaceC2717e : interfaceC2717eIntercepted;
    }

    /* JADX INFO: renamed from: d */
    public static Object m13421d(InterfaceC6127p interfaceC6127p, Object obj, InterfaceC2717e interfaceC2717e) {
        AbstractC6232n.m31003e(interfaceC6127p, "<this>");
        AbstractC6232n.m31003e(interfaceC2717e, "completion");
        return ((InterfaceC6127p) AbstractC6218F.m30968a(interfaceC6127p, 2)).invoke(obj, m13419b(AbstractC6557h.m32028a(interfaceC2717e)));
    }
}
