package p226Z0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import p131O4.AbstractC1798h;
import p131O4.AbstractC1800j;

/* JADX INFO: renamed from: Z0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3023j {

    /* JADX INFO: renamed from: a */
    private final Map f12648a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public void m13956a(C3022i c3022i) {
        long[] jArr = c3022i.f12646e;
        if (jArr.length <= 0 || this.f12648a.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        this.f12648a.put(Long.valueOf(c3022i.f12646e[0]), c3022i);
    }

    /* JADX INFO: renamed from: b */
    public C3022i m13957b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C3022i c3022i : this.f12648a.values()) {
            arrayList.add(c3022i.f12643b);
            arrayList2.add(c3022i.f12644c);
            arrayList3.add(c3022i.f12645d);
            arrayList4.add(c3022i.f12646e);
        }
        return new C3022i(AbstractC1798h.m8563f((int[][]) arrayList.toArray(new int[arrayList.size()][])), AbstractC1800j.m8580b((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), AbstractC1800j.m8580b((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), AbstractC1800j.m8580b((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    /* JADX INFO: renamed from: c */
    public int m13958c() {
        return this.f12648a.size();
    }
}
