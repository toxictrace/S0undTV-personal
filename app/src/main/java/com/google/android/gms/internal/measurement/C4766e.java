package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4766e implements Iterator {

    /* JADX INFO: renamed from: n */
    private int f21322n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C4775f f21323o;

    C4766e(C4775f c4775f) {
        Objects.requireNonNull(c4775f);
        this.f21323o = c4775f;
        this.f21322n = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21322n < this.f21323o.m24552w();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C4775f c4775f = this.f21323o;
        if (this.f21322n < c4775f.m24552w()) {
            int i8 = this.f21322n;
            this.f21322n = i8 + 1;
            return c4775f.m24554y(i8);
        }
        int i9 = this.f21322n;
        StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i9);
        throw new NoSuchElementException(sb.toString());
    }
}
