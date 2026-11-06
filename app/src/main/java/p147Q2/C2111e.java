package p147Q2;

import java.io.InputStream;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;

/* JADX INFO: renamed from: Q2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2111e implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final C2107a f9080a;

    public C2111e(C2107a c2107a) {
        this.f9080a = c2107a;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(InputStream inputStream, int i8, int i9, C2256i c2256i) {
        return this.f9080a.m10062a(inputStream, i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(InputStream inputStream, C2256i c2256i) {
        return this.f9080a.m10064c(inputStream, c2256i);
    }
}
