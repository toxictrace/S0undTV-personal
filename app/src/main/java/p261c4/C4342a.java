package p261c4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p239a4.C3269r;
import p322i4.AbstractC6351a;
import p322i4.AbstractC6353c;

/* JADX INFO: renamed from: c4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4342a extends AbstractC6351a implements IInterface {
    C4342a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    /* JADX INFO: renamed from: c0 */
    public final void m22771c0(C3269r c3269r) {
        Parcel parcelM31369a = m31369a();
        AbstractC6353c.m31375c(parcelM31369a, c3269r);
        m31371i(1, parcelM31369a);
    }
}
