package p216Y;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6128q;

/* JADX INFO: renamed from: Y.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2900L {

    /* JADX INFO: renamed from: Y.L$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6128q {

        /* JADX INFO: renamed from: n */
        int f12012n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f12013o;

        a(InterfaceC2717e interfaceC2717e) {
            super(3, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6128q
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Object mo2553e(Object obj, Object obj2, Object obj3) {
            return m13504g((InterfaceC2891C) obj, ((Boolean) obj2).booleanValue(), (InterfaceC2717e) obj3);
        }

        /* JADX INFO: renamed from: g */
        public final Object m13504g(InterfaceC2891C interfaceC2891C, boolean z8, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(interfaceC2717e);
            aVar.f12013o = interfaceC2891C;
            return aVar.invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f12012n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC2891C interfaceC2891C = (InterfaceC2891C) this.f12013o;
            this.f12012n = 1;
            Object objMo13475c = interfaceC2891C.mo13475c(this);
            return objMo13475c == objE ? objE : objMo13475c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m13503a(InterfaceC2899K interfaceC2899K, InterfaceC2717e interfaceC2717e) {
        return interfaceC2899K.mo13501b(new a(null), interfaceC2717e);
    }
}
