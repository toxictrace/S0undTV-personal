package p314h6;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1991r;
import p204W5.C2697a;
import p213X5.AbstractC2867a;
import p294f6.AbstractC6103r;
import p304g6.AbstractC6207a;
import p304g6.AbstractC6212f;
import p304g6.C6208b;
import p304g6.C6209c;
import p324i6.AbstractC6374j;

/* JADX INFO: renamed from: h6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6280d extends AbstractC6207a {

    /* JADX INFO: renamed from: k */
    private static final int[] f28031k = {7, 5, 4, 3, 1};

    /* JADX INFO: renamed from: l */
    private static final int[] f28032l = {4, 20, 52, 104, 204};

    /* JADX INFO: renamed from: m */
    private static final int[] f28033m = {0, 348, 1388, 2948, 3988};

    /* JADX INFO: renamed from: n */
    private static final int[][] f28034n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* JADX INFO: renamed from: o */
    private static final int[][] f28035o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, ModuleDescriptor.MODULE_VERSION}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};

    /* JADX INFO: renamed from: p */
    private static final int[][] f28036p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* JADX INFO: renamed from: g */
    private final List f28037g = new ArrayList(11);

    /* JADX INFO: renamed from: h */
    private final List f28038h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private final int[] f28039i = new int[2];

    /* JADX INFO: renamed from: j */
    private boolean f28040j;

    /* JADX INFO: renamed from: A */
    private static boolean m31188A(C6209c c6209c, boolean z8, boolean z9) {
        return (c6209c.m30938c() == 0 && z8 && z9) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    private static boolean m31189B(Iterable iterable, Iterable iterable2) {
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            C6279c c6279c = (C6279c) it.next();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                C6278b c6278b = (C6278b) it2.next();
                Iterator it3 = c6279c.m31185a().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (c6278b.equals((C6278b) it3.next())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x002f A[LOOP:1: B:10:0x0016->B:15:0x002f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    /* JADX INFO: renamed from: C */
    private static boolean m31190C(List list, boolean z8) {
        int i8;
        for (int[] iArr : f28036p) {
            int size = list.size();
            int length = iArr.length;
            if (z8) {
                if (size == length) {
                    for (i8 = 0; i8 < list.size(); i8++) {
                        if (((C6278b) list.get(i8)).m31181a().m30938c() != iArr[i8]) {
                        }
                    }
                    return true;
                }
                continue;
            } else {
                if (size <= length) {
                    while (i8 < list.size()) {
                        if (((C6278b) list.get(i8)).m31181a().m30938c() != iArr[i8]) {
                        }
                    }
                    return true;
                }
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    private static boolean m31191D(List list, int i8) {
        if (list.isEmpty()) {
            return true;
        }
        for (int[] iArr : f28036p) {
            if (list.size() + 1 <= iArr.length) {
                for (int size = list.size(); size < iArr.length; size++) {
                    if (iArr[size] == i8) {
                        for (int i9 = 0; i9 < list.size(); i9++) {
                            if (iArr[(size - i9) - 1] == ((C6278b) list.get((list.size() - i9) - 1)).m31181a().m30938c()) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    private C6209c m31192E(C2697a c2697a, int i8, boolean z8, List list) {
        int iM12686l;
        int i9;
        int i10;
        if (z8) {
            int i11 = this.f28039i[0] - 1;
            while (i11 >= 0 && !c2697a.m12683h(i11)) {
                i11--;
            }
            int i12 = i11 + 1;
            int[] iArr = this.f28039i;
            i10 = iArr[0] - i12;
            iM12686l = iArr[1];
            i9 = i12;
        } else {
            int[] iArr2 = this.f28039i;
            int i13 = iArr2[0];
            iM12686l = c2697a.m12686l(iArr2[1] + 1);
            i9 = i13;
            i10 = iM12686l - this.f28039i[1];
        }
        int i14 = iM12686l;
        int[] iArrM30929j = m30929j();
        System.arraycopy(iArrM30929j, 0, iArrM30929j, 1, iArrM30929j.length - 1);
        iArrM30929j[0] = i10;
        try {
            int iM30927q = AbstractC6207a.m30927q(iArrM30929j, f28034n);
            if (!m31191D(list, iM30927q)) {
                return null;
            }
            if (!list.isEmpty()) {
                C6278b c6278b = (C6278b) list.get(list.size() - 1);
                int i15 = c6278b.m31181a().m30937b()[0];
                int i16 = c6278b.m31181a().m30937b()[1];
                float f9 = ((i16 - i15) / 15.0f) * 17.0f;
                float f10 = i16;
                float f11 = f9 * 2.0f;
                float f12 = (0.9f * f11) + f10;
                float f13 = f10 + (f11 * 1.1f);
                float f14 = i9;
                if (f14 < f12 || f14 > f13) {
                    return null;
                }
            }
            return new C6209c(iM30927q, new int[]{i9, i14}, i9, i14, i8);
        } catch (C1986m unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: F */
    private static void m31193F(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            C6279c c6279c = (C6279c) it.next();
            if (c6279c.m31185a().size() != collection.size()) {
                Iterator it2 = c6279c.m31185a().iterator();
                do {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    }
                } while (collection.contains((C6278b) it2.next()));
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private static void m31194H(int[] iArr) {
        int length = iArr.length;
        for (int i8 = 0; i8 < length / 2; i8++) {
            int i9 = iArr[i8];
            int i10 = (length - i8) - 1;
            iArr[i8] = iArr[i10];
            iArr[i10] = i9;
        }
    }

    /* JADX INFO: renamed from: I */
    private void m31195I(int i8) {
        boolean zM31187c = false;
        int i9 = 0;
        boolean zM31187c2 = false;
        while (i9 < this.f28038h.size()) {
            C6279c c6279c = (C6279c) this.f28038h.get(i9);
            if (c6279c.m31186b() > i8) {
                zM31187c = c6279c.m31187c(this.f28037g);
                break;
            } else {
                zM31187c2 = c6279c.m31187c(this.f28037g);
                i9++;
            }
        }
        if (zM31187c || zM31187c2 || m31189B(this.f28037g, this.f28038h)) {
            return;
        }
        this.f28038h.add(i9, new C6279c(this.f28037g, i8));
        m31193F(this.f28037g, this.f28038h);
    }

    /* JADX INFO: renamed from: r */
    private void m31196r(int i8) throws C1986m {
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int iM13412d = AbstractC2867a.m13412d(m30932m());
        int iM13412d2 = AbstractC2867a.m13412d(m30930k());
        boolean z12 = true;
        if (iM13412d > 13) {
            z9 = true;
            z8 = false;
        } else if (iM13412d < 4) {
            z8 = true;
            z9 = false;
        } else {
            z8 = false;
            z9 = false;
        }
        if (iM13412d2 > 13) {
            z11 = true;
            z10 = false;
        } else if (iM13412d2 < 4) {
            z10 = true;
            z11 = false;
        } else {
            z10 = false;
            z11 = false;
        }
        int i9 = (iM13412d + iM13412d2) - i8;
        boolean z13 = (iM13412d & 1) == 1;
        boolean z14 = (iM13412d2 & 1) == 0;
        if (i9 != -1) {
            if (i9 != 0) {
                if (i9 != 1) {
                    throw C1986m.m9436a();
                }
                if (z13) {
                    if (z14) {
                        throw C1986m.m9436a();
                    }
                    z9 = true;
                } else {
                    if (!z14) {
                        throw C1986m.m9436a();
                    }
                    z11 = true;
                }
            } else if (z13) {
                if (!z14) {
                    throw C1986m.m9436a();
                }
                if (iM13412d < iM13412d2) {
                    z11 = true;
                } else {
                    z10 = true;
                    z9 = true;
                }
            } else if (z14) {
                throw C1986m.m9436a();
            }
            z12 = z8;
        } else if (z13) {
            if (z14) {
                throw C1986m.m9436a();
            }
        } else {
            if (!z14) {
                throw C1986m.m9436a();
            }
            z10 = true;
            z12 = z8;
        }
        if (z12) {
            if (z9) {
                throw C1986m.m9436a();
            }
            AbstractC6207a.m30925o(m30932m(), m30933n());
        }
        if (z9) {
            AbstractC6207a.m30924h(m30932m(), m30933n());
        }
        if (z10) {
            if (z11) {
                throw C1986m.m9436a();
            }
            AbstractC6207a.m30925o(m30930k(), m30933n());
        }
        if (z11) {
            AbstractC6207a.m30924h(m30930k(), m30931l());
        }
    }

    /* JADX INFO: renamed from: s */
    private boolean m31197s() {
        C6278b c6278b = (C6278b) this.f28037g.get(0);
        C6208b c6208bM31182b = c6278b.m31182b();
        C6208b c6208bM31183c = c6278b.m31183c();
        if (c6208bM31183c == null) {
            return false;
        }
        int iM30934a = c6208bM31183c.m30934a();
        int i8 = 2;
        for (int i9 = 1; i9 < this.f28037g.size(); i9++) {
            C6278b c6278b2 = (C6278b) this.f28037g.get(i9);
            iM30934a += c6278b2.m31182b().m30934a();
            int i10 = i8 + 1;
            C6208b c6208bM31183c2 = c6278b2.m31183c();
            if (c6208bM31183c2 != null) {
                iM30934a += c6208bM31183c2.m30934a();
                i8 += 2;
            } else {
                i8 = i10;
            }
        }
        return ((i8 + (-4)) * 211) + (iM30934a % 211) == c6208bM31182b.m30935b();
    }

    /* JADX INFO: renamed from: t */
    private List m31198t(List list, int i8) throws C1986m {
        while (i8 < this.f28038h.size()) {
            C6279c c6279c = (C6279c) this.f28038h.get(i8);
            this.f28037g.addAll(c6279c.m31185a());
            int size = c6279c.m31185a().size();
            if (!m31190C(this.f28037g, false)) {
                List list2 = this.f28037g;
                list2.subList(list2.size() - size, this.f28037g.size()).clear();
            } else {
                if (m31197s()) {
                    return this.f28037g;
                }
                list.add(c6279c);
                try {
                    return m31198t(list, i8 + 1);
                } catch (C1986m unused) {
                    list.remove(list.size() - 1);
                    this.f28037g.subList(this.f28037g.size() - size, this.f28037g.size()).clear();
                }
            }
            i8++;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: u */
    private List m31199u(boolean z8) {
        List listM31198t = null;
        if (this.f28038h.size() > 25) {
            this.f28038h.clear();
            return null;
        }
        this.f28037g.clear();
        if (z8) {
            Collections.reverse(this.f28038h);
        }
        try {
            listM31198t = m31198t(new ArrayList(), 0);
        } catch (C1986m unused) {
        }
        if (z8) {
            Collections.reverse(this.f28038h);
        }
        return listM31198t;
    }

    /* JADX INFO: renamed from: v */
    static C1990q m31200v(List list) {
        String strMo31401d = AbstractC6374j.m31407a(AbstractC6277a.m31180a(list)).mo31401d();
        C1992s[] c1992sArrM30936a = ((C6278b) list.get(0)).m31181a().m30936a();
        C1992s[] c1992sArrM30936a2 = ((C6278b) list.get(list.size() - 1)).m31181a().m30936a();
        C1990q c1990q = new C1990q(strMo31401d, null, new C1992s[]{c1992sArrM30936a[0], c1992sArrM30936a[1], c1992sArrM30936a2[0], c1992sArrM30936a2[1]}, EnumC1974a.RSS_EXPANDED);
        c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]e0");
        return c1990q;
    }

    /* JADX INFO: renamed from: y */
    private void m31201y(C2697a c2697a, List list, int i8) throws C1986m {
        int[] iArrM30929j = m30929j();
        iArrM30929j[0] = 0;
        iArrM30929j[1] = 0;
        iArrM30929j[2] = 0;
        iArrM30929j[3] = 0;
        int iM12687o = c2697a.m12687o();
        if (i8 < 0) {
            i8 = list.isEmpty() ? 0 : ((C6278b) list.get(list.size() - 1)).m31181a().m30937b()[1];
        }
        boolean z8 = list.size() % 2 != 0;
        if (this.f28040j) {
            z8 = !z8;
        }
        boolean z9 = false;
        while (i8 < iM12687o) {
            boolean zM12683h = c2697a.m12683h(i8);
            boolean z10 = !zM12683h;
            if (zM12683h) {
                z9 = z10;
                break;
            } else {
                i8++;
                z9 = z10;
            }
        }
        int i9 = 0;
        boolean z11 = z9;
        int i10 = i8;
        while (i8 < iM12687o) {
            if (c2697a.m12683h(i8) != z11) {
                iArrM30929j[i9] = iArrM30929j[i9] + 1;
            } else {
                if (i9 == 3) {
                    if (z8) {
                        m31194H(iArrM30929j);
                    }
                    if (AbstractC6207a.m30926p(iArrM30929j)) {
                        int[] iArr = this.f28039i;
                        iArr[0] = i10;
                        iArr[1] = i8;
                        return;
                    }
                    if (z8) {
                        m31194H(iArrM30929j);
                    }
                    i10 += iArrM30929j[0] + iArrM30929j[1];
                    iArrM30929j[0] = iArrM30929j[2];
                    iArrM30929j[1] = iArrM30929j[3];
                    iArrM30929j[2] = 0;
                    iArrM30929j[3] = 0;
                    i9--;
                } else {
                    i9++;
                }
                iArrM30929j[i9] = 1;
                z11 = !z11;
            }
            i8++;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: z */
    private static int m31202z(C2697a c2697a, int i8) {
        return c2697a.m12683h(i8) ? c2697a.m12685j(c2697a.m12686l(i8)) : c2697a.m12686l(c2697a.m12685j(i8));
    }

    /* JADX INFO: renamed from: G */
    C6278b m31203G(C2697a c2697a, List list, int i8) throws C1986m {
        C6209c c6209cM31192E;
        boolean z8 = list.size() % 2 == 0;
        if (this.f28040j) {
            z8 = !z8;
        }
        C6208b c6208bM31204w = null;
        int iM31202z = -1;
        boolean z9 = true;
        C6208b c6208bM31204w2 = null;
        do {
            m31201y(c2697a, list, iM31202z);
            c6209cM31192E = m31192E(c2697a, i8, z8, list);
            if (c6209cM31192E == null) {
                iM31202z = m31202z(c2697a, this.f28039i[0]);
            } else {
                try {
                    c6208bM31204w2 = m31204w(c2697a, c6209cM31192E, z8, true);
                    z9 = false;
                } catch (C1986m unused) {
                    iM31202z = m31202z(c2697a, this.f28039i[0]);
                }
            }
        } while (z9);
        if (!list.isEmpty() && ((C6278b) list.get(list.size() - 1)).m31184d()) {
            throw C1986m.m9436a();
        }
        try {
            c6208bM31204w = m31204w(c2697a, c6209cM31192E, z8, false);
        } catch (C1986m unused2) {
        }
        return new C6278b(c6208bM31204w2, c6208bM31204w, c6209cM31192E);
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) {
        this.f28040j = false;
        try {
            return m31200v(m31205x(i8, c2697a));
        } catch (C1986m unused) {
            this.f28040j = true;
            return m31200v(m31205x(i8, c2697a));
        }
    }

    @Override // p294f6.AbstractC6103r, p141P5.InterfaceC1988o
    public void reset() {
        this.f28037g.clear();
        this.f28038h.clear();
    }

    /* JADX INFO: renamed from: w */
    C6208b m31204w(C2697a c2697a, C6209c c6209c, boolean z8, boolean z9) throws C1986m {
        int[] iArrM30928i = m30928i();
        Arrays.fill(iArrM30928i, 0);
        if (z9) {
            AbstractC6103r.m30691g(c2697a, c6209c.m30937b()[0], iArrM30928i);
        } else {
            AbstractC6103r.m30690f(c2697a, c6209c.m30937b()[1], iArrM30928i);
            int i8 = 0;
            for (int length = iArrM30928i.length - 1; i8 < length; length--) {
                int i9 = iArrM30928i[i8];
                iArrM30928i[i8] = iArrM30928i[length];
                iArrM30928i[length] = i9;
                i8++;
            }
        }
        float fM13412d = AbstractC2867a.m13412d(iArrM30928i) / 17;
        float f9 = (c6209c.m30937b()[1] - c6209c.m30937b()[0]) / 15.0f;
        if (Math.abs(fM13412d - f9) / f9 > 0.3f) {
            throw C1986m.m9436a();
        }
        int[] iArrM30932m = m30932m();
        int[] iArrM30930k = m30930k();
        float[] fArrM30933n = m30933n();
        float[] fArrM30931l = m30931l();
        for (int i10 = 0; i10 < iArrM30928i.length; i10++) {
            float f10 = (iArrM30928i[i10] * 1.0f) / fM13412d;
            int i11 = (int) (0.5f + f10);
            if (i11 < 1) {
                if (f10 < 0.3f) {
                    throw C1986m.m9436a();
                }
                i11 = 1;
            } else if (i11 > 8) {
                if (f10 > 8.7f) {
                    throw C1986m.m9436a();
                }
                i11 = 8;
            }
            int i12 = i10 / 2;
            if ((i10 & 1) == 0) {
                iArrM30932m[i12] = i11;
                fArrM30933n[i12] = f10 - i11;
            } else {
                iArrM30930k[i12] = i11;
                fArrM30931l[i12] = f10 - i11;
            }
        }
        m31196r(17);
        int iM30938c = (((c6209c.m30938c() * 4) + (z8 ? 0 : 2)) + (!z9 ? 1 : 0)) - 1;
        int i13 = 0;
        int i14 = 0;
        for (int length2 = iArrM30932m.length - 1; length2 >= 0; length2--) {
            if (m31188A(c6209c, z8, z9)) {
                i13 += iArrM30932m[length2] * f28035o[iM30938c][length2 * 2];
            }
            i14 += iArrM30932m[length2];
        }
        int i15 = 0;
        for (int length3 = iArrM30930k.length - 1; length3 >= 0; length3--) {
            if (m31188A(c6209c, z8, z9)) {
                i15 += iArrM30930k[length3] * f28035o[iM30938c][(length3 * 2) + 1];
            }
        }
        int i16 = i13 + i15;
        if ((i14 & 1) != 0 || i14 > 13 || i14 < 4) {
            throw C1986m.m9436a();
        }
        int i17 = (13 - i14) / 2;
        int i18 = f28031k[i17];
        return new C6208b((AbstractC6212f.m30951b(iArrM30932m, i18, true) * f28032l[i17]) + AbstractC6212f.m30951b(iArrM30930k, 9 - i18, false) + f28033m[i17], i16);
    }

    /* JADX INFO: renamed from: x */
    List m31205x(int i8, C2697a c2697a) throws C1986m {
        this.f28037g.clear();
        boolean z8 = false;
        while (!z8) {
            try {
                List list = this.f28037g;
                list.add(m31203G(c2697a, list, i8));
            } catch (C1986m e9) {
                if (this.f28037g.isEmpty()) {
                    throw e9;
                }
                z8 = true;
            }
        }
        if (m31197s() && m31190C(this.f28037g, true)) {
            return this.f28037g;
        }
        boolean zIsEmpty = this.f28038h.isEmpty();
        m31195I(i8);
        if (!zIsEmpty) {
            List listM31199u = m31199u(false);
            if (listM31199u != null) {
                return listM31199u;
            }
            List listM31199u2 = m31199u(true);
            if (listM31199u2 != null) {
                return listM31199u2;
            }
        }
        throw C1986m.m9436a();
    }
}
