package com.google.firebase.installations;

import p386p4.C6896m;
import p450w5.AbstractC7730d;

/* JADX INFO: renamed from: com.google.firebase.installations.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5611e implements InterfaceC5614h {

    /* JADX INFO: renamed from: a */
    private final C5615i f24278a;

    /* JADX INFO: renamed from: b */
    private final C6896m f24279b;

    public C5611e(C5615i c5615i, C6896m c6896m) {
        this.f24278a = c5615i;
        this.f24279b = c6896m;
    }

    @Override // com.google.firebase.installations.InterfaceC5614h
    /* JADX INFO: renamed from: a */
    public boolean mo27876a(AbstractC7730d abstractC7730d) {
        if (!abstractC7730d.m35610k() || this.f24278a.m27886f(abstractC7730d)) {
            return false;
        }
        this.f24279b.m32784b(AbstractC5613g.m27878a().mo27842b(abstractC7730d.mo35577b()).mo27844d(abstractC7730d.mo35578c()).mo27843c(abstractC7730d.mo35583h()).mo27841a());
        return true;
    }

    @Override // com.google.firebase.installations.InterfaceC5614h
    /* JADX INFO: renamed from: b */
    public boolean mo27877b(Exception exc) {
        this.f24279b.m32785c(exc);
        return true;
    }
}
