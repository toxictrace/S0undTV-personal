package p425t7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.C6242x;
import p398q7.AbstractC6982E0;
import p434u7.AbstractC7469n;
import p434u7.C7456a;

/* JADX INFO: renamed from: t7.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7396q {

    /* JADX INFO: renamed from: t7.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e f31995n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6127p f31996o;

        public a(InterfaceC7384e interfaceC7384e, InterfaceC6127p interfaceC6127p) {
            this.f31995n = interfaceC7384e;
            this.f31996o = interfaceC6127p;
        }

        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            Object objMo11351a = this.f31995n.mo11351a(new b(new C6242x(), interfaceC7385f, this.f31996o), interfaceC2717e);
            return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: t7.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements InterfaceC7385f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C6242x f31997n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC7385f f31998o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC6127p f31999p;

        /* JADX INFO: renamed from: t7.q$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            Object f32000n;

            /* JADX INFO: renamed from: o */
            Object f32001o;

            /* JADX INFO: renamed from: p */
            /* synthetic */ Object f32002p;

            /* JADX INFO: renamed from: r */
            int f32004r;

            a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f32002p = obj;
                this.f32004r |= Integer.MIN_VALUE;
                return b.this.mo2556b(null, this);
            }
        }

        b(C6242x c6242x, InterfaceC7385f interfaceC7385f, InterfaceC6127p interfaceC6127p) {
            this.f31997n = c6242x;
            this.f31998o = interfaceC7385f;
            this.f31999p = interfaceC6127p;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.mo2556b(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.mo2556b(r7, r0) == r1) goto L33;
         */
        @Override // p425t7.InterfaceC7385f
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object mo2556b(java.lang.Object r7, p205W6.InterfaceC2717e r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof p425t7.AbstractC7396q.b.a
                if (r0 == 0) goto L13
                r0 = r8
                t7.q$b$a r0 = (p425t7.AbstractC7396q.b.a) r0
                int r1 = r0.f32004r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f32004r = r1
                goto L18
            L13:
                t7.q$b$a r0 = new t7.q$b$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f32002p
                java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                int r2 = r0.f32004r
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                p160R6.AbstractC2284p.m10703b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.f32001o
                java.lang.Object r2 = r0.f32000n
                t7.q$b r2 = (p425t7.AbstractC7396q.b) r2
                p160R6.AbstractC2284p.m10703b(r8)
                goto L6c
            L41:
                p160R6.AbstractC2284p.m10703b(r8)
                goto L59
            L45:
                p160R6.AbstractC2284p.m10703b(r8)
                g7.x r8 = r6.f31997n
                boolean r8 = r8.f27880n
                if (r8 == 0) goto L5c
                t7.f r8 = r6.f31998o
                r0.f32004r = r5
                java.lang.Object r7 = r8.mo2556b(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                R6.A r7 = p160R6.C2267A.f9604a
                return r7
            L5c:
                f7.p r8 = r6.f31999p
                r0.f32000n = r6
                r0.f32001o = r7
                r0.f32004r = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                g7.x r8 = r2.f31997n
                r8.f27880n = r5
                t7.f r8 = r2.f31998o
                r2 = 0
                r0.f32000n = r2
                r0.f32001o = r2
                r0.f32004r = r3
                java.lang.Object r7 = r8.mo2556b(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                R6.A r7 = p160R6.C2267A.f9604a
                return r7
            L8b:
                R6.A r7 = p160R6.C2267A.f9604a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: p425t7.AbstractC7396q.b.mo2556b(java.lang.Object, W6.e):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: t7.q$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e f32005n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6127p f32006o;

        /* JADX INFO: renamed from: t7.q$c$a */
        public static final class a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            /* synthetic */ Object f32007n;

            /* JADX INFO: renamed from: o */
            int f32008o;

            /* JADX INFO: renamed from: q */
            Object f32010q;

            public a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f32007n = obj;
                this.f32008o |= Integer.MIN_VALUE;
                return c.this.mo11351a(null, this);
            }
        }

        public c(InterfaceC7384e interfaceC7384e, InterfaceC6127p interfaceC6127p) {
            this.f32005n = interfaceC7384e;
            this.f32006o = interfaceC6127p;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            a aVar;
            d dVar;
            if (interfaceC2717e instanceof a) {
                aVar = (a) interfaceC2717e;
                int i8 = aVar.f32008o;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    aVar.f32008o = i8 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC2717e);
                }
            } else {
                aVar = new a(interfaceC2717e);
            }
            Object obj = aVar.f32007n;
            Object objE = AbstractC2870b.m13422e();
            int i9 = aVar.f32008o;
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7384e interfaceC7384e = this.f32005n;
                d dVar2 = new d(this.f32006o, interfaceC7385f);
                try {
                    aVar.f32010q = dVar2;
                    aVar.f32008o = 1;
                    if (interfaceC7384e.mo11351a(dVar2, aVar) == objE) {
                        return objE;
                    }
                } catch (C7456a e9) {
                    e = e9;
                    dVar = dVar2;
                    AbstractC7469n.m35136a(e, dVar);
                    AbstractC6982E0.m33071e(aVar.getContext());
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) aVar.f32010q;
                try {
                    AbstractC2284p.m10703b(obj);
                } catch (C7456a e10) {
                    e = e10;
                    AbstractC7469n.m35136a(e, dVar);
                    AbstractC6982E0.m33071e(aVar.getContext());
                }
            }
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: t7.q$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d implements InterfaceC7385f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC6127p f32011n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC7385f f32012o;

        /* JADX INFO: renamed from: t7.q$d$a */
        public static final class a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            Object f32013n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f32014o;

            /* JADX INFO: renamed from: p */
            int f32015p;

            /* JADX INFO: renamed from: r */
            Object f32017r;

            public a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f32014o = obj;
                this.f32015p |= Integer.MIN_VALUE;
                return d.this.mo2556b(null, this);
            }
        }

        public d(InterfaceC6127p interfaceC6127p, InterfaceC7385f interfaceC7385f) {
            this.f32011n = interfaceC6127p;
            this.f32012o = interfaceC7385f;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.mo2556b(r9, r0) == r1) goto L24;
         */
        @Override // p425t7.InterfaceC7385f
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo2556b(java.lang.Object r8, p205W6.InterfaceC2717e r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof p425t7.AbstractC7396q.d.a
                if (r0 == 0) goto L13
                r0 = r9
                t7.q$d$a r0 = (p425t7.AbstractC7396q.d.a) r0
                int r1 = r0.f32015p
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f32015p = r1
                goto L18
            L13:
                t7.q$d$a r0 = new t7.q$d$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f32014o
                java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                int r2 = r0.f32015p
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.f32013n
                t7.q$d r8 = (p425t7.AbstractC7396q.d) r8
                p160R6.AbstractC2284p.m10703b(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.f32017r
                java.lang.Object r2 = r0.f32013n
                t7.q$d r2 = (p425t7.AbstractC7396q.d) r2
                p160R6.AbstractC2284p.m10703b(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                p160R6.AbstractC2284p.m10703b(r9)
                f7.p r9 = r7.f32011n
                r0.f32013n = r7
                r0.f32017r = r8
                r0.f32015p = r4
                r2 = 6
                p305g7.AbstractC6231m.m30998c(r2)
                java.lang.Object r9 = r9.invoke(r8, r0)
                r2 = 7
                p305g7.AbstractC6231m.m30998c(r2)
                if (r9 != r1) goto L60
                goto L7a
            L60:
                r2 = r9
                r9 = r8
                r8 = r7
            L63:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L7b
                t7.f r2 = r8.f32012o
                r0.f32013n = r8
                r5 = 0
                r0.f32017r = r5
                r0.f32015p = r3
                java.lang.Object r9 = r2.mo2556b(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                R6.A r8 = p160R6.C2267A.f9604a
                return r8
            L81:
                u7.a r9 = new u7.a
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: p425t7.AbstractC7396q.d.mo2556b(java.lang.Object, W6.e):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7384e m34784a(InterfaceC7384e interfaceC7384e, InterfaceC6127p interfaceC6127p) {
        return new a(interfaceC7384e, interfaceC6127p);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7384e m34785b(InterfaceC7384e interfaceC7384e, InterfaceC6127p interfaceC6127p) {
        return new c(interfaceC7384e, interfaceC6127p);
    }
}
