package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: renamed from: com.google.android.material.datepicker.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5442o implements Comparable, Parcelable {
    public static final Parcelable.Creator<C5442o> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    private final Calendar f23539n;

    /* JADX INFO: renamed from: o */
    final int f23540o;

    /* JADX INFO: renamed from: p */
    final int f23541p;

    /* JADX INFO: renamed from: q */
    final int f23542q;

    /* JADX INFO: renamed from: r */
    final int f23543r;

    /* JADX INFO: renamed from: s */
    final long f23544s;

    /* JADX INFO: renamed from: t */
    private String f23545t;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5442o createFromParcel(Parcel parcel) {
            return C5442o.m26948j(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5442o[] newArray(int i8) {
            return new C5442o[i8];
        }
    }

    private C5442o(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM26832c = AbstractC5425B.m26832c(calendar);
        this.f23539n = calendarM26832c;
        this.f23540o = calendarM26832c.get(2);
        this.f23541p = calendarM26832c.get(1);
        this.f23542q = calendarM26832c.getMaximum(7);
        this.f23543r = calendarM26832c.getActualMaximum(5);
        this.f23544s = calendarM26832c.getTimeInMillis();
    }

    /* JADX INFO: renamed from: j */
    static C5442o m26948j(int i8, int i9) {
        Calendar calendarM26840k = AbstractC5425B.m26840k();
        calendarM26840k.set(1, i8);
        calendarM26840k.set(2, i9);
        return new C5442o(calendarM26840k);
    }

    /* JADX INFO: renamed from: k */
    static C5442o m26949k(long j8) {
        Calendar calendarM26840k = AbstractC5425B.m26840k();
        calendarM26840k.setTimeInMillis(j8);
        return new C5442o(calendarM26840k);
    }

    /* JADX INFO: renamed from: m */
    static C5442o m26950m() {
        return new C5442o(AbstractC5425B.m26838i());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5442o)) {
            return false;
        }
        C5442o c5442o = (C5442o) obj;
        return this.f23540o == c5442o.f23540o && this.f23541p == c5442o.f23541p;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f23540o), Integer.valueOf(this.f23541p)});
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(C5442o c5442o) {
        return this.f23539n.compareTo(c5442o.f23539n);
    }

    /* JADX INFO: renamed from: n */
    int m26952n(int i8) {
        int i9 = this.f23539n.get(7);
        if (i8 <= 0) {
            i8 = this.f23539n.getFirstDayOfWeek();
        }
        int i10 = i9 - i8;
        return i10 < 0 ? i10 + this.f23542q : i10;
    }

    /* JADX INFO: renamed from: o */
    long m26953o(int i8) {
        Calendar calendarM26832c = AbstractC5425B.m26832c(this.f23539n);
        calendarM26832c.set(5, i8);
        return calendarM26832c.getTimeInMillis();
    }

    /* JADX INFO: renamed from: p */
    int m26954p(long j8) {
        Calendar calendarM26832c = AbstractC5425B.m26832c(this.f23539n);
        calendarM26832c.setTimeInMillis(j8);
        return calendarM26832c.get(5);
    }

    /* JADX INFO: renamed from: q */
    String m26955q() {
        if (this.f23545t == null) {
            this.f23545t = AbstractC5433f.m26885f(this.f23539n.getTimeInMillis());
        }
        return this.f23545t;
    }

    /* JADX INFO: renamed from: r */
    long m26956r() {
        return this.f23539n.getTimeInMillis();
    }

    /* JADX INFO: renamed from: s */
    C5442o m26957s(int i8) {
        Calendar calendarM26832c = AbstractC5425B.m26832c(this.f23539n);
        calendarM26832c.add(2, i8);
        return new C5442o(calendarM26832c);
    }

    /* JADX INFO: renamed from: t */
    int m26958t(C5442o c5442o) {
        if (this.f23539n instanceof GregorianCalendar) {
            return ((c5442o.f23541p - this.f23541p) * 12) + (c5442o.f23540o - this.f23540o);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f23541p);
        parcel.writeInt(this.f23540o);
    }
}
