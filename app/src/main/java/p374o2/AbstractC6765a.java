package p374o2;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p320i2.C6322d;
import p365n2.AbstractC6705b;
import p365n2.InterfaceC6704a;
import p384p2.AbstractC6855h;
import p402r2.C7123w;
import p416s7.AbstractC7288t;
import p416s7.InterfaceC7290v;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;

/* JADX INFO: renamed from: o2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6765a implements InterfaceC6768d {

    /* JADX INFO: renamed from: a */
    private final AbstractC6855h f29623a;

    /* JADX INFO: renamed from: o2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f29624n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f29625o;

        /* JADX INFO: renamed from: o2.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8146a extends AbstractC6233o implements InterfaceC6112a {

            /* JADX INFO: renamed from: o */
            final /* synthetic */ AbstractC6765a f29627o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ b f29628p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8146a(AbstractC6765a abstractC6765a, b bVar) {
                super(0);
                this.f29627o = abstractC6765a;
                this.f29628p = bVar;
            }

            /* JADX INFO: renamed from: b */
            public final void m32450b() {
                this.f29627o.f29623a.m32712f(this.f29628p);
            }

            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public /* bridge */ /* synthetic */ Object mo1354c() {
                m32450b();
                return C2267A.f9604a;
            }
        }

        /* JADX INFO: renamed from: o2.a$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class b implements InterfaceC6704a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ AbstractC6765a f29629a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ InterfaceC7290v f29630b;

            b(AbstractC6765a abstractC6765a, InterfaceC7290v interfaceC7290v) {
                this.f29629a = abstractC6765a;
                this.f29630b = interfaceC7290v;
            }

            @Override // p365n2.InterfaceC6704a
            /* JADX INFO: renamed from: a */
            public void mo32230a(Object obj) {
                this.f29630b.mo34297e().mo34205t(this.f29629a.mo32448f(obj) ? new AbstractC6705b.b(this.f29629a.mo32447e()) : AbstractC6705b.a.f29432a);
            }
        }

        a(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = AbstractC6765a.this.new a(interfaceC2717e);
            aVar.f29625o = obj;
            return aVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7290v, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f29624n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7290v interfaceC7290v = (InterfaceC7290v) this.f29625o;
                b bVar = new b(AbstractC6765a.this, interfaceC7290v);
                AbstractC6765a.this.f29623a.m32710c(bVar);
                C8146a c8146a = new C8146a(AbstractC6765a.this, bVar);
                this.f29624n = 1;
                if (AbstractC7288t.m34291a(interfaceC7290v, c8146a, this) == objE) {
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

    public AbstractC6765a(AbstractC6855h abstractC6855h) {
        AbstractC6232n.m31003e(abstractC6855h, "tracker");
        this.f29623a = abstractC6855h;
    }

    @Override // p374o2.InterfaceC6768d
    /* JADX INFO: renamed from: a */
    public InterfaceC7384e mo32236a(C6322d c6322d) {
        AbstractC6232n.m31003e(c6322d, "constraints");
        return AbstractC7386g.m34734c(new a(null));
    }

    @Override // p374o2.InterfaceC6768d
    /* JADX INFO: renamed from: c */
    public boolean mo32238c(C7123w c7123w) {
        AbstractC6232n.m31003e(c7123w, "workSpec");
        return mo32237b(c7123w) && mo32448f(this.f29623a.mo32698e());
    }

    /* JADX INFO: renamed from: e */
    protected abstract int mo32447e();

    /* JADX INFO: renamed from: f */
    protected abstract boolean mo32448f(Object obj);
}
