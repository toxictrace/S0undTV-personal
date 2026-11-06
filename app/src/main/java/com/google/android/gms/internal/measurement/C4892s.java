package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4892s implements InterfaceC4883r {

    /* JADX INFO: renamed from: n */
    private final String f21558n;

    /* JADX INFO: renamed from: o */
    private final ArrayList f21559o;

    public C4892s(String str, List list) {
        this.f21558n = str;
        ArrayList arrayList = new ArrayList();
        this.f21559o = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: renamed from: a */
    public final String m24762a() {
        return this.f21558n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: b */
    public final String mo24541b() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m24763c() {
        return this.f21559o;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: d */
    public final Double mo24542d() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: e */
    public final Iterator mo24543e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4892s)) {
            return false;
        }
        C4892s c4892s = (C4892s) obj;
        String str = this.f21558n;
        if (str == null ? c4892s.f21558n == null : str.equals(c4892s.f21558n)) {
            return this.f21559o.equals(c4892s.f21559o);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: f */
    public final Boolean mo24544f() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final int hashCode() {
        String str = this.f21558n;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f21559o.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public final InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public final InterfaceC4883r mo24546m() {
        return this;
    }
}
