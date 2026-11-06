package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p239a4.AbstractC3261n;
import p251b4.AbstractC4252a;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5333v6 extends AbstractC4252a {
    public static final Parcelable.Creator<C5333v6> CREATOR = new C5341w6();

    /* JADX INFO: renamed from: n */
    public final int f22776n;

    /* JADX INFO: renamed from: o */
    public final String f22777o;

    /* JADX INFO: renamed from: p */
    public final long f22778p;

    /* JADX INFO: renamed from: q */
    public final Long f22779q;

    /* JADX INFO: renamed from: r */
    public final String f22780r;

    /* JADX INFO: renamed from: s */
    public final String f22781s;

    /* JADX INFO: renamed from: t */
    public final Double f22782t;

    C5333v6(int i8, String str, long j8, Long l8, Float f9, String str2, String str3, Double d9) {
        this.f22776n = i8;
        this.f22777o = str;
        this.f22778p = j8;
        this.f22779q = l8;
        this.f22782t = i8 == 1 ? f9 != null ? Double.valueOf(f9.doubleValue()) : null : d9;
        this.f22780r = str2;
        this.f22781s = str3;
    }

    /* JADX INFO: renamed from: d */
    public final Object m25843d() {
        Long l8 = this.f22779q;
        if (l8 != null) {
            return l8;
        }
        Double d9 = this.f22782t;
        if (d9 != null) {
            return d9;
        }
        String str = this.f22780r;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        C5341w6.m25984a(this, parcel, i8);
    }

    C5333v6(C5349x6 c5349x6) {
        this(c5349x6.f22883c, c5349x6.f22884d, c5349x6.f22885e, c5349x6.f22882b);
    }

    C5333v6(String str, long j8, Object obj, String str2) {
        AbstractC3261n.m14637d(str);
        this.f22776n = 2;
        this.f22777o = str;
        this.f22778p = j8;
        this.f22781s = str2;
        if (obj == null) {
            this.f22779q = null;
            this.f22782t = null;
            this.f22780r = null;
            return;
        }
        if (obj instanceof Long) {
            this.f22779q = (Long) obj;
            this.f22782t = null;
            this.f22780r = null;
        } else if (obj instanceof String) {
            this.f22779q = null;
            this.f22782t = null;
            this.f22780r = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f22779q = null;
                this.f22782t = (Double) obj;
                this.f22780r = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
