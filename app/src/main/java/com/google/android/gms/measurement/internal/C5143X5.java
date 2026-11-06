package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.X5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5143X5 extends AbstractC4252a {
    public static final Parcelable.Creator<C5143X5> CREATOR = new C5150Y5();

    /* JADX INFO: renamed from: n */
    public final long f22157n;

    /* JADX INFO: renamed from: o */
    public byte[] f22158o;

    /* JADX INFO: renamed from: p */
    public final String f22159p;

    /* JADX INFO: renamed from: q */
    public final Bundle f22160q;

    /* JADX INFO: renamed from: r */
    public final int f22161r;

    /* JADX INFO: renamed from: s */
    public final long f22162s;

    /* JADX INFO: renamed from: t */
    public String f22163t;

    C5143X5(long j8, byte[] bArr, String str, Bundle bundle, int i8, long j9, String str2) {
        this.f22157n = j8;
        this.f22158o = bArr;
        this.f22159p = str;
        this.f22160q = bundle;
        this.f22161r = i8;
        this.f22162s = j9;
        this.f22163t = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        long j8 = this.f22157n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22331m(parcel, 1, j8);
        AbstractC4254c.m22324f(parcel, 2, this.f22158o, false);
        AbstractC4254c.m22334p(parcel, 3, this.f22159p, false);
        AbstractC4254c.m22323e(parcel, 4, this.f22160q, false);
        AbstractC4254c.m22328j(parcel, 5, this.f22161r);
        AbstractC4254c.m22331m(parcel, 6, this.f22162s);
        AbstractC4254c.m22334p(parcel, 7, this.f22163t, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
