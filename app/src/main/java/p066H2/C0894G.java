package p066H2;

import p075I2.AbstractC1111c;
import p093K2.C1390d;

/* JADX INFO: renamed from: H2.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0894G implements InterfaceC0901N {

    /* JADX INFO: renamed from: a */
    public static final C0894G f3538a = new C0894G();

    private C0894G() {
    }

    @Override // p066H2.InterfaceC0901N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1390d mo3958a(AbstractC1111c abstractC1111c, float f9) {
        boolean z8 = abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_ARRAY;
        if (z8) {
            abstractC1111c.mo4962b();
        }
        float fMo4972v = (float) abstractC1111c.mo4972v();
        float fMo4972v2 = (float) abstractC1111c.mo4972v();
        while (abstractC1111c.mo4970n()) {
            abstractC1111c.mo4968k0();
        }
        if (z8) {
            abstractC1111c.mo4967k();
        }
        return new C1390d((fMo4972v / 100.0f) * f9, (fMo4972v2 / 100.0f) * f9);
    }
}
