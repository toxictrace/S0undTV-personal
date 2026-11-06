package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p239a4.AbstractC3261n;
import p251b4.AbstractC4252a;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5015G extends AbstractC4252a {
    public static final Parcelable.Creator<C5015G> CREATOR = new C5023H();

    /* JADX INFO: renamed from: n */
    public final String f21872n;

    /* JADX INFO: renamed from: o */
    public final C4999E f21873o;

    /* JADX INFO: renamed from: p */
    public final String f21874p;

    /* JADX INFO: renamed from: q */
    public final long f21875q;

    C5015G(C5015G c5015g, long j8) {
        AbstractC3261n.m14643j(c5015g);
        this.f21872n = c5015g.f21872n;
        this.f21873o = c5015g.f21873o;
        this.f21874p = c5015g.f21874p;
        this.f21875q = j8;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f21873o);
        String str = this.f21874p;
        int length = String.valueOf(str).length();
        String str2 = this.f21872n;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(strValueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        C5023H.m25257a(this, parcel, i8);
    }

    public C5015G(String str, C4999E c4999e, String str2, long j8) {
        this.f21872n = str;
        this.f21873o = c4999e;
        this.f21874p = str2;
        this.f21875q = j8;
    }
}
