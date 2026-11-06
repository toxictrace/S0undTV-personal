package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4946y {

    /* JADX INFO: renamed from: a */
    final List f21690a = new ArrayList();

    protected AbstractC4946y() {
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list);

    /* JADX INFO: renamed from: b */
    final InterfaceC4883r m25080b(String str) {
        if (this.f21690a.contains(AbstractC4913u2.m24966e(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
