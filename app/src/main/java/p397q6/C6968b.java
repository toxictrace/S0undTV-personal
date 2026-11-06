package p397q6;

import java.util.ArrayList;
import java.util.List;
import p141P5.C1986m;
import p141P5.InterfaceC1993t;
import p204W5.C2698b;

/* JADX INFO: renamed from: q6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6968b {

    /* JADX INFO: renamed from: a */
    private final C2698b f30633a;

    /* JADX INFO: renamed from: c */
    private final int f30635c;

    /* JADX INFO: renamed from: d */
    private final int f30636d;

    /* JADX INFO: renamed from: e */
    private final int f30637e;

    /* JADX INFO: renamed from: f */
    private final int f30638f;

    /* JADX INFO: renamed from: g */
    private final float f30639g;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1993t f30641i;

    /* JADX INFO: renamed from: b */
    private final List f30634b = new ArrayList(5);

    /* JADX INFO: renamed from: h */
    private final int[] f30640h = new int[3];

    C6968b(C2698b c2698b, int i8, int i9, int i10, int i11, float f9, InterfaceC1993t interfaceC1993t) {
        this.f30633a = c2698b;
        this.f30635c = i8;
        this.f30636d = i9;
        this.f30637e = i10;
        this.f30638f = i11;
        this.f30639g = f9;
        this.f30641i = interfaceC1993t;
    }

    /* JADX INFO: renamed from: a */
    private static float m33001a(int[] iArr, int i8) {
        return (i8 - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* JADX INFO: renamed from: b */
    private float m33002b(int i8, int i9, int i10, int i11) {
        C2698b c2698b = this.f30633a;
        int iM12703j = c2698b.m12703j();
        int[] iArr = this.f30640h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i12 = i8;
        while (i12 >= 0 && c2698b.m12700g(i9, i12)) {
            int i13 = iArr[1];
            if (i13 > i10) {
                break;
            }
            iArr[1] = i13 + 1;
            i12--;
        }
        if (i12 >= 0 && iArr[1] <= i10) {
            while (i12 >= 0 && !c2698b.m12700g(i9, i12)) {
                int i14 = iArr[0];
                if (i14 > i10) {
                    break;
                }
                iArr[0] = i14 + 1;
                i12--;
            }
            if (iArr[0] > i10) {
                return Float.NaN;
            }
            int i15 = i8 + 1;
            while (i15 < iM12703j && c2698b.m12700g(i9, i15)) {
                int i16 = iArr[1];
                if (i16 > i10) {
                    break;
                }
                iArr[1] = i16 + 1;
                i15++;
            }
            if (i15 != iM12703j && iArr[1] <= i10) {
                while (i15 < iM12703j && !c2698b.m12700g(i9, i15)) {
                    int i17 = iArr[2];
                    if (i17 > i10) {
                        break;
                    }
                    iArr[2] = i17 + 1;
                    i15++;
                }
                int i18 = iArr[2];
                if (i18 <= i10 && Math.abs(((iArr[0] + iArr[1]) + i18) - i11) * 5 < i11 * 2 && m33003d(iArr)) {
                    return m33001a(iArr, i15);
                }
            }
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: d */
    private boolean m33003d(int[] iArr) {
        float f9 = this.f30639g;
        float f10 = f9 / 2.0f;
        for (int i8 = 0; i8 < 3; i8++) {
            if (Math.abs(f9 - iArr[i8]) >= f10) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private C6967a m33004e(int[] iArr, int i8, int i9) {
        int i10 = iArr[0] + iArr[1] + iArr[2];
        float fM33001a = m33001a(iArr, i9);
        float fM33002b = m33002b(i8, (int) fM33001a, iArr[1] * 2, i10);
        if (Float.isNaN(fM33002b)) {
            return null;
        }
        float f9 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (C6967a c6967a : this.f30634b) {
            if (c6967a.m32999f(f9, fM33002b, fM33001a)) {
                return c6967a.m33000g(fM33002b, fM33001a, f9);
            }
        }
        C6967a c6967a2 = new C6967a(fM33001a, fM33002b, f9);
        this.f30634b.add(c6967a2);
        InterfaceC1993t interfaceC1993t = this.f30641i;
        if (interfaceC1993t == null) {
            return null;
        }
        interfaceC1993t.mo9452a(c6967a2);
        return null;
    }

    /* JADX INFO: renamed from: c */
    C6967a m33005c() throws C1986m {
        C6967a c6967aM33004e;
        C6967a c6967aM33004e2;
        int i8 = this.f30635c;
        int i9 = this.f30638f;
        int i10 = this.f30637e + i8;
        int i11 = this.f30636d + (i9 / 2);
        int[] iArr = new int[3];
        for (int i12 = 0; i12 < i9; i12++) {
            int i13 = ((i12 & 1) == 0 ? (i12 + 1) / 2 : -((i12 + 1) / 2)) + i11;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i14 = i8;
            while (i14 < i10 && !this.f30633a.m12700g(i14, i13)) {
                i14++;
            }
            int i15 = 0;
            while (i14 < i10) {
                if (!this.f30633a.m12700g(i14, i13)) {
                    if (i15 == 1) {
                        i15++;
                    }
                    iArr[i15] = iArr[i15] + 1;
                } else if (i15 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i15 != 2) {
                    i15++;
                    iArr[i15] = iArr[i15] + 1;
                } else {
                    if (m33003d(iArr) && (c6967aM33004e2 = m33004e(iArr, i13, i14)) != null) {
                        return c6967aM33004e2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i15 = 1;
                }
                i14++;
            }
            if (m33003d(iArr) && (c6967aM33004e = m33004e(iArr, i13, i10)) != null) {
                return c6967aM33004e;
            }
        }
        if (this.f30634b.isEmpty()) {
            throw C1986m.m9436a();
        }
        return (C6967a) this.f30634b.get(0);
    }
}
