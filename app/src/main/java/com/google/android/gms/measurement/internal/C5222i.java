package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p239a4.AbstractC3261n;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5222i extends AbstractC4252a {
    public static final Parcelable.Creator<C5222i> CREATOR = new C5230j();

    /* JADX INFO: renamed from: n */
    public String f22459n;

    /* JADX INFO: renamed from: o */
    public String f22460o;

    /* JADX INFO: renamed from: p */
    public C5333v6 f22461p;

    /* JADX INFO: renamed from: q */
    public long f22462q;

    /* JADX INFO: renamed from: r */
    public boolean f22463r;

    /* JADX INFO: renamed from: s */
    public String f22464s;

    /* JADX INFO: renamed from: t */
    public final C5015G f22465t;

    /* JADX INFO: renamed from: u */
    public long f22466u;

    /* JADX INFO: renamed from: v */
    public C5015G f22467v;

    /* JADX INFO: renamed from: w */
    public final long f22468w;

    /* JADX INFO: renamed from: x */
    public final C5015G f22469x;

    C5222i(C5222i c5222i) {
        AbstractC3261n.m14643j(c5222i);
        this.f22459n = c5222i.f22459n;
        this.f22460o = c5222i.f22460o;
        this.f22461p = c5222i.f22461p;
        this.f22462q = c5222i.f22462q;
        this.f22463r = c5222i.f22463r;
        this.f22464s = c5222i.f22464s;
        this.f22465t = c5222i.f22465t;
        this.f22466u = c5222i.f22466u;
        this.f22467v = c5222i.f22467v;
        this.f22468w = c5222i.f22468w;
        this.f22469x = c5222i.f22469x;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22334p(parcel, 2, this.f22459n, false);
        AbstractC4254c.m22334p(parcel, 3, this.f22460o, false);
        AbstractC4254c.m22333o(parcel, 4, this.f22461p, i8, false);
        AbstractC4254c.m22331m(parcel, 5, this.f22462q);
        AbstractC4254c.m22321c(parcel, 6, this.f22463r);
        AbstractC4254c.m22334p(parcel, 7, this.f22464s, false);
        AbstractC4254c.m22333o(parcel, 8, this.f22465t, i8, false);
        AbstractC4254c.m22331m(parcel, 9, this.f22466u);
        AbstractC4254c.m22333o(parcel, 10, this.f22467v, i8, false);
        AbstractC4254c.m22331m(parcel, 11, this.f22468w);
        AbstractC4254c.m22333o(parcel, 12, this.f22469x, i8, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    C5222i(String str, String str2, C5333v6 c5333v6, long j8, boolean z8, String str3, C5015G c5015g, long j9, C5015G c5015g2, long j10, C5015G c5015g3) {
        this.f22459n = str;
        this.f22460o = str2;
        this.f22461p = c5333v6;
        this.f22462q = j8;
        this.f22463r = z8;
        this.f22464s = str3;
        this.f22465t = c5015g;
        this.f22466u = j9;
        this.f22467v = c5015g2;
        this.f22468w = j10;
        this.f22469x = c5015g3;
    }
}
