package p408s;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p417t.AbstractC7295a;

/* JADX INFO: renamed from: s.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7162b implements Collection, Set {

    /* JADX INFO: renamed from: n */
    private int[] f31198n;

    /* JADX INFO: renamed from: o */
    private Object[] f31199o;

    /* JADX INFO: renamed from: p */
    private int f31200p;

    /* JADX INFO: renamed from: s.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a extends AbstractC7168h {
        public a() {
            super(C7162b.this.m33801l());
        }

        @Override // p408s.AbstractC7168h
        /* JADX INFO: renamed from: c */
        protected Object mo33794c(int i8) {
            return C7162b.this.m33806u(i8);
        }

        @Override // p408s.AbstractC7168h
        /* JADX INFO: renamed from: d */
        protected void mo33795d(int i8) {
            C7162b.this.m33802m(i8);
        }
    }

    public C7162b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i8;
        int iM33810c;
        int iM33801l = m33801l();
        if (obj == null) {
            iM33810c = AbstractC7164d.m33811d(this);
            i8 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i8 = iHashCode;
            iM33810c = AbstractC7164d.m33810c(this, obj, iHashCode);
        }
        if (iM33810c >= 0) {
            return false;
        }
        int i9 = ~iM33810c;
        if (iM33801l >= m33799e().length) {
            int i10 = 8;
            if (iM33801l >= 8) {
                i10 = (iM33801l >> 1) + iM33801l;
            } else if (iM33801l < 4) {
                i10 = 4;
            }
            int[] iArrM33799e = m33799e();
            Object[] objArrM33798d = m33798d();
            AbstractC7164d.m33808a(this, i10);
            if (iM33801l != m33801l()) {
                throw new ConcurrentModificationException();
            }
            if (!(m33799e().length == 0)) {
                AbstractC2364j.m10988k(iArrM33799e, m33799e(), 0, 0, iArrM33799e.length, 6, null);
                AbstractC2364j.m10989l(objArrM33798d, m33798d(), 0, 0, objArrM33798d.length, 6, null);
            }
        }
        if (i9 < iM33801l) {
            int i11 = i9 + 1;
            AbstractC2364j.m10984g(m33799e(), m33799e(), i11, i9, iM33801l);
            AbstractC2364j.m10986i(m33798d(), m33798d(), i11, i9, iM33801l);
        }
        if (iM33801l != m33801l() || i9 >= m33799e().length) {
            throw new ConcurrentModificationException();
        }
        m33799e()[i9] = i8;
        m33798d()[i9] = obj;
        m33805r(m33801l() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        m33797b(m33801l() + collection.size());
        Iterator it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public final void m33797b(int i8) {
        int iM33801l = m33801l();
        if (m33799e().length < i8) {
            int[] iArrM33799e = m33799e();
            Object[] objArrM33798d = m33798d();
            AbstractC7164d.m33808a(this, i8);
            if (m33801l() > 0) {
                AbstractC2364j.m10988k(iArrM33799e, m33799e(), 0, 0, m33801l(), 6, null);
                AbstractC2364j.m10989l(objArrM33798d, m33798d(), 0, 0, m33801l(), 6, null);
            }
        }
        if (m33801l() != iM33801l) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (m33801l() != 0) {
            m33804o(AbstractC7295a.f31525a);
            m33803n(AbstractC7295a.f31527c);
            m33805r(0);
        }
        if (m33801l() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final Object[] m33798d() {
        return this.f31199o;
    }

    /* JADX INFO: renamed from: e */
    public final int[] m33799e() {
        return this.f31198n;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iM33801l = m33801l();
            for (int i8 = 0; i8 < iM33801l; i8++) {
                if (!((Set) obj).contains(m33806u(i8))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public int m33800f() {
        return this.f31200p;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrM33799e = m33799e();
        int iM33801l = m33801l();
        int i8 = 0;
        for (int i9 = 0; i9 < iM33801l; i9++) {
            i8 += iArrM33799e[i9];
        }
        return i8;
    }

    public final int indexOf(Object obj) {
        return obj == null ? AbstractC7164d.m33811d(this) : AbstractC7164d.m33810c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return m33801l() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: l */
    public final int m33801l() {
        return this.f31200p;
    }

    /* JADX INFO: renamed from: m */
    public final Object m33802m(int i8) {
        int i9;
        Object[] objArr;
        int iM33801l = m33801l();
        Object obj = m33798d()[i8];
        if (iM33801l <= 1) {
            clear();
            return obj;
        }
        int i10 = iM33801l - 1;
        if (m33799e().length <= 8 || m33801l() >= m33799e().length / 3) {
            if (i8 < i10) {
                int i11 = i8 + 1;
                AbstractC2364j.m10984g(m33799e(), m33799e(), i8, i11, iM33801l);
                AbstractC2364j.m10986i(m33798d(), m33798d(), i8, i11, iM33801l);
            }
            m33798d()[i10] = null;
        } else {
            int iM33801l2 = m33801l() > 8 ? m33801l() + (m33801l() >> 1) : 8;
            int[] iArrM33799e = m33799e();
            Object[] objArrM33798d = m33798d();
            AbstractC7164d.m33808a(this, iM33801l2);
            if (i8 > 0) {
                AbstractC2364j.m10988k(iArrM33799e, m33799e(), 0, 0, i8, 6, null);
                objArr = objArrM33798d;
                AbstractC2364j.m10989l(objArr, m33798d(), 0, 0, i8, 6, null);
                i9 = i8;
            } else {
                i9 = i8;
                objArr = objArrM33798d;
            }
            if (i9 < i10) {
                int i12 = i9 + 1;
                AbstractC2364j.m10984g(iArrM33799e, m33799e(), i9, i12, iM33801l);
                AbstractC2364j.m10986i(objArr, m33798d(), i9, i12, iM33801l);
            }
        }
        if (iM33801l != m33801l()) {
            throw new ConcurrentModificationException();
        }
        m33805r(i10);
        return obj;
    }

    /* JADX INFO: renamed from: n */
    public final void m33803n(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<set-?>");
        this.f31199o = objArr;
    }

    /* JADX INFO: renamed from: o */
    public final void m33804o(int[] iArr) {
        AbstractC6232n.m31003e(iArr, "<set-?>");
        this.f31198n = iArr;
    }

    /* JADX INFO: renamed from: r */
    public final void m33805r(int i8) {
        this.f31200p = i8;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        m33802m(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        AbstractC6232n.m31003e(collection, "elements");
        boolean z8 = false;
        for (int iM33801l = m33801l() - 1; -1 < iM33801l; iM33801l--) {
            if (!AbstractC2370p.m11059G(collection, m33798d()[iM33801l])) {
                m33802m(iM33801l);
                z8 = true;
            }
        }
        return z8;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return m33800f();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC2364j.m10991n(this.f31199o, 0, this.f31200p);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(m33801l() * 14);
        sb.append('{');
        int iM33801l = m33801l();
        for (int i8 = 0; i8 < iM33801l; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            Object objM33806u = m33806u(i8);
            if (objM33806u != this) {
                sb.append(objM33806u);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: u */
    public final Object m33806u(int i8) {
        return m33798d()[i8];
    }

    public C7162b(int i8) {
        this.f31198n = AbstractC7295a.f31525a;
        this.f31199o = AbstractC7295a.f31527c;
        if (i8 > 0) {
            AbstractC7164d.m33808a(this, i8);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "array");
        Object[] objArrM33807a = AbstractC7163c.m33807a(objArr, this.f31200p);
        AbstractC2364j.m10986i(this.f31199o, objArrM33807a, 0, 0, this.f31200p);
        AbstractC6232n.m31000b(objArrM33807a);
        return objArrM33807a;
    }

    public /* synthetic */ C7162b(int i8, int i9, AbstractC6226h abstractC6226h) {
        this((i9 & 1) != 0 ? 0 : i8);
    }
}
