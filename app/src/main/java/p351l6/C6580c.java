package p351l6;

/* JADX INFO: renamed from: l6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6580c {

    /* JADX INFO: renamed from: a */
    private final C6579b f28895a;

    /* JADX INFO: renamed from: b */
    private final int[] f28896b;

    C6580c(C6579b c6579b, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f28895a = c6579b;
        int length = iArr.length;
        int i8 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f28896b = iArr;
            return;
        }
        while (i8 < length && iArr[i8] == 0) {
            i8++;
        }
        if (i8 == length) {
            this.f28896b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i8];
        this.f28896b = iArr2;
        System.arraycopy(iArr, i8, iArr2, 0, iArr2.length);
    }

    /* JADX INFO: renamed from: a */
    C6580c m32068a(C6580c c6580c) {
        if (!this.f28895a.equals(c6580c.f28895a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (m32072e()) {
            return c6580c;
        }
        if (c6580c.m32072e()) {
            return this;
        }
        int[] iArr = this.f28896b;
        int[] iArr2 = c6580c.f28896b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i8 = length; i8 < iArr.length; i8++) {
            iArr3[i8] = this.f28895a.m32058a(iArr2[i8 - length], iArr[i8]);
        }
        return new C6580c(this.f28895a, iArr3);
    }

    /* JADX INFO: renamed from: b */
    int m32069b(int i8) {
        if (i8 == 0) {
            return m32070c(0);
        }
        if (i8 == 1) {
            int iM32058a = 0;
            for (int i9 : this.f28896b) {
                iM32058a = this.f28895a.m32058a(iM32058a, i9);
            }
            return iM32058a;
        }
        int[] iArr = this.f28896b;
        int iM32058a2 = iArr[0];
        int length = iArr.length;
        for (int i10 = 1; i10 < length; i10++) {
            C6579b c6579b = this.f28895a;
            iM32058a2 = c6579b.m32058a(c6579b.m32066i(i8, iM32058a2), this.f28896b[i10]);
        }
        return iM32058a2;
    }

    /* JADX INFO: renamed from: c */
    int m32070c(int i8) {
        int[] iArr = this.f28896b;
        return iArr[(iArr.length - 1) - i8];
    }

    /* JADX INFO: renamed from: d */
    int m32071d() {
        return this.f28896b.length - 1;
    }

    /* JADX INFO: renamed from: e */
    boolean m32072e() {
        return this.f28896b[0] == 0;
    }

    /* JADX INFO: renamed from: f */
    C6580c m32073f(int i8) {
        if (i8 == 0) {
            return this.f28895a.m32063f();
        }
        if (i8 == 1) {
            return this;
        }
        int length = this.f28896b.length;
        int[] iArr = new int[length];
        for (int i9 = 0; i9 < length; i9++) {
            iArr[i9] = this.f28895a.m32066i(this.f28896b[i9], i8);
        }
        return new C6580c(this.f28895a, iArr);
    }

    /* JADX INFO: renamed from: g */
    C6580c m32074g(C6580c c6580c) {
        if (!this.f28895a.equals(c6580c.f28895a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (m32072e() || c6580c.m32072e()) {
            return this.f28895a.m32063f();
        }
        int[] iArr = this.f28896b;
        int length = iArr.length;
        int[] iArr2 = c6580c.f28896b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = iArr[i8];
            for (int i10 = 0; i10 < length2; i10++) {
                int i11 = i8 + i10;
                C6579b c6579b = this.f28895a;
                iArr3[i11] = c6579b.m32058a(iArr3[i11], c6579b.m32066i(i9, iArr2[i10]));
            }
        }
        return new C6580c(this.f28895a, iArr3);
    }

    /* JADX INFO: renamed from: h */
    C6580c m32075h(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        if (i9 == 0) {
            return this.f28895a.m32063f();
        }
        int length = this.f28896b.length;
        int[] iArr = new int[i8 + length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = this.f28895a.m32066i(this.f28896b[i10], i9);
        }
        return new C6580c(this.f28895a, iArr);
    }

    /* JADX INFO: renamed from: i */
    C6580c m32076i() {
        int length = this.f28896b.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = this.f28895a.m32067j(0, this.f28896b[i8]);
        }
        return new C6580c(this.f28895a, iArr);
    }

    /* JADX INFO: renamed from: j */
    C6580c m32077j(C6580c c6580c) {
        if (this.f28895a.equals(c6580c.f28895a)) {
            return c6580c.m32072e() ? this : m32068a(c6580c.m32076i());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(m32071d() * 8);
        for (int iM32071d = m32071d(); iM32071d >= 0; iM32071d--) {
            int iM32070c = m32070c(iM32071d);
            if (iM32070c != 0) {
                if (iM32070c < 0) {
                    sb.append(" - ");
                    iM32070c = -iM32070c;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iM32071d == 0 || iM32070c != 1) {
                    sb.append(iM32070c);
                }
                if (iM32071d != 0) {
                    if (iM32071d == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iM32071d);
                    }
                }
            }
        }
        return sb.toString();
    }
}
