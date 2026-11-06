package p358m4;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractC4639P;
import com.google.android.gms.internal.measurement.AbstractC4665S;
import com.google.android.gms.measurement.internal.C5157Z5;

/* JADX INFO: renamed from: m4.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6650h extends AbstractC4639P implements InterfaceC6652j {
    C6650h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // p358m4.InterfaceC6652j
    /* JADX INFO: renamed from: O */
    public final void mo25348O(C5157Z5 c5157z5) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c5157z5);
        m23915c0(2, parcelM23916h);
    }
}
