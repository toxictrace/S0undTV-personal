package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4754c5 extends AbstractC4906t4 implements RandomAccess, InterfaceC4781f5, InterfaceC4582I5 {

    /* JADX INFO: renamed from: q */
    private static final int[] f21307q;

    /* JADX INFO: renamed from: r */
    private static final C4754c5 f21308r;

    /* JADX INFO: renamed from: o */
    private int[] f21309o;

    /* JADX INFO: renamed from: p */
    private int f21310p;

    static {
        int[] iArr = new int[0];
        f21307q = iArr;
        f21308r = new C4754c5(iArr, 0, false);
    }

    private C4754c5(int[] iArr, int i8, boolean z8) {
        super(z8);
        this.f21309o = iArr;
        this.f21310p = i8;
    }

    /* JADX INFO: renamed from: d */
    public static C4754c5 m24439d() {
        return f21308r;
    }

    /* JADX INFO: renamed from: m */
    private static int m24440m(int i8) {
        return Math.max(((i8 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: n */
    private final void m24441n(int i8) {
        if (i8 < 0 || i8 >= this.f21310p) {
            throw new IndexOutOfBoundsException(m24442o(i8));
        }
    }

    /* JADX INFO: renamed from: o */
    private final String m24442o(int i8) {
        return C4924v4.m25026a(this.f21310p, i8, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i8, Object obj) {
        int i9;
        int iIntValue = ((Integer) obj).intValue();
        m24852b();
        if (i8 < 0 || i8 > (i9 = this.f21310p)) {
            throw new IndexOutOfBoundsException(m24442o(i8));
        }
        int i10 = i8 + 1;
        int[] iArr = this.f21309o;
        int length = iArr.length;
        if (i9 < length) {
            System.arraycopy(iArr, i8, iArr, i10, i9 - i8);
        } else {
            int[] iArr2 = new int[m24440m(length)];
            System.arraycopy(this.f21309o, 0, iArr2, 0, i8);
            System.arraycopy(this.f21309o, i8, iArr2, i10, this.f21310p - i8);
            this.f21309o = iArr2;
        }
        this.f21309o[i8] = iIntValue;
        this.f21310p++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m24852b();
        byte[] bArr = AbstractC4808i5.f21381b;
        collection.getClass();
        if (!(collection instanceof C4754c5)) {
            return super.addAll(collection);
        }
        C4754c5 c4754c5 = (C4754c5) collection;
        int i8 = c4754c5.f21310p;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f21310p;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        int[] iArr = this.f21309o;
        if (i10 > iArr.length) {
            this.f21309o = Arrays.copyOf(iArr, i10);
        }
        System.arraycopy(c4754c5.f21309o, 0, this.f21309o, this.f21310p, c4754c5.f21310p);
        this.f21310p = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final int m24443e(int i8) {
        m24441n(i8);
        return this.f21309o[i8];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4754c5)) {
            return super.equals(obj);
        }
        C4754c5 c4754c5 = (C4754c5) obj;
        if (this.f21310p != c4754c5.f21310p) {
            return false;
        }
        int[] iArr = c4754c5.f21309o;
        for (int i8 = 0; i8 < this.f21310p; i8++) {
            if (this.f21309o[i8] != iArr[i8]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m24444f(int i8) {
        m24852b();
        int i9 = this.f21310p;
        int length = this.f21309o.length;
        if (i9 == length) {
            int[] iArr = new int[m24440m(length)];
            System.arraycopy(this.f21309o, 0, iArr, 0, this.f21310p);
            this.f21309o = iArr;
        }
        int[] iArr2 = this.f21309o;
        int i10 = this.f21310p;
        this.f21310p = i10 + 1;
        iArr2[i10] = i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        m24441n(i8);
        return Integer.valueOf(this.f21309o[i8]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i8 = 1;
        for (int i9 = 0; i9 < this.f21310p; i9++) {
            i8 = (i8 * 31) + this.f21309o[i9];
        }
        return i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i8 = this.f21310p;
        for (int i9 = 0; i9 < i8; i9++) {
            if (this.f21309o[i9] == iIntValue) {
                return i9;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4799h5
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final InterfaceC4781f5 mo23754s(int i8) {
        if (i8 >= this.f21310p) {
            return new C4754c5(i8 == 0 ? f21307q : Arrays.copyOf(this.f21309o, i8), this.f21310p, true);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: l */
    final void m24446l(int i8) {
        int length = this.f21309o.length;
        if (i8 <= length) {
            return;
        }
        if (length == 0) {
            this.f21309o = new int[Math.max(i8, 10)];
            return;
        }
        while (length < i8) {
            length = m24440m(length);
        }
        this.f21309o = Arrays.copyOf(this.f21309o, length);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i8) {
        m24852b();
        m24441n(i8);
        int[] iArr = this.f21309o;
        int i9 = iArr[i8];
        int i10 = this.f21310p;
        if (i8 < i10 - 1) {
            System.arraycopy(iArr, i8 + 1, iArr, i8, (i10 - i8) - 1);
        }
        this.f21310p--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i9);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i8, int i9) {
        m24852b();
        if (i9 < i8) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f21309o;
        System.arraycopy(iArr, i9, iArr, i8, this.f21310p - i9);
        this.f21310p -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i8, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m24852b();
        m24441n(i8);
        int[] iArr = this.f21309o;
        int i9 = iArr[i8];
        iArr[i8] = iIntValue;
        return Integer.valueOf(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21310p;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m24444f(((Integer) obj).intValue());
        return true;
    }
}
