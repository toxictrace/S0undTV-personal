package p248b1;

import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p226Z0.C3003S;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: b1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4234e {

    /* JADX INFO: renamed from: a */
    private final C4233d f19879a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3010Z f19880b;

    /* JADX INFO: renamed from: c */
    private final int f19881c;

    /* JADX INFO: renamed from: d */
    private final int f19882d;

    /* JADX INFO: renamed from: e */
    private final long f19883e;

    /* JADX INFO: renamed from: f */
    private final boolean f19884f;

    /* JADX INFO: renamed from: g */
    private int f19885g;

    /* JADX INFO: renamed from: h */
    private int f19886h;

    /* JADX INFO: renamed from: i */
    private int f19887i;

    /* JADX INFO: renamed from: j */
    private int f19888j;

    /* JADX INFO: renamed from: k */
    private int f19889k;

    /* JADX INFO: renamed from: l */
    private int f19890l;

    /* JADX INFO: renamed from: m */
    private long f19891m;

    /* JADX INFO: renamed from: n */
    private long[] f19892n;

    /* JADX INFO: renamed from: o */
    private int[] f19893o;

    public C4234e(int i8, C4233d c4233d, InterfaceC3010Z interfaceC3010Z, boolean z8) {
        this.f19879a = c4233d;
        this.f19884f = z8;
        int iM22229c = c4233d.m22229c();
        boolean z9 = true;
        if (iM22229c != 1 && iM22229c != 2) {
            z9 = false;
        }
        AbstractC1315o.m5650d(z9);
        this.f19881c = m22230d(i8, iM22229c == 2 ? 1667497984 : 1651965952);
        this.f19883e = c4233d.m22228b();
        this.f19880b = interfaceC3010Z;
        this.f19882d = iM22229c == 2 ? m22230d(i8, 1650720768) : -1;
        this.f19891m = -1L;
        this.f19892n = new long[512];
        this.f19893o = new int[512];
        this.f19885g = c4233d.f19876e;
    }

    /* JADX INFO: renamed from: d */
    private static int m22230d(int i8, int i9) {
        return (((i8 % 10) + 48) << 8) | ((i8 / 10) + 48) | i9;
    }

    /* JADX INFO: renamed from: e */
    private long m22231e(int i8) {
        return (this.f19883e * ((long) i8)) / ((long) this.f19885g);
    }

    /* JADX INFO: renamed from: h */
    private C3003S m22232h(int i8) {
        return new C3003S(((long) this.f19893o[i8]) * m22237g(), this.f19892n[i8]);
    }

    /* JADX INFO: renamed from: a */
    public void m22233a() {
        this.f19888j++;
    }

    /* JADX INFO: renamed from: b */
    public void m22234b(long j8, boolean z8) {
        if (this.f19891m == -1) {
            this.f19891m = j8;
        }
        if (z8 || this.f19884f) {
            if (this.f19890l == this.f19893o.length) {
                long[] jArr = this.f19892n;
                this.f19892n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.f19893o;
                this.f19893o = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.f19892n;
            int i8 = this.f19890l;
            jArr2[i8] = j8;
            this.f19893o[i8] = this.f19889k;
            this.f19890l = i8 + 1;
        }
        this.f19889k++;
    }

    /* JADX INFO: renamed from: c */
    public void m22235c() {
        int i8;
        this.f19892n = Arrays.copyOf(this.f19892n, this.f19890l);
        this.f19893o = Arrays.copyOf(this.f19893o, this.f19890l);
        if (!this.f19884f || this.f19879a.f19878g == 0 || (i8 = this.f19890l) <= 0) {
            return;
        }
        this.f19885g = i8;
    }

    /* JADX INFO: renamed from: f */
    public long m22236f() {
        return m22231e(this.f19888j);
    }

    /* JADX INFO: renamed from: g */
    public long m22237g() {
        return m22231e(1);
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC3002Q.a m22238i(long j8) {
        if (this.f19890l == 0) {
            return new InterfaceC3002Q.a(new C3003S(0L, this.f19891m));
        }
        int iM22237g = (int) (j8 / m22237g());
        int iM390g = AbstractC0144e0.m390g(this.f19893o, iM22237g, true, true);
        if (this.f19893o[iM390g] == iM22237g) {
            return new InterfaceC3002Q.a(m22232h(iM390g));
        }
        C3003S c3003sM22232h = m22232h(iM390g);
        int i8 = iM390g + 1;
        return i8 < this.f19892n.length ? new InterfaceC3002Q.a(c3003sM22232h, m22232h(i8)) : new InterfaceC3002Q.a(c3003sM22232h);
    }

    /* JADX INFO: renamed from: j */
    public boolean m22239j(int i8) {
        return this.f19881c == i8 || this.f19882d == i8;
    }

    /* JADX INFO: renamed from: k */
    public boolean m22240k() {
        return this.f19884f || Arrays.binarySearch(this.f19893o, this.f19888j) >= 0;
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
    /* JADX INFO: renamed from: l */
    public boolean m22241l(InterfaceC3033t interfaceC3033t) {
        int i8 = this.f19887i;
        int iMo9805g = i8 - this.f19880b.mo9805g(interfaceC3033t, i8, false);
        this.f19887i = iMo9805g;
        boolean z8 = iMo9805g == 0;
        if (z8) {
            if (this.f19886h > 0) {
                this.f19880b.mo9804f(m22236f(), m22240k() ? 1 : 0, this.f19886h, 0, null);
            }
            m22233a();
        }
        return z8;
    }

    /* JADX INFO: renamed from: m */
    public void m22242m(int i8) {
        this.f19886h = i8;
        this.f19887i = i8;
    }

    /* JADX INFO: renamed from: n */
    public void m22243n(long j8) {
        if (this.f19890l == 0) {
            this.f19888j = 0;
        } else {
            this.f19888j = this.f19893o[AbstractC0144e0.m393h(this.f19892n, j8, true, true)];
        }
    }
}
