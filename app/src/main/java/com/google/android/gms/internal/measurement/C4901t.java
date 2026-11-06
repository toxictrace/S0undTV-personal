package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4901t implements Iterator {

    /* JADX INFO: renamed from: n */
    private int f21570n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C4919v f21571o;

    C4901t(C4919v c4919v) {
        Objects.requireNonNull(c4919v);
        this.f21571o = c4919v;
        this.f21570n = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21570n < this.f21571o.m24984l().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String strM24984l = this.f21571o.m24984l();
        int i8 = this.f21570n;
        if (i8 >= strM24984l.length()) {
            throw new NoSuchElementException();
        }
        this.f21570n = i8 + 1;
        return new C4919v(String.valueOf(i8));
    }
}
