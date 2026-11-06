package p173T1;

import android.database.SQLException;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2272d;
import p164S1.AbstractC2324d;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p227Z1.AbstractC3040a;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3042c;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p305g7.C6214B;
import p389p7.AbstractC6924c;
import p389p7.C6922a;
import p389p7.EnumC6925d;
import p398q7.AbstractC7048i;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: T1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2417h implements InterfaceC2412c {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3042c f10007n;

    /* JADX INFO: renamed from: o */
    private final C2424o f10008o;

    /* JADX INFO: renamed from: p */
    private final C2424o f10009p;

    /* JADX INFO: renamed from: q */
    private final C2411b f10010q;

    /* JADX INFO: renamed from: r */
    private final ThreadLocal f10011r;

    /* JADX INFO: renamed from: s */
    private volatile boolean f10012s;

    /* JADX INFO: renamed from: t */
    private long f10013t;

    /* JADX INFO: renamed from: u */
    private int f10014u;

    /* JADX INFO: renamed from: T1.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        boolean f10015n;

        /* JADX INFO: renamed from: o */
        Object f10016o;

        /* JADX INFO: renamed from: p */
        Object f10017p;

        /* JADX INFO: renamed from: q */
        Object f10018q;

        /* JADX INFO: renamed from: r */
        Object f10019r;

        /* JADX INFO: renamed from: s */
        Object f10020s;

        /* JADX INFO: renamed from: t */
        Object f10021t;

        /* JADX INFO: renamed from: u */
        /* synthetic */ Object f10022u;

        /* JADX INFO: renamed from: w */
        int f10024w;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10022u = obj;
            this.f10024w |= Integer.MIN_VALUE;
            return C2417h.this.mo11316q(false, null, this);
        }
    }

    /* JADX INFO: renamed from: T1.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f10025n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6127p f10026o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C2425p f10027p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC6127p interfaceC6127p, C2425p c2425p, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f10026o = interfaceC6127p;
            this.f10027p = c2425p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new b(this.f10026o, this.f10027p, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f10025n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC6127p interfaceC6127p = this.f10026o;
            C2425p c2425p = this.f10027p;
            this.f10025n = 1;
            Object objInvoke = interfaceC6127p.invoke(c2425p, this);
            return objInvoke == objE ? objE : objInvoke;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: T1.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f10028n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6127p f10029o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C6214B f10030p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC6127p interfaceC6127p, C6214B c6214b, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f10029o = interfaceC6127p;
            this.f10030p = c6214b;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new c(this.f10029o, this.f10030p, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f10028n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC6127p interfaceC6127p = this.f10029o;
            Object obj2 = this.f10030p.f27849n;
            this.f10028n = 1;
            Object objInvoke = interfaceC6127p.invoke(obj2, this);
            return objInvoke == objE ? objE : objInvoke;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((c) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public C2417h(final InterfaceC3042c interfaceC3042c, final String str, int i8) {
        AbstractC6232n.m31003e(interfaceC3042c, "driver");
        AbstractC6232n.m31003e(str, "fileName");
        this.f10010q = new C2411b();
        this.f10011r = new ThreadLocal();
        C6922a.a aVar = C6922a.f29952o;
        this.f10013t = AbstractC6924c.m32907o(30, EnumC6925d.SECONDS);
        this.f10014u = 2;
        this.f10007n = interfaceC3042c;
        C2424o c2424o = new C2424o(1, new InterfaceC6112a() { // from class: T1.g
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C2417h.m11323m(interfaceC3042c, str);
            }
        }, i8);
        this.f10008o = c2424o;
        this.f10009p = c2424o;
    }

    /* JADX INFO: renamed from: J */
    private final void m11317J(boolean z8) {
        String str = z8 ? "reader" : "writer";
        StringBuilder sb = new StringBuilder();
        sb.append("Timed out attempting to acquire a " + str + " connection.");
        sb.append('\n');
        sb.append('\n');
        sb.append("Writer pool:");
        sb.append('\n');
        this.f10009p.m11365d(sb);
        sb.append("Reader pool:");
        sb.append('\n');
        this.f10008o.m11365d(sb);
        try {
            AbstractC3040a.m14028b(5, sb.toString());
            throw new C2272d();
        } catch (SQLException e9) {
            int i8 = this.f10014u;
            if (i8 == 1) {
                throw e9;
            }
            if (i8 != 2) {
                return;
            }
            e9.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final C2267A m11318O(C2417h c2417h, boolean z8) {
        c2417h.m11317J(z8);
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final InterfaceC3041b m11323m(InterfaceC3042c interfaceC3042c, String str) {
        return interfaceC3042c.mo10493a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final InterfaceC3041b m11324n(InterfaceC3042c interfaceC3042c, String str) throws Exception {
        InterfaceC3041b interfaceC3041bMo10493a = interfaceC3042c.mo10493a(str);
        AbstractC3040a.m14027a(interfaceC3041bMo10493a, "PRAGMA query_only = 1");
        return interfaceC3041bMo10493a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final InterfaceC3041b m11325r(InterfaceC3042c interfaceC3042c, String str) {
        return interfaceC3042c.mo10493a(str);
    }

    /* JADX INFO: renamed from: v */
    private final InterfaceC2721i m11326v(C2425p c2425p) {
        return new C2410a(this.f10010q, c2425p).mo10364W0(AbstractC2324d.m10837a(this.f10011r, c2425p));
    }

    @Override // p173T1.InterfaceC2412c, java.lang.AutoCloseable
    public void close() {
        if (this.f10012s) {
            return;
        }
        this.f10012s = true;
        this.f10008o.m11364c();
        this.f10009p.m11364c();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0130  */
    /* JADX WARN: Code duplicated, block: B:71:0x013c A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #2 {all -> 0x0176, blocks: (B:64:0x0121, B:69:0x0131, B:71:0x013c, B:81:0x017a, B:82:0x0181), top: B:101:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x015c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0164  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x017a A[Catch: all -> 0x0176, TRY_ENTER, TryCatch #2 {all -> 0x0176, blocks: (B:64:0x0121, B:69:0x0131, B:71:0x013c, B:81:0x017a, B:82:0x0181), top: B:101:0x0121 }] */
    @Override // p173T1.InterfaceC2412c
    /* JADX INFO: renamed from: q */
    public Object mo11316q(boolean z8, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) throws Exception {
        a aVar;
        C6214B c6214b;
        Throwable th;
        C2424o c2424o;
        InterfaceC2721i context;
        InterfaceC6127p interfaceC6127p2;
        C2411b c2411b;
        C2424o c2424o2;
        C6214B c6214b2;
        Object obj;
        C6214B c6214b3;
        C2425p c2425p;
        final boolean z9 = z8;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f10024w;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f10024w = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object objM33289g = aVar.f10022u;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f10024w;
        boolean z10 = true;
        if (i9 != 0) {
            if (i9 == 1) {
                AbstractC2284p.m10703b(objM33289g);
                return objM33289g;
            }
            if (i9 == 2) {
                AbstractC2284p.m10703b(objM33289g);
                return objM33289g;
            }
            if (i9 == 3) {
                z9 = aVar.f10015n;
                c2411b = (C2411b) aVar.f10021t;
                C6214B c6214b4 = (C6214B) aVar.f10020s;
                InterfaceC2721i interfaceC2721i = (InterfaceC2721i) aVar.f10019r;
                C6214B c6214b5 = (C6214B) aVar.f10018q;
                c2424o2 = (C2424o) aVar.f10017p;
                interfaceC6127p2 = (InterfaceC6127p) aVar.f10016o;
                try {
                    AbstractC2284p.m10703b(objM33289g);
                    c6214b2 = c6214b4;
                    c6214b = c6214b5;
                    context = interfaceC2721i;
                    try {
                        C2419j c2419jM11337r = ((C2419j) objM33289g).m11337r(context);
                        if (this.f10008o != this.f10009p || !z9) {
                            z10 = false;
                        }
                        c6214b2.f27849n = new C2425p(c2411b, c2419jM11337r, z10);
                        obj = c6214b.f27849n;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        InterfaceC2721i interfaceC2721iM11326v = m11326v((C2425p) obj);
                        c cVar = new c(interfaceC6127p2, c6214b, null);
                        aVar.f10016o = c2424o2;
                        aVar.f10017p = c6214b;
                        aVar.f10018q = null;
                        aVar.f10019r = null;
                        aVar.f10020s = null;
                        aVar.f10021t = null;
                        aVar.f10024w = 4;
                        objM33289g = AbstractC7048i.m33289g(interfaceC2721iM11326v, cVar, aVar);
                        if (objM33289g != objE) {
                            c6214b3 = c6214b;
                            c2424o = c2424o2;
                        }
                        return objE;
                    } catch (Throwable th2) {
                        th = th2;
                        c2424o = c2424o2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c6214b = c6214b5;
                    c2424o = c2424o2;
                    throw th;
                }
            }
            if (i9 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6214b3 = (C6214B) aVar.f10017p;
            c2424o = (C2424o) aVar.f10016o;
            try {
                AbstractC2284p.m10703b(objM33289g);
            } catch (Throwable th4) {
                c6214b = c6214b3;
                th = th4;
            }
            c2425p = (C2425p) c6214b3.f27849n;
            if (c2425p != null) {
                c2425p.m11377n();
                c2425p.m11375l().m11338v();
                c2424o.m11366e(c2425p.m11375l());
            }
            return objM33289g;
        }
        AbstractC2284p.m10703b(objM33289g);
        if (this.f10012s) {
            AbstractC3040a.m14028b(21, "Connection pool is closed");
            throw new C2272d();
        }
        C2425p c2425pM11315b = (C2425p) this.f10011r.get();
        if (c2425pM11315b == null) {
            C2410a c2410a = (C2410a) aVar.getContext().mo10367c(this.f10010q);
            c2425pM11315b = c2410a != null ? c2410a.m11315b() : null;
        }
        if (c2425pM11315b == null) {
            C2424o c2424o3 = z9 ? this.f10008o : this.f10009p;
            c6214b = new C6214B();
            try {
                context = aVar.getContext();
                C2411b c2411b2 = this.f10010q;
                long j8 = this.f10013t;
                InterfaceC6112a interfaceC6112a = new InterfaceC6112a() { // from class: T1.f
                    @Override // p295f7.InterfaceC6112a
                    /* JADX INFO: renamed from: c */
                    public final Object mo1354c() {
                        return C2417h.m11318O(this.f10003n, z9);
                    }
                };
                aVar.f10016o = interfaceC6127p;
                aVar.f10017p = c2424o3;
                aVar.f10018q = c6214b;
                aVar.f10019r = context;
                aVar.f10020s = c6214b;
                aVar.f10021t = c2411b2;
                aVar.f10015n = z9;
                aVar.f10024w = 3;
                Object objM11363b = c2424o3.m11363b(j8, interfaceC6112a, aVar);
                if (objM11363b != objE) {
                    interfaceC6127p2 = interfaceC6127p;
                    c2411b = c2411b2;
                    c2424o2 = c2424o3;
                    objM33289g = objM11363b;
                    c6214b2 = c6214b;
                    C2419j c2419jM11337r2 = ((C2419j) objM33289g).m11337r(context);
                    if (this.f10008o != this.f10009p) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    c6214b2.f27849n = new C2425p(c2411b, c2419jM11337r2, z10);
                    obj = c6214b.f27849n;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    InterfaceC2721i interfaceC2721iM11326v2 = m11326v((C2425p) obj);
                    c cVar2 = new c(interfaceC6127p2, c6214b, null);
                    aVar.f10016o = c2424o2;
                    aVar.f10017p = c6214b;
                    aVar.f10018q = null;
                    aVar.f10019r = null;
                    aVar.f10020s = null;
                    aVar.f10021t = null;
                    aVar.f10024w = 4;
                    objM33289g = AbstractC7048i.m33289g(interfaceC2721iM11326v2, cVar2, aVar);
                    if (objM33289g != objE) {
                        c6214b3 = c6214b;
                        c2424o = c2424o2;
                        c2425p = (C2425p) c6214b3.f27849n;
                        if (c2425p != null) {
                            c2425p.m11377n();
                            c2425p.m11375l().m11338v();
                            c2424o.m11366e(c2425p.m11375l());
                        }
                        return objM33289g;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                c2424o = c2424o3;
            }
        } else {
            if (!z9 && c2425pM11315b.m11376m()) {
                AbstractC3040a.m14028b(1, "Cannot upgrade connection from reader to writer");
                throw new C2272d();
            }
            if (aVar.getContext().mo10367c(this.f10010q) == null) {
                InterfaceC2721i interfaceC2721iM11326v3 = m11326v(c2425pM11315b);
                b bVar = new b(interfaceC6127p, c2425pM11315b, null);
                aVar.f10024w = 1;
                Object objM33289g2 = AbstractC7048i.m33289g(interfaceC2721iM11326v3, bVar, aVar);
                if (objM33289g2 != objE) {
                    return objM33289g2;
                }
            } else {
                aVar.f10024w = 2;
                Object objInvoke = interfaceC6127p.invoke(c2425pM11315b, aVar);
                if (objInvoke != objE) {
                    return objInvoke;
                }
            }
        }
        return objE;
        try {
            throw th;
        } catch (Throwable th6) {
            try {
                C2425p c2425p2 = (C2425p) c6214b.f27849n;
                if (c2425p2 == null) {
                    throw th6;
                }
                c2425p2.m11377n();
                c2425p2.m11375l().m11338v();
                c2424o.m11366e(c2425p2.m11375l());
                throw th6;
            } catch (Throwable th7) {
                AbstractC2269a.m10681a(th, th7);
                throw th6;
            }
        }
    }

    public C2417h(final InterfaceC3042c interfaceC3042c, final String str, int i8, int i9, int i10) {
        AbstractC6232n.m31003e(interfaceC3042c, "driver");
        AbstractC6232n.m31003e(str, "fileName");
        this.f10010q = new C2411b();
        this.f10011r = new ThreadLocal();
        C6922a.a aVar = C6922a.f29952o;
        this.f10013t = AbstractC6924c.m32907o(30, EnumC6925d.SECONDS);
        this.f10014u = 2;
        if (i8 <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i9 > 0) {
            this.f10007n = interfaceC3042c;
            this.f10008o = new C2424o(i8, new InterfaceC6112a() { // from class: T1.d
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C2417h.m11324n(interfaceC3042c, str);
                }
            }, i10);
            this.f10009p = new C2424o(i9, new InterfaceC6112a() { // from class: T1.e
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C2417h.m11325r(interfaceC3042c, str);
                }
            }, i10);
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}
