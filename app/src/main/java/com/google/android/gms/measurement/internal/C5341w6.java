package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4253b;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5341w6 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    static void m25984a(C5333v6 c5333v6, Parcel parcel, int i8) {
        int i9 = c5333v6.f22776n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, i9);
        AbstractC4254c.m22334p(parcel, 2, c5333v6.f22777o, false);
        AbstractC4254c.m22331m(parcel, 3, c5333v6.f22778p);
        AbstractC4254c.m22332n(parcel, 4, c5333v6.f22779q, false);
        AbstractC4254c.m22326h(parcel, 5, null, false);
        AbstractC4254c.m22334p(parcel, 6, c5333v6.f22780r, false);
        AbstractC4254c.m22334p(parcel, 7, c5333v6.f22781s, false);
        AbstractC4254c.m22325g(parcel, 8, c5333v6.f22782t, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        String strM22299f = null;
        Long lM22313t = null;
        Float fM22308o = null;
        String strM22299f2 = null;
        String strM22299f3 = null;
        Double dM22307n = null;
        long jM22312s = 0;
        int iM22311r = 0;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 1:
                    iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 2:
                    strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 3:
                    jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 4:
                    lM22313t = AbstractC4253b.m22313t(parcel, iM22309p);
                    break;
                case 5:
                    fM22308o = AbstractC4253b.m22308o(parcel, iM22309p);
                    break;
                case 6:
                    strM22299f2 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 7:
                    strM22299f3 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 8:
                    dM22307n = AbstractC4253b.m22307n(parcel, iM22309p);
                    break;
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C5333v6(iM22311r, strM22299f, jM22312s, lM22313t, fM22308o, strM22299f2, strM22299f3, dM22307n);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C5333v6[i8];
    }
}
