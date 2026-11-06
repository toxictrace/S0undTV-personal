package p010B0;

import java.util.Arrays;

/* JADX INFO: renamed from: B0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0173v {

    /* JADX INFO: renamed from: a */
    private int f594a;

    /* JADX INFO: renamed from: b */
    private long[] f595b;

    public C0173v(int i8) {
        this.f595b = new long[i8];
    }

    /* JADX INFO: renamed from: a */
    public void m619a(long j8) {
        int i8 = this.f594a;
        long[] jArr = this.f595b;
        if (i8 == jArr.length) {
            this.f595b = Arrays.copyOf(jArr, i8 * 2);
        }
        long[] jArr2 = this.f595b;
        int i9 = this.f594a;
        this.f594a = i9 + 1;
        jArr2[i9] = j8;
    }

    /* JADX INFO: renamed from: b */
    public void m620b(long[] jArr) {
        int length = this.f594a + jArr.length;
        long[] jArr2 = this.f595b;
        if (length > jArr2.length) {
            this.f595b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f595b, this.f594a, jArr.length);
        this.f594a = length;
    }

    /* JADX INFO: renamed from: c */
    public long m621c(int i8) {
        if (i8 >= 0 && i8 < this.f594a) {
            return this.f595b[i8];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i8 + ", size is " + this.f594a);
    }

    /* JADX INFO: renamed from: d */
    public int m622d() {
        return this.f594a;
    }
}
