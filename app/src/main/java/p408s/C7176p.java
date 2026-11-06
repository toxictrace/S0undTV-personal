package p408s;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p417t.AbstractC7295a;
import p417t.AbstractC7298d;

/* JADX INFO: renamed from: s.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7176p {

    /* JADX INFO: renamed from: n */
    private int[] f31236n;

    /* JADX INFO: renamed from: o */
    private Object[] f31237o;

    /* JADX INFO: renamed from: p */
    private int f31238p;

    public C7176p() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: c */
    private final int m33872c(Object obj, int i8) {
        int i9 = this.f31238p;
        if (i9 == 0) {
            return -1;
        }
        int iM34299a = AbstractC7295a.m34299a(this.f31236n, i9, i8);
        if (iM34299a < 0 || AbstractC6232n.m30999a(obj, this.f31237o[iM34299a << 1])) {
            return iM34299a;
        }
        int i10 = iM34299a + 1;
        while (i10 < i9 && this.f31236n[i10] == i8) {
            if (AbstractC6232n.m30999a(obj, this.f31237o[i10 << 1])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iM34299a - 1; i11 >= 0 && this.f31236n[i11] == i8; i11--) {
            if (AbstractC6232n.m30999a(obj, this.f31237o[i11 << 1])) {
                return i11;
            }
        }
        return ~i10;
    }

    /* JADX INFO: renamed from: e */
    private final int m33873e() {
        int i8 = this.f31238p;
        if (i8 == 0) {
            return -1;
        }
        int iM34299a = AbstractC7295a.m34299a(this.f31236n, i8, 0);
        if (iM34299a < 0 || this.f31237o[iM34299a << 1] == null) {
            return iM34299a;
        }
        int i9 = iM34299a + 1;
        while (i9 < i8 && this.f31236n[i9] == 0) {
            if (this.f31237o[i9 << 1] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iM34299a - 1; i10 >= 0 && this.f31236n[i10] == 0; i10--) {
            if (this.f31237o[i10 << 1] == null) {
                return i10;
            }
        }
        return ~i9;
    }

    /* JADX INFO: renamed from: a */
    public final int m33874a(Object obj) {
        int i8 = this.f31238p * 2;
        Object[] objArr = this.f31237o;
        if (obj == null) {
            for (int i9 = 1; i9 < i8; i9 += 2) {
                if (objArr[i9] == null) {
                    return i9 >> 1;
                }
            }
            return -1;
        }
        for (int i10 = 1; i10 < i8; i10 += 2) {
            if (AbstractC6232n.m30999a(obj, objArr[i10])) {
                return i10 >> 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public void m33875b(int i8) {
        int i9 = this.f31238p;
        int[] iArr = this.f31236n;
        if (iArr.length < i8) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i8);
            AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
            this.f31236n = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f31237o, i8 * 2);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f31237o = objArrCopyOf;
        }
        if (this.f31238p != i9) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.f31238p > 0) {
            this.f31236n = AbstractC7295a.f31525a;
            this.f31237o = AbstractC7295a.f31527c;
            this.f31238p = 0;
        }
        if (this.f31238p > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m33876d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m33874a(obj) >= 0;
    }

    /* JADX INFO: renamed from: d */
    public int m33876d(Object obj) {
        return obj == null ? m33873e() : m33872c(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C7176p) {
                if (size() != ((C7176p) obj).size()) {
                    return false;
                }
                C7176p c7176p = (C7176p) obj;
                int i8 = this.f31238p;
                for (int i9 = 0; i9 < i8; i9++) {
                    Object objM33877f = m33877f(i9);
                    Object objM33878j = m33878j(i9);
                    Object obj2 = c7176p.get(objM33877f);
                    if (objM33878j == null) {
                        if (obj2 != null || !c7176p.containsKey(objM33877f)) {
                            return false;
                        }
                    } else if (!AbstractC6232n.m30999a(objM33878j, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || size() != ((Map) obj).size()) {
                return false;
            }
            int i10 = this.f31238p;
            for (int i11 = 0; i11 < i10; i11++) {
                Object objM33877f2 = m33877f(i11);
                Object objM33878j2 = m33878j(i11);
                Object obj3 = ((Map) obj).get(objM33877f2);
                if (objM33878j2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objM33877f2)) {
                        return false;
                    }
                } else if (!AbstractC6232n.m30999a(objM33878j2, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public Object m33877f(int i8) {
        boolean z8 = false;
        if (i8 >= 0 && i8 < this.f31238p) {
            z8 = true;
        }
        if (!z8) {
            AbstractC7298d.m34310a("Expected index to be within 0..size()-1, but was " + i8);
        }
        return this.f31237o[i8 << 1];
    }

    /* JADX INFO: renamed from: g */
    public void mo32273g(C7176p c7176p) {
        AbstractC6232n.m31003e(c7176p, "map");
        int i8 = c7176p.f31238p;
        m33875b(this.f31238p + i8);
        if (this.f31238p != 0) {
            for (int i9 = 0; i9 < i8; i9++) {
                put(c7176p.m33877f(i9), c7176p.m33878j(i9));
            }
        } else if (i8 > 0) {
            AbstractC2364j.m10984g(c7176p.f31236n, this.f31236n, 0, 0, i8);
            AbstractC2364j.m10986i(c7176p.f31237o, this.f31237o, 0, 0, i8 << 1);
            this.f31238p = i8;
        }
    }

    public Object get(Object obj) {
        int iM33876d = m33876d(obj);
        if (iM33876d >= 0) {
            return this.f31237o[(iM33876d << 1) + 1];
        }
        return null;
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iM33876d = m33876d(obj);
        return iM33876d >= 0 ? this.f31237o[(iM33876d << 1) + 1] : obj2;
    }

    /* JADX INFO: renamed from: h */
    public Object mo32274h(int i8) {
        if (!(i8 >= 0 && i8 < this.f31238p)) {
            AbstractC7298d.m34310a("Expected index to be within 0..size()-1, but was " + i8);
        }
        Object[] objArr = this.f31237o;
        int i9 = i8 << 1;
        Object obj = objArr[i9 + 1];
        int i10 = this.f31238p;
        if (i10 <= 1) {
            clear();
            return obj;
        }
        int i11 = i10 - 1;
        int[] iArr = this.f31236n;
        if (iArr.length <= 8 || i10 >= iArr.length / 3) {
            if (i8 < i11) {
                int i12 = i8 + 1;
                AbstractC2364j.m10984g(iArr, iArr, i8, i12, i10);
                Object[] objArr2 = this.f31237o;
                AbstractC2364j.m10986i(objArr2, objArr2, i9, i12 << 1, i10 << 1);
            }
            Object[] objArr3 = this.f31237o;
            int i13 = i11 << 1;
            objArr3[i13] = null;
            objArr3[i13 + 1] = null;
        } else {
            int i14 = i10 > 8 ? i10 + (i10 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i14);
            AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
            this.f31236n = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f31237o, i14 << 1);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f31237o = objArrCopyOf;
            if (i10 != this.f31238p) {
                throw new ConcurrentModificationException();
            }
            if (i8 > 0) {
                AbstractC2364j.m10984g(iArr, this.f31236n, 0, 0, i8);
                AbstractC2364j.m10986i(objArr, this.f31237o, 0, 0, i9);
            }
            if (i8 < i11) {
                int i15 = i8 + 1;
                AbstractC2364j.m10984g(iArr, this.f31236n, i8, i15, i10);
                AbstractC2364j.m10986i(objArr, this.f31237o, i9, i15 << 1, i10 << 1);
            }
        }
        if (i10 != this.f31238p) {
            throw new ConcurrentModificationException();
        }
        this.f31238p = i11;
        return obj;
    }

    public int hashCode() {
        int[] iArr = this.f31236n;
        Object[] objArr = this.f31237o;
        int i8 = this.f31238p;
        int i9 = 1;
        int i10 = 0;
        int iHashCode = 0;
        while (i10 < i8) {
            Object obj = objArr[i9];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i10];
            i10++;
            i9 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public Object mo32275i(int i8, Object obj) {
        boolean z8 = false;
        if (i8 >= 0 && i8 < this.f31238p) {
            z8 = true;
        }
        if (!z8) {
            AbstractC7298d.m34310a("Expected index to be within 0..size()-1, but was " + i8);
        }
        int i9 = (i8 << 1) + 1;
        Object[] objArr = this.f31237o;
        Object obj2 = objArr[i9];
        objArr[i9] = obj;
        return obj2;
    }

    public boolean isEmpty() {
        return this.f31238p <= 0;
    }

    /* JADX INFO: renamed from: j */
    public Object m33878j(int i8) {
        boolean z8 = false;
        if (i8 >= 0 && i8 < this.f31238p) {
            z8 = true;
        }
        if (!z8) {
            AbstractC7298d.m34310a("Expected index to be within 0..size()-1, but was " + i8);
        }
        return this.f31237o[(i8 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i8 = this.f31238p;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iM33872c = obj != null ? m33872c(obj, iHashCode) : m33873e();
        if (iM33872c >= 0) {
            int i9 = (iM33872c << 1) + 1;
            Object[] objArr = this.f31237o;
            Object obj3 = objArr[i9];
            objArr[i9] = obj2;
            return obj3;
        }
        int i10 = ~iM33872c;
        int[] iArr = this.f31236n;
        if (i8 >= iArr.length) {
            int i11 = 8;
            if (i8 >= 8) {
                i11 = (i8 >> 1) + i8;
            } else if (i8 < 4) {
                i11 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
            this.f31236n = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f31237o, i11 << 1);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f31237o = objArrCopyOf;
            if (i8 != this.f31238p) {
                throw new ConcurrentModificationException();
            }
        }
        if (i10 < i8) {
            int[] iArr2 = this.f31236n;
            int i12 = i10 + 1;
            AbstractC2364j.m10984g(iArr2, iArr2, i12, i10, i8);
            Object[] objArr2 = this.f31237o;
            AbstractC2364j.m10986i(objArr2, objArr2, i12 << 1, i10 << 1, this.f31238p << 1);
        }
        int i13 = this.f31238p;
        if (i8 == i13) {
            int[] iArr3 = this.f31236n;
            if (i10 < iArr3.length) {
                iArr3[i10] = iHashCode;
                Object[] objArr3 = this.f31237o;
                int i14 = i10 << 1;
                objArr3[i14] = obj;
                objArr3[i14 + 1] = obj2;
                this.f31238p = i13 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iM33876d = m33876d(obj);
        if (iM33876d >= 0) {
            return mo32274h(iM33876d);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iM33876d = m33876d(obj);
        if (iM33876d >= 0) {
            return mo32275i(iM33876d, obj2);
        }
        return null;
    }

    public int size() {
        return this.f31238p;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f31238p * 28);
        sb.append('{');
        int i8 = this.f31238p;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            Object objM33877f = m33877f(i9);
            if (objM33877f != sb) {
                sb.append(objM33877f);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objM33878j = m33878j(i9);
            if (objM33878j != sb) {
                sb.append(objM33878j);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    public C7176p(int i8) {
        this.f31236n = i8 == 0 ? AbstractC7295a.f31525a : new int[i8];
        this.f31237o = i8 == 0 ? AbstractC7295a.f31527c : new Object[i8 << 1];
    }

    public boolean remove(Object obj, Object obj2) {
        int iM33876d = m33876d(obj);
        if (iM33876d < 0 || !AbstractC6232n.m30999a(obj2, m33878j(iM33876d))) {
            return false;
        }
        mo32274h(iM33876d);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iM33876d = m33876d(obj);
        if (iM33876d < 0 || !AbstractC6232n.m30999a(obj2, m33878j(iM33876d))) {
            return false;
        }
        mo32275i(iM33876d, obj3);
        return true;
    }

    public /* synthetic */ C7176p(int i8, int i9, AbstractC6226h abstractC6226h) {
        this((i9 & 1) != 0 ? 0 : i8);
    }

    public C7176p(C7176p c7176p) {
        this(0, 1, null);
        if (c7176p != null) {
            mo32273g(c7176p);
        }
    }
}
