package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4925v5 extends LinkedHashMap {

    /* JADX INFO: renamed from: o */
    private static final C4925v5 f21678o;

    /* JADX INFO: renamed from: n */
    private boolean f21679n;

    static {
        C4925v5 c4925v5 = new C4925v5();
        f21678o = c4925v5;
        c4925v5.f21679n = false;
    }

    private C4925v5() {
        this.f21679n = true;
    }

    /* JADX INFO: renamed from: a */
    public static C4925v5 m25027a() {
        return f21678o;
    }

    /* JADX INFO: renamed from: g */
    private static int m25028g(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC4763d5) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        int iM24644c = AbstractC4808i5.m24644c(length, bArr, 0, length);
        if (iM24644c == 0) {
            return 1;
        }
        return iM24644c;
    }

    /* JADX INFO: renamed from: h */
    private final void m25029h() {
        if (!this.f21679n) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m25030b(C4925v5 c4925v5) {
        m25029h();
        if (c4925v5.isEmpty()) {
            return;
        }
        putAll(c4925v5);
    }

    /* JADX INFO: renamed from: c */
    public final C4925v5 m25031c() {
        return isEmpty() ? new C4925v5() : new C4925v5(this);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m25029h();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m25032d() {
        this.f21679n = false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m25033e() {
        return this.f21679n;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int iM25028g = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM25028g += m25028g(entry.getValue()) ^ m25028g(entry.getKey());
        }
        return iM25028g;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m25029h();
        byte[] bArr = AbstractC4808i5.f21381b;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m25029h();
        for (Object obj : map.keySet()) {
            byte[] bArr = AbstractC4808i5.f21381b;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m25029h();
        return super.remove(obj);
    }

    private C4925v5(Map map) {
        super(map);
        this.f21679n = true;
    }
}
