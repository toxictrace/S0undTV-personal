package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p081J.AbstractC1182a;
import p404r4.AbstractC7133a;
import p440v4.InterfaceC7490a;

/* JADX INFO: renamed from: com.google.android.material.carousel.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5418f {

    /* JADX INFO: renamed from: a */
    private final C5417e f23315a;

    /* JADX INFO: renamed from: b */
    private final List f23316b;

    /* JADX INFO: renamed from: c */
    private final List f23317c;

    /* JADX INFO: renamed from: d */
    private final float[] f23318d;

    /* JADX INFO: renamed from: e */
    private final float[] f23319e;

    /* JADX INFO: renamed from: f */
    private final float f23320f;

    /* JADX INFO: renamed from: g */
    private final float f23321g;

    /* JADX INFO: renamed from: com.google.android.material.carousel.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f23322a;

        static {
            int[] iArr = new int[AbstractC5415c.a.values().length];
            f23322a = iArr;
            try {
                iArr[AbstractC5415c.a.CONTAINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private C5418f(C5417e c5417e, List list, List list2) {
        this.f23315a = c5417e;
        this.f23316b = Collections.unmodifiableList(list);
        this.f23317c = Collections.unmodifiableList(list2);
        float f9 = ((C5417e) list.get(list.size() - 1)).m26610d().f23307a - c5417e.m26610d().f23307a;
        this.f23320f = f9;
        float f10 = c5417e.m26617k().f23307a - ((C5417e) list2.get(list2.size() - 1)).m26617k().f23307a;
        this.f23321g = f10;
        this.f23318d = m26638m(f9, list, true);
        this.f23319e = m26638m(f10, list2, false);
    }

    /* JADX INFO: renamed from: a */
    private C5417e m26632a(List list, float f9, float[] fArr) {
        float[] fArrM26640o = m26640o(list, f9, fArr);
        return fArrM26640o[0] >= 0.5f ? (C5417e) list.get((int) fArrM26640o[2]) : (C5417e) list.get((int) fArrM26640o[1]);
    }

    /* JADX INFO: renamed from: b */
    private static int m26633b(C5417e c5417e, float f9) {
        for (int iM26616j = c5417e.m26616j(); iM26616j < c5417e.m26614h().size(); iM26616j++) {
            if (f9 == ((C5417e.c) c5417e.m26614h().get(iM26616j)).f23309c) {
                return iM26616j;
            }
        }
        return c5417e.m26614h().size() - 1;
    }

    /* JADX INFO: renamed from: c */
    private static int m26634c(C5417e c5417e) {
        for (int i8 = 0; i8 < c5417e.m26614h().size(); i8++) {
            if (!((C5417e.c) c5417e.m26614h().get(i8)).f23311e) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private static int m26635d(C5417e c5417e, float f9) {
        for (int iM26609c = c5417e.m26609c() - 1; iM26609c >= 0; iM26609c--) {
            if (f9 == ((C5417e.c) c5417e.m26614h().get(iM26609c)).f23309c) {
                return iM26609c;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    private static int m26636e(C5417e c5417e) {
        for (int size = c5417e.m26614h().size() - 1; size >= 0; size--) {
            if (!((C5417e.c) c5417e.m26614h().get(size)).f23311e) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    static C5418f m26637f(InterfaceC7490a interfaceC7490a, C5417e c5417e, float f9, float f10, float f11, AbstractC5415c.a aVar) {
        return new C5418f(c5417e, m26641p(interfaceC7490a, c5417e, f9, f10, aVar), m26639n(interfaceC7490a, c5417e, f9, f11, aVar));
    }

    /* JADX INFO: renamed from: m */
    private static float[] m26638m(float f9, List list, boolean z8) {
        int size = list.size();
        float[] fArr = new float[size];
        int i8 = 1;
        while (i8 < size) {
            int i9 = i8 - 1;
            C5417e c5417e = (C5417e) list.get(i9);
            C5417e c5417e2 = (C5417e) list.get(i8);
            fArr[i8] = i8 == size + (-1) ? 1.0f : fArr[i9] + ((z8 ? c5417e2.m26610d().f23307a - c5417e.m26610d().f23307a : c5417e.m26617k().f23307a - c5417e2.m26617k().f23307a) / f9);
            i8++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: n */
    private static List m26639n(InterfaceC7490a interfaceC7490a, C5417e c5417e, float f9, float f10, AbstractC5415c.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c5417e);
        int iM26636e = m26636e(c5417e);
        int iMo26559a = interfaceC7490a.mo26562f() ? interfaceC7490a.mo26559a() : interfaceC7490a.mo26560b();
        if (!m26643r(interfaceC7490a, c5417e) && iM26636e != -1) {
            int iM26616j = iM26636e - c5417e.m26616j();
            float f11 = c5417e.m26610d().f23308b - (c5417e.m26610d().f23310d / 2.0f);
            if (iM26616j <= 0 && c5417e.m26615i().f23312f > 0.0f) {
                arrayList.add(m26649x(c5417e, (f11 - c5417e.m26615i().f23312f) - f10, iMo26559a));
                return arrayList;
            }
            float f12 = 0.0f;
            int i8 = 0;
            while (i8 < iM26616j) {
                C5417e c5417e2 = (C5417e) arrayList.get(arrayList.size() - 1);
                int i9 = iM26636e - i8;
                float f13 = f12 + ((C5417e.c) c5417e.m26614h().get(i9)).f23312f;
                int i10 = i9 + 1;
                int i11 = iMo26559a;
                C5417e c5417eM26645t = m26645t(c5417e2, iM26636e, i10 < c5417e.m26614h().size() ? m26635d(c5417e2, ((C5417e.c) c5417e.m26614h().get(i10)).f23309c) + 1 : 0, f11 - f13, c5417e.m26609c() + i8 + 1, c5417e.m26616j() + i8 + 1, i11);
                if (i8 == iM26616j - 1 && f10 > 0.0f) {
                    c5417eM26645t = m26646u(c5417eM26645t, f10, i11, false, f9, aVar);
                    i11 = i11;
                }
                arrayList.add(c5417eM26645t);
                i8++;
                iMo26559a = i11;
                f12 = f13;
            }
        } else if (f10 > 0.0f) {
            arrayList.add(m26646u(c5417e, f10, iMo26559a, false, f9, aVar));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private static float[] m26640o(List list, float f9, float[] fArr) {
        int size = list.size();
        float f10 = fArr[0];
        int i8 = 1;
        while (i8 < size) {
            float f11 = fArr[i8];
            if (f9 <= f11) {
                return new float[]{AbstractC7133a.m33630b(0.0f, 1.0f, f10, f11, f9), i8 - 1, i8};
            }
            i8++;
            f10 = f11;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    /* JADX INFO: renamed from: p */
    private static List m26641p(InterfaceC7490a interfaceC7490a, C5417e c5417e, float f9, float f10, AbstractC5415c.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c5417e);
        int iM26634c = m26634c(c5417e);
        int iMo26559a = interfaceC7490a.mo26562f() ? interfaceC7490a.mo26559a() : interfaceC7490a.mo26560b();
        if (!m26642q(c5417e) && iM26634c != -1) {
            int iM26609c = c5417e.m26609c() - iM26634c;
            float f11 = c5417e.m26610d().f23308b - (c5417e.m26610d().f23310d / 2.0f);
            if (iM26609c <= 0 && c5417e.m26608b().f23312f > 0.0f) {
                arrayList.add(m26649x(c5417e, f11 + c5417e.m26608b().f23312f + f10, iMo26559a));
                return arrayList;
            }
            float f12 = 0.0f;
            for (int i8 = 0; i8 < iM26609c; i8++) {
                C5417e c5417e2 = (C5417e) arrayList.get(arrayList.size() - 1);
                int i9 = iM26634c + i8;
                int size = c5417e.m26614h().size() - 1;
                f12 += ((C5417e.c) c5417e.m26614h().get(i9)).f23312f;
                int i10 = i9 - 1;
                if (i10 >= 0) {
                    size = m26633b(c5417e2, ((C5417e.c) c5417e.m26614h().get(i10)).f23309c) - 1;
                }
                int i11 = iMo26559a;
                C5417e c5417eM26645t = m26645t(c5417e2, iM26634c, size, f11 + f12, (c5417e.m26609c() - i8) - 1, (c5417e.m26616j() - i8) - 1, i11);
                iMo26559a = i11;
                if (i8 == iM26609c - 1 && f10 > 0.0f) {
                    c5417eM26645t = m26646u(c5417eM26645t, f10, iMo26559a, true, f9, aVar);
                }
                arrayList.add(c5417eM26645t);
            }
        } else if (f10 > 0.0f) {
            arrayList.add(m26646u(c5417e, f10, iMo26559a, true, f9, aVar));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    private static boolean m26642q(C5417e c5417e) {
        return c5417e.m26608b().f23308b - (c5417e.m26608b().f23310d / 2.0f) >= 0.0f && c5417e.m26608b() == c5417e.m26611e();
    }

    /* JADX INFO: renamed from: r */
    private static boolean m26643r(InterfaceC7490a interfaceC7490a, C5417e c5417e) {
        int iMo26560b = interfaceC7490a.mo26560b();
        if (interfaceC7490a.mo26562f()) {
            iMo26560b = interfaceC7490a.mo26559a();
        }
        return c5417e.m26615i().f23308b + (c5417e.m26615i().f23310d / 2.0f) <= ((float) iMo26560b) && c5417e.m26615i() == c5417e.m26618l();
    }

    /* JADX INFO: renamed from: s */
    private static C5417e m26644s(List list, float f9, float[] fArr) {
        float[] fArrM26640o = m26640o(list, f9, fArr);
        return C5417e.m26605o((C5417e) list.get((int) fArrM26640o[1]), (C5417e) list.get((int) fArrM26640o[2]), fArrM26640o[0]);
    }

    /* JADX INFO: renamed from: t */
    private static C5417e m26645t(C5417e c5417e, int i8, int i9, float f9, int i10, int i11, int i12) {
        ArrayList arrayList = new ArrayList(c5417e.m26614h());
        arrayList.add(i9, (C5417e.c) arrayList.remove(i8));
        C5417e.b bVar = new C5417e.b(c5417e.m26613g(), i12);
        int i13 = 0;
        while (i13 < arrayList.size()) {
            C5417e.c cVar = (C5417e.c) arrayList.get(i13);
            float f10 = cVar.f23310d;
            bVar.m26626e(f9 + (f10 / 2.0f), cVar.f23309c, f10, i13 >= i10 && i13 <= i11, cVar.f23311e, cVar.f23312f);
            f9 += cVar.f23310d;
            i13++;
        }
        return bVar.m26630i();
    }

    /* JADX INFO: renamed from: u */
    private static C5417e m26646u(C5417e c5417e, float f9, int i8, boolean z8, float f10, AbstractC5415c.a aVar) {
        return a.f23322a[aVar.ordinal()] != 1 ? m26648w(c5417e, f9, i8, z8) : m26647v(c5417e, f9, i8, z8, f10);
    }

    /* JADX INFO: renamed from: v */
    private static C5417e m26647v(C5417e c5417e, float f9, int i8, boolean z8, float f10) {
        ArrayList arrayList = new ArrayList(c5417e.m26614h());
        C5417e.b bVar = new C5417e.b(c5417e.m26613g(), i8);
        float fM26619m = f9 / c5417e.m26619m();
        float f11 = z8 ? f9 : 0.0f;
        int i9 = 0;
        while (i9 < arrayList.size()) {
            C5417e.c cVar = (C5417e.c) arrayList.get(i9);
            if (cVar.f23311e) {
                bVar.m26626e(cVar.f23308b, cVar.f23309c, cVar.f23310d, false, true, cVar.f23312f);
            } else {
                boolean z9 = i9 >= c5417e.m26609c() && i9 <= c5417e.m26616j();
                float f12 = cVar.f23310d - fM26619m;
                float fM26587b = AbstractC5415c.m26587b(f12, c5417e.m26613g(), f10);
                float f13 = (f12 / 2.0f) + f11;
                float fAbs = Math.abs(f13 - cVar.f23308b);
                bVar.m26627f(f13, fM26587b, f12, z9, false, cVar.f23312f, z8 ? fAbs : 0.0f, z8 ? 0.0f : fAbs);
                f11 += f12;
            }
            i9++;
        }
        return bVar.m26630i();
    }

    /* JADX INFO: renamed from: w */
    private static C5417e m26648w(C5417e c5417e, float f9, int i8, boolean z8) {
        ArrayList arrayList = new ArrayList(c5417e.m26614h());
        C5417e.b bVar = new C5417e.b(c5417e.m26613g(), i8);
        boolean z9 = true;
        int size = z8 ? 0 : arrayList.size() - 1;
        int i9 = 0;
        while (i9 < arrayList.size()) {
            C5417e.c cVar = (C5417e.c) arrayList.get(i9);
            if (cVar.f23311e && i9 == size) {
                bVar.m26626e(cVar.f23308b, cVar.f23309c, cVar.f23310d, false, true, cVar.f23312f);
            } else {
                float f10 = cVar.f23308b;
                float f11 = z8 ? f10 + f9 : f10 - f9;
                float f12 = z8 ? f9 : 0.0f;
                float f13 = z8 ? 0.0f : f9;
                boolean z10 = (i9 < c5417e.m26609c() || i9 > c5417e.m26616j()) ? false : z9;
                float f14 = f11;
                float f15 = cVar.f23309c;
                float f16 = cVar.f23310d;
                bVar.m26627f(f14, f15, f16, z10, cVar.f23311e, Math.abs(z8 ? Math.max(0.0f, ((f16 / 2.0f) + f14) - i8) : Math.min(0.0f, f14 - (f16 / 2.0f))), f12, f13);
            }
            i9++;
            z9 = true;
        }
        return bVar.m26630i();
    }

    /* JADX INFO: renamed from: x */
    private static C5417e m26649x(C5417e c5417e, float f9, int i8) {
        return m26645t(c5417e, 0, 0, f9, c5417e.m26609c(), c5417e.m26616j(), i8);
    }

    /* JADX INFO: renamed from: g */
    C5417e m26650g() {
        return this.f23315a;
    }

    /* JADX INFO: renamed from: h */
    C5417e m26651h() {
        List list = this.f23317c;
        return (C5417e) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: i */
    Map m26652i(int i8, int i9, int i10, boolean z8) {
        float fM26613g = this.f23315a.m26613g();
        HashMap map = new HashMap();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= i8) {
                break;
            }
            int i13 = z8 ? (i8 - i11) - 1 : i11;
            if (i13 * fM26613g * (z8 ? -1 : 1) > i10 - this.f23321g || i11 >= i8 - this.f23317c.size()) {
                Integer numValueOf = Integer.valueOf(i13);
                List list = this.f23317c;
                map.put(numValueOf, (C5417e) list.get(AbstractC1182a.m5229b(i12, 0, list.size() - 1)));
                i12++;
            }
            i11++;
        }
        int i14 = 0;
        for (int i15 = i8 - 1; i15 >= 0; i15--) {
            int i16 = z8 ? (i8 - i15) - 1 : i15;
            if (i16 * fM26613g * (z8 ? -1 : 1) < i9 + this.f23320f || i15 < this.f23316b.size()) {
                Integer numValueOf2 = Integer.valueOf(i16);
                List list2 = this.f23316b;
                map.put(numValueOf2, (C5417e) list2.get(AbstractC1182a.m5229b(i14, 0, list2.size() - 1)));
                i14++;
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public C5417e m26653j(float f9, float f10, float f11) {
        return m26654k(f9, f10, f11, false);
    }

    /* JADX INFO: renamed from: k */
    C5417e m26654k(float f9, float f10, float f11, boolean z8) {
        float fM33630b;
        List list;
        float[] fArr;
        float f12 = this.f23320f + f10;
        float f13 = f11 - this.f23321g;
        float f14 = m26655l().m26608b().f23313g;
        float f15 = m26651h().m26608b().f23314h;
        if (this.f23320f == f14) {
            f12 += f14;
        }
        if (this.f23321g == f15) {
            f13 -= f15;
        }
        if (f9 < f12) {
            fM33630b = AbstractC7133a.m33630b(1.0f, 0.0f, f10, f12, f9);
            list = this.f23316b;
            fArr = this.f23318d;
        } else {
            if (f9 <= f13) {
                return this.f23315a;
            }
            fM33630b = AbstractC7133a.m33630b(0.0f, 1.0f, f13, f11, f9);
            list = this.f23317c;
            fArr = this.f23319e;
        }
        return z8 ? m26632a(list, fM33630b, fArr) : m26644s(list, fM33630b, fArr);
    }

    /* JADX INFO: renamed from: l */
    C5417e m26655l() {
        List list = this.f23316b;
        return (C5417e) list.get(list.size() - 1);
    }
}
