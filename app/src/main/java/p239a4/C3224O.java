package p239a4;

import android.os.IBinder;
import android.os.Parcel;
import p211X3.C2824F;
import p211X3.C2826H;
import p211X3.C2828J;
import p292f4.InterfaceC6071a;
import p331j4.AbstractC6475a;
import p331j4.AbstractC6479e;

/* JADX INFO: renamed from: a4.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3224O extends AbstractC6475a implements InterfaceC3226Q {
    C3224O(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // p239a4.InterfaceC3226Q
    /* JADX INFO: renamed from: A */
    public final boolean mo14508A(C2828J c2828j, InterfaceC6071a interfaceC6071a) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31771c(parcelM31767h, c2828j);
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        Parcel parcelM31766a = m31766a(5, parcelM31767h);
        boolean zM31773e = AbstractC6479e.m31773e(parcelM31766a);
        parcelM31766a.recycle();
        return zM31773e;
    }

    @Override // p239a4.InterfaceC3226Q
    /* JADX INFO: renamed from: C */
    public final C2826H mo14509C(C2824F c2824f) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31771c(parcelM31767h, c2824f);
        Parcel parcelM31766a = m31766a(8, parcelM31767h);
        C2826H c2826h = (C2826H) AbstractC6479e.m31769a(parcelM31766a, C2826H.CREATOR);
        parcelM31766a.recycle();
        return c2826h;
    }

    @Override // p239a4.InterfaceC3226Q
    /* JADX INFO: renamed from: g */
    public final boolean mo14510g() {
        Parcel parcelM31766a = m31766a(7, m31767h());
        boolean zM31773e = AbstractC6479e.m31773e(parcelM31766a);
        parcelM31766a.recycle();
        return zM31773e;
    }

    @Override // p239a4.InterfaceC3226Q
    /* JADX INFO: renamed from: n */
    public final C2826H mo14511n(C2824F c2824f) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31771c(parcelM31767h, c2824f);
        Parcel parcelM31766a = m31766a(6, parcelM31767h);
        C2826H c2826h = (C2826H) AbstractC6479e.m31769a(parcelM31766a, C2826H.CREATOR);
        parcelM31766a.recycle();
        return c2826h;
    }
}
