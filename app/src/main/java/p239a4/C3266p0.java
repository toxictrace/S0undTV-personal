package p239a4;

import android.os.IBinder;
import android.os.Parcel;
import p292f4.InterfaceC6071a;
import p331j4.AbstractC6475a;

/* JADX INFO: renamed from: a4.p0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3266p0 extends AbstractC6475a implements InterfaceC3221L {
    C3266p0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // p239a4.InterfaceC3221L
    /* JADX INFO: renamed from: b */
    public final int mo13312b() {
        Parcel parcelM31766a = m31766a(2, m31767h());
        int i8 = parcelM31766a.readInt();
        parcelM31766a.recycle();
        return i8;
    }

    @Override // p239a4.InterfaceC3221L
    /* JADX INFO: renamed from: d */
    public final InterfaceC6071a mo13314d() {
        Parcel parcelM31766a = m31766a(1, m31767h());
        InterfaceC6071a interfaceC6071aM30587h = InterfaceC6071a.a.m30587h(parcelM31766a.readStrongBinder());
        parcelM31766a.recycle();
        return interfaceC6071aM30587h;
    }
}
