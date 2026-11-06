package com.google.firebase.sessions;

import android.content.Context;
import p051F5.C0496G;
import p069H5.AbstractC0957d;
import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;
import p205W6.InterfaceC2721i;
import p216Y.InterfaceC2913i;

/* JADX INFO: renamed from: com.google.firebase.sessions.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5646e implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f24499a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f24500b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f24501c;

    public C5646e(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3) {
        this.f24499a = interfaceC1807a;
        this.f24500b = interfaceC1807a2;
        this.f24501c = interfaceC1807a3;
    }

    /* JADX INFO: renamed from: a */
    public static C5646e m28125a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3) {
        return new C5646e(interfaceC1807a, interfaceC1807a2, interfaceC1807a3);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2913i m28126c(Context context, InterfaceC2721i interfaceC2721i, C0496G c0496g) {
        return (InterfaceC2913i) AbstractC0957d.m4173d(InterfaceC5643b.b.f24494a.m28116l(context, interfaceC2721i, c0496g));
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2913i get() {
        return m28126c((Context) this.f24499a.get(), (InterfaceC2721i) this.f24500b.get(), (C0496G) this.f24501c.get());
    }
}
