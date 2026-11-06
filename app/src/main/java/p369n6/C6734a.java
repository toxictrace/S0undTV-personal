package p369n6;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: n6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6734a {

    /* JADX INFO: renamed from: a */
    private final C6735b[] f29527a;

    /* JADX INFO: renamed from: b */
    private int f29528b;

    /* JADX INFO: renamed from: c */
    private final int f29529c;

    /* JADX INFO: renamed from: d */
    private final int f29530d;

    C6734a(int i8, int i9) {
        C6735b[] c6735bArr = new C6735b[i8];
        this.f29527a = c6735bArr;
        int length = c6735bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f29527a[i10] = new C6735b(((i9 + 4) * 17) + 1);
        }
        this.f29530d = i9 * 17;
        this.f29529c = i8;
        this.f29528b = -1;
    }

    /* JADX INFO: renamed from: a */
    C6735b m32332a() {
        return this.f29527a[this.f29528b];
    }

    /* JADX INFO: renamed from: b */
    public byte[][] m32333b(int i8, int i9) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f29529c * i9, this.f29530d * i8);
        int i10 = this.f29529c * i9;
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[(i10 - i11) - 1] = this.f29527a[i11 / i9].m32337b(i8);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    void m32334c() {
        this.f29528b++;
    }
}
