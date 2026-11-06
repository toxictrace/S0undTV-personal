package p475z3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p004A3.InterfaceC0019a;
import p013B3.InterfaceC0181a;
import p013B3.InterfaceC0182b;
import p049F3.C0483b;
import p049F3.C0487f;
import p305g7.AbstractC6232n;
import p448w3.C7724i;
import p457x3.AbstractC7765a;
import p457x3.AbstractC7772h;
import p457x3.C7773i;

/* JADX INFO: renamed from: z3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7997a implements InterfaceC8000d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0019a f35430a;

    /* JADX INFO: renamed from: b */
    private final List f35431b;

    public C7997a(InterfaceC0019a interfaceC0019a) {
        AbstractC6232n.m31003e(interfaceC0019a, "chart");
        this.f35430a = interfaceC0019a;
        this.f35431b = new ArrayList();
    }

    @Override // p475z3.InterfaceC8000d
    /* JADX INFO: renamed from: a */
    public C7998b mo37492a(float f9, float f10) {
        C0483b c0483bM37501j = m37501j(f9, f10);
        float f11 = (float) c0483bM37501j.f2070p;
        C0483b.f2068r.m2344b(c0483bM37501j);
        return m37497f(f11, f9, f10);
    }

    /* JADX INFO: renamed from: b */
    protected List m37493b(InterfaceC0182b interfaceC0182b, int i8, float f9, AbstractC7772h.a aVar) {
        C7773i c7773iMo692e0;
        AbstractC6232n.m31003e(interfaceC0182b, "set");
        AbstractC6232n.m31003e(aVar, "rounding");
        ArrayList arrayList = new ArrayList();
        List<C7773i> listMo678P = interfaceC0182b.mo678P(f9);
        if (listMo678P.isEmpty() && (c7773iMo692e0 = interfaceC0182b.mo692e0(f9, Float.NaN, aVar)) != null) {
            listMo678P = interfaceC0182b.mo678P(c7773iMo692e0.m36072e());
        }
        if (!listMo678P.isEmpty()) {
            for (C7773i c7773i : listMo678P) {
                C0483b c0483bM2363a = this.f35430a.mo70a(interfaceC0182b.mo683V()).m2363a(c7773i.m36072e(), c7773i.m36040d());
                arrayList.add(new C7998b(c7773i.m36072e(), c7773i.m36040d(), (float) c0483bM2363a.f2070p, (float) c0483bM2363a.f2071q, i8, interfaceC0182b.mo683V()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final C7998b m37494c(List list, float f9, float f10, C7724i.a aVar, float f11) {
        AbstractC6232n.m31003e(list, "closestValues");
        Iterator it = list.iterator();
        C7998b c7998b = null;
        while (it.hasNext()) {
            C7998b c7998b2 = (C7998b) it.next();
            if (aVar == null || c7998b2.m37503b() == aVar) {
                float fM37496e = m37496e(f9, f10, c7998b2.m37506e(), c7998b2.m37508g());
                if (fM37496e < f11) {
                    c7998b = c7998b2;
                    f11 = fM37496e;
                }
            }
        }
        return c7998b;
    }

    /* JADX INFO: renamed from: d */
    protected AbstractC7765a m37495d() {
        return this.f35430a.getData();
    }

    /* JADX INFO: renamed from: e */
    protected float m37496e(float f9, float f10, float f11, float f12) {
        return (float) Math.hypot(f9 - f11, f10 - f12);
    }

    /* JADX INFO: renamed from: f */
    protected C7998b m37497f(float f9, float f10, float f11) {
        List listM37499h = m37499h(f9, f10, f11);
        if (listM37499h.isEmpty()) {
            return null;
        }
        C7724i.a aVar = C7724i.a.LEFT;
        float fM37500i = m37500i(listM37499h, f11, aVar);
        C7724i.a aVar2 = C7724i.a.RIGHT;
        return m37494c(listM37499h, f10, f11, fM37500i < m37500i(listM37499h, f11, aVar2) ? aVar : aVar2, C0487f.f2093a.m2378e(this.f35430a.getMaxHighlightDistance()));
    }

    /* JADX INFO: renamed from: g */
    protected float m37498g(C7998b c7998b) {
        AbstractC6232n.m31003e(c7998b, "h");
        return c7998b.m37508g();
    }

    /* JADX INFO: renamed from: h */
    protected List m37499h(float f9, float f10, float f11) {
        this.f35431b.clear();
        AbstractC7765a abstractC7765aM37495d = m37495d();
        if (abstractC7765aM37495d == null) {
            return this.f35431b;
        }
        int iM36047g = abstractC7765aM37495d.m36047g();
        for (int i8 = 0; i8 < iM36047g; i8++) {
            InterfaceC0181a interfaceC0181a = (InterfaceC0181a) abstractC7765aM37495d.m36046f(i8);
            if (interfaceC0181a != null && interfaceC0181a.mo690c0()) {
                this.f35431b.addAll(m37493b(interfaceC0181a, i8, f9, AbstractC7772h.a.CLOSEST));
            }
        }
        return this.f35431b;
    }

    /* JADX INFO: renamed from: i */
    protected final float m37500i(List list, float f9, C7724i.a aVar) {
        AbstractC6232n.m31003e(list, "closestValues");
        AbstractC6232n.m31003e(aVar, "axis");
        Iterator it = list.iterator();
        float f10 = Float.MAX_VALUE;
        while (it.hasNext()) {
            C7998b c7998b = (C7998b) it.next();
            if (c7998b.m37503b() == aVar) {
                float fAbs = Math.abs(m37498g(c7998b) - f9);
                if (fAbs < f10) {
                    f10 = fAbs;
                }
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: j */
    protected final C0483b m37501j(float f9, float f10) {
        return this.f35430a.mo70a(C7724i.a.LEFT).m2364b(f9, f10);
    }
}
