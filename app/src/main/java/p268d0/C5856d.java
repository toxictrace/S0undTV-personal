package p268d0;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2913i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p425t7.InterfaceC7384e;

/* JADX INFO: renamed from: d0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5856d implements InterfaceC2913i {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2913i f26274a;

    /* JADX INFO: renamed from: d0.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f26275n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f26276o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC6127p f26277p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f26277p = interfaceC6127p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f26277p, interfaceC2717e);
            aVar.f26276o = obj;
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
            int i8 = this.f26275n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                AbstractC5858f abstractC5858f = (AbstractC5858f) this.f26276o;
                InterfaceC6127p interfaceC6127p = this.f26277p;
                this.f26275n = 1;
                obj = interfaceC6127p.invoke(abstractC5858f, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
            AbstractC5858f abstractC5858f2 = (AbstractC5858f) obj;
            AbstractC6232n.m31001c(abstractC5858f2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((C5855c) abstractC5858f2).m29391f();
            return abstractC5858f2;
        }
    }

    public C5856d(InterfaceC2913i interfaceC2913i) {
        AbstractC6232n.m31003e(interfaceC2913i, "delegate");
        this.f26274a = interfaceC2913i;
    }

    @Override // p216Y.InterfaceC2913i
    /* JADX INFO: renamed from: a */
    public Object mo13524a(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        return this.f26274a.mo13524a(new a(interfaceC6127p, null), interfaceC2717e);
    }

    @Override // p216Y.InterfaceC2913i
    public InterfaceC7384e getData() {
        return this.f26274a.getData();
    }
}
