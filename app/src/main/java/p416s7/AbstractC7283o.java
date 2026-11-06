package p416s7;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p398q7.AbstractC7050j;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: s7.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7283o {

    /* JADX INFO: renamed from: s7.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f31512n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f31513o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC7293y f31514p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ Object f31515q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC7293y interfaceC7293y, Object obj, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f31514p = interfaceC7293y;
            this.f31515q = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f31514p, this.f31515q, interfaceC2717e);
            aVar.f31513o = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objM10694b;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f31512n;
            try {
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC7293y interfaceC7293y = this.f31514p;
                    Object obj2 = this.f31515q;
                    C2283o.a aVar = C2283o.f9622o;
                    this.f31512n = 1;
                    if (interfaceC7293y.mo34197i(obj2, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                }
                objM10694b = C2283o.m10694b(C2267A.f9604a);
            } catch (Throwable th) {
                C2283o.a aVar2 = C2283o.f9622o;
                objM10694b = C2283o.m10694b(AbstractC2284p.m10702a(th));
            }
            return C7279k.m34256b(C2283o.m10699g(objM10694b) ? C7279k.f31506b.m34268c(C2267A.f9604a) : C7279k.f31506b.m34266a(C2283o.m10696d(objM10694b)));
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m34286a(InterfaceC7293y interfaceC7293y, Object obj) {
        Object objMo34205t = interfaceC7293y.mo34205t(obj);
        if (objMo34205t instanceof C7279k.c) {
            return ((C7279k) AbstractC7050j.m33291b(null, new a(interfaceC7293y, obj, null), 1, null)).m34265k();
        }
        return C7279k.f31506b.m34268c(C2267A.f9604a);
    }
}
