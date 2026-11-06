package p066H2;

import android.graphics.PointF;
import p075I2.AbstractC1111c;

/* JADX INFO: renamed from: H2.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0889B implements InterfaceC0901N {

    /* JADX INFO: renamed from: a */
    public static final C0889B f3533a = new C0889B();

    private C0889B() {
    }

    @Override // p066H2.InterfaceC0901N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo3958a(AbstractC1111c abstractC1111c, float f9) {
        AbstractC1111c.b bVarMo4960Y = abstractC1111c.mo4960Y();
        if (bVarMo4960Y == AbstractC1111c.b.BEGIN_ARRAY) {
            return AbstractC0920s.m4024e(abstractC1111c, f9);
        }
        if (bVarMo4960Y == AbstractC1111c.b.BEGIN_OBJECT) {
            return AbstractC0920s.m4024e(abstractC1111c, f9);
        }
        if (bVarMo4960Y == AbstractC1111c.b.NUMBER) {
            PointF pointF = new PointF(((float) abstractC1111c.mo4972v()) * f9, ((float) abstractC1111c.mo4972v()) * f9);
            while (abstractC1111c.mo4970n()) {
                abstractC1111c.mo4968k0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarMo4960Y);
    }
}
