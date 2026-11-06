package p066H2;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1273l;
import p084J2.AbstractC1287z;
import p093K2.C1387a;
import p153R.AbstractC2196a;
import p408s.C7177q;
import p447w2.AbstractC7694e;
import p447w2.C7698i;

/* JADX INFO: renamed from: H2.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0921t {

    /* JADX INFO: renamed from: b */
    private static C7177q f3586b;

    /* JADX INFO: renamed from: a */
    private static final Interpolator f3585a = new LinearInterpolator();

    /* JADX INFO: renamed from: c */
    static AbstractC1111c.a f3587c = AbstractC1111c.a.m4974a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: d */
    static AbstractC1111c.a f3588d = AbstractC1111c.a.m4974a("x", "y");

    /* JADX INFO: renamed from: a */
    private static WeakReference m4027a(int i8) {
        WeakReference weakReference;
        synchronized (AbstractC0921t.class) {
            weakReference = (WeakReference) m4033g().m33882d(i8);
        }
        return weakReference;
    }

    /* JADX INFO: renamed from: b */
    private static Interpolator m4028b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorM10340a;
        pointF.x = AbstractC1273l.m5492b(pointF.x, -1.0f, 1.0f);
        pointF.y = AbstractC1273l.m5492b(pointF.y, -100.0f, 100.0f);
        pointF2.x = AbstractC1273l.m5492b(pointF2.x, -1.0f, 1.0f);
        float fM5492b = AbstractC1273l.m5492b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM5492b;
        int iM5542i = AbstractC1287z.m5542i(pointF.x, pointF.y, pointF2.x, fM5492b);
        WeakReference weakReferenceM4027a = AbstractC7694e.m35374e() ? null : m4027a(iM5542i);
        Interpolator interpolator = weakReferenceM4027a != null ? (Interpolator) weakReferenceM4027a.get() : null;
        if (weakReferenceM4027a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorM10340a = AbstractC2196a.m10340a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e9) {
            interpolatorM10340a = "The Path cannot loop back on itself.".equals(e9.getMessage()) ? AbstractC2196a.m10340a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!AbstractC7694e.m35374e()) {
            try {
                m4034h(iM5542i, new WeakReference(interpolatorM10340a));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorM10340a;
    }

    /* JADX INFO: renamed from: c */
    static C1387a m4029c(AbstractC1111c abstractC1111c, C7698i c7698i, float f9, InterfaceC0901N interfaceC0901N, boolean z8, boolean z9) {
        if (z8 && z9) {
            return m4031e(c7698i, abstractC1111c, f9, interfaceC0901N);
        }
        return z8 ? m4030d(c7698i, abstractC1111c, f9, interfaceC0901N) : m4032f(abstractC1111c, f9, interfaceC0901N);
    }

    /* JADX INFO: renamed from: d */
    private static C1387a m4030d(C7698i c7698i, AbstractC1111c abstractC1111c, float f9, InterfaceC0901N interfaceC0901N) {
        Interpolator interpolatorM4028b;
        Object obj;
        abstractC1111c.mo4963c();
        PointF pointFM4024e = null;
        Object objMo3958a = null;
        Object objMo3958a2 = null;
        PointF pointFM4024e2 = null;
        PointF pointFM4024e3 = null;
        float fMo4972v = 0.0f;
        boolean z8 = false;
        PointF pointFM4024e4 = null;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3587c)) {
                case 0:
                    fMo4972v = (float) abstractC1111c.mo4972v();
                    break;
                case 1:
                    objMo3958a2 = interfaceC0901N.mo3958a(abstractC1111c, f9);
                    break;
                case 2:
                    objMo3958a = interfaceC0901N.mo3958a(abstractC1111c, f9);
                    break;
                case 3:
                    pointFM4024e = AbstractC0920s.m4024e(abstractC1111c, 1.0f);
                    break;
                case 4:
                    pointFM4024e4 = AbstractC0920s.m4024e(abstractC1111c, 1.0f);
                    break;
                case 5:
                    z8 = abstractC1111c.mo4957J() == 1;
                    break;
                case 6:
                    pointFM4024e2 = AbstractC0920s.m4024e(abstractC1111c, f9);
                    break;
                case 7:
                    pointFM4024e3 = AbstractC0920s.m4024e(abstractC1111c, f9);
                    break;
                default:
                    abstractC1111c.mo4968k0();
                    break;
            }
        }
        abstractC1111c.mo4969m();
        if (z8) {
            interpolatorM4028b = f3585a;
            obj = objMo3958a2;
        } else {
            interpolatorM4028b = (pointFM4024e == null || pointFM4024e4 == null) ? f3585a : m4028b(pointFM4024e, pointFM4024e4);
            obj = objMo3958a;
        }
        C1387a c1387a = new C1387a(c7698i, objMo3958a2, obj, interpolatorM4028b, fMo4972v, null);
        c1387a.f5792o = pointFM4024e2;
        c1387a.f5793p = pointFM4024e3;
        return c1387a;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    /* JADX INFO: renamed from: e */
    private static C1387a m4031e(C7698i c7698i, AbstractC1111c abstractC1111c, float f9, InterfaceC0901N interfaceC0901N) {
        Interpolator interpolatorM4028b;
        Interpolator interpolatorM4028b2;
        Interpolator interpolatorM4028b3;
        Object obj;
        Interpolator interpolator;
        PointF pointF;
        C1387a c1387a;
        PointF pointF2;
        boolean z8;
        float f10;
        abstractC1111c.mo4963c();
        boolean z9 = false;
        PointF pointFM4024e = null;
        PointF pointFM4024e2 = null;
        PointF pointF3 = null;
        Object objMo3958a = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFM4024e3 = null;
        PointF pointFM4024e4 = null;
        float fMo4972v = 0.0f;
        Object objMo3958a2 = null;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3587c)) {
                case 0:
                    fMo4972v = (float) abstractC1111c.mo4972v();
                    break;
                case 1:
                    objMo3958a = interfaceC0901N.mo3958a(abstractC1111c, f9);
                    break;
                case 2:
                    objMo3958a2 = interfaceC0901N.mo3958a(abstractC1111c, f9);
                    break;
                case 3:
                    boolean z10 = z9;
                    if (abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_OBJECT) {
                        abstractC1111c.mo4963c();
                        float fMo4972v2 = 0.0f;
                        float fMo4972v3 = 0.0f;
                        float fMo4972v4 = 0.0f;
                        float fMo4972v5 = 0.0f;
                        while (abstractC1111c.mo4970n()) {
                            int iMo4964c0 = abstractC1111c.mo4964c0(f3588d);
                            if (iMo4964c0 == 0) {
                                pointF2 = pointF5;
                                AbstractC1111c.b bVarMo4960Y = abstractC1111c.mo4960Y();
                                AbstractC1111c.b bVar = AbstractC1111c.b.NUMBER;
                                if (bVarMo4960Y == bVar) {
                                    fMo4972v4 = (float) abstractC1111c.mo4972v();
                                    fMo4972v2 = fMo4972v4;
                                } else {
                                    abstractC1111c.mo4962b();
                                    fMo4972v2 = (float) abstractC1111c.mo4972v();
                                    fMo4972v4 = abstractC1111c.mo4960Y() == bVar ? (float) abstractC1111c.mo4972v() : fMo4972v2;
                                    abstractC1111c.mo4967k();
                                }
                            } else if (iMo4964c0 != 1) {
                                abstractC1111c.mo4968k0();
                            } else {
                                AbstractC1111c.b bVarMo4960Y2 = abstractC1111c.mo4960Y();
                                AbstractC1111c.b bVar2 = AbstractC1111c.b.NUMBER;
                                if (bVarMo4960Y2 == bVar2) {
                                    pointF2 = pointF5;
                                    fMo4972v5 = (float) abstractC1111c.mo4972v();
                                    fMo4972v3 = fMo4972v5;
                                } else {
                                    pointF2 = pointF5;
                                    abstractC1111c.mo4962b();
                                    fMo4972v3 = (float) abstractC1111c.mo4972v();
                                    fMo4972v5 = abstractC1111c.mo4960Y() == bVar2 ? (float) abstractC1111c.mo4972v() : fMo4972v3;
                                    abstractC1111c.mo4967k();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fMo4972v2, fMo4972v3);
                        pointF4 = new PointF(fMo4972v4, fMo4972v5);
                        abstractC1111c.mo4969m();
                    } else {
                        pointFM4024e = AbstractC0920s.m4024e(abstractC1111c, f9);
                    }
                    z9 = z10;
                    break;
                case 4:
                    if (abstractC1111c.mo4960Y() != AbstractC1111c.b.BEGIN_OBJECT) {
                        pointFM4024e2 = AbstractC0920s.m4024e(abstractC1111c, f9);
                    } else {
                        abstractC1111c.mo4963c();
                        float f11 = 0.0f;
                        float f12 = 0.0f;
                        float fMo4972v6 = 0.0f;
                        float fMo4972v7 = 0.0f;
                        while (abstractC1111c.mo4970n()) {
                            int iMo4964c1 = abstractC1111c.mo4964c0(f3588d);
                            if (iMo4964c1 != 0) {
                                z8 = z9;
                                if (iMo4964c1 != 1) {
                                    abstractC1111c.mo4968k0();
                                } else {
                                    AbstractC1111c.b bVarMo4960Y3 = abstractC1111c.mo4960Y();
                                    AbstractC1111c.b bVar3 = AbstractC1111c.b.NUMBER;
                                    if (bVarMo4960Y3 == bVar3) {
                                        fMo4972v7 = (float) abstractC1111c.mo4972v();
                                        f12 = fMo4972v7;
                                    } else {
                                        abstractC1111c.mo4962b();
                                        PointF pointF7 = pointFM4024e3;
                                        float fMo4972v8 = (float) abstractC1111c.mo4972v();
                                        fMo4972v7 = abstractC1111c.mo4960Y() == bVar3 ? (float) abstractC1111c.mo4972v() : fMo4972v8;
                                        abstractC1111c.mo4967k();
                                        pointFM4024e3 = pointF7;
                                        f12 = fMo4972v8;
                                    }
                                }
                            } else {
                                z8 = z9;
                                PointF pointF8 = pointFM4024e3;
                                AbstractC1111c.b bVarMo4960Y4 = abstractC1111c.mo4960Y();
                                AbstractC1111c.b bVar4 = AbstractC1111c.b.NUMBER;
                                if (bVarMo4960Y4 == bVar4) {
                                    pointFM4024e3 = pointF8;
                                    fMo4972v6 = (float) abstractC1111c.mo4972v();
                                    f11 = fMo4972v6;
                                } else {
                                    pointFM4024e3 = pointF8;
                                    abstractC1111c.mo4962b();
                                    float fMo4972v9 = (float) abstractC1111c.mo4972v();
                                    if (abstractC1111c.mo4960Y() == bVar4) {
                                        f10 = fMo4972v9;
                                        fMo4972v6 = (float) abstractC1111c.mo4972v();
                                    } else {
                                        f10 = fMo4972v9;
                                        fMo4972v6 = f10;
                                    }
                                    abstractC1111c.mo4967k();
                                    f11 = f10;
                                }
                            }
                            z9 = z8;
                        }
                        PointF pointF9 = new PointF(f11, f12);
                        PointF pointF10 = new PointF(fMo4972v6, fMo4972v7);
                        abstractC1111c.mo4969m();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z9 = abstractC1111c.mo4957J() == 1;
                    break;
                case 6:
                    pointFM4024e3 = AbstractC0920s.m4024e(abstractC1111c, f9);
                    break;
                case 7:
                    pointFM4024e4 = AbstractC0920s.m4024e(abstractC1111c, f9);
                    break;
                default:
                    abstractC1111c.mo4968k0();
                    break;
            }
        }
        boolean z11 = z9;
        PointF pointF11 = pointF5;
        abstractC1111c.mo4969m();
        if (z11) {
            interpolator = f3585a;
            obj = objMo3958a;
        } else {
            if (pointFM4024e == null || pointFM4024e2 == null) {
                if (pointF3 == null || pointF4 == null || pointF11 == null || pointF6 == null) {
                    interpolatorM4028b = f3585a;
                } else {
                    interpolatorM4028b2 = m4028b(pointF3, pointF11);
                    interpolatorM4028b3 = m4028b(pointF4, pointF6);
                    obj = objMo3958a2;
                    interpolator = null;
                }
                if (interpolatorM4028b2 != null || interpolatorM4028b3 == null) {
                    pointF = pointFM4024e4;
                    c1387a = new C1387a(c7698i, objMo3958a, obj, interpolator, fMo4972v, null);
                } else {
                    pointF = pointFM4024e4;
                    c1387a = new C1387a(c7698i, objMo3958a, obj, interpolatorM4028b2, interpolatorM4028b3, fMo4972v, null);
                }
                c1387a.f5792o = pointFM4024e3;
                c1387a.f5793p = pointF;
                return c1387a;
            }
            interpolatorM4028b = m4028b(pointFM4024e, pointFM4024e2);
            interpolator = interpolatorM4028b;
            obj = objMo3958a2;
        }
        interpolatorM4028b2 = null;
        interpolatorM4028b3 = null;
        if (interpolatorM4028b2 != null) {
            pointF = pointFM4024e4;
            c1387a = new C1387a(c7698i, objMo3958a, obj, interpolator, fMo4972v, null);
        } else {
            pointF = pointFM4024e4;
            c1387a = new C1387a(c7698i, objMo3958a, obj, interpolator, fMo4972v, null);
        }
        c1387a.f5792o = pointFM4024e3;
        c1387a.f5793p = pointF;
        return c1387a;
    }

    /* JADX INFO: renamed from: f */
    private static C1387a m4032f(AbstractC1111c abstractC1111c, float f9, InterfaceC0901N interfaceC0901N) {
        return new C1387a(interfaceC0901N.mo3958a(abstractC1111c, f9));
    }

    /* JADX INFO: renamed from: g */
    private static C7177q m4033g() {
        if (f3586b == null) {
            f3586b = new C7177q();
        }
        return f3586b;
    }

    /* JADX INFO: renamed from: h */
    private static void m4034h(int i8, WeakReference weakReference) {
        synchronized (AbstractC0921t.class) {
            f3586b.m33886i(i8, weakReference);
        }
    }
}
