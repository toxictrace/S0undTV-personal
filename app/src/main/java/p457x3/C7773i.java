package p457x3;

import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: x3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7773i extends AbstractC7770f implements Parcelable {

    /* JADX INFO: renamed from: q */
    private float f33699q;

    /* JADX INFO: renamed from: r */
    public static final b f33698r = new b(null);
    public static final Parcelable.Creator<C7773i> CREATOR = new a();

    /* JADX INFO: renamed from: x3.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7773i createFromParcel(Parcel parcel) {
            AbstractC6232n.m31003e(parcel, "source");
            return new C7773i(parcel.readFloat(), parcel.readFloat(), null, parcel.readInt() == 1 ? parcel.readParcelable(Object.class.getClassLoader()) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7773i[] newArray(int i8) {
            return new C7773i[i8];
        }
    }

    /* JADX INFO: renamed from: x3.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    public C7773i(float f9, float f10, Drawable drawable, Object obj) {
        super(f10, drawable, obj);
        this.f33699q = f9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final float m36072e() {
        return this.f33699q;
    }

    public String toString() {
        return "Entry, x: " + this.f33699q + " y: " + m36040d();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        AbstractC6232n.m31003e(parcel, "dest");
        parcel.writeFloat(this.f33699q);
        parcel.writeFloat(m36040d());
        Object objM36038a = m36038a();
        if (objM36038a == null) {
            parcel.writeInt(0);
        } else {
            if (!(objM36038a instanceof Parcelable)) {
                throw new ParcelFormatException("Cannot parcel an Entry with non-parcelable data");
            }
            parcel.writeInt(1);
            parcel.writeParcelable((Parcelable) objM36038a, i8);
        }
    }
}
