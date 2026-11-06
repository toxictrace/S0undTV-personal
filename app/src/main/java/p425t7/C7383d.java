package p425t7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.C6214B;
import p434u7.AbstractC7473r;

/* JADX INFO: renamed from: t7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7383d implements InterfaceC7384e {

    /* JADX INFO: renamed from: n */
    private final InterfaceC7384e f31932n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC6123l f31933o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC6127p f31934p;

    /* JADX INFO: renamed from: t7.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a implements InterfaceC7385f {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ C6214B f31936o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC7385f f31937p;

        /* JADX INFO: renamed from: t7.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8147a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            /* synthetic */ Object f31938n;

            /* JADX INFO: renamed from: p */
            int f31940p;

            C8147a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f31938n = obj;
                this.f31940p |= Integer.MIN_VALUE;
                return a.this.mo2556b(null, this);
            }
        }

        a(C6214B c6214b, InterfaceC7385f interfaceC7385f) {
            this.f31936o = c6214b;
            this.f31937p = interfaceC7385f;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p425t7.InterfaceC7385f
        /* JADX INFO: renamed from: b */
        public final Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) {
            C8147a c8147a;
            if (interfaceC2717e instanceof C8147a) {
                c8147a = (C8147a) interfaceC2717e;
                int i8 = c8147a.f31940p;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    c8147a.f31940p = i8 - Integer.MIN_VALUE;
                } else {
                    c8147a = new C8147a(interfaceC2717e);
                }
            } else {
                c8147a = new C8147a(interfaceC2717e);
            }
            Object obj2 = c8147a.f31938n;
            Object objE = AbstractC2870b.m13422e();
            int i9 = c8147a.f31940p;
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj2);
                Object objMo103a = C7383d.this.f31933o.mo103a(obj);
                Object obj3 = this.f31936o.f27849n;
                if (obj3 != AbstractC7473r.f32516a && ((Boolean) C7383d.this.f31934p.invoke(obj3, objMo103a)).booleanValue()) {
                    return C2267A.f9604a;
                }
                this.f31936o.f27849n = objMo103a;
                InterfaceC7385f interfaceC7385f = this.f31937p;
                c8147a.f31940p = 1;
                if (interfaceC7385f.mo2556b(obj, c8147a) == objE) {
                    return objE;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj2);
            }
            return C2267A.f9604a;
        }
    }

    public C7383d(InterfaceC7384e interfaceC7384e, InterfaceC6123l interfaceC6123l, InterfaceC6127p interfaceC6127p) {
        this.f31932n = interfaceC7384e;
        this.f31933o = interfaceC6123l;
        this.f31934p = interfaceC6127p;
    }

    @Override // p425t7.InterfaceC7384e
    /* JADX INFO: renamed from: a */
    public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        C6214B c6214b = new C6214B();
        c6214b.f27849n = AbstractC7473r.f32516a;
        Object objMo11351a = this.f31932n.mo11351a(new a(c6214b, interfaceC7385f), interfaceC2717e);
        return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
    }
}
