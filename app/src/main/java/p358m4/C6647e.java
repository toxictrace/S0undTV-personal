package p358m4;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractC4639P;
import java.util.List;

/* JADX INFO: renamed from: m4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6647e extends AbstractC4639P implements InterfaceC6649g {
    C6647e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // p358m4.InterfaceC6649g
    /* JADX INFO: renamed from: S */
    public final void mo25305S(List list) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeTypedList(list);
        m23915c0(2, parcelM23916h);
    }
}
