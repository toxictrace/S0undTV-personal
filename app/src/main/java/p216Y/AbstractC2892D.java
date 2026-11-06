package p216Y;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p398q7.AbstractC7082z;
import p398q7.InterfaceC7078x;
import p479z7.AbstractC8018g;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: Y.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2892D {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8012a f11976a = AbstractC8018g.m37586b(false, 1, null);

    /* JADX INFO: renamed from: b */
    private final InterfaceC7078x f11977b = AbstractC7082z.m33394b(null, 1, null);

    /* JADX INFO: renamed from: Y.D$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f11978n;

        /* JADX INFO: renamed from: o */
        Object f11979o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f11980p;

        /* JADX INFO: renamed from: r */
        int f11982r;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f11980p = obj;
            this.f11982r |= Integer.MIN_VALUE;
            return AbstractC2892D.this.m13478c(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m13476a(InterfaceC2717e interfaceC2717e) {
        Object objMo33221P0 = this.f11977b.mo33221P0(interfaceC2717e);
        return objMo33221P0 == AbstractC2870b.m13422e() ? objMo33221P0 : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: b */
    protected abstract Object mo13477b(InterfaceC2717e interfaceC2717e);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m13478c(InterfaceC2717e interfaceC2717e) throws Throwable {
        a aVar;
        InterfaceC8012a interfaceC8012a;
        AbstractC2892D abstractC2892D;
        InterfaceC8012a interfaceC8012a2;
        Throwable th;
        AbstractC2892D abstractC2892D2;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f11982r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f11982r = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f11980p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f11982r;
        try {
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj);
                if (this.f11977b.mo33049k()) {
                    return C2267A.f9604a;
                }
                interfaceC8012a = this.f11976a;
                aVar.f11978n = this;
                aVar.f11979o = interfaceC8012a;
                aVar.f11982r = 1;
                if (interfaceC8012a.mo11336n(null, aVar) != objE) {
                    abstractC2892D = this;
                }
                return objE;
            }
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8012a2 = (InterfaceC8012a) aVar.f11979o;
                abstractC2892D2 = (AbstractC2892D) aVar.f11978n;
                try {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC7078x interfaceC7078x = abstractC2892D2.f11977b;
                    C2267A c2267a = C2267A.f9604a;
                    interfaceC7078x.mo33392H0(c2267a);
                    interfaceC8012a2.mo11335m(null);
                    return c2267a;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC8012a2.mo11335m(null);
                    throw th;
                }
            }
            InterfaceC8012a interfaceC8012a3 = (InterfaceC8012a) aVar.f11979o;
            abstractC2892D = (AbstractC2892D) aVar.f11978n;
            AbstractC2284p.m10703b(obj);
            interfaceC8012a = interfaceC8012a3;
            if (abstractC2892D.f11977b.mo33049k()) {
                C2267A c2267a2 = C2267A.f9604a;
                interfaceC8012a.mo11335m(null);
                return c2267a2;
            }
            aVar.f11978n = abstractC2892D;
            aVar.f11979o = interfaceC8012a;
            aVar.f11982r = 2;
            if (abstractC2892D.mo13477b(aVar) != objE) {
                interfaceC8012a2 = interfaceC8012a;
                abstractC2892D2 = abstractC2892D;
                InterfaceC7078x interfaceC7078x2 = abstractC2892D2.f11977b;
                C2267A c2267a3 = C2267A.f9604a;
                interfaceC7078x2.mo33392H0(c2267a3);
                interfaceC8012a2.mo11335m(null);
                return c2267a3;
            }
            return objE;
        } catch (Throwable th3) {
            interfaceC8012a2 = interfaceC8012a;
            th = th3;
            interfaceC8012a2.mo11335m(null);
            throw th;
        }
    }
}
