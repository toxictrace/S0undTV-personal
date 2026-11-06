package p277e;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5952f implements Parcelable {

    /* JADX INFO: renamed from: n */
    private final IntentSender f26515n;

    /* JADX INFO: renamed from: o */
    private final Intent f26516o;

    /* JADX INFO: renamed from: p */
    private final int f26517p;

    /* JADX INFO: renamed from: q */
    private final int f26518q;

    /* JADX INFO: renamed from: r */
    public static final c f26514r = new c(null);
    public static final Parcelable.Creator<C5952f> CREATOR = new b();

    /* JADX INFO: renamed from: e.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final IntentSender f26519a;

        /* JADX INFO: renamed from: b */
        private Intent f26520b;

        /* JADX INFO: renamed from: c */
        private int f26521c;

        /* JADX INFO: renamed from: d */
        private int f26522d;

        public a(IntentSender intentSender) {
            AbstractC6232n.m31003e(intentSender, "intentSender");
            this.f26519a = intentSender;
        }

        /* JADX INFO: renamed from: a */
        public final C5952f m29888a() {
            return new C5952f(this.f26519a, this.f26520b, this.f26521c, this.f26522d);
        }

        /* JADX INFO: renamed from: b */
        public final a m29889b(Intent intent) {
            this.f26520b = intent;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m29890c(int i8, int i9) {
            this.f26522d = i8;
            this.f26521c = i9;
            return this;
        }
    }

    /* JADX INFO: renamed from: e.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5952f createFromParcel(Parcel parcel) {
            AbstractC6232n.m31003e(parcel, "inParcel");
            return new C5952f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5952f[] newArray(int i8) {
            return new C5952f[i8];
        }
    }

    /* JADX INFO: renamed from: e.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {
        public /* synthetic */ c(AbstractC6226h abstractC6226h) {
            this();
        }

        private c() {
        }
    }

    public C5952f(IntentSender intentSender, Intent intent, int i8, int i9) {
        AbstractC6232n.m31003e(intentSender, "intentSender");
        this.f26515n = intentSender;
        this.f26516o = intent;
        this.f26517p = i8;
        this.f26518q = i9;
    }

    /* JADX INFO: renamed from: a */
    public final Intent m29884a() {
        return this.f26516o;
    }

    /* JADX INFO: renamed from: c */
    public final int m29885c() {
        return this.f26517p;
    }

    /* JADX INFO: renamed from: d */
    public final int m29886d() {
        return this.f26518q;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final IntentSender m29887e() {
        return this.f26515n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        AbstractC6232n.m31003e(parcel, "dest");
        parcel.writeParcelable(this.f26515n, i8);
        parcel.writeParcelable(this.f26516o, i8);
        parcel.writeInt(this.f26517p);
        parcel.writeInt(this.f26518q);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5952f(Parcel parcel) {
        AbstractC6232n.m31003e(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        AbstractC6232n.m31000b(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
