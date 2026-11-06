package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC4541E0 extends AbstractBinderC4648Q implements InterfaceC4559G0 {
    public AbstractBinderC4541E0() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC4648Q
    /* JADX INFO: renamed from: a */
    protected final boolean mo23531a(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 == 1) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            Bundle bundle = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
            long j8 = parcel.readLong();
            AbstractC4665S.m23988f(parcel);
            mo23575k(string, string2, bundle, j8);
            parcel2.writeNoException();
        } else {
            if (i8 != 2) {
                return false;
            }
            int iMo23574e = mo23574e();
            parcel2.writeNoException();
            parcel2.writeInt(iMo23574e);
        }
        return true;
    }
}
