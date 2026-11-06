package p474z2;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import p030D2.C0321n;
import p048F2.AbstractC0474b;
import p084J2.AbstractC1286y;
import p093K2.C1387a;
import p093K2.C1389c;
import p093K2.C1390d;
import p447w2.InterfaceC7714y;

/* JADX INFO: renamed from: z2.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7995s {

    /* JADX INFO: renamed from: b */
    private final Matrix f35406b;

    /* JADX INFO: renamed from: c */
    private final Matrix f35407c;

    /* JADX INFO: renamed from: d */
    private final Matrix f35408d;

    /* JADX INFO: renamed from: e */
    private final float[] f35409e;

    /* JADX INFO: renamed from: l */
    private AbstractC7977a f35416l;

    /* JADX INFO: renamed from: m */
    private AbstractC7977a f35417m;

    /* JADX INFO: renamed from: n */
    private AbstractC7977a f35418n;

    /* JADX INFO: renamed from: o */
    private AbstractC7977a f35419o;

    /* JADX INFO: renamed from: p */
    private AbstractC7977a f35420p;

    /* JADX INFO: renamed from: q */
    private C7980d f35421q;

    /* JADX INFO: renamed from: r */
    private C7980d f35422r;

    /* JADX INFO: renamed from: s */
    private C7980d f35423s;

    /* JADX INFO: renamed from: t */
    private C7980d f35424t;

    /* JADX INFO: renamed from: u */
    private C7980d f35425u;

    /* JADX INFO: renamed from: v */
    private AbstractC7977a f35426v;

    /* JADX INFO: renamed from: w */
    private AbstractC7977a f35427w;

    /* JADX INFO: renamed from: x */
    private final boolean f35428x;

    /* JADX INFO: renamed from: a */
    private final Matrix f35405a = new Matrix();

    /* JADX INFO: renamed from: f */
    private float f35410f = Float.NaN;

    /* JADX INFO: renamed from: g */
    private float f35411g = Float.NaN;

    /* JADX INFO: renamed from: h */
    private float f35412h = Float.NaN;

    /* JADX INFO: renamed from: i */
    private float f35413i = 1.0f;

    /* JADX INFO: renamed from: j */
    private float f35414j = 1.0f;

    /* JADX INFO: renamed from: k */
    private boolean f35415k = true;

    public C7995s(C0321n c0321n) {
        this.f35416l = c0321n.m1308c() == null ? null : c0321n.m1308c().mo1297a();
        this.f35417m = c0321n.m1311f() == null ? null : c0321n.m1311f().mo1297a();
        this.f35418n = c0321n.m1316k() == null ? null : c0321n.m1316k().mo1297a();
        this.f35419o = c0321n.m1312g() == null ? null : c0321n.m1312g().mo1297a();
        this.f35421q = c0321n.m1317l() == null ? null : c0321n.m1317l().mo1297a();
        this.f35428x = c0321n.m1320o();
        this.f35423s = c0321n.m1313h() == null ? null : c0321n.m1313h().mo1297a();
        this.f35424t = c0321n.m1314i() == null ? null : c0321n.m1314i().mo1297a();
        this.f35425u = c0321n.m1315j() == null ? null : c0321n.m1315j().mo1297a();
        if (this.f35421q != null) {
            this.f35406b = new Matrix();
            this.f35407c = new Matrix();
            this.f35408d = new Matrix();
            this.f35409e = new float[9];
        } else {
            this.f35406b = null;
            this.f35407c = null;
            this.f35408d = null;
            this.f35409e = null;
        }
        this.f35422r = c0321n.m1318m() == null ? null : c0321n.m1318m().mo1297a();
        if (c0321n.m1310e() != null) {
            this.f35420p = c0321n.m1310e().mo1297a();
        }
        if (c0321n.m1319n() != null) {
            this.f35426v = c0321n.m1319n().mo1297a();
        } else {
            this.f35426v = null;
        }
        if (c0321n.m1309d() != null) {
            this.f35427w = c0321n.m1309d().mo1297a();
        } else {
            this.f35427w = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m37482g() {
        for (int i8 = 0; i8 < 9; i8++) {
            this.f35409e[i8] = 0.0f;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m37483d(AbstractC0474b abstractC0474b) {
        abstractC0474b.m2280k(this.f35420p);
        abstractC0474b.m2280k(this.f35426v);
        abstractC0474b.m2280k(this.f35427w);
        abstractC0474b.m2280k(this.f35416l);
        abstractC0474b.m2280k(this.f35417m);
        abstractC0474b.m2280k(this.f35418n);
        abstractC0474b.m2280k(this.f35419o);
        abstractC0474b.m2280k(this.f35421q);
        abstractC0474b.m2280k(this.f35422r);
        abstractC0474b.m2280k(this.f35423s);
        abstractC0474b.m2280k(this.f35424t);
        abstractC0474b.m2280k(this.f35425u);
    }

    /* JADX INFO: renamed from: e */
    public void m37484e(AbstractC7977a.b bVar) {
        AbstractC7977a abstractC7977a = this.f35420p;
        if (abstractC7977a != null) {
            abstractC7977a.m37424a(bVar);
        }
        AbstractC7977a abstractC7977a2 = this.f35426v;
        if (abstractC7977a2 != null) {
            abstractC7977a2.m37424a(bVar);
        }
        AbstractC7977a abstractC7977a3 = this.f35427w;
        if (abstractC7977a3 != null) {
            abstractC7977a3.m37424a(bVar);
        }
        AbstractC7977a abstractC7977a4 = this.f35416l;
        if (abstractC7977a4 != null) {
            abstractC7977a4.m37424a(bVar);
        }
        AbstractC7977a abstractC7977a5 = this.f35417m;
        if (abstractC7977a5 != null) {
            abstractC7977a5.m37424a(bVar);
        }
        AbstractC7977a abstractC7977a6 = this.f35418n;
        if (abstractC7977a6 != null) {
            abstractC7977a6.m37424a(bVar);
        }
        AbstractC7977a abstractC7977a7 = this.f35419o;
        if (abstractC7977a7 != null) {
            abstractC7977a7.m37424a(bVar);
        }
        C7980d c7980d = this.f35421q;
        if (c7980d != null) {
            c7980d.m37424a(bVar);
        }
        C7980d c7980d2 = this.f35422r;
        if (c7980d2 != null) {
            c7980d2.m37424a(bVar);
        }
        C7980d c7980d3 = this.f35423s;
        if (c7980d3 != null) {
            c7980d3.m37424a(bVar);
            this.f35423s.m37424a(new AbstractC7977a.b() { // from class: z2.p
                @Override // p474z2.AbstractC7977a.b
                /* JADX INFO: renamed from: a */
                public final void mo2248a() {
                    this.f35402a.f35415k = true;
                }
            });
        }
        C7980d c7980d4 = this.f35424t;
        if (c7980d4 != null) {
            c7980d4.m37424a(bVar);
            this.f35424t.m37424a(new AbstractC7977a.b() { // from class: z2.q
                @Override // p474z2.AbstractC7977a.b
                /* JADX INFO: renamed from: a */
                public final void mo2248a() {
                    this.f35403a.f35415k = true;
                }
            });
        }
        C7980d c7980d5 = this.f35425u;
        if (c7980d5 != null) {
            c7980d5.m37424a(bVar);
            this.f35425u.m37424a(new AbstractC7977a.b() { // from class: z2.r
                @Override // p474z2.AbstractC7977a.b
                /* JADX INFO: renamed from: a */
                public final void mo2248a() {
                    this.f35404a.f35415k = true;
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m37485f(Object obj, C1389c c1389c) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == InterfaceC7714y.f33116f) {
            AbstractC7977a abstractC7977a = this.f35416l;
            if (abstractC7977a == null) {
                this.f35416l = new C7996t(c1389c, new PointF());
                return true;
            }
            abstractC7977a.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33117g) {
            AbstractC7977a abstractC7977a2 = this.f35417m;
            if (abstractC7977a2 == null) {
                this.f35417m = new C7996t(c1389c, new PointF());
                return true;
            }
            abstractC7977a2.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33118h) {
            AbstractC7977a abstractC7977a3 = this.f35417m;
            if (abstractC7977a3 instanceof C7990n) {
                ((C7990n) abstractC7977a3).m37474t(c1389c);
                return true;
            }
        }
        if (obj == InterfaceC7714y.f33119i) {
            AbstractC7977a abstractC7977a4 = this.f35417m;
            if (abstractC7977a4 instanceof C7990n) {
                ((C7990n) abstractC7977a4).m37475u(c1389c);
                return true;
            }
        }
        if (obj == InterfaceC7714y.f33125o) {
            AbstractC7977a abstractC7977a5 = this.f35418n;
            if (abstractC7977a5 == null) {
                this.f35418n = new C7996t(c1389c, new C1390d());
                return true;
            }
            abstractC7977a5.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33126p) {
            AbstractC7977a abstractC7977a6 = this.f35419o;
            if (abstractC7977a6 == null) {
                this.f35419o = new C7996t(c1389c, fValueOf2);
                return true;
            }
            abstractC7977a6.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33113c) {
            AbstractC7977a abstractC7977a7 = this.f35420p;
            if (abstractC7977a7 == null) {
                this.f35420p = new C7996t(c1389c, 100);
                return true;
            }
            abstractC7977a7.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33097F) {
            AbstractC7977a abstractC7977a8 = this.f35426v;
            if (abstractC7977a8 == null) {
                this.f35426v = new C7996t(c1389c, fValueOf);
                return true;
            }
            abstractC7977a8.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33098G) {
            AbstractC7977a abstractC7977a9 = this.f35427w;
            if (abstractC7977a9 == null) {
                this.f35427w = new C7996t(c1389c, fValueOf);
                return true;
            }
            abstractC7977a9.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33130t) {
            if (this.f35421q == null) {
                this.f35421q = new C7980d(Collections.singletonList(new C1387a(fValueOf2)));
            }
            this.f35421q.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33131u) {
            if (this.f35422r == null) {
                this.f35422r = new C7980d(Collections.singletonList(new C1387a(fValueOf2)));
            }
            this.f35422r.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33127q) {
            if (this.f35423s == null) {
                this.f35423s = new C7980d(Collections.singletonList(new C1387a(fValueOf2)));
            }
            this.f35423s.m37437o(c1389c);
            return true;
        }
        if (obj == InterfaceC7714y.f33128r) {
            if (this.f35424t == null) {
                this.f35424t = new C7980d(Collections.singletonList(new C1387a(fValueOf2)));
            }
            this.f35424t.m37437o(c1389c);
            return true;
        }
        if (obj != InterfaceC7714y.f33129s) {
            return false;
        }
        if (this.f35425u == null) {
            this.f35425u = new C7980d(Collections.singletonList(new C1387a(fValueOf2)));
        }
        this.f35425u.m37437o(c1389c);
        return true;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC7977a m37486h() {
        return this.f35427w;
    }

    /* JADX INFO: renamed from: i */
    public Matrix m37487i() {
        C7980d c7980d;
        C7980d c7980d2;
        PointF pointF;
        C1390d c1390d;
        PointF pointF2;
        this.f35405a.reset();
        C7980d c7980d3 = this.f35423s;
        if ((c7980d3 != null && c7980d3.m37455r() != 0.0f) || (((c7980d = this.f35424t) != null && c7980d.m37455r() != 0.0f) || ((c7980d2 = this.f35425u) != null && c7980d2.m37455r() != 0.0f))) {
            C7980d c7980d4 = this.f35423s;
            float fM37455r = c7980d4 != null ? c7980d4.m37455r() : 0.0f;
            C7980d c7980d5 = this.f35424t;
            float fM37455r2 = c7980d5 != null ? c7980d5.m37455r() : 0.0f;
            C7980d c7980d6 = this.f35425u;
            float fM37455r3 = c7980d6 != null ? c7980d6.m37455r() : 0.0f;
            if (this.f35415k || fM37455r != this.f35410f || fM37455r2 != this.f35411g || fM37455r3 != this.f35412h) {
                this.f35410f = fM37455r;
                this.f35411g = fM37455r2;
                this.f35412h = fM37455r3;
                if (fM37455r != 0.0f) {
                    this.f35413i = (float) Math.cos(Math.toRadians(fM37455r));
                } else {
                    this.f35413i = 1.0f;
                }
                if (fM37455r2 != 0.0f) {
                    this.f35414j = (float) Math.cos(Math.toRadians(fM37455r2));
                } else {
                    this.f35414j = 1.0f;
                }
                this.f35415k = false;
            }
            AbstractC7977a abstractC7977a = this.f35416l;
            PointF pointF3 = abstractC7977a == null ? null : (PointF) abstractC7977a.mo37430h();
            AbstractC7977a abstractC7977a2 = this.f35417m;
            PointF pointF4 = abstractC7977a2 == null ? null : (PointF) abstractC7977a2.mo37430h();
            AbstractC7977a abstractC7977a3 = this.f35418n;
            C1390d c1390d2 = abstractC7977a3 != null ? (C1390d) abstractC7977a3.mo37430h() : null;
            AbstractC1286y.m5531b(this.f35405a, pointF3, pointF4, c1390d2 != null ? c1390d2.m6334b() : 1.0f, c1390d2 != null ? c1390d2.m6335c() : 1.0f, fM37455r, fM37455r2, fM37455r3, this.f35413i, this.f35414j);
            return this.f35405a;
        }
        AbstractC7977a abstractC7977a4 = this.f35417m;
        if (abstractC7977a4 != null && (pointF2 = (PointF) abstractC7977a4.mo37430h()) != null) {
            float f9 = pointF2.x;
            if (f9 != 0.0f || pointF2.y != 0.0f) {
                this.f35405a.preTranslate(f9, pointF2.y);
            }
        }
        if (!this.f35428x) {
            AbstractC7977a abstractC7977a5 = this.f35419o;
            if (abstractC7977a5 != null) {
                float fFloatValue = abstractC7977a5 instanceof C7996t ? ((Float) abstractC7977a5.mo37430h()).floatValue() : ((C7980d) abstractC7977a5).m37455r();
                if (fFloatValue != 0.0f) {
                    this.f35405a.preRotate(fFloatValue);
                }
            }
        } else if (abstractC7977a4 != null) {
            float fM37429f = abstractC7977a4.m37429f();
            PointF pointF5 = (PointF) abstractC7977a4.mo37430h();
            float f10 = pointF5.x;
            float f11 = pointF5.y;
            abstractC7977a4.mo37436n(1.0E-4f + fM37429f);
            PointF pointF6 = (PointF) abstractC7977a4.mo37430h();
            abstractC7977a4.mo37436n(fM37429f);
            this.f35405a.preRotate((float) Math.toDegrees(Math.atan2(pointF6.y - f11, pointF6.x - f10)));
        }
        C7980d c7980d7 = this.f35421q;
        if (c7980d7 != null) {
            C7980d c7980d8 = this.f35422r;
            float fCos = c7980d8 == null ? 0.0f : (float) Math.cos(Math.toRadians((-c7980d8.m37455r()) + 90.0f));
            C7980d c7980d9 = this.f35422r;
            float fSin = c7980d9 == null ? 1.0f : (float) Math.sin(Math.toRadians((-c7980d9.m37455r()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(c7980d7.m37455r()));
            m37482g();
            float[] fArr = this.f35409e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f12 = -fSin;
            fArr[3] = f12;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f35406b.setValues(fArr);
            m37482g();
            float[] fArr2 = this.f35409e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f35407c.setValues(fArr2);
            m37482g();
            float[] fArr3 = this.f35409e;
            fArr3[0] = fCos;
            fArr3[1] = f12;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f35408d.setValues(fArr3);
            this.f35407c.preConcat(this.f35406b);
            this.f35408d.preConcat(this.f35407c);
            this.f35405a.preConcat(this.f35408d);
        }
        AbstractC7977a abstractC7977a6 = this.f35418n;
        if (abstractC7977a6 != null && (c1390d = (C1390d) abstractC7977a6.mo37430h()) != null && (c1390d.m6334b() != 1.0f || c1390d.m6335c() != 1.0f)) {
            this.f35405a.preScale(c1390d.m6334b(), c1390d.m6335c());
        }
        AbstractC7977a abstractC7977a7 = this.f35416l;
        if (abstractC7977a7 != null && (pointF = (PointF) abstractC7977a7.mo37430h()) != null) {
            float f13 = pointF.x;
            if (f13 != 0.0f || pointF.y != 0.0f) {
                this.f35405a.preTranslate(-f13, -pointF.y);
            }
        }
        return this.f35405a;
    }

    /* JADX INFO: renamed from: j */
    public Matrix m37488j(float f9) {
        AbstractC7977a abstractC7977a = this.f35417m;
        PointF pointF = abstractC7977a == null ? null : (PointF) abstractC7977a.mo37430h();
        AbstractC7977a abstractC7977a2 = this.f35418n;
        C1390d c1390d = abstractC7977a2 == null ? null : (C1390d) abstractC7977a2.mo37430h();
        AbstractC7977a abstractC7977a3 = this.f35416l;
        PointF pointF2 = abstractC7977a3 != null ? (PointF) abstractC7977a3.mo37430h() : null;
        this.f35405a.reset();
        if (pointF != null) {
            this.f35405a.preTranslate(pointF.x * f9, pointF.y * f9);
        }
        C7980d c7980d = this.f35423s;
        float fM37455r = c7980d != null ? c7980d.m37455r() * f9 : 0.0f;
        C7980d c7980d2 = this.f35424t;
        float fM37455r2 = c7980d2 != null ? c7980d2.m37455r() * f9 : 0.0f;
        C7980d c7980d3 = this.f35425u;
        float fM37455r3 = c7980d3 != null ? c7980d3.m37455r() * f9 : 0.0f;
        if (fM37455r == 0.0f && fM37455r2 == 0.0f && fM37455r3 == 0.0f) {
            AbstractC7977a abstractC7977a4 = this.f35419o;
            if (abstractC7977a4 != null) {
                this.f35405a.preRotate(((Float) abstractC7977a4.mo37430h()).floatValue() * f9, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
        } else {
            float fCos = fM37455r != 0.0f ? (float) Math.cos(Math.toRadians(fM37455r)) : 1.0f;
            float fCos2 = fM37455r2 != 0.0f ? (float) Math.cos(Math.toRadians(fM37455r2)) : 1.0f;
            if (fM37455r3 != 0.0f) {
                this.f35405a.preRotate(fM37455r3, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
            }
            AbstractC1286y.m5530a(this.f35405a, fM37455r, fM37455r2, 0.0f, fCos, fCos2);
        }
        if (c1390d != null) {
            double d9 = f9;
            this.f35405a.preScale((float) Math.pow(c1390d.m6334b(), d9), (float) Math.pow(c1390d.m6335c(), d9));
        }
        return this.f35405a;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC7977a m37489k() {
        return this.f35420p;
    }

    /* JADX INFO: renamed from: l */
    public AbstractC7977a m37490l() {
        return this.f35426v;
    }

    /* JADX INFO: renamed from: m */
    public void m37491m(float f9) {
        AbstractC7977a abstractC7977a = this.f35420p;
        if (abstractC7977a != null) {
            abstractC7977a.mo37436n(f9);
        }
        AbstractC7977a abstractC7977a2 = this.f35426v;
        if (abstractC7977a2 != null) {
            abstractC7977a2.mo37436n(f9);
        }
        AbstractC7977a abstractC7977a3 = this.f35427w;
        if (abstractC7977a3 != null) {
            abstractC7977a3.mo37436n(f9);
        }
        AbstractC7977a abstractC7977a4 = this.f35416l;
        if (abstractC7977a4 != null) {
            abstractC7977a4.mo37436n(f9);
        }
        AbstractC7977a abstractC7977a5 = this.f35417m;
        if (abstractC7977a5 != null) {
            abstractC7977a5.mo37436n(f9);
        }
        AbstractC7977a abstractC7977a6 = this.f35418n;
        if (abstractC7977a6 != null) {
            abstractC7977a6.mo37436n(f9);
        }
        AbstractC7977a abstractC7977a7 = this.f35419o;
        if (abstractC7977a7 != null) {
            abstractC7977a7.mo37436n(f9);
        }
        C7980d c7980d = this.f35421q;
        if (c7980d != null) {
            c7980d.mo37436n(f9);
        }
        C7980d c7980d2 = this.f35422r;
        if (c7980d2 != null) {
            c7980d2.mo37436n(f9);
        }
        C7980d c7980d3 = this.f35423s;
        if (c7980d3 != null) {
            c7980d3.mo37436n(f9);
        }
        C7980d c7980d4 = this.f35424t;
        if (c7980d4 != null) {
            c7980d4.mo37436n(f9);
        }
        C7980d c7980d5 = this.f35425u;
        if (c7980d5 != null) {
            c7980d5.mo37436n(f9);
        }
    }
}
