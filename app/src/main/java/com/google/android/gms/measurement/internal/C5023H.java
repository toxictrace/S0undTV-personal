package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4253b;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5023H implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    static void m25257a(C5015G c5015g, Parcel parcel, int i8) {
        String str = c5015g.f21872n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22334p(parcel, 2, str, false);
        AbstractC4254c.m22333o(parcel, 3, c5015g.f21873o, i8, false);
        AbstractC4254c.m22334p(parcel, 4, c5015g.f21874p, false);
        AbstractC4254c.m22331m(parcel, 5, c5015g.f21875q);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        long jM22312s = 0;
        String strM22299f = null;
        C4999E c4999e = null;
        String strM22299f2 = null;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            int iM22304k = AbstractC4253b.m22304k(iM22309p);
            if (iM22304k == 2) {
                strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
            } else if (iM22304k == 3) {
                c4999e = (C4999E) AbstractC4253b.m22298e(parcel, iM22309p, C4999E.CREATOR);
            } else if (iM22304k == 4) {
                strM22299f2 = AbstractC4253b.m22299f(parcel, iM22309p);
            } else if (iM22304k != 5) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C5015G(strM22299f, c4999e, strM22299f2, jM22312s);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C5015G[i8];
    }
}
