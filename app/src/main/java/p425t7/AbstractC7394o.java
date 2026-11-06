package p425t7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6231m;
import p434u7.C7475t;

/* JADX INFO: renamed from: t7.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7394o {

    /* JADX INFO: renamed from: t7.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f31951n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f31952o;

        /* JADX INFO: renamed from: p */
        int f31953p;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f31952o = obj;
            this.f31953p |= Integer.MIN_VALUE;
            return AbstractC7394o.m34776c(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: t7.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e f31954n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6128q f31955o;

        /* JADX INFO: renamed from: t7.o$b$a */
        public static final class a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            /* synthetic */ Object f31956n;

            /* JADX INFO: renamed from: o */
            int f31957o;

            /* JADX INFO: renamed from: q */
            Object f31959q;

            /* JADX INFO: renamed from: r */
            Object f31960r;

            public a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f31956n = obj;
                this.f31957o |= Integer.MIN_VALUE;
                return b.this.mo11351a(null, this);
            }
        }

        public b(InterfaceC7384e interfaceC7384e, InterfaceC6128q interfaceC6128q) {
            this.f31954n = interfaceC7384e;
            this.f31955o = interfaceC6128q;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0088  */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) throws Throwable {
            a aVar;
            b bVar;
            C7379F c7379f;
            InterfaceC6128q interfaceC6128q;
            C7475t c7475t;
            Throwable th;
            C7475t c7475t2;
            Object objMo2553e;
            if (interfaceC2717e instanceof a) {
                aVar = (a) interfaceC2717e;
                int i8 = aVar.f31957o;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    aVar.f31957o = i8 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC2717e);
                }
            } else {
                aVar = new a(interfaceC2717e);
            }
            Object obj = aVar.f31956n;
            Object objE = AbstractC2870b.m13422e();
            int i9 = aVar.f31957o;
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj);
                try {
                    InterfaceC7384e interfaceC7384e = this.f31954n;
                    aVar.f31959q = this;
                    aVar.f31960r = interfaceC7385f;
                    aVar.f31957o = 1;
                    if (interfaceC7384e.mo11351a(interfaceC7385f, aVar) != objE) {
                        bVar = this;
                        c7475t = new C7475t(interfaceC7385f, aVar.getContext());
                        InterfaceC6128q interfaceC6128q2 = bVar.f31955o;
                        aVar.f31959q = c7475t;
                        aVar.f31960r = null;
                        aVar.f31957o = 3;
                        AbstractC6231m.m30998c(6);
                        objMo2553e = interfaceC6128q2.mo2553e(c7475t, null, aVar);
                        AbstractC6231m.m30998c(7);
                        if (objMo2553e != objE) {
                            c7475t2 = c7475t;
                            c7475t2.releaseIntercepted();
                            return C2267A.f9604a;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                    c7379f = new C7379F(th);
                    interfaceC6128q = bVar.f31955o;
                    aVar.f31959q = th;
                    aVar.f31960r = null;
                    aVar.f31957o = 2;
                    if (AbstractC7394o.m34776c(c7379f, interfaceC6128q, th, aVar) == objE) {
                        throw th;
                    }
                }
                return objE;
            }
            if (i9 != 1) {
                if (i9 == 2) {
                    Throwable th3 = (Throwable) aVar.f31959q;
                    AbstractC2284p.m10703b(obj);
                    throw th3;
                }
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7475t2 = (C7475t) aVar.f31959q;
                try {
                    AbstractC2284p.m10703b(obj);
                    c7475t2.releaseIntercepted();
                    return C2267A.f9604a;
                } catch (Throwable th4) {
                    th = th4;
                    c7475t2.releaseIntercepted();
                    throw th;
                }
            }
            interfaceC7385f = (InterfaceC7385f) aVar.f31960r;
            bVar = (b) aVar.f31959q;
            try {
                AbstractC2284p.m10703b(obj);
                c7475t = new C7475t(interfaceC7385f, aVar.getContext());
                try {
                    InterfaceC6128q interfaceC6128q3 = bVar.f31955o;
                    aVar.f31959q = c7475t;
                    aVar.f31960r = null;
                    aVar.f31957o = 3;
                    AbstractC6231m.m30998c(6);
                    objMo2553e = interfaceC6128q3.mo2553e(c7475t, null, aVar);
                    AbstractC6231m.m30998c(7);
                    if (objMo2553e != objE) {
                        c7475t2 = c7475t;
                        c7475t2.releaseIntercepted();
                        return C2267A.f9604a;
                    }
                    return objE;
                } catch (Throwable th5) {
                    th = th5;
                    c7475t2 = c7475t;
                    c7475t2.releaseIntercepted();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                c7379f = new C7379F(th);
                interfaceC6128q = bVar.f31955o;
                aVar.f31959q = th;
                aVar.f31960r = null;
                aVar.f31957o = 2;
                if (AbstractC7394o.m34776c(c7379f, interfaceC6128q, th, aVar) == objE) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: t7.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC6127p f31961n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC7384e f31962o;

        /* JADX INFO: renamed from: t7.o$c$a */
        public static final class a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            /* synthetic */ Object f31963n;

            /* JADX INFO: renamed from: o */
            int f31964o;

            /* JADX INFO: renamed from: q */
            Object f31966q;

            /* JADX INFO: renamed from: r */
            Object f31967r;

            /* JADX INFO: renamed from: s */
            Object f31968s;

            public a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f31963n = obj;
                this.f31964o |= Integer.MIN_VALUE;
                return c.this.mo11351a(null, this);
            }
        }

        public c(InterfaceC6127p interfaceC6127p, InterfaceC7384e interfaceC7384e) {
            this.f31961n = interfaceC6127p;
            this.f31962o = interfaceC7384e;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r7.mo11351a(r2, r0) == r1) goto L27;
         */
        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo11351a(p425t7.InterfaceC7385f r7, p205W6.InterfaceC2717e r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof p425t7.AbstractC7394o.c.a
                if (r0 == 0) goto L13
                r0 = r8
                t7.o$c$a r0 = (p425t7.AbstractC7394o.c.a) r0
                int r1 = r0.f31964o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f31964o = r1
                goto L18
            L13:
                t7.o$c$a r0 = new t7.o$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f31963n
                java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                int r2 = r0.f31964o
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                p160R6.AbstractC2284p.m10703b(r8)
                goto L83
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.f31968s
                u7.t r7 = (p434u7.C7475t) r7
                java.lang.Object r2 = r0.f31967r
                t7.f r2 = (p425t7.InterfaceC7385f) r2
                java.lang.Object r4 = r0.f31966q
                t7.o$c r4 = (p425t7.AbstractC7394o.c) r4
                p160R6.AbstractC2284p.m10703b(r8)     // Catch: java.lang.Throwable -> L44
                goto L6e
            L44:
                r8 = move-exception
                goto L8a
            L46:
                p160R6.AbstractC2284p.m10703b(r8)
                u7.t r8 = new u7.t
                W6.i r2 = r0.getContext()
                r8.<init>(r7, r2)
                f7.p r2 = r6.f31961n     // Catch: java.lang.Throwable -> L86
                r0.f31966q = r6     // Catch: java.lang.Throwable -> L86
                r0.f31967r = r7     // Catch: java.lang.Throwable -> L86
                r0.f31968s = r8     // Catch: java.lang.Throwable -> L86
                r0.f31964o = r4     // Catch: java.lang.Throwable -> L86
                r4 = 6
                p305g7.AbstractC6231m.m30998c(r4)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L86
                r4 = 7
                p305g7.AbstractC6231m.m30998c(r4)     // Catch: java.lang.Throwable -> L86
                if (r2 != r1) goto L6b
                goto L82
            L6b:
                r4 = r6
                r2 = r7
                r7 = r8
            L6e:
                r7.releaseIntercepted()
                t7.e r7 = r4.f31962o
                r8 = 0
                r0.f31966q = r8
                r0.f31967r = r8
                r0.f31968s = r8
                r0.f31964o = r3
                java.lang.Object r7 = r7.mo11351a(r2, r0)
                if (r7 != r1) goto L83
            L82:
                return r1
            L83:
                R6.A r7 = p160R6.C2267A.f9604a
                return r7
            L86:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L8a:
                r7.releaseIntercepted()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: p425t7.AbstractC7394o.c.mo11351a(t7.f, W6.e):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m34775b(InterfaceC7385f interfaceC7385f) {
        if (interfaceC7385f instanceof C7379F) {
            throw ((C7379F) interfaceC7385f).f31921n;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m34776c(InterfaceC7385f interfaceC7385f, InterfaceC6128q interfaceC6128q, Throwable th, InterfaceC2717e interfaceC2717e) {
        a aVar;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f31953p;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f31953p = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f31952o;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f31953p;
        try {
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj);
                aVar.f31951n = th;
                aVar.f31953p = 1;
                if (interfaceC6128q.mo2553e(interfaceC7385f, th, aVar) == objE) {
                    return objE;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.f31951n;
                AbstractC2284p.m10703b(obj);
            }
            return C2267A.f9604a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                AbstractC2269a.m10681a(th2, th);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC7384e m34777d(InterfaceC7384e interfaceC7384e, InterfaceC6128q interfaceC6128q) {
        return new b(interfaceC7384e, interfaceC6128q);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC7384e m34778e(InterfaceC7384e interfaceC7384e, InterfaceC6127p interfaceC6127p) {
        return new c(interfaceC6127p, interfaceC7384e);
    }
}
