package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.K5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4600K5 extends AbstractC4906t4 implements RandomAccess {

    /* JADX INFO: renamed from: q */
    private static final Object[] f21006q;

    /* JADX INFO: renamed from: r */
    private static final C4600K5 f21007r;

    /* JADX INFO: renamed from: o */
    private Object[] f21008o;

    /* JADX INFO: renamed from: p */
    private int f21009p;

    static {
        Object[] objArr = new Object[0];
        f21006q = objArr;
        f21007r = new C4600K5(objArr, 0, false);
    }

    private C4600K5(Object[] objArr, int i8, boolean z8) {
        super(z8);
        this.f21008o = objArr;
        this.f21009p = i8;
    }

    /* JADX INFO: renamed from: d */
    public static C4600K5 m23749d() {
        return f21007r;
    }

    /* JADX INFO: renamed from: f */
    private static int m23750f(int i8) {
        return Math.max(((i8 * 3) / 2) + 1, 10);
    }

    /* JADX INFO: renamed from: l */
    private final void m23751l(int i8) {
        if (i8 < 0 || i8 >= this.f21009p) {
            throw new IndexOutOfBoundsException(m23752m(i8));
        }
    }

    /* JADX INFO: renamed from: m */
    private final String m23752m(int i8) {
        return C4924v4.m25026a(this.f21009p, i8, (byte) 13, "Index:", ", Size:");
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        int i9;
        m24852b();
        if (i8 < 0 || i8 > (i9 = this.f21009p)) {
            throw new IndexOutOfBoundsException(m23752m(i8));
        }
        int i10 = i8 + 1;
        Object[] objArr = this.f21008o;
        int length = objArr.length;
        if (i9 < length) {
            System.arraycopy(objArr, i8, objArr, i10, i9 - i8);
        } else {
            Object[] objArr2 = new Object[m23750f(length)];
            System.arraycopy(this.f21008o, 0, objArr2, 0, i8);
            System.arraycopy(this.f21008o, i8, objArr2, i10, this.f21009p - i8);
            this.f21008o = objArr2;
        }
        this.f21008o[i8] = obj;
        this.f21009p++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    final void m23753e(int i8) {
        int length = this.f21008o.length;
        if (i8 <= length) {
            return;
        }
        if (length == 0) {
            this.f21008o = new Object[Math.max(i8, 10)];
            return;
        }
        while (length < i8) {
            length = m23750f(length);
        }
        this.f21008o = Arrays.copyOf(this.f21008o, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        m23751l(i8);
        return this.f21008o[i8];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4906t4, java.util.AbstractList, java.util.List
    public final Object remove(int i8) {
        m24852b();
        m23751l(i8);
        Object[] objArr = this.f21008o;
        Object obj = objArr[i8];
        int i9 = this.f21009p;
        if (i8 < i9 - 1) {
            System.arraycopy(objArr, i8 + 1, objArr, i8, (i9 - i8) - 1);
        }
        this.f21009p--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4799h5
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC4799h5 mo23754s(int i8) {
        if (i8 >= this.f21009p) {
            return new C4600K5(i8 == 0 ? f21006q : Arrays.copyOf(this.f21008o, i8), this.f21009p, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        m24852b();
        m23751l(i8);
        Object[] objArr = this.f21008o;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21009p;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m24852b();
        int i8 = this.f21009p;
        int length = this.f21008o.length;
        if (i8 == length) {
            this.f21008o = Arrays.copyOf(this.f21008o, m23750f(length));
        }
        Object[] objArr = this.f21008o;
        int i9 = this.f21009p;
        this.f21009p = i9 + 1;
        objArr[i9] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
