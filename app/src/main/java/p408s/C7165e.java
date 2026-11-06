package p408s;

import p169S6.AbstractC2364j;
import p305g7.AbstractC6232n;
import p417t.AbstractC7298d;

/* JADX INFO: renamed from: s.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7165e {

    /* JADX INFO: renamed from: a */
    private Object[] f31202a;

    /* JADX INFO: renamed from: b */
    private int f31203b;

    /* JADX INFO: renamed from: c */
    private int f31204c;

    /* JADX INFO: renamed from: d */
    private int f31205d;

    public C7165e(int i8) {
        if (!(i8 >= 1)) {
            AbstractC7298d.m34310a("capacity must be >= 1");
        }
        if (!(i8 <= 1073741824)) {
            AbstractC7298d.m34310a("capacity must be <= 2^30");
        }
        i8 = Integer.bitCount(i8) != 1 ? Integer.highestOneBit(i8 - 1) << 1 : i8;
        this.f31205d = i8 - 1;
        this.f31202a = new Object[i8];
    }

    /* JADX INFO: renamed from: d */
    private final void m33812d() {
        Object[] objArr = this.f31202a;
        int length = objArr.length;
        int i8 = this.f31203b;
        int i9 = length - i8;
        int i10 = length << 1;
        if (i10 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        Object[] objArr2 = new Object[i10];
        AbstractC2364j.m10986i(objArr, objArr2, 0, i8, length);
        AbstractC2364j.m10986i(this.f31202a, objArr2, i9, 0, this.f31203b);
        this.f31202a = objArr2;
        this.f31203b = 0;
        this.f31204c = length;
        this.f31205d = i10 - 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m33813a(Object obj) {
        int i8 = (this.f31203b - 1) & this.f31205d;
        this.f31203b = i8;
        this.f31202a[i8] = obj;
        if (i8 == this.f31204c) {
            m33812d();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m33814b(Object obj) {
        Object[] objArr = this.f31202a;
        int i8 = this.f31204c;
        objArr[i8] = obj;
        int i9 = this.f31205d & (i8 + 1);
        this.f31204c = i9;
        if (i9 == this.f31203b) {
            m33812d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m33815c() {
        m33818g(m33819h());
    }

    /* JADX INFO: renamed from: e */
    public final Object m33816e(int i8) {
        if (i8 < 0 || i8 >= m33819h()) {
            C7167g c7167g = C7167g.f31210a;
            throw new ArrayIndexOutOfBoundsException();
        }
        Object obj = this.f31202a[this.f31205d & (this.f31203b + i8)];
        AbstractC6232n.m31000b(obj);
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public final void m33817f(int i8) {
        if (i8 <= 0) {
            return;
        }
        if (i8 > m33819h()) {
            C7167g c7167g = C7167g.f31210a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i9 = this.f31204c;
        int i10 = i8 < i9 ? i9 - i8 : 0;
        for (int i11 = i10; i11 < i9; i11++) {
            this.f31202a[i11] = null;
        }
        int i12 = this.f31204c;
        int i13 = i12 - i10;
        int i14 = i8 - i13;
        this.f31204c = i12 - i13;
        if (i14 > 0) {
            int length = this.f31202a.length;
            this.f31204c = length;
            int i15 = length - i14;
            for (int i16 = i15; i16 < length; i16++) {
                this.f31202a[i16] = null;
            }
            this.f31204c = i15;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m33818g(int i8) {
        if (i8 <= 0) {
            return;
        }
        if (i8 > m33819h()) {
            C7167g c7167g = C7167g.f31210a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int length = this.f31202a.length;
        int i9 = this.f31203b;
        if (i8 < length - i9) {
            length = i9 + i8;
        }
        while (i9 < length) {
            this.f31202a[i9] = null;
            i9++;
        }
        int i10 = this.f31203b;
        int i11 = length - i10;
        int i12 = i8 - i11;
        this.f31203b = this.f31205d & (i10 + i11);
        if (i12 > 0) {
            for (int i13 = 0; i13 < i12; i13++) {
                this.f31202a[i13] = null;
            }
            this.f31203b = i12;
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m33819h() {
        return (this.f31204c - this.f31203b) & this.f31205d;
    }
}
