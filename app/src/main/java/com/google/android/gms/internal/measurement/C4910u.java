package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4910u implements Iterator {

    /* JADX INFO: renamed from: n */
    private int f21583n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C4919v f21584o;

    C4910u(C4919v c4919v) {
        Objects.requireNonNull(c4919v);
        this.f21584o = c4919v;
        this.f21583n = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21583n < this.f21584o.m24984l().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C4919v c4919v = this.f21584o;
        String strM24984l = c4919v.m24984l();
        int i8 = this.f21583n;
        if (i8 >= strM24984l.length()) {
            throw new NoSuchElementException();
        }
        this.f21583n = i8 + 1;
        return new C4919v(String.valueOf(c4919v.m24984l().charAt(i8)));
    }
}
