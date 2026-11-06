package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5206g extends AbstractC4252a {
    public static final Parcelable.Creator<C5206g> CREATOR = new C5214h();

    /* JADX INFO: renamed from: n */
    public final long f22409n;

    /* JADX INFO: renamed from: o */
    public final int f22410o;

    /* JADX INFO: renamed from: p */
    public final long f22411p;

    C5206g(long j8, int i8, long j9) {
        this.f22409n = j8;
        this.f22410o = i8;
        this.f22411p = j9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        long j8 = this.f22409n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22331m(parcel, 1, j8);
        AbstractC4254c.m22328j(parcel, 2, this.f22410o);
        AbstractC4254c.m22331m(parcel, 3, this.f22411p);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
