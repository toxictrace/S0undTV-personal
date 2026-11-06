package p238a3;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;

/* JADX INFO: renamed from: a3.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3174Z implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final C3205v f12989a;

    public C3174Z(C3205v c3205v) {
        this.f12989a = c3205v;
    }

    /* JADX INFO: renamed from: e */
    private boolean m14352e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(ParcelFileDescriptor parcelFileDescriptor, int i8, int i9, C2256i c2256i) {
        return this.f12989a.m14481e(parcelFileDescriptor, i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(ParcelFileDescriptor parcelFileDescriptor, C2256i c2256i) {
        return m14352e(parcelFileDescriptor) && this.f12989a.m14484o(parcelFileDescriptor);
    }
}
