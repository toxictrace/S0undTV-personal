package p216Y;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2276h;
import p160R6.AbstractC2284p;
import p160R6.AbstractC2287s;
import p160R6.C2267A;
import p160R6.C2280l;
import p160R6.InterfaceC2275g;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p305g7.C6214B;
import p305g7.C6242x;
import p305g7.C6244z;
import p398q7.AbstractC7048i;
import p398q7.AbstractC7052k;
import p398q7.AbstractC7082z;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;
import p398q7.InterfaceC7078x;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;
import p479z7.AbstractC8018g;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: Y.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2915k implements InterfaceC2913i {

    /* JADX INFO: renamed from: m */
    public static final a f12044m = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC2898J f12045a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2909e f12046b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7001O f12047c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7384e f12048d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC8012a f12049e;

    /* JADX INFO: renamed from: f */
    private int f12050f;

    /* JADX INFO: renamed from: g */
    private InterfaceC6976B0 f12051g;

    /* JADX INFO: renamed from: h */
    private final C2916l f12052h;

    /* JADX INFO: renamed from: i */
    private final b f12053i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC2275g f12054j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC2275g f12055k;

    /* JADX INFO: renamed from: l */
    private final C2895G f12056l;

    /* JADX INFO: renamed from: Y.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Y.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b extends AbstractC2892D {

        /* JADX INFO: renamed from: c */
        private List f12057c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C2915k f12058d;

        /* JADX INFO: renamed from: Y.k$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            Object f12059n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f12060o;

            /* JADX INFO: renamed from: q */
            int f12062q;

            a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f12060o = obj;
                this.f12062q |= Integer.MIN_VALUE;
                return b.this.mo13477b(this);
            }
        }

        /* JADX INFO: renamed from: Y.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8076b extends AbstractC6562m implements InterfaceC6123l {

            /* JADX INFO: renamed from: n */
            Object f12063n;

            /* JADX INFO: renamed from: o */
            Object f12064o;

            /* JADX INFO: renamed from: p */
            Object f12065p;

            /* JADX INFO: renamed from: q */
            Object f12066q;

            /* JADX INFO: renamed from: r */
            Object f12067r;

            /* JADX INFO: renamed from: s */
            int f12068s;

            /* JADX INFO: renamed from: t */
            int f12069t;

            /* JADX INFO: renamed from: u */
            final /* synthetic */ C2915k f12070u;

            /* JADX INFO: renamed from: v */
            final /* synthetic */ b f12071v;

            /* JADX INFO: renamed from: Y.k$b$b$a */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static final class a implements InterfaceC2923s {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ InterfaceC8012a f12072a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ C6242x f12073b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ C6214B f12074c;

                /* JADX INFO: renamed from: d */
                final /* synthetic */ C2915k f12075d;

                /* JADX INFO: renamed from: Y.k$b$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
                static final class C8077a extends AbstractC6553d {

                    /* JADX INFO: renamed from: n */
                    Object f12076n;

                    /* JADX INFO: renamed from: o */
                    Object f12077o;

                    /* JADX INFO: renamed from: p */
                    Object f12078p;

                    /* JADX INFO: renamed from: q */
                    Object f12079q;

                    /* JADX INFO: renamed from: r */
                    Object f12080r;

                    /* JADX INFO: renamed from: s */
                    /* synthetic */ Object f12081s;

                    /* JADX INFO: renamed from: u */
                    int f12083u;

                    C8077a(InterfaceC2717e interfaceC2717e) {
                        super(interfaceC2717e);
                    }

                    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                    public final Object invokeSuspend(Object obj) {
                        this.f12081s = obj;
                        this.f12083u |= Integer.MIN_VALUE;
                        return a.this.mo13557a(null, this);
                    }
                }

                a(InterfaceC8012a interfaceC8012a, C6242x c6242x, C6214B c6214b, C2915k c2915k) {
                    this.f12072a = interfaceC8012a;
                    this.f12073b = c6242x;
                    this.f12074c = c6214b;
                    this.f12075d = c2915k;
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p216Y.InterfaceC2923s
                /* JADX INFO: renamed from: a */
                public Object mo13557a(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) throws Throwable {
                    C8077a c8077a;
                    InterfaceC8012a interfaceC8012a;
                    C2915k c2915k;
                    C6242x c6242x;
                    C6214B c6214b;
                    InterfaceC8012a interfaceC8012a2;
                    InterfaceC8012a interfaceC8012a3;
                    C2915k c2915k2;
                    Object obj;
                    C6214B c6214b2;
                    if (interfaceC2717e instanceof C8077a) {
                        c8077a = (C8077a) interfaceC2717e;
                        int i8 = c8077a.f12083u;
                        if ((i8 & Integer.MIN_VALUE) != 0) {
                            c8077a.f12083u = i8 - Integer.MIN_VALUE;
                        } else {
                            c8077a = new C8077a(interfaceC2717e);
                        }
                    } else {
                        c8077a = new C8077a(interfaceC2717e);
                    }
                    Object obj2 = c8077a.f12081s;
                    Object objE = AbstractC2870b.m13422e();
                    int i9 = c8077a.f12083u;
                    try {
                        if (i9 == 0) {
                            AbstractC2284p.m10703b(obj2);
                            interfaceC8012a = this.f12072a;
                            C6242x c6242x2 = this.f12073b;
                            C6214B c6214b3 = this.f12074c;
                            c2915k = this.f12075d;
                            c8077a.f12076n = interfaceC6127p;
                            c8077a.f12077o = interfaceC8012a;
                            c8077a.f12078p = c6242x2;
                            c8077a.f12079q = c6214b3;
                            c8077a.f12080r = c2915k;
                            c8077a.f12083u = 1;
                            if (interfaceC8012a.mo11336n(null, c8077a) != objE) {
                                c6242x = c6242x2;
                                c6214b = c6214b3;
                            }
                            return objE;
                        }
                        if (i9 != 1) {
                            if (i9 != 2) {
                                if (i9 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = c8077a.f12078p;
                                c6214b2 = (C6214B) c8077a.f12077o;
                                interfaceC8012a2 = (InterfaceC8012a) c8077a.f12076n;
                                try {
                                    AbstractC2284p.m10703b(obj2);
                                    c6214b2.f27849n = obj;
                                    c6214b = c6214b2;
                                    Object obj3 = c6214b.f27849n;
                                    interfaceC8012a2.mo11335m(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    interfaceC8012a2.mo11335m(null);
                                    throw th;
                                }
                            }
                            c2915k2 = (C2915k) c8077a.f12078p;
                            c6214b = (C6214B) c8077a.f12077o;
                            interfaceC8012a3 = (InterfaceC8012a) c8077a.f12076n;
                            try {
                                AbstractC2284p.m10703b(obj2);
                                if (!AbstractC6232n.m30999a(obj2, c6214b.f27849n)) {
                                    c8077a.f12076n = interfaceC8012a3;
                                    c8077a.f12077o = c6214b;
                                    c8077a.f12078p = obj2;
                                    c8077a.f12083u = 3;
                                    if (c2915k2.m13552B(obj2, false, c8077a) != objE) {
                                        obj = obj2;
                                        c6214b2 = c6214b;
                                        interfaceC8012a2 = interfaceC8012a3;
                                        c6214b2.f27849n = obj;
                                        c6214b = c6214b2;
                                    }
                                    return objE;
                                }
                                interfaceC8012a2 = interfaceC8012a3;
                                Object obj4 = c6214b.f27849n;
                                interfaceC8012a2.mo11335m(null);
                                return obj4;
                            } catch (Throwable th2) {
                                th = th2;
                                interfaceC8012a2 = interfaceC8012a3;
                                interfaceC8012a2.mo11335m(null);
                                throw th;
                            }
                        }
                        C2915k c2915k3 = (C2915k) c8077a.f12080r;
                        c6214b = (C6214B) c8077a.f12079q;
                        c6242x = (C6242x) c8077a.f12078p;
                        InterfaceC8012a interfaceC8012a4 = (InterfaceC8012a) c8077a.f12077o;
                        InterfaceC6127p interfaceC6127p2 = (InterfaceC6127p) c8077a.f12076n;
                        AbstractC2284p.m10703b(obj2);
                        c2915k = c2915k3;
                        interfaceC6127p = interfaceC6127p2;
                        interfaceC8012a = interfaceC8012a4;
                        if (c6242x.f27880n) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        Object obj5 = c6214b.f27849n;
                        c8077a.f12076n = interfaceC8012a;
                        c8077a.f12077o = c6214b;
                        c8077a.f12078p = c2915k;
                        c8077a.f12079q = null;
                        c8077a.f12080r = null;
                        c8077a.f12083u = 2;
                        Object objInvoke = interfaceC6127p.invoke(obj5, c8077a);
                        if (objInvoke != objE) {
                            interfaceC8012a3 = interfaceC8012a;
                            obj2 = objInvoke;
                            c2915k2 = c2915k;
                            if (!AbstractC6232n.m30999a(obj2, c6214b.f27849n)) {
                                c8077a.f12076n = interfaceC8012a3;
                                c8077a.f12077o = c6214b;
                                c8077a.f12078p = obj2;
                                c8077a.f12083u = 3;
                                if (c2915k2.m13552B(obj2, false, c8077a) != objE) {
                                    obj = obj2;
                                    c6214b2 = c6214b;
                                    interfaceC8012a2 = interfaceC8012a3;
                                    c6214b2.f27849n = obj;
                                    c6214b = c6214b2;
                                }
                            } else {
                                interfaceC8012a2 = interfaceC8012a3;
                            }
                            Object obj6 = c6214b.f27849n;
                            interfaceC8012a2.mo11335m(null);
                            return obj6;
                        }
                        return objE;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC8012a2 = interfaceC8012a;
                        interfaceC8012a2.mo11335m(null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8076b(C2915k c2915k, b bVar, InterfaceC2717e interfaceC2717e) {
                super(1, interfaceC2717e);
                this.f12070u = c2915k;
                this.f12071v = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
                return new C8076b(this.f12070u, this.f12071v, interfaceC2717e);
            }

            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object mo103a(InterfaceC2717e interfaceC2717e) {
                return ((C8076b) create(interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
            /* JADX WARN: Code duplicated, block: B:39:0x010d  */
            /* JADX WARN: Code duplicated, block: B:48:0x010c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00a9->B:50:?, LOOP_END, SYNTHETIC] */
            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) throws C2908d {
                InterfaceC8012a interfaceC8012aM37586b;
                C6242x c6242x;
                C6214B c6214b;
                C6214B c6214b2;
                C6242x c6242x2;
                InterfaceC8012a interfaceC8012a;
                Iterator it;
                InterfaceC8012a interfaceC8012a2;
                C6242x c6242x3;
                C6214B c6214b3;
                a aVar;
                C6214B c6214b4;
                InterfaceC6127p interfaceC6127p;
                Object obj2;
                int iHashCode;
                int i8;
                Object objE = AbstractC2870b.m13422e();
                int i9 = this.f12069t;
                if (i9 == 0) {
                    AbstractC2284p.m10703b(obj);
                    interfaceC8012aM37586b = AbstractC8018g.m37586b(false, 1, null);
                    c6242x = new C6242x();
                    c6214b = new C6214B();
                    C2915k c2915k = this.f12070u;
                    this.f12063n = interfaceC8012aM37586b;
                    this.f12064o = c6242x;
                    this.f12065p = c6214b;
                    this.f12066q = c6214b;
                    this.f12069t = 1;
                    obj = c2915k.m13550y(true, this);
                    if (obj != objE) {
                        c6214b2 = c6214b;
                    }
                    return objE;
                }
                if (i9 == 1) {
                    c6214b = (C6214B) this.f12066q;
                    c6214b2 = (C6214B) this.f12065p;
                    c6242x = (C6242x) this.f12064o;
                    interfaceC8012aM37586b = (InterfaceC8012a) this.f12063n;
                    AbstractC2284p.m10703b(obj);
                } else {
                    if (i9 == 2) {
                        it = (Iterator) this.f12067r;
                        aVar = (a) this.f12066q;
                        c6214b3 = (C6214B) this.f12065p;
                        c6242x3 = (C6242x) this.f12064o;
                        interfaceC8012a2 = (InterfaceC8012a) this.f12063n;
                        AbstractC2284p.m10703b(obj);
                        while (it.hasNext()) {
                            interfaceC6127p = (InterfaceC6127p) it.next();
                            this.f12063n = interfaceC8012a2;
                            this.f12064o = c6242x3;
                            this.f12065p = c6214b3;
                            this.f12066q = aVar;
                            this.f12067r = it;
                            this.f12069t = 2;
                            if (interfaceC6127p.invoke(aVar, this) == objE) {
                                return objE;
                            }
                        }
                        c6214b2 = c6214b3;
                        c6242x2 = c6242x3;
                        interfaceC8012a = interfaceC8012a2;
                        this.f12071v.f12057c = null;
                        this.f12063n = c6242x2;
                        this.f12064o = c6214b2;
                        this.f12065p = interfaceC8012a;
                        this.f12066q = null;
                        this.f12067r = null;
                        this.f12069t = 3;
                        if (interfaceC8012a.mo11336n(null, this) != objE) {
                            c6214b4 = c6214b2;
                            c6242x2.f27880n = true;
                            C2267A c2267a = C2267A.f9604a;
                            interfaceC8012a.mo11335m(null);
                            obj2 = c6214b4.f27849n;
                            if (obj2 != null) {
                            }
                            InterfaceC2924t interfaceC2924tM13544r = this.f12070u.m13544r();
                            this.f12063n = obj2;
                            this.f12064o = null;
                            this.f12065p = null;
                            this.f12068s = iHashCode;
                            this.f12069t = 4;
                            obj = interfaceC2924tM13544r.mo13492a(this);
                            if (obj != objE) {
                                i8 = iHashCode;
                            }
                        }
                        return objE;
                    }
                    if (i9 == 3) {
                        interfaceC8012a = (InterfaceC8012a) this.f12065p;
                        c6214b4 = (C6214B) this.f12064o;
                        c6242x2 = (C6242x) this.f12063n;
                        AbstractC2284p.m10703b(obj);
                        try {
                            c6242x2.f27880n = true;
                            C2267A c2267a2 = C2267A.f9604a;
                            interfaceC8012a.mo11335m(null);
                            obj2 = c6214b4.f27849n;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            InterfaceC2924t interfaceC2924tM13544r2 = this.f12070u.m13544r();
                            this.f12063n = obj2;
                            this.f12064o = null;
                            this.f12065p = null;
                            this.f12068s = iHashCode;
                            this.f12069t = 4;
                            obj = interfaceC2924tM13544r2.mo13492a(this);
                            if (obj != objE) {
                                i8 = iHashCode;
                            }
                            return objE;
                        } catch (Throwable th) {
                            interfaceC8012a.mo11335m(null);
                            throw th;
                        }
                    }
                    if (i9 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = this.f12068s;
                    obj2 = this.f12063n;
                    AbstractC2284p.m10703b(obj);
                }
                return new C2910f(obj2, i8, ((Number) obj).intValue());
                c6214b.f27849n = ((C2910f) obj).m13514c();
                a aVar2 = new a(interfaceC8012aM37586b, c6242x, c6214b2, this.f12070u);
                List list = this.f12071v.f12057c;
                if (list != null) {
                    it = list.iterator();
                    interfaceC8012a2 = interfaceC8012aM37586b;
                    c6242x3 = c6242x;
                    c6214b3 = c6214b2;
                    aVar = aVar2;
                    while (it.hasNext()) {
                        interfaceC6127p = (InterfaceC6127p) it.next();
                        this.f12063n = interfaceC8012a2;
                        this.f12064o = c6242x3;
                        this.f12065p = c6214b3;
                        this.f12066q = aVar;
                        this.f12067r = it;
                        this.f12069t = 2;
                        if (interfaceC6127p.invoke(aVar, this) == objE) {
                            return objE;
                        }
                    }
                    c6214b2 = c6214b3;
                    c6242x2 = c6242x3;
                    interfaceC8012a = interfaceC8012a2;
                } else {
                    c6242x2 = c6242x;
                    interfaceC8012a = interfaceC8012aM37586b;
                }
                this.f12071v.f12057c = null;
                this.f12063n = c6242x2;
                this.f12064o = c6214b2;
                this.f12065p = interfaceC8012a;
                this.f12066q = null;
                this.f12067r = null;
                this.f12069t = 3;
                if (interfaceC8012a.mo11336n(null, this) != objE) {
                    c6214b4 = c6214b2;
                    c6242x2.f27880n = true;
                    C2267A c2267a3 = C2267A.f9604a;
                    interfaceC8012a.mo11335m(null);
                    obj2 = c6214b4.f27849n;
                    if (obj2 != null) {
                    }
                    InterfaceC2924t interfaceC2924tM13544r3 = this.f12070u.m13544r();
                    this.f12063n = obj2;
                    this.f12064o = null;
                    this.f12065p = null;
                    this.f12068s = iHashCode;
                    this.f12069t = 4;
                    obj = interfaceC2924tM13544r3.mo13492a(this);
                    if (obj != objE) {
                        i8 = iHashCode;
                        return new C2910f(obj2, i8, ((Number) obj).intValue());
                    }
                }
                return objE;
            }
        }

        public b(C2915k c2915k, List list) {
            AbstractC6232n.m31003e(list, "initTasksList");
            this.f12058d = c2915k;
            this.f12057c = AbstractC2370p.m11089k0(list);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x007c  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p216Y.AbstractC2892D
        /* JADX INFO: renamed from: b */
        protected Object mo13477b(InterfaceC2717e interfaceC2717e) throws C2908d {
            a aVar;
            b bVar;
            C2910f c2910f;
            if (interfaceC2717e instanceof a) {
                aVar = (a) interfaceC2717e;
                int i8 = aVar.f12062q;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    aVar.f12062q = i8 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC2717e);
                }
            } else {
                aVar = new a(interfaceC2717e);
            }
            Object objM13550y = aVar.f12060o;
            Object objE = AbstractC2870b.m13422e();
            int i9 = aVar.f12062q;
            if (i9 == 0) {
                AbstractC2284p.m10703b(objM13550y);
                List list = this.f12057c;
                if (list != null) {
                    AbstractC6232n.m31000b(list);
                    if (list.isEmpty()) {
                        C2915k c2915k = this.f12058d;
                        aVar.f12059n = this;
                        aVar.f12062q = 1;
                        objM13550y = c2915k.m13550y(false, aVar);
                        if (objM13550y != objE) {
                            bVar = this;
                            c2910f = (C2910f) objM13550y;
                        }
                    } else {
                        InterfaceC2924t interfaceC2924tM13544r = this.f12058d.m13544r();
                        C8076b c8076b = new C8076b(this.f12058d, this, null);
                        aVar.f12059n = this;
                        aVar.f12062q = 2;
                        objM13550y = interfaceC2924tM13544r.mo13493b(c8076b, aVar);
                        if (objM13550y != objE) {
                            bVar = this;
                            c2910f = (C2910f) objM13550y;
                        }
                    }
                } else {
                    C2915k c2915k2 = this.f12058d;
                    aVar.f12059n = this;
                    aVar.f12062q = 1;
                    objM13550y = c2915k2.m13550y(false, aVar);
                    if (objM13550y != objE) {
                        bVar = this;
                        c2910f = (C2910f) objM13550y;
                    }
                }
                return objE;
            }
            if (i9 == 1) {
                bVar = (b) aVar.f12059n;
                AbstractC2284p.m10703b(objM13550y);
                c2910f = (C2910f) objM13550y;
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (b) aVar.f12059n;
                AbstractC2284p.m10703b(objM13550y);
                c2910f = (C2910f) objM13550y;
            }
            bVar.f12058d.f12052h.m13578c(c2910f);
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: Y.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6233o implements InterfaceC6112a {
        c() {
            super(0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2924t mo1354c() {
            return C2915k.this.m13553s().mo13502d();
        }
    }

    /* JADX INFO: renamed from: Y.k$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f12085n;

        /* JADX INFO: renamed from: o */
        int f12086o;

        /* JADX INFO: renamed from: p */
        private /* synthetic */ Object f12087p;

        /* JADX INFO: renamed from: Y.k$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f12089n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ C2915k f12090o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2915k c2915k, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f12090o = c2915k;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return new a(this.f12090o, interfaceC2717e);
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
                return ((a) create(interfaceC7385f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f12089n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    C2915k c2915k = this.f12090o;
                    this.f12089n = 1;
                    if (c2915k.m13546u(this) == objE) {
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

        /* JADX INFO: renamed from: Y.k$d$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class b extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f12091n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f12092o;

            b(InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                b bVar = new b(interfaceC2717e);
                bVar.f12092o = obj;
                return bVar;
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractC2897I abstractC2897I, InterfaceC2717e interfaceC2717e) {
                return ((b) create(abstractC2897I, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                AbstractC2870b.m13422e();
                if (this.f12091n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return AbstractC6551b.m32017a(!(((AbstractC2897I) this.f12092o) instanceof C2922r));
            }
        }

        /* JADX INFO: renamed from: Y.k$d$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class c extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f12093n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f12094o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ AbstractC2897I f12095p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(AbstractC2897I abstractC2897I, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f12095p = abstractC2897I;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                c cVar = new c(this.f12095p, interfaceC2717e);
                cVar.f12094o = obj;
                return cVar;
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractC2897I abstractC2897I, InterfaceC2717e interfaceC2717e) {
                return ((c) create(abstractC2897I, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                AbstractC2870b.m13422e();
                if (this.f12093n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                AbstractC2897I abstractC2897I = (AbstractC2897I) this.f12094o;
                return AbstractC6551b.m32017a((abstractC2897I instanceof C2910f) && abstractC2897I.m13498a() <= this.f12095p.m13498a());
            }
        }

        /* JADX INFO: renamed from: Y.k$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8078d extends AbstractC6562m implements InterfaceC6128q {

            /* JADX INFO: renamed from: n */
            int f12096n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ C2915k f12097o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8078d(C2915k c2915k, InterfaceC2717e interfaceC2717e) {
                super(3, interfaceC2717e);
                this.f12097o = c2915k;
            }

            @Override // p295f7.InterfaceC6128q
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object mo2553e(InterfaceC7385f interfaceC7385f, Throwable th, InterfaceC2717e interfaceC2717e) {
                return new C8078d(this.f12097o, interfaceC2717e).invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f12096n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    C2915k c2915k = this.f12097o;
                    this.f12096n = 1;
                    if (c2915k.m13542p(this) == objE) {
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

        /* JADX INFO: renamed from: Y.k$d$e */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class e implements InterfaceC7384e {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ InterfaceC7384e f12098n;

            /* JADX INFO: renamed from: Y.k$d$e$a */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static final class a implements InterfaceC7385f {

                /* JADX INFO: renamed from: n */
                final /* synthetic */ InterfaceC7385f f12099n;

                /* JADX INFO: renamed from: Y.k$d$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
                public static final class C8079a extends AbstractC6553d {

                    /* JADX INFO: renamed from: n */
                    /* synthetic */ Object f12100n;

                    /* JADX INFO: renamed from: o */
                    int f12101o;

                    public C8079a(InterfaceC2717e interfaceC2717e) {
                        super(interfaceC2717e);
                    }

                    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                    public final Object invokeSuspend(Object obj) {
                        this.f12100n = obj;
                        this.f12101o |= Integer.MIN_VALUE;
                        return a.this.mo2556b(null, this);
                    }
                }

                public a(InterfaceC7385f interfaceC7385f) {
                    this.f12099n = interfaceC7385f;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p425t7.InterfaceC7385f
                /* JADX INFO: renamed from: b */
                public final Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) throws Throwable {
                    C8079a c8079a;
                    if (interfaceC2717e instanceof C8079a) {
                        c8079a = (C8079a) interfaceC2717e;
                        int i8 = c8079a.f12101o;
                        if ((i8 & Integer.MIN_VALUE) != 0) {
                            c8079a.f12101o = i8 - Integer.MIN_VALUE;
                        } else {
                            c8079a = new C8079a(interfaceC2717e);
                        }
                    } else {
                        c8079a = new C8079a(interfaceC2717e);
                    }
                    Object obj2 = c8079a.f12100n;
                    Object objE = AbstractC2870b.m13422e();
                    int i9 = c8079a.f12101o;
                    if (i9 == 0) {
                        AbstractC2284p.m10703b(obj2);
                        InterfaceC7385f interfaceC7385f = this.f12099n;
                        AbstractC2897I abstractC2897I = (AbstractC2897I) obj;
                        if (abstractC2897I instanceof C2890B) {
                            throw ((C2890B) abstractC2897I).m13474b();
                        }
                        if (!(abstractC2897I instanceof C2910f)) {
                            if (abstractC2897I instanceof C2922r ? true : abstractC2897I instanceof C2901M) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new C2280l();
                        }
                        Object objM13514c = ((C2910f) abstractC2897I).m13514c();
                        c8079a.f12101o = 1;
                        if (interfaceC7385f.mo2556b(objM13514c, c8079a) == objE) {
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

            public e(InterfaceC7384e interfaceC7384e) {
                this.f12098n = interfaceC7384e;
            }

            @Override // p425t7.InterfaceC7384e
            /* JADX INFO: renamed from: a */
            public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
                Object objMo11351a = this.f12098n.mo11351a(new a(interfaceC7385f), interfaceC2717e);
                return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
            }
        }

        d(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            d dVar = C2915k.this.new d(interfaceC2717e);
            dVar.f12087p = obj;
            return dVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            return ((d) create(interfaceC7385f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (p425t7.AbstractC7386g.m34743l(r1, r9, r8) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p216Y.C2915k.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: Y.k$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12103n;

        /* JADX INFO: renamed from: o */
        Object f12104o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f12105p;

        /* JADX INFO: renamed from: r */
        int f12107r;

        e(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12105p = obj;
            this.f12107r |= Integer.MIN_VALUE;
            return C2915k.this.m13542p(this);
        }
    }

    /* JADX INFO: renamed from: Y.k$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class f extends AbstractC6562m implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        int f12108n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6123l f12109o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
            super(1, interfaceC2717e);
            this.f12109o = interfaceC6123l;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
            return new f(this.f12109o, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object mo103a(InterfaceC2717e interfaceC2717e) {
            return ((f) create(interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f12108n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC6123l interfaceC6123l = this.f12109o;
            this.f12108n = 1;
            Object objMo103a = interfaceC6123l.mo103a(this);
            return objMo103a == objE ? objE : objMo103a;
        }
    }

    /* JADX INFO: renamed from: Y.k$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class g extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12110n;

        /* JADX INFO: renamed from: o */
        Object f12111o;

        /* JADX INFO: renamed from: p */
        Object f12112p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f12113q;

        /* JADX INFO: renamed from: s */
        int f12115s;

        g(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12113q = obj;
            this.f12115s |= Integer.MIN_VALUE;
            return C2915k.this.m13545t(null, this);
        }
    }

    /* JADX INFO: renamed from: Y.k$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class h extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12116n;

        /* JADX INFO: renamed from: o */
        Object f12117o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f12118p;

        /* JADX INFO: renamed from: r */
        int f12120r;

        h(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12118p = obj;
            this.f12120r |= Integer.MIN_VALUE;
            return C2915k.this.m13546u(this);
        }
    }

    /* JADX INFO: renamed from: Y.k$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class i extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f12121n;

        /* JADX INFO: renamed from: Y.k$i$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a implements InterfaceC7385f {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ C2915k f12123n;

            a(C2915k c2915k) {
                this.f12123n = c2915k;
            }

            @Override // p425t7.InterfaceC7385f
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object mo2556b(C2267A c2267a, InterfaceC2717e interfaceC2717e) {
                if (this.f12123n.f12052h.m13576a() instanceof C2922r) {
                    return C2267A.f9604a;
                }
                Object objM13548w = this.f12123n.m13548w(true, interfaceC2717e);
                return objM13548w == AbstractC2870b.m13422e() ? objM13548w : C2267A.f9604a;
            }
        }

        i(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C2915k.this.new i(interfaceC2717e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.mo11351a(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = p214X6.AbstractC2870b.m13422e()
                int r1 = r4.f12121n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p160R6.AbstractC2284p.m10703b(r5)
                goto L4e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                p160R6.AbstractC2284p.m10703b(r5)
                goto L30
            L1e:
                p160R6.AbstractC2284p.m10703b(r5)
                Y.k r5 = p216Y.C2915k.this
                Y.k$b r5 = p216Y.C2915k.m13531e(r5)
                r4.f12121n = r3
                java.lang.Object r5 = r5.m13476a(r4)
                if (r5 != r0) goto L30
                goto L4d
            L30:
                Y.k r5 = p216Y.C2915k.this
                Y.t r5 = p216Y.C2915k.m13529c(r5)
                t7.e r5 = r5.mo13496e()
                t7.e r5 = p425t7.AbstractC7386g.m34739h(r5)
                Y.k$i$a r1 = new Y.k$i$a
                Y.k r3 = p216Y.C2915k.this
                r1.<init>(r3)
                r4.f12121n = r2
                java.lang.Object r5 = r5.mo11351a(r1, r4)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                R6.A r5 = p160R6.C2267A.f9604a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p216Y.C2915k.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((i) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: Y.k$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class j extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12124n;

        /* JADX INFO: renamed from: o */
        int f12125o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f12126p;

        /* JADX INFO: renamed from: r */
        int f12128r;

        j(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12126p = obj;
            this.f12128r |= Integer.MIN_VALUE;
            return C2915k.this.m13547v(this);
        }
    }

    /* JADX INFO: renamed from: Y.k$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class k extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12129n;

        /* JADX INFO: renamed from: o */
        Object f12130o;

        /* JADX INFO: renamed from: p */
        boolean f12131p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f12132q;

        /* JADX INFO: renamed from: s */
        int f12134s;

        k(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12132q = obj;
            this.f12134s |= Integer.MIN_VALUE;
            return C2915k.this.m13548w(false, this);
        }
    }

    /* JADX INFO: renamed from: Y.k$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class l extends AbstractC6562m implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        Object f12135n;

        /* JADX INFO: renamed from: o */
        int f12136o;

        l(InterfaceC2717e interfaceC2717e) {
            super(1, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
            return C2915k.this.new l(interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object mo103a(InterfaceC2717e interfaceC2717e) {
            return ((l) create(interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            AbstractC2897I c2890b;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f12136o;
            try {
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    C2915k c2915k = C2915k.this;
                    this.f12136o = 1;
                    obj = c2915k.m13550y(true, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f12135n;
                        AbstractC2284p.m10703b(obj);
                        c2890b = new C2890B(th, ((Number) obj).intValue());
                        return AbstractC2287s.m10704a(c2890b, AbstractC6551b.m32017a(true));
                    }
                    AbstractC2284p.m10703b(obj);
                }
                c2890b = (AbstractC2897I) obj;
            } catch (Throwable th2) {
                InterfaceC2924t interfaceC2924tM13544r = C2915k.this.m13544r();
                this.f12135n = th2;
                this.f12136o = 2;
                Object objMo13492a = interfaceC2924tM13544r.mo13492a(this);
                if (objMo13492a != objE) {
                    th = th2;
                    obj = objMo13492a;
                }
                return objE;
            }
            return AbstractC2287s.m10704a(c2890b, AbstractC6551b.m32017a(true));
        }
    }

    /* JADX INFO: renamed from: Y.k$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class m extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f12138n;

        /* JADX INFO: renamed from: o */
        int f12139o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ boolean f12140p;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ int f12142r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(int i8, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f12142r = i8;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            m mVar = C2915k.this.new m(this.f12142r, interfaceC2717e);
            mVar.f12140p = ((Boolean) obj).booleanValue();
            return mVar;
        }

        /* JADX INFO: renamed from: g */
        public final Object m13567g(boolean z8, InterfaceC2717e interfaceC2717e) {
            return ((m) create(Boolean.valueOf(z8), interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // p295f7.InterfaceC6127p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m13567g(((Boolean) obj).booleanValue(), (InterfaceC2717e) obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r4v0 */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            int iIntValue;
            ?? r8;
            ?? r9;
            AbstractC2897I abstractC2897I;
            ?? r10;
            Object objE = AbstractC2870b.m13422e();
            ?? r11 = this.f12139o;
            try {
                if (r11 == 0) {
                    AbstractC2284p.m10703b(obj);
                    boolean z8 = this.f12140p;
                    C2915k c2915k = C2915k.this;
                    this.f12140p = z8;
                    this.f12139o = 1;
                    obj = c2915k.m13550y(z8, this);
                    r11 = z8;
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (r11 != 1) {
                        if (r11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z9 = this.f12140p;
                        th = (Throwable) this.f12138n;
                        AbstractC2284p.m10703b(obj);
                        r9 = z9;
                        iIntValue = ((Number) obj).intValue();
                        r8 = r9;
                        C2890B c2890b = new C2890B(th, iIntValue);
                        r10 = r8;
                        abstractC2897I = c2890b;
                        return AbstractC2287s.m10704a(abstractC2897I, AbstractC6551b.m32017a(r10));
                    }
                    boolean z10 = this.f12140p;
                    AbstractC2284p.m10703b(obj);
                    r11 = z10;
                }
                abstractC2897I = (AbstractC2897I) obj;
                r10 = r11;
            } catch (Throwable th2) {
                if (r11 != 0) {
                    InterfaceC2924t interfaceC2924tM13544r = C2915k.this.m13544r();
                    this.f12138n = th2;
                    this.f12140p = r11;
                    this.f12139o = 2;
                    Object objMo13492a = interfaceC2924tM13544r.mo13492a(this);
                    if (objMo13492a != objE) {
                        r9 = r11;
                        th = th2;
                        obj = objMo13492a;
                    }
                    return objE;
                }
                ?? r12 = r11;
                th = th2;
                iIntValue = this.f12142r;
                r8 = r12 == true ? 1 : 0;
            }
            return AbstractC2287s.m10704a(abstractC2897I, AbstractC6551b.m32017a(r10));
        }
    }

    /* JADX INFO: renamed from: Y.k$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class n extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12143n;

        /* JADX INFO: renamed from: o */
        Object f12144o;

        /* JADX INFO: renamed from: p */
        Object f12145p;

        /* JADX INFO: renamed from: q */
        Object f12146q;

        /* JADX INFO: renamed from: r */
        boolean f12147r;

        /* JADX INFO: renamed from: s */
        int f12148s;

        /* JADX INFO: renamed from: t */
        /* synthetic */ Object f12149t;

        /* JADX INFO: renamed from: v */
        int f12151v;

        n(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12149t = obj;
            this.f12151v |= Integer.MIN_VALUE;
            return C2915k.this.m13550y(false, this);
        }
    }

    /* JADX INFO: renamed from: Y.k$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class o extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f12152n;

        /* JADX INFO: renamed from: o */
        int f12153o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ boolean f12154p;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ int f12156r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(int i8, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f12156r = i8;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            o oVar = C2915k.this.new o(this.f12156r, interfaceC2717e);
            oVar.f12154p = ((Boolean) obj).booleanValue();
            return oVar;
        }

        /* JADX INFO: renamed from: g */
        public final Object m13568g(boolean z8, InterfaceC2717e interfaceC2717e) {
            return ((o) create(Boolean.valueOf(z8), interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // p295f7.InterfaceC6127p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m13568g(((Boolean) obj).booleanValue(), (InterfaceC2717e) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x005e  */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            boolean z8;
            Object obj2;
            int iIntValue;
            int iHashCode;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f12153o;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                z8 = this.f12154p;
                C2915k c2915k = C2915k.this;
                this.f12154p = z8;
                this.f12153o = 1;
                obj = c2915k.m13549x(this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i8 == 1) {
                z8 = this.f12154p;
                AbstractC2284p.m10703b(obj);
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f12152n;
                AbstractC2284p.m10703b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C2910f(obj2, iHashCode, iIntValue);
            if (z8) {
                InterfaceC2924t interfaceC2924tM13544r = C2915k.this.m13544r();
                this.f12152n = obj;
                this.f12153o = 2;
                Object objMo13492a = interfaceC2924tM13544r.mo13492a(this);
                if (objMo13492a != objE) {
                    obj2 = obj;
                    obj = objMo13492a;
                    iIntValue = ((Number) obj).intValue();
                }
                return objE;
            }
            obj2 = obj;
            iIntValue = this.f12156r;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C2910f(obj2, iHashCode, iIntValue);
        }
    }

    /* JADX INFO: renamed from: Y.k$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class p extends AbstractC6562m implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        Object f12157n;

        /* JADX INFO: renamed from: o */
        int f12158o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C6214B f12159p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ C2915k f12160q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ C6244z f12161r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(C6214B c6214b, C2915k c2915k, C6244z c6244z, InterfaceC2717e interfaceC2717e) {
            super(1, interfaceC2717e);
            this.f12159p = c6214b;
            this.f12160q = c2915k;
            this.f12161r = c6244z;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
            return new p(this.f12159p, this.f12160q, this.f12161r, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object mo103a(InterfaceC2717e interfaceC2717e) {
            return ((p) create(interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            C6244z c6244z;
            C6214B c6214b;
            C6244z c6244z2;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f12158o;
            try {
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    c6214b = this.f12159p;
                    C2915k c2915k = this.f12160q;
                    this.f12157n = c6214b;
                    this.f12158o = 1;
                    obj = c2915k.m13549x(this);
                    if (obj == objE) {
                    }
                    return objE;
                }
                if (i8 == 1) {
                    c6214b = (C6214B) this.f12157n;
                    AbstractC2284p.m10703b(obj);
                } else {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6244z = (C6244z) this.f12157n;
                        AbstractC2284p.m10703b(obj);
                        c6244z.f27882n = ((Number) obj).intValue();
                        return C2267A.f9604a;
                    }
                    c6244z2 = (C6244z) this.f12157n;
                    AbstractC2284p.m10703b(obj);
                }
                c6244z2.f27882n = ((Number) obj).intValue();
                return C2267A.f9604a;
                c6214b.f27849n = obj;
                c6244z2 = this.f12161r;
                InterfaceC2924t interfaceC2924tM13544r = this.f12160q.m13544r();
                this.f12157n = c6244z2;
                this.f12158o = 2;
                obj = interfaceC2924tM13544r.mo13492a(this);
                if (obj == objE) {
                    return objE;
                }
                c6244z2.f27882n = ((Number) obj).intValue();
            } catch (C2908d unused) {
                C6244z c6244z3 = this.f12161r;
                C2915k c2915k2 = this.f12160q;
                Object obj2 = this.f12159p.f27849n;
                this.f12157n = c6244z3;
                this.f12158o = 3;
                Object objM13552B = c2915k2.m13552B(obj2, true, this);
                if (objM13552B != objE) {
                    c6244z = c6244z3;
                    obj = objM13552B;
                }
                return objE;
            }
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: Y.k$q */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class q extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f12162n;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ boolean f12164p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(boolean z8, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f12164p = z8;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C2915k.this.new q(this.f12164p, interfaceC2717e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        
            if (r5 == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = p214X6.AbstractC2870b.m13422e()
                int r1 = r4.f12162n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p160R6.AbstractC2284p.m10703b(r5)
                goto L54
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                p160R6.AbstractC2284p.m10703b(r5)     // Catch: java.lang.Throwable -> L1e
                goto L47
            L1e:
                r5 = move-exception
                goto L57
            L20:
                p160R6.AbstractC2284p.m10703b(r5)
                Y.k r5 = p216Y.C2915k.this
                Y.l r5 = p216Y.C2915k.m13530d(r5)
                Y.I r5 = r5.m13576a()
                boolean r5 = r5 instanceof p216Y.C2922r
                if (r5 == 0) goto L3c
                Y.k r5 = p216Y.C2915k.this
                Y.l r5 = p216Y.C2915k.m13530d(r5)
                Y.I r5 = r5.m13576a()
                return r5
            L3c:
                Y.k r5 = p216Y.C2915k.this     // Catch: java.lang.Throwable -> L1e
                r4.f12162n = r3     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r5 = p216Y.C2915k.m13537k(r5, r4)     // Catch: java.lang.Throwable -> L1e
                if (r5 != r0) goto L47
                goto L53
            L47:
                Y.k r5 = p216Y.C2915k.this
                boolean r1 = r4.f12164p
                r4.f12162n = r2
                java.lang.Object r5 = p216Y.C2915k.m13538l(r5, r1, r4)
                if (r5 != r0) goto L54
            L53:
                return r0
            L54:
                Y.I r5 = (p216Y.AbstractC2897I) r5
                return r5
            L57:
                Y.B r0 = new Y.B
                r1 = -1
                r0.<init>(r5, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p216Y.C2915k.q.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((q) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: Y.k$r */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class r extends AbstractC6233o implements InterfaceC6112a {
        r() {
            super(0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2899K mo1354c() {
            return C2915k.this.f12045a.mo13499a();
        }
    }

    /* JADX INFO: renamed from: Y.k$s */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class s extends AbstractC6562m implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        Object f12166n;

        /* JADX INFO: renamed from: o */
        int f12167o;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC2721i f12169q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ InterfaceC6127p f12170r;

        /* JADX INFO: renamed from: Y.k$s$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f12171n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ InterfaceC6127p f12172o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ C2910f f12173p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(InterfaceC6127p interfaceC6127p, C2910f c2910f, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f12172o = interfaceC6127p;
                this.f12173p = c2910f;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return new a(this.f12172o, this.f12173p, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f12171n;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                    return obj;
                }
                AbstractC2284p.m10703b(obj);
                InterfaceC6127p interfaceC6127p = this.f12172o;
                Object objM13514c = this.f12173p.m13514c();
                this.f12171n = 1;
                Object objInvoke = interfaceC6127p.invoke(objM13514c, this);
                return objInvoke == objE ? objE : objInvoke;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(InterfaceC2721i interfaceC2721i, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
            super(1, interfaceC2717e);
            this.f12169q = interfaceC2721i;
            this.f12170r = interfaceC6127p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
            return C2915k.this.new s(this.f12169q, this.f12170r, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object mo103a(InterfaceC2717e interfaceC2717e) {
            return ((s) create(interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws C2908d {
            C2910f c2910f;
            C2915k c2915k;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f12167o;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                C2915k c2915k2 = C2915k.this;
                this.f12167o = 1;
                obj = c2915k2.m13550y(true, this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i8 == 1) {
                AbstractC2284p.m10703b(obj);
            } else {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.f12166n;
                    AbstractC2284p.m10703b(obj);
                    return obj2;
                }
                c2910f = (C2910f) this.f12166n;
                AbstractC2284p.m10703b(obj);
            }
            c2910f.m13513b();
            if (!AbstractC6232n.m30999a(c2910f.m13514c(), obj)) {
                c2915k = C2915k.this;
                this.f12166n = obj;
                this.f12167o = 3;
                if (c2915k.m13552B(obj, true, this) == objE) {
                    return objE;
                }
            }
            return obj;
            c2910f = (C2910f) obj;
            InterfaceC2721i interfaceC2721i = this.f12169q;
            a aVar = new a(this.f12170r, c2910f, null);
            this.f12166n = c2910f;
            this.f12167o = 2;
            obj = AbstractC7048i.m33289g(interfaceC2721i, aVar, this);
            if (obj != objE) {
                c2910f.m13513b();
                if (!AbstractC6232n.m30999a(c2910f.m13514c(), obj)) {
                    c2915k = C2915k.this;
                    this.f12166n = obj;
                    this.f12167o = 3;
                    if (c2915k.m13552B(obj, true, this) == objE) {
                    }
                }
                return obj;
            }
            return objE;
        }
    }

    /* JADX INFO: renamed from: Y.k$t */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class t extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f12174n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f12175o;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC6127p f12177q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f12177q = interfaceC6127p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            t tVar = C2915k.this.new t(this.f12177q, interfaceC2717e);
            tVar.f12175o = obj;
            return tVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f12174n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC7001O interfaceC7001O = (InterfaceC7001O) this.f12175o;
            InterfaceC7078x interfaceC7078xM33394b = AbstractC7082z.m33394b(null, 1, null);
            C2915k.this.f12056l.m13490e(new AbstractC2927w.a(this.f12177q, interfaceC7078xM33394b, C2915k.this.f12052h.m13576a(), interfaceC7001O.mo33193h()));
            this.f12174n = 1;
            Object objMo33221P0 = interfaceC7078xM33394b.mo33221P0(this);
            return objMo33221P0 == objE ? objE : objMo33221P0;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((t) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: Y.k$u */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class u extends AbstractC6233o implements InterfaceC6123l {
        u() {
            super(1);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m13572b((Throwable) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m13572b(Throwable th) {
            if (th != null) {
                C2915k.this.f12052h.m13578c(new C2922r(th));
            }
            if (C2915k.this.f12054j.mo10680a()) {
                C2915k.this.m13553s().close();
            }
        }
    }

    /* JADX INFO: renamed from: Y.k$v */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class v extends AbstractC6233o implements InterfaceC6127p {

        /* JADX INFO: renamed from: o */
        public static final v f12179o = new v();

        v() {
            super(2);
        }

        /* JADX INFO: renamed from: b */
        public final void m13573b(AbstractC2927w.a aVar, Throwable th) {
            AbstractC6232n.m31003e(aVar, "msg");
            InterfaceC7078x interfaceC7078xM13595a = aVar.m13595a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            interfaceC7078xM13595a.mo33391F0(th);
        }

        @Override // p295f7.InterfaceC6127p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m13573b((AbstractC2927w.a) obj, (Throwable) obj2);
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: Y.k$w */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class w extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f12180n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f12181o;

        w(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            w wVar = C2915k.this.new w(interfaceC2717e);
            wVar.f12181o = obj;
            return wVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC2927w.a aVar, InterfaceC2717e interfaceC2717e) {
            return ((w) create(aVar, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f12180n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                AbstractC2927w.a aVar = (AbstractC2927w.a) this.f12181o;
                C2915k c2915k = C2915k.this;
                this.f12180n = 1;
                if (c2915k.m13545t(aVar, this) == objE) {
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

    /* JADX INFO: renamed from: Y.k$x */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class x extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12183n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f12184o;

        /* JADX INFO: renamed from: q */
        int f12186q;

        x(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12184o = obj;
            this.f12186q |= Integer.MIN_VALUE;
            return C2915k.this.m13552B(null, false, this);
        }
    }

    /* JADX INFO: renamed from: Y.k$y */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class y extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f12187n;

        /* JADX INFO: renamed from: o */
        int f12188o;

        /* JADX INFO: renamed from: p */
        private /* synthetic */ Object f12189p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ C6244z f12190q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ C2915k f12191r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ Object f12192s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ boolean f12193t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(C6244z c6244z, C2915k c2915k, Object obj, boolean z8, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f12190q = c6244z;
            this.f12191r = c2915k;
            this.f12192s = obj;
            this.f12193t = z8;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            y yVar = new y(this.f12190q, this.f12191r, this.f12192s, this.f12193t, interfaceC2717e);
            yVar.f12189p = obj;
            return yVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2904P interfaceC2904P, InterfaceC2717e interfaceC2717e) {
            return ((y) create(interfaceC2904P, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.mo13506e(r7, r6) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = p214X6.AbstractC2870b.m13422e()
                int r1 = r6.f12188o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p160R6.AbstractC2284p.m10703b(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.f12187n
                g7.z r1 = (p305g7.C6244z) r1
                java.lang.Object r3 = r6.f12189p
                Y.P r3 = (p216Y.InterfaceC2904P) r3
                p160R6.AbstractC2284p.m10703b(r7)
                goto L45
            L26:
                p160R6.AbstractC2284p.m10703b(r7)
                java.lang.Object r7 = r6.f12189p
                Y.P r7 = (p216Y.InterfaceC2904P) r7
                g7.z r1 = r6.f12190q
                Y.k r4 = r6.f12191r
                Y.t r4 = p216Y.C2915k.m13529c(r4)
                r6.f12189p = r7
                r6.f12187n = r1
                r6.f12188o = r3
                java.lang.Object r3 = r4.mo13494c(r6)
                if (r3 != r0) goto L42
                goto L5c
            L42:
                r5 = r3
                r3 = r7
                r7 = r5
            L45:
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                r1.f27882n = r7
                java.lang.Object r7 = r6.f12192s
                r1 = 0
                r6.f12189p = r1
                r6.f12187n = r1
                r6.f12188o = r2
                java.lang.Object r7 = r3.mo13506e(r7, r6)
                if (r7 != r0) goto L5d
            L5c:
                return r0
            L5d:
                boolean r7 = r6.f12193t
                if (r7 == 0) goto L7d
                Y.k r7 = r6.f12191r
                Y.l r7 = p216Y.C2915k.m13530d(r7)
                Y.f r0 = new Y.f
                java.lang.Object r1 = r6.f12192s
                if (r1 == 0) goto L72
                int r2 = r1.hashCode()
                goto L73
            L72:
                r2 = 0
            L73:
                g7.z r3 = r6.f12190q
                int r3 = r3.f27882n
                r0.<init>(r1, r2, r3)
                r7.m13578c(r0)
            L7d:
                R6.A r7 = p160R6.C2267A.f9604a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: p216Y.C2915k.y.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C2915k(InterfaceC2898J interfaceC2898J, List list, InterfaceC2909e interfaceC2909e, InterfaceC7001O interfaceC7001O) {
        AbstractC6232n.m31003e(interfaceC2898J, "storage");
        AbstractC6232n.m31003e(list, "initTasksList");
        AbstractC6232n.m31003e(interfaceC2909e, "corruptionHandler");
        AbstractC6232n.m31003e(interfaceC7001O, "scope");
        this.f12045a = interfaceC2898J;
        this.f12046b = interfaceC2909e;
        this.f12047c = interfaceC7001O;
        this.f12048d = AbstractC7386g.m34747p(new d(null));
        this.f12049e = AbstractC8018g.m37586b(false, 1, null);
        this.f12052h = new C2916l();
        this.f12053i = new b(this, list);
        this.f12054j = AbstractC2276h.m10687b(new r());
        this.f12055k = AbstractC2276h.m10687b(new c());
        this.f12056l = new C2895G(interfaceC7001O, new u(), v.f12179o, new w(null));
    }

    /* JADX INFO: renamed from: A */
    private final Object m13527A(InterfaceC6127p interfaceC6127p, InterfaceC2721i interfaceC2721i, InterfaceC2717e interfaceC2717e) {
        return m13544r().mo13493b(new s(interfaceC2721i, interfaceC6127p, null), interfaceC2717e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public final Object m13542p(InterfaceC2717e interfaceC2717e) {
        e eVar;
        C2915k c2915k;
        InterfaceC8012a interfaceC8012a;
        if (interfaceC2717e instanceof e) {
            eVar = (e) interfaceC2717e;
            int i8 = eVar.f12107r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                eVar.f12107r = i8 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2717e);
            }
        } else {
            eVar = new e(interfaceC2717e);
        }
        Object obj = eVar.f12105p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = eVar.f12107r;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            InterfaceC8012a interfaceC8012a2 = this.f12049e;
            eVar.f12103n = this;
            eVar.f12104o = interfaceC8012a2;
            eVar.f12107r = 1;
            if (interfaceC8012a2.mo11336n(null, eVar) == objE) {
                return objE;
            }
            c2915k = this;
            interfaceC8012a = interfaceC8012a2;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC8012a = (InterfaceC8012a) eVar.f12104o;
            c2915k = (C2915k) eVar.f12103n;
            AbstractC2284p.m10703b(obj);
        }
        try {
            int i10 = c2915k.f12050f - 1;
            c2915k.f12050f = i10;
            if (i10 == 0) {
                InterfaceC6976B0 interfaceC6976B0 = c2915k.f12051g;
                if (interfaceC6976B0 != null) {
                    InterfaceC6976B0.a.m33052a(interfaceC6976B0, null, 1, null);
                }
                c2915k.f12051g = null;
            }
            C2267A c2267a = C2267A.f9604a;
            return C2267A.f9604a;
        } finally {
            interfaceC8012a.mo11335m(null);
        }
    }

    /* JADX INFO: renamed from: q */
    private final Object m13543q(boolean z8, InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
        return z8 ? interfaceC6123l.mo103a(interfaceC2717e) : m13544r().mo13493b(new f(interfaceC6123l, null), interfaceC2717e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final InterfaceC2924t m13544r() {
        return (InterfaceC2924t) this.f12055k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b4, code lost:
    
        if (r9 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [Y.w$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [Y.w$a] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [q7.x] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m13545t(p216Y.AbstractC2927w.a r9, p205W6.InterfaceC2717e r10) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p216Y.C2915k.m13545t(Y.w$a, W6.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public final Object m13546u(InterfaceC2717e interfaceC2717e) {
        h hVar;
        C2915k c2915k;
        InterfaceC8012a interfaceC8012a;
        if (interfaceC2717e instanceof h) {
            hVar = (h) interfaceC2717e;
            int i8 = hVar.f12120r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                hVar.f12120r = i8 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2717e);
            }
        } else {
            hVar = new h(interfaceC2717e);
        }
        Object obj = hVar.f12118p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = hVar.f12120r;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            InterfaceC8012a interfaceC8012a2 = this.f12049e;
            hVar.f12116n = this;
            hVar.f12117o = interfaceC8012a2;
            hVar.f12120r = 1;
            if (interfaceC8012a2.mo11336n(null, hVar) == objE) {
                return objE;
            }
            c2915k = this;
            interfaceC8012a = interfaceC8012a2;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC8012a = (InterfaceC8012a) hVar.f12117o;
            c2915k = (C2915k) hVar.f12116n;
            AbstractC2284p.m10703b(obj);
        }
        try {
            int i10 = c2915k.f12050f + 1;
            c2915k.f12050f = i10;
            if (i10 == 1) {
                c2915k.f12051g = AbstractC7052k.m33295d(c2915k.f12047c, null, null, c2915k.new i(null), 3, null);
            }
            C2267A c2267a = C2267A.f9604a;
            return C2267A.f9604a;
        } finally {
            interfaceC8012a.mo11335m(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r4.m13478c(r0) == r1) goto L27;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m13547v(p205W6.InterfaceC2717e r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p216Y.C2915k.j
            if (r0 == 0) goto L13
            r0 = r6
            Y.k$j r0 = (p216Y.C2915k.j) r0
            int r1 = r0.f12128r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12128r = r1
            goto L18
        L13:
            Y.k$j r0 = new Y.k$j
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f12126p
            java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
            int r2 = r0.f12128r
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            int r1 = r0.f12125o
            java.lang.Object r0 = r0.f12124n
            Y.k r0 = (p216Y.C2915k) r0
            p160R6.AbstractC2284p.m10703b(r6)     // Catch: java.lang.Throwable -> L32
            goto L6c
        L32:
            r6 = move-exception
            goto L73
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3c:
            java.lang.Object r2 = r0.f12124n
            Y.k r2 = (p216Y.C2915k) r2
            p160R6.AbstractC2284p.m10703b(r6)
            goto L57
        L44:
            p160R6.AbstractC2284p.m10703b(r6)
            Y.t r6 = r5.m13544r()
            r0.f12124n = r5
            r0.f12128r = r4
            java.lang.Object r6 = r6.mo13492a(r0)
            if (r6 != r1) goto L56
            goto L6b
        L56:
            r2 = r5
        L57:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            Y.k$b r4 = r2.f12053i     // Catch: java.lang.Throwable -> L6f
            r0.f12124n = r2     // Catch: java.lang.Throwable -> L6f
            r0.f12125o = r6     // Catch: java.lang.Throwable -> L6f
            r0.f12128r = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r6 = r4.m13478c(r0)     // Catch: java.lang.Throwable -> L6f
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            R6.A r6 = p160R6.C2267A.f9604a
            return r6
        L6f:
            r0 = move-exception
            r1 = r6
            r6 = r0
            r0 = r2
        L73:
            Y.l r0 = r0.f12052h
            Y.B r2 = new Y.B
            r2.<init>(r6, r1)
            r0.m13578c(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p216Y.C2915k.m13547v(W6.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m13548w(boolean r10, p205W6.InterfaceC2717e r11) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p216Y.C2915k.m13548w(boolean, W6.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final Object m13549x(InterfaceC2717e interfaceC2717e) {
        return AbstractC2900L.m13503a(m13553s(), interfaceC2717e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:85:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX INFO: renamed from: y */
    public final Object m13550y(boolean z8, InterfaceC2717e interfaceC2717e) throws C2908d {
        n nVar;
        C2915k c2915k;
        C6214B c6214b;
        Object objMo13512a;
        C2908d c2908d;
        C6214B c6214b2;
        C2915k c2915k2;
        C6244z c6244z;
        C2908d c2908d2;
        InterfaceC6123l pVar;
        C6244z c6244z2;
        C6214B c6214b3;
        C2915k c2915k3;
        C2915k c2915k4;
        int iHashCode;
        Object objMo13492a;
        boolean z9;
        int i8;
        Object obj;
        if (interfaceC2717e instanceof n) {
            nVar = (n) interfaceC2717e;
            int i9 = nVar.f12151v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                nVar.f12151v = i9 - Integer.MIN_VALUE;
            } else {
                nVar = new n(interfaceC2717e);
            }
        } else {
            nVar = new n(interfaceC2717e);
        }
        Object objMo13492a2 = nVar.f12149t;
        Object objE = AbstractC2870b.m13422e();
        ?? r8 = nVar.f12151v;
        try {
            switch (r8) {
                case 0:
                    AbstractC2284p.m10703b(objMo13492a2);
                    try {
                        if (z8) {
                            nVar.f12143n = this;
                            nVar.f12147r = z8;
                            nVar.f12151v = 1;
                            objMo13492a2 = m13549x(nVar);
                            if (objMo13492a2 != objE) {
                                c2915k4 = this;
                                if (objMo13492a2 != null) {
                                    try {
                                        iHashCode = objMo13492a2.hashCode();
                                    } catch (C2908d e9) {
                                        e = e9;
                                        c2915k = c2915k4;
                                        c6214b = new C6214B();
                                        InterfaceC2909e interfaceC2909e = c2915k.f12046b;
                                        nVar.f12143n = c2915k;
                                        nVar.f12144o = e;
                                        nVar.f12145p = c6214b;
                                        nVar.f12146q = c6214b;
                                        nVar.f12147r = z8;
                                        nVar.f12151v = 5;
                                        objMo13512a = interfaceC2909e.mo13512a(e, nVar);
                                        if (objMo13512a != objE) {
                                            c2908d = e;
                                            objMo13492a2 = objMo13512a;
                                            c6214b2 = c6214b;
                                            c2915k2 = c2915k;
                                            c6214b2.f27849n = objMo13492a2;
                                            c6244z = new C6244z();
                                            try {
                                                pVar = new p(c6214b, c2915k2, c6244z, null);
                                                nVar.f12143n = c2908d;
                                                nVar.f12144o = c6214b;
                                                nVar.f12145p = c6244z;
                                                nVar.f12146q = null;
                                                nVar.f12151v = 6;
                                                if (c2915k2.m13543q(z8, pVar, nVar) != objE) {
                                                    c6244z2 = c6244z;
                                                    c6214b3 = c6214b;
                                                    Object obj2 = c6214b3.f27849n;
                                                    return new C2910f(obj2, obj2 != null ? obj2.hashCode() : 0, c6244z2.f27882n);
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                c2908d2 = c2908d;
                                                AbstractC2269a.m10681a(c2908d2, th);
                                                throw c2908d2;
                                            }
                                        }
                                    }
                                } else {
                                    iHashCode = 0;
                                }
                                InterfaceC2924t interfaceC2924tM13544r = c2915k4.m13544r();
                                nVar.f12143n = c2915k4;
                                nVar.f12144o = objMo13492a2;
                                nVar.f12147r = z8;
                                nVar.f12148s = iHashCode;
                                nVar.f12151v = 2;
                                objMo13492a = interfaceC2924tM13544r.mo13492a(nVar);
                                if (objMo13492a != objE) {
                                    int i10 = iHashCode;
                                    z9 = z8;
                                    i8 = i10;
                                    obj = objMo13492a2;
                                    objMo13492a2 = objMo13492a;
                                    return new C2910f(obj, i8, ((Number) objMo13492a2).intValue());
                                }
                            }
                        } else {
                            InterfaceC2924t interfaceC2924tM13544r2 = m13544r();
                            nVar.f12143n = this;
                            nVar.f12147r = z8;
                            nVar.f12151v = 3;
                            objMo13492a2 = interfaceC2924tM13544r2.mo13492a(nVar);
                            if (objMo13492a2 != objE) {
                                c2915k3 = this;
                                int iIntValue = ((Number) objMo13492a2).intValue();
                                InterfaceC2924t interfaceC2924tM13544r3 = c2915k3.m13544r();
                                o oVar = c2915k3.new o(iIntValue, null);
                                nVar.f12143n = c2915k3;
                                nVar.f12147r = z8;
                                nVar.f12151v = 4;
                                objMo13492a2 = interfaceC2924tM13544r3.mo13495d(oVar, nVar);
                                if (objMo13492a2 == objE) {
                                }
                                return (C2910f) objMo13492a2;
                            }
                        }
                    } catch (C2908d e10) {
                        e = e10;
                        c2915k = this;
                        c6214b = new C6214B();
                        InterfaceC2909e interfaceC2909e2 = c2915k.f12046b;
                        nVar.f12143n = c2915k;
                        nVar.f12144o = e;
                        nVar.f12145p = c6214b;
                        nVar.f12146q = c6214b;
                        nVar.f12147r = z8;
                        nVar.f12151v = 5;
                        objMo13512a = interfaceC2909e2.mo13512a(e, nVar);
                        if (objMo13512a != objE) {
                            c2908d = e;
                            objMo13492a2 = objMo13512a;
                            c6214b2 = c6214b;
                            c2915k2 = c2915k;
                            c6214b2.f27849n = objMo13492a2;
                            c6244z = new C6244z();
                            pVar = new p(c6214b, c2915k2, c6244z, null);
                            nVar.f12143n = c2908d;
                            nVar.f12144o = c6214b;
                            nVar.f12145p = c6244z;
                            nVar.f12146q = null;
                            nVar.f12151v = 6;
                            if (c2915k2.m13543q(z8, pVar, nVar) != objE) {
                                c6244z2 = c6244z;
                                c6214b3 = c6214b;
                                Object obj3 = c6214b3.f27849n;
                                return new C2910f(obj3, obj3 != null ? obj3.hashCode() : 0, c6244z2.f27882n);
                            }
                        }
                    }
                    return objE;
                case 1:
                    z8 = nVar.f12147r;
                    C2915k c2915k5 = (C2915k) nVar.f12143n;
                    AbstractC2284p.m10703b(objMo13492a2);
                    c2915k4 = c2915k5;
                    if (objMo13492a2 != null) {
                        iHashCode = objMo13492a2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC2924t interfaceC2924tM13544r4 = c2915k4.m13544r();
                    nVar.f12143n = c2915k4;
                    nVar.f12144o = objMo13492a2;
                    nVar.f12147r = z8;
                    nVar.f12148s = iHashCode;
                    nVar.f12151v = 2;
                    objMo13492a = interfaceC2924tM13544r4.mo13492a(nVar);
                    if (objMo13492a != objE) {
                        int i11 = iHashCode;
                        z9 = z8;
                        i8 = i11;
                        obj = objMo13492a2;
                        objMo13492a2 = objMo13492a;
                        return new C2910f(obj, i8, ((Number) objMo13492a2).intValue());
                    }
                    return objE;
                case 2:
                    i8 = nVar.f12148s;
                    z9 = nVar.f12147r;
                    obj = nVar.f12144o;
                    c2915k4 = (C2915k) nVar.f12143n;
                    try {
                        AbstractC2284p.m10703b(objMo13492a2);
                        return new C2910f(obj, i8, ((Number) objMo13492a2).intValue());
                    } catch (C2908d e11) {
                        e = e11;
                        z8 = z9;
                        c2915k = c2915k4;
                        c6214b = new C6214B();
                        InterfaceC2909e interfaceC2909e3 = c2915k.f12046b;
                        nVar.f12143n = c2915k;
                        nVar.f12144o = e;
                        nVar.f12145p = c6214b;
                        nVar.f12146q = c6214b;
                        nVar.f12147r = z8;
                        nVar.f12151v = 5;
                        objMo13512a = interfaceC2909e3.mo13512a(e, nVar);
                        if (objMo13512a != objE) {
                            c2908d = e;
                            objMo13492a2 = objMo13512a;
                            c6214b2 = c6214b;
                            c2915k2 = c2915k;
                            c6214b2.f27849n = objMo13492a2;
                            c6244z = new C6244z();
                            pVar = new p(c6214b, c2915k2, c6244z, null);
                            nVar.f12143n = c2908d;
                            nVar.f12144o = c6214b;
                            nVar.f12145p = c6244z;
                            nVar.f12146q = null;
                            nVar.f12151v = 6;
                            if (c2915k2.m13543q(z8, pVar, nVar) != objE) {
                                c6244z2 = c6244z;
                                c6214b3 = c6214b;
                                Object obj4 = c6214b3.f27849n;
                                return new C2910f(obj4, obj4 != null ? obj4.hashCode() : 0, c6244z2.f27882n);
                            }
                        }
                        return objE;
                    }
                case 3:
                    z8 = nVar.f12147r;
                    c2915k3 = (C2915k) nVar.f12143n;
                    AbstractC2284p.m10703b(objMo13492a2);
                    int iIntValue2 = ((Number) objMo13492a2).intValue();
                    InterfaceC2924t interfaceC2924tM13544r5 = c2915k3.m13544r();
                    o oVar2 = c2915k3.new o(iIntValue2, null);
                    nVar.f12143n = c2915k3;
                    nVar.f12147r = z8;
                    nVar.f12151v = 4;
                    objMo13492a2 = interfaceC2924tM13544r5.mo13495d(oVar2, nVar);
                    if (objMo13492a2 == objE) {
                        return objE;
                    }
                    return (C2910f) objMo13492a2;
                case 4:
                    boolean z10 = nVar.f12147r;
                    AbstractC2284p.m10703b(objMo13492a2);
                    return (C2910f) objMo13492a2;
                case 5:
                    z8 = nVar.f12147r;
                    C6214B c6214b4 = (C6214B) nVar.f12146q;
                    C6214B c6214b5 = (C6214B) nVar.f12145p;
                    c2908d = (C2908d) nVar.f12144o;
                    C2915k c2915k6 = (C2915k) nVar.f12143n;
                    AbstractC2284p.m10703b(objMo13492a2);
                    c6214b2 = c6214b4;
                    c6214b = c6214b5;
                    c2915k2 = c2915k6;
                    c6214b2.f27849n = objMo13492a2;
                    c6244z = new C6244z();
                    pVar = new p(c6214b, c2915k2, c6244z, null);
                    nVar.f12143n = c2908d;
                    nVar.f12144o = c6214b;
                    nVar.f12145p = c6244z;
                    nVar.f12146q = null;
                    nVar.f12151v = 6;
                    if (c2915k2.m13543q(z8, pVar, nVar) != objE) {
                        c6244z2 = c6244z;
                        c6214b3 = c6214b;
                        Object obj5 = c6214b3.f27849n;
                        return new C2910f(obj5, obj5 != null ? obj5.hashCode() : 0, c6244z2.f27882n);
                    }
                    return objE;
                case 6:
                    c6244z2 = (C6244z) nVar.f12145p;
                    c6214b3 = (C6214B) nVar.f12144o;
                    c2908d2 = (C2908d) nVar.f12143n;
                    try {
                        AbstractC2284p.m10703b(objMo13492a2);
                        Object obj6 = c6214b3.f27849n;
                        return new C2910f(obj6, obj6 != null ? obj6.hashCode() : 0, c6244z2.f27882n);
                    } catch (Throwable th2) {
                        th = th2;
                        AbstractC2269a.m10681a(c2908d2, th);
                        throw c2908d2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C2908d e12) {
            e = e12;
            c2915k = r8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final Object m13551z(boolean z8, InterfaceC2717e interfaceC2717e) {
        return AbstractC7048i.m33289g(this.f12047c.mo33193h(), new q(z8, null), interfaceC2717e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B */
    public final Object m13552B(Object obj, boolean z8, InterfaceC2717e interfaceC2717e) {
        x xVar;
        C6244z c6244z;
        if (interfaceC2717e instanceof x) {
            xVar = (x) interfaceC2717e;
            int i8 = xVar.f12186q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                xVar.f12186q = i8 - Integer.MIN_VALUE;
            } else {
                xVar = new x(interfaceC2717e);
            }
        } else {
            xVar = new x(interfaceC2717e);
        }
        Object obj2 = xVar.f12184o;
        Object objE = AbstractC2870b.m13422e();
        int i9 = xVar.f12186q;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj2);
            C6244z c6244z2 = new C6244z();
            InterfaceC2899K interfaceC2899KM13553s = m13553s();
            y yVar = new y(c6244z2, this, obj, z8, null);
            xVar.f12183n = c6244z2;
            xVar.f12186q = 1;
            if (interfaceC2899KM13553s.mo13500a(yVar, xVar) == objE) {
                return objE;
            }
            c6244z = c6244z2;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6244z = (C6244z) xVar.f12183n;
            AbstractC2284p.m10703b(obj2);
        }
        return AbstractC6551b.m32018b(c6244z.f27882n);
    }

    @Override // p216Y.InterfaceC2913i
    /* JADX INFO: renamed from: a */
    public Object mo13524a(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        C2903O c2903o = (C2903O) interfaceC2717e.getContext().mo10367c(C2903O.a.C8073a.f12020n);
        if (c2903o != null) {
            c2903o.m13505b(this);
        }
        return AbstractC7048i.m33289g(new C2903O(c2903o, this), new t(interfaceC6127p, null), interfaceC2717e);
    }

    @Override // p216Y.InterfaceC2913i
    public InterfaceC7384e getData() {
        return this.f12048d;
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC2899K m13553s() {
        return (InterfaceC2899K) this.f12054j.getValue();
    }
}
