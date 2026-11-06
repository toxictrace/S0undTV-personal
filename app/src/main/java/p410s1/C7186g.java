package p410s1;

import android.net.Uri;
import java.io.EOFException;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1316p;
import p113M4.AbstractC1608d;
import p131O4.AbstractC1798h;
import p226Z0.AbstractC2998M;
import p226Z0.AbstractC3031r;
import p226Z0.AbstractC3037x;
import p226Z0.C2994I;
import p226Z0.C2996K;
import p226Z0.C3000O;
import p226Z0.C3029p;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p364n1.C6696i;
import p364n1.C6700m;
import p364n1.C6702o;
import p446w1.InterfaceC7679t;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: s1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7186g implements InterfaceC3032s {

    /* JADX INFO: renamed from: w */
    public static final InterfaceC3038y f31270w = new InterfaceC3038y() { // from class: s1.d
        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC3038y mo2924a(InterfaceC7679t.a aVar) {
            return AbstractC3037x.m14014d(this, aVar);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC3038y mo2925b(int i8) {
            return AbstractC3037x.m14012b(this, i8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: c */
        public final InterfaceC3032s[] mo2926c() {
            return C7186g.m33919i();
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: d */
        public /* synthetic */ InterfaceC3038y mo2927d(boolean z8) {
            return AbstractC3037x.m14013c(this, z8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: e */
        public /* synthetic */ InterfaceC3032s[] mo2928e(Uri uri, Map map) {
            return AbstractC3037x.m14011a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: x */
    private static final C6696i.a f31271x = new C6696i.a() { // from class: s1.e
        @Override // p364n1.C6696i.a
        /* JADX INFO: renamed from: a */
        public final boolean mo32196a(int i8, int i9, int i10, int i11, int i12) {
            return C7186g.m33920j(i8, i9, i10, i11, i12);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f31272a;

    /* JADX INFO: renamed from: b */
    private final long f31273b;

    /* JADX INFO: renamed from: c */
    private final C0118I f31274c;

    /* JADX INFO: renamed from: d */
    private final AbstractC2998M.a f31275d;

    /* JADX INFO: renamed from: e */
    private final C2994I f31276e;

    /* JADX INFO: renamed from: f */
    private final C2996K f31277f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC3010Z f31278g;

    /* JADX INFO: renamed from: h */
    private InterfaceC3034u f31279h;

    /* JADX INFO: renamed from: i */
    private InterfaceC3010Z f31280i;

    /* JADX INFO: renamed from: j */
    private InterfaceC3010Z f31281j;

    /* JADX INFO: renamed from: k */
    private int f31282k;

    /* JADX INFO: renamed from: l */
    private C7847E f31283l;

    /* JADX INFO: renamed from: m */
    private C7847E f31284m;

    /* JADX INFO: renamed from: n */
    private long f31285n;

    /* JADX INFO: renamed from: o */
    private long f31286o;

    /* JADX INFO: renamed from: p */
    private long f31287p;

    /* JADX INFO: renamed from: q */
    private long f31288q;

    /* JADX INFO: renamed from: r */
    private int f31289r;

    /* JADX INFO: renamed from: s */
    private InterfaceC7189j f31290s;

    /* JADX INFO: renamed from: t */
    private boolean f31291t;

    /* JADX INFO: renamed from: u */
    private boolean f31292u;

    /* JADX INFO: renamed from: v */
    private long f31293v;

    public C7186g() {
        this(0);
    }

    /* JADX INFO: renamed from: A */
    private boolean m33916A(InterfaceC7189j interfaceC7189j) {
        return (interfaceC7189j.mo3954c() || (this.f31272a & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    private boolean m33917B(InterfaceC3033t interfaceC3033t, boolean z8) throws Throwable {
        int iMo13830f;
        int i8;
        int iM13860j;
        C6696i.a aVar;
        interfaceC3033t.mo13833j();
        if (interfaceC3033t.getPosition() == 0) {
            int i9 = this.f31272a;
            boolean z9 = (i9 & 8) == 0;
            boolean z10 = (i9 & 16) != 0;
            if (z9) {
                aVar = z10 ? C6696i.f29410c : null;
            } else {
                aVar = f31271x;
            }
            C7847E c7847eM13846a = this.f31277f.m13846a(interfaceC3033t, aVar, 131072);
            this.f31283l = c7847eM13846a;
            if (c7847eM13846a != null) {
                this.f31276e.m13841e(c7847eM13846a);
            }
            iMo13830f = (int) interfaceC3033t.mo13830f();
            if (!z8) {
                interfaceC3033t.mo13834k(iMo13830f);
            }
            i8 = 0;
        } else {
            iMo13830f = 0;
            i8 = 0;
        }
        int i10 = i8;
        int i11 = i10;
        while (true) {
            if (m33933x(interfaceC3033t)) {
                if (i10 > 0) {
                    break;
                }
                m33932w();
                throw new EOFException();
            }
            this.f31274c.m179i0(0);
            int iM142C = this.f31274c.m142C();
            if ((i8 == 0 || m33929t(iM142C, i8)) && (iM13860j = AbstractC2998M.m13860j(iM142C)) != -1) {
                i10++;
                if (i10 != 1) {
                    if (i10 == 4) {
                        break;
                    }
                } else {
                    this.f31275d.m13864a(iM142C);
                    i8 = iM142C;
                }
                interfaceC3033t.mo13831g(iM13860j - 4);
            } else {
                int i12 = i11 + 1;
                if (i11 == 131072) {
                    if (z8) {
                        return false;
                    }
                    m33932w();
                    throw new EOFException();
                }
                if (z8) {
                    interfaceC3033t.mo13833j();
                    interfaceC3033t.mo13831g(iMo13830f + i12);
                } else {
                    interfaceC3033t.mo13834k(1);
                }
                i10 = 0;
                i11 = i12;
                i8 = 0;
            }
        }
        if (z8) {
            interfaceC3033t.mo13834k(iMo13830f + i11);
        } else {
            interfaceC3033t.mo13833j();
        }
        this.f31282k = i8;
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ InterfaceC3032s[] m33919i() {
        return new InterfaceC3032s[]{new C7186g()};
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m33920j(int i8, int i9, int i10, int i11, int i12) {
        if (i9 == 67 && i10 == 79 && i11 == 77 && (i12 == 77 || i8 == 2)) {
            return true;
        }
        if (i9 == 77 && i10 == 76 && i11 == 76) {
            return i12 == 84 || i8 == 2;
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private void m33921k() {
        AbstractC1315o.m5662p(this.f31280i);
        AbstractC0144e0.m396i(this.f31279h);
    }

    /* JADX INFO: renamed from: l */
    private long m33922l(long j8) {
        if (this.f31276e.m13840c()) {
            C2994I c2994i = this.f31276e;
            j8 = (j8 - ((long) c2994i.f12492a)) - ((long) c2994i.f12493b);
        }
        if (j8 >= 0) {
            return m33924n(j8);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: m */
    private InterfaceC7189j m33923m(InterfaceC3033t interfaceC3033t) {
        InterfaceC7189j interfaceC7189jM33931v = m33931v(interfaceC3033t);
        C7182c c7182cM33930u = m33930u(this.f31283l, interfaceC3033t.getPosition());
        if (this.f31291t) {
            return new InterfaceC7189j.a();
        }
        if (c7182cM33930u != null) {
            interfaceC7189jM33931v = c7182cM33930u;
        } else if (interfaceC7189jM33931v == null) {
            interfaceC7189jM33931v = m33926q(interfaceC3033t);
        }
        if ((this.f31272a & 4) != 0 && !interfaceC7189jM33931v.mo3954c()) {
            return new C7181b(interfaceC7189jM33931v.mo3957h(), interfaceC3033t.getPosition(), interfaceC7189jM33931v.mo33906a());
        }
        if ((interfaceC7189jM33931v instanceof C7180a) || !m33916A(interfaceC7189jM33931v)) {
            return interfaceC7189jM33931v;
        }
        long jMo3957h = interfaceC7189jM33931v.mo3957h();
        long jMo33906a = interfaceC7189jM33931v.mo33906a() != -1 ? interfaceC7189jM33931v.mo33906a() : interfaceC3033t.mo13826b();
        if (jMo3957h == -9223372036854775807L || jMo33906a == -1) {
            return m33926q(interfaceC3033t);
        }
        long jMo33907b = interfaceC7189jM33931v.mo33907b() != -1 ? interfaceC7189jM33931v.mo33907b() : 0L;
        int iM33940a = AbstractC7188i.m33940a(jMo33906a - jMo33907b, jMo3957h);
        return iM33940a == -2147483647 ? m33926q(interfaceC3033t) : new C7180a(jMo33906a, jMo33907b, iM33940a, -1, false, jMo3957h);
    }

    /* JADX INFO: renamed from: n */
    private long m33924n(long j8) {
        return this.f31285n + ((j8 * 1000000) / ((long) this.f31275d.f12525d));
    }

    /* JADX INFO: renamed from: p */
    private InterfaceC7189j m33925p(long j8, C7191l c7191l, long j9) {
        int i8;
        long jM33944a = c7191l.m33944a();
        if (jM33944a == -9223372036854775807L) {
            return null;
        }
        long j10 = c7191l.f31308c;
        if (j10 != -1) {
            j9 = j8 + j10;
            i8 = c7191l.f31306a.f12524c;
        } else {
            if (j9 == -1) {
                return null;
            }
            j10 = j9 - j8;
            i8 = c7191l.f31306a.f12524c;
        }
        long j11 = j10 - ((long) i8);
        int iM33940a = AbstractC7188i.m33940a(j11, jM33944a);
        if (iM33940a == -2147483647) {
            return null;
        }
        int iM8562e = AbstractC1798h.m8562e(AbstractC1608d.m7537b(j11, c7191l.f31307b, RoundingMode.HALF_UP));
        return new C7180a(j9, j8 + ((long) c7191l.f31306a.f12524c), iM33940a, iM8562e, false, jM33944a);
    }

    /* JADX INFO: renamed from: q */
    private InterfaceC7189j m33926q(InterfaceC3033t interfaceC3033t) {
        interfaceC3033t.mo13836p(this.f31274c.m175g(), 0, 4);
        this.f31274c.m179i0(0);
        this.f31275d.m13864a(this.f31274c.m142C());
        return new C7180a(interfaceC3033t.mo13826b(), interfaceC3033t.getPosition(), this.f31275d, (this.f31272a & 2) != 0);
    }

    /* JADX INFO: renamed from: r */
    private static long m33927r(C7847E c7847e) {
        C6702o c6702o;
        if (c7847e == null || (c6702o = (C6702o) c7847e.m36746h(C6702o.class, new InterfaceC1316p() { // from class: s1.f
            @Override // p086J4.InterfaceC1316p
            public final boolean apply(Object obj) {
                return ((C6702o) obj).f29415a.equals("TLEN");
            }
        })) == null) {
            return -9223372036854775807L;
        }
        return AbstractC0144e0.m365W0(Long.parseLong((String) c6702o.f29429d.get(0)));
    }

    /* JADX INFO: renamed from: s */
    private static int m33928s(C0118I c0118i, int i8) {
        if (c0118i.m182l() >= i8 + 4) {
            c0118i.m179i0(i8);
            int iM142C = c0118i.m142C();
            if (iM142C == 1483304551 || iM142C == 1231971951) {
                return iM142C;
            }
        }
        if (c0118i.m182l() < 40) {
            return 0;
        }
        c0118i.m179i0(36);
        return c0118i.m142C() == 1447187017 ? 1447187017 : 0;
    }

    /* JADX INFO: renamed from: t */
    private static boolean m33929t(int i8, long j8) {
        return ((long) (i8 & (-128000))) == (j8 & (-128000));
    }

    /* JADX INFO: renamed from: u */
    private static C7182c m33930u(C7847E c7847e, long j8) {
        C6700m c6700m;
        if (c7847e == null || (c6700m = (C6700m) c7847e.m36745g(C6700m.class)) == null) {
            return null;
        }
        return C7182c.m33914i(j8, c6700m, m33927r(c7847e));
    }

    /* JADX INFO: renamed from: v */
    private InterfaceC7189j m33931v(InterfaceC3033t interfaceC3033t) {
        int i8;
        int i9;
        C0118I c0118i = new C0118I(this.f31275d.f12524c);
        interfaceC3033t.mo13836p(c0118i.m175g(), 0, this.f31275d.f12524c);
        AbstractC2998M.a aVar = this.f31275d;
        int i10 = 21;
        if ((aVar.f12522a & 1) != 0) {
            if (aVar.f12526e != 1) {
                i10 = 36;
            }
        } else if (aVar.f12526e == 1) {
            i10 = 13;
        }
        int iM33928s = m33928s(c0118i, i10);
        if (iM33928s != 1231971951) {
            if (iM33928s == 1447187017) {
                C7190k c7190kM33941i = C7190k.m33941i(interfaceC3033t.mo13826b(), interfaceC3033t.getPosition(), this.f31275d, c0118i);
                interfaceC3033t.mo13834k(this.f31275d.f12524c);
                return c7190kM33941i;
            }
            if (iM33928s != 1483304551) {
                interfaceC3033t.mo13833j();
                return null;
            }
        }
        C7191l c7191lM33942c = C7191l.m33942c(this.f31275d, c0118i);
        if (!this.f31276e.m13840c() && (i8 = c7191lM33942c.f31310e) != -1 && (i9 = c7191lM33942c.f31311f) != -1) {
            C2994I c2994i = this.f31276e;
            c2994i.f12492a = i8;
            c2994i.f12493b = i9;
        }
        this.f31284m = c7191lM33942c.m33945b();
        long position = interfaceC3033t.getPosition();
        interfaceC3033t.mo13834k(this.f31275d.f12524c);
        return iM33928s == 1483304551 ? C7192m.m33946i(c7191lM33942c, position, interfaceC3033t.mo13826b()) : m33925p(position, c7191lM33942c, interfaceC3033t.mo13826b());
    }

    /* JADX INFO: renamed from: w */
    private void m33932w() {
        InterfaceC7189j interfaceC7189j = this.f31290s;
        if ((interfaceC7189j instanceof C7180a) && interfaceC7189j.mo3954c()) {
            long j8 = this.f31288q;
            if (j8 == -1 || j8 == this.f31290s.mo33906a()) {
                return;
            }
            this.f31290s = ((C7180a) this.f31290s).m33910p(this.f31288q);
            ((InterfaceC3034u) AbstractC1315o.m5662p(this.f31279h)).mo9797n(this.f31290s);
            ((InterfaceC3010Z) AbstractC1315o.m5662p(this.f31280i)).mo9915b(this.f31290s.mo3957h());
        }
    }

    /* JADX INFO: renamed from: x */
    private boolean m33933x(InterfaceC3033t interfaceC3033t) {
        InterfaceC7189j interfaceC7189j = this.f31290s;
        if (interfaceC7189j != null) {
            long jMo33906a = interfaceC7189j.mo33906a();
            if (jMo33906a != -1 && interfaceC3033t.mo13830f() > jMo33906a - 4) {
                return true;
            }
        }
        try {
            return !interfaceC3033t.mo13829e(this.f31274c.m175g(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: y */
    private int m33934y(InterfaceC3033t interfaceC3033t) throws Throwable {
        if (this.f31282k == 0) {
            try {
                m33917B(interfaceC3033t, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f31290s == null) {
            InterfaceC7189j interfaceC7189jM33923m = m33923m(interfaceC3033t);
            this.f31290s = interfaceC7189jM33923m;
            this.f31280i.mo9915b(interfaceC7189jM33923m.mo3957h());
            this.f31279h.mo9797n(this.f31290s);
            C7847E c7847eM36741b = this.f31283l;
            if (c7847eM36741b == null || (this.f31272a & 8) != 0) {
                c7847eM36741b = this.f31284m;
            } else {
                C7847E c7847e = this.f31284m;
                if (c7847e != null) {
                    c7847eM36741b = c7847eM36741b.m36741b(c7847e);
                }
            }
            C7889x.b bVarM37133x0 = new C7889x.b().m37112c0("audio/mpeg").m37095G0(this.f31275d.f12523b).m37130u0(4096).m37108Y(this.f31275d.f12526e).m37096H0(this.f31275d.f12525d).m37119j0(this.f31276e.f12492a).m37120k0(this.f31276e.f12493b).m37133x0(c7847eM36741b);
            if (this.f31290s.mo33909g() != -2147483647) {
                bVarM37133x0.m37107X(this.f31290s.mo33909g());
            }
            this.f31281j.mo9917c(bVarM37133x0.m37104U());
            this.f31287p = interfaceC3033t.getPosition();
        } else if (this.f31287p != 0) {
            long position = interfaceC3033t.getPosition();
            long j8 = this.f31287p;
            if (position < j8) {
                interfaceC3033t.mo13834k((int) (j8 - position));
            }
        }
        return m33935z(interfaceC3033t);
    }

    /* JADX INFO: renamed from: z */
    private int m33935z(InterfaceC3033t interfaceC3033t) {
        if (this.f31289r == 0) {
            interfaceC3033t.mo13833j();
            if (m33933x(interfaceC3033t)) {
                return -1;
            }
            this.f31274c.m179i0(0);
            int iM142C = this.f31274c.m142C();
            if (!m33929t(iM142C, this.f31282k) || AbstractC2998M.m13860j(iM142C) == -1) {
                interfaceC3033t.mo13834k(1);
                this.f31282k = 0;
                return 0;
            }
            this.f31275d.m13864a(iM142C);
            if (this.f31285n == -9223372036854775807L) {
                this.f31285n = this.f31290s.mo33908d(interfaceC3033t.getPosition());
                if (this.f31273b != -9223372036854775807L) {
                    this.f31285n += this.f31273b - this.f31290s.mo33908d(0L);
                }
            }
            this.f31289r = this.f31275d.f12524c;
            long position = interfaceC3033t.getPosition();
            AbstractC2998M.a aVar = this.f31275d;
            this.f31288q = position + ((long) aVar.f12524c);
            InterfaceC7189j interfaceC7189j = this.f31290s;
            if (interfaceC7189j instanceof C7181b) {
                C7181b c7181b = (C7181b) interfaceC7189j;
                c7181b.m33912j(m33924n(this.f31286o + ((long) aVar.f12528g)), this.f31288q);
                if (this.f31292u && c7181b.m33911i(this.f31293v)) {
                    this.f31292u = false;
                    this.f31281j = this.f31280i;
                }
            }
        }
        int iMo9805g = this.f31281j.mo9805g(interfaceC3033t, this.f31289r, true);
        if (iMo9805g == -1) {
            return -1;
        }
        int i8 = this.f31289r - iMo9805g;
        this.f31289r = i8;
        if (i8 > 0) {
            return 0;
        }
        this.f31281j.mo9804f(m33924n(this.f31286o), 1, this.f31275d.f12524c, 0, null);
        this.f31286o += (long) this.f31275d.f12528g;
        this.f31289r = 0;
        return 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        this.f31282k = 0;
        this.f31285n = -9223372036854775807L;
        this.f31286o = 0L;
        this.f31289r = 0;
        this.f31288q = -1L;
        this.f31293v = j9;
        InterfaceC7189j interfaceC7189j = this.f31290s;
        if (!(interfaceC7189j instanceof C7181b) || ((C7181b) interfaceC7189j).m33911i(j9)) {
            return;
        }
        this.f31292u = true;
        this.f31281j = this.f31278g;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f31279h = interfaceC3034u;
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(0, 1);
        this.f31280i = interfaceC3010ZMo9799v;
        this.f31281j = interfaceC3010ZMo9799v;
        this.f31279h.mo9798q();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) throws Throwable {
        m33921k();
        int iM33934y = m33934y(interfaceC3033t);
        if (iM33934y == -1 && (this.f31290s instanceof C7181b)) {
            long j8 = this.f31286o - 1;
            long jM33922l = j8 >= 0 ? m33922l(j8) : -9223372036854775807L;
            if (this.f31290s.mo3957h() != jM33922l) {
                ((C7181b) this.f31290s).m33913k(jM33922l);
                this.f31279h.mo9797n(this.f31290s);
                this.f31280i.mo9915b(this.f31290s.mo3957h());
            }
        }
        return iM33934y;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        return m33917B(interfaceC3033t, true);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    /* JADX INFO: renamed from: o */
    public void m33936o() {
        this.f31291t = true;
    }

    public C7186g(int i8) {
        this(i8, -9223372036854775807L);
    }

    public C7186g(int i8, long j8) {
        this.f31272a = (i8 & 2) != 0 ? i8 | 1 : i8;
        this.f31273b = j8;
        this.f31274c = new C0118I(10);
        this.f31275d = new AbstractC2998M.a();
        this.f31276e = new C2994I();
        this.f31285n = -9223372036854775807L;
        this.f31277f = new C2996K();
        C3029p c3029p = new C3029p();
        this.f31278g = c3029p;
        this.f31281j = c3029p;
        this.f31288q = -1L;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
