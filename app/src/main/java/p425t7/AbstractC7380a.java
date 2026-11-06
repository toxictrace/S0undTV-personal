package p425t7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p434u7.C7475t;

/* JADX INFO: renamed from: t7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7380a implements InterfaceC7384e {

    /* JADX INFO: renamed from: t7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f31922n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f31923o;

        /* JADX INFO: renamed from: q */
        int f31925q;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f31923o = obj;
            this.f31925q |= Integer.MIN_VALUE;
            return AbstractC7380a.this.mo11351a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p425t7.InterfaceC7384e
    /* JADX INFO: renamed from: a */
    public final Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) throws Throwable {
        a aVar;
        Throwable th;
        C7475t c7475t;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f31925q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f31925q = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f31923o;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f31925q;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7475t = (C7475t) aVar.f31922n;
            try {
                AbstractC2284p.m10703b(obj);
                c7475t.releaseIntercepted();
                return C2267A.f9604a;
            } catch (Throwable th2) {
                th = th2;
                c7475t.releaseIntercepted();
                throw th;
            }
        }
        AbstractC2284p.m10703b(obj);
        C7475t c7475t2 = new C7475t(interfaceC7385f, aVar.getContext());
        try {
            aVar.f31922n = c7475t2;
            aVar.f31925q = 1;
            if (mo34728e(c7475t2, aVar) == objE) {
                return objE;
            }
            c7475t = c7475t2;
            c7475t.releaseIntercepted();
            return C2267A.f9604a;
        } catch (Throwable th3) {
            th = th3;
            c7475t = c7475t2;
            c7475t.releaseIntercepted();
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo34728e(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e);
}
