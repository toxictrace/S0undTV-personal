package p155R1;

import java.util.concurrent.RejectedExecutionException;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7019X0;
import p398q7.AbstractC7048i;
import p398q7.C7062p;
import p398q7.InterfaceC7001O;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: R1.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class AbstractC2203B {

    /* JADX INFO: renamed from: R1.B$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7058n f9294n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AbstractC2246y f9295o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC6127p f9296p;

        /* JADX INFO: renamed from: R1.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8051a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f9297n;

            /* JADX INFO: renamed from: o */
            private /* synthetic */ Object f9298o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ AbstractC2246y f9299p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ InterfaceC7058n f9300q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ InterfaceC6127p f9301r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8051a(AbstractC2246y abstractC2246y, InterfaceC7058n interfaceC7058n, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f9299p = abstractC2246y;
                this.f9300q = interfaceC7058n;
                this.f9301r = interfaceC6127p;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                C8051a c8051a = new C8051a(this.f9299p, this.f9300q, this.f9301r, interfaceC2717e);
                c8051a.f9298o = obj;
                return c8051a;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                InterfaceC2717e interfaceC2717e;
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f9297n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC2721i.b bVarMo10367c = ((InterfaceC7001O) this.f9298o).mo33193h().mo10367c(InterfaceC2718f.f11419a);
                    AbstractC6232n.m31000b(bVarMo10367c);
                    InterfaceC2721i interfaceC2721iM10361c = AbstractC2203B.m10361c(this.f9299p, (InterfaceC2718f) bVarMo10367c);
                    InterfaceC7058n interfaceC7058n = this.f9300q;
                    C2283o.a aVar = C2283o.f9622o;
                    InterfaceC6127p interfaceC6127p = this.f9301r;
                    this.f9298o = interfaceC7058n;
                    this.f9297n = 1;
                    obj = AbstractC7048i.m33289g(interfaceC2721iM10361c, interfaceC6127p, this);
                    if (obj == objE) {
                        return objE;
                    }
                    interfaceC2717e = interfaceC7058n;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC2717e = (InterfaceC2717e) this.f9298o;
                    AbstractC2284p.m10703b(obj);
                }
                interfaceC2717e.resumeWith(C2283o.m10694b(obj));
                return C2267A.f9604a;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((C8051a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        a(InterfaceC7058n interfaceC7058n, AbstractC2246y abstractC2246y, InterfaceC6127p interfaceC6127p) {
            this.f9294n = interfaceC7058n;
            this.f9295o = abstractC2246y;
            this.f9296p = interfaceC6127p;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                AbstractC7048i.m33287e(this.f9294n.getContext().mo10366Y(InterfaceC2718f.f11419a), new C8051a(this.f9295o, this.f9294n, this.f9296p, null));
            } catch (Throwable th) {
                this.f9294n.mo33337s(th);
            }
        }
    }

    /* JADX INFO: renamed from: R1.B$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f9302n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f9303o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC6123l f9304p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f9304p = interfaceC6123l;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            b bVar = new b(this.f9304p, interfaceC2717e);
            bVar.f9303o = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f9302n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            if (((InterfaceC7001O) this.f9303o).mo33193h().mo10367c(C2212K.f9335o) == null) {
                throw new IllegalStateException("Expected a TransactionElement in the CoroutineContext but none was found.");
            }
            InterfaceC6123l interfaceC6123l = this.f9304p;
            this.f9302n = 1;
            Object objMo103a = interfaceC6123l.mo103a(this);
            return objMo103a == objE ? objE : objMo103a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m10360b(AbstractC2246y abstractC2246y, InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
        if (abstractC2246y.m10566G() && abstractC2246y.m10572O() && abstractC2246y.m10567H()) {
            return interfaceC6123l.mo103a(interfaceC2717e);
        }
        return interfaceC2717e.getContext().mo10367c(C2204C.f9305n) == null ? interfaceC6123l.mo103a(interfaceC2717e) : AbstractC2247z.m10627f(abstractC2246y, interfaceC6123l, interfaceC2717e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final InterfaceC2721i m10361c(AbstractC2246y abstractC2246y, InterfaceC2718f interfaceC2718f) {
        InterfaceC2721i interfaceC2721iMo10364W0 = interfaceC2718f.mo10364W0(new C2212K(interfaceC2718f));
        return interfaceC2721iMo10364W0.mo10364W0(AbstractC7019X0.m33227a(abstractC2246y.m10562C(), interfaceC2721iMo10364W0));
    }

    /* JADX INFO: renamed from: d */
    private static final Object m10362d(AbstractC2246y abstractC2246y, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        try {
            abstractC2246y.m10564E().execute(new a(c7062p, abstractC2246y, interfaceC6127p));
        } catch (RejectedExecutionException e9) {
            c7062p.mo33337s(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e9));
        }
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A;
    }

    /* JADX INFO: renamed from: e */
    public static final Object m10363e(AbstractC2246y abstractC2246y, InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
        b bVar = new b(interfaceC6123l, null);
        C2212K c2212k = (C2212K) interfaceC2717e.getContext().mo10367c(C2212K.f9335o);
        InterfaceC2718f interfaceC2718fM10419b = c2212k != null ? c2212k.m10419b() : null;
        return interfaceC2718fM10419b != null ? AbstractC7048i.m33289g(interfaceC2718fM10419b, bVar, interfaceC2717e) : m10362d(abstractC2246y, bVar, interfaceC2717e);
    }
}
