package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.gson.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5654f extends AbstractC5655g implements Iterable {

    /* JADX INFO: renamed from: n */
    private final ArrayList f24554n = new ArrayList();

    /* JADX INFO: renamed from: A */
    private AbstractC5655g m28173A() {
        int size = this.f24554n.size();
        if (size == 1) {
            return (AbstractC5655g) this.f24554n.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size " + size);
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: b */
    public boolean mo28174b() {
        return m28173A().mo28174b();
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: d */
    public double mo28175d() {
        return m28173A().mo28175d();
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: e */
    public float mo28176e() {
        return m28173A().mo28176e();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C5654f) && ((C5654f) obj).f24554n.equals(this.f24554n);
        }
        return true;
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: f */
    public int mo28177f() {
        return m28173A().mo28177f();
    }

    public int hashCode() {
        return this.f24554n.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f24554n.iterator();
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: o */
    public long mo28178o() {
        return m28173A().mo28178o();
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: r */
    public String mo28179r() {
        return m28173A().mo28179r();
    }

    public int size() {
        return this.f24554n.size();
    }

    /* JADX INFO: renamed from: y */
    public void m28180y(AbstractC5655g abstractC5655g) {
        if (abstractC5655g == null) {
            abstractC5655g = C5657i.f24555n;
        }
        this.f24554n.add(abstractC5655g);
    }

    /* JADX INFO: renamed from: z */
    public AbstractC5655g m28181z(int i8) {
        return (AbstractC5655g) this.f24554n.get(i8);
    }
}
