package com.google.gson;

import java.util.Set;
import p105L5.C1557h;

/* JADX INFO: renamed from: com.google.gson.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5675j extends AbstractC5655g {

    /* JADX INFO: renamed from: n */
    private final C1557h f24706n = new C1557h(false);

    /* JADX INFO: renamed from: A */
    public void m28316A(String str, String str2) {
        m28322y(str, str2 == null ? C5657i.f24555n : new C5678m(str2));
    }

    /* JADX INFO: renamed from: B */
    public AbstractC5655g m28317B(String str) {
        return (AbstractC5655g) this.f24706n.get(str);
    }

    /* JADX INFO: renamed from: C */
    public C5654f m28318C(String str) {
        return (C5654f) this.f24706n.get(str);
    }

    /* JADX INFO: renamed from: D */
    public C5675j m28319D(String str) {
        return (C5675j) this.f24706n.get(str);
    }

    /* JADX INFO: renamed from: E */
    public C5678m m28320E(String str) {
        return (C5678m) this.f24706n.get(str);
    }

    /* JADX INFO: renamed from: F */
    public boolean m28321F(String str) {
        return this.f24706n.containsKey(str);
    }

    public Set entrySet() {
        return this.f24706n.entrySet();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C5675j) && ((C5675j) obj).f24706n.equals(this.f24706n);
        }
        return true;
    }

    public int hashCode() {
        return this.f24706n.hashCode();
    }

    public int size() {
        return this.f24706n.size();
    }

    /* JADX INFO: renamed from: y */
    public void m28322y(String str, AbstractC5655g abstractC5655g) {
        C1557h c1557h = this.f24706n;
        if (abstractC5655g == null) {
            abstractC5655g = C5657i.f24555n;
        }
        c1557h.put(str, abstractC5655g);
    }

    /* JADX INFO: renamed from: z */
    public void m28323z(String str, Number number) {
        m28322y(str, number == null ? C5657i.f24555n : new C5678m(number));
    }
}
