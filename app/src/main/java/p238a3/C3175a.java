package p238a3;

import android.content.res.Resources;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: a3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3175a implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2258k f12990a;

    /* JADX INFO: renamed from: b */
    private final Resources f12991b;

    public C3175a(Resources resources, InterfaceC2258k interfaceC2258k) {
        this.f12991b = (Resources) AbstractC6725k.m32302e(resources);
        this.f12990a = (InterfaceC2258k) AbstractC6725k.m32302e(interfaceC2258k);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: a */
    public boolean mo10066a(Object obj, C2256i c2256i) {
        return this.f12990a.mo10066a(obj, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: b */
    public InterfaceC2453x mo10067b(Object obj, int i8, int i9, C2256i c2256i) {
        return C3173Y.m14350f(this.f12991b, this.f12990a.mo10067b(obj, i8, i9, c2256i));
    }
}
