package p189V;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: V.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2569a implements Parcelable {

    /* JADX INFO: renamed from: n */
    private final Parcelable f10922n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC2569a f10921o = new a();
    public static final Parcelable.Creator<AbstractC2569a> CREATOR = new b();

    /* JADX INFO: renamed from: V.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2569a {
        a() {
            super((a) null);
        }
    }

    /* JADX INFO: renamed from: V.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Parcelable.ClassLoaderCreator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2569a createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC2569a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC2569a.f10921o;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbstractC2569a[] newArray(int i8) {
            return new AbstractC2569a[i8];
        }
    }

    /* synthetic */ AbstractC2569a(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final Parcelable m12162a() {
        return this.f10922n;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable(this.f10922n, i8);
    }

    private AbstractC2569a() {
        this.f10922n = null;
    }

    protected AbstractC2569a(Parcelable parcelable) {
        if (parcelable != null) {
            this.f10922n = parcelable == f10921o ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    protected AbstractC2569a(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f10922n = parcelable == null ? f10921o : parcelable;
    }
}
