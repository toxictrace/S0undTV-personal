package p056G1;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0151i;
import p010B0.C0118I;
import p019C0.AbstractC0235h;
import p019C0.C0238k;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;
import p463y0.C7879n;
import p463y0.C7889x;

/* JADX INFO: renamed from: G1.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0683q implements InterfaceC0680n {

    /* JADX INFO: renamed from: a */
    private final C0658H f2813a;

    /* JADX INFO: renamed from: b */
    private final boolean f2814b;

    /* JADX INFO: renamed from: c */
    private final boolean f2815c;

    /* JADX INFO: renamed from: d */
    private final String f2816d;

    /* JADX INFO: renamed from: h */
    private long f2820h;

    /* JADX INFO: renamed from: j */
    private String f2822j;

    /* JADX INFO: renamed from: k */
    private InterfaceC3010Z f2823k;

    /* JADX INFO: renamed from: l */
    private b f2824l;

    /* JADX INFO: renamed from: m */
    private boolean f2825m;

    /* JADX INFO: renamed from: o */
    private boolean f2827o;

    /* JADX INFO: renamed from: i */
    private final boolean[] f2821i = new boolean[3];

    /* JADX INFO: renamed from: e */
    private final C0690x f2817e = new C0690x(7, 128);

    /* JADX INFO: renamed from: f */
    private final C0690x f2818f = new C0690x(8, 128);

    /* JADX INFO: renamed from: g */
    private final C0690x f2819g = new C0690x(6, 128);

    /* JADX INFO: renamed from: n */
    private long f2826n = -9223372036854775807L;

    /* JADX INFO: renamed from: p */
    private final C0118I f2828p = new C0118I();

    /* JADX INFO: renamed from: G1.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC3010Z f2829a;

        /* JADX INFO: renamed from: b */
        private final boolean f2830b;

        /* JADX INFO: renamed from: c */
        private final boolean f2831c;

        /* JADX INFO: renamed from: d */
        private final SparseArray f2832d = new SparseArray();

        /* JADX INFO: renamed from: e */
        private final SparseArray f2833e = new SparseArray();

        /* JADX INFO: renamed from: f */
        private final C0238k f2834f;

        /* JADX INFO: renamed from: g */
        private byte[] f2835g;

        /* JADX INFO: renamed from: h */
        private int f2836h;

        /* JADX INFO: renamed from: i */
        private int f2837i;

        /* JADX INFO: renamed from: j */
        private long f2838j;

        /* JADX INFO: renamed from: k */
        private boolean f2839k;

        /* JADX INFO: renamed from: l */
        private long f2840l;

        /* JADX INFO: renamed from: m */
        private a f2841m;

        /* JADX INFO: renamed from: n */
        private a f2842n;

        /* JADX INFO: renamed from: o */
        private boolean f2843o;

        /* JADX INFO: renamed from: p */
        private long f2844p;

        /* JADX INFO: renamed from: q */
        private long f2845q;

        /* JADX INFO: renamed from: r */
        private boolean f2846r;

        /* JADX INFO: renamed from: s */
        private boolean f2847s;

        /* JADX INFO: renamed from: G1.q$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class a {

            /* JADX INFO: renamed from: a */
            private boolean f2848a;

            /* JADX INFO: renamed from: b */
            private boolean f2849b;

            /* JADX INFO: renamed from: c */
            private AbstractC0235h.m f2850c;

            /* JADX INFO: renamed from: d */
            private int f2851d;

            /* JADX INFO: renamed from: e */
            private int f2852e;

            /* JADX INFO: renamed from: f */
            private int f2853f;

            /* JADX INFO: renamed from: g */
            private int f2854g;

            /* JADX INFO: renamed from: h */
            private boolean f2855h;

            /* JADX INFO: renamed from: i */
            private boolean f2856i;

            /* JADX INFO: renamed from: j */
            private boolean f2857j;

            /* JADX INFO: renamed from: k */
            private boolean f2858k;

            /* JADX INFO: renamed from: l */
            private int f2859l;

            /* JADX INFO: renamed from: m */
            private int f2860m;

            /* JADX INFO: renamed from: n */
            private int f2861n;

            /* JADX INFO: renamed from: o */
            private int f2862o;

            /* JADX INFO: renamed from: p */
            private int f2863p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public boolean m3080c(a aVar) {
                int i8;
                int i9;
                int i10;
                boolean z8;
                if (!this.f2848a) {
                    return false;
                }
                if (!aVar.f2848a) {
                    return true;
                }
                AbstractC0235h.m mVar = (AbstractC0235h.m) AbstractC1315o.m5662p(this.f2850c);
                AbstractC0235h.m mVar2 = (AbstractC0235h.m) AbstractC1315o.m5662p(aVar.f2850c);
                return (this.f2853f == aVar.f2853f && this.f2854g == aVar.f2854g && this.f2855h == aVar.f2855h && (!this.f2856i || !aVar.f2856i || this.f2857j == aVar.f2857j) && (((i8 = this.f2851d) == (i9 = aVar.f2851d) || (i8 != 0 && i9 != 0)) && (((i10 = mVar.f835n) != 0 || mVar2.f835n != 0 || (this.f2860m == aVar.f2860m && this.f2861n == aVar.f2861n)) && ((i10 != 1 || mVar2.f835n != 1 || (this.f2862o == aVar.f2862o && this.f2863p == aVar.f2863p)) && (z8 = this.f2858k) == aVar.f2858k && (!z8 || this.f2859l == aVar.f2859l))))) ? false : true;
            }

            /* JADX INFO: renamed from: b */
            public void m3081b() {
                this.f2849b = false;
                this.f2848a = false;
            }

            /* JADX INFO: renamed from: d */
            public boolean m3082d() {
                if (!this.f2849b) {
                    return false;
                }
                int i8 = this.f2852e;
                return i8 == 7 || i8 == 2;
            }

            /* JADX INFO: renamed from: e */
            public void m3083e(AbstractC0235h.m mVar, int i8, int i9, int i10, int i11, boolean z8, boolean z9, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16) {
                this.f2850c = mVar;
                this.f2851d = i8;
                this.f2852e = i9;
                this.f2853f = i10;
                this.f2854g = i11;
                this.f2855h = z8;
                this.f2856i = z9;
                this.f2857j = z10;
                this.f2858k = z11;
                this.f2859l = i12;
                this.f2860m = i13;
                this.f2861n = i14;
                this.f2862o = i15;
                this.f2863p = i16;
                this.f2848a = true;
                this.f2849b = true;
            }

            /* JADX INFO: renamed from: f */
            public void m3084f(int i8) {
                this.f2852e = i8;
                this.f2849b = true;
            }
        }

        public b(InterfaceC3010Z interfaceC3010Z, boolean z8, boolean z9) {
            this.f2829a = interfaceC3010Z;
            this.f2830b = z8;
            this.f2831c = z9;
            this.f2841m = new a();
            this.f2842n = new a();
            byte[] bArr = new byte[128];
            this.f2835g = bArr;
            this.f2834f = new C0238k(bArr, 0, 0);
            m3077g();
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
        private void m3070d(int i8) {
            long j8 = this.f2845q;
            if (j8 != -9223372036854775807L) {
                long j9 = this.f2838j;
                long j10 = this.f2844p;
                if (j9 == j10) {
                    return;
                }
                int i9 = (int) (j9 - j10);
                this.f2829a.mo9804f(j8, this.f2846r ? 1 : 0, i9, i8, null);
            }
        }

        /* JADX INFO: renamed from: h */
        private void m3071h() {
            boolean zM3082d = this.f2830b ? this.f2842n.m3082d() : this.f2847s;
            boolean z8 = this.f2846r;
            int i8 = this.f2837i;
            boolean z9 = true;
            if (i8 != 5 && (!zM3082d || i8 != 1)) {
                z9 = false;
            }
            this.f2846r = z8 | z9;
        }

        /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x0109  */
        /* JADX WARN: Code duplicated, block: B:54:0x010c  */
        /* JADX WARN: Code duplicated, block: B:56:0x0110  */
        /* JADX WARN: Code duplicated, block: B:59:0x011a  */
        /* JADX WARN: Code duplicated, block: B:60:0x0123  */
        /* JADX WARN: Code duplicated, block: B:63:0x0129  */
        /* JADX WARN: Code duplicated, block: B:66:0x0134  */
        /* JADX WARN: Code duplicated, block: B:76:0x0161  */
        /* JADX INFO: renamed from: a */
        public void m3072a(byte[] bArr, int i8, int i9) {
            boolean z8;
            boolean z9;
            boolean zM940e;
            boolean z10;
            int iM943i;
            int i10;
            int i11;
            int iM942h;
            int i12;
            int iM942h2;
            int iM941f;
            if (this.f2839k) {
                int i13 = i9 - i8;
                byte[] bArr2 = this.f2835g;
                int length = bArr2.length;
                int i14 = this.f2836h;
                if (length < i14 + i13) {
                    this.f2835g = Arrays.copyOf(bArr2, (i14 + i13) * 2);
                }
                System.arraycopy(bArr, i8, this.f2835g, this.f2836h, i13);
                int i15 = this.f2836h + i13;
                this.f2836h = i15;
                this.f2834f.m944j(this.f2835g, 0, i15);
                if (this.f2834f.m938c(8)) {
                    this.f2834f.m945l();
                    int iM941f2 = this.f2834f.m941f(2);
                    this.f2834f.m946m(5);
                    if (this.f2834f.m939d()) {
                        this.f2834f.m943i();
                        if (this.f2834f.m939d()) {
                            int iM943i2 = this.f2834f.m943i();
                            if (!this.f2831c) {
                                this.f2839k = false;
                                this.f2842n.m3084f(iM943i2);
                                return;
                            }
                            if (this.f2834f.m939d()) {
                                int iM943i3 = this.f2834f.m943i();
                                if (this.f2833e.indexOfKey(iM943i3) < 0) {
                                    this.f2839k = false;
                                    return;
                                }
                                AbstractC0235h.l lVar = (AbstractC0235h.l) this.f2833e.get(iM943i3);
                                AbstractC0235h.m mVar = (AbstractC0235h.m) this.f2832d.get(lVar.f820b);
                                if (mVar.f832k) {
                                    if (!this.f2834f.m938c(2)) {
                                        return;
                                    } else {
                                        this.f2834f.m946m(2);
                                    }
                                }
                                if (this.f2834f.m938c(mVar.f834m)) {
                                    int iM941f3 = this.f2834f.m941f(mVar.f834m);
                                    if (!mVar.f833l) {
                                        if (this.f2834f.m938c(1)) {
                                            boolean zM940e2 = this.f2834f.m940e();
                                            if (!zM940e2) {
                                                z8 = zM940e2;
                                                z9 = false;
                                            } else {
                                                if (!this.f2834f.m938c(1)) {
                                                    return;
                                                }
                                                z8 = zM940e2;
                                                z9 = true;
                                                zM940e = this.f2834f.m940e();
                                            }
                                            if (this.f2837i == 5) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                iM943i = 0;
                                            } else if (!this.f2834f.m939d()) {
                                                return;
                                            } else {
                                                iM943i = this.f2834f.m943i();
                                            }
                                            i10 = mVar.f835n;
                                            if (i10 != 0) {
                                                if (this.f2834f.m938c(mVar.f836o)) {
                                                    iM941f = this.f2834f.m941f(mVar.f836o);
                                                    if (lVar.f821c || z8) {
                                                        i11 = iM941f;
                                                        iM942h = 0;
                                                    } else {
                                                        if (!this.f2834f.m939d()) {
                                                            return;
                                                        }
                                                        iM942h = this.f2834f.m942h();
                                                        i11 = iM941f;
                                                        i12 = 0;
                                                    }
                                                    iM942h2 = i12;
                                                    this.f2842n.m3083e(mVar, iM941f2, iM943i2, iM941f3, iM943i3, z8, z9, zM940e, z10, iM943i, i11, iM942h, i12, iM942h2);
                                                    this.f2839k = false;
                                                }
                                                return;
                                            }
                                            if (i10 == 1 || mVar.f837p) {
                                                i11 = 0;
                                                iM942h = 0;
                                            } else {
                                                if (!this.f2834f.m939d()) {
                                                    return;
                                                }
                                                int iM942h3 = this.f2834f.m942h();
                                                if (!lVar.f821c || z8) {
                                                    i12 = iM942h3;
                                                    i11 = 0;
                                                    iM942h = 0;
                                                    iM942h2 = 0;
                                                } else {
                                                    if (!this.f2834f.m939d()) {
                                                        return;
                                                    }
                                                    iM942h2 = this.f2834f.m942h();
                                                    i12 = iM942h3;
                                                    i11 = 0;
                                                    iM942h = 0;
                                                }
                                            }
                                            this.f2842n.m3083e(mVar, iM941f2, iM943i2, iM941f3, iM943i3, z8, z9, zM940e, z10, iM943i, i11, iM942h, i12, iM942h2);
                                            this.f2839k = false;
                                            i12 = iM942h;
                                            iM942h2 = i12;
                                            this.f2842n.m3083e(mVar, iM941f2, iM943i2, iM941f3, iM943i3, z8, z9, zM940e, z10, iM943i, i11, iM942h, i12, iM942h2);
                                            this.f2839k = false;
                                        }
                                        return;
                                    }
                                    z8 = false;
                                    z9 = false;
                                    zM940e = z9;
                                    if (this.f2837i == 5) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        iM943i = 0;
                                    } else if (!this.f2834f.m939d()) {
                                        return;
                                    } else {
                                        iM943i = this.f2834f.m943i();
                                    }
                                    i10 = mVar.f835n;
                                    if (i10 != 0) {
                                        if (i10 == 1) {
                                        }
                                        i11 = 0;
                                        iM942h = 0;
                                    } else {
                                        if (this.f2834f.m938c(mVar.f836o)) {
                                            return;
                                        }
                                        iM941f = this.f2834f.m941f(mVar.f836o);
                                        if (lVar.f821c) {
                                        }
                                        i11 = iM941f;
                                        iM942h = 0;
                                    }
                                    i12 = iM942h;
                                    iM942h2 = i12;
                                    this.f2842n.m3083e(mVar, iM941f2, iM943i2, iM941f3, iM943i3, z8, z9, zM940e, z10, iM943i, i11, iM942h, i12, iM942h2);
                                    this.f2839k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m3073b(long j8, int i8, boolean z8) {
            if (this.f2837i == 9 || (this.f2831c && this.f2842n.m3080c(this.f2841m))) {
                if (z8 && this.f2843o) {
                    m3070d(i8 + ((int) (j8 - this.f2838j)));
                }
                this.f2844p = this.f2838j;
                this.f2845q = this.f2840l;
                this.f2846r = false;
                this.f2843o = true;
            }
            m3071h();
            this.f2837i = 24;
            return this.f2846r;
        }

        /* JADX INFO: renamed from: c */
        public boolean m3074c() {
            return this.f2831c;
        }

        /* JADX INFO: renamed from: e */
        public void m3075e(AbstractC0235h.l lVar) {
            this.f2833e.append(lVar.f819a, lVar);
        }

        /* JADX INFO: renamed from: f */
        public void m3076f(AbstractC0235h.m mVar) {
            this.f2832d.append(mVar.f825d, mVar);
        }

        /* JADX INFO: renamed from: g */
        public void m3077g() {
            this.f2839k = false;
            this.f2843o = false;
            this.f2842n.m3081b();
        }

        /* JADX INFO: renamed from: i */
        public void m3078i(long j8, int i8, long j9, boolean z8) {
            this.f2837i = i8;
            this.f2840l = j9;
            this.f2838j = j8;
            this.f2847s = z8;
            if (!this.f2830b || i8 != 1) {
                if (!this.f2831c) {
                    return;
                }
                if (i8 != 5 && i8 != 1 && i8 != 2) {
                    return;
                }
            }
            a aVar = this.f2841m;
            this.f2841m = this.f2842n;
            this.f2842n = aVar;
            aVar.m3081b();
            this.f2836h = 0;
            this.f2839k = true;
        }
    }

    public C0683q(C0658H c0658h, boolean z8, boolean z9, String str) {
        this.f2813a = c0658h;
        this.f2814b = z8;
        this.f2815c = z9;
        this.f2816d = str;
    }

    /* JADX INFO: renamed from: g */
    private void m3066g() {
        AbstractC1315o.m5662p(this.f2823k);
        AbstractC0144e0.m396i(this.f2824l);
    }

    /* JADX INFO: renamed from: h */
    private void m3067h(long j8, int i8, int i9, long j9) {
        if (!this.f2825m || this.f2824l.m3074c()) {
            this.f2817e.m3132b(i9);
            this.f2818f.m3132b(i9);
            if (this.f2825m) {
                if (this.f2817e.m3133c()) {
                    C0690x c0690x = this.f2817e;
                    AbstractC0235h.m mVarM875D = AbstractC0235h.m875D(c0690x.f2968d, 3, c0690x.f2969e);
                    this.f2813a.m2955f(mVarM875D.f841t);
                    this.f2824l.m3076f(mVarM875D);
                    this.f2817e.m3134d();
                } else if (this.f2818f.m3133c()) {
                    C0690x c0690x2 = this.f2818f;
                    this.f2824l.m3075e(AbstractC0235h.m873B(c0690x2.f2968d, 3, c0690x2.f2969e));
                    this.f2818f.m3134d();
                }
            } else if (this.f2817e.m3133c() && this.f2818f.m3133c()) {
                ArrayList arrayList = new ArrayList();
                C0690x c0690x3 = this.f2817e;
                arrayList.add(Arrays.copyOf(c0690x3.f2968d, c0690x3.f2969e));
                C0690x c0690x4 = this.f2818f;
                arrayList.add(Arrays.copyOf(c0690x4.f2968d, c0690x4.f2969e));
                C0690x c0690x5 = this.f2817e;
                AbstractC0235h.m mVarM875D2 = AbstractC0235h.m875D(c0690x5.f2968d, 3, c0690x5.f2969e);
                C0690x c0690x6 = this.f2818f;
                AbstractC0235h.l lVarM873B = AbstractC0235h.m873B(c0690x6.f2968d, 3, c0690x6.f2969e);
                this.f2823k.mo9917c(new C7889x.b().m37125p0(this.f2822j).m37112c0(this.f2816d).m37095G0("video/avc").m37110a0(AbstractC0151i.m480h(mVarM875D2.f822a, mVarM875D2.f823b, mVarM875D2.f824c)).m37103O0(mVarM875D2.f827f).m37123n0(mVarM875D2.f828g).m37111b0(new C7879n.b().m36998d(mVarM875D2.f838q).m36997c(mVarM875D2.f839r).m36999e(mVarM875D2.f840s).m37001g(mVarM875D2.f830i + 8).m36996b(mVarM875D2.f831j + 8).m36995a()).m37090B0(mVarM875D2.f829h).m37126q0(arrayList).m37131v0(mVarM875D2.f841t).m37104U());
                this.f2825m = true;
                this.f2813a.m2955f(mVarM875D2.f841t);
                this.f2824l.m3076f(mVarM875D2);
                this.f2824l.m3075e(lVarM873B);
                this.f2817e.m3134d();
                this.f2818f.m3134d();
            }
        }
        if (this.f2819g.m3132b(i9)) {
            C0690x c0690x7 = this.f2819g;
            this.f2828p.m176g0(this.f2819g.f2968d, AbstractC0235h.m884M(c0690x7.f2968d, c0690x7.f2969e));
            this.f2828p.m179i0(4);
            this.f2813a.m2952c(j9, this.f2828p);
        }
        if (this.f2824l.m3073b(j8, i8, this.f2825m)) {
            this.f2827o = false;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m3068i(byte[] bArr, int i8, int i9) {
        if (!this.f2825m || this.f2824l.m3074c()) {
            this.f2817e.m3131a(bArr, i8, i9);
            this.f2818f.m3131a(bArr, i8, i9);
        }
        this.f2819g.m3131a(bArr, i8, i9);
        this.f2824l.m3072a(bArr, i8, i9);
    }

    /* JADX INFO: renamed from: j */
    private void m3069j(long j8, int i8, long j9) {
        if (!this.f2825m || this.f2824l.m3074c()) {
            this.f2817e.m3135e(i8);
            this.f2818f.m3135e(i8);
        }
        this.f2819g.m3135e(i8);
        this.f2824l.m3078i(j8, i8, j9, this.f2827o);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: a */
    public void mo3006a(C0118I c0118i) {
        int i8;
        m3066g();
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        byte[] bArrM175g = c0118i.m175g();
        this.f2820h += (long) c0118i.m167b();
        this.f2823k.mo9803e(c0118i, c0118i.m167b());
        while (true) {
            int iM889e = AbstractC0235h.m889e(bArrM175g, iM177h, iM182l, this.f2821i);
            if (iM889e == iM182l) {
                m3068i(bArrM175g, iM177h, iM182l);
                return;
            }
            int iM895k = AbstractC0235h.m895k(bArrM175g, iM889e);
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
                m3068i(bArrM175g, iM177h, i9);
            }
            int i12 = iM182l - i9;
            long j8 = this.f2820h - ((long) i12);
            m3067h(j8, i12, i11 < 0 ? -i11 : 0, this.f2826n);
            m3069j(j8, iM895k, this.f2826n);
            iM177h = i9 + i10;
        }
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: b */
    public void mo3007b() {
        this.f2820h = 0L;
        this.f2827o = false;
        this.f2826n = -9223372036854775807L;
        AbstractC0235h.m887c(this.f2821i);
        this.f2817e.m3134d();
        this.f2818f.m3134d();
        this.f2819g.m3134d();
        this.f2813a.m2951b();
        b bVar = this.f2824l;
        if (bVar != null) {
            bVar.m3077g();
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
        m3066g();
        this.f2813a.m2954e();
        m3067h(this.f2820h, 0, 0, this.f2826n);
        m3069j(this.f2820h, 9, this.f2826n);
        m3067h(this.f2820h, 0, 0, this.f2826n);
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: e */
    public void mo3010e(long j8, int i8) {
        this.f2826n = j8;
        this.f2827o |= (i8 & 2) != 0;
    }

    @Override // p056G1.InterfaceC0680n
    /* JADX INFO: renamed from: f */
    public void mo3011f(InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        dVar.m2992a();
        this.f2822j = dVar.m2993b();
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(dVar.m2994c(), 2);
        this.f2823k = interfaceC3010ZMo9799v;
        this.f2824l = new b(interfaceC3010ZMo9799v, this.f2814b, this.f2815c);
        this.f2813a.m2953d(interfaceC3034u, dVar);
    }
}
