package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4604L0 extends AbstractC4252a {
    public static final Parcelable.Creator<C4604L0> CREATOR = new C4613M0();

    /* JADX INFO: renamed from: n */
    public final int f21013n;

    /* JADX INFO: renamed from: o */
    public final String f21014o;

    /* JADX INFO: renamed from: p */
    public final Intent f21015p;

    public C4604L0(int i8, String str, Intent intent) {
        this.f21013n = i8;
        this.f21014o = str;
        this.f21015p = intent;
    }

    /* JADX INFO: renamed from: d */
    public static C4604L0 m23760d(Activity activity) {
        return new C4604L0(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4604L0)) {
            return false;
        }
        C4604L0 c4604l0 = (C4604L0) obj;
        return this.f21013n == c4604l0.f21013n && Objects.equals(this.f21014o, c4604l0.f21014o) && Objects.equals(this.f21015p, c4604l0.f21015p);
    }

    public final int hashCode() {
        return this.f21013n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int i9 = this.f21013n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, i9);
        AbstractC4254c.m22334p(parcel, 2, this.f21014o, false);
        AbstractC4254c.m22333o(parcel, 3, this.f21015p, i8, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
