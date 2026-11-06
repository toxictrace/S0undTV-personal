package p173T1;

import java.util.Arrays;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p155R1.AbstractC2246y;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: T1.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2420k {

    /* JADX INFO: renamed from: T1.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e f10038n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AbstractC2246y f10039o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ boolean f10040p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC6123l f10041q;

        /* JADX INFO: renamed from: T1.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8053a implements InterfaceC7385f {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ InterfaceC7385f f10042n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ AbstractC2246y f10043o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ boolean f10044p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ InterfaceC6123l f10045q;

            /* JADX INFO: renamed from: T1.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static final class C8054a extends AbstractC6553d {

                /* JADX INFO: renamed from: n */
                /* synthetic */ Object f10046n;

                /* JADX INFO: renamed from: o */
                int f10047o;

                /* JADX INFO: renamed from: p */
                Object f10048p;

                public C8054a(InterfaceC2717e interfaceC2717e) {
                    super(interfaceC2717e);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final Object invokeSuspend(Object obj) {
                    this.f10046n = obj;
                    this.f10047o |= Integer.MIN_VALUE;
                    return C8053a.this.mo2556b(null, this);
                }
            }

            public C8053a(InterfaceC7385f interfaceC7385f, AbstractC2246y abstractC2246y, boolean z8, InterfaceC6123l interfaceC6123l) {
                this.f10042n = interfaceC7385f;
                this.f10043o = abstractC2246y;
                this.f10044p = z8;
                this.f10045q = interfaceC6123l;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
            
                if (r8.mo2556b(r9, r0) == r1) goto L22;
             */
            @Override // p425t7.InterfaceC7385f
            /* JADX INFO: renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object mo2556b(java.lang.Object r8, p205W6.InterfaceC2717e r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof p173T1.AbstractC2420k.a.C8053a.C8054a
                    if (r0 == 0) goto L13
                    r0 = r9
                    T1.k$a$a$a r0 = (p173T1.AbstractC2420k.a.C8053a.C8054a) r0
                    int r1 = r0.f10047o
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f10047o = r1
                    goto L18
                L13:
                    T1.k$a$a$a r0 = new T1.k$a$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f10046n
                    java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                    int r2 = r0.f10047o
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    p160R6.AbstractC2284p.m10703b(r9)
                    goto L63
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    java.lang.Object r8 = r0.f10048p
                    t7.f r8 = (p425t7.InterfaceC7385f) r8
                    p160R6.AbstractC2284p.m10703b(r9)
                    goto L57
                L3c:
                    p160R6.AbstractC2284p.m10703b(r9)
                    t7.f r9 = r7.f10042n
                    java.util.Set r8 = (java.util.Set) r8
                    R1.y r8 = r7.f10043o
                    boolean r2 = r7.f10044p
                    f7.l r5 = r7.f10045q
                    r0.f10048p = r9
                    r0.f10047o = r4
                    java.lang.Object r8 = p200W1.AbstractC2666b.m12587e(r8, r4, r2, r5, r0)
                    if (r8 != r1) goto L54
                    goto L62
                L54:
                    r6 = r9
                    r9 = r8
                    r8 = r6
                L57:
                    r2 = 0
                    r0.f10048p = r2
                    r0.f10047o = r3
                    java.lang.Object r8 = r8.mo2556b(r9, r0)
                    if (r8 != r1) goto L63
                L62:
                    return r1
                L63:
                    R6.A r8 = p160R6.C2267A.f9604a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: p173T1.AbstractC2420k.a.C8053a.mo2556b(java.lang.Object, W6.e):java.lang.Object");
            }
        }

        public a(InterfaceC7384e interfaceC7384e, AbstractC2246y abstractC2246y, boolean z8, InterfaceC6123l interfaceC6123l) {
            this.f10038n = interfaceC7384e;
            this.f10039o = abstractC2246y;
            this.f10040p = z8;
            this.f10041q = interfaceC6123l;
        }

        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            Object objMo11351a = this.f10038n.mo11351a(new C8053a(interfaceC7385f, this.f10039o, this.f10040p, this.f10041q), interfaceC2717e);
            return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7384e m11350a(AbstractC2246y abstractC2246y, boolean z8, String[] strArr, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(abstractC2246y, "db");
        AbstractC6232n.m31003e(strArr, "tableNames");
        AbstractC6232n.m31003e(interfaceC6123l, "block");
        return new a(AbstractC7386g.m34739h(abstractC2246y.m10592u().m21672k((String[]) Arrays.copyOf(strArr, strArr.length), true)), abstractC2246y, z8, interfaceC6123l);
    }
}
