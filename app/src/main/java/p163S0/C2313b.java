package p163S0;

import p446w1.AbstractC7669j;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: S0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2313b extends AbstractC7669j {

    /* JADX INFO: renamed from: s */
    private final InterfaceC7679t f9686s;

    public C2313b(String str, InterfaceC7679t interfaceC7679t) {
        super(str);
        this.f9686s = interfaceC7679t;
    }

    @Override // p446w1.AbstractC7669j
    /* JADX INFO: renamed from: C */
    protected InterfaceC7670k mo10800C(byte[] bArr, int i8, boolean z8) {
        if (z8) {
            this.f9686s.reset();
        }
        return this.f9686s.mo51a(bArr, 0, i8);
    }
}
