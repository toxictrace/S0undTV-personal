package p463y0;

import android.os.Parcel;
import android.os.Parcelable;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: y0.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7855M implements Comparable, Parcelable {
    public static final Parcelable.Creator<C7855M> CREATOR = new a();

    /* JADX INFO: renamed from: q */
    private static final String f34482q = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: r */
    private static final String f34483r = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: s */
    private static final String f34484s = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: n */
    public final int f34485n;

    /* JADX INFO: renamed from: o */
    public final int f34486o;

    /* JADX INFO: renamed from: p */
    public final int f34487p;

    /* JADX INFO: renamed from: y0.M$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7855M createFromParcel(Parcel parcel) {
            return new C7855M(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7855M[] newArray(int i8) {
            return new C7855M[i8];
        }
    }

    C7855M(Parcel parcel) {
        this.f34485n = parcel.readInt();
        this.f34486o = parcel.readInt();
        this.f34487p = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7855M.class == obj.getClass()) {
            C7855M c7855m = (C7855M) obj;
            if (this.f34485n == c7855m.f34485n && this.f34486o == c7855m.f34486o && this.f34487p == c7855m.f34487p) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f34485n * 31) + this.f34486o) * 31) + this.f34487p;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7855M c7855m) {
        int i8 = this.f34485n - c7855m.f34485n;
        if (i8 != 0) {
            return i8;
        }
        int i9 = this.f34486o - c7855m.f34486o;
        return i9 == 0 ? this.f34487p - c7855m.f34487p : i9;
    }

    public String toString() {
        return this.f34485n + "." + this.f34486o + "." + this.f34487p;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f34485n);
        parcel.writeInt(this.f34486o);
        parcel.writeInt(this.f34487p);
    }
}
