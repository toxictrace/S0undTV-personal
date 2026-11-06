package p425t7;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6128q;
import p295f7.InterfaceC6129r;
import p305g7.AbstractC6232n;
import p305g7.C6214B;
import p398q7.InterfaceC6976B0;

/* JADX INFO: renamed from: t7.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7395p {

    /* JADX INFO: renamed from: t7.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e f31969n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6128q f31970o;

        /* JADX INFO: renamed from: t7.p$a$a, reason: collision with other inner class name */
        public static final class C8148a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            /* synthetic */ Object f31971n;

            /* JADX INFO: renamed from: o */
            int f31972o;

            /* JADX INFO: renamed from: q */
            Object f31974q;

            /* JADX INFO: renamed from: r */
            Object f31975r;

            public C8148a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f31971n = obj;
                this.f31972o |= Integer.MIN_VALUE;
                return a.this.mo11351a(null, this);
            }
        }

        public a(InterfaceC7384e interfaceC7384e, InterfaceC6128q interfaceC6128q) {
            this.f31969n = interfaceC7384e;
            this.f31970o = interfaceC6128q;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r6 == r1) goto L24;
         */
        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo11351a(p425t7.InterfaceC7385f r6, p205W6.InterfaceC2717e r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof p425t7.AbstractC7395p.a.C8148a
                if (r0 == 0) goto L13
                r0 = r7
                t7.p$a$a r0 = (p425t7.AbstractC7395p.a.C8148a) r0
                int r1 = r0.f31972o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f31972o = r1
                goto L18
            L13:
                t7.p$a$a r0 = new t7.p$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f31971n
                java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                int r2 = r0.f31972o
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                p160R6.AbstractC2284p.m10703b(r7)
                goto L6f
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                java.lang.Object r6 = r0.f31975r
                t7.f r6 = (p425t7.InterfaceC7385f) r6
                java.lang.Object r2 = r0.f31974q
                t7.p$a r2 = (p425t7.AbstractC7395p.a) r2
                p160R6.AbstractC2284p.m10703b(r7)
                goto L53
            L40:
                p160R6.AbstractC2284p.m10703b(r7)
                t7.e r7 = r5.f31969n
                r0.f31974q = r5
                r0.f31975r = r6
                r0.f31972o = r4
                java.lang.Object r7 = p425t7.AbstractC7386g.m34736e(r7, r6, r0)
                if (r7 != r1) goto L52
                goto L6e
            L52:
                r2 = r5
            L53:
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 == 0) goto L6f
                f7.q r2 = r2.f31970o
                r4 = 0
                r0.f31974q = r4
                r0.f31975r = r4
                r0.f31972o = r3
                r3 = 6
                p305g7.AbstractC6231m.m30998c(r3)
                java.lang.Object r6 = r2.mo2553e(r6, r7, r0)
                r7 = 7
                p305g7.AbstractC6231m.m30998c(r7)
                if (r6 != r1) goto L6f
            L6e:
                return r1
            L6f:
                R6.A r6 = p160R6.C2267A.f9604a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p425t7.AbstractC7395p.a.mo11351a(t7.f, W6.e):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: t7.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f31976n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f31977o;

        /* JADX INFO: renamed from: p */
        int f31978p;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f31977o = obj;
            this.f31978p |= Integer.MIN_VALUE;
            return AbstractC7386g.m34736e(null, null, this);
        }
    }

    /* JADX INFO: renamed from: t7.p$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c implements InterfaceC7385f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7385f f31979n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ C6214B f31980o;

        /* JADX INFO: renamed from: t7.p$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            Object f31981n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f31982o;

            /* JADX INFO: renamed from: q */
            int f31984q;

            a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f31982o = obj;
                this.f31984q |= Integer.MIN_VALUE;
                return c.this.mo2556b(null, this);
            }
        }

        c(InterfaceC7385f interfaceC7385f, C6214B c6214b) {
            this.f31979n = interfaceC7385f;
            this.f31980o = c6214b;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p425t7.InterfaceC7385f
        /* JADX INFO: renamed from: b */
        public final Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) throws Throwable {
            a aVar;
            c cVar;
            if (interfaceC2717e instanceof a) {
                aVar = (a) interfaceC2717e;
                int i8 = aVar.f31984q;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    aVar.f31984q = i8 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC2717e);
                }
            } else {
                aVar = new a(interfaceC2717e);
            }
            Object obj2 = aVar.f31982o;
            Object objE = AbstractC2870b.m13422e();
            int i9 = aVar.f31984q;
            if (i9 != 0) {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (c) aVar.f31981n;
                try {
                    AbstractC2284p.m10703b(obj2);
                    return C2267A.f9604a;
                } catch (Throwable th) {
                    th = th;
                    cVar.f31980o.f27849n = th;
                    throw th;
                }
            }
            AbstractC2284p.m10703b(obj2);
            try {
                InterfaceC7385f interfaceC7385f = this.f31979n;
                aVar.f31981n = this;
                aVar.f31984q = 1;
                if (interfaceC7385f.mo2556b(obj, aVar) == objE) {
                    return objE;
                }
                return C2267A.f9604a;
            } catch (Throwable th2) {
                th = th2;
                cVar = this;
                cVar.f31980o.f27849n = th;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t7.p$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e f31985n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6129r f31986o;

        /* JADX INFO: renamed from: t7.p$d$a */
        public static final class a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            /* synthetic */ Object f31987n;

            /* JADX INFO: renamed from: o */
            int f31988o;

            /* JADX INFO: renamed from: q */
            Object f31990q;

            /* JADX INFO: renamed from: r */
            Object f31991r;

            /* JADX INFO: renamed from: s */
            Object f31992s;

            /* JADX INFO: renamed from: t */
            long f31993t;

            /* JADX INFO: renamed from: u */
            int f31994u;

            public a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f31987n = obj;
                this.f31988o |= Integer.MIN_VALUE;
                return d.this.mo11351a(null, this);
            }
        }

        public d(InterfaceC7384e interfaceC7384e, InterfaceC6129r interfaceC6129r) {
            this.f31985n = interfaceC7384e;
            this.f31986o = interfaceC6129r;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x006f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0078  */
        /* JADX WARN: Code duplicated, block: B:26:0x0097  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a6 A[PHI: r2 r5 r7 r12
          0x00a6: PHI (r2v5 t7.f) = (r2v1 t7.f), (r2v6 t7.f) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
          0x00a6: PHI (r5v3 long) = (r5v1 long), (r5v5 long) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
          0x00a6: PHI (r7v4 t7.p$d) = (r7v0 t7.p$d), (r7v5 t7.p$d) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]
          0x00a6: PHI (r12v7 int) = (r12v1 int), (r12v12 int) binds: [B:22:0x0076, B:29:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:30:0x00a6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x009a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        public java.lang.Object mo11351a(p425t7.InterfaceC7385f r12, p205W6.InterfaceC2717e r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof p425t7.AbstractC7395p.d.a
                if (r0 == 0) goto L13
                r0 = r13
                t7.p$d$a r0 = (p425t7.AbstractC7395p.d.a) r0
                int r1 = r0.f31988o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f31988o = r1
                goto L18
            L13:
                t7.p$d$a r0 = new t7.p$d$a
                r0.<init>(r13)
            L18:
                java.lang.Object r13 = r0.f31987n
                java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                int r2 = r0.f31988o
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L52
                if (r2 == r4) goto L42
                if (r2 != r3) goto L3a
                long r5 = r0.f31993t
                java.lang.Object r12 = r0.f31992s
                java.lang.Throwable r12 = (java.lang.Throwable) r12
                java.lang.Object r2 = r0.f31991r
                t7.f r2 = (p425t7.InterfaceC7385f) r2
                java.lang.Object r7 = r0.f31990q
                t7.p$d r7 = (p425t7.AbstractC7395p.d) r7
                p160R6.AbstractC2284p.m10703b(r13)
                goto L9a
            L3a:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L42:
                int r12 = r0.f31994u
                long r5 = r0.f31993t
                java.lang.Object r2 = r0.f31991r
                t7.f r2 = (p425t7.InterfaceC7385f) r2
                java.lang.Object r7 = r0.f31990q
                t7.p$d r7 = (p425t7.AbstractC7395p.d) r7
                p160R6.AbstractC2284p.m10703b(r13)
                goto L74
            L52:
                p160R6.AbstractC2284p.m10703b(r13)
                r5 = 0
                r13 = r11
            L58:
                t7.e r2 = r13.f31985n
                r0.f31990q = r13
                r0.f31991r = r12
                r7 = 0
                r0.f31992s = r7
                r0.f31993t = r5
                r7 = 0
                r0.f31994u = r7
                r0.f31988o = r4
                java.lang.Object r2 = p425t7.AbstractC7386g.m34736e(r2, r12, r0)
                if (r2 != r1) goto L6f
                goto L96
            L6f:
                r10 = r2
                r2 = r12
                r12 = r7
                r7 = r13
                r13 = r10
            L74:
                java.lang.Throwable r13 = (java.lang.Throwable) r13
                if (r13 == 0) goto La6
                f7.r r12 = r7.f31986o
                java.lang.Long r8 = kotlin.coroutines.jvm.internal.AbstractC6551b.m32019c(r5)
                r0.f31990q = r7
                r0.f31991r = r2
                r0.f31992s = r13
                r0.f31993t = r5
                r0.f31988o = r3
                r9 = 6
                p305g7.AbstractC6231m.m30998c(r9)
                java.lang.Object r12 = r12.mo22253i(r2, r13, r8, r0)
                r8 = 7
                p305g7.AbstractC6231m.m30998c(r8)
                if (r12 != r1) goto L97
            L96:
                return r1
            L97:
                r10 = r13
                r13 = r12
                r12 = r10
            L9a:
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                boolean r13 = r13.booleanValue()
                if (r13 == 0) goto La8
                r12 = 1
                long r5 = r5 + r12
                r12 = r4
            La6:
                r13 = r7
                goto La9
            La8:
                throw r12
            La9:
                if (r12 != 0) goto Lae
                R6.A r12 = p160R6.C2267A.f9604a
                return r12
            Lae:
                r12 = r2
                goto L58
            */
            throw new UnsupportedOperationException("Method not decompiled: p425t7.AbstractC7395p.d.mo11351a(t7.f, W6.e):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7384e m34779a(InterfaceC7384e interfaceC7384e, InterfaceC6128q interfaceC6128q) {
        return new a(interfaceC7384e, interfaceC6128q);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m34780b(InterfaceC7384e interfaceC7384e, InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) throws Throwable {
        b bVar;
        C6214B c6214b;
        if (interfaceC2717e instanceof b) {
            bVar = (b) interfaceC2717e;
            int i8 = bVar.f31978p;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                bVar.f31978p = i8 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2717e);
            }
        } else {
            bVar = new b(interfaceC2717e);
        }
        Object obj = bVar.f31977o;
        Object objE = AbstractC2870b.m13422e();
        int i9 = bVar.f31978p;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            C6214B c6214b2 = new C6214B();
            try {
                InterfaceC7385f cVar = new c(interfaceC7385f, c6214b2);
                bVar.f31976n = c6214b2;
                bVar.f31978p = 1;
                if (interfaceC7384e.mo11351a(cVar, bVar) == objE) {
                    return objE;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                c6214b = c6214b2;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6214b = (C6214B) bVar.f31976n;
            try {
                AbstractC2284p.m10703b(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) c6214b.f27849n;
        if (m34782d(th, th3) || m34781c(th, bVar.getContext())) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            AbstractC2269a.m10681a(th3, th);
            throw th3;
        }
        AbstractC2269a.m10681a(th, th3);
        throw th;
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m34781c(Throwable th, InterfaceC2721i interfaceC2721i) {
        InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) interfaceC2721i.mo10367c(InterfaceC6976B0.f30661l);
        if (interfaceC6976B0 == null || !interfaceC6976B0.isCancelled()) {
            return false;
        }
        return m34782d(th, interfaceC6976B0.mo33047V());
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m34782d(Throwable th, Throwable th2) {
        return th2 != null && AbstractC6232n.m30999a(th2, th);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC7384e m34783e(InterfaceC7384e interfaceC7384e, InterfaceC6129r interfaceC6129r) {
        return new d(interfaceC7384e, interfaceC6129r);
    }
}
