package p446w1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p001A0.C0003a;
import p010B0.AbstractC0145f;
import p086J4.InterfaceC1306f;

/* JADX INFO: renamed from: w1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7663d {
    /* JADX INFO: renamed from: a */
    public byte[] m35329a(List list, long j8) {
        ArrayList<? extends Parcelable> arrayListM451b = AbstractC0145f.m451b(list, new InterfaceC1306f() { // from class: w1.c
            @Override // p086J4.InterfaceC1306f
            public final Object apply(Object obj) {
                return ((C0003a) obj).m3d();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListM451b);
        bundle.putLong("d", j8);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
