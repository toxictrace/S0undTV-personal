package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4829l implements Iterator {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Iterator f21450n;

    C4829l(Iterator it) {
        this.f21450n = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21450n.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new C4919v((String) this.f21450n.next());
    }
}
