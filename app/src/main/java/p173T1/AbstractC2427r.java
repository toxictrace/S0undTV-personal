package p173T1;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7048i;
import p398q7.AbstractC7050j;
import p398q7.AbstractC7082z;
import p398q7.C7075v0;
import p398q7.EnumC7005Q;
import p398q7.InterfaceC7001O;
import p398q7.InterfaceC7078x;

/* JADX INFO: renamed from: T1.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2427r {

    /* JADX INFO: renamed from: T1.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f10139n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f10140o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC6127p f10141p;

        /* JADX INFO: renamed from: T1.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8056a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f10142n;

            /* JADX INFO: renamed from: o */
            private /* synthetic */ Object f10143o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ InterfaceC7078x f10144p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ InterfaceC6127p f10145q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8056a(InterfaceC7078x interfaceC7078x, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f10144p = interfaceC7078x;
                this.f10145q = interfaceC6127p;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                C8056a c8056a = new C8056a(this.f10144p, this.f10145q, interfaceC2717e);
                c8056a.f10143o = obj;
                return c8056a;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                InterfaceC7078x interfaceC7078x;
                Object objM10694b;
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f10142n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC7001O interfaceC7001O = (InterfaceC7001O) this.f10143o;
                    InterfaceC7078x interfaceC7078x2 = this.f10144p;
                    InterfaceC6127p interfaceC6127p = this.f10145q;
                    try {
                        C2283o.a aVar = C2283o.f9622o;
                        this.f10143o = interfaceC7078x2;
                        this.f10142n = 1;
                        obj = interfaceC6127p.invoke(interfaceC7001O, this);
                        if (obj == objE) {
                            return objE;
                        }
                        interfaceC7078x = interfaceC7078x2;
                    } catch (Throwable th) {
                        th = th;
                        interfaceC7078x = interfaceC7078x2;
                        C2283o.a aVar2 = C2283o.f9622o;
                        objM10694b = C2283o.m10694b(AbstractC2284p.m10702a(th));
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC7078x = (InterfaceC7078x) this.f10143o;
                    try {
                        AbstractC2284p.m10703b(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        C2283o.a aVar3 = C2283o.f9622o;
                        objM10694b = C2283o.m10694b(AbstractC2284p.m10702a(th));
                    }
                }
                objM10694b = C2283o.m10694b(obj);
                AbstractC7082z.m33395c(interfaceC7078x, objM10694b);
                return C2267A.f9604a;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((C8056a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX INFO: renamed from: T1.r$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class b extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f10146n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ InterfaceC7078x f10147o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(InterfaceC7078x interfaceC7078x, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f10147o = interfaceC7078x;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return new b(this.f10147o, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f10146n;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                    return obj;
                }
                AbstractC2284p.m10703b(obj);
                InterfaceC7078x interfaceC7078x = this.f10147o;
                this.f10146n = 1;
                Object objMo33221P0 = interfaceC7078x.mo33221P0(this);
                return objMo33221P0 == objE ? objE : objMo33221P0;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f10141p = interfaceC6127p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f10141p, interfaceC2717e);
            aVar.f10140o = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f10139n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC2721i.b bVarMo10367c = ((InterfaceC7001O) this.f10140o).mo33193h().mo10367c(InterfaceC2718f.f11419a);
            AbstractC6232n.m31000b(bVarMo10367c);
            InterfaceC2718f interfaceC2718f = (InterfaceC2718f) bVarMo10367c;
            InterfaceC7078x interfaceC7078xM33394b = AbstractC7082z.m33394b(null, 1, null);
            AbstractC7048i.m33285c(C7075v0.f30772n, interfaceC2718f, EnumC7005Q.UNDISPATCHED, new C8056a(interfaceC7078xM33394b, this.f10141p, null));
            while (!interfaceC7078xM33394b.mo33049k()) {
                try {
                    return AbstractC7048i.m33287e(interfaceC2718f, new b(interfaceC7078xM33394b, null));
                } catch (InterruptedException unused) {
                }
            }
            return interfaceC7078xM33394b.mo33222v();
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m11380a(InterfaceC6127p interfaceC6127p) {
        AbstractC6232n.m31003e(interfaceC6127p, "block");
        Thread.interrupted();
        return AbstractC7050j.m33291b(null, new a(interfaceC6127p, null), 1, null);
    }
}
