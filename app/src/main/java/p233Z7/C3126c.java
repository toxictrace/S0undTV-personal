package p233Z7;

import java.net.IDN;
import java.util.List;
import p098K7.AbstractC1489j;
import p169S6.AbstractC2370p;
import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p370n7.AbstractC6746g;
import p379o7.AbstractC6817n;
import p379o7.C6807d;

/* JADX INFO: renamed from: Z7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3126c {

    /* JADX INFO: renamed from: b */
    public static final a f12867b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final C5926h f12868c = C5926h.f26436q.m29799e(42);

    /* JADX INFO: renamed from: d */
    private static final List f12869d = AbstractC2370p.m11030d("*");

    /* JADX INFO: renamed from: e */
    private static C3126c f12870e = new C3126c(AbstractC3128e.m14247a(InterfaceC3127d.f12872a));

    /* JADX INFO: renamed from: a */
    private final InterfaceC3127d f12871a;

    /* JADX INFO: renamed from: Z7.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final String m14245b(C5926h c5926h, C5926h[] c5926hArr, int i8) {
            int i9;
            int iM6921b;
            boolean z8;
            int iM6921b2;
            int size = c5926h.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = (i10 + size) / 2;
                while (i11 > -1 && c5926h.m29788n(i11) != 10) {
                    i11--;
                }
                int i12 = i11 + 1;
                int i13 = 1;
                while (true) {
                    i9 = i12 + i13;
                    if (c5926h.m29788n(i9) == 10) {
                        break;
                    }
                    i13++;
                }
                int i14 = i9 - i12;
                int i15 = i8;
                boolean z9 = false;
                int i16 = 0;
                int i17 = 0;
                while (true) {
                    if (z9) {
                        iM6921b = 46;
                        z8 = false;
                    } else {
                        boolean z10 = z9;
                        iM6921b = AbstractC1489j.m6921b(c5926hArr[i15].m29788n(i16), 255);
                        z8 = z10;
                    }
                    iM6921b2 = iM6921b - AbstractC1489j.m6921b(c5926h.m29788n(i12 + i17), 255);
                    if (iM6921b2 != 0) {
                        break;
                    }
                    i17++;
                    i16++;
                    if (i17 == i14) {
                        break;
                    }
                    if (c5926hArr[i15].size() != i16) {
                        z9 = z8;
                    } else {
                        if (i15 == c5926hArr.length - 1) {
                            break;
                        }
                        i15++;
                        z9 = true;
                        i16 = -1;
                    }
                }
                if (iM6921b2 >= 0) {
                    if (iM6921b2 <= 0) {
                        int i18 = i14 - i17;
                        int size2 = c5926hArr[i15].size() - i16;
                        int length = c5926hArr.length;
                        for (int i19 = i15 + 1; i19 < length; i19++) {
                            size2 += c5926hArr[i19].size();
                        }
                        if (size2 >= i18) {
                            if (size2 <= i18) {
                                return c5926h.mo29681K(i12, i14 + i12).mo29680J(C6807d.f29674b);
                            }
                        }
                    }
                    i10 = i9 + 1;
                }
                size = i11;
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final C3126c m14246c() {
            return C3126c.f12870e;
        }

        private a() {
        }
    }

    public C3126c(InterfaceC3127d interfaceC3127d) {
        AbstractC6232n.m31003e(interfaceC3127d, "publicSuffixList");
        this.f12871a = interfaceC3127d;
    }

    /* JADX INFO: renamed from: b */
    private final List m14241b(List list) {
        String str;
        String strM14245b;
        String str2;
        List listJ;
        List listJ2;
        this.f12871a.mo14236b();
        int size = list.size();
        C5926h[] c5926hArr = new C5926h[size];
        for (int i8 = 0; i8 < size; i8++) {
            c5926hArr[i8] = C5926h.f26436q.m29798d((String) list.get(i8));
        }
        int i9 = 0;
        while (true) {
            str = null;
            if (i9 >= size) {
                strM14245b = null;
                break;
            }
            strM14245b = f12867b.m14245b(this.f12871a.mo14235a(), c5926hArr, i9);
            if (strM14245b != null) {
                break;
            }
            i9++;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        C5926h[] c5926hArr2 = (C5926h[]) c5926hArr.clone();
        int length = c5926hArr2.length - 1;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                str2 = null;
                break;
            }
            c5926hArr2[i10] = f12868c;
            String strM14245b2 = f12867b.m14245b(this.f12871a.mo14235a(), c5926hArr2, i10);
            if (strM14245b2 != null) {
                str2 = strM14245b2;
                break;
            }
            i10++;
        }
        if (str2 != null) {
            int i11 = size - 1;
            for (int i12 = 0; i12 < i11; i12++) {
                String strM14245b3 = f12867b.m14245b(this.f12871a.mo14237c(), c5926hArr, i12);
                if (strM14245b3 != null) {
                    str = strM14245b3;
                    break;
                }
            }
        }
        if (str != null) {
            return AbstractC6817n.m32505G0('!' + str, new char[]{'.'}, false, 0, 6, null);
        }
        if (strM14245b == null && str2 == null) {
            return f12869d;
        }
        if (strM14245b == null || (listJ = AbstractC6817n.m32505G0(strM14245b, new char[]{'.'}, false, 0, 6, null)) == null) {
            listJ = AbstractC2370p.m11036j();
        }
        if (str2 == null || (listJ2 = AbstractC6817n.m32505G0(str2, new char[]{'.'}, false, 0, 6, null)) == null) {
            listJ2 = AbstractC2370p.m11036j();
        }
        return listJ.size() > listJ2.size() ? listJ : listJ2;
    }

    /* JADX INFO: renamed from: d */
    private final List m14242d(String str) {
        List listG0 = AbstractC6817n.m32505G0(str, new char[]{'.'}, false, 0, 6, null);
        return AbstractC6232n.m30999a(AbstractC2370p.m11075W(listG0), "") ? AbstractC2370p.m11062J(listG0, 1) : listG0;
    }

    /* JADX INFO: renamed from: c */
    public final String m14243c(String str) {
        int size;
        int size2;
        AbstractC6232n.m31003e(str, "domain");
        String unicode = IDN.toUnicode(str);
        AbstractC6232n.m31000b(unicode);
        List listM14242d = m14242d(unicode);
        List listM14241b = m14241b(listM14242d);
        if (listM14242d.size() == listM14241b.size() && ((String) listM14241b.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listM14241b.get(0)).charAt(0) == '!') {
            size = listM14242d.size();
            size2 = listM14241b.size();
        } else {
            size = listM14242d.size();
            size2 = listM14241b.size() + 1;
        }
        return AbstractC6746g.m32386i(AbstractC6746g.m32383f(AbstractC2370p.m11058F(m14242d(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }
}
