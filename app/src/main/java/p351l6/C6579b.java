package p351l6;

/* JADX INFO: renamed from: l6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6579b {

    /* JADX INFO: renamed from: f */
    public static final C6579b f28889f = new C6579b(929, 3);

    /* JADX INFO: renamed from: a */
    private final int[] f28890a;

    /* JADX INFO: renamed from: b */
    private final int[] f28891b;

    /* JADX INFO: renamed from: c */
    private final C6580c f28892c;

    /* JADX INFO: renamed from: d */
    private final C6580c f28893d;

    /* JADX INFO: renamed from: e */
    private final int f28894e;

    private C6579b(int i8, int i9) {
        this.f28894e = i8;
        this.f28890a = new int[i8];
        this.f28891b = new int[i8];
        int i10 = 1;
        for (int i11 = 0; i11 < i8; i11++) {
            this.f28890a[i11] = i10;
            i10 = (i10 * i9) % i8;
        }
        for (int i12 = 0; i12 < i8 - 1; i12++) {
            this.f28891b[this.f28890a[i12]] = i12;
        }
        this.f28892c = new C6580c(this, new int[]{0});
        this.f28893d = new C6580c(this, new int[]{1});
    }

    /* JADX INFO: renamed from: a */
    int m32058a(int i8, int i9) {
        return (i8 + i9) % this.f28894e;
    }

    /* JADX INFO: renamed from: b */
    C6580c m32059b(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        if (i9 == 0) {
            return this.f28892c;
        }
        int[] iArr = new int[i8 + 1];
        iArr[0] = i9;
        return new C6580c(this, iArr);
    }

    /* JADX INFO: renamed from: c */
    int m32060c(int i8) {
        return this.f28890a[i8];
    }

    /* JADX INFO: renamed from: d */
    C6580c m32061d() {
        return this.f28893d;
    }

    /* JADX INFO: renamed from: e */
    int m32062e() {
        return this.f28894e;
    }

    /* JADX INFO: renamed from: f */
    C6580c m32063f() {
        return this.f28892c;
    }

    /* JADX INFO: renamed from: g */
    int m32064g(int i8) {
        if (i8 != 0) {
            return this.f28890a[(this.f28894e - this.f28891b[i8]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: renamed from: h */
    int m32065h(int i8) {
        if (i8 != 0) {
            return this.f28891b[i8];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: i */
    int m32066i(int i8, int i9) {
        if (i8 == 0 || i9 == 0) {
            return 0;
        }
        int[] iArr = this.f28890a;
        int[] iArr2 = this.f28891b;
        return iArr[(iArr2[i8] + iArr2[i9]) % (this.f28894e - 1)];
    }

    /* JADX INFO: renamed from: j */
    int m32067j(int i8, int i9) {
        int i10 = this.f28894e;
        return ((i8 + i10) - i9) % i10;
    }
}
