package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.S5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5108S5 extends AbstractC4252a {
    public static final Parcelable.Creator<C5108S5> CREATOR = new C5115T5();

    /* JADX INFO: renamed from: n */
    public final String f22070n;

    /* JADX INFO: renamed from: o */
    public final long f22071o;

    /* JADX INFO: renamed from: p */
    public final int f22072p;

    C5108S5(String str, long j8, int i8) {
        this.f22070n = str;
        this.f22071o = j8;
        this.f22072p = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        String str = this.f22070n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22334p(parcel, 1, str, false);
        AbstractC4254c.m22331m(parcel, 2, this.f22071o);
        AbstractC4254c.m22328j(parcel, 3, this.f22072p);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
