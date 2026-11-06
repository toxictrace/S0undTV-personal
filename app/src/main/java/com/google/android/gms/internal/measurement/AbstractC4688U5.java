package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.U5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4688U5 extends AbstractMap {

    /* JADX INFO: renamed from: n */
    private Object[] f21184n;

    /* JADX INFO: renamed from: o */
    private int f21185o;

    /* JADX INFO: renamed from: p */
    private Map f21186p;

    /* JADX INFO: renamed from: q */
    private boolean f21187q;

    /* JADX INFO: renamed from: r */
    private volatile C4680T5 f21188r;

    /* JADX INFO: renamed from: s */
    private Map f21189s;

    /* synthetic */ AbstractC4688U5(byte[] bArr) {
        Map map = Collections.EMPTY_MAP;
        this.f21186p = map;
        this.f21189s = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final Object m24036g(int i8) {
        m24037h();
        Object value = ((C4662R5) this.f21184n[i8]).getValue();
        Object[] objArr = this.f21184n;
        System.arraycopy(objArr, i8 + 1, objArr, i8, (this.f21185o - i8) - 1);
        this.f21185o--;
        if (!this.f21186p.isEmpty()) {
            Iterator it = m24030o().entrySet().iterator();
            Object[] objArr2 = this.f21184n;
            int i9 = this.f21185o;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i9] = new C4662R5(this, (Comparable) entry.getKey(), entry.getValue());
            this.f21185o++;
            it.remove();
        }
        return value;
    }

    /* JADX INFO: renamed from: m */
    private final int m24028m(Comparable comparable) {
        int i8 = this.f21185o;
        int i9 = i8 - 1;
        int i10 = 0;
        if (i9 >= 0) {
            int iCompareTo = comparable.compareTo(((C4662R5) this.f21184n[i9]).m23980b());
            if (iCompareTo > 0) {
                return -(i8 + 1);
            }
            if (iCompareTo == 0) {
                return i9;
            }
        }
        while (i10 <= i9) {
            int i11 = (i10 + i9) / 2;
            int iCompareTo2 = comparable.compareTo(((C4662R5) this.f21184n[i11]).m23980b());
            if (iCompareTo2 < 0) {
                i9 = i11 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i11;
                }
                i10 = i11 + 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void m24037h() {
        if (this.f21187q) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: o */
    private final SortedMap m24030o() {
        m24037h();
        if (this.f21186p.isEmpty() && !(this.f21186p instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f21186p = treeMap;
            this.f21189s = treeMap.descendingMap();
        }
        return (SortedMap) this.f21186p;
    }

    /* JADX INFO: renamed from: a */
    public void mo23951a() {
        if (this.f21187q) {
            return;
        }
        this.f21186p = this.f21186p.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f21186p);
        this.f21189s = this.f21189s.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f21189s);
        this.f21187q = true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m24031b() {
        return this.f21187q;
    }

    /* JADX INFO: renamed from: c */
    public final int m24032c() {
        return this.f21185o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m24037h();
        if (this.f21185o != 0) {
            this.f21184n = null;
            this.f21185o = 0;
        }
        if (this.f21186p.isEmpty()) {
            return;
        }
        this.f21186p.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m24028m(comparable) >= 0 || this.f21186p.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final Map.Entry m24033d(int i8) {
        if (i8 < this.f21185o) {
            return (C4662R5) this.f21184n[i8];
        }
        throw new ArrayIndexOutOfBoundsException(i8);
    }

    /* JADX INFO: renamed from: e */
    public final Iterable m24034e() {
        return this.f21186p.isEmpty() ? Collections.EMPTY_SET : this.f21186p.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f21188r == null) {
            this.f21188r = new C4680T5(this, null);
        }
        return this.f21188r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC4688U5)) {
            return super.equals(obj);
        }
        AbstractC4688U5 abstractC4688U5 = (AbstractC4688U5) obj;
        int size = size();
        if (size != abstractC4688U5.size()) {
            return false;
        }
        int i8 = this.f21185o;
        if (i8 != abstractC4688U5.f21185o) {
            return entrySet().equals(abstractC4688U5.entrySet());
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (!m24033d(i9).equals(abstractC4688U5.m24033d(i9))) {
                return false;
            }
        }
        if (i8 != size) {
            return this.f21186p.equals(abstractC4688U5.f21186p);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m24037h();
        int iM24028m = m24028m(comparable);
        if (iM24028m >= 0) {
            return ((C4662R5) this.f21184n[iM24028m]).setValue(obj);
        }
        m24037h();
        if (this.f21184n == null) {
            this.f21184n = new Object[16];
        }
        int i8 = -(iM24028m + 1);
        if (i8 >= 16) {
            return m24030o().put(comparable, obj);
        }
        if (this.f21185o == 16) {
            C4662R5 c4662r5 = (C4662R5) this.f21184n[15];
            this.f21185o = 15;
            m24030o().put(c4662r5.m23980b(), c4662r5.getValue());
        }
        Object[] objArr = this.f21184n;
        int length = objArr.length;
        System.arraycopy(objArr, i8, objArr, i8 + 1, 15 - i8);
        this.f21184n[i8] = new C4662R5(this, comparable, obj);
        this.f21185o++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM24028m = m24028m(comparable);
        return iM24028m >= 0 ? ((C4662R5) this.f21184n[iM24028m]).getValue() : this.f21186p.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i8 = this.f21185o;
        int iHashCode = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            iHashCode += this.f21184n[i9].hashCode();
        }
        return this.f21186p.size() > 0 ? iHashCode + this.f21186p.hashCode() : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Object[] m24038i() {
        return this.f21184n;
    }

    /* JADX INFO: renamed from: j */
    final /* synthetic */ int m24039j() {
        return this.f21185o;
    }

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Map m24040k() {
        return this.f21186p;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m24037h();
        Comparable comparable = (Comparable) obj;
        int iM24028m = m24028m(comparable);
        if (iM24028m >= 0) {
            return m24036g(iM24028m);
        }
        if (this.f21186p.isEmpty()) {
            return null;
        }
        return this.f21186p.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f21185o + this.f21186p.size();
    }
}
