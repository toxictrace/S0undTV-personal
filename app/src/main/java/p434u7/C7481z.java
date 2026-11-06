package p434u7;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p425t7.InterfaceC7385f;
import p443v7.AbstractC7622L;

/* JADX INFO: renamed from: u7.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7481z implements InterfaceC7385f {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2721i f32530n;

    /* JADX INFO: renamed from: o */
    private final Object f32531o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC6127p f32532p;

    /* JADX INFO: renamed from: u7.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f32533n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f32534o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC7385f f32535p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f32535p = interfaceC7385f;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f32535p, interfaceC2717e);
            aVar.f32534o = obj;
            return aVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, InterfaceC2717e interfaceC2717e) {
            return ((a) create(obj, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f32533n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                Object obj2 = this.f32534o;
                InterfaceC7385f interfaceC7385f = this.f32535p;
                this.f32533n = 1;
                if (interfaceC7385f.mo2556b(obj2, this) == objE) {
                    return objE;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
            return C2267A.f9604a;
        }
    }

    public C7481z(InterfaceC7385f interfaceC7385f, InterfaceC2721i interfaceC2721i) {
        this.f32530n = interfaceC2721i;
        this.f32531o = AbstractC7622L.m35205g(interfaceC2721i);
        this.f32532p = new a(interfaceC7385f, null);
    }

    @Override // p425t7.InterfaceC7385f
    /* JADX INFO: renamed from: b */
    public Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) {
        Object objM35126b = AbstractC7461f.m35126b(this.f32530n, obj, this.f32531o, this.f32532p, interfaceC2717e);
        return objM35126b == AbstractC2870b.m13422e() ? objM35126b : C2267A.f9604a;
    }
}
