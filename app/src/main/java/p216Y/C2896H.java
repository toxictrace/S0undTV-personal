package p216Y;

import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;
import p479z7.AbstractC8018g;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: Y.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2896H implements InterfaceC2924t {

    /* JADX INFO: renamed from: a */
    private final String f11996a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8012a f11997b;

    /* JADX INFO: renamed from: c */
    private final C2906b f11998c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7384e f11999d;

    /* JADX INFO: renamed from: Y.H$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12000n;

        /* JADX INFO: renamed from: o */
        Object f12001o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f12002p;

        /* JADX INFO: renamed from: r */
        int f12004r;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12002p = obj;
            this.f12004r |= Integer.MIN_VALUE;
            return C2896H.this.mo13493b(null, this);
        }
    }

    /* JADX INFO: renamed from: Y.H$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12005n;

        /* JADX INFO: renamed from: o */
        boolean f12006o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f12007p;

        /* JADX INFO: renamed from: r */
        int f12009r;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12007p = obj;
            this.f12009r |= Integer.MIN_VALUE;
            return C2896H.this.mo13495d(null, this);
        }
    }

    /* JADX INFO: renamed from: Y.H$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f12010n;

        c(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new c(interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            return ((c) create(interfaceC7385f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f12010n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            return C2267A.f9604a;
        }
    }

    public C2896H(String str) {
        AbstractC6232n.m31003e(str, "filePath");
        this.f11996a = str;
        this.f11997b = AbstractC8018g.m37586b(false, 1, null);
        this.f11998c = new C2906b(0);
        this.f11999d = AbstractC7386g.m34747p(new c(null));
    }

    @Override // p216Y.InterfaceC2924t
    /* JADX INFO: renamed from: a */
    public Object mo13492a(InterfaceC2717e interfaceC2717e) {
        return AbstractC6551b.m32018b(this.f11998c.m13509b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p216Y.InterfaceC2924t
    /* JADX INFO: renamed from: b */
    public Object mo13493b(InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) throws Throwable {
        a aVar;
        InterfaceC8012a interfaceC8012a;
        Throwable th;
        InterfaceC8012a interfaceC8012a2;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f12004r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f12004r = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f12002p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f12004r;
        try {
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj);
                interfaceC8012a = this.f11997b;
                aVar.f12000n = interfaceC6123l;
                aVar.f12001o = interfaceC8012a;
                aVar.f12004r = 1;
                if (interfaceC8012a.mo11336n(null, aVar) != objE) {
                }
                return objE;
            }
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8012a2 = (InterfaceC8012a) aVar.f12000n;
                try {
                    AbstractC2284p.m10703b(obj);
                    interfaceC8012a2.mo11335m(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC8012a2.mo11335m(null);
                    throw th;
                }
            }
            InterfaceC8012a interfaceC8012a3 = (InterfaceC8012a) aVar.f12001o;
            InterfaceC6123l interfaceC6123l2 = (InterfaceC6123l) aVar.f12000n;
            AbstractC2284p.m10703b(obj);
            interfaceC8012a = interfaceC8012a3;
            interfaceC6123l = interfaceC6123l2;
            aVar.f12000n = interfaceC8012a;
            aVar.f12001o = null;
            aVar.f12004r = 2;
            Object objMo103a = interfaceC6123l.mo103a(aVar);
            if (objMo103a != objE) {
                InterfaceC8012a interfaceC8012a4 = interfaceC8012a;
                obj = objMo103a;
                interfaceC8012a2 = interfaceC8012a4;
                interfaceC8012a2.mo11335m(null);
                return obj;
            }
            return objE;
        } catch (Throwable th3) {
            InterfaceC8012a interfaceC8012a5 = interfaceC8012a;
            th = th3;
            interfaceC8012a2 = interfaceC8012a5;
            interfaceC8012a2.mo11335m(null);
            throw th;
        }
    }

    @Override // p216Y.InterfaceC2924t
    /* JADX INFO: renamed from: c */
    public Object mo13494c(InterfaceC2717e interfaceC2717e) {
        return AbstractC6551b.m32018b(this.f11998c.m13511d());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p216Y.InterfaceC2924t
    /* JADX INFO: renamed from: d */
    public Object mo13495d(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) throws Throwable {
        b bVar;
        InterfaceC8012a interfaceC8012a;
        Throwable th;
        boolean z8;
        if (interfaceC2717e instanceof b) {
            bVar = (b) interfaceC2717e;
            int i8 = bVar.f12009r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                bVar.f12009r = i8 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2717e);
            }
        } else {
            bVar = new b(interfaceC2717e);
        }
        Object obj = bVar.f12007p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = bVar.f12009r;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z8 = bVar.f12006o;
            interfaceC8012a = (InterfaceC8012a) bVar.f12005n;
            try {
                AbstractC2284p.m10703b(obj);
                if (z8) {
                    interfaceC8012a.mo11335m(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z8) {
                    interfaceC8012a.mo11335m(null);
                }
                throw th;
            }
        }
        AbstractC2284p.m10703b(obj);
        InterfaceC8012a interfaceC8012a2 = this.f11997b;
        boolean zMo11332c = interfaceC8012a2.mo11332c(null);
        try {
            Object objM32017a = AbstractC6551b.m32017a(zMo11332c);
            bVar.f12005n = interfaceC8012a2;
            bVar.f12006o = zMo11332c;
            bVar.f12009r = 1;
            Object objInvoke = interfaceC6127p.invoke(objM32017a, bVar);
            if (objInvoke == objE) {
                return objE;
            }
            interfaceC8012a = interfaceC8012a2;
            obj = objInvoke;
            z8 = zMo11332c;
            if (z8) {
                interfaceC8012a.mo11335m(null);
            }
            return obj;
        } catch (Throwable th3) {
            interfaceC8012a = interfaceC8012a2;
            th = th3;
            z8 = zMo11332c;
            if (z8) {
                interfaceC8012a.mo11335m(null);
            }
            throw th;
        }
    }

    @Override // p216Y.InterfaceC2924t
    /* JADX INFO: renamed from: e */
    public InterfaceC7384e mo13496e() {
        return this.f11999d;
    }
}
