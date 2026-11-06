package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3509V extends AbstractC3518c implements RandomAccess {

    /* JADX INFO: renamed from: q */
    private static final C3509V f15165q = new C3509V(new Object[0], 0, false);

    /* JADX INFO: renamed from: o */
    private Object[] f15166o;

    /* JADX INFO: renamed from: p */
    private int f15167p;

    private C3509V(Object[] objArr, int i8, boolean z8) {
        super(z8);
        this.f15166o = objArr;
        this.f15167p = i8;
    }

    /* JADX INFO: renamed from: d */
    private static Object[] m16144d(int i8) {
        return new Object[i8];
    }

    /* JADX INFO: renamed from: e */
    public static C3509V m16145e() {
        return f15165q;
    }

    /* JADX INFO: renamed from: f */
    private void m16146f(int i8) {
        if (i8 < 0 || i8 >= this.f15167p) {
            throw new IndexOutOfBoundsException(m16147l(i8));
        }
    }

    /* JADX INFO: renamed from: l */
    private String m16147l(int i8) {
        return "Index:" + i8 + ", Size:" + this.f15167p;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        m16281b();
        int i8 = this.f15167p;
        Object[] objArr = this.f15166o;
        if (i8 == objArr.length) {
            this.f15166o = Arrays.copyOf(objArr, ((i8 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f15166o;
        int i9 = this.f15167p;
        this.f15167p = i9 + 1;
        objArr2[i9] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i8) {
        m16146f(i8);
        return this.f15166o[i8];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3546u.b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C3509V mo16148k(int i8) {
        if (i8 >= this.f15167p) {
            return new C3509V(Arrays.copyOf(this.f15166o, i8), this.f15167p, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3518c, java.util.AbstractList, java.util.List
    public Object remove(int i8) {
        m16281b();
        m16146f(i8);
        Object[] objArr = this.f15166o;
        Object obj = objArr[i8];
        int i9 = this.f15167p;
        if (i8 < i9 - 1) {
            System.arraycopy(objArr, i8 + 1, objArr, i8, (i9 - i8) - 1);
        }
        this.f15167p--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i8, Object obj) {
        m16281b();
        m16146f(i8);
        Object[] objArr = this.f15166o;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f15167p;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i8, Object obj) {
        int i9;
        m16281b();
        if (i8 >= 0 && i8 <= (i9 = this.f15167p)) {
            Object[] objArr = this.f15166o;
            if (i9 < objArr.length) {
                System.arraycopy(objArr, i8, objArr, i8 + 1, i9 - i8);
            } else {
                Object[] objArrM16144d = m16144d(((i9 * 3) / 2) + 1);
                System.arraycopy(this.f15166o, 0, objArrM16144d, 0, i8);
                System.arraycopy(this.f15166o, i8, objArrM16144d, i8 + 1, this.f15167p - i8);
                this.f15166o = objArrM16144d;
            }
            this.f15166o[i8] = obj;
            this.f15167p++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m16147l(i8));
    }
}
