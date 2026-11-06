package p211X3;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;
import p292f4.BinderC6072b;
import p292f4.InterfaceC6071a;

/* JADX INFO: renamed from: X3.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2824F extends AbstractC4252a {
    public static final Parcelable.Creator<C2824F> CREATOR = new C2825G();

    /* JADX INFO: renamed from: n */
    private final String f11849n;

    /* JADX INFO: renamed from: o */
    private final boolean f11850o;

    /* JADX INFO: renamed from: p */
    private final boolean f11851p;

    /* JADX INFO: renamed from: q */
    private final Context f11852q;

    /* JADX INFO: renamed from: r */
    private final boolean f11853r;

    /* JADX INFO: renamed from: s */
    private final boolean f11854s;

    C2824F(String str, boolean z8, boolean z9, IBinder iBinder, boolean z10, boolean z11) {
        this.f11849n = str;
        this.f11850o = z8;
        this.f11851p = z9;
        this.f11852q = (Context) BinderC6072b.m30589i(InterfaceC6071a.a.m30587h(iBinder));
        this.f11853r = z10;
        this.f11854s = z11;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, f4.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        String str = this.f11849n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22334p(parcel, 1, str, false);
        AbstractC4254c.m22321c(parcel, 2, this.f11850o);
        AbstractC4254c.m22321c(parcel, 3, this.f11851p);
        AbstractC4254c.m22327i(parcel, 4, BinderC6072b.m30588c0(this.f11852q), false);
        AbstractC4254c.m22321c(parcel, 5, this.f11853r);
        AbstractC4254c.m22321c(parcel, 6, this.f11854s);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
