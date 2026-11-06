package p358m4;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractBinderC4648Q;
import com.google.android.gms.internal.measurement.AbstractC4665S;
import com.google.android.gms.measurement.internal.C5157Z5;

/* JADX INFO: renamed from: m4.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6651i extends AbstractBinderC4648Q implements InterfaceC6652j {
    public AbstractBinderC6651i() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC4648Q
    /* JADX INFO: renamed from: a */
    protected final boolean mo23531a(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 != 2) {
            return false;
        }
        C5157Z5 c5157z5 = (C5157Z5) AbstractC4665S.m23984b(parcel, C5157Z5.CREATOR);
        AbstractC4665S.m23988f(parcel);
        mo25348O(c5157z5);
        return true;
    }
}
