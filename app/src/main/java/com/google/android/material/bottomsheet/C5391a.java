package com.google.android.material.bottomsheet;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import p135P.C1907k0;
import p135P.C1935y0;
import p404r4.AbstractC7133a;

/* JADX INFO: renamed from: com.google.android.material.bottomsheet.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5391a extends C1907k0.b {

    /* JADX INFO: renamed from: c */
    private final View f23134c;

    /* JADX INFO: renamed from: d */
    private int f23135d;

    /* JADX INFO: renamed from: e */
    private int f23136e;

    /* JADX INFO: renamed from: f */
    private final int[] f23137f;

    public C5391a(View view) {
        super(0);
        this.f23137f = new int[2];
        this.f23134c = view;
    }

    @Override // p135P.C1907k0.b
    /* JADX INFO: renamed from: b */
    public void mo9178b(C1907k0 c1907k0) {
        this.f23134c.setTranslationY(0.0f);
    }

    @Override // p135P.C1907k0.b
    /* JADX INFO: renamed from: c */
    public void mo9179c(C1907k0 c1907k0) {
        this.f23134c.getLocationOnScreen(this.f23137f);
        this.f23135d = this.f23137f[1];
    }

    @Override // p135P.C1907k0.b
    /* JADX INFO: renamed from: d */
    public C1935y0 mo9180d(C1935y0 c1935y0, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1907k0 c1907k0 = (C1907k0) it.next();
            if ((c1907k0.m9171d() & C1935y0.s.m9336a()) != 0) {
                this.f23134c.setTranslationY(AbstractC7133a.m33631c(this.f23136e, 0, c1907k0.m9170c()));
                break;
            }
        }
        return c1935y0;
    }

    @Override // p135P.C1907k0.b
    /* JADX INFO: renamed from: e */
    public C1907k0.a mo9181e(C1907k0 c1907k0, C1907k0.a aVar) {
        this.f23134c.getLocationOnScreen(this.f23137f);
        int i8 = this.f23135d - this.f23137f[1];
        this.f23136e = i8;
        this.f23134c.setTranslationY(i8);
        return aVar;
    }
}
