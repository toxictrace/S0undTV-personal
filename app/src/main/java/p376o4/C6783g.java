package p376o4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p322i4.AbstractC6351a;
import p322i4.AbstractC6353c;

/* JADX INFO: renamed from: o4.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6783g extends AbstractC6351a implements IInterface {
    C6783g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    /* JADX INFO: renamed from: c0 */
    public final void m32477c0(C6786j c6786j, InterfaceC6782f interfaceC6782f) {
        Parcel parcelM31369a = m31369a();
        AbstractC6353c.m31375c(parcelM31369a, c6786j);
        AbstractC6353c.m31376d(parcelM31369a, interfaceC6782f);
        m31370h(12, parcelM31369a);
    }
}
