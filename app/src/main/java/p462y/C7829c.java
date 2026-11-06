package p462y;

import java.util.ArrayList;
import p453x.C7740d;
import p453x.C7741e;
import p453x.C7742f;

/* JADX INFO: renamed from: y.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7829c extends AbstractC7842p {

    /* JADX INFO: renamed from: k */
    ArrayList f34102k;

    /* JADX INFO: renamed from: l */
    private int f34103l;

    public C7829c(C7741e c7741e, int i8) {
        super(c7741e);
        this.f34102k = new ArrayList();
        this.f34170f = i8;
        m36527q();
    }

    /* JADX INFO: renamed from: q */
    private void m36527q() {
        C7741e c7741e;
        C7741e c7741e2 = this.f34166b;
        C7741e c7741eM35700L = c7741e2.m35700L(this.f34170f);
        while (true) {
            C7741e c7741e3 = c7741eM35700L;
            c7741e = c7741e2;
            c7741e2 = c7741e3;
            if (c7741e2 == null) {
                break;
            } else {
                c7741eM35700L = c7741e2.m35700L(this.f34170f);
            }
        }
        this.f34166b = c7741e;
        this.f34102k.add(c7741e.m35704N(this.f34170f));
        C7741e c7741eM35696J = c7741e.m35696J(this.f34170f);
        while (c7741eM35696J != null) {
            this.f34102k.add(c7741eM35696J.m35704N(this.f34170f));
            c7741eM35696J = c7741eM35696J.m35696J(this.f34170f);
        }
        ArrayList arrayList = this.f34102k;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            AbstractC7842p abstractC7842p = (AbstractC7842p) obj;
            int i9 = this.f34170f;
            if (i9 == 0) {
                abstractC7842p.f34166b.f33396c = this;
            } else if (i9 == 1) {
                abstractC7842p.f34166b.f33398d = this;
            }
        }
        if (this.f34170f == 0 && ((C7742f) this.f34166b.m35698K()).m35806R1() && this.f34102k.size() > 1) {
            ArrayList arrayList2 = this.f34102k;
            this.f34166b = ((AbstractC7842p) arrayList2.get(arrayList2.size() - 1)).f34166b;
        }
        this.f34103l = this.f34170f == 0 ? this.f34166b.m35784z() : this.f34166b.m35712S();
    }

    /* JADX INFO: renamed from: r */
    private C7741e m36528r() {
        for (int i8 = 0; i8 < this.f34102k.size(); i8++) {
            AbstractC7842p abstractC7842p = (AbstractC7842p) this.f34102k.get(i8);
            if (abstractC7842p.f34166b.m35718V() != 8) {
                return abstractC7842p.f34166b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private C7741e m36529s() {
        for (int size = this.f34102k.size() - 1; size >= 0; size--) {
            AbstractC7842p abstractC7842p = (AbstractC7842p) this.f34102k.get(size);
            if (abstractC7842p.f34166b.m35718V() != 8) {
                return abstractC7842p.f34166b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // p462y.AbstractC7842p, p462y.InterfaceC7830d
    /* JADX INFO: renamed from: a */
    public void mo36530a(InterfaceC7830d interfaceC7830d) {
        int i8;
        int i9;
        boolean z8;
        float f9;
        float f10;
        int i10;
        int i11;
        int i12;
        int i13;
        float f11;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z9;
        if (this.f34172h.f34122j && this.f34173i.f34122j) {
            C7741e c7741eM35698K = this.f34166b.m35698K();
            boolean zM35806R1 = c7741eM35698K instanceof C7742f ? ((C7742f) c7741eM35698K).m35806R1() : false;
            int i18 = this.f34173i.f34119g - this.f34172h.f34119g;
            int size = this.f34102k.size();
            int i19 = 0;
            while (true) {
                i8 = -1;
                i9 = 8;
                if (i19 >= size) {
                    i19 = -1;
                    break;
                } else if (((AbstractC7842p) this.f34102k.get(i19)).f34166b.m35718V() != 8) {
                    break;
                } else {
                    i19++;
                }
            }
            int i20 = size - 1;
            for (int i21 = i20; i21 >= 0; i21--) {
                if (((AbstractC7842p) this.f34102k.get(i21)).f34166b.m35718V() != 8) {
                    i8 = i21;
                    break;
                }
            }
            int i22 = 0;
            while (true) {
                if (i22 >= 2) {
                    z8 = zM35806R1;
                    f9 = 0.0f;
                    f10 = 0.0f;
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                    break;
                }
                int i23 = 0;
                i11 = 0;
                i12 = 0;
                int i24 = 0;
                f10 = 0.0f;
                while (i23 < size) {
                    AbstractC7842p abstractC7842p = (AbstractC7842p) this.f34102k.get(i23);
                    if (abstractC7842p.f34166b.m35718V() == i9) {
                        z9 = zM35806R1;
                    } else {
                        i24++;
                        if (i23 > 0 && i23 >= i19) {
                            i11 += abstractC7842p.f34172h.f34118f;
                        }
                        C7833g c7833g = abstractC7842p.f34169e;
                        int i25 = c7833g.f34119g;
                        boolean z10 = abstractC7842p.f34168d != C7741e.b.MATCH_CONSTRAINT;
                        if (z10) {
                            int i26 = this.f34170f;
                            if (i26 == 0 && !abstractC7842p.f34166b.f33400e.f34169e.f34122j) {
                                return;
                            }
                            if (i26 == 1 && !abstractC7842p.f34166b.f33402f.f34169e.f34122j) {
                                return;
                            } else {
                                z9 = zM35806R1;
                            }
                        } else {
                            z9 = zM35806R1;
                            if (abstractC7842p.f34165a == 1 && i22 == 0) {
                                i25 = c7833g.f34134m;
                                i12++;
                            } else if (c7833g.f34122j) {
                            }
                            z10 = true;
                        }
                        if (z10) {
                            i11 += i25;
                        } else {
                            i12++;
                            float f12 = abstractC7842p.f34166b.f33363D0[this.f34170f];
                            if (f12 >= 0.0f) {
                                f10 += f12;
                            }
                        }
                        if (i23 < i20 && i23 < i8) {
                            i11 += -abstractC7842p.f34173i.f34118f;
                        }
                    }
                    i23++;
                    zM35806R1 = z9;
                    i9 = 8;
                }
                z8 = zM35806R1;
                f9 = 0.0f;
                if (i11 < i18 || i12 == 0) {
                    i10 = i24;
                    break;
                } else {
                    i22++;
                    zM35806R1 = z8;
                    i9 = 8;
                }
            }
            int i27 = this.f34172h.f34119g;
            if (z8) {
                i27 = this.f34173i.f34119g;
            }
            float f13 = 0.5f;
            if (i11 > i18) {
                i27 = z8 ? i27 + ((int) (((i11 - i18) / 2.0f) + 0.5f)) : i27 - ((int) (((i11 - i18) / 2.0f) + 0.5f));
            }
            if (i12 > 0) {
                float f14 = i18 - i11;
                int i28 = (int) ((f14 / i12) + 0.5f);
                int i29 = 0;
                int i30 = 0;
                while (i29 < size) {
                    AbstractC7842p abstractC7842p2 = (AbstractC7842p) this.f34102k.get(i29);
                    float f15 = f13;
                    int i31 = i27;
                    if (abstractC7842p2.f34166b.m35718V() != 8 && abstractC7842p2.f34168d == C7741e.b.MATCH_CONSTRAINT) {
                        C7833g c7833g2 = abstractC7842p2.f34169e;
                        if (c7833g2.f34122j) {
                            i28 = i28;
                            i30 = i30;
                        } else {
                            int i32 = f10 > f9 ? (int) (((abstractC7842p2.f34166b.f33363D0[this.f34170f] * f14) / f10) + f15) : i28;
                            if (this.f34170f == 0) {
                                C7741e c7741e = abstractC7842p2.f34166b;
                                i16 = c7741e.f33356A;
                                i17 = c7741e.f33442z;
                            } else {
                                C7741e c7741e2 = abstractC7842p2.f34166b;
                                i16 = c7741e2.f33362D;
                                i17 = c7741e2.f33360C;
                            }
                            int i33 = i30;
                            int iMax = Math.max(i17, abstractC7842p2.f34165a == 1 ? Math.min(i32, c7833g2.f34134m) : i32);
                            if (i16 > 0) {
                                iMax = Math.min(i16, iMax);
                            }
                            if (iMax != i32) {
                                i30 = i33 + 1;
                                i32 = iMax;
                            } else {
                                i30 = i33;
                            }
                            abstractC7842p2.f34169e.mo36552d(i32);
                        }
                    } else {
                        i28 = i28;
                        i30 = i30;
                    }
                    i29++;
                    f13 = f15;
                    i27 = i31;
                    f14 = f14;
                    i28 = i28;
                }
                i13 = i27;
                f11 = f13;
                int i34 = i30;
                if (i34 > 0) {
                    i12 -= i34;
                    i11 = 0;
                    for (int i35 = 0; i35 < size; i35++) {
                        AbstractC7842p abstractC7842p3 = (AbstractC7842p) this.f34102k.get(i35);
                        if (abstractC7842p3.f34166b.m35718V() != 8) {
                            if (i35 > 0 && i35 >= i19) {
                                i11 += abstractC7842p3.f34172h.f34118f;
                            }
                            i11 += abstractC7842p3.f34169e.f34119g;
                            if (i35 < i20 && i35 < i8) {
                                i11 += -abstractC7842p3.f34173i.f34118f;
                            }
                        }
                    }
                }
                i15 = 2;
                if (this.f34103l == 2 && i34 == 0) {
                    i14 = 0;
                    this.f34103l = 0;
                } else {
                    i14 = 0;
                }
            } else {
                i13 = i27;
                f11 = 0.5f;
                i14 = 0;
                i15 = 2;
            }
            if (i11 > i18) {
                this.f34103l = i15;
            }
            if (i10 > 0 && i12 == 0 && i19 == i8) {
                this.f34103l = i15;
            }
            int i36 = this.f34103l;
            if (i36 == 1) {
                int i37 = i10 > 1 ? (i18 - i11) / (i10 - 1) : i10 == 1 ? (i18 - i11) / 2 : i14;
                if (i12 > 0) {
                    i37 = i14;
                }
                int i38 = i13;
                while (i14 < size) {
                    AbstractC7842p abstractC7842p4 = (AbstractC7842p) this.f34102k.get(z8 ? size - (i14 + 1) : i14);
                    if (abstractC7842p4.f34166b.m35718V() == 8) {
                        abstractC7842p4.f34172h.mo36552d(i38);
                        abstractC7842p4.f34173i.mo36552d(i38);
                    } else {
                        if (i14 > 0) {
                            i38 = z8 ? i38 - i37 : i38 + i37;
                        }
                        if (i14 > 0 && i14 >= i19) {
                            i38 = z8 ? i38 - abstractC7842p4.f34172h.f34118f : i38 + abstractC7842p4.f34172h.f34118f;
                        }
                        if (z8) {
                            abstractC7842p4.f34173i.mo36552d(i38);
                        } else {
                            abstractC7842p4.f34172h.mo36552d(i38);
                        }
                        C7833g c7833g3 = abstractC7842p4.f34169e;
                        int i39 = c7833g3.f34119g;
                        if (abstractC7842p4.f34168d == C7741e.b.MATCH_CONSTRAINT && abstractC7842p4.f34165a == 1) {
                            i39 = c7833g3.f34134m;
                        }
                        i38 = z8 ? i38 - i39 : i38 + i39;
                        if (z8) {
                            abstractC7842p4.f34172h.mo36552d(i38);
                        } else {
                            abstractC7842p4.f34173i.mo36552d(i38);
                        }
                        abstractC7842p4.f34171g = true;
                        if (i14 < i20 && i14 < i8) {
                            i38 = z8 ? i38 - (-abstractC7842p4.f34173i.f34118f) : i38 + (-abstractC7842p4.f34173i.f34118f);
                        }
                    }
                    i14++;
                }
                return;
            }
            if (i36 == 0) {
                int i40 = (i18 - i11) / (i10 + 1);
                if (i12 > 0) {
                    i40 = i14;
                }
                int i41 = i13;
                while (i14 < size) {
                    AbstractC7842p abstractC7842p5 = (AbstractC7842p) this.f34102k.get(z8 ? size - (i14 + 1) : i14);
                    if (abstractC7842p5.f34166b.m35718V() == 8) {
                        abstractC7842p5.f34172h.mo36552d(i41);
                        abstractC7842p5.f34173i.mo36552d(i41);
                    } else {
                        int i42 = z8 ? i41 - i40 : i41 + i40;
                        if (i14 > 0 && i14 >= i19) {
                            i42 = z8 ? i42 - abstractC7842p5.f34172h.f34118f : i42 + abstractC7842p5.f34172h.f34118f;
                        }
                        if (z8) {
                            abstractC7842p5.f34173i.mo36552d(i42);
                        } else {
                            abstractC7842p5.f34172h.mo36552d(i42);
                        }
                        C7833g c7833g4 = abstractC7842p5.f34169e;
                        int iMin = c7833g4.f34119g;
                        if (abstractC7842p5.f34168d == C7741e.b.MATCH_CONSTRAINT && abstractC7842p5.f34165a == 1) {
                            iMin = Math.min(iMin, c7833g4.f34134m);
                        }
                        i41 = z8 ? i42 - iMin : i42 + iMin;
                        if (z8) {
                            abstractC7842p5.f34172h.mo36552d(i41);
                        } else {
                            abstractC7842p5.f34173i.mo36552d(i41);
                        }
                        if (i14 < i20 && i14 < i8) {
                            i41 = z8 ? i41 - (-abstractC7842p5.f34173i.f34118f) : i41 + (-abstractC7842p5.f34173i.f34118f);
                        }
                    }
                    i14++;
                }
                return;
            }
            if (i36 == 2) {
                float fM35783y = this.f34170f == 0 ? this.f34166b.m35783y() : this.f34166b.m35710R();
                if (z8) {
                    fM35783y = 1.0f - fM35783y;
                }
                int i43 = (int) (((i18 - i11) * fM35783y) + f11);
                if (i43 < 0 || i12 > 0) {
                    i43 = i14;
                }
                int i44 = z8 ? i13 - i43 : i13 + i43;
                while (i14 < size) {
                    AbstractC7842p abstractC7842p6 = (AbstractC7842p) this.f34102k.get(z8 ? size - (i14 + 1) : i14);
                    if (abstractC7842p6.f34166b.m35718V() == 8) {
                        abstractC7842p6.f34172h.mo36552d(i44);
                        abstractC7842p6.f34173i.mo36552d(i44);
                    } else {
                        if (i14 > 0 && i14 >= i19) {
                            i44 = z8 ? i44 - abstractC7842p6.f34172h.f34118f : i44 + abstractC7842p6.f34172h.f34118f;
                        }
                        if (z8) {
                            abstractC7842p6.f34173i.mo36552d(i44);
                        } else {
                            abstractC7842p6.f34172h.mo36552d(i44);
                        }
                        C7833g c7833g5 = abstractC7842p6.f34169e;
                        int i45 = c7833g5.f34119g;
                        if (abstractC7842p6.f34168d == C7741e.b.MATCH_CONSTRAINT && abstractC7842p6.f34165a == 1) {
                            i45 = c7833g5.f34134m;
                        }
                        i44 = z8 ? i44 - i45 : i44 + i45;
                        if (z8) {
                            abstractC7842p6.f34172h.mo36552d(i44);
                        } else {
                            abstractC7842p6.f34173i.mo36552d(i44);
                        }
                        if (i14 < i20 && i14 < i8) {
                            i44 = z8 ? i44 - (-abstractC7842p6.f34173i.f34118f) : i44 + (-abstractC7842p6.f34173i.f34118f);
                        }
                    }
                    i14++;
                }
            }
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: d */
    void mo36531d() {
        ArrayList arrayList = this.f34102k;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC7842p) obj).mo36531d();
        }
        int size2 = this.f34102k.size();
        if (size2 < 1) {
            return;
        }
        C7741e c7741e = ((AbstractC7842p) this.f34102k.get(0)).f34166b;
        C7741e c7741e2 = ((AbstractC7842p) this.f34102k.get(size2 - 1)).f34166b;
        if (this.f34170f == 0) {
            C7740d c7740d = c7741e.f33380O;
            C7740d c7740d2 = c7741e2.f33382Q;
            C7832f c7832fM36591i = m36591i(c7740d, 0);
            int iM35653f = c7740d.m35653f();
            C7741e c7741eM36528r = m36528r();
            if (c7741eM36528r != null) {
                iM35653f = c7741eM36528r.f33380O.m35653f();
            }
            if (c7832fM36591i != null) {
                m36587b(this.f34172h, c7832fM36591i, iM35653f);
            }
            C7832f c7832fM36591i2 = m36591i(c7740d2, 0);
            int iM35653f2 = c7740d2.m35653f();
            C7741e c7741eM36529s = m36529s();
            if (c7741eM36529s != null) {
                iM35653f2 = c7741eM36529s.f33382Q.m35653f();
            }
            if (c7832fM36591i2 != null) {
                m36587b(this.f34173i, c7832fM36591i2, -iM35653f2);
            }
        } else {
            C7740d c7740d3 = c7741e.f33381P;
            C7740d c7740d4 = c7741e2.f33383R;
            C7832f c7832fM36591i3 = m36591i(c7740d3, 1);
            int iM35653f3 = c7740d3.m35653f();
            C7741e c7741eM36528r2 = m36528r();
            if (c7741eM36528r2 != null) {
                iM35653f3 = c7741eM36528r2.f33381P.m35653f();
            }
            if (c7832fM36591i3 != null) {
                m36587b(this.f34172h, c7832fM36591i3, iM35653f3);
            }
            C7832f c7832fM36591i4 = m36591i(c7740d4, 1);
            int iM35653f4 = c7740d4.m35653f();
            C7741e c7741eM36529s2 = m36529s();
            if (c7741eM36529s2 != null) {
                iM35653f4 = c7741eM36529s2.f33383R.m35653f();
            }
            if (c7832fM36591i4 != null) {
                m36587b(this.f34173i, c7832fM36591i4, -iM35653f4);
            }
        }
        this.f34172h.f34113a = this;
        this.f34173i.f34113a = this;
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: e */
    public void mo36532e() {
        for (int i8 = 0; i8 < this.f34102k.size(); i8++) {
            ((AbstractC7842p) this.f34102k.get(i8)).mo36532e();
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: f */
    void mo36533f() {
        this.f34167c = null;
        ArrayList arrayList = this.f34102k;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC7842p) obj).mo36533f();
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: j */
    public long mo36534j() {
        int size = this.f34102k.size();
        long jMo36534j = 0;
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC7842p abstractC7842p = (AbstractC7842p) this.f34102k.get(i8);
            jMo36534j = jMo36534j + ((long) abstractC7842p.f34172h.f34118f) + abstractC7842p.mo36534j() + ((long) abstractC7842p.f34173i.f34118f);
        }
        return jMo36534j;
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: m */
    boolean mo36535m() {
        int size = this.f34102k.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (!((AbstractC7842p) this.f34102k.get(i8)).mo36535m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f34170f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.f34102k;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            sb.append("<");
            sb.append((AbstractC7842p) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
