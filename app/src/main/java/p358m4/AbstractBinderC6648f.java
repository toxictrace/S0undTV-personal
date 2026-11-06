package p358m4;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractBinderC4648Q;
import com.google.android.gms.internal.measurement.AbstractC4665S;
import com.google.android.gms.measurement.internal.C5108S5;
import java.util.ArrayList;

/* JADX INFO: renamed from: m4.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6648f extends AbstractBinderC4648Q implements InterfaceC6649g {
    public AbstractBinderC6648f() {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC4648Q
    /* JADX INFO: renamed from: a */
    protected final boolean mo23531a(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 != 2) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(C5108S5.CREATOR);
        AbstractC4665S.m23988f(parcel);
        mo25305S(arrayListCreateTypedArrayList);
        return true;
    }
}
