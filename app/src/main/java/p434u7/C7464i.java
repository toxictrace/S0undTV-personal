package p434u7;

import java.util.Iterator;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC7001O;
import p416s7.AbstractC7288t;
import p416s7.EnumC7269a;
import p416s7.InterfaceC7290v;
import p416s7.InterfaceC7292x;
import p425t7.InterfaceC7384e;

/* JADX INFO: renamed from: u7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7464i extends AbstractC7460e {

    /* JADX INFO: renamed from: q */
    private final Iterable f32487q;

    /* JADX INFO: renamed from: u7.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f32488n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC7384e f32489o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C7479x f32490p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC7384e interfaceC7384e, C7479x c7479x, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f32489o = interfaceC7384e;
            this.f32490p = c7479x;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new a(this.f32489o, this.f32490p, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f32488n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7384e interfaceC7384e = this.f32489o;
                C7479x c7479x = this.f32490p;
                this.f32488n = 1;
                if (interfaceC7384e.mo11351a(c7479x, this) == objE) {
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

    public /* synthetic */ C7464i(Iterable iterable, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a, int i9, AbstractC6226h abstractC6226h) {
        this(iterable, (i9 & 2) != 0 ? C2722j.f11421n : interfaceC2721i, (i9 & 4) != 0 ? -2 : i8, (i9 & 8) != 0 ? EnumC7269a.SUSPEND : enumC7269a);
    }

    @Override // p434u7.AbstractC7460e
    /* JADX INFO: renamed from: g */
    protected Object mo34729g(InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
        C7479x c7479x = new C7479x(interfaceC7290v);
        Iterator it = this.f32487q.iterator();
        while (it.hasNext()) {
            AbstractC7052k.m33295d(interfaceC7290v, null, null, new a((InterfaceC7384e) it.next(), c7479x, null), 3, null);
        }
        return C2267A.f9604a;
    }

    @Override // p434u7.AbstractC7460e
    /* JADX INFO: renamed from: h */
    protected AbstractC7460e mo34730h(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        return new C7464i(this.f32487q, interfaceC2721i, i8, enumC7269a);
    }

    @Override // p434u7.AbstractC7460e
    /* JADX INFO: renamed from: k */
    public InterfaceC7292x mo35123k(InterfaceC7001O interfaceC7001O) {
        return AbstractC7288t.m34292b(interfaceC7001O, this.f32473n, this.f32474o, m35121i());
    }

    public C7464i(Iterable iterable, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        super(interfaceC2721i, i8, enumC7269a);
        this.f32487q = iterable;
    }
}
