package p462y;

import java.util.ArrayList;
import java.util.Iterator;
import p453x.AbstractC7746j;
import p453x.C7737a;
import p453x.C7740d;
import p453x.C7741e;
import p453x.C7742f;
import p453x.C7743g;
import p453x.C7744h;

/* JADX INFO: renamed from: y.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7835i {
    /* JADX INFO: renamed from: a */
    public static C7841o m36563a(C7741e c7741e, int i8, ArrayList arrayList, C7841o c7841o) {
        int iM35891t1;
        int i9 = i8 == 0 ? c7741e.f33373I0 : c7741e.f33375J0;
        if (i9 != -1 && (c7841o == null || i9 != c7841o.m36580c())) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                C7841o c7841o2 = (C7841o) arrayList.get(i10);
                if (c7841o2.m36580c() == i9) {
                    if (c7841o != null) {
                        c7841o.m36583g(i8, c7841o2);
                        arrayList.remove(c7841o);
                    }
                    c7841o = c7841o2;
                    break;
                }
            }
        } else if (i9 != -1) {
            return c7841o;
        }
        if (c7841o == null) {
            if ((c7741e instanceof AbstractC7746j) && (iM35891t1 = ((AbstractC7746j) c7741e).m35891t1(i8)) != -1) {
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    C7841o c7841o3 = (C7841o) arrayList.get(i11);
                    if (c7841o3.m36580c() == iM35891t1) {
                        c7841o = c7841o3;
                        break;
                    }
                }
            }
            if (c7841o == null) {
                c7841o = new C7841o(i8);
            }
            arrayList.add(c7841o);
        }
        if (c7841o.m36578a(c7741e)) {
            if (c7741e instanceof C7744h) {
                C7744h c7744h = (C7744h) c7741e;
                c7744h.m35879s1().m35650c(c7744h.m35880t1() == 0 ? 1 : 0, arrayList, c7841o);
            }
            if (i8 == 0) {
                c7741e.f33373I0 = c7841o.m36580c();
                c7741e.f33380O.m35650c(i8, arrayList, c7841o);
                c7741e.f33382Q.m35650c(i8, arrayList, c7841o);
            } else {
                c7741e.f33375J0 = c7841o.m36580c();
                c7741e.f33381P.m35650c(i8, arrayList, c7841o);
                c7741e.f33384S.m35650c(i8, arrayList, c7841o);
                c7741e.f33383R.m35650c(i8, arrayList, c7841o);
            }
            c7741e.f33387V.m35650c(i8, arrayList, c7841o);
        }
        return c7841o;
    }

    /* JADX INFO: renamed from: b */
    private static C7841o m36564b(ArrayList arrayList, int i8) {
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C7841o c7841o = (C7841o) arrayList.get(i9);
            if (i8 == c7841o.m36580c()) {
                return c7841o;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0341  */
    /* JADX INFO: renamed from: c */
    public static boolean m36565c(C7742f c7742f, C7828b.b bVar) {
        C7841o c7841o;
        boolean z8;
        C7841o c7841o2;
        ArrayList arrayListM35916s1 = c7742f.m35916s1();
        int size = arrayListM35916s1.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            C7741e c7741e = (C7741e) arrayListM35916s1.get(i9);
            if (!m36566d(c7742f.m35679A(), c7742f.m35714T(), c7741e.m35679A(), c7741e.m35714T()) || (c7741e instanceof C7743g)) {
                return false;
            }
        }
        int i10 = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i10 < size) {
            C7741e c7741e2 = (C7741e) arrayListM35916s1.get(i10);
            if (!m36566d(c7742f.m35679A(), c7742f.m35714T(), c7741e2.m35679A(), c7741e2.m35714T())) {
                C7742f.m35789U1(i8, c7741e2, bVar, c7742f.f33479p1, C7828b.a.f34089k);
            }
            boolean z9 = c7741e2 instanceof C7744h;
            if (z9) {
                C7744h c7744h = (C7744h) c7741e2;
                if (c7744h.m35880t1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(c7744h);
                }
                if (c7744h.m35880t1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c7744h);
                }
            }
            if (c7741e2 instanceof AbstractC7746j) {
                if (c7741e2 instanceof C7737a) {
                    C7737a c7737a = (C7737a) c7741e2;
                    if (c7737a.m35641y1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c7737a);
                    }
                    if (c7737a.m35641y1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(c7737a);
                    }
                } else {
                    AbstractC7746j abstractC7746j = (AbstractC7746j) c7741e2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(abstractC7746j);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(abstractC7746j);
                }
            }
            if (c7741e2.f33380O.f33341f == null && c7741e2.f33382Q.f33341f == null && !z9 && !(c7741e2 instanceof C7737a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(c7741e2);
            }
            if (c7741e2.f33381P.f33341f == null && c7741e2.f33383R.f33341f == null && c7741e2.f33384S.f33341f == null && !z9 && !(c7741e2 instanceof C7737a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(c7741e2);
            }
            i10++;
            i8 = 0;
        }
        ArrayList arrayList7 = new ArrayList();
        if (arrayList != null) {
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj = arrayList.get(i11);
                i11++;
                m36563a((C7744h) obj, 0, arrayList7, null);
            }
        }
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                AbstractC7746j abstractC7746j2 = (AbstractC7746j) obj2;
                C7841o c7841oM36563a = m36563a(abstractC7746j2, 0, arrayList7, null);
                abstractC7746j2.m35890s1(arrayList7, 0, c7841oM36563a);
                c7841oM36563a.m36579b(arrayList7);
            }
        }
        C7740d c7740dMo35761o = c7742f.mo35761o(C7740d.a.LEFT);
        if (c7740dMo35761o.m35651d() != null) {
            Iterator it = c7740dMo35761o.m35651d().iterator();
            while (it.hasNext()) {
                m36563a(((C7740d) it.next()).f33339d, 0, arrayList7, null);
            }
        }
        C7740d c7740dMo35761o2 = c7742f.mo35761o(C7740d.a.RIGHT);
        if (c7740dMo35761o2.m35651d() != null) {
            Iterator it2 = c7740dMo35761o2.m35651d().iterator();
            while (it2.hasNext()) {
                m36563a(((C7740d) it2.next()).f33339d, 0, arrayList7, null);
            }
        }
        C7740d c7740dMo35761o3 = c7742f.mo35761o(C7740d.a.CENTER);
        if (c7740dMo35761o3.m35651d() != null) {
            Iterator it3 = c7740dMo35761o3.m35651d().iterator();
            while (it3.hasNext()) {
                m36563a(((C7740d) it3.next()).f33339d, 0, arrayList7, null);
            }
        }
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            int i13 = 0;
            while (i13 < size4) {
                Object obj3 = arrayList5.get(i13);
                i13++;
                m36563a((C7741e) obj3, 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i14 = 0;
            while (i14 < size5) {
                Object obj4 = arrayList3.get(i14);
                i14++;
                m36563a((C7744h) obj4, 1, arrayList7, null);
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            int i15 = 0;
            while (i15 < size6) {
                Object obj5 = arrayList4.get(i15);
                i15++;
                AbstractC7746j abstractC7746j3 = (AbstractC7746j) obj5;
                C7841o c7841oM36563a2 = m36563a(abstractC7746j3, 1, arrayList7, null);
                abstractC7746j3.m35890s1(arrayList7, 1, c7841oM36563a2);
                c7841oM36563a2.m36579b(arrayList7);
            }
        }
        C7740d c7740dMo35761o4 = c7742f.mo35761o(C7740d.a.TOP);
        if (c7740dMo35761o4.m35651d() != null) {
            Iterator it4 = c7740dMo35761o4.m35651d().iterator();
            while (it4.hasNext()) {
                m36563a(((C7740d) it4.next()).f33339d, 1, arrayList7, null);
            }
        }
        C7740d c7740dMo35761o5 = c7742f.mo35761o(C7740d.a.BASELINE);
        if (c7740dMo35761o5.m35651d() != null) {
            Iterator it5 = c7740dMo35761o5.m35651d().iterator();
            while (it5.hasNext()) {
                m36563a(((C7740d) it5.next()).f33339d, 1, arrayList7, null);
            }
        }
        C7740d c7740dMo35761o6 = c7742f.mo35761o(C7740d.a.BOTTOM);
        if (c7740dMo35761o6.m35651d() != null) {
            Iterator it6 = c7740dMo35761o6.m35651d().iterator();
            while (it6.hasNext()) {
                m36563a(((C7740d) it6.next()).f33339d, 1, arrayList7, null);
            }
        }
        C7740d c7740dMo35761o7 = c7742f.mo35761o(C7740d.a.CENTER);
        if (c7740dMo35761o7.m35651d() != null) {
            Iterator it7 = c7740dMo35761o7.m35651d().iterator();
            while (it7.hasNext()) {
                m36563a(((C7740d) it7.next()).f33339d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            int size7 = arrayList6.size();
            int i16 = 0;
            while (i16 < size7) {
                Object obj6 = arrayList6.get(i16);
                i16++;
                m36563a((C7741e) obj6, 1, arrayList7, null);
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            C7741e c7741e3 = (C7741e) arrayListM35916s1.get(i17);
            if (c7741e3.m35773s0()) {
                C7841o c7841oM36564b = m36564b(arrayList7, c7741e3.f33373I0);
                C7841o c7841oM36564b2 = m36564b(arrayList7, c7741e3.f33375J0);
                if (c7841oM36564b != null && c7841oM36564b2 != null) {
                    c7841oM36564b.m36583g(0, c7841oM36564b2);
                    c7841oM36564b2.m36585i(2);
                    arrayList7.remove(c7841oM36564b);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (c7742f.m35679A() == C7741e.b.WRAP_CONTENT) {
            int size8 = arrayList7.size();
            c7841o = null;
            int i18 = 0;
            int i19 = 0;
            while (i19 < size8) {
                Object obj7 = arrayList7.get(i19);
                i19++;
                C7841o c7841o3 = (C7841o) obj7;
                if (c7841o3.m36581d() != 1) {
                    c7841o3.m36584h(false);
                    int iM36582f = c7841o3.m36582f(c7742f.m35801M1(), 0);
                    if (iM36582f > i18) {
                        c7841o = c7841o3;
                        i18 = iM36582f;
                    }
                }
            }
            if (c7841o != null) {
                c7742f.m35709Q0(C7741e.b.FIXED);
                c7742f.m35755l1(i18);
                c7841o.m36584h(true);
            } else {
                c7841o = null;
            }
        } else {
            c7841o = null;
        }
        if (c7742f.m35714T() == C7741e.b.WRAP_CONTENT) {
            int size9 = arrayList7.size();
            c7841o2 = null;
            int i20 = 0;
            int i21 = 0;
            while (i20 < size9) {
                Object obj8 = arrayList7.get(i20);
                i20++;
                C7841o c7841o4 = (C7841o) obj8;
                if (c7841o4.m36581d() != 0) {
                    c7841o4.m36584h(false);
                    int iM36582f2 = c7841o4.m36582f(c7742f.m35801M1(), 1);
                    if (iM36582f2 > i21) {
                        c7841o2 = c7841o4;
                        i21 = iM36582f2;
                    }
                }
            }
            z8 = true;
            if (c7841o2 != null) {
                c7742f.m35744h1(C7741e.b.FIXED);
                c7742f.m35703M0(i21);
                c7841o2.m36584h(true);
            }
            if (c7841o == null || c7841o2 != null) {
                return z8;
            }
            return false;
        }
        z8 = true;
        c7841o2 = null;
        if (c7841o == null) {
        }
        return z8;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m36566d(C7741e.b bVar, C7741e.b bVar2, C7741e.b bVar3, C7741e.b bVar4) {
        C7741e.b bVar5;
        C7741e.b bVar6;
        C7741e.b bVar7 = C7741e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = C7741e.b.WRAP_CONTENT) || (bVar3 == C7741e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = C7741e.b.WRAP_CONTENT) || (bVar4 == C7741e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
