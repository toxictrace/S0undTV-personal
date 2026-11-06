package p056G1;

import java.util.Arrays;
import java.util.Collections;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p010B0.C0118I;
import p019C0.AbstractC0235h;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0682p implements InterfaceC0680n {

    /* JADX INFO: renamed from: m */
    private static final float[] f2786m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    private final C0666P f2787a;

    /* JADX INFO: renamed from: b */
    private final String f2788b;

    /* JADX INFO: renamed from: c */
    private final C0118I f2789c;

    /* JADX INFO: renamed from: f */
    private final C0690x f2792f;

    /* JADX INFO: renamed from: g */
    private b f2793g;

    /* JADX INFO: renamed from: h */
    private long f2794h;

    /* JADX INFO: renamed from: i */
    private String f2795i;

    /* JADX INFO: renamed from: j */
    private InterfaceC3010Z f2796j;

    /* JADX INFO: renamed from: k */
    private boolean f2797k;

    /* JADX INFO: renamed from: d */
    private final boolean[] f2790d = new boolean[4];

    /* JADX INFO: renamed from: e */
    private final a f2791e = new a(128);

    /* JADX INFO: renamed from: l */
    private long f2798l = -9223372036854775807L;

    /* JADX INFO: renamed from: G1.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: f */
        private static final byte[] f2799f = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f2800a;

        /* JADX INFO: renamed from: b */
        private int f2801b;

        /* JADX INFO: renamed from: c */
        public int f2802c;

        /* JADX INFO: renamed from: d */
        public int f2803d;

        /* JADX INFO: renamed from: e */
        public byte[] f2804e;

        public a(int i8) {
            this.f2804e = new byte[i8];
        }

        /* JADX INFO: renamed from: a */
        public void m3059a(byte[] bArr, int i8, int i9) {
            if (this.f2800a) {
                int i10 = i9 - i8;
                byte[] bArr2 = this.f2804e;
                int length = bArr2.length;
                int i11 = this.f2802c;
                if (length < i11 + i10) {
                    this.f2804e = Arrays.copyOf(bArr2, (i11 + i10) * 2);
                }
                System.arraycopy(bArr, i8, this.f2804e, this.f2802c, i10);
                this.f2802c += i10;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m3060b(int i8, int i9) {
            int i10 = this.f2801b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i8 == 179 || i8 == 181) {
                                this.f2802c -= i9;
                                this.f2800a = false;
                                return true;
                            }
                        } else if ((i8 & 240) != 32) {
                            AbstractC0172u.m613h("H263Reader", "Unexpected start code value");
                            m3061c();
                        } else {
                            this.f2803d = this.f2802c;
                            this.f2801b = 4;
                        }
                    } else if (i8 > 31) {
                        AbstractC0172u.m613h("H263Reader", "Unexpected start code value");
                        m3061c();
                    } else {
                        this.f2801b = 3;
                    }
                } else if (i8 != 181) {
                    AbstractC0172u.m613h("H263Reader", "Unexpected start code value");
                    m3061c();
                } else {
                    this.f2801b = 2;
                }
            } else if (i8 == 176) {
                this.f2801b = 1;
                this.f2800a = true;
            }
            byte[] bArr = f2799f;
            m3059a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m3061c() {
            this.f2800a = false;
            this.f2802c = 0;
            this.f2801b = 0;
        }
    }

    /* JADX INFO: renamed from: G1.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC3010Z f2805a;

        /* JADX INFO: renamed from: b */
        private boolean f2806b;

        /* JADX INFO: renamed from: c */
        private boolean f2807c;

        /* JADX INFO: renamed from: d */
        private boolean f2808d;

        /* JADX INFO: renamed from: e */
        private int f2809e;

        /* JADX INFO: renamed from: f */
        private int f2810f;

        /* JADX INFO: renamed from: g */
        private long f2811g;

        /* JADX INFO: renamed from: h */
        private long f2812h;

        public b(InterfaceC3010Z interfaceC3010Z) {
            this.f2805a = interfaceC3010Z;
        }

        /* JADX INFO: renamed from: a */
        public void m3062a(byte[] bArr, int i8, int i9) {
            if (this.f2807c) {
                int i10 = this.f2810f;
                int i11 = (i8 + 1) - i10;
                if (i11 >= i9) {
                    this.f2810f = i10 + (i9 - i8);
                } else {
                    this.f2808d = ((bArr[i11] & 192) >> 6) == 0;
                    this.f2807c = false;
                }
            }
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
        /* JADX INFO: renamed from: b */
        public void m3063b(long j8, int i8, boolean z8) {
            AbstractC1315o.m5667u(this.f2812h != -9223372036854775807L);
            if (this.f2809e == 182 && z8 && this.f2806b) {
                this.f2805a.mo9804f(this.f2812h, this.f2808d ? 1 : 0, (int) (j8 - this.f2811g), i8, null);
            }
            if (this.f2809e != 179) {
                this.f2811g = j8;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m3064c(int i8, long j8) {
            this.f2809e = i8;
            this.f2808d = false;
            this.f2806b = i8 == 182 || i8 == 179;
            this.f2807c = i8 == 182;
            this.f2810f = 0;
            this.f2812h = j8;
        }

        /* JADX INFO: renamed from: d */
        public void m3065d() {
            this.f2806b = false;
            this.f2807c = false;
            this.f2808d = false;
            this.f2809e = -1;
        }
    }

    C0682p(C0666P c0666p, String str) {
        this.f2787a = c0666p;
        this.f2788b = str;
        if (c0666p != null) {
            this.f2792f = new C0690x(178, 128);
            this.f2789c = new C0118I();
        } else {
            this.f2792f = null;
            this.f2789c = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static C7889x m3058g(a aVar, int i8, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f2804e, aVar.f2802c);
        C0115F c0115f = new C0115F(bArrCopyOf);
        c0115f.m126s(i8);
        c0115f.m126s(4);
        c0115f.m124q();
        c0115f.m125r(8);
        if (c0115f.m114g()) {
            c0115f.m125r(4);
            c0115f.m125r(3);
        }
        int iM115h = c0115f.m115h(4);
        float f9 = 1.0f;
        if (iM115h == 15) {
            int iM115h2 = c0115f.m115h(8);
            int iM115h3 = c0115f.m115h(8);
            if (iM115h3 == 0) {
                AbstractC0172u.m613h("H263Reader", "Invalid aspect ratio");
            } else {
                f9 = iM115h2 / iM115h3;
            }
        } else {
            float[] fArr = f2786m;
            if (iM115h < fArr.length) {
                f9 = fArr[iM115h];
            } else {
                AbstractC0172u.m613h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (c0115f.m114g()) {
            c0115f.m125r(2);
            c0115f.m125r(1);
            if (c0115f.m114g()) {
                c0115f.m125r(15);
                c0115f.m124q();
                c0115f.m125r(15);
                c0115f.m124q();
                c0115f.m125r(15);
                c0115f.m124q();
                c0115f.m125r(3);
                c0115f.m125r(11);
                c0115f.m124q();
                c0115f.m125r(15);
                c0115f.m124q();
            }
        }
        if (c0115f.m115h(2) != 0) {
            AbstractC0172u.m613h("H263Reader", "Unhandled video object layer shape");
        }
        c0115f.m124q();
        int iM115h4 = c0115f.m115h(16);
        c0115f.m124q();
        if (c0115f.m114g()) {
            if (iM115h4 == 0) {
                AbstractC0172u.m613h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i9 = 0;
                for (int i10 = iM115h4 - 1; i10 > 0; i10 >>= 1) {
                    i9++;
                }
                c0115f.m125r(i9);
            }
        }
        c0115f.m124q();
        int iM115h5 = c0115f.m115h(13);
        c0115f.m124q();
        int iM115h6 = c0115f.m115h(13);
        c0115f.m124q();
        c0115f.m124q();
        return new C7889x.b().m37125p0(str).m37112c0(str2).m37095G0("video/mp4v-es").m37103O0(iM115h5).m37123n0(iM115h6).m37090B0(f9).m37126q0(Collections.singletonList(bArrCopyOf)).m37104U();
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        AbstractC1315o.m5662p(this.f2793g);
        AbstractC1315o.m5662p(this.f2796j);
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        byte[] bArrM175g = c0118i.m175g();
        this.f2794h += (long) c0118i.m167b();
        this.f2796j.mo9803e(c0118i, c0118i.m167b());
        while (true) {
            int iM889e = AbstractC0235h.m889e(bArrM175g, iM177h, iM182l, this.f2790d);
            if (iM889e == iM182l) {
                break;
            }
            int i8 = iM889e + 3;
            int i9 = c0118i.m175g()[i8] & 255;
            int i10 = iM889e - iM177h;
            int i11 = 0;
            if (!this.f2797k) {
                if (i10 > 0) {
                    this.f2791e.m3059a(bArrM175g, iM177h, iM889e);
                }
                if (this.f2791e.m3060b(i9, i10 < 0 ? -i10 : 0)) {
                    InterfaceC3010Z interfaceC3010Z = this.f2796j;
                    a aVar = this.f2791e;
                    interfaceC3010Z.mo9917c(m3058g(aVar, aVar.f2803d, (String) AbstractC1315o.m5662p(this.f2795i), this.f2788b));
                    this.f2797k = true;
                }
            }
            this.f2793g.m3062a(bArrM175g, iM177h, iM889e);
            C0690x c0690x = this.f2792f;
            if (c0690x != null) {
                if (i10 > 0) {
                    c0690x.m3131a(bArrM175g, iM177h, iM889e);
                } else {
                    i11 = -i10;
                }
                if (this.f2792f.m3132b(i11)) {
                    C0690x c0690x2 = this.f2792f;
                    ((C0118I) AbstractC0144e0.m396i(this.f2789c)).m176g0(this.f2792f.f2968d, AbstractC0235h.m884M(c0690x2.f2968d, c0690x2.f2969e));
                    ((C0666P) AbstractC0144e0.m396i(this.f2787a)).m3000b(this.f2798l, this.f2789c);
                }
                if (i9 == 178 && c0118i.m175g()[iM889e + 2] == 1) {
                    this.f2792f.m3135e(i9);
                }
            }
            int i12 = iM182l - iM889e;
            this.f2793g.m3063b(this.f2794h - ((long) i12), i12, this.f2797k);
            this.f2793g.m3064c(i9, this.f2798l);
            iM177h = i8;
        }
        if (!this.f2797k) {
            this.f2791e.m3059a(bArrM175g, iM177h, iM182l);
        }
        this.f2793g.m3062a(bArrM175g, iM177h, iM182l);
        C0690x c0690x3 = this.f2792f;
        if (c0690x3 != null) {
            c0690x3.m3131a(bArrM175g, iM177h, iM182l);
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        AbstractC0235h.m887c(this.f2790d);
        this.f2791e.m3061c();
        b bVar = this.f2793g;
        if (bVar != null) {
            bVar.m3065d();
        }
        C0690x c0690x = this.f2792f;
        if (c0690x != null) {
            c0690x.m3134d();
        }
        this.f2794h = 0L;
        this.f2798l = -9223372036854775807L;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo3008c() {
        AbstractC0679m.m3053b(this);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: d */
    public void mo3009d() {
        AbstractC1315o.m5662p(this.f2793g);
        this.f2793g.m3063b(this.f2794h, 0, this.f2797k);
        this.f2793g.m3065d();
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: e */
    public void mo3010e(long j8, int i8) {
        this.f2798l = j8;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2795i = dVar.m2993b();
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 2);
        this.f2796j = interfaceC3010ZMo9799v;
        this.f2793g = new b(interfaceC3010ZMo9799v);
        C0666P c0666p = this.f2787a;
        if (c0666p != null) {
            c0666p.m3001c(interfaceC3034u, dVar);
        }
    }
}
