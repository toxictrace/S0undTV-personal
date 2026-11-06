package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4793h implements InterfaceC4883r {

    /* JADX INFO: renamed from: n */
    private final InterfaceC4883r f21361n;

    /* JADX INFO: renamed from: o */
    private final String f21362o;

    public C4793h(String str) {
        this.f21361n = InterfaceC4883r.f21544c;
        this.f21362o = str;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r m24619a() {
        return this.f21361n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: b */
    public final String mo24541b() {
        throw new IllegalStateException("Control is not a String");
    }

    /* JADX INFO: renamed from: c */
    public final String m24620c() {
        return this.f21362o;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: d */
    public final Double mo24542d() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: e */
    public final Iterator mo24543e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4793h)) {
            return false;
        }
        C4793h c4793h = (C4793h) obj;
        return this.f21362o.equals(c4793h.f21362o) && this.f21361n.equals(c4793h.f21361n);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: f */
    public final Boolean mo24544f() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final int hashCode() {
        return (this.f21362o.hashCode() * 31) + this.f21361n.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public final InterfaceC4883r mo24546m() {
        return new C4793h(this.f21362o, this.f21361n.mo24546m());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public final InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public C4793h(String str, InterfaceC4883r interfaceC4883r) {
        this.f21361n = interfaceC4883r;
        this.f21362o = str;
    }
}
