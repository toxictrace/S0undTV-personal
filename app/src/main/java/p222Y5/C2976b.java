package p222Y5;

/* JADX INFO: renamed from: Y5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2976b {

    /* JADX INFO: renamed from: a */
    private final C2975a f12463a;

    /* JADX INFO: renamed from: b */
    private final int[] f12464b;

    C2976b(C2975a c2975a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f12463a = c2975a;
        int length = iArr.length;
        int i8 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f12464b = iArr;
            return;
        }
        while (i8 < length && iArr[i8] == 0) {
            i8++;
        }
        if (i8 == length) {
            this.f12464b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i8];
        this.f12464b = iArr2;
        System.arraycopy(iArr, i8, iArr2, 0, iArr2.length);
    }

    /* JADX INFO: renamed from: a */
    C2976b m13783a(C2976b c2976b) {
        if (!this.f12463a.equals(c2976b.f12463a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m13789g()) {
            return c2976b;
        }
        if (c2976b.m13789g()) {
            return this;
        }
        int[] iArr = this.f12464b;
        int[] iArr2 = c2976b.f12464b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i8 = length; i8 < iArr.length; i8++) {
            iArr3[i8] = C2975a.m13773a(iArr2[i8 - length], iArr[i8]);
        }
        return new C2976b(this.f12463a, iArr3);
    }

    /* JADX INFO: renamed from: b */
    C2976b[] m13784b(C2976b c2976b) {
        if (!this.f12463a.equals(c2976b.f12463a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c2976b.m13789g()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        C2976b c2976bM13779g = this.f12463a.m13779g();
        int iM13780h = this.f12463a.m13780h(c2976b.m13786d(c2976b.m13788f()));
        C2976b c2976bM13783a = this;
        while (c2976bM13783a.m13788f() >= c2976b.m13788f() && !c2976bM13783a.m13789g()) {
            int iM13788f = c2976bM13783a.m13788f() - c2976b.m13788f();
            int iM13782j = this.f12463a.m13782j(c2976bM13783a.m13786d(c2976bM13783a.m13788f()), iM13780h);
            C2976b c2976bM13792j = c2976b.m13792j(iM13788f, iM13782j);
            c2976bM13779g = c2976bM13779g.m13783a(this.f12463a.m13774b(iM13788f, iM13782j));
            c2976bM13783a = c2976bM13783a.m13783a(c2976bM13792j);
        }
        return new C2976b[]{c2976bM13779g, c2976bM13783a};
    }

    /* JADX INFO: renamed from: c */
    int m13785c(int i8) {
        if (i8 == 0) {
            return m13786d(0);
        }
        if (i8 == 1) {
            int iM13773a = 0;
            for (int i9 : this.f12464b) {
                iM13773a = C2975a.m13773a(iM13773a, i9);
            }
            return iM13773a;
        }
        int[] iArr = this.f12464b;
        int iM13773a2 = iArr[0];
        int length = iArr.length;
        for (int i10 = 1; i10 < length; i10++) {
            iM13773a2 = C2975a.m13773a(this.f12463a.m13782j(i8, iM13773a2), this.f12464b[i10]);
        }
        return iM13773a2;
    }

    /* JADX INFO: renamed from: d */
    int m13786d(int i8) {
        int[] iArr = this.f12464b;
        return iArr[(iArr.length - 1) - i8];
    }

    /* JADX INFO: renamed from: e */
    int[] m13787e() {
        return this.f12464b;
    }

    /* JADX INFO: renamed from: f */
    int m13788f() {
        return this.f12464b.length - 1;
    }

    /* JADX INFO: renamed from: g */
    boolean m13789g() {
        return this.f12464b[0] == 0;
    }

    /* JADX INFO: renamed from: h */
    C2976b m13790h(int i8) {
        if (i8 == 0) {
            return this.f12463a.m13779g();
        }
        if (i8 == 1) {
            return this;
        }
        int length = this.f12464b.length;
        int[] iArr = new int[length];
        for (int i9 = 0; i9 < length; i9++) {
            iArr[i9] = this.f12463a.m13782j(this.f12464b[i9], i8);
        }
        return new C2976b(this.f12463a, iArr);
    }

    /* JADX INFO: renamed from: i */
    C2976b m13791i(C2976b c2976b) {
        if (!this.f12463a.equals(c2976b.f12463a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m13789g() || c2976b.m13789g()) {
            return this.f12463a.m13779g();
        }
        int[] iArr = this.f12464b;
        int length = iArr.length;
        int[] iArr2 = c2976b.f12464b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = iArr[i8];
            for (int i10 = 0; i10 < length2; i10++) {
                int i11 = i8 + i10;
                iArr3[i11] = C2975a.m13773a(iArr3[i11], this.f12463a.m13782j(i9, iArr2[i10]));
            }
        }
        return new C2976b(this.f12463a, iArr3);
    }

    /* JADX INFO: renamed from: j */
    C2976b m13792j(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        if (i9 == 0) {
            return this.f12463a.m13779g();
        }
        int length = this.f12464b.length;
        int[] iArr = new int[i8 + length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = this.f12463a.m13782j(this.f12464b[i10], i9);
        }
        return new C2976b(this.f12463a, iArr);
    }

    public String toString() {
        if (m13789g()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(m13788f() * 8);
        for (int iM13788f = m13788f(); iM13788f >= 0; iM13788f--) {
            int iM13786d = m13786d(iM13788f);
            if (iM13786d != 0) {
                if (iM13786d < 0) {
                    if (iM13788f == m13788f()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    iM13786d = -iM13786d;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iM13788f == 0 || iM13786d != 1) {
                    int iM13781i = this.f12463a.m13781i(iM13786d);
                    if (iM13781i == 0) {
                        sb.append('1');
                    } else if (iM13781i == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iM13781i);
                    }
                }
                if (iM13788f != 0) {
                    if (iM13788f == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iM13788f);
                    }
                }
            }
        }
        return sb.toString();
    }
}
