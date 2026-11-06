package p010B0;

import java.util.NoSuchElementException;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: B0.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0174w {

    /* JADX INFO: renamed from: a */
    private int f596a;

    /* JADX INFO: renamed from: b */
    private int f597b;

    /* JADX INFO: renamed from: c */
    private int f598c;

    /* JADX INFO: renamed from: d */
    private long[] f599d;

    /* JADX INFO: renamed from: e */
    private int f600e;

    public C0174w() {
        this(16);
    }

    /* JADX INFO: renamed from: c */
    private void m623c() {
        long[] jArr = this.f599d;
        int length = jArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i8 = this.f596a;
        int i9 = length2 - i8;
        System.arraycopy(jArr, i8, jArr2, 0, i9);
        System.arraycopy(this.f599d, 0, jArr2, i9, i8);
        this.f596a = 0;
        this.f597b = this.f598c - 1;
        this.f599d = jArr2;
        this.f600e = jArr2.length - 1;
    }

    /* JADX INFO: renamed from: a */
    public void m624a(long j8) {
        if (this.f598c == this.f599d.length) {
            m623c();
        }
        int i8 = (this.f597b + 1) & this.f600e;
        this.f597b = i8;
        this.f599d[i8] = j8;
        this.f598c++;
    }

    /* JADX INFO: renamed from: b */
    public void m625b() {
        this.f596a = 0;
        this.f597b = -1;
        this.f598c = 0;
    }

    /* JADX INFO: renamed from: d */
    public long m626d() {
        if (this.f598c != 0) {
            return this.f599d[this.f596a];
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: e */
    public boolean m627e() {
        return this.f598c == 0;
    }

    /* JADX INFO: renamed from: f */
    public long m628f() {
        int i8 = this.f598c;
        if (i8 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f599d;
        int i9 = this.f596a;
        long j8 = jArr[i9];
        this.f596a = this.f600e & (i9 + 1);
        this.f598c = i8 - 1;
        return j8;
    }

    public C0174w(int i8) {
        AbstractC1315o.m5650d(i8 >= 0 && i8 <= 1073741824);
        i8 = i8 == 0 ? 1 : i8;
        i8 = Integer.bitCount(i8) != 1 ? Integer.highestOneBit(i8 - 1) << 1 : i8;
        this.f596a = 0;
        this.f597b = -1;
        this.f598c = 0;
        long[] jArr = new long[i8];
        this.f599d = jArr;
        this.f600e = jArr.length - 1;
    }
}
