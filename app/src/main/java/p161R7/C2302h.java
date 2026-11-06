package p161R7;

import p089J7.AbstractC1337I;
import p089J7.C1331C;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2302h extends AbstractC1337I {

    /* JADX INFO: renamed from: p */
    private final String f9668p;

    /* JADX INFO: renamed from: q */
    private final long f9669q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC5924g f9670r;

    public C2302h(String str, long j8, InterfaceC5924g interfaceC5924g) {
        AbstractC6232n.m31003e(interfaceC5924g, "source");
        this.f9668p = str;
        this.f9669q = j8;
        this.f9670r = interfaceC5924g;
    }

    @Override // p089J7.AbstractC1337I
    /* JADX INFO: renamed from: c */
    public long mo5952c() {
        return this.f9669q;
    }

    @Override // p089J7.AbstractC1337I
    /* JADX INFO: renamed from: k */
    public C1331C mo5953k() {
        String str = this.f9668p;
        if (str != null) {
            return C1331C.f5239e.m5777b(str);
        }
        return null;
    }

    @Override // p089J7.AbstractC1337I
    /* JADX INFO: renamed from: m */
    public InterfaceC5924g mo5954m() {
        return this.f9670r;
    }
}
