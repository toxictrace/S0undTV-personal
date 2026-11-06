package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4748c {

    /* JADX INFO: renamed from: a */
    private C4739b f21302a;

    /* JADX INFO: renamed from: b */
    private C4739b f21303b;

    /* JADX INFO: renamed from: c */
    private final List f21304c;

    public C4748c() {
        this.f21302a = new C4739b("", 0L, null);
        this.f21303b = new C4739b("", 0L, null);
        this.f21304c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final C4739b m24421a() {
        return this.f21302a;
    }

    /* JADX INFO: renamed from: b */
    public final void m24422b(C4739b c4739b) {
        this.f21302a = c4739b;
        this.f21303b = c4739b.clone();
        this.f21304c.clear();
    }

    /* JADX INFO: renamed from: c */
    public final C4739b m24423c() {
        return this.f21303b;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C4748c c4748c = new C4748c(this.f21302a.clone());
        Iterator it = this.f21304c.iterator();
        while (it.hasNext()) {
            c4748c.f21304c.add(((C4739b) it.next()).clone());
        }
        return c4748c;
    }

    /* JADX INFO: renamed from: d */
    public final void m24424d(C4739b c4739b) {
        this.f21303b = c4739b;
    }

    /* JADX INFO: renamed from: e */
    public final void m24425e(String str, long j8, Map map) {
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, C4739b.m24381h(str2, this.f21302a.m24386e(str2), map.get(str2)));
        }
        this.f21304c.add(new C4739b(str, j8, map2));
    }

    /* JADX INFO: renamed from: f */
    public final List m24426f() {
        return this.f21304c;
    }

    public C4748c(C4739b c4739b) {
        this.f21302a = c4739b;
        this.f21303b = c4739b.clone();
        this.f21304c = new ArrayList();
    }
}
