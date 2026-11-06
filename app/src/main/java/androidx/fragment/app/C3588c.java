package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3588c implements Parcelable {
    public static final Parcelable.Creator<C3588c> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    final List f15605n;

    /* JADX INFO: renamed from: o */
    final List f15606o;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3588c createFromParcel(Parcel parcel) {
            return new C3588c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3588c[] newArray(int i8) {
            return new C3588c[i8];
        }
    }

    C3588c(Parcel parcel) {
        this.f15605n = parcel.createStringArrayList();
        this.f15606o = parcel.createTypedArrayList(C3587b.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeStringList(this.f15605n);
        parcel.writeTypedList(this.f15606o);
    }
}
