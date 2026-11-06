package p425t7;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;
import p434u7.C7472q;

/* JADX INFO: renamed from: t7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7389j {

    /* JADX INFO: renamed from: t7.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f31947n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC7384e f31948o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC7384e interfaceC7384e, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f31948o = interfaceC7384e;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new a(this.f31948o, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f31947n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7384e interfaceC7384e = this.f31948o;
                this.f31947n = 1;
                if (AbstractC7386g.m34738g(interfaceC7384e, this) == objE) {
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

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m34762a(InterfaceC7384e interfaceC7384e, InterfaceC2717e interfaceC2717e) {
        Object objMo11351a = interfaceC7384e.mo11351a(C7472q.f32515n, interfaceC2717e);
        return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m34763b(InterfaceC7385f interfaceC7385f, InterfaceC7384e interfaceC7384e, InterfaceC2717e interfaceC2717e) {
        AbstractC7386g.m34744m(interfaceC7385f);
        Object objMo11351a = interfaceC7384e.mo11351a(interfaceC7385f, interfaceC2717e);
        return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC6976B0 m34764c(InterfaceC7384e interfaceC7384e, InterfaceC7001O interfaceC7001O) {
        return AbstractC7052k.m33295d(interfaceC7001O, null, null, new a(interfaceC7384e, null), 3, null);
    }
}
