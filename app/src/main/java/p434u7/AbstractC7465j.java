package p434u7;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p398q7.InterfaceC7001O;
import p416s7.InterfaceC7275g;
import p416s7.InterfaceC7293y;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: u7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7465j {

    /* JADX INFO: renamed from: u7.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f32491n;

        /* JADX INFO: renamed from: o */
        Object f32492o;

        /* JADX INFO: renamed from: p */
        int f32493p;

        /* JADX INFO: renamed from: q */
        int f32494q;

        /* JADX INFO: renamed from: r */
        int f32495r;

        /* JADX INFO: renamed from: s */
        private /* synthetic */ Object f32496s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ InterfaceC7384e[] f32497t;

        /* JADX INFO: renamed from: u */
        final /* synthetic */ InterfaceC6112a f32498u;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ InterfaceC6128q f32499v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ InterfaceC7385f f32500w;

        /* JADX INFO: renamed from: u7.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8172a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f32501n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ InterfaceC7384e[] f32502o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ int f32503p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ AtomicInteger f32504q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ InterfaceC7275g f32505r;

            /* JADX INFO: renamed from: u7.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            static final class C8173a implements InterfaceC7385f {

                /* JADX INFO: renamed from: n */
                final /* synthetic */ InterfaceC7275g f32506n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ int f32507o;

                /* JADX INFO: renamed from: u7.j$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
                static final class C8174a extends AbstractC6553d {

                    /* JADX INFO: renamed from: n */
                    /* synthetic */ Object f32508n;

                    /* JADX INFO: renamed from: p */
                    int f32510p;

                    C8174a(InterfaceC2717e interfaceC2717e) {
                        super(interfaceC2717e);
                    }

                    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                    public final Object invokeSuspend(Object obj) {
                        this.f32508n = obj;
                        this.f32510p |= Integer.MIN_VALUE;
                        return C8173a.this.mo2556b(null, this);
                    }
                }

                C8173a(InterfaceC7275g interfaceC7275g, int i8) {
                    this.f32506n = interfaceC7275g;
                    this.f32507o = i8;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
                
                    if (p398q7.AbstractC7047h1.m33282a(r0) == r1) goto L21;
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
                        boolean r0 = r8 instanceof p434u7.AbstractC7465j.a.C8172a.C8173a.C8174a
                        if (r0 == 0) goto L13
                        r0 = r8
                        u7.j$a$a$a$a r0 = (p434u7.AbstractC7465j.a.C8172a.C8173a.C8174a) r0
                        int r1 = r0.f32510p
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f32510p = r1
                        goto L18
                    L13:
                        u7.j$a$a$a$a r0 = new u7.j$a$a$a$a
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.f32508n
                        java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                        int r2 = r0.f32510p
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L38
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        p160R6.AbstractC2284p.m10703b(r8)
                        goto L56
                    L2c:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L34:
                        p160R6.AbstractC2284p.m10703b(r8)
                        goto L4d
                    L38:
                        p160R6.AbstractC2284p.m10703b(r8)
                        s7.g r8 = r6.f32506n
                        S6.E r2 = new S6.E
                        int r5 = r6.f32507o
                        r2.<init>(r5, r7)
                        r0.f32510p = r4
                        java.lang.Object r7 = r8.mo34197i(r2, r0)
                        if (r7 != r1) goto L4d
                        goto L55
                    L4d:
                        r0.f32510p = r3
                        java.lang.Object r7 = p398q7.AbstractC7047h1.m33282a(r0)
                        if (r7 != r1) goto L56
                    L55:
                        return r1
                    L56:
                        R6.A r7 = p160R6.C2267A.f9604a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p434u7.AbstractC7465j.a.C8172a.C8173a.mo2556b(java.lang.Object, W6.e):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8172a(InterfaceC7384e[] interfaceC7384eArr, int i8, AtomicInteger atomicInteger, InterfaceC7275g interfaceC7275g, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f32502o = interfaceC7384eArr;
                this.f32503p = i8;
                this.f32504q = atomicInteger;
                this.f32505r = interfaceC7275g;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return new C8172a(this.f32502o, this.f32503p, this.f32504q, this.f32505r, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f32501n;
                try {
                    if (i8 == 0) {
                        AbstractC2284p.m10703b(obj);
                        InterfaceC7384e[] interfaceC7384eArr = this.f32502o;
                        int i9 = this.f32503p;
                        InterfaceC7384e interfaceC7384e = interfaceC7384eArr[i9];
                        C8173a c8173a = new C8173a(this.f32505r, i9);
                        this.f32501n = 1;
                        if (interfaceC7384e.mo11351a(c8173a, this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC2284p.m10703b(obj);
                    }
                    if (this.f32504q.decrementAndGet() == 0) {
                        InterfaceC7293y.a.m34298a(this.f32505r, null, 1, null);
                    }
                    return C2267A.f9604a;
                } catch (Throwable th) {
                    if (this.f32504q.decrementAndGet() == 0) {
                        InterfaceC7293y.a.m34298a(this.f32505r, null, 1, null);
                    }
                    throw th;
                }
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((C8172a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC7384e[] interfaceC7384eArr, InterfaceC6112a interfaceC6112a, InterfaceC6128q interfaceC6128q, InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f32497t = interfaceC7384eArr;
            this.f32498u = interfaceC6112a;
            this.f32499v = interfaceC6128q;
            this.f32500w = interfaceC7385f;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f32497t, this.f32498u, this.f32499v, this.f32500w, interfaceC2717e);
            aVar.f32496s = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:35:0x00e6 A[EDGE_INSN: B:35:0x00e6->B:44:0x0129 BREAK  A[LOOP:0: B:28:0x00c1->B:47:?]] */
        /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:41:0x0109  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:28:0x00c1->B:47:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0106 -> B:44:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0126 -> B:44:0x0129). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:41:0x0109
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p434u7.AbstractC7465j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m35134a(InterfaceC7385f interfaceC7385f, InterfaceC7384e[] interfaceC7384eArr, InterfaceC6112a interfaceC6112a, InterfaceC6128q interfaceC6128q, InterfaceC2717e interfaceC2717e) {
        Object objM35135a = AbstractC7468m.m35135a(new a(interfaceC7384eArr, interfaceC6112a, interfaceC6128q, interfaceC7385f, null), interfaceC2717e);
        return objM35135a == AbstractC2870b.m13422e() ? objM35135a : C2267A.f9604a;
    }
}
