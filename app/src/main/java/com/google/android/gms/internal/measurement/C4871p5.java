package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4871p5 extends AbstractC4906t4 implements RandomAccess, InterfaceC4790g5, InterfaceC4582I5 {

    /* JADX INFO: renamed from: q */
    private static final long[] f21524q;

    /* JADX INFO: renamed from: r */
    private static final C4871p5 f21525r;

    /* JADX INFO: renamed from: o */
    private long[] f21526o;

    /* JADX INFO: renamed from: p */
    private int f21527p;

    static {
        long[] jArr = new long[0];
        f21524q = jArr;
        f21525r = new C4871p5(jArr, 0, false);
    }

    private C4871p5(long[] jArr, int i8, boolean z8) {
        super(z8);
        this.f21526o = jArr;
        this.f21527p = i8;
    }

    /* JADX INFO: renamed from: d */
    public static C4871p5 m24707d() {
        return f21525r;
    }

    /* JADX INFO: renamed from: l */
    private static int m24708l(int i8) {
        return Math.max(((i8 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: m */
    private final void m24709m(int i8) {
        if (i8 < 0 || i8 >= this.f21527p) {
            throw new IndexOutOfBoundsException(m24710n(i8));
        }
    }

    /* JADX INFO: renamed from: n */
    private final String m24710n(int i8) {
        return C4924v4.m25026a(this.f21527p, i8, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i8, Object obj) {
        int i9;
        long jLongValue = ((Long) obj).longValue();
        m24852b();
        if (i8 < 0 || i8 > (i9 = this.f21527p)) {
            throw new IndexOutOfBoundsException(m24710n(i8));
        }
        int i10 = i8 + 1;
        long[] jArr = this.f21526o;
        int length = jArr.length;
        if (i9 < length) {
            System.arraycopy(jArr, i8, jArr, i10, i9 - i8);
        } else {
            long[] jArr2 = new long[m24708l(length)];
            System.arraycopy(this.f21526o, 0, jArr2, 0, i8);
            System.arraycopy(this.f21526o, i8, jArr2, i10, this.f21527p - i8);
            this.f21526o = jArr2;
        }
        this.f21526o[i8] = jLongValue;
        this.f21527p++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m24852b();
        byte[] bArr = AbstractC4808i5.f21381b;
        collection.getClass();
        if (!(collection instanceof C4871p5)) {
            return super.addAll(collection);
        }
        C4871p5 c4871p5 = (C4871p5) collection;
        int i8 = c4871p5.f21527p;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f21527p;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        long[] jArr = this.f21526o;
        if (i10 > jArr.length) {
            this.f21526o = Arrays.copyOf(jArr, i10);
        }
        System.arraycopy(c4871p5.f21526o, 0, this.f21526o, this.f21527p, c4871p5.f21527p);
        this.f21527p = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m24711e(long j8) {
        m24852b();
        int i8 = this.f21527p;
        int length = this.f21526o.length;
        if (i8 == length) {
            long[] jArr = new long[m24708l(length)];
            System.arraycopy(this.f21526o, 0, jArr, 0, this.f21527p);
            this.f21526o = jArr;
        }
        long[] jArr2 = this.f21526o;
        int i9 = this.f21527p;
        this.f21527p = i9 + 1;
        jArr2[i9] = j8;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4871p5)) {
            return super.equals(obj);
        }
        C4871p5 c4871p5 = (C4871p5) obj;
        if (this.f21527p != c4871p5.f21527p) {
            return false;
        }
        long[] jArr = c4871p5.f21526o;
        for (int i8 = 0; i8 < this.f21527p; i8++) {
            if (this.f21526o[i8] != jArr[i8]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    final void m24712f(int i8) {
        int length = this.f21526o.length;
        if (i8 <= length) {
            return;
        }
        if (length == 0) {
            this.f21526o = new long[Math.max(i8, 10)];
            return;
        }
        while (length < i8) {
            length = m24708l(length);
        }
        this.f21526o = Arrays.copyOf(this.f21526o, length);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4799h5
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final InterfaceC4790g5 mo23754s(int i8) {
        if (i8 >= this.f21527p) {
            return new C4871p5(i8 == 0 ? f21524q : Arrays.copyOf(this.f21526o, i8), this.f21527p, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        m24709m(i8);
        return Long.valueOf(this.f21526o[i8]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i8 = 1;
        for (int i9 = 0; i9 < this.f21527p; i9++) {
            long j8 = this.f21526o[i9];
            byte[] bArr = AbstractC4808i5.f21381b;
            i8 = (i8 * 31) + ((int) (j8 ^ (j8 >>> 32)));
        }
        return i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i8 = this.f21527p;
        for (int i9 = 0; i9 < i8; i9++) {
            if (this.f21526o[i9] == jLongValue) {
                return i9;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4790g5
    /* JADX INFO: renamed from: p */
    public final long mo24608p(int i8) {
        m24709m(i8);
        return this.f21526o[i8];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i8) {
        m24852b();
        m24709m(i8);
        long[] jArr = this.f21526o;
        long j8 = jArr[i8];
        int i9 = this.f21527p;
        if (i8 < i9 - 1) {
            System.arraycopy(jArr, i8 + 1, jArr, i8, (i9 - i8) - 1);
        }
        this.f21527p--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j8);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i8, int i9) {
        m24852b();
        if (i9 < i8) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f21526o;
        System.arraycopy(jArr, i9, jArr, i8, this.f21527p - i9);
        this.f21527p -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i8, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m24852b();
        m24709m(i8);
        long[] jArr = this.f21526o;
        long j8 = jArr[i8];
        jArr[i8] = jLongValue;
        return Long.valueOf(j8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21527p;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m24711e(((Long) obj).longValue());
        return true;
    }
}
