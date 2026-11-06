package com.google.firebase.installations;

import p386p4.C6896m;
import p450w5.AbstractC7730d;

/* JADX INFO: renamed from: com.google.firebase.installations.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5612f implements InterfaceC5614h {

    /* JADX INFO: renamed from: a */
    final C6896m f24280a;

    public C5612f(C6896m c6896m) {
        this.f24280a = c6896m;
    }

    @Override // com.google.firebase.installations.InterfaceC5614h
    /* JADX INFO: renamed from: a */
    public boolean mo27876a(AbstractC7730d abstractC7730d) {
        if (!abstractC7730d.m35611l() && !abstractC7730d.m35610k() && !abstractC7730d.m35608i()) {
            return false;
        }
        this.f24280a.m32786d(abstractC7730d.mo35579d());
        return true;
    }

    @Override // com.google.firebase.installations.InterfaceC5614h
    /* JADX INFO: renamed from: b */
    public boolean mo27877b(Exception exc) {
        return false;
    }
}
