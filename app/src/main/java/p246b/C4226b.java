package p246b;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: b.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4226b implements Parcelable {
    public static final Parcelable.Creator<C4226b> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    final boolean f19823n = false;

    /* JADX INFO: renamed from: o */
    final Handler f19824o = null;

    /* JADX INFO: renamed from: p */
    InterfaceC4225a f19825p;

    /* JADX INFO: renamed from: b.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4226b createFromParcel(Parcel parcel) {
            return new C4226b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4226b[] newArray(int i8) {
            return new C4226b[i8];
        }
    }

    /* JADX INFO: renamed from: b.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends InterfaceC4225a.a {
        b() {
        }

        @Override // p246b.InterfaceC4225a
        /* JADX INFO: renamed from: b0 */
        public void mo22200b0(int i8, Bundle bundle) {
            C4226b c4226b = C4226b.this;
            Handler handler = c4226b.f19824o;
            if (handler != null) {
                handler.post(c4226b.new c(i8, bundle));
            } else {
                c4226b.mo14731a(i8, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: b.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Runnable {

        /* JADX INFO: renamed from: n */
        final int f19827n;

        /* JADX INFO: renamed from: o */
        final Bundle f19828o;

        c(int i8, Bundle bundle) {
            this.f19827n = i8;
            this.f19828o = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4226b.this.mo14731a(this.f19827n, this.f19828o);
        }
    }

    C4226b(Parcel parcel) {
        this.f19825p = InterfaceC4225a.a.m22201a(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        synchronized (this) {
            try {
                if (this.f19825p == null) {
                    this.f19825p = new b();
                }
                parcel.writeStrongBinder(this.f19825p.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected void mo14731a(int i8, Bundle bundle) {
    }
}
