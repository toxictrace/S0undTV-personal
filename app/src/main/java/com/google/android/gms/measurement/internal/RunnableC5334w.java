package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5334w implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ InterfaceC4987C3 f22783n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AbstractC5342x f22784o;

    RunnableC5334w(AbstractC5342x abstractC5342x, InterfaceC4987C3 interfaceC4987C3) {
        this.f22783n = interfaceC4987C3;
        Objects.requireNonNull(abstractC5342x);
        this.f22784o = abstractC5342x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4987C3 interfaceC4987C3 = this.f22783n;
        interfaceC4987C3.mo25156c();
        if (C5198f.m25482a()) {
            interfaceC4987C3.mo25155b().m25375t(this);
            return;
        }
        AbstractC5342x abstractC5342x = this.f22784o;
        boolean zM25987c = abstractC5342x.m25987c();
        abstractC5342x.m25989e(0L);
        if (zM25987c) {
            abstractC5342x.mo25264a();
        }
    }
}
