package p462y;

import java.util.ArrayList;
import p453x.C7737a;
import p453x.C7740d;
import p453x.C7741e;
import p453x.C7742f;
import p453x.C7744h;

/* JADX INFO: renamed from: y.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7834h {

    /* JADX INFO: renamed from: a */
    private static C7828b.a f34135a = new C7828b.a();

    /* JADX INFO: renamed from: b */
    private static int f34136b = 0;

    /* JADX INFO: renamed from: c */
    private static int f34137c = 0;

    /* JADX INFO: renamed from: a */
    private static boolean m36554a(int i8, C7741e c7741e) {
        C7741e.b bVar;
        C7741e.b bVar2;
        C7741e.b bVarM35679A = c7741e.m35679A();
        C7741e.b bVarM35714T = c7741e.m35714T();
        C7742f c7742f = c7741e.m35698K() != null ? (C7742f) c7741e.m35698K() : null;
        if (c7742f != null) {
            c7742f.m35679A();
            C7741e.b bVar3 = C7741e.b.FIXED;
        }
        if (c7742f != null) {
            c7742f.m35714T();
            C7741e.b bVar4 = C7741e.b.FIXED;
        }
        C7741e.b bVar5 = C7741e.b.FIXED;
        boolean z8 = bVarM35679A == bVar5 || c7741e.mo35635n0() || bVarM35679A == C7741e.b.WRAP_CONTENT || (bVarM35679A == (bVar2 = C7741e.b.MATCH_CONSTRAINT) && c7741e.f33436w == 0 && c7741e.f33399d0 == 0.0f && c7741e.m35728a0(0)) || (bVarM35679A == bVar2 && c7741e.f33436w == 1 && c7741e.m35734d0(0, c7741e.m35720W()));
        boolean z9 = bVarM35714T == bVar5 || c7741e.mo35636o0() || bVarM35714T == C7741e.b.WRAP_CONTENT || (bVarM35714T == (bVar = C7741e.b.MATCH_CONSTRAINT) && c7741e.f33438x == 0 && c7741e.f33399d0 == 0.0f && c7741e.m35728a0(1)) || (bVarM35714T == bVar && c7741e.f33438x == 1 && c7741e.m35734d0(1, c7741e.m35782x()));
        if (c7741e.f33399d0 <= 0.0f || !(z8 || z9)) {
            return z8 && z9;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static void m36555b(int i8, C7741e c7741e, C7828b.b bVar, boolean z8) {
        C7740d c7740d;
        C7740d c7740d2;
        C7740d c7740d3;
        C7740d c7740d4;
        if (c7741e.m35741g0()) {
            return;
        }
        boolean z9 = true;
        f34136b++;
        if (!(c7741e instanceof C7742f) && c7741e.m35757m0()) {
            int i9 = i8 + 1;
            if (m36554a(i9, c7741e)) {
                C7742f.m35789U1(i9, c7741e, bVar, new C7828b.a(), C7828b.a.f34089k);
            }
        }
        C7740d c7740dMo35761o = c7741e.mo35761o(C7740d.a.LEFT);
        C7740d c7740dMo35761o2 = c7741e.mo35761o(C7740d.a.RIGHT);
        int iM35652e = c7740dMo35761o.m35652e();
        int iM35652e2 = c7740dMo35761o2.m35652e();
        if (c7740dMo35761o.m35651d() != null && c7740dMo35761o.m35661n()) {
            for (C7740d c7740d5 : c7740dMo35761o.m35651d()) {
                C7741e c7741e2 = c7740d5.f33339d;
                int i10 = i8 + 1;
                boolean zM36554a = m36554a(i10, c7741e2);
                if (c7741e2.m35757m0() && zM36554a) {
                    C7742f.m35789U1(i10, c7741e2, bVar, new C7828b.a(), C7828b.a.f34089k);
                }
                boolean z10 = ((c7740d5 == c7741e2.f33380O && (c7740d4 = c7741e2.f33382Q.f33341f) != null && c7740d4.m35661n()) || (c7740d5 == c7741e2.f33382Q && (c7740d3 = c7741e2.f33380O.f33341f) != null && c7740d3.m35661n())) ? z9 : false;
                C7741e.b bVarM35679A = c7741e2.m35679A();
                C7741e.b bVar2 = C7741e.b.MATCH_CONSTRAINT;
                if (bVarM35679A != bVar2 || zM36554a) {
                    if (!c7741e2.m35757m0()) {
                        C7740d c7740d6 = c7741e2.f33380O;
                        if (c7740d5 == c7740d6 && c7741e2.f33382Q.f33341f == null) {
                            int iM35653f = c7740d6.m35653f() + iM35652e;
                            c7741e2.m35691G0(iM35653f, c7741e2.m35720W() + iM35653f);
                            m36555b(i10, c7741e2, bVar, z8);
                        } else {
                            C7740d c7740d7 = c7741e2.f33382Q;
                            if (c7740d5 == c7740d7 && c7740d6.f33341f == null) {
                                int iM35653f2 = iM35652e - c7740d7.m35653f();
                                c7741e2.m35691G0(iM35653f2 - c7741e2.m35720W(), iM35653f2);
                                m36555b(i10, c7741e2, bVar, z8);
                            } else if (z10 && !c7741e2.m35745i0()) {
                                m36557d(i10, bVar, c7741e2, z8);
                            }
                        }
                    }
                } else if (c7741e2.m35679A() == bVar2 && c7741e2.f33356A >= 0 && c7741e2.f33442z >= 0 && ((c7741e2.m35718V() == 8 || (c7741e2.f33436w == 0 && c7741e2.m35778v() == 0.0f)) && !c7741e2.m35745i0() && !c7741e2.m35754l0() && z10 && !c7741e2.m35745i0())) {
                    m36558e(i10, c7741e, bVar, c7741e2, z8);
                }
                z9 = z9;
            }
        }
        boolean z11 = z9;
        if (c7741e instanceof C7744h) {
            return;
        }
        if (c7740dMo35761o2.m35651d() != null && c7740dMo35761o2.m35661n()) {
            for (C7740d c7740d8 : c7740dMo35761o2.m35651d()) {
                C7741e c7741e3 = c7740d8.f33339d;
                int i11 = i8 + 1;
                boolean zM36554a2 = m36554a(i11, c7741e3);
                if (c7741e3.m35757m0() && zM36554a2) {
                    C7742f.m35789U1(i11, c7741e3, bVar, new C7828b.a(), C7828b.a.f34089k);
                }
                boolean z12 = ((c7740d8 == c7741e3.f33380O && (c7740d2 = c7741e3.f33382Q.f33341f) != null && c7740d2.m35661n()) || (c7740d8 == c7741e3.f33382Q && (c7740d = c7741e3.f33380O.f33341f) != null && c7740d.m35661n())) ? z11 : false;
                C7741e.b bVarM35679A2 = c7741e3.m35679A();
                C7741e.b bVar3 = C7741e.b.MATCH_CONSTRAINT;
                if (bVarM35679A2 != bVar3 || zM36554a2) {
                    if (!c7741e3.m35757m0()) {
                        C7740d c7740d9 = c7741e3.f33380O;
                        if (c7740d8 == c7740d9 && c7741e3.f33382Q.f33341f == null) {
                            int iM35653f3 = c7740d9.m35653f() + iM35652e2;
                            c7741e3.m35691G0(iM35653f3, c7741e3.m35720W() + iM35653f3);
                            m36555b(i11, c7741e3, bVar, z8);
                        } else {
                            C7740d c7740d10 = c7741e3.f33382Q;
                            if (c7740d8 == c7740d10 && c7740d9.f33341f == null) {
                                int iM35653f4 = iM35652e2 - c7740d10.m35653f();
                                c7741e3.m35691G0(iM35653f4 - c7741e3.m35720W(), iM35653f4);
                                m36555b(i11, c7741e3, bVar, z8);
                            } else if (z12 && !c7741e3.m35745i0()) {
                                m36557d(i11, bVar, c7741e3, z8);
                            }
                        }
                    }
                } else if (c7741e3.m35679A() == bVar3 && c7741e3.f33356A >= 0 && c7741e3.f33442z >= 0 && (c7741e3.m35718V() == 8 || (c7741e3.f33436w == 0 && c7741e3.m35778v() == 0.0f))) {
                    if (!c7741e3.m35745i0() && !c7741e3.m35754l0() && z12 && !c7741e3.m35745i0()) {
                        m36558e(i11, c7741e, bVar, c7741e3, z8);
                    }
                }
            }
        }
        c7741e.m35767q0();
    }

    /* JADX INFO: renamed from: c */
    private static void m36556c(int i8, C7737a c7737a, C7828b.b bVar, int i9, boolean z8) {
        if (c7737a.m35637u1()) {
            if (i9 == 0) {
                m36555b(i8 + 1, c7737a, bVar, z8);
            } else {
                m36562i(i8 + 1, c7737a, bVar);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m36557d(int i8, C7828b.b bVar, C7741e c7741e, boolean z8) {
        float fM35783y = c7741e.m35783y();
        int iM35652e = c7741e.f33380O.f33341f.m35652e();
        int iM35652e2 = c7741e.f33382Q.f33341f.m35652e();
        int iM35653f = c7741e.f33380O.m35653f() + iM35652e;
        int iM35653f2 = iM35652e2 - c7741e.f33382Q.m35653f();
        if (iM35652e == iM35652e2) {
            fM35783y = 0.5f;
        } else {
            iM35652e = iM35653f;
            iM35652e2 = iM35653f2;
        }
        int iM35720W = c7741e.m35720W();
        int i9 = (iM35652e2 - iM35652e) - iM35720W;
        if (iM35652e > iM35652e2) {
            i9 = (iM35652e - iM35652e2) - iM35720W;
        }
        int i10 = ((int) (i9 > 0 ? (fM35783y * i9) + 0.5f : fM35783y * i9)) + iM35652e;
        int i11 = i10 + iM35720W;
        if (iM35652e > iM35652e2) {
            i11 = i10 - iM35720W;
        }
        c7741e.m35691G0(i10, i11);
        m36555b(i8 + 1, c7741e, bVar, z8);
    }

    /* JADX INFO: renamed from: e */
    private static void m36558e(int i8, C7741e c7741e, C7828b.b bVar, C7741e c7741e2, boolean z8) {
        float fM35783y = c7741e2.m35783y();
        int iM35652e = c7741e2.f33380O.f33341f.m35652e() + c7741e2.f33380O.m35653f();
        int iM35652e2 = c7741e2.f33382Q.f33341f.m35652e() - c7741e2.f33382Q.m35653f();
        if (iM35652e2 >= iM35652e) {
            int iM35720W = c7741e2.m35720W();
            if (c7741e2.m35718V() != 8) {
                int i9 = c7741e2.f33436w;
                if (i9 == 2) {
                    iM35720W = (int) (c7741e2.m35783y() * 0.5f * (c7741e instanceof C7742f ? c7741e.m35720W() : c7741e.m35698K().m35720W()));
                } else if (i9 == 0) {
                    iM35720W = iM35652e2 - iM35652e;
                }
                iM35720W = Math.max(c7741e2.f33442z, iM35720W);
                int i10 = c7741e2.f33356A;
                if (i10 > 0) {
                    iM35720W = Math.min(i10, iM35720W);
                }
            }
            int i11 = iM35652e + ((int) ((fM35783y * ((iM35652e2 - iM35652e) - iM35720W)) + 0.5f));
            c7741e2.m35691G0(i11, iM35720W + i11);
            m36555b(i8 + 1, c7741e2, bVar, z8);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m36559f(int i8, C7828b.b bVar, C7741e c7741e) {
        float fM35710R = c7741e.m35710R();
        int iM35652e = c7741e.f33381P.f33341f.m35652e();
        int iM35652e2 = c7741e.f33383R.f33341f.m35652e();
        int iM35653f = c7741e.f33381P.m35653f() + iM35652e;
        int iM35653f2 = iM35652e2 - c7741e.f33383R.m35653f();
        if (iM35652e == iM35652e2) {
            fM35710R = 0.5f;
        } else {
            iM35652e = iM35653f;
            iM35652e2 = iM35653f2;
        }
        int iM35782x = c7741e.m35782x();
        int i9 = (iM35652e2 - iM35652e) - iM35782x;
        if (iM35652e > iM35652e2) {
            i9 = (iM35652e - iM35652e2) - iM35782x;
        }
        int i10 = (int) (i9 > 0 ? (fM35710R * i9) + 0.5f : fM35710R * i9);
        int i11 = iM35652e + i10;
        int i12 = i11 + iM35782x;
        if (iM35652e > iM35652e2) {
            i11 = iM35652e - i10;
            i12 = i11 - iM35782x;
        }
        c7741e.m35697J0(i11, i12);
        m36562i(i8 + 1, c7741e, bVar);
    }

    /* JADX INFO: renamed from: g */
    private static void m36560g(int i8, C7741e c7741e, C7828b.b bVar, C7741e c7741e2) {
        float fM35710R = c7741e2.m35710R();
        int iM35652e = c7741e2.f33381P.f33341f.m35652e() + c7741e2.f33381P.m35653f();
        int iM35652e2 = c7741e2.f33383R.f33341f.m35652e() - c7741e2.f33383R.m35653f();
        if (iM35652e2 >= iM35652e) {
            int iM35782x = c7741e2.m35782x();
            if (c7741e2.m35718V() != 8) {
                int i9 = c7741e2.f33438x;
                if (i9 == 2) {
                    iM35782x = (int) (fM35710R * 0.5f * (c7741e instanceof C7742f ? c7741e.m35782x() : c7741e.m35698K().m35782x()));
                } else if (i9 == 0) {
                    iM35782x = iM35652e2 - iM35652e;
                }
                iM35782x = Math.max(c7741e2.f33360C, iM35782x);
                int i10 = c7741e2.f33362D;
                if (i10 > 0) {
                    iM35782x = Math.min(i10, iM35782x);
                }
            }
            int i11 = iM35652e + ((int) ((fM35710R * ((iM35652e2 - iM35652e) - iM35782x)) + 0.5f));
            c7741e2.m35697J0(i11, iM35782x + i11);
            m36562i(i8 + 1, c7741e2, bVar);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m36561h(C7742f c7742f, C7828b.b bVar) {
        C7741e.b bVarM35679A = c7742f.m35679A();
        C7741e.b bVarM35714T = c7742f.m35714T();
        f34136b = 0;
        f34137c = 0;
        c7742f.m35779v0();
        ArrayList arrayListM35916s1 = c7742f.m35916s1();
        int size = arrayListM35916s1.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C7741e) arrayListM35916s1.get(i8)).m35779v0();
        }
        boolean zM35806R1 = c7742f.m35806R1();
        if (bVarM35679A == C7741e.b.FIXED) {
            c7742f.m35691G0(0, c7742f.m35720W());
        } else {
            c7742f.m35693H0(0);
        }
        boolean z8 = false;
        boolean z9 = false;
        for (int i9 = 0; i9 < size; i9++) {
            C7741e c7741e = (C7741e) arrayListM35916s1.get(i9);
            if (c7741e instanceof C7744h) {
                C7744h c7744h = (C7744h) c7741e;
                if (c7744h.m35880t1() == 1) {
                    if (c7744h.m35881u1() != -1) {
                        c7744h.m35884x1(c7744h.m35881u1());
                    } else if (c7744h.m35882v1() != -1 && c7742f.mo35635n0()) {
                        c7744h.m35884x1(c7742f.m35720W() - c7744h.m35882v1());
                    } else if (c7742f.mo35635n0()) {
                        c7744h.m35884x1((int) ((c7744h.m35883w1() * c7742f.m35720W()) + 0.5f));
                    }
                    z8 = true;
                }
            } else if ((c7741e instanceof C7737a) && ((C7737a) c7741e).m35641y1() == 0) {
                z9 = true;
            }
        }
        if (z8) {
            for (int i10 = 0; i10 < size; i10++) {
                C7741e c7741e2 = (C7741e) arrayListM35916s1.get(i10);
                if (c7741e2 instanceof C7744h) {
                    C7744h c7744h2 = (C7744h) c7741e2;
                    if (c7744h2.m35880t1() == 1) {
                        m36555b(0, c7744h2, bVar, zM35806R1);
                    }
                }
            }
        }
        m36555b(0, c7742f, bVar, zM35806R1);
        if (z9) {
            for (int i11 = 0; i11 < size; i11++) {
                C7741e c7741e3 = (C7741e) arrayListM35916s1.get(i11);
                if (c7741e3 instanceof C7737a) {
                    C7737a c7737a = (C7737a) c7741e3;
                    if (c7737a.m35641y1() == 0) {
                        m36556c(0, c7737a, bVar, 0, zM35806R1);
                    }
                }
            }
        }
        if (bVarM35714T == C7741e.b.FIXED) {
            c7742f.m35697J0(0, c7742f.m35782x());
        } else {
            c7742f.m35695I0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            C7741e c7741e4 = (C7741e) arrayListM35916s1.get(i12);
            if (c7741e4 instanceof C7744h) {
                C7744h c7744h3 = (C7744h) c7741e4;
                if (c7744h3.m35880t1() == 0) {
                    if (c7744h3.m35881u1() != -1) {
                        c7744h3.m35884x1(c7744h3.m35881u1());
                    } else if (c7744h3.m35882v1() != -1 && c7742f.mo35636o0()) {
                        c7744h3.m35884x1(c7742f.m35782x() - c7744h3.m35882v1());
                    } else if (c7742f.mo35636o0()) {
                        c7744h3.m35884x1((int) ((c7744h3.m35883w1() * c7742f.m35782x()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((c7741e4 instanceof C7737a) && ((C7737a) c7741e4).m35641y1() == 1) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i13 = 0; i13 < size; i13++) {
                C7741e c7741e5 = (C7741e) arrayListM35916s1.get(i13);
                if (c7741e5 instanceof C7744h) {
                    C7744h c7744h4 = (C7744h) c7741e5;
                    if (c7744h4.m35880t1() == 0) {
                        m36562i(1, c7744h4, bVar);
                    }
                }
            }
        }
        m36562i(0, c7742f, bVar);
        if (z11) {
            for (int i14 = 0; i14 < size; i14++) {
                C7741e c7741e6 = (C7741e) arrayListM35916s1.get(i14);
                if (c7741e6 instanceof C7737a) {
                    C7737a c7737a2 = (C7737a) c7741e6;
                    if (c7737a2.m35641y1() == 1) {
                        m36556c(0, c7737a2, bVar, 1, zM35806R1);
                    }
                }
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            C7741e c7741e7 = (C7741e) arrayListM35916s1.get(i15);
            if (c7741e7.m35757m0() && m36554a(0, c7741e7)) {
                C7742f.m35789U1(0, c7741e7, bVar, f34135a, C7828b.a.f34089k);
                if (!(c7741e7 instanceof C7744h)) {
                    m36555b(0, c7741e7, bVar, zM35806R1);
                    m36562i(0, c7741e7, bVar);
                } else if (((C7744h) c7741e7).m35880t1() == 0) {
                    m36562i(0, c7741e7, bVar);
                } else {
                    m36555b(0, c7741e7, bVar, zM35806R1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m36562i(int i8, C7741e c7741e, C7828b.b bVar) {
        C7740d c7740d;
        C7740d c7740d2;
        C7740d c7740d3;
        C7740d c7740d4;
        if (c7741e.m35764p0()) {
            return;
        }
        boolean z8 = true;
        f34137c++;
        if (!(c7741e instanceof C7742f) && c7741e.m35757m0()) {
            int i9 = i8 + 1;
            if (m36554a(i9, c7741e)) {
                C7742f.m35789U1(i9, c7741e, bVar, new C7828b.a(), C7828b.a.f34089k);
            }
        }
        C7740d c7740dMo35761o = c7741e.mo35761o(C7740d.a.TOP);
        C7740d c7740dMo35761o2 = c7741e.mo35761o(C7740d.a.BOTTOM);
        int iM35652e = c7740dMo35761o.m35652e();
        int iM35652e2 = c7740dMo35761o2.m35652e();
        if (c7740dMo35761o.m35651d() != null && c7740dMo35761o.m35661n()) {
            for (C7740d c7740d5 : c7740dMo35761o.m35651d()) {
                C7741e c7741e2 = c7740d5.f33339d;
                int i10 = i8 + 1;
                boolean zM36554a = m36554a(i10, c7741e2);
                if (c7741e2.m35757m0() && zM36554a) {
                    C7742f.m35789U1(i10, c7741e2, bVar, new C7828b.a(), C7828b.a.f34089k);
                }
                boolean z9 = ((c7740d5 == c7741e2.f33381P && (c7740d4 = c7741e2.f33383R.f33341f) != null && c7740d4.m35661n()) || (c7740d5 == c7741e2.f33383R && (c7740d3 = c7741e2.f33381P.f33341f) != null && c7740d3.m35661n())) ? z8 : false;
                C7741e.b bVarM35714T = c7741e2.m35714T();
                boolean z10 = z8;
                C7741e.b bVar2 = C7741e.b.MATCH_CONSTRAINT;
                if (bVarM35714T != bVar2 || zM36554a) {
                    if (!c7741e2.m35757m0()) {
                        C7740d c7740d6 = c7741e2.f33381P;
                        if (c7740d5 == c7740d6 && c7741e2.f33383R.f33341f == null) {
                            int iM35653f = c7740d6.m35653f() + iM35652e;
                            c7741e2.m35697J0(iM35653f, c7741e2.m35782x() + iM35653f);
                            m36562i(i10, c7741e2, bVar);
                        } else {
                            C7740d c7740d7 = c7741e2.f33383R;
                            if (c7740d5 == c7740d7 && c7740d6.f33341f == null) {
                                int iM35653f2 = iM35652e - c7740d7.m35653f();
                                c7741e2.m35697J0(iM35653f2 - c7741e2.m35782x(), iM35653f2);
                                m36562i(i10, c7741e2, bVar);
                            } else if (z9 && !c7741e2.m35751k0()) {
                                m36559f(i10, bVar, c7741e2);
                            }
                        }
                    }
                } else if (c7741e2.m35714T() == bVar2 && c7741e2.f33362D >= 0 && c7741e2.f33360C >= 0 && ((c7741e2.m35718V() == 8 || (c7741e2.f33438x == 0 && c7741e2.m35778v() == 0.0f)) && !c7741e2.m35751k0() && !c7741e2.m35754l0() && z9 && !c7741e2.m35751k0())) {
                    m36560g(i10, c7741e, bVar, c7741e2);
                }
                z8 = z10;
            }
        }
        boolean z11 = z8;
        if (c7741e instanceof C7744h) {
            return;
        }
        if (c7740dMo35761o2.m35651d() != null && c7740dMo35761o2.m35661n()) {
            for (C7740d c7740d8 : c7740dMo35761o2.m35651d()) {
                C7741e c7741e3 = c7740d8.f33339d;
                int i11 = i8 + 1;
                boolean zM36554a2 = m36554a(i11, c7741e3);
                if (c7741e3.m35757m0() && zM36554a2) {
                    C7742f.m35789U1(i11, c7741e3, bVar, new C7828b.a(), C7828b.a.f34089k);
                }
                boolean z12 = ((c7740d8 == c7741e3.f33381P && (c7740d2 = c7741e3.f33383R.f33341f) != null && c7740d2.m35661n()) || (c7740d8 == c7741e3.f33383R && (c7740d = c7741e3.f33381P.f33341f) != null && c7740d.m35661n())) ? z11 : false;
                C7741e.b bVarM35714T2 = c7741e3.m35714T();
                C7741e.b bVar3 = C7741e.b.MATCH_CONSTRAINT;
                if (bVarM35714T2 != bVar3 || zM36554a2) {
                    if (!c7741e3.m35757m0()) {
                        C7740d c7740d9 = c7741e3.f33381P;
                        if (c7740d8 == c7740d9 && c7741e3.f33383R.f33341f == null) {
                            int iM35653f3 = c7740d9.m35653f() + iM35652e2;
                            c7741e3.m35697J0(iM35653f3, c7741e3.m35782x() + iM35653f3);
                            m36562i(i11, c7741e3, bVar);
                        } else {
                            C7740d c7740d10 = c7741e3.f33383R;
                            if (c7740d8 == c7740d10 && c7740d9.f33341f == null) {
                                int iM35653f4 = iM35652e2 - c7740d10.m35653f();
                                c7741e3.m35697J0(iM35653f4 - c7741e3.m35782x(), iM35653f4);
                                m36562i(i11, c7741e3, bVar);
                            } else if (z12 && !c7741e3.m35751k0()) {
                                m36559f(i11, bVar, c7741e3);
                            }
                        }
                    }
                } else if (c7741e3.m35714T() == bVar3 && c7741e3.f33362D >= 0 && c7741e3.f33360C >= 0 && (c7741e3.m35718V() == 8 || (c7741e3.f33438x == 0 && c7741e3.m35778v() == 0.0f))) {
                    if (!c7741e3.m35751k0() && !c7741e3.m35754l0() && z12 && !c7741e3.m35751k0()) {
                        m36560g(i11, c7741e, bVar, c7741e3);
                    }
                }
            }
        }
        C7740d c7740dMo35761o3 = c7741e.mo35761o(C7740d.a.BASELINE);
        if (c7740dMo35761o3.m35651d() != null && c7740dMo35761o3.m35661n()) {
            int iM35652e3 = c7740dMo35761o3.m35652e();
            for (C7740d c7740d11 : c7740dMo35761o3.m35651d()) {
                C7741e c7741e4 = c7740d11.f33339d;
                int i12 = i8 + 1;
                boolean zM36554a3 = m36554a(i12, c7741e4);
                if (c7741e4.m35757m0() && zM36554a3) {
                    C7742f.m35789U1(i12, c7741e4, bVar, new C7828b.a(), C7828b.a.f34089k);
                }
                if (c7741e4.m35714T() != C7741e.b.MATCH_CONSTRAINT || zM36554a3) {
                    if (!c7741e4.m35757m0() && c7740d11 == c7741e4.f33384S) {
                        c7741e4.m35689F0(c7740d11.m35653f() + iM35652e3);
                        m36562i(i12, c7741e4, bVar);
                    }
                }
            }
        }
        c7741e.m35770r0();
    }
}
