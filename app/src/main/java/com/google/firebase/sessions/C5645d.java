package com.google.firebase.sessions;

import android.content.Context;
import p069H5.AbstractC0957d;
import p069H5.InterfaceC0955b;
import p133O6.InterfaceC1807a;
import p205W6.InterfaceC2721i;
import p216Y.InterfaceC2913i;

/* JADX INFO: renamed from: com.google.firebase.sessions.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5645d implements InterfaceC0955b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f24497a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f24498b;

    public C5645d(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        this.f24497a = interfaceC1807a;
        this.f24498b = interfaceC1807a2;
    }

    /* JADX INFO: renamed from: a */
    public static C5645d m28122a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2) {
        return new C5645d(interfaceC1807a, interfaceC1807a2);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2913i m28123c(Context context, InterfaceC2721i interfaceC2721i) {
        return (InterfaceC2913i) AbstractC0957d.m4173d(InterfaceC5643b.b.f24494a.m28115i(context, interfaceC2721i));
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2913i get() {
        return m28123c((Context) this.f24497a.get(), (InterfaceC2721i) this.f24498b.get());
    }
}
