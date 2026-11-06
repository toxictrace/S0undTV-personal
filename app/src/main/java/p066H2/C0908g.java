package p066H2;

import android.graphics.Color;
import p075I2.AbstractC1111c;

/* JADX INFO: renamed from: H2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0908g implements InterfaceC0901N {

    /* JADX INFO: renamed from: a */
    public static final C0908g f3556a = new C0908g();

    private C0908g() {
    }

    @Override // p066H2.InterfaceC0901N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo3958a(AbstractC1111c abstractC1111c, float f9) {
        boolean z8 = abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_ARRAY;
        if (z8) {
            abstractC1111c.mo4962b();
        }
        double dMo4972v = abstractC1111c.mo4972v();
        double dMo4972v2 = abstractC1111c.mo4972v();
        double dMo4972v3 = abstractC1111c.mo4972v();
        double dMo4972v4 = abstractC1111c.mo4960Y() == AbstractC1111c.b.NUMBER ? abstractC1111c.mo4972v() : 1.0d;
        if (z8) {
            abstractC1111c.mo4967k();
        }
        if (dMo4972v <= 1.0d && dMo4972v2 <= 1.0d && dMo4972v3 <= 1.0d) {
            dMo4972v *= 255.0d;
            dMo4972v2 *= 255.0d;
            dMo4972v3 *= 255.0d;
            if (dMo4972v4 <= 1.0d) {
                dMo4972v4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo4972v4, (int) dMo4972v, (int) dMo4972v2, (int) dMo4972v3));
    }
}
