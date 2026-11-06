package p434u7;

import p205W6.InterfaceC2717e;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6218F;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: u7.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7476u {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC6128q f32524a;

    /* JADX INFO: renamed from: u7.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    /* synthetic */ class a extends AbstractC6230l implements InterfaceC6128q {

        /* JADX INFO: renamed from: w */
        public static final a f32525w = new a();

        a() {
            super(3, InterfaceC7385f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p295f7.InterfaceC6128q
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object mo2553e(InterfaceC7385f interfaceC7385f, Object obj, InterfaceC2717e interfaceC2717e) {
            return interfaceC7385f.mo2556b(obj, interfaceC2717e);
        }
    }

    static {
        a aVar = a.f32525w;
        AbstractC6232n.m31001c(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f32524a = (InterfaceC6128q) AbstractC6218F.m30968a(aVar, 3);
    }
}
