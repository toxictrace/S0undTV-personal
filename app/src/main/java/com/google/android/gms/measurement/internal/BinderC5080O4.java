package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p358m4.AbstractBinderC6648f;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.O4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class BinderC5080O4 extends AbstractBinderC6648f {

    /* JADX INFO: renamed from: d */
    final /* synthetic */ AtomicReference f22000d;

    BinderC5080O4(C5340w5 c5340w5, AtomicReference atomicReference) {
        this.f22000d = atomicReference;
        Objects.requireNonNull(c5340w5);
    }

    @Override // p358m4.InterfaceC6649g
    /* JADX INFO: renamed from: S */
    public final void mo25305S(List list) {
        AtomicReference atomicReference = this.f22000d;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
