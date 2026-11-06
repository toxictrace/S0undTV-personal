package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4960z4 extends AbstractC4509A4 {

    /* JADX INFO: renamed from: n */
    private int f21698n;

    /* JADX INFO: renamed from: o */
    private final int f21699o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ AbstractC4563G4 f21700p;

    C4960z4(AbstractC4563G4 abstractC4563G4) {
        Objects.requireNonNull(abstractC4563G4);
        this.f21700p = abstractC4563G4;
        this.f21698n = 0;
        this.f21699o = abstractC4563G4.mo23557e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4527C4
    /* JADX INFO: renamed from: a */
    public final byte mo23568a() {
        int i8 = this.f21698n;
        if (i8 >= this.f21699o) {
            throw new NoSuchElementException();
        }
        this.f21698n = i8 + 1;
        return this.f21700p.mo23556d(i8);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21698n < this.f21699o;
    }
}
