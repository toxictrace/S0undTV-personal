package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.timepicker.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5561e implements Parcelable {
    public static final Parcelable.Creator<C5561e> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    final int f24112n;

    /* JADX INFO: renamed from: o */
    int f24113o;

    /* JADX INFO: renamed from: p */
    int f24114p;

    /* JADX INFO: renamed from: q */
    int f24115q;

    /* JADX INFO: renamed from: r */
    int f24116r;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5561e createFromParcel(Parcel parcel) {
            return new C5561e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5561e[] newArray(int i8) {
            return new C5561e[i8];
        }
    }

    public C5561e(int i8, int i9, int i10, int i11) {
        this.f24113o = i8;
        this.f24114p = i9;
        this.f24115q = i10;
        this.f24112n = i11;
        this.f24116r = m27725d(i8);
    }

    /* JADX INFO: renamed from: a */
    public static String m27723a(Resources resources, CharSequence charSequence) {
        return m27724c(resources, charSequence, "%02d");
    }

    /* JADX INFO: renamed from: c */
    public static String m27724c(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m27725d(int i8) {
        return i8 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5561e)) {
            return false;
        }
        C5561e c5561e = (C5561e) obj;
        return this.f24113o == c5561e.f24113o && this.f24114p == c5561e.f24114p && this.f24112n == c5561e.f24112n && this.f24115q == c5561e.f24115q;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f24112n), Integer.valueOf(this.f24113o), Integer.valueOf(this.f24114p), Integer.valueOf(this.f24115q)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f24113o);
        parcel.writeInt(this.f24114p);
        parcel.writeInt(this.f24115q);
        parcel.writeInt(this.f24112n);
    }

    protected C5561e(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
