package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4757d implements Iterator {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Iterator f21312n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Iterator f21313o;

    C4757d(C4775f c4775f, Iterator it, Iterator it2) {
        this.f21312n = it;
        this.f21313o = it2;
        Objects.requireNonNull(c4775f);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f21312n.hasNext()) {
            return true;
        }
        return this.f21313o.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f21312n;
        if (it.hasNext()) {
            return new C4919v(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f21313o;
        if (it2.hasNext()) {
            return new C4919v((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
