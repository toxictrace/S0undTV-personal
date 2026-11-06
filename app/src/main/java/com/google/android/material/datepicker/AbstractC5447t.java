package com.google.android.material.datepicker;

import androidx.fragment.app.ComponentCallbacksC3594i;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.google.android.material.datepicker.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5447t extends ComponentCallbacksC3594i {

    /* JADX INFO: renamed from: q0 */
    protected final LinkedHashSet f23565q0 = new LinkedHashSet();

    AbstractC5447t() {
    }

    /* JADX INFO: renamed from: W1 */
    boolean mo26915W1(AbstractC5446s abstractC5446s) {
        return this.f23565q0.add(abstractC5446s);
    }

    /* JADX INFO: renamed from: X1 */
    void m26994X1() {
        this.f23565q0.clear();
    }
}
