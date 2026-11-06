package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4775f implements Iterable, InterfaceC4883r, InterfaceC4847n {

    /* JADX INFO: renamed from: n */
    final SortedMap f21335n;

    /* JADX INFO: renamed from: o */
    final Map f21336o;

    public C4775f() {
        this.f21335n = new TreeMap();
        this.f21336o = new TreeMap();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m24536A(int i8) {
        if (i8 >= 0) {
            SortedMap sortedMap = this.f21335n;
            if (i8 <= ((Integer) sortedMap.lastKey()).intValue()) {
                return sortedMap.containsKey(Integer.valueOf(i8));
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i8);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    /* JADX INFO: renamed from: B */
    public final void m24537B() {
        this.f21335n.clear();
    }

    /* JADX INFO: renamed from: C */
    public final void m24538C(int i8, InterfaceC4883r interfaceC4883r) {
        if (i8 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 21);
            sb.append("Invalid value index: ");
            sb.append(i8);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i8 >= m24552w()) {
            m24555z(i8, interfaceC4883r);
            return;
        }
        SortedMap sortedMap = this.f21335n;
        for (int iIntValue = ((Integer) sortedMap.lastKey()).intValue(); iIntValue >= i8; iIntValue--) {
            Integer numValueOf = Integer.valueOf(iIntValue);
            InterfaceC4883r interfaceC4883r2 = (InterfaceC4883r) sortedMap.get(numValueOf);
            if (interfaceC4883r2 != null) {
                m24555z(iIntValue + 1, interfaceC4883r2);
                sortedMap.remove(numValueOf);
            }
        }
        m24555z(i8, interfaceC4883r);
    }

    /* JADX INFO: renamed from: D */
    public final void m24539D(int i8) {
        SortedMap sortedMap = this.f21335n;
        int iIntValue = ((Integer) sortedMap.lastKey()).intValue();
        if (i8 > iIntValue || i8 < 0) {
            return;
        }
        sortedMap.remove(Integer.valueOf(i8));
        if (i8 == iIntValue) {
            int i9 = i8 - 1;
            Integer numValueOf = Integer.valueOf(i9);
            if (sortedMap.containsKey(numValueOf) || i9 < 0) {
                return;
            }
            sortedMap.put(numValueOf, InterfaceC4883r.f21544c);
            return;
        }
        while (true) {
            i8++;
            if (i8 > ((Integer) sortedMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i8);
            InterfaceC4883r interfaceC4883r = (InterfaceC4883r) sortedMap.get(numValueOf2);
            if (interfaceC4883r != null) {
                sortedMap.put(Integer.valueOf(i8 - 1), interfaceC4883r);
                sortedMap.remove(numValueOf2);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final String m24540E(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.f21335n.isEmpty()) {
            int i8 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i8 >= m24552w()) {
                    break;
                }
                InterfaceC4883r interfaceC4883rM24554y = m24554y(i8);
                sb.append(str2);
                if (!(interfaceC4883rM24554y instanceof C4928w) && !(interfaceC4883rM24554y instanceof C4865p)) {
                    sb.append(interfaceC4883rM24554y.mo24541b());
                }
                i8++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: b */
    public final String mo24541b() {
        return m24540E(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: d */
    public final Double mo24542d() {
        SortedMap sortedMap = this.f21335n;
        if (sortedMap.size() == 1) {
            return m24554y(0).mo24542d();
        }
        return sortedMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: e */
    public final Iterator mo24543e() {
        return new C4757d(this, this.f21335n.keySet().iterator(), this.f21336o.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4775f)) {
            return false;
        }
        C4775f c4775f = (C4775f) obj;
        if (m24552w() != c4775f.m24552w()) {
            return false;
        }
        SortedMap sortedMap = this.f21335n;
        if (sortedMap.isEmpty()) {
            return c4775f.f21335n.isEmpty();
        }
        for (int iIntValue = ((Integer) sortedMap.firstKey()).intValue(); iIntValue <= ((Integer) sortedMap.lastKey()).intValue(); iIntValue++) {
            if (!m24554y(iIntValue).equals(c4775f.m24554y(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: f */
    public final Boolean mo24544f() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.f21335n.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C4766e(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: l */
    public final InterfaceC4883r mo24545l(String str) {
        InterfaceC4883r interfaceC4883r;
        if ("length".equals(str)) {
            return new C4811j(Double.valueOf(m24552w()));
        }
        return (!mo24549r(str) || (interfaceC4883r = (InterfaceC4883r) this.f21336o.get(str)) == null) ? InterfaceC4883r.f21544c : interfaceC4883r;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public final InterfaceC4883r mo24546m() {
        C4775f c4775f = new C4775f();
        for (Map.Entry entry : this.f21335n.entrySet()) {
            if (entry.getValue() instanceof InterfaceC4847n) {
                c4775f.f21335n.put((Integer) entry.getKey(), (InterfaceC4883r) entry.getValue());
            } else {
                c4775f.f21335n.put((Integer) entry.getKey(), ((InterfaceC4883r) entry.getValue()).mo24546m());
            }
        }
        return c4775f;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: n */
    public final void mo24547n(String str, InterfaceC4883r interfaceC4883r) {
        if (interfaceC4883r == null) {
            this.f21336o.remove(str);
        } else {
            this.f21336o.put(str, interfaceC4883r);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public final InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? AbstractC4540E.m23583a(str, this, c4676t1, list) : AbstractC4838m.m24663a(this, new C4919v(str), c4676t1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: r */
    public final boolean mo24549r(String str) {
        return "length".equals(str) || this.f21336o.containsKey(str);
    }

    public final String toString() {
        return m24540E(",");
    }

    /* JADX INFO: renamed from: u */
    public final List m24550u() {
        ArrayList arrayList = new ArrayList(m24552w());
        for (int i8 = 0; i8 < m24552w(); i8++) {
            arrayList.add(m24554y(i8));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public final Iterator m24551v() {
        return this.f21335n.keySet().iterator();
    }

    /* JADX INFO: renamed from: w */
    public final int m24552w() {
        SortedMap sortedMap = this.f21335n;
        if (sortedMap.isEmpty()) {
            return 0;
        }
        return ((Integer) sortedMap.lastKey()).intValue() + 1;
    }

    /* JADX INFO: renamed from: x */
    public final int m24553x() {
        return this.f21335n.size();
    }

    /* JADX INFO: renamed from: y */
    public final InterfaceC4883r m24554y(int i8) {
        InterfaceC4883r interfaceC4883r;
        if (i8 < m24552w()) {
            return (!m24536A(i8) || (interfaceC4883r = (InterfaceC4883r) this.f21335n.get(Integer.valueOf(i8))) == null) ? InterfaceC4883r.f21544c : interfaceC4883r;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    /* JADX INFO: renamed from: z */
    public final void m24555z(int i8, InterfaceC4883r interfaceC4883r) {
        if (i8 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i8 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 21);
            sb.append("Out of bounds index: ");
            sb.append(i8);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (interfaceC4883r == null) {
            this.f21335n.remove(Integer.valueOf(i8));
        } else {
            this.f21335n.put(Integer.valueOf(i8), interfaceC4883r);
        }
    }

    public C4775f(List list) {
        this();
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                m24555z(i8, (InterfaceC4883r) list.get(i8));
            }
        }
    }
}
