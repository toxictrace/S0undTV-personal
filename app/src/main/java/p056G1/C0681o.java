package p056G1;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p019C0.AbstractC0235h;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0681o implements InterfaceC0680n {

    /* JADX INFO: renamed from: r */
    private static final double[] f2763r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    private String f2764a;

    /* JADX INFO: renamed from: b */
    private InterfaceC3010Z f2765b;

    /* JADX INFO: renamed from: c */
    private final C0666P f2766c;

    /* JADX INFO: renamed from: d */
    private final String f2767d;

    /* JADX INFO: renamed from: e */
    private final C0118I f2768e;

    /* JADX INFO: renamed from: f */
    private final C0690x f2769f;

    /* JADX INFO: renamed from: g */
    private final boolean[] f2770g;

    /* JADX INFO: renamed from: h */
    private final a f2771h;

    /* JADX INFO: renamed from: i */
    private long f2772i;

    /* JADX INFO: renamed from: j */
    private boolean f2773j;

    /* JADX INFO: renamed from: k */
    private boolean f2774k;

    /* JADX INFO: renamed from: l */
    private long f2775l;

    /* JADX INFO: renamed from: m */
    private long f2776m;

    /* JADX INFO: renamed from: n */
    private long f2777n;

    /* JADX INFO: renamed from: o */
    private long f2778o;

    /* JADX INFO: renamed from: p */
    private boolean f2779p;

    /* JADX INFO: renamed from: q */
    private boolean f2780q;

    /* JADX INFO: renamed from: G1.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: e */
        private static final byte[] f2781e = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f2782a;

        /* JADX INFO: renamed from: b */
        public int f2783b;

        /* JADX INFO: renamed from: c */
        public int f2784c;

        /* JADX INFO: renamed from: d */
        public byte[] f2785d;

        public a(int i8) {
            this.f2785d = new byte[i8];
        }

        /* JADX INFO: renamed from: a */
        public void m3055a(byte[] bArr, int i8, int i9) {
            if (this.f2782a) {
                int i10 = i9 - i8;
                byte[] bArr2 = this.f2785d;
                int length = bArr2.length;
                int i11 = this.f2783b;
                if (length < i11 + i10) {
                    this.f2785d = Arrays.copyOf(bArr2, (i11 + i10) * 2);
                }
                System.arraycopy(bArr, i8, this.f2785d, this.f2783b, i10);
                this.f2783b += i10;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m3056b(int i8, int i9) {
            if (this.f2782a) {
                int i10 = this.f2783b - i9;
                this.f2783b = i10;
                if (this.f2784c != 0 || i8 != 181) {
                    this.f2782a = false;
                    return true;
                }
                this.f2784c = i10;
            } else if (i8 == 179) {
                this.f2782a = true;
            }
            byte[] bArr = f2781e;
            m3055a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m3057c() {
            this.f2782a = false;
            this.f2783b = 0;
            this.f2784c = 0;
        }
    }

    public C0681o(String str) {
        this(null, str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b  */
    /* JADX WARN: Code duplicated, block: B:20:0x009c  */
    /* JADX INFO: renamed from: g */
    private static Pair m3054g(a aVar, String str, String str2) {
        float f9;
        int i8;
        float f10;
        int i9;
        long j8;
        double[] dArr;
        double d9;
        int i10;
        int i11;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f2785d, aVar.f2783b);
        int i12 = bArrCopyOf[4] & 255;
        byte b9 = bArrCopyOf[5];
        int i13 = (i12 << 4) | ((b9 & 255) >> 4);
        int i14 = ((b9 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i15 = (bArrCopyOf[7] & 240) >> 4;
        if (i15 == 2) {
            f9 = i14 * 4;
            i8 = i13 * 3;
        } else {
            if (i15 != 3) {
                if (i15 != 4) {
                    f10 = 1.0f;
                } else {
                    f9 = i14 * 121;
                    i8 = i13 * 100;
                }
                C7889x c7889xM37104U = new C7889x.b().m37125p0(str).m37112c0(str2).m37095G0("video/mpeg2").m37103O0(i13).m37123n0(i14).m37090B0(f10).m37126q0(Collections.singletonList(bArrCopyOf)).m37104U();
                i9 = (bArrCopyOf[7] & 15) - 1;
                if (i9 >= 0) {
                    dArr = f2763r;
                    if (i9 < dArr.length) {
                        d9 = dArr[i9];
                        byte b10 = bArrCopyOf[aVar.f2784c + 9];
                        i10 = (b10 & 96) >> 5;
                        i11 = b10 & 31;
                        if (i10 != i11) {
                            d9 *= (((double) i10) + 1.0d) / ((double) (i11 + 1));
                        }
                        j8 = (long) (1000000.0d / d9);
                    } else {
                        j8 = 0;
                    }
                } else {
                    j8 = 0;
                }
                return Pair.create(c7889xM37104U, Long.valueOf(j8));
            }
            f9 = i14 * 16;
            i8 = i13 * 9;
        }
        f10 = f9 / i8;
        C7889x c7889xM37104U2 = new C7889x.b().m37125p0(str).m37112c0(str2).m37095G0("video/mpeg2").m37103O0(i13).m37123n0(i14).m37090B0(f10).m37126q0(Collections.singletonList(bArrCopyOf)).m37104U();
        i9 = (bArrCopyOf[7] & 15) - 1;
        if (i9 >= 0) {
            dArr = f2763r;
            if (i9 < dArr.length) {
                d9 = dArr[i9];
                byte b11 = bArrCopyOf[aVar.f2784c + 9];
                i10 = (b11 & 96) >> 5;
                i11 = b11 & 31;
                if (i10 != i11) {
                    d9 *= (((double) i10) + 1.0d) / ((double) (i11 + 1));
                }
                j8 = (long) (1000000.0d / d9);
            } else {
                j8 = 0;
            }
        } else {
            j8 = 0;
        }
        return Pair.create(c7889xM37104U2, Long.valueOf(j8));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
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
    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        boolean z8;
        int i8;
        AbstractC1315o.m5662p(this.f2765b);
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        byte[] bArrM175g = c0118i.m175g();
        this.f2772i += (long) c0118i.m167b();
        this.f2765b.mo9803e(c0118i, c0118i.m167b());
        while (true) {
            int iM889e = AbstractC0235h.m889e(bArrM175g, iM177h, iM182l, this.f2770g);
            if (iM889e == iM182l) {
                break;
            }
            int i9 = iM889e + 3;
            int i10 = c0118i.m175g()[i9] & 255;
            int i11 = iM889e - iM177h;
            if (!this.f2774k) {
                if (i11 > 0) {
                    this.f2771h.m3055a(bArrM175g, iM177h, iM889e);
                }
                if (this.f2771h.m3056b(i10, i11 < 0 ? -i11 : 0)) {
                    Pair pairM3054g = m3054g(this.f2771h, (String) AbstractC1315o.m5662p(this.f2764a), this.f2767d);
                    this.f2765b.mo9917c((C7889x) pairM3054g.first);
                    this.f2775l = ((Long) pairM3054g.second).longValue();
                    this.f2774k = true;
                }
            }
            C0690x c0690x = this.f2769f;
            if (c0690x != null) {
                if (i11 > 0) {
                    c0690x.m3131a(bArrM175g, iM177h, iM889e);
                    i8 = 0;
                } else {
                    i8 = -i11;
                }
                if (this.f2769f.m3132b(i8)) {
                    C0690x c0690x2 = this.f2769f;
                    ((C0118I) AbstractC0144e0.m396i(this.f2768e)).m176g0(this.f2769f.f2968d, AbstractC0235h.m884M(c0690x2.f2968d, c0690x2.f2969e));
                    ((C0666P) AbstractC0144e0.m396i(this.f2766c)).m3000b(this.f2778o, this.f2768e);
                }
                if (i10 == 178 && c0118i.m175g()[iM889e + 2] == 1) {
                    this.f2769f.m3135e(i10);
                }
            }
            if (i10 == 0 || i10 == 179) {
                int i12 = iM182l - iM889e;
                if (this.f2780q && this.f2774k) {
                    long j8 = this.f2778o;
                    if (j8 != -9223372036854775807L) {
                        this.f2765b.mo9804f(j8, this.f2779p ? 1 : 0, ((int) (this.f2772i - this.f2777n)) - i12, i12, null);
                    }
                }
                if (!this.f2773j || this.f2780q) {
                    this.f2777n = this.f2772i - ((long) i12);
                    long j9 = this.f2776m;
                    if (j9 == -9223372036854775807L) {
                        long j10 = this.f2778o;
                        j9 = j10 != -9223372036854775807L ? j10 + this.f2775l : -9223372036854775807L;
                    }
                    this.f2778o = j9;
                    this.f2779p = false;
                    this.f2776m = -9223372036854775807L;
                    z8 = true;
                    this.f2773j = true;
                } else {
                    z8 = true;
                }
                this.f2780q = i10 == 0 ? z8 : false;
            } else {
                if (i10 == 184) {
                    this.f2779p = true;
                }
                iM182l = iM182l;
            }
            iM182l = iM182l;
            iM177h = i9;
        }
        if (!this.f2774k) {
            this.f2771h.m3055a(bArrM175g, iM177h, iM182l);
        }
        C0690x c0690x3 = this.f2769f;
        if (c0690x3 != null) {
            c0690x3.m3131a(bArrM175g, iM177h, iM182l);
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        AbstractC0235h.m887c(this.f2770g);
        this.f2771h.m3057c();
        C0690x c0690x = this.f2769f;
        if (c0690x != null) {
            c0690x.m3134d();
        }
        this.f2772i = 0L;
        this.f2773j = false;
        this.f2776m = -9223372036854775807L;
        this.f2778o = -9223372036854775807L;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo3008c() {
        AbstractC0679m.m3053b(this);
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
    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: d */
    public void mo3009d() {
        AbstractC1315o.m5662p(this.f2765b);
        long j8 = this.f2778o;
        if (j8 != -9223372036854775807L) {
            boolean z8 = this.f2779p;
            this.f2765b.mo9804f(j8, z8 ? 1 : 0, (int) (this.f2772i - this.f2777n), 0, null);
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: e */
    public void mo3010e(long j8, int i8) {
        this.f2776m = j8;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2764a = dVar.m2993b();
        this.f2765b = interfaceC3034u.mo9799v(dVar.m2994c(), 2);
        C0666P c0666p = this.f2766c;
        if (c0666p != null) {
            c0666p.m3001c(interfaceC3034u, dVar);
        }
    }

    C0681o(C0666P c0666p, String str) {
        this.f2766c = c0666p;
        this.f2767d = str;
        this.f2770g = new boolean[4];
        this.f2771h = new a(128);
        if (c0666p != null) {
            this.f2769f = new C0690x(178, 128);
            this.f2768e = new C0118I();
        } else {
            this.f2769f = null;
            this.f2768e = null;
        }
        this.f2776m = -9223372036854775807L;
        this.f2778o = -9223372036854775807L;
    }
}
