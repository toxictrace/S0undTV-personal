package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.datepicker.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5434g implements C5428a.c {
    public static final Parcelable.Creator<C5434g> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    private final long f23450n;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5434g createFromParcel(Parcel parcel) {
            return new C5434g(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5434g[] newArray(int i8) {
            return new C5434g[i8];
        }
    }

    /* synthetic */ C5434g(long j8, a aVar) {
        this(j8);
    }

    /* JADX INFO: renamed from: a */
    public static C5434g m26889a(long j8) {
        return new C5434g(j8);
    }

    @Override // com.google.android.material.datepicker.C5428a.c
    /* JADX INFO: renamed from: b */
    public boolean mo26873b(long j8) {
        return j8 >= this.f23450n;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5434g) && this.f23450n == ((C5434g) obj).f23450n;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f23450n)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(this.f23450n);
    }

    private C5434g(long j8) {
        this.f23450n = j8;
    }
}
