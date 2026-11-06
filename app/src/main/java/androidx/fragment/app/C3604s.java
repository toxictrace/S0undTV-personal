package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3604s implements Parcelable {
    public static final Parcelable.Creator<C3604s> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    ArrayList f15833n;

    /* JADX INFO: renamed from: o */
    ArrayList f15834o;

    /* JADX INFO: renamed from: p */
    C3587b[] f15835p;

    /* JADX INFO: renamed from: q */
    int f15836q;

    /* JADX INFO: renamed from: r */
    String f15837r;

    /* JADX INFO: renamed from: s */
    ArrayList f15838s;

    /* JADX INFO: renamed from: t */
    ArrayList f15839t;

    /* JADX INFO: renamed from: u */
    ArrayList f15840u;

    /* JADX INFO: renamed from: androidx.fragment.app.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3604s createFromParcel(Parcel parcel) {
            return new C3604s(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3604s[] newArray(int i8) {
            return new C3604s[i8];
        }
    }

    public C3604s() {
        this.f15837r = null;
        this.f15838s = new ArrayList();
        this.f15839t = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeStringList(this.f15833n);
        parcel.writeStringList(this.f15834o);
        parcel.writeTypedArray(this.f15835p, i8);
        parcel.writeInt(this.f15836q);
        parcel.writeString(this.f15837r);
        parcel.writeStringList(this.f15838s);
        parcel.writeTypedList(this.f15839t);
        parcel.writeTypedList(this.f15840u);
    }

    public C3604s(Parcel parcel) {
        this.f15837r = null;
        this.f15838s = new ArrayList();
        this.f15839t = new ArrayList();
        this.f15833n = parcel.createStringArrayList();
        this.f15834o = parcel.createStringArrayList();
        this.f15835p = (C3587b[]) parcel.createTypedArray(C3587b.CREATOR);
        this.f15836q = parcel.readInt();
        this.f15837r = parcel.readString();
        this.f15838s = parcel.createStringArrayList();
        this.f15839t = parcel.createTypedArrayList(C3588c.CREATOR);
        this.f15840u = parcel.createTypedArrayList(AbstractC3602q.l.CREATOR);
    }
}
