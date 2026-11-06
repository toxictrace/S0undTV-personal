package p351l6;

import p141P5.C1977d;

/* JADX INFO: renamed from: l6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6578a {

    /* JADX INFO: renamed from: a */
    private final C6579b f28888a = C6579b.f28889f;

    /* JADX INFO: renamed from: b */
    private int[] m32054b(C6580c c6580c) throws C1977d {
        int iM32071d = c6580c.m32071d();
        int[] iArr = new int[iM32071d];
        int i8 = 0;
        for (int i9 = 1; i9 < this.f28888a.m32062e() && i8 < iM32071d; i9++) {
            if (c6580c.m32069b(i9) == 0) {
                iArr[i8] = this.f28888a.m32064g(i9);
                i8++;
            }
        }
        if (i8 == iM32071d) {
            return iArr;
        }
        throw C1977d.m9417a();
    }

    /* JADX INFO: renamed from: c */
    private int[] m32055c(C6580c c6580c, C6580c c6580c2, int[] iArr) {
        int iM32071d = c6580c2.m32071d();
        if (iM32071d < 1) {
            return new int[0];
        }
        int[] iArr2 = new int[iM32071d];
        for (int i8 = 1; i8 <= iM32071d; i8++) {
            iArr2[iM32071d - i8] = this.f28888a.m32066i(i8, c6580c2.m32070c(i8));
        }
        C6580c c6580c3 = new C6580c(this.f28888a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i9 = 0; i9 < length; i9++) {
            int iM32064g = this.f28888a.m32064g(iArr[i9]);
            iArr3[i9] = this.f28888a.m32066i(this.f28888a.m32067j(0, c6580c.m32069b(iM32064g)), this.f28888a.m32064g(c6580c3.m32069b(iM32064g)));
        }
        return iArr3;
    }

    /* JADX INFO: renamed from: d */
    private C6580c[] m32056d(C6580c c6580c, C6580c c6580c2, int i8) throws C1977d {
        if (c6580c.m32071d() < c6580c2.m32071d()) {
            c6580c2 = c6580c;
            c6580c = c6580c2;
        }
        C6580c c6580cM32063f = this.f28888a.m32063f();
        C6580c c6580cM32061d = this.f28888a.m32061d();
        while (true) {
            C6580c c6580c3 = c6580c2;
            c6580c2 = c6580c;
            c6580c = c6580c3;
            C6580c c6580c4 = c6580cM32061d;
            C6580c c6580c5 = c6580cM32063f;
            c6580cM32063f = c6580c4;
            if (c6580c.m32071d() < i8 / 2) {
                int iM32070c = c6580cM32063f.m32070c(0);
                if (iM32070c == 0) {
                    throw C1977d.m9417a();
                }
                int iM32064g = this.f28888a.m32064g(iM32070c);
                return new C6580c[]{c6580cM32063f.m32073f(iM32064g), c6580c.m32073f(iM32064g)};
            }
            if (c6580c.m32072e()) {
                throw C1977d.m9417a();
            }
            C6580c c6580cM32063f2 = this.f28888a.m32063f();
            int iM32064g2 = this.f28888a.m32064g(c6580c.m32070c(c6580c.m32071d()));
            while (c6580c2.m32071d() >= c6580c.m32071d() && !c6580c2.m32072e()) {
                int iM32071d = c6580c2.m32071d() - c6580c.m32071d();
                int iM32066i = this.f28888a.m32066i(c6580c2.m32070c(c6580c2.m32071d()), iM32064g2);
                c6580cM32063f2 = c6580cM32063f2.m32068a(this.f28888a.m32059b(iM32071d, iM32066i));
                c6580c2 = c6580c2.m32077j(c6580c.m32075h(iM32071d, iM32066i));
            }
            c6580cM32061d = c6580cM32063f2.m32074g(c6580cM32063f).m32077j(c6580c5).m32076i();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m32057a(int[] iArr, int i8, int[] iArr2) throws C1977d {
        C6580c c6580c = new C6580c(this.f28888a, iArr);
        int[] iArr3 = new int[i8];
        boolean z8 = false;
        for (int i9 = i8; i9 > 0; i9--) {
            int iM32069b = c6580c.m32069b(this.f28888a.m32060c(i9));
            iArr3[i8 - i9] = iM32069b;
            if (iM32069b != 0) {
                z8 = true;
            }
        }
        if (!z8) {
            return 0;
        }
        C6580c c6580cM32061d = this.f28888a.m32061d();
        if (iArr2 != null) {
            for (int i10 : iArr2) {
                int iM32060c = this.f28888a.m32060c((iArr.length - 1) - i10);
                C6579b c6579b = this.f28888a;
                c6580cM32061d = c6580cM32061d.m32074g(new C6580c(c6579b, new int[]{c6579b.m32067j(0, iM32060c), 1}));
            }
        }
        C6580c[] c6580cArrM32056d = m32056d(this.f28888a.m32059b(i8, 1), new C6580c(this.f28888a, iArr3), i8);
        C6580c c6580c2 = c6580cArrM32056d[0];
        C6580c c6580c3 = c6580cArrM32056d[1];
        int[] iArrM32054b = m32054b(c6580c2);
        int[] iArrM32055c = m32055c(c6580c3, c6580c2, iArrM32054b);
        for (int i11 = 0; i11 < iArrM32054b.length; i11++) {
            int length = (iArr.length - 1) - this.f28888a.m32065h(iArrM32054b[i11]);
            if (length < 0) {
                throw C1977d.m9417a();
            }
            iArr[length] = this.f28888a.m32067j(iArr[length], iArrM32055c[i11]);
        }
        return iArrM32054b.length;
    }
}
