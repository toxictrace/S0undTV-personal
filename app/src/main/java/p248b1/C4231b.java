package p248b1;

import java.util.ArrayList;
import java.util.List;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1435h0;
import p226Z0.AbstractC3001P;
import p226Z0.AbstractC3031r;
import p226Z0.C2999N;
import p226Z0.C3000O;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p446w1.C7680u;
import p446w1.InterfaceC7679t;
import p463y0.AbstractC7848F;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: b1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4231b implements InterfaceC3032s {

    /* JADX INFO: renamed from: a */
    private final C0118I f19847a;

    /* JADX INFO: renamed from: b */
    private final c f19848b;

    /* JADX INFO: renamed from: c */
    private final boolean f19849c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7679t.a f19850d;

    /* JADX INFO: renamed from: e */
    private int f19851e;

    /* JADX INFO: renamed from: f */
    private InterfaceC3034u f19852f;

    /* JADX INFO: renamed from: g */
    private C4232c f19853g;

    /* JADX INFO: renamed from: h */
    private long f19854h;

    /* JADX INFO: renamed from: i */
    private C4234e[] f19855i;

    /* JADX INFO: renamed from: j */
    private long f19856j;

    /* JADX INFO: renamed from: k */
    private C4234e f19857k;

    /* JADX INFO: renamed from: l */
    private int f19858l;

    /* JADX INFO: renamed from: m */
    private long f19859m;

    /* JADX INFO: renamed from: n */
    private long f19860n;

    /* JADX INFO: renamed from: o */
    private int f19861o;

    /* JADX INFO: renamed from: p */
    private boolean f19862p;

    /* JADX INFO: renamed from: b1.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b implements InterfaceC3002Q {

        /* JADX INFO: renamed from: a */
        private final long f19863a;

        public b(long j8) {
            this.f19863a = j8;
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: c */
        public boolean mo3954c() {
            return true;
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: e */
        public /* synthetic */ boolean mo3955e() {
            return AbstractC3001P.m13865a(this);
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: f */
        public InterfaceC3002Q.a mo3956f(long j8) {
            InterfaceC3002Q.a aVarM22238i = C4231b.this.f19855i[0].m22238i(j8);
            for (int i8 = 1; i8 < C4231b.this.f19855i.length; i8++) {
                InterfaceC3002Q.a aVarM22238i2 = C4231b.this.f19855i[i8].m22238i(j8);
                if (aVarM22238i2.f12530a.f12536b < aVarM22238i.f12530a.f12536b) {
                    aVarM22238i = aVarM22238i2;
                }
            }
            return aVarM22238i;
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: h */
        public long mo3957h() {
            return this.f19863a;
        }
    }

    /* JADX INFO: renamed from: b1.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {

        /* JADX INFO: renamed from: a */
        public int f19865a;

        /* JADX INFO: renamed from: b */
        public int f19866b;

        /* JADX INFO: renamed from: c */
        public int f19867c;

        private c() {
        }

        /* JADX INFO: renamed from: a */
        public void m22223a(C0118I c0118i) {
            this.f19865a = c0118i.m146G();
            this.f19866b = c0118i.m146G();
            this.f19867c = 0;
        }

        /* JADX INFO: renamed from: b */
        public void m22224b(C0118I c0118i) throws C7849G {
            m22223a(c0118i);
            if (this.f19865a == 1414744396) {
                this.f19867c = c0118i.m146G();
                return;
            }
            throw C7849G.m36770a("LIST expected, found: " + this.f19865a, null);
        }
    }

    public C4231b(int i8, InterfaceC7679t.a aVar) {
        this.f19850d = aVar;
        this.f19849c = (i8 & 1) == 0;
        this.f19847a = new C0118I(12);
        this.f19848b = new c();
        this.f19852f = new C2999N();
        this.f19855i = new C4234e[0];
        this.f19859m = -1L;
        this.f19860n = -1L;
        this.f19858l = -1;
        this.f19854h = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: i */
    private static void m22215i(InterfaceC3033t interfaceC3033t) {
        if ((interfaceC3033t.getPosition() & 1) == 1) {
            interfaceC3033t.mo13834k(1);
        }
    }

    /* JADX INFO: renamed from: j */
    private C4234e m22216j(int i8) {
        for (C4234e c4234e : this.f19855i) {
            if (c4234e.m22239j(i8)) {
                return c4234e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private void m22217k(C0118I c0118i) throws C7849G {
        C4235f c4235fM22245d = C4235f.m22245d(1819436136, c0118i);
        if (c4235fM22245d.mo22213a() != 1819436136) {
            throw C7849G.m36770a("Unexpected header list type " + c4235fM22245d.mo22213a(), null);
        }
        C4232c c4232c = (C4232c) c4235fM22245d.m22246c(C4232c.class);
        if (c4232c == null) {
            throw C7849G.m36770a("AviHeader not found", null);
        }
        this.f19853g = c4232c;
        this.f19854h = ((long) c4232c.f19870c) * ((long) c4232c.f19868a);
        ArrayList arrayList = new ArrayList();
        AbstractC1435h0 it = c4235fM22245d.f19894a.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            InterfaceC4230a interfaceC4230a = (InterfaceC4230a) it.next();
            if (interfaceC4230a.mo22213a() == 1819440243) {
                int i9 = i8 + 1;
                C4234e c4234eM22220n = m22220n((C4235f) interfaceC4230a, i8);
                if (c4234eM22220n != null) {
                    arrayList.add(c4234eM22220n);
                }
                i8 = i9;
            }
        }
        this.f19855i = (C4234e[]) arrayList.toArray(new C4234e[0]);
        this.f19852f.mo9798q();
    }

    /* JADX INFO: renamed from: l */
    private void m22218l(C0118I c0118i) {
        int i8;
        long jM22219m = m22219m(c0118i);
        while (true) {
            if (c0118i.m167b() < 16) {
                break;
            }
            int iM146G = c0118i.m146G();
            int iM146G2 = c0118i.m146G();
            long jM146G = ((long) c0118i.m146G()) + jM22219m;
            c0118i.m180j0(4);
            C4234e c4234eM22216j = m22216j(iM146G);
            if (c4234eM22216j != null) {
                c4234eM22216j.m22234b(jM146G, (iM146G2 & 16) == 16);
            }
        }
        for (C4234e c4234e : this.f19855i) {
            c4234e.m22235c();
        }
        this.f19862p = true;
        if (this.f19855i.length == 0) {
            this.f19852f.mo9797n(new InterfaceC3002Q.b(this.f19854h));
        } else {
            this.f19852f.mo9797n(new b(this.f19854h));
        }
    }

    /* JADX INFO: renamed from: m */
    private long m22219m(C0118I c0118i) {
        if (c0118i.m167b() < 16) {
            return 0L;
        }
        int iM177h = c0118i.m177h();
        c0118i.m180j0(8);
        long jM146G = c0118i.m146G();
        long j8 = this.f19859m;
        long j9 = jM146G <= j8 ? 8 + j8 : 0L;
        c0118i.m179i0(iM177h);
        return j9;
    }

    /* JADX INFO: renamed from: n */
    private C4234e m22220n(C4235f c4235f, int i8) {
        C4233d c4233d = (C4233d) c4235f.m22246c(C4233d.class);
        C4236g c4236g = (C4236g) c4235f.m22246c(C4236g.class);
        if (c4233d == null) {
            AbstractC0172u.m613h("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (c4236g == null) {
            AbstractC0172u.m613h("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jM22228b = c4233d.m22228b();
        C7889x c7889x = c4236g.f19896a;
        C7889x.b bVarM37038b = c7889x.m37038b();
        bVarM37038b.m37124o0(i8);
        int i9 = c4233d.f19877f;
        if (i9 != 0) {
            bVarM37038b.m37130u0(i9);
        }
        C4237h c4237h = (C4237h) c4235f.m22246c(C4237h.class);
        if (c4237h != null) {
            bVarM37038b.m37127r0(c4237h.f19897a);
        }
        int iM36759k = AbstractC7848F.m36759k(c7889x.f34893q);
        if (iM36759k != 1 && iM36759k != 2) {
            return null;
        }
        InterfaceC3010Z interfaceC3010ZMo9799v = this.f19852f.mo9799v(i8, iM36759k);
        C7889x c7889xM37104U = bVarM37038b.m37104U();
        interfaceC3010ZMo9799v.mo9917c(c7889xM37104U);
        interfaceC3010ZMo9799v.mo9915b(jM22228b);
        this.f19854h = Math.max(this.f19854h, jM22228b);
        return new C4234e(i8, c4233d, interfaceC3010ZMo9799v, AbstractC7848F.m36749a(c7889xM37104U.f34893q, c7889xM37104U.f34888l));
    }

    /* JADX INFO: renamed from: o */
    private int m22221o(InterfaceC3033t interfaceC3033t) {
        if (interfaceC3033t.getPosition() >= this.f19860n) {
            return -1;
        }
        C4234e c4234e = this.f19857k;
        if (c4234e == null) {
            m22215i(interfaceC3033t);
            interfaceC3033t.mo13836p(this.f19847a.m175g(), 0, 12);
            this.f19847a.m179i0(0);
            int iM146G = this.f19847a.m146G();
            if (iM146G == 1414744396) {
                this.f19847a.m179i0(8);
                interfaceC3033t.mo13834k(this.f19847a.m146G() != 1769369453 ? 8 : 12);
                interfaceC3033t.mo13833j();
                return 0;
            }
            int iM146G2 = this.f19847a.m146G();
            if (iM146G == 1263424842) {
                this.f19856j = interfaceC3033t.getPosition() + ((long) iM146G2) + 8;
                return 0;
            }
            interfaceC3033t.mo13834k(8);
            interfaceC3033t.mo13833j();
            C4234e c4234eM22216j = m22216j(iM146G);
            if (c4234eM22216j == null) {
                this.f19856j = interfaceC3033t.getPosition() + ((long) iM146G2);
                return 0;
            }
            c4234eM22216j.m22242m(iM146G2);
            this.f19857k = c4234eM22216j;
        } else if (c4234e.m22241l(interfaceC3033t)) {
            this.f19857k = null;
        }
        return 0;
    }

    /* JADX INFO: renamed from: p */
    private boolean m22222p(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        boolean z8;
        if (this.f19856j != -1) {
            long position = interfaceC3033t.getPosition();
            long j8 = this.f19856j;
            if (j8 < position || j8 > 262144 + position) {
                c3000o.f12529a = j8;
                z8 = true;
            } else {
                interfaceC3033t.mo13834k((int) (j8 - position));
                z8 = false;
            }
        } else {
            z8 = false;
        }
        this.f19856j = -1L;
        return z8;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        this.f19856j = -1L;
        this.f19857k = null;
        for (C4234e c4234e : this.f19855i) {
            c4234e.m22243n(j8);
        }
        if (j8 != 0) {
            this.f19851e = 6;
        } else if (this.f19855i.length == 0) {
            this.f19851e = 0;
        } else {
            this.f19851e = 3;
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f19851e = 0;
        if (this.f19849c) {
            interfaceC3034u = new C7680u(interfaceC3034u, this.f19850d);
        }
        this.f19852f = interfaceC3034u;
        this.f19856j = -1L;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) throws C7849G {
        if (m22222p(interfaceC3033t, c3000o)) {
            return 1;
        }
        switch (this.f19851e) {
            case 0:
                if (!mo2937f(interfaceC3033t)) {
                    throw C7849G.m36770a("AVI Header List not found", null);
                }
                interfaceC3033t.mo13834k(12);
                this.f19851e = 1;
                return 0;
            case 1:
                interfaceC3033t.readFully(this.f19847a.m175g(), 0, 12);
                this.f19847a.m179i0(0);
                this.f19848b.m22224b(this.f19847a);
                c cVar = this.f19848b;
                if (cVar.f19867c == 1819436136) {
                    this.f19858l = cVar.f19866b;
                    this.f19851e = 2;
                    return 0;
                }
                throw C7849G.m36770a("hdrl expected, found: " + this.f19848b.f19867c, null);
            case 2:
                int i8 = this.f19858l - 4;
                C0118I c0118i = new C0118I(i8);
                interfaceC3033t.readFully(c0118i.m175g(), 0, i8);
                m22217k(c0118i);
                this.f19851e = 3;
                return 0;
            case 3:
                if (this.f19859m != -1) {
                    long position = interfaceC3033t.getPosition();
                    long j8 = this.f19859m;
                    if (position != j8) {
                        this.f19856j = j8;
                        return 0;
                    }
                }
                interfaceC3033t.mo13836p(this.f19847a.m175g(), 0, 12);
                interfaceC3033t.mo13833j();
                this.f19847a.m179i0(0);
                this.f19848b.m22223a(this.f19847a);
                int iM146G = this.f19847a.m146G();
                int i9 = this.f19848b.f19865a;
                if (i9 == 1179011410) {
                    interfaceC3033t.mo13834k(12);
                    return 0;
                }
                if (i9 != 1414744396 || iM146G != 1769369453) {
                    this.f19856j = interfaceC3033t.getPosition() + ((long) this.f19848b.f19866b) + 8;
                    return 0;
                }
                long position2 = interfaceC3033t.getPosition();
                this.f19859m = position2;
                this.f19860n = position2 + ((long) this.f19848b.f19866b) + 8;
                if (!this.f19862p) {
                    if (((C4232c) AbstractC1315o.m5662p(this.f19853g)).m22226b()) {
                        this.f19851e = 4;
                        this.f19856j = this.f19860n;
                        return 0;
                    }
                    this.f19852f.mo9797n(new InterfaceC3002Q.b(this.f19854h));
                    this.f19862p = true;
                }
                this.f19856j = interfaceC3033t.getPosition() + 12;
                this.f19851e = 6;
                return 0;
            case 4:
                interfaceC3033t.readFully(this.f19847a.m175g(), 0, 8);
                this.f19847a.m179i0(0);
                int iM146G2 = this.f19847a.m146G();
                int iM146G3 = this.f19847a.m146G();
                if (iM146G2 == 829973609) {
                    this.f19851e = 5;
                    this.f19861o = iM146G3;
                } else {
                    this.f19856j = interfaceC3033t.getPosition() + ((long) iM146G3);
                }
                return 0;
            case 5:
                C0118I c0118i2 = new C0118I(this.f19861o);
                interfaceC3033t.readFully(c0118i2.m175g(), 0, this.f19861o);
                m22218l(c0118i2);
                this.f19851e = 6;
                this.f19856j = this.f19859m;
                return 0;
            case 6:
                return m22221o(interfaceC3033t);
            default:
                throw new AssertionError();
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        interfaceC3033t.mo13836p(this.f19847a.m175g(), 0, 12);
        this.f19847a.m179i0(0);
        if (this.f19847a.m146G() != 1179011410) {
            return false;
        }
        this.f19847a.m180j0(4);
        return this.f19847a.m146G() == 541677121;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
