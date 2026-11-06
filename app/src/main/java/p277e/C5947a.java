package p277e;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: e.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5947a implements Parcelable {
    public static final Parcelable.Creator<C5947a> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    private final int f26491n;

    /* JADX INFO: renamed from: o */
    private final Intent f26492o;

    /* JADX INFO: renamed from: e.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5947a createFromParcel(Parcel parcel) {
            return new C5947a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5947a[] newArray(int i8) {
            return new C5947a[i8];
        }
    }

    public C5947a(int i8, Intent intent) {
        this.f26491n = i8;
        this.f26492o = intent;
    }

    /* JADX INFO: renamed from: d */
    public static String m29865d(int i8) {
        if (i8 != -1) {
            return i8 != 0 ? String.valueOf(i8) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    /* JADX INFO: renamed from: a */
    public Intent m29866a() {
        return this.f26492o;
    }

    /* JADX INFO: renamed from: c */
    public int m29867c() {
        return this.f26491n;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + m29865d(this.f26491n) + ", data=" + this.f26492o + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f26491n);
        parcel.writeInt(this.f26492o == null ? 0 : 1);
        Intent intent = this.f26492o;
        if (intent != null) {
            intent.writeToParcel(parcel, i8);
        }
    }

    C5947a(Parcel parcel) {
        this.f26491n = parcel.readInt();
        this.f26492o = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
