package p416s7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p398q7.AbstractC6989I;
import p398q7.C7062p;
import p398q7.EnumC7005Q;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: s7.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7288t {

    /* JADX INFO: renamed from: s7.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f31518n;

        /* JADX INFO: renamed from: o */
        Object f31519o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f31520p;

        /* JADX INFO: renamed from: q */
        int f31521q;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f31520p = obj;
            this.f31521q |= Integer.MIN_VALUE;
            return AbstractC7288t.m34291a(null, null, this);
        }
    }

    /* JADX INFO: renamed from: s7.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7058n f31522n;

        b(InterfaceC7058n interfaceC7058n) {
            this.f31522n = interfaceC7058n;
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m34295b((Throwable) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m34295b(Throwable th) {
            InterfaceC7058n interfaceC7058n = this.f31522n;
            C2283o.a aVar = C2283o.f9622o;
            interfaceC7058n.resumeWith(C2283o.m10694b(C2267A.f9604a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m34291a(InterfaceC7290v interfaceC7290v, InterfaceC6112a interfaceC6112a, InterfaceC2717e interfaceC2717e) {
        a aVar;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f31521q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f31521q = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f31520p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f31521q;
        try {
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj);
                if (aVar.getContext().mo10367c(InterfaceC6976B0.f30661l) != interfaceC7290v) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                aVar.f31518n = interfaceC7290v;
                aVar.f31519o = interfaceC6112a;
                aVar.f31521q = 1;
                C7062p c7062p = new C7062p(AbstractC2870b.m13420c(aVar), 1);
                c7062p.m33365G();
                interfaceC7290v.mo34199j(new b(c7062p));
                Object objM33363A = c7062p.m33363A();
                if (objM33363A == AbstractC2870b.m13422e()) {
                    AbstractC6557h.m32030c(aVar);
                }
                if (objM33363A == objE) {
                    return objE;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6112a = (InterfaceC6112a) aVar.f31519o;
                AbstractC2284p.m10703b(obj);
            }
            interfaceC6112a.mo1354c();
            return C2267A.f9604a;
        } catch (Throwable th) {
            interfaceC6112a.mo1354c();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7292x m34292b(InterfaceC7001O interfaceC7001O, InterfaceC2721i interfaceC2721i, int i8, InterfaceC6127p interfaceC6127p) {
        return m34293c(interfaceC7001O, interfaceC2721i, i8, EnumC7269a.SUSPEND, EnumC7005Q.DEFAULT, null, interfaceC6127p);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC7292x m34293c(InterfaceC7001O interfaceC7001O, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a, EnumC7005Q enumC7005Q, InterfaceC6123l interfaceC6123l, InterfaceC6127p interfaceC6127p) {
        C7289u c7289u = new C7289u(AbstractC6989I.m33171k(interfaceC7001O, interfaceC2721i), AbstractC7278j.m34254b(i8, enumC7269a, null, 4, null));
        if (interfaceC6123l != null) {
            c7289u.mo33051y0(interfaceC6123l);
        }
        c7289u.m33240U0(enumC7005Q, c7289u, interfaceC6127p);
        return c7289u;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC7292x m34294d(InterfaceC7001O interfaceC7001O, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a, EnumC7005Q enumC7005Q, InterfaceC6123l interfaceC6123l, InterfaceC6127p interfaceC6127p, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            interfaceC2721i = C2722j.f11421n;
        }
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        if ((i9 & 4) != 0) {
            enumC7269a = EnumC7269a.SUSPEND;
        }
        if ((i9 & 8) != 0) {
            enumC7005Q = EnumC7005Q.DEFAULT;
        }
        if ((i9 & 16) != 0) {
            interfaceC6123l = null;
        }
        InterfaceC6123l interfaceC6123l2 = interfaceC6123l;
        return m34293c(interfaceC7001O, interfaceC2721i, i8, enumC7269a, enumC7005Q, interfaceC6123l2, interfaceC6127p);
    }
}
