package p268d0;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2913i;
import p295f7.InterfaceC6127p;

/* JADX INFO: renamed from: d0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5861i {

    /* JADX INFO: renamed from: d0.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f26281n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f26282o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC6127p f26283p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f26283p = interfaceC6127p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f26283p, interfaceC2717e);
            aVar.f26282o = obj;
            return aVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC5858f abstractC5858f, InterfaceC2717e interfaceC2717e) {
            return ((a) create(abstractC5858f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f26281n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C5855c c5855c = (C5855c) this.f26282o;
                AbstractC2284p.m10703b(obj);
                return c5855c;
            }
            AbstractC2284p.m10703b(obj);
            C5855c c5855cM29401c = ((AbstractC5858f) this.f26282o).m29401c();
            InterfaceC6127p interfaceC6127p = this.f26283p;
            this.f26282o = c5855cM29401c;
            this.f26281n = 1;
            return interfaceC6127p.invoke(c5855cM29401c, this) == objE ? objE : c5855cM29401c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m29414a(InterfaceC2913i interfaceC2913i, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        return interfaceC2913i.mo13524a(new a(interfaceC6127p, null), interfaceC2717e);
    }
}
