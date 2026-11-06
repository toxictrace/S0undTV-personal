package p147Q2;

import java.io.InputStream;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;

/* JADX INFO: renamed from: Q2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2112f implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final C2118l f9081a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2529b f9082b;

    public C2112f(C2118l c2118l, InterfaceC2529b interfaceC2529b) {
        this.f9081a = c2118l;
        this.f9082b = interfaceC2529b;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(InputStream inputStream, int i8, int i9, C2256i c2256i) {
        return this.f9081a.m10113d(inputStream, i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(InputStream inputStream, C2256i c2256i) {
        return this.f9081a.m10115l(inputStream, c2256i);
    }
}
