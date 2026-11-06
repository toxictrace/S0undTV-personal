package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.Z5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5157Z5 extends AbstractC4252a {
    public static final Parcelable.Creator<C5157Z5> CREATOR = new C5165a6();

    /* JADX INFO: renamed from: n */
    public final List f22192n;

    C5157Z5(List list) {
        this.f22192n = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        List list = this.f22192n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22337s(parcel, 1, list, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
