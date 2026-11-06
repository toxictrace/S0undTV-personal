package p051F5;

import android.util.Log;
import java.util.Map;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p060G5.C0731b;
import p060G5.InterfaceC0732c;
import p078I5.C1147j;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2280l;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2913i;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p389p7.C6922a;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC7001O;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: F5.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0510V implements InterfaceC0509U {

    /* JADX INFO: renamed from: b */
    private final C1147j f2206b;

    /* JADX INFO: renamed from: c */
    private final C0504O f2207c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0501L f2208d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0513Y f2209e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2913i f2210f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0540x f2211g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC2721i f2212h;

    /* JADX INFO: renamed from: i */
    public C0495F f2213i;

    /* JADX INFO: renamed from: j */
    private boolean f2214j;

    /* JADX INFO: renamed from: k */
    private b f2215k;

    /* JADX INFO: renamed from: l */
    private String f2216l;

    /* JADX INFO: renamed from: F5.V$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f2217n;

        /* JADX INFO: renamed from: F5.V$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8026a extends AbstractC6562m implements InterfaceC6128q {

            /* JADX INFO: renamed from: n */
            int f2219n;

            /* JADX INFO: renamed from: o */
            private /* synthetic */ Object f2220o;

            /* JADX INFO: renamed from: p */
            /* synthetic */ Object f2221p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ C0510V f2222q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8026a(C0510V c0510v, InterfaceC2717e interfaceC2717e) {
                super(3, interfaceC2717e);
                this.f2222q = c0510v;
            }

            @Override // p295f7.InterfaceC6128q
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object mo2553e(InterfaceC7385f interfaceC7385f, Throwable th, InterfaceC2717e interfaceC2717e) {
                C8026a c8026a = new C8026a(this.f2222q, interfaceC2717e);
                c8026a.f2220o = interfaceC7385f;
                c8026a.f2221p = th;
                return c8026a.invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f2219n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC7385f interfaceC7385f = (InterfaceC7385f) this.f2220o;
                    Throwable th = (Throwable) this.f2221p;
                    C0495F c0495f = new C0495F(this.f2222q.f2207c.m2520a(null), (C0512X) null, (Map) null, 4, (AbstractC6226h) null);
                    Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + c0495f.m2480f().m2495b());
                    this.f2220o = null;
                    this.f2219n = 1;
                    if (interfaceC7385f.mo2556b(c0495f, this) == objE) {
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

        /* JADX INFO: renamed from: F5.V$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class b implements InterfaceC7385f {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ C0510V f2223n;

            b(C0510V c0510v) {
                this.f2223n = c0510v;
            }

            @Override // p425t7.InterfaceC7385f
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object mo2556b(C0495F c0495f, InterfaceC2717e interfaceC2717e) {
                this.f2223n.m2552r(c0495f);
                Object objM2550q = this.f2223n.m2550q(c0495f.m2480f().m2495b(), b.GENERAL, interfaceC2717e);
                return objM2550q == AbstractC2870b.m13422e() ? objM2550q : C2267A.f9604a;
            }
        }

        a(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C0510V.this.new a(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f2217n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7384e interfaceC7384eM34735d = AbstractC7386g.m34735d(C0510V.this.f2210f.getData(), new C8026a(C0510V.this, null));
                b bVar = new b(C0510V.this);
                this.f2217n = 1;
                if (interfaceC7384eM34735d.mo11351a(bVar, this) == objE) {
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

    /* JADX INFO: renamed from: F5.V$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        GENERAL,
        FALLBACK;


        /* JADX INFO: renamed from: q */
        private static final /* synthetic */ InterfaceC2980a f2227q = AbstractC2981b.m13799a(m2557b());
    }

    /* JADX INFO: renamed from: F5.V$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2228a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.GENERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2228a = iArr;
        }
    }

    /* JADX INFO: renamed from: F5.V$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f2229n;

        /* JADX INFO: renamed from: F5.V$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f2231n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f2232o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ C0510V f2233p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0510V c0510v, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f2233p = c0510v;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                a aVar = new a(this.f2233p, interfaceC2717e);
                aVar.f2232o = obj;
                return aVar;
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C0495F c0495f, InterfaceC2717e interfaceC2717e) {
                return ((a) create(c0495f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                AbstractC2870b.m13422e();
                if (this.f2231n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return C0495F.m2475c((C0495F) this.f2232o, null, this.f2233p.f2209e.mo2569a(), null, 5, null);
            }
        }

        d(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C0510V.this.new d(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f2229n;
            try {
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC2913i interfaceC2913i = C0510V.this.f2210f;
                    a aVar = new a(C0510V.this, null);
                    this.f2229n = 1;
                    if (interfaceC2913i.mo13524a(aVar, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                }
            } catch (Exception e9) {
                Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e9.getMessage());
                C0510V c0510v = C0510V.this;
                c0510v.m2552r(C0495F.m2475c(c0510v.m2551m(), null, C0510V.this.f2209e.mo2569a(), null, 5, null));
            }
            return C2267A.f9604a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((d) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: F5.V$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f2234n;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C0495F f2236p;

        /* JADX INFO: renamed from: F5.V$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f2237n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f2238o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ C0510V f2239p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0510V c0510v, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f2239p = c0510v;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                a aVar = new a(this.f2239p, interfaceC2717e);
                aVar.f2238o = obj;
                return aVar;
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C0495F c0495f, InterfaceC2717e interfaceC2717e) {
                return ((a) create(c0495f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Map mapMo2461f;
                AbstractC2870b.m13422e();
                if (this.f2237n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                C0495F c0495f = (C0495F) this.f2238o;
                boolean zM2549p = this.f2239p.m2549p(c0495f);
                boolean zM2547n = this.f2239p.m2547n(c0495f);
                boolean zM2548o = this.f2239p.m2548o(c0495f);
                if (zM2547n) {
                    mapMo2461f = this.f2239p.f2211g.mo2460e();
                } else {
                    mapMo2461f = zM2548o ? this.f2239p.f2211g.mo2461f(c0495f.m2479e()) : c0495f.m2479e();
                }
                C0498I c0498iM2480f = zM2547n ? null : c0495f.m2480f();
                if (!zM2549p && !zM2547n) {
                    return zM2548o ? C0495F.m2475c(c0495f, null, null, this.f2239p.f2211g.mo2461f(mapMo2461f), 3, null) : c0495f;
                }
                C0498I c0498iM2520a = this.f2239p.f2207c.m2520a(c0498iM2480f);
                this.f2239p.f2208d.mo2507a(c0498iM2520a);
                this.f2239p.f2211g.mo2456a();
                return c0495f.m2477b(c0498iM2520a, null, mapMo2461f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(C0495F c0495f, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f2236p = c0495f;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C0510V.this.new e(this.f2236p, interfaceC2717e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
        
            if (r10.mo13524a(r0, r9) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
        
            if (r10.m2550q(r0, r3, r9) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                int r0 = r9.f2234n
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L23
                if (r0 == r3) goto L1b
                if (r0 != r2) goto L13
                p160R6.AbstractC2284p.m10703b(r10)
                goto L9a
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1b:
                p160R6.AbstractC2284p.m10703b(r10)     // Catch: java.lang.Exception -> L20
                goto L9a
            L20:
                r0 = move-exception
                r10 = r0
                goto L3d
            L23:
                p160R6.AbstractC2284p.m10703b(r10)
                F5.V r10 = p051F5.C0510V.this     // Catch: java.lang.Exception -> L20
                Y.i r10 = p051F5.C0510V.m2539e(r10)     // Catch: java.lang.Exception -> L20
                F5.V$e$a r0 = new F5.V$e$a     // Catch: java.lang.Exception -> L20
                F5.V r4 = p051F5.C0510V.this     // Catch: java.lang.Exception -> L20
                r5 = 0
                r0.<init>(r4, r5)     // Catch: java.lang.Exception -> L20
                r9.f2234n = r3     // Catch: java.lang.Exception -> L20
                java.lang.Object r10 = r10.mo13524a(r0, r9)     // Catch: java.lang.Exception -> L20
                if (r10 != r1) goto L9a
                goto L99
            L3d:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r3 = "App foregrounded, failed to update data. Message: "
                r0.append(r3)
                java.lang.String r10 = r10.getMessage()
                r0.append(r10)
                java.lang.String r10 = r0.toString()
                java.lang.String r0 = "FirebaseSessions"
                android.util.Log.d(r0, r10)
                F5.V r10 = p051F5.C0510V.this
                F5.F r0 = r9.f2236p
                boolean r10 = p051F5.C0510V.m2545k(r10, r0)
                if (r10 == 0) goto L9a
                F5.V r10 = p051F5.C0510V.this
                F5.O r10 = p051F5.C0510V.m2541g(r10)
                F5.F r0 = r9.f2236p
                F5.I r0 = r0.m2480f()
                F5.I r4 = r10.m2520a(r0)
                F5.V r10 = p051F5.C0510V.this
                F5.F r3 = r9.f2236p
                r7 = 4
                r8 = 0
                r5 = 0
                r6 = 0
                F5.F r0 = p051F5.C0495F.m2475c(r3, r4, r5, r6, r7, r8)
                r10.m2552r(r0)
                F5.V r10 = p051F5.C0510V.this
                F5.L r10 = p051F5.C0510V.m2540f(r10)
                r10.mo2507a(r4)
                F5.V r10 = p051F5.C0510V.this
                java.lang.String r0 = r4.m2495b()
                F5.V$b r3 = p051F5.C0510V.b.FALLBACK
                r9.f2234n = r2
                java.lang.Object r10 = p051F5.C0510V.m2546l(r10, r0, r3, r9)
                if (r10 != r1) goto L9a
            L99:
                return r1
            L9a:
                R6.A r10 = p160R6.C2267A.f9604a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: p051F5.C0510V.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((e) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: F5.V$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class f extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f2240n;

        /* JADX INFO: renamed from: o */
        Object f2241o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f2242p;

        /* JADX INFO: renamed from: r */
        int f2244r;

        f(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f2242p = obj;
            this.f2244r |= Integer.MIN_VALUE;
            return C0510V.this.m2550q(null, null, this);
        }
    }

    public C0510V(C1147j c1147j, C0504O c0504o, InterfaceC0501L interfaceC0501L, InterfaceC0513Y interfaceC0513Y, InterfaceC2913i interfaceC2913i, InterfaceC0540x interfaceC0540x, InterfaceC2721i interfaceC2721i) {
        AbstractC6232n.m31003e(c1147j, "sessionsSettings");
        AbstractC6232n.m31003e(c0504o, "sessionGenerator");
        AbstractC6232n.m31003e(interfaceC0501L, "sessionFirelogPublisher");
        AbstractC6232n.m31003e(interfaceC0513Y, "timeProvider");
        AbstractC6232n.m31003e(interfaceC2913i, "sessionDataStore");
        AbstractC6232n.m31003e(interfaceC0540x, "processDataManager");
        AbstractC6232n.m31003e(interfaceC2721i, "backgroundDispatcher");
        this.f2206b = c1147j;
        this.f2207c = c0504o;
        this.f2208d = interfaceC0501L;
        this.f2209e = interfaceC0513Y;
        this.f2210f = interfaceC2913i;
        this.f2211g = interfaceC0540x;
        this.f2212h = interfaceC2721i;
        this.f2215k = b.GENERAL;
        this.f2216l = "";
        AbstractC7052k.m33295d(AbstractC7003P.m33195a(interfaceC2721i), null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final boolean m2547n(C0495F c0495f) {
        Map mapM2479e = c0495f.m2479e();
        if (mapM2479e == null) {
            Log.d("FirebaseSessions", "No process data map");
            return true;
        }
        boolean zMo2457b = this.f2211g.mo2457b(mapM2479e);
        if (zMo2457b) {
            Log.d("FirebaseSessions", "Cold app start detected");
        }
        return zMo2457b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final boolean m2548o(C0495F c0495f) {
        Map mapM2479e = c0495f.m2479e();
        if (mapM2479e == null) {
            Log.d("FirebaseSessions", "No process data for " + this.f2211g.mo2458c());
            return true;
        }
        boolean zMo2459d = this.f2211g.mo2459d(mapM2479e);
        if (zMo2459d) {
            Log.d("FirebaseSessions", "Process " + this.f2211g.mo2458c() + " is stale");
        }
        return zMo2459d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final boolean m2549p(C0495F c0495f) {
        C0512X c0512xM2478d = c0495f.m2478d();
        if (c0512xM2478d == null) {
            Log.d("FirebaseSessions", "Session " + c0495f.m2480f().m2495b() + " has not backgrounded yet");
            return false;
        }
        boolean z8 = C6922a.m32875k(this.f2209e.mo2569a().m2566c(c0512xM2478d), this.f2206b.m5122b()) > 0;
        if (z8) {
            Log.d("FirebaseSessions", "Session " + c0495f.m2480f().m2495b() + " is expired");
        }
        return z8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m2550q(String str, b bVar, InterfaceC2717e interfaceC2717e) {
        f fVar;
        String str2;
        if (interfaceC2717e instanceof f) {
            fVar = (f) interfaceC2717e;
            int i8 = fVar.f2244r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                fVar.f2244r = i8 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2717e);
            }
        } else {
            fVar = new f(interfaceC2717e);
        }
        Object objM3447c = fVar.f2242p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = fVar.f2244r;
        if (i9 == 0) {
            AbstractC2284p.m10703b(objM3447c);
            this.f2215k = bVar;
            if (AbstractC6232n.m30999a(this.f2216l, str)) {
                return C2267A.f9604a;
            }
            this.f2216l = str;
            C0731b c0731b = C0731b.f3173a;
            fVar.f2240n = str;
            fVar.f2241o = bVar;
            fVar.f2244r = 1;
            objM3447c = c0731b.m3447c(fVar);
            if (objM3447c == objE) {
                return objE;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) fVar.f2241o;
            str = (String) fVar.f2240n;
            AbstractC2284p.m10703b(objM3447c);
        }
        for (InterfaceC0732c interfaceC0732c : ((Map) objM3447c).values()) {
            interfaceC0732c.mo3454c(new InterfaceC0732c.b(str));
            int i10 = c.f2228a[bVar.ordinal()];
            if (i10 == 1) {
                str2 = "Notified " + interfaceC0732c.mo3453b() + " of new session " + str;
            } else {
                if (i10 != 2) {
                    throw new C2280l();
                }
                str2 = "Notified " + interfaceC0732c.mo3453b() + " of new fallback session " + str;
            }
            Log.d("FirebaseSessions", str2);
        }
        return C2267A.f9604a;
    }

    @Override // p051F5.InterfaceC0509U
    /* JADX INFO: renamed from: a */
    public boolean mo2534a() {
        return this.f2214j;
    }

    @Override // p051F5.InterfaceC0509U
    /* JADX INFO: renamed from: b */
    public void mo2535b() {
        this.f2214j = false;
        if (this.f2213i == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f2211g.mo2458c());
        AbstractC7052k.m33295d(AbstractC7003P.m33195a(this.f2212h), null, null, new d(null), 3, null);
    }

    @Override // p051F5.InterfaceC0509U
    /* JADX INFO: renamed from: c */
    public void mo2536c() {
        this.f2214j = true;
        if (this.f2213i == null) {
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        C0495F c0495fM2551m = m2551m();
        Log.d("FirebaseSessions", "App foregrounded on " + this.f2211g.mo2458c());
        if (m2549p(c0495fM2551m) || m2548o(c0495fM2551m)) {
            AbstractC7052k.m33295d(AbstractC7003P.m33195a(this.f2212h), null, null, new e(c0495fM2551m, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: m */
    public final C0495F m2551m() {
        C0495F c0495f = this.f2213i;
        if (c0495f != null) {
            return c0495f;
        }
        AbstractC6232n.m31013o("localSessionData");
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final void m2552r(C0495F c0495f) {
        AbstractC6232n.m31003e(c0495f, "<set-?>");
        this.f2213i = c0495f;
    }
}
