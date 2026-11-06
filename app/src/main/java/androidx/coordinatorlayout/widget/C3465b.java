package androidx.coordinatorlayout.widget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p126O.C1768f;
import p126O.InterfaceC1767e;
import p408s.C7176p;

/* JADX INFO: renamed from: androidx.coordinatorlayout.widget.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3465b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1767e f14996a = new C1768f(10);

    /* JADX INFO: renamed from: b */
    private final C7176p f14997b = new C7176p();

    /* JADX INFO: renamed from: c */
    private final ArrayList f14998c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final HashSet f14999d = new HashSet();

    /* JADX INFO: renamed from: e */
    private void m15811e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f14997b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i8 = 0; i8 < size; i8++) {
                m15811e(arrayList2.get(i8), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: f */
    private ArrayList m15812f() {
        ArrayList arrayList = (ArrayList) this.f14996a.mo8435b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: j */
    private void m15813j(ArrayList arrayList) {
        arrayList.clear();
        this.f14996a.mo8434a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m15814a(Object obj, Object obj2) {
        if (!this.f14997b.containsKey(obj) || !this.f14997b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListM15812f = (ArrayList) this.f14997b.get(obj);
        if (arrayListM15812f == null) {
            arrayListM15812f = m15812f();
            this.f14997b.put(obj, arrayListM15812f);
        }
        arrayListM15812f.add(obj2);
    }

    /* JADX INFO: renamed from: b */
    public void m15815b(Object obj) {
        if (this.f14997b.containsKey(obj)) {
            return;
        }
        this.f14997b.put(obj, null);
    }

    /* JADX INFO: renamed from: c */
    public void m15816c() {
        int size = this.f14997b.size();
        for (int i8 = 0; i8 < size; i8++) {
            ArrayList arrayList = (ArrayList) this.f14997b.m33878j(i8);
            if (arrayList != null) {
                m15813j(arrayList);
            }
        }
        this.f14997b.clear();
    }

    /* JADX INFO: renamed from: d */
    public boolean m15817d(Object obj) {
        return this.f14997b.containsKey(obj);
    }

    /* JADX INFO: renamed from: g */
    public List m15818g(Object obj) {
        int size = this.f14997b.size();
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < size; i8++) {
            ArrayList arrayList2 = (ArrayList) this.f14997b.m33878j(i8);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f14997b.m33877f(i8));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public ArrayList m15819h() {
        this.f14998c.clear();
        this.f14999d.clear();
        int size = this.f14997b.size();
        for (int i8 = 0; i8 < size; i8++) {
            m15811e(this.f14997b.m33877f(i8), this.f14998c, this.f14999d);
        }
        return this.f14998c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m15820i(Object obj) {
        int size = this.f14997b.size();
        for (int i8 = 0; i8 < size; i8++) {
            ArrayList arrayList = (ArrayList) this.f14997b.m33878j(i8);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
