package com.s0und.s0undtv.helpers;

import java.util.ArrayList;
import p034D6.C0358h;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1642e;

/* JADX INFO: renamed from: com.s0und.s0undtv.helpers.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5833e {
    /* JADX INFO: renamed from: a */
    public static void m29337a(ArrayList arrayList, C0358h c0358h) {
        try {
            if (!AbstractC1640c.f7068R) {
                arrayList.add(c0358h);
                return;
            }
            if (arrayList != null && c0358h != null && !C5834f.m29344g(c0358h.m1531j()) && !C5834f.m29343f(c0358h.m1551t()) && !C5834f.m29345h(c0358h.m1482G())) {
                arrayList.add(c0358h);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
