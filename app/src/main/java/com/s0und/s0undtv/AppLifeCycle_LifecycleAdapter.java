package com.s0und.s0undtv;

import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.C3829z;
import androidx.lifecycle.InterfaceC3813j;
import androidx.lifecycle.InterfaceC3820q;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class AppLifeCycle_LifecycleAdapter implements InterfaceC3813j {

    /* JADX INFO: renamed from: a */
    final C5697a f24813a;

    AppLifeCycle_LifecycleAdapter(C5697a c5697a) {
        this.f24813a = c5697a;
    }

    @Override // androidx.lifecycle.InterfaceC3813j
    /* JADX INFO: renamed from: a */
    public void mo19013a(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar, boolean z8, C3829z c3829z) {
        boolean z9 = c3829z != null;
        if (z8) {
            return;
        }
        if (aVar == AbstractC3816m.a.ON_START) {
            if (!z9 || c3829z.m19065a("onForeground", 1)) {
                this.f24813a.onForeground();
                return;
            }
            return;
        }
        if (aVar == AbstractC3816m.a.ON_STOP) {
            if (!z9 || c3829z.m19065a("onBackground", 1)) {
                this.f24813a.onBackground();
            }
        }
    }
}
