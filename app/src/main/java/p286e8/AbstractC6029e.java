package p286e8;

import java.io.EOFException;
import java.util.ArrayList;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p276d8.C5906U;
import p276d8.C5920e;
import p276d8.C5926h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6029e {

    /* JADX INFO: renamed from: a */
    private static final C5926h f27094a;

    /* JADX INFO: renamed from: b */
    private static final C5926h f27095b;

    /* JADX INFO: renamed from: c */
    private static final C5926h f27096c;

    /* JADX INFO: renamed from: d */
    private static final C5926h f27097d;

    /* JADX INFO: renamed from: e */
    private static final C5926h f27098e;

    static {
        C5926h.a aVar = C5926h.f26436q;
        f27094a = aVar.m29798d("/");
        f27095b = aVar.m29798d("\\");
        f27096c = aVar.m29798d("/\\");
        f27097d = aVar.m29798d(".");
        f27098e = aVar.m29798d("..");
    }

    /* JADX INFO: renamed from: j */
    public static final C5906U m30440j(C5906U c5906u, C5906U c5906u2, boolean z8) {
        AbstractC6232n.m31003e(c5906u, "<this>");
        AbstractC6232n.m31003e(c5906u2, "child");
        if (c5906u2.isAbsolute() || c5906u2.m29610u() != null) {
            return c5906u2;
        }
        C5926h c5926hM30443m = m30443m(c5906u);
        if (c5926hM30443m == null && (c5926hM30443m = m30443m(c5906u2)) == null) {
            c5926hM30443m = m30449s(C5906U.f26375p);
        }
        C5920e c5920e = new C5920e();
        c5920e.mo29623N(c5906u.m29599f());
        if (c5920e.size() > 0) {
            c5920e.mo29623N(c5926hM30443m);
        }
        c5920e.mo29623N(c5906u2.m29599f());
        return m30447q(c5920e, z8);
    }

    /* JADX INFO: renamed from: k */
    public static final C5906U m30441k(String str, boolean z8) {
        AbstractC6232n.m31003e(str, "<this>");
        return m30447q(new C5920e().mo29629m0(str), z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final int m30442l(C5906U c5906u) {
        int iM29774A = C5926h.m29774A(c5906u.m29599f(), f27094a, 0, 2, null);
        return iM29774A != -1 ? iM29774A : C5926h.m29774A(c5906u.m29599f(), f27095b, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final C5926h m30443m(C5906U c5906u) {
        C5926h c5926hM29599f = c5906u.m29599f();
        C5926h c5926h = f27094a;
        if (C5926h.m29778v(c5926hM29599f, c5926h, 0, 2, null) != -1) {
            return c5926h;
        }
        C5926h c5926hM29599f2 = c5906u.m29599f();
        C5926h c5926h2 = f27095b;
        if (C5926h.m29778v(c5926hM29599f2, c5926h2, 0, 2, null) != -1) {
            return c5926h2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m30444n(C5906U c5906u) {
        return c5906u.m29599f().m29787m(f27098e) && (c5906u.m29599f().size() == 2 || c5906u.m29599f().mo29678C(c5906u.m29599f().size() + (-3), f27094a, 0, 1) || c5906u.m29599f().mo29678C(c5906u.m29599f().size() + (-3), f27095b, 0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final int m30445o(C5906U c5906u) {
        if (c5906u.m29599f().size() == 0) {
            return -1;
        }
        if (c5906u.m29599f().m29788n(0) == 47) {
            return 1;
        }
        if (c5906u.m29599f().m29788n(0) == 92) {
            if (c5906u.m29599f().size() <= 2 || c5906u.m29599f().m29788n(1) != 92) {
                return 1;
            }
            int iM29792t = c5906u.m29599f().m29792t(f27095b, 2);
            return iM29792t == -1 ? c5906u.m29599f().size() : iM29792t;
        }
        if (c5906u.m29599f().size() > 2 && c5906u.m29599f().m29788n(1) == 58 && c5906u.m29599f().m29788n(2) == 92) {
            char cM29788n = (char) c5906u.m29599f().m29788n(0);
            if ('a' <= cM29788n && cM29788n < '{') {
                return 3;
            }
            if ('A' <= cM29788n && cM29788n < '[') {
                return 3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    private static final boolean m30446p(C5920e c5920e, C5926h c5926h) {
        if (!AbstractC6232n.m30999a(c5926h, f27095b) || c5920e.size() < 2 || c5920e.m29732X(1L) != 58) {
            return false;
        }
        char cM29732X = (char) c5920e.m29732X(0L);
        if ('a' > cM29732X || cM29732X >= '{') {
            return 'A' <= cM29732X && cM29732X < '[';
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static final C5906U m30447q(C5920e c5920e, boolean z8) throws EOFException {
        C5926h c5926h;
        C5926h c5926hMo29656y;
        AbstractC6232n.m31003e(c5920e, "<this>");
        C5920e c5920e2 = new C5920e();
        C5926h c5926hM30448r = null;
        int i8 = 0;
        while (true) {
            if (!c5920e.m29747k0(0L, f27094a)) {
                c5926h = f27095b;
                if (!c5920e.m29747k0(0L, c5926h)) {
                    break;
                }
            }
            byte b9 = c5920e.readByte();
            if (c5926hM30448r == null) {
                c5926hM30448r = m30448r(b9);
            }
            i8++;
        }
        boolean z9 = i8 >= 2 && AbstractC6232n.m30999a(c5926hM30448r, c5926h);
        if (z9) {
            AbstractC6232n.m31000b(c5926hM30448r);
            c5920e2.mo29623N(c5926hM30448r);
            c5920e2.mo29623N(c5926hM30448r);
        } else if (i8 > 0) {
            AbstractC6232n.m31000b(c5926hM30448r);
            c5920e2.mo29623N(c5926hM30448r);
        } else {
            long jMo29640O0 = c5920e.mo29640O0(f27096c);
            if (c5926hM30448r == null) {
                c5926hM30448r = jMo29640O0 == -1 ? m30449s(C5906U.f26375p) : m30448r(c5920e.m29732X(jMo29640O0));
            }
            if (m30446p(c5920e, c5926hM30448r)) {
                if (jMo29640O0 == 2) {
                    c5920e2.mo7943K0(c5920e, 3L);
                } else {
                    c5920e2.mo7943K0(c5920e, 2L);
                }
            }
            C2267A c2267a = C2267A.f9604a;
        }
        boolean z10 = c5920e2.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!c5920e.mo29638M()) {
            long jMo29640O1 = c5920e.mo29640O0(f27096c);
            if (jMo29640O1 == -1) {
                c5926hMo29656y = c5920e.m29723H0();
            } else {
                c5926hMo29656y = c5920e.mo29656y(jMo29640O1);
                c5920e.readByte();
            }
            C5926h c5926h2 = f27098e;
            if (AbstractC6232n.m30999a(c5926hMo29656y, c5926h2)) {
                if (!z10 || !arrayList.isEmpty()) {
                    if (!z8 || (!z10 && (arrayList.isEmpty() || AbstractC6232n.m30999a(AbstractC2370p.m11075W(arrayList), c5926h2)))) {
                        arrayList.add(c5926hMo29656y);
                    } else if (!z9 || arrayList.size() != 1) {
                        AbstractC2370p.m11054D(arrayList);
                    }
                }
            } else if (!AbstractC6232n.m30999a(c5926hMo29656y, f27097d) && !AbstractC6232n.m30999a(c5926hMo29656y, C5926h.f26437r)) {
                arrayList.add(c5926hMo29656y);
            }
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (i9 > 0) {
                c5920e2.mo29623N(c5926hM30448r);
            }
            c5920e2.mo29623N((C5926h) arrayList.get(i9));
        }
        if (c5920e2.size() == 0) {
            c5920e2.mo29623N(f27097d);
        }
        return new C5906U(c5920e2.m29723H0());
    }

    /* JADX INFO: renamed from: r */
    private static final C5926h m30448r(byte b9) {
        if (b9 == 47) {
            return f27094a;
        }
        if (b9 == 92) {
            return f27095b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final C5926h m30449s(String str) {
        if (AbstractC6232n.m30999a(str, "/")) {
            return f27094a;
        }
        if (AbstractC6232n.m30999a(str, "\\")) {
            return f27095b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
