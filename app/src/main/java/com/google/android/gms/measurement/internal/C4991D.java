package com.google.android.gms.measurement.internal;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4991D implements Iterator {

    /* JADX INFO: renamed from: n */
    final Iterator f21804n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C4999E f21805o;

    C4991D(C4999E c4999e) {
        Objects.requireNonNull(c4999e);
        this.f21805o = c4999e;
        this.f21804n = c4999e.m25219r().keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f21804n.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21804n.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
