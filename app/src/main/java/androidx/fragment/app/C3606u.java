package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC3816m;

/* JADX INFO: renamed from: androidx.fragment.app.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3606u implements Parcelable {
    public static final Parcelable.Creator<C3606u> CREATOR = new a();

    /* JADX INFO: renamed from: A */
    final boolean f15849A;

    /* JADX INFO: renamed from: n */
    final String f15850n;

    /* JADX INFO: renamed from: o */
    final String f15851o;

    /* JADX INFO: renamed from: p */
    final boolean f15852p;

    /* JADX INFO: renamed from: q */
    final int f15853q;

    /* JADX INFO: renamed from: r */
    final int f15854r;

    /* JADX INFO: renamed from: s */
    final String f15855s;

    /* JADX INFO: renamed from: t */
    final boolean f15856t;

    /* JADX INFO: renamed from: u */
    final boolean f15857u;

    /* JADX INFO: renamed from: v */
    final boolean f15858v;

    /* JADX INFO: renamed from: w */
    final boolean f15859w;

    /* JADX INFO: renamed from: x */
    final int f15860x;

    /* JADX INFO: renamed from: y */
    final String f15861y;

    /* JADX INFO: renamed from: z */
    final int f15862z;

    /* JADX INFO: renamed from: androidx.fragment.app.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3606u createFromParcel(Parcel parcel) {
            return new C3606u(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3606u[] newArray(int i8) {
            return new C3606u[i8];
        }
    }

    C3606u(ComponentCallbacksC3594i componentCallbacksC3594i) {
        this.f15850n = componentCallbacksC3594i.getClass().getName();
        this.f15851o = componentCallbacksC3594i.f15703s;
        this.f15852p = componentCallbacksC3594i.f15658B;
        this.f15853q = componentCallbacksC3594i.f15667K;
        this.f15854r = componentCallbacksC3594i.f15668L;
        this.f15855s = componentCallbacksC3594i.f15669M;
        this.f15856t = componentCallbacksC3594i.f15672P;
        this.f15857u = componentCallbacksC3594i.f15710z;
        this.f15858v = componentCallbacksC3594i.f15671O;
        this.f15859w = componentCallbacksC3594i.f15670N;
        this.f15860x = componentCallbacksC3594i.f15688f0.ordinal();
        this.f15861y = componentCallbacksC3594i.f15706v;
        this.f15862z = componentCallbacksC3594i.f15707w;
        this.f15849A = componentCallbacksC3594i.f15680X;
    }

    /* JADX INFO: renamed from: a */
    ComponentCallbacksC3594i m17466a(AbstractC3598m abstractC3598m, ClassLoader classLoader) {
        ComponentCallbacksC3594i componentCallbacksC3594iMo17296a = abstractC3598m.mo17296a(classLoader, this.f15850n);
        componentCallbacksC3594iMo17296a.f15703s = this.f15851o;
        componentCallbacksC3594iMo17296a.f15658B = this.f15852p;
        componentCallbacksC3594iMo17296a.f15660D = true;
        componentCallbacksC3594iMo17296a.f15667K = this.f15853q;
        componentCallbacksC3594iMo17296a.f15668L = this.f15854r;
        componentCallbacksC3594iMo17296a.f15669M = this.f15855s;
        componentCallbacksC3594iMo17296a.f15672P = this.f15856t;
        componentCallbacksC3594iMo17296a.f15710z = this.f15857u;
        componentCallbacksC3594iMo17296a.f15671O = this.f15858v;
        componentCallbacksC3594iMo17296a.f15670N = this.f15859w;
        componentCallbacksC3594iMo17296a.f15688f0 = AbstractC3816m.b.values()[this.f15860x];
        componentCallbacksC3594iMo17296a.f15706v = this.f15861y;
        componentCallbacksC3594iMo17296a.f15707w = this.f15862z;
        componentCallbacksC3594iMo17296a.f15680X = this.f15849A;
        return componentCallbacksC3594iMo17296a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f15850n);
        sb.append(" (");
        sb.append(this.f15851o);
        sb.append(")}:");
        if (this.f15852p) {
            sb.append(" fromLayout");
        }
        if (this.f15854r != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f15854r));
        }
        String str = this.f15855s;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f15855s);
        }
        if (this.f15856t) {
            sb.append(" retainInstance");
        }
        if (this.f15857u) {
            sb.append(" removing");
        }
        if (this.f15858v) {
            sb.append(" detached");
        }
        if (this.f15859w) {
            sb.append(" hidden");
        }
        if (this.f15861y != null) {
            sb.append(" targetWho=");
            sb.append(this.f15861y);
            sb.append(" targetRequestCode=");
            sb.append(this.f15862z);
        }
        if (this.f15849A) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f15850n);
        parcel.writeString(this.f15851o);
        parcel.writeInt(this.f15852p ? 1 : 0);
        parcel.writeInt(this.f15853q);
        parcel.writeInt(this.f15854r);
        parcel.writeString(this.f15855s);
        parcel.writeInt(this.f15856t ? 1 : 0);
        parcel.writeInt(this.f15857u ? 1 : 0);
        parcel.writeInt(this.f15858v ? 1 : 0);
        parcel.writeInt(this.f15859w ? 1 : 0);
        parcel.writeInt(this.f15860x);
        parcel.writeString(this.f15861y);
        parcel.writeInt(this.f15862z);
        parcel.writeInt(this.f15849A ? 1 : 0);
    }

    C3606u(Parcel parcel) {
        this.f15850n = parcel.readString();
        this.f15851o = parcel.readString();
        this.f15852p = parcel.readInt() != 0;
        this.f15853q = parcel.readInt();
        this.f15854r = parcel.readInt();
        this.f15855s = parcel.readString();
        this.f15856t = parcel.readInt() != 0;
        this.f15857u = parcel.readInt() != 0;
        this.f15858v = parcel.readInt() != 0;
        this.f15859w = parcel.readInt() != 0;
        this.f15860x = parcel.readInt();
        this.f15861y = parcel.readString();
        this.f15862z = parcel.readInt();
        this.f15849A = parcel.readInt() != 0;
    }
}
