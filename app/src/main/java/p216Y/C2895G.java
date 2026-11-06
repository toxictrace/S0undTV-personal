package p216Y;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;
import p416s7.AbstractC7278j;
import p416s7.C7279k;
import p416s7.C7286r;
import p416s7.InterfaceC7275g;

/* JADX INFO: renamed from: Y.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2895G {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7001O f11986a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6127p f11987b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7275g f11988c;

    /* JADX INFO: renamed from: d */
    private final C2906b f11989d;

    /* JADX INFO: renamed from: Y.G$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6123l f11990o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C2895G f11991p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC6127p f11992q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC6123l interfaceC6123l, C2895G c2895g, InterfaceC6127p interfaceC6127p) {
            super(1);
            this.f11990o = interfaceC6123l;
            this.f11991p = c2895g;
            this.f11992q = interfaceC6127p;
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m13491b((Throwable) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: b */
        public final void m13491b(Throwable th) {
            C2267A c2267a;
            this.f11990o.mo103a(th);
            this.f11991p.f11988c.mo34196g(th);
            do {
                Object objM34260f = C7279k.m34260f(this.f11991p.f11988c.mo34193d());
                if (objM34260f != null) {
                    this.f11992q.invoke(objM34260f, th);
                    c2267a = C2267A.f9604a;
                } else {
                    c2267a = null;
                }
            } while (c2267a != null);
        }
    }

    /* JADX INFO: renamed from: Y.G$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f11993n;

        /* JADX INFO: renamed from: o */
        int f11994o;

        b(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C2895G.this.new b(interfaceC2717e);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0051 A[PHI: r1 r6
          0x0051: PHI (r1v1 f7.p) = (r1v2 f7.p), (r1v4 f7.p) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
          0x0051: PHI (r6v5 java.lang.Object) = (r6v12 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = p214X6.AbstractC2870b.m13422e()
                int r1 = r5.f11994o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p160R6.AbstractC2284p.m10703b(r6)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f11993n
                f7.p r1 = (p295f7.InterfaceC6127p) r1
                p160R6.AbstractC2284p.m10703b(r6)
                goto L51
            L22:
                p160R6.AbstractC2284p.m10703b(r6)
                Y.G r6 = p216Y.C2895G.this
                Y.b r6 = p216Y.C2895G.m13488c(r6)
                int r6 = r6.m13509b()
                if (r6 <= 0) goto L6c
            L31:
                Y.G r6 = p216Y.C2895G.this
                q7.O r6 = p216Y.C2895G.m13489d(r6)
                p398q7.AbstractC7003P.m33199e(r6)
                Y.G r6 = p216Y.C2895G.this
                f7.p r1 = p216Y.C2895G.m13486a(r6)
                Y.G r6 = p216Y.C2895G.this
                s7.g r6 = p216Y.C2895G.m13487b(r6)
                r5.f11993n = r1
                r5.f11994o = r3
                java.lang.Object r6 = r6.mo34195f(r5)
                if (r6 != r0) goto L51
                goto L5c
            L51:
                r4 = 0
                r5.f11993n = r4
                r5.f11994o = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                Y.G r6 = p216Y.C2895G.this
                Y.b r6 = p216Y.C2895G.m13488c(r6)
                int r6 = r6.m13508a()
                if (r6 != 0) goto L31
                R6.A r6 = p160R6.C2267A.f9604a
                return r6
            L6c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p216Y.C2895G.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public C2895G(InterfaceC7001O interfaceC7001O, InterfaceC6123l interfaceC6123l, InterfaceC6127p interfaceC6127p, InterfaceC6127p interfaceC6127p2) {
        AbstractC6232n.m31003e(interfaceC7001O, "scope");
        AbstractC6232n.m31003e(interfaceC6123l, "onComplete");
        AbstractC6232n.m31003e(interfaceC6127p, "onUndeliveredElement");
        AbstractC6232n.m31003e(interfaceC6127p2, "consumeMessage");
        this.f11986a = interfaceC7001O;
        this.f11987b = interfaceC6127p2;
        this.f11988c = AbstractC7278j.m34254b(Integer.MAX_VALUE, null, null, 6, null);
        this.f11989d = new C2906b(0);
        InterfaceC6976B0 interfaceC6976B0 = (InterfaceC6976B0) interfaceC7001O.mo33193h().mo10367c(InterfaceC6976B0.f30661l);
        if (interfaceC6976B0 != null) {
            interfaceC6976B0.mo33051y0(new a(interfaceC6123l, this, interfaceC6127p));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m13490e(Object obj) throws Throwable {
        Object objMo34205t = this.f11988c.mo34205t(obj);
        if (objMo34205t instanceof C7279k.a) {
            Throwable thM34259e = C7279k.m34259e(objMo34205t);
            if (thM34259e != null) {
                throw thM34259e;
            }
            throw new C7286r("Channel was closed normally");
        }
        if (!C7279k.m34263i(objMo34205t)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f11989d.m13510c() == 0) {
            AbstractC7052k.m33295d(this.f11986a, null, null, new b(null), 3, null);
        }
    }
}
