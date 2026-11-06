package p312h4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: h4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6264d extends AbstractC6261a implements InterfaceC6266f {
    C6264d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // p312h4.InterfaceC6266f
    /* JADX INFO: renamed from: b */
    public final String mo31120b() {
        Parcel parcelM31117h = m31117h(1, m31116a());
        String string = parcelM31117h.readString();
        parcelM31117h.recycle();
        return string;
    }

    @Override // p312h4.InterfaceC6266f
    /* JADX INFO: renamed from: q */
    public final boolean mo31121q(boolean z8) {
        Parcel parcelM31116a = m31116a();
        AbstractC6263c.m31118a(parcelM31116a, true);
        Parcel parcelM31117h = m31117h(2, parcelM31116a);
        boolean zM31119b = AbstractC6263c.m31119b(parcelM31117h);
        parcelM31117h.recycle();
        return zM31119b;
    }
}
