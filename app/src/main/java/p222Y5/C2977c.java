package p222Y5;

/* JADX INFO: renamed from: Y5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2977c {

    /* JADX INFO: renamed from: a */
    private final C2975a f12465a;

    public C2977c(C2975a c2975a) {
        this.f12465a = c2975a;
    }

    /* JADX INFO: renamed from: b */
    private int[] m13793b(C2976b c2976b) throws C2979e {
        int iM13788f = c2976b.m13788f();
        if (iM13788f == 1) {
            return new int[]{c2976b.m13786d(1)};
        }
        int[] iArr = new int[iM13788f];
        int i8 = 0;
        for (int i9 = 1; i9 < this.f12465a.m13778f() && i8 < iM13788f; i9++) {
            if (c2976b.m13785c(i9) == 0) {
                iArr[i8] = this.f12465a.m13780h(i9);
                i8++;
            }
        }
        if (i8 == iM13788f) {
            return iArr;
        }
        throw new C2979e("Error locator degree does not match number of roots");
    }

    /* JADX INFO: renamed from: c */
    private int[] m13794c(C2976b c2976b, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            int iM13780h = this.f12465a.m13780h(iArr[i8]);
            int iM13782j = 1;
            for (int i9 = 0; i9 < length; i9++) {
                if (i8 != i9) {
                    int iM13782j2 = this.f12465a.m13782j(iArr[i9], iM13780h);
                    iM13782j = this.f12465a.m13782j(iM13782j, (iM13782j2 & 1) == 0 ? iM13782j2 | 1 : iM13782j2 & (-2));
                }
            }
            iArr2[i8] = this.f12465a.m13782j(c2976b.m13785c(iM13780h), this.f12465a.m13780h(iM13782j));
            if (this.f12465a.m13776d() != 0) {
                iArr2[i8] = this.f12465a.m13782j(iArr2[i8], iM13780h);
            }
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: d */
    private C2976b[] m13795d(C2976b c2976b, C2976b c2976b2, int i8) throws C2979e {
        if (c2976b.m13788f() < c2976b2.m13788f()) {
            c2976b2 = c2976b;
            c2976b = c2976b2;
        }
        C2976b c2976bM13779g = this.f12465a.m13779g();
        C2976b c2976bM13777e = this.f12465a.m13777e();
        do {
            C2976b c2976b3 = c2976b2;
            c2976b2 = c2976b;
            c2976b = c2976b3;
            C2976b c2976b4 = c2976bM13777e;
            C2976b c2976b5 = c2976bM13779g;
            c2976bM13779g = c2976b4;
            if (c2976b.m13788f() * 2 < i8) {
                int iM13786d = c2976bM13779g.m13786d(0);
                if (iM13786d == 0) {
                    throw new C2979e("sigmaTilde(0) was zero");
                }
                int iM13780h = this.f12465a.m13780h(iM13786d);
                return new C2976b[]{c2976bM13779g.m13790h(iM13780h), c2976b.m13790h(iM13780h)};
            }
            if (c2976b.m13789g()) {
                throw new C2979e("r_{i-1} was zero");
            }
            C2976b c2976bM13779g2 = this.f12465a.m13779g();
            int iM13780h2 = this.f12465a.m13780h(c2976b.m13786d(c2976b.m13788f()));
            while (c2976b2.m13788f() >= c2976b.m13788f() && !c2976b2.m13789g()) {
                int iM13788f = c2976b2.m13788f() - c2976b.m13788f();
                int iM13782j = this.f12465a.m13782j(c2976b2.m13786d(c2976b2.m13788f()), iM13780h2);
                c2976bM13779g2 = c2976bM13779g2.m13783a(this.f12465a.m13774b(iM13788f, iM13782j));
                c2976b2 = c2976b2.m13783a(c2976b.m13792j(iM13788f, iM13782j));
            }
            c2976bM13777e = c2976bM13779g2.m13791i(c2976bM13779g).m13783a(c2976b5);
        } while (c2976b2.m13788f() < c2976b.m13788f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + c2976b2 + ", rLast: " + c2976b);
    }

    /* JADX INFO: renamed from: a */
    public int m13796a(int[] iArr, int i8) throws C2979e {
        C2976b c2976b = new C2976b(this.f12465a, iArr);
        int[] iArr2 = new int[i8];
        boolean z8 = true;
        for (int i9 = 0; i9 < i8; i9++) {
            C2975a c2975a = this.f12465a;
            int iM13785c = c2976b.m13785c(c2975a.m13775c(c2975a.m13776d() + i9));
            iArr2[(i8 - 1) - i9] = iM13785c;
            if (iM13785c != 0) {
                z8 = false;
            }
        }
        if (z8) {
            return 0;
        }
        C2976b[] c2976bArrM13795d = m13795d(this.f12465a.m13774b(i8, 1), new C2976b(this.f12465a, iArr2), i8);
        C2976b c2976b2 = c2976bArrM13795d[0];
        C2976b c2976b3 = c2976bArrM13795d[1];
        int[] iArrM13793b = m13793b(c2976b2);
        int[] iArrM13794c = m13794c(c2976b3, iArrM13793b);
        for (int i10 = 0; i10 < iArrM13793b.length; i10++) {
            int length = (iArr.length - 1) - this.f12465a.m13781i(iArrM13793b[i10]);
            if (length < 0) {
                throw new C2979e("Bad error location");
            }
            iArr[length] = C2975a.m13773a(iArr[length], iArrM13794c[i10]);
        }
        return iArrM13793b.length;
    }
}
