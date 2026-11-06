package com.google.firebase.sessions;

import p051F5.C0517b;
import p069H5.AbstractC0957d;
import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;
import p149Q4.C2178f;

/* JADX INFO: renamed from: com.google.firebase.sessions.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5644c implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f24496a;

    public C5644c(InterfaceC1807a interfaceC1807a) {
        this.f24496a = interfaceC1807a;
    }

    /* JADX INFO: renamed from: a */
    public static C0517b m28119a(C2178f c2178f) {
        return (C0517b) AbstractC0957d.m4173d(InterfaceC5643b.b.f24494a.m28114e(c2178f));
    }

    /* JADX INFO: renamed from: b */
    public static C5644c m28120b(InterfaceC1807a interfaceC1807a) {
        return new C5644c(interfaceC1807a);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0517b get() {
        return m28119a((C2178f) this.f24496a.get());
    }
}
