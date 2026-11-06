package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p126O.AbstractC1765c;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5428a implements Parcelable {
    public static final Parcelable.Creator<C5428a> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    private final C5442o f23422n;

    /* JADX INFO: renamed from: o */
    private final C5442o f23423o;

    /* JADX INFO: renamed from: p */
    private final c f23424p;

    /* JADX INFO: renamed from: q */
    private C5442o f23425q;

    /* JADX INFO: renamed from: r */
    private final int f23426r;

    /* JADX INFO: renamed from: s */
    private final int f23427s;

    /* JADX INFO: renamed from: t */
    private final int f23428t;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5428a createFromParcel(Parcel parcel) {
            return new C5428a((C5442o) parcel.readParcelable(C5442o.class.getClassLoader()), (C5442o) parcel.readParcelable(C5442o.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (C5442o) parcel.readParcelable(C5442o.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5428a[] newArray(int i8) {
            return new C5428a[i8];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: f */
        static final long f23429f = AbstractC5425B.m26830a(C5442o.m26948j(1900, 0).f23544s);

        /* JADX INFO: renamed from: g */
        static final long f23430g = AbstractC5425B.m26830a(C5442o.m26948j(2100, 11).f23544s);

        /* JADX INFO: renamed from: a */
        private long f23431a;

        /* JADX INFO: renamed from: b */
        private long f23432b;

        /* JADX INFO: renamed from: c */
        private Long f23433c;

        /* JADX INFO: renamed from: d */
        private int f23434d;

        /* JADX INFO: renamed from: e */
        private c f23435e;

        b(C5428a c5428a) {
            this.f23431a = f23429f;
            this.f23432b = f23430g;
            this.f23435e = C5434g.m26889a(Long.MIN_VALUE);
            this.f23431a = c5428a.f23422n.f23544s;
            this.f23432b = c5428a.f23423o.f23544s;
            this.f23433c = Long.valueOf(c5428a.f23425q.f23544s);
            this.f23434d = c5428a.f23426r;
            this.f23435e = c5428a.f23424p;
        }

        /* JADX INFO: renamed from: a */
        public C5428a m26871a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f23435e);
            C5442o c5442oM26949k = C5442o.m26949k(this.f23431a);
            C5442o c5442oM26949k2 = C5442o.m26949k(this.f23432b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l8 = this.f23433c;
            return new C5428a(c5442oM26949k, c5442oM26949k2, cVar, l8 == null ? null : C5442o.m26949k(l8.longValue()), this.f23434d, null);
        }

        /* JADX INFO: renamed from: b */
        public b m26872b(long j8) {
            this.f23433c = Long.valueOf(j8);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c extends Parcelable {
        /* JADX INFO: renamed from: b */
        boolean mo26873b(long j8);
    }

    /* synthetic */ C5428a(C5442o c5442o, C5442o c5442o2, c cVar, C5442o c5442o3, int i8, a aVar) {
        this(c5442o, c5442o2, cVar, c5442o3, i8);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5428a)) {
            return false;
        }
        C5428a c5428a = (C5428a) obj;
        return this.f23422n.equals(c5428a.f23422n) && this.f23423o.equals(c5428a.f23423o) && AbstractC1765c.m8430a(this.f23425q, c5428a.f23425q) && this.f23426r == c5428a.f23426r && this.f23424p.equals(c5428a.f23424p);
    }

    /* JADX INFO: renamed from: h */
    public c m26862h() {
        return this.f23424p;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23422n, this.f23423o, this.f23425q, Integer.valueOf(this.f23426r), this.f23424p});
    }

    /* JADX INFO: renamed from: i */
    C5442o m26863i() {
        return this.f23423o;
    }

    /* JADX INFO: renamed from: j */
    int m26864j() {
        return this.f23426r;
    }

    /* JADX INFO: renamed from: k */
    int m26865k() {
        return this.f23428t;
    }

    /* JADX INFO: renamed from: l */
    C5442o m26866l() {
        return this.f23425q;
    }

    /* JADX INFO: renamed from: m */
    C5442o m26867m() {
        return this.f23422n;
    }

    /* JADX INFO: renamed from: n */
    int m26868n() {
        return this.f23427s;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable(this.f23422n, 0);
        parcel.writeParcelable(this.f23423o, 0);
        parcel.writeParcelable(this.f23425q, 0);
        parcel.writeParcelable(this.f23424p, 0);
        parcel.writeInt(this.f23426r);
    }

    private C5428a(C5442o c5442o, C5442o c5442o2, c cVar, C5442o c5442o3, int i8) {
        Objects.requireNonNull(c5442o, "start cannot be null");
        Objects.requireNonNull(c5442o2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f23422n = c5442o;
        this.f23423o = c5442o2;
        this.f23425q = c5442o3;
        this.f23426r = i8;
        this.f23424p = cVar;
        if (c5442o3 != null && c5442o.compareTo(c5442o3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (c5442o3 != null && c5442o3.compareTo(c5442o2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i8 < 0 || i8 > AbstractC5425B.m26840k().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f23428t = c5442o.m26958t(c5442o2) + 1;
        this.f23427s = (c5442o2.f23541p - c5442o.f23541p) + 1;
    }
}
