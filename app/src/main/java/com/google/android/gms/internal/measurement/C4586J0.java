package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4586J0 extends AbstractC4252a {
    public static final Parcelable.Creator<C4586J0> CREATOR = new C4595K0();

    /* JADX INFO: renamed from: n */
    public final long f20990n;

    /* JADX INFO: renamed from: o */
    public final long f20991o;

    /* JADX INFO: renamed from: p */
    public final boolean f20992p;

    /* JADX INFO: renamed from: q */
    public final Bundle f20993q;

    /* JADX INFO: renamed from: r */
    public final String f20994r;

    public C4586J0(long j8, long j9, boolean z8, Bundle bundle, String str) {
        this.f20990n = j8;
        this.f20991o = j9;
        this.f20992p = z8;
        this.f20993q = bundle;
        this.f20994r = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        long j8 = this.f20990n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22331m(parcel, 1, j8);
        AbstractC4254c.m22331m(parcel, 2, this.f20991o);
        AbstractC4254c.m22321c(parcel, 3, this.f20992p);
        AbstractC4254c.m22323e(parcel, 7, this.f20993q, false);
        AbstractC4254c.m22334p(parcel, 8, this.f20994r, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
