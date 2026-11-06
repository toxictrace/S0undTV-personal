package p425t7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;

/* JADX INFO: renamed from: t7.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7399t {

    /* JADX INFO: renamed from: t7.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e f32029n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6127p f32030o;

        /* JADX INFO: renamed from: t7.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8149a implements InterfaceC7385f {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ InterfaceC7385f f32031n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ InterfaceC6127p f32032o;

            /* JADX INFO: renamed from: t7.t$a$a$a, reason: collision with other inner class name */
            public static final class C8150a extends AbstractC6553d {

                /* JADX INFO: renamed from: n */
                /* synthetic */ Object f32033n;

                /* JADX INFO: renamed from: o */
                int f32034o;

                /* JADX INFO: renamed from: q */
                Object f32036q;

                /* JADX INFO: renamed from: r */
                Object f32037r;

                public C8150a(InterfaceC2717e interfaceC2717e) {
                    super(interfaceC2717e);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final Object invokeSuspend(Object obj) {
                    this.f32033n = obj;
                    this.f32034o |= Integer.MIN_VALUE;
                    return C8149a.this.mo2556b(null, this);
                }
            }

            public C8149a(InterfaceC7385f interfaceC7385f, InterfaceC6127p interfaceC6127p) {
                this.f32031n = interfaceC7385f;
                this.f32032o = interfaceC6127p;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            
                if (r6.mo2556b(r2, r0) == r1) goto L22;
             */
            @Override // p425t7.InterfaceC7385f
            /* JADX INFO: renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object mo2556b(java.lang.Object r6, p205W6.InterfaceC2717e r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof p425t7.AbstractC7399t.a.C8149a.C8150a
                    if (r0 == 0) goto L13
                    r0 = r7
                    t7.t$a$a$a r0 = (p425t7.AbstractC7399t.a.C8149a.C8150a) r0
                    int r1 = r0.f32034o
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f32034o = r1
                    goto L18
                L13:
                    t7.t$a$a$a r0 = new t7.t$a$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f32033n
                    java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                    int r2 = r0.f32034o
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    p160R6.AbstractC2284p.m10703b(r7)
                    goto L6a
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.f32037r
                    t7.f r6 = (p425t7.InterfaceC7385f) r6
                    java.lang.Object r2 = r0.f32036q
                    p160R6.AbstractC2284p.m10703b(r7)
                    goto L5c
                L3e:
                    p160R6.AbstractC2284p.m10703b(r7)
                    t7.f r7 = r5.f32031n
                    f7.p r2 = r5.f32032o
                    r0.f32036q = r6
                    r0.f32037r = r7
                    r0.f32034o = r4
                    r4 = 6
                    p305g7.AbstractC6231m.m30998c(r4)
                    java.lang.Object r2 = r2.invoke(r6, r0)
                    r4 = 7
                    p305g7.AbstractC6231m.m30998c(r4)
                    if (r2 != r1) goto L5a
                    goto L69
                L5a:
                    r2 = r6
                    r6 = r7
                L5c:
                    r7 = 0
                    r0.f32036q = r7
                    r0.f32037r = r7
                    r0.f32034o = r3
                    java.lang.Object r6 = r6.mo2556b(r2, r0)
                    if (r6 != r1) goto L6a
                L69:
                    return r1
                L6a:
                    R6.A r6 = p160R6.C2267A.f9604a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: p425t7.AbstractC7399t.a.C8149a.mo2556b(java.lang.Object, W6.e):java.lang.Object");
            }
        }

        public a(InterfaceC7384e interfaceC7384e, InterfaceC6127p interfaceC6127p) {
            this.f32029n = interfaceC7384e;
            this.f32030o = interfaceC6127p;
        }

        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            Object objMo11351a = this.f32029n.mo11351a(new C8149a(interfaceC7385f, this.f32030o), interfaceC2717e);
            return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7384e m34790a(InterfaceC7384e interfaceC7384e, InterfaceC6127p interfaceC6127p) {
        return new a(interfaceC7384e, interfaceC6127p);
    }
}
