package p425t7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p416s7.EnumC7269a;
import p416s7.InterfaceC7290v;
import p434u7.AbstractC7460e;

/* JADX INFO: renamed from: t7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7381b extends C7382c {

    /* JADX INFO: renamed from: r */
    private final InterfaceC6127p f31926r;

    /* JADX INFO: renamed from: t7.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f31927n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f31928o;

        /* JADX INFO: renamed from: q */
        int f31930q;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f31928o = obj;
            this.f31930q |= Integer.MIN_VALUE;
            return C7381b.this.mo34729g(null, this);
        }
    }

    public /* synthetic */ C7381b(InterfaceC6127p interfaceC6127p, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a, int i9, AbstractC6226h abstractC6226h) {
        this(interfaceC6127p, (i9 & 2) != 0 ? C2722j.f11421n : interfaceC2721i, (i9 & 4) != 0 ? -2 : i8, (i9 & 8) != 0 ? EnumC7269a.SUSPEND : enumC7269a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p425t7.C7382c, p434u7.AbstractC7460e
    /* JADX INFO: renamed from: g */
    protected Object mo34729g(InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
        a aVar;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f31930q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f31930q = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f31928o;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f31930q;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            aVar.f31927n = interfaceC7290v;
            aVar.f31930q = 1;
            if (super.mo34729g(interfaceC7290v, aVar) == objE) {
                return objE;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7290v = (InterfaceC7290v) aVar.f31927n;
            AbstractC2284p.m10703b(obj);
        }
        if (interfaceC7290v.mo34206u()) {
            return C2267A.f9604a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // p425t7.C7382c, p434u7.AbstractC7460e
    /* JADX INFO: renamed from: h */
    protected AbstractC7460e mo34730h(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        return new C7381b(this.f31926r, interfaceC2721i, i8, enumC7269a);
    }

    public C7381b(InterfaceC6127p interfaceC6127p, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        super(interfaceC6127p, interfaceC2721i, i8, enumC7269a);
        this.f31926r = interfaceC6127p;
    }
}
