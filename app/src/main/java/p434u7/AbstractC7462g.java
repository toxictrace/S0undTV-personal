package p434u7;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.AbstractC6989I;
import p416s7.EnumC7269a;
import p416s7.InterfaceC7290v;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: u7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7462g extends AbstractC7460e {

    /* JADX INFO: renamed from: q */
    protected final InterfaceC7384e f32483q;

    /* JADX INFO: renamed from: u7.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f32484n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f32485o;

        a(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = AbstractC7462g.this.new a(interfaceC2717e);
            aVar.f32485o = obj;
            return aVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7385f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f32484n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7385f interfaceC7385f = (InterfaceC7385f) this.f32485o;
                AbstractC7462g abstractC7462g = AbstractC7462g.this;
                this.f32484n = 1;
                if (abstractC7462g.mo35132o(interfaceC7385f, this) == objE) {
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

    public AbstractC7462g(InterfaceC7384e interfaceC7384e, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        super(interfaceC2721i, i8, enumC7269a);
        this.f32483q = interfaceC7384e;
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ Object m35129l(AbstractC7462g abstractC7462g, InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        if (abstractC7462g.f32474o == -3) {
            InterfaceC2721i context = interfaceC2717e.getContext();
            InterfaceC2721i interfaceC2721iM33170j = AbstractC6989I.m33170j(context, abstractC7462g.f32473n);
            if (AbstractC6232n.m30999a(interfaceC2721iM33170j, context)) {
                Object objMo35132o = abstractC7462g.mo35132o(interfaceC7385f, interfaceC2717e);
                return objMo35132o == AbstractC2870b.m13422e() ? objMo35132o : C2267A.f9604a;
            }
            InterfaceC2718f.b bVar = InterfaceC2718f.f11419a;
            if (AbstractC6232n.m30999a(interfaceC2721iM33170j.mo10367c(bVar), context.mo10367c(bVar))) {
                Object objM35131n = abstractC7462g.m35131n(interfaceC7385f, interfaceC2721iM33170j, interfaceC2717e);
                return objM35131n == AbstractC2870b.m13422e() ? objM35131n : C2267A.f9604a;
            }
        }
        Object objMo11351a = super.mo11351a(interfaceC7385f, interfaceC2717e);
        return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ Object m35130m(AbstractC7462g abstractC7462g, InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
        Object objMo35132o = abstractC7462g.mo35132o(new C7479x(interfaceC7290v), interfaceC2717e);
        return objMo35132o == AbstractC2870b.m13422e() ? objMo35132o : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: n */
    private final Object m35131n(InterfaceC7385f interfaceC7385f, InterfaceC2721i interfaceC2721i, InterfaceC2717e interfaceC2717e) {
        return AbstractC7461f.m35127c(interfaceC2721i, AbstractC7461f.m35128d(interfaceC7385f, interfaceC2717e.getContext()), null, new a(null), interfaceC2717e, 4, null);
    }

    @Override // p434u7.AbstractC7460e, p425t7.InterfaceC7384e
    /* JADX INFO: renamed from: a */
    public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        return m35129l(this, interfaceC7385f, interfaceC2717e);
    }

    @Override // p434u7.AbstractC7460e
    /* JADX INFO: renamed from: g */
    protected Object mo34729g(InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
        return m35130m(this, interfaceC7290v, interfaceC2717e);
    }

    /* JADX INFO: renamed from: o */
    protected abstract Object mo35132o(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e);

    @Override // p434u7.AbstractC7460e
    public String toString() {
        return this.f32483q + " -> " + super.toString();
    }
}
