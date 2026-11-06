package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.R5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4662R5 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: n */
    private final Comparable f21152n;

    /* JADX INFO: renamed from: o */
    private Object f21153o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AbstractC4688U5 f21154p;

    C4662R5(AbstractC4688U5 abstractC4688U5, Comparable comparable, Object obj) {
        Objects.requireNonNull(abstractC4688U5);
        this.f21154p = abstractC4688U5;
        this.f21152n = comparable;
        this.f21153o = obj;
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m23979f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: b */
    public final Comparable m23980b() {
        return this.f21152n;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f21152n.compareTo(((C4662R5) obj).f21152n);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return m23979f(this.f21152n, entry.getKey()) && m23979f(this.f21153o, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f21152n;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f21153o;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f21152n;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f21153o;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f21154p.m24037h();
        Object obj2 = this.f21153o;
        this.f21153o = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f21152n);
        String strValueOf2 = String.valueOf(this.f21153o);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
