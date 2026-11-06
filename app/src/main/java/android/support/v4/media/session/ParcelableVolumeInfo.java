package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@Deprecated
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new C3303a();

    /* JADX INFO: renamed from: n */
    public int f13321n;

    /* JADX INFO: renamed from: o */
    public int f13322o;

    /* JADX INFO: renamed from: p */
    public int f13323p;

    /* JADX INFO: renamed from: q */
    public int f13324q;

    /* JADX INFO: renamed from: r */
    public int f13325r;

    /* JADX INFO: renamed from: android.support.v4.media.session.ParcelableVolumeInfo$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3303a implements Parcelable.Creator {
        C3303a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableVolumeInfo[] newArray(int i8) {
            return new ParcelableVolumeInfo[i8];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f13321n = parcel.readInt();
        this.f13323p = parcel.readInt();
        this.f13324q = parcel.readInt();
        this.f13325r = parcel.readInt();
        this.f13322o = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f13321n);
        parcel.writeInt(this.f13323p);
        parcel.writeInt(this.f13324q);
        parcel.writeInt(this.f13325r);
        parcel.writeInt(this.f13322o);
    }
}
