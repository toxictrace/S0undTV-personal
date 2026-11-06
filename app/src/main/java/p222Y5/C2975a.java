package p222Y5;

/* JADX INFO: renamed from: Y5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2975a {

    /* JADX INFO: renamed from: h */
    public static final C2975a f12448h = new C2975a(4201, 4096, 1);

    /* JADX INFO: renamed from: i */
    public static final C2975a f12449i = new C2975a(1033, 1024, 1);

    /* JADX INFO: renamed from: j */
    public static final C2975a f12450j;

    /* JADX INFO: renamed from: k */
    public static final C2975a f12451k;

    /* JADX INFO: renamed from: l */
    public static final C2975a f12452l;

    /* JADX INFO: renamed from: m */
    public static final C2975a f12453m;

    /* JADX INFO: renamed from: n */
    public static final C2975a f12454n;

    /* JADX INFO: renamed from: o */
    public static final C2975a f12455o;

    /* JADX INFO: renamed from: a */
    private final int[] f12456a;

    /* JADX INFO: renamed from: b */
    private final int[] f12457b;

    /* JADX INFO: renamed from: c */
    private final C2976b f12458c;

    /* JADX INFO: renamed from: d */
    private final C2976b f12459d;

    /* JADX INFO: renamed from: e */
    private final int f12460e;

    /* JADX INFO: renamed from: f */
    private final int f12461f;

    /* JADX INFO: renamed from: g */
    private final int f12462g;

    static {
        C2975a c2975a = new C2975a(67, 64, 1);
        f12450j = c2975a;
        f12451k = new C2975a(19, 16, 1);
        f12452l = new C2975a(285, 256, 0);
        C2975a c2975a2 = new C2975a(301, 256, 1);
        f12453m = c2975a2;
        f12454n = c2975a2;
        f12455o = c2975a;
    }

    public C2975a(int i8, int i9, int i10) {
        this.f12461f = i8;
        this.f12460e = i9;
        this.f12462g = i10;
        this.f12456a = new int[i9];
        this.f12457b = new int[i9];
        int i11 = 1;
        for (int i12 = 0; i12 < i9; i12++) {
            this.f12456a[i12] = i11;
            i11 *= 2;
            if (i11 >= i9) {
                i11 = (i11 ^ i8) & (i9 - 1);
            }
        }
        for (int i13 = 0; i13 < i9 - 1; i13++) {
            this.f12457b[this.f12456a[i13]] = i13;
        }
        this.f12458c = new C2976b(this, new int[]{0});
        this.f12459d = new C2976b(this, new int[]{1});
    }

    /* JADX INFO: renamed from: a */
    static int m13773a(int i8, int i9) {
        return i8 ^ i9;
    }

    /* JADX INFO: renamed from: b */
    C2976b m13774b(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        if (i9 == 0) {
            return this.f12458c;
        }
        int[] iArr = new int[i8 + 1];
        iArr[0] = i9;
        return new C2976b(this, iArr);
    }

    /* JADX INFO: renamed from: c */
    int m13775c(int i8) {
        return this.f12456a[i8];
    }

    /* JADX INFO: renamed from: d */
    public int m13776d() {
        return this.f12462g;
    }

    /* JADX INFO: renamed from: e */
    C2976b m13777e() {
        return this.f12459d;
    }

    /* JADX INFO: renamed from: f */
    public int m13778f() {
        return this.f12460e;
    }

    /* JADX INFO: renamed from: g */
    C2976b m13779g() {
        return this.f12458c;
    }

    /* JADX INFO: renamed from: h */
    int m13780h(int i8) {
        if (i8 != 0) {
            return this.f12456a[(this.f12460e - this.f12457b[i8]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: renamed from: i */
    int m13781i(int i8) {
        if (i8 != 0) {
            return this.f12457b[i8];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: j */
    int m13782j(int i8, int i9) {
        if (i8 == 0 || i9 == 0) {
            return 0;
        }
        int[] iArr = this.f12456a;
        int[] iArr2 = this.f12457b;
        return iArr[(iArr2[i8] + iArr2[i9]) % (this.f12460e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f12461f) + ',' + this.f12460e + ')';
    }
}
