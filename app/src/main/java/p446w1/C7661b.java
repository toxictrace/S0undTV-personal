package p446w1;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import p001A0.C0003a;
import p010B0.AbstractC0145f;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;

/* JADX INFO: renamed from: w1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7661b {
    /* JADX INFO: renamed from: a */
    public C7664e m35328a(long j8, byte[] bArr, int i8, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i8, i9);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new C7664e(AbstractC0145f.m450a(new InterfaceC1306f() { // from class: w1.a
            @Override // p086J4.InterfaceC1306f
            public final Object apply(Object obj) {
                return C0003a.m0b((Bundle) obj);
            }
        }, (ArrayList) AbstractC1315o.m5662p(bundle.getParcelableArrayList("c"))), j8, bundle.getLong("d"));
    }
}
