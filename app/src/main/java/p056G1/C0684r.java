package p056G1;

import java.util.Collections;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0151i;
import p010B0.C0118I;
import p019C0.AbstractC0235h;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7879n;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0684r implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final C0658H f2864a;

    /* JADX INFO: renamed from: b */
    private final String f2865b;

    /* JADX INFO: renamed from: c */
    private String f2866c;

    /* JADX INFO: renamed from: d */
    private InterfaceC3010Z f2867d;

    /* JADX INFO: renamed from: e */
    private a f2868e;

    /* JADX INFO: renamed from: f */
    private boolean f2869f;

    /* JADX INFO: renamed from: m */
    private long f2876m;

    /* JADX INFO: renamed from: g */
    private final boolean[] f2870g = new boolean[3];

    /* JADX INFO: renamed from: h */
    private final C0690x f2871h = new C0690x(32, 128);

    /* JADX INFO: renamed from: i */
    private final C0690x f2872i = new C0690x(33, 128);

    /* JADX INFO: renamed from: j */
    private final C0690x f2873j = new C0690x(34, 128);

    /* JADX INFO: renamed from: k */
    private final C0690x f2874k = new C0690x(39, 128);

    /* JADX INFO: renamed from: l */
    private final C0690x f2875l = new C0690x(40, 128);

    /* JADX INFO: renamed from: n */
    private long f2877n = -9223372036854775807L;

    /* JADX INFO: renamed from: o */
    private final C0118I f2878o = new C0118I();

    /* JADX INFO: renamed from: G1.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC3010Z f2879a;

        /* JADX INFO: renamed from: b */
        private long f2880b;

        /* JADX INFO: renamed from: c */
        private boolean f2881c;

        /* JADX INFO: renamed from: d */
        private int f2882d;

        /* JADX INFO: renamed from: e */
        private long f2883e;

        /* JADX INFO: renamed from: f */
        private boolean f2884f;

        /* JADX INFO: renamed from: g */
        private boolean f2885g;

        /* JADX INFO: renamed from: h */
        private boolean f2886h;

        /* JADX INFO: renamed from: i */
        private boolean f2887i;

        /* JADX INFO: renamed from: j */
        private boolean f2888j;

        /* JADX INFO: renamed from: k */
        private long f2889k;

        /* JADX INFO: renamed from: l */
        private long f2890l;

        /* JADX INFO: renamed from: m */
        private boolean f2891m;

        public a(InterfaceC3010Z interfaceC3010Z) {
            this.f2879a = interfaceC3010Z;
        }

        /* JADX INFO: renamed from: b */
        private static boolean m3090b(int i8) {
            return (32 <= i8 && i8 <= 35) || i8 == 39;
        }

        /* JADX INFO: renamed from: c */
        private static boolean m3091c(int i8) {
            return i8 < 32 || i8 == 40;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: d */
        private void m3092d(int i8) {
            long j8 = this.f2890l;
            if (j8 != -9223372036854775807L) {
                long j9 = this.f2880b;
                long j10 = this.f2889k;
                if (j9 == j10) {
                    return;
                }
                int i9 = (int) (j9 - j10);
                this.f2879a.mo9804f(j8, this.f2891m ? 1 : 0, i9, i8, null);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m3093a(long j8, int i8, boolean z8) {
            if (this.f2888j && this.f2885g) {
                this.f2891m = this.f2881c;
                this.f2888j = false;
            } else if (this.f2886h || this.f2885g) {
                if (z8 && this.f2887i) {
                    m3092d(i8 + ((int) (j8 - this.f2880b)));
                }
                this.f2889k = this.f2880b;
                this.f2890l = this.f2883e;
                this.f2891m = this.f2881c;
                this.f2887i = true;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m3094e(byte[] bArr, int i8, int i9) {
            if (this.f2884f) {
                int i10 = this.f2882d;
                int i11 = (i8 + 2) - i10;
                if (i11 >= i9) {
                    this.f2882d = i10 + (i9 - i8);
                } else {
                    this.f2885g = (bArr[i11] & 128) != 0;
                    this.f2884f = false;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m3095f() {
            this.f2884f = false;
            this.f2885g = false;
            this.f2886h = false;
            this.f2887i = false;
            this.f2888j = false;
        }

        /* JADX INFO: renamed from: g */
        public void m3096g(long j8, int i8, int i9, long j9, boolean z8) {
            this.f2885g = false;
            this.f2886h = false;
            this.f2883e = j9;
            this.f2882d = 0;
            this.f2880b = j8;
            if (!m3091c(i9)) {
                if (this.f2887i && !this.f2888j) {
                    if (z8) {
                        m3092d(i8);
                    }
                    this.f2887i = false;
                }
                if (m3090b(i9)) {
                    this.f2886h = !this.f2888j;
                    this.f2888j = true;
                }
            }
            boolean z9 = i9 >= 16 && i9 <= 21;
            this.f2881c = z9;
            this.f2884f = z9 || i9 <= 9;
        }
    }

    public C0684r(C0658H c0658h, String str) {
        this.f2864a = c0658h;
        this.f2865b = str;
    }

    /* JADX INFO: renamed from: g */
    private void m3085g() {
        AbstractC1315o.m5662p(this.f2867d);
        AbstractC0144e0.m396i(this.f2868e);
    }

    /* JADX INFO: renamed from: h */
    private void m3086h(long j8, int i8, int i9, long j9) {
        this.f2868e.m3093a(j8, i8, this.f2869f);
        if (!this.f2869f) {
            this.f2871h.m3132b(i9);
            this.f2872i.m3132b(i9);
            this.f2873j.m3132b(i9);
            if (this.f2871h.m3133c() && this.f2872i.m3133c() && this.f2873j.m3133c()) {
                C7889x c7889xM3088j = m3088j(this.f2866c, this.f2871h, this.f2872i, this.f2873j, this.f2865b);
                this.f2867d.mo9917c(c7889xM3088j);
                AbstractC1315o.m5667u(c7889xM3088j.f34895s != -1);
                this.f2864a.m2955f(c7889xM3088j.f34895s);
                this.f2869f = true;
            }
        }
        if (this.f2874k.m3132b(i9)) {
            C0690x c0690x = this.f2874k;
            this.f2878o.m176g0(this.f2874k.f2968d, AbstractC0235h.m884M(c0690x.f2968d, c0690x.f2969e));
            this.f2878o.m180j0(5);
            this.f2864a.m2952c(j9, this.f2878o);
        }
        if (this.f2875l.m3132b(i9)) {
            C0690x c0690x2 = this.f2875l;
            this.f2878o.m176g0(this.f2875l.f2968d, AbstractC0235h.m884M(c0690x2.f2968d, c0690x2.f2969e));
            this.f2878o.m180j0(5);
            this.f2864a.m2952c(j9, this.f2878o);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m3087i(byte[] bArr, int i8, int i9) {
        this.f2868e.m3094e(bArr, i8, i9);
        if (!this.f2869f) {
            this.f2871h.m3131a(bArr, i8, i9);
            this.f2872i.m3131a(bArr, i8, i9);
            this.f2873j.m3131a(bArr, i8, i9);
        }
        this.f2874k.m3131a(bArr, i8, i9);
        this.f2875l.m3131a(bArr, i8, i9);
    }

    /* JADX INFO: renamed from: j */
    private static C7889x m3088j(String str, C0690x c0690x, C0690x c0690x2, C0690x c0690x3, String str2) {
        int i8 = c0690x.f2969e;
        byte[] bArr = new byte[c0690x2.f2969e + i8 + c0690x3.f2969e];
        System.arraycopy(c0690x.f2968d, 0, bArr, 0, i8);
        System.arraycopy(c0690x2.f2968d, 0, bArr, c0690x.f2969e, c0690x2.f2969e);
        System.arraycopy(c0690x3.f2968d, 0, bArr, c0690x.f2969e + c0690x2.f2969e, c0690x3.f2969e);
        AbstractC0235h.h hVarM906v = AbstractC0235h.m906v(c0690x2.f2968d, 3, c0690x2.f2969e, null);
        AbstractC0235h.c cVar = hVarM906v.f795c;
        return new C7889x.b().m37125p0(str).m37112c0(str2).m37095G0("video/hevc").m37110a0(cVar != null ? AbstractC0151i.m482j(cVar.f769a, cVar.f770b, cVar.f771c, cVar.f772d, cVar.f773e, cVar.f774f) : null).m37103O0(hVarM906v.f800h).m37123n0(hVarM906v.f801i).m37117h0(hVarM906v.f802j).m37116g0(hVarM906v.f803k).m37111b0(new C7879n.b().m36998d(hVarM906v.f806n).m36997c(hVarM906v.f807o).m36999e(hVarM906v.f808p).m37001g(hVarM906v.f797e + 8).m36996b(hVarM906v.f798f + 8).m36995a()).m37090B0(hVarM906v.f804l).m37131v0(hVarM906v.f805m).m37132w0(hVarM906v.f794b + 1).m37126q0(Collections.singletonList(bArr)).m37104U();
    }

    /* JADX INFO: renamed from: k */
    private void m3089k(long j8, int i8, int i9, long j9) {
        this.f2868e.m3096g(j8, i8, i9, j9, this.f2869f);
        if (!this.f2869f) {
            this.f2871h.m3135e(i9);
            this.f2872i.m3135e(i9);
            this.f2873j.m3135e(i9);
        }
        this.f2874k.m3135e(i9);
        this.f2875l.m3135e(i9);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        int i8;
        m3085g();
        while (c0118i.m167b() > 0) {
            int iM177h = c0118i.m177h();
            int iM182l = c0118i.m182l();
            byte[] bArrM175g = c0118i.m175g();
            this.f2876m += (long) c0118i.m167b();
            this.f2867d.mo9803e(c0118i, c0118i.m167b());
            while (iM177h < iM182l) {
                int iM889e = AbstractC0235h.m889e(bArrM175g, iM177h, iM182l, this.f2870g);
                if (iM889e == iM182l) {
                    m3087i(bArrM175g, iM177h, iM182l);
                    return;
                }
                int iM893i = AbstractC0235h.m893i(bArrM175g, iM889e);
                if (iM889e <= 0 || bArrM175g[iM889e - 1] != 0) {
                    i8 = 3;
                } else {
                    iM889e--;
                    i8 = 4;
                }
                int i9 = iM889e;
                int i10 = i8;
                int i11 = i9 - iM177h;
                if (i11 > 0) {
                    m3087i(bArrM175g, iM177h, i9);
                }
                int i12 = iM182l - i9;
                long j8 = this.f2876m - ((long) i12);
                m3086h(j8, i12, i11 < 0 ? -i11 : 0, this.f2877n);
                m3089k(j8, i12, iM893i, this.f2877n);
                iM177h = i9 + i10;
            }
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2876m = 0L;
        this.f2877n = -9223372036854775807L;
        AbstractC0235h.m887c(this.f2870g);
        this.f2871h.m3134d();
        this.f2872i.m3134d();
        this.f2873j.m3134d();
        this.f2874k.m3134d();
        this.f2875l.m3134d();
        this.f2864a.m2951b();
        a aVar = this.f2868e;
        if (aVar != null) {
            aVar.m3095f();
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo3008c() {
        AbstractC0679m.m3053b(this);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: d */
    public void mo3009d() {
        m3085g();
        this.f2864a.m2954e();
        m3086h(this.f2876m, 0, 0, this.f2877n);
        m3089k(this.f2876m, 0, 48, this.f2877n);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: e */
    public void mo3010e(long j8, int i8) {
        this.f2877n = j8;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2866c = dVar.m2993b();
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 2);
        this.f2867d = interfaceC3010ZMo9799v;
        this.f2868e = new a(interfaceC3010ZMo9799v);
        this.f2864a.m2953d(interfaceC3034u, dVar);
    }
}
