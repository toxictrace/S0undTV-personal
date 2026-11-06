package p408s;

import p169S6.AbstractC2364j;
import p305g7.AbstractC6226h;
import p417t.AbstractC7298d;

/* JADX INFO: renamed from: s.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7166f {

    /* JADX INFO: renamed from: a */
    private int[] f31206a;

    /* JADX INFO: renamed from: b */
    private int f31207b;

    /* JADX INFO: renamed from: c */
    private int f31208c;

    /* JADX INFO: renamed from: d */
    private int f31209d;

    public C7166f() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: c */
    private final void m33820c() {
        int[] iArr = this.f31206a;
        int length = iArr.length;
        int i8 = this.f31207b;
        int i9 = length - i8;
        int i10 = length << 1;
        if (i10 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i10];
        AbstractC2364j.m10984g(iArr, iArr2, 0, i8, length);
        AbstractC2364j.m10984g(this.f31206a, iArr2, i9, 0, this.f31207b);
        this.f31206a = iArr2;
        this.f31207b = 0;
        this.f31208c = length;
        this.f31209d = i10 - 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m33821a(int i8) {
        int[] iArr = this.f31206a;
        int i9 = this.f31208c;
        iArr[i9] = i8;
        int i10 = this.f31209d & (i9 + 1);
        this.f31208c = i10;
        if (i10 == this.f31207b) {
            m33820c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m33822b() {
        this.f31208c = this.f31207b;
    }

    /* JADX INFO: renamed from: d */
    public final int m33823d(int i8) {
        if (i8 < 0 || i8 >= m33826g()) {
            C7167g c7167g = C7167g.f31210a;
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f31206a[this.f31209d & (this.f31207b + i8)];
    }

    /* JADX INFO: renamed from: e */
    public final int m33824e() {
        int i8 = this.f31207b;
        int i9 = this.f31208c;
        if (i8 != i9) {
            return this.f31206a[(i9 - 1) & this.f31209d];
        }
        C7167g c7167g = C7167g.f31210a;
        throw new ArrayIndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: f */
    public final int m33825f() {
        int i8 = this.f31207b;
        int i9 = this.f31208c;
        if (i8 == i9) {
            C7167g c7167g = C7167g.f31210a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i10 = this.f31209d & (i9 - 1);
        int i11 = this.f31206a[i10];
        this.f31208c = i10;
        return i11;
    }

    /* JADX INFO: renamed from: g */
    public final int m33826g() {
        return (this.f31208c - this.f31207b) & this.f31209d;
    }

    public C7166f(int i8) {
        if (!(i8 >= 1)) {
            AbstractC7298d.m34310a("capacity must be >= 1");
        }
        if (!(i8 <= 1073741824)) {
            AbstractC7298d.m34310a("capacity must be <= 2^30");
        }
        i8 = Integer.bitCount(i8) != 1 ? Integer.highestOneBit(i8 - 1) << 1 : i8;
        this.f31209d = i8 - 1;
        this.f31206a = new int[i8];
    }

    public /* synthetic */ C7166f(int i8, int i9, AbstractC6226h abstractC6226h) {
        this((i9 & 1) != 0 ? 8 : i8);
    }
}
