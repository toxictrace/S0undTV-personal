package p383p1;

import java.nio.ByteBuffer;
import p010B0.C0115F;
import p010B0.C0118I;
import p010B0.C0128T;
import p319i1.AbstractC6294f;
import p319i1.C6292d;
import p463y0.C7847E;

/* JADX INFO: renamed from: p1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6843c extends AbstractC6294f {

    /* JADX INFO: renamed from: a */
    private final C0118I f29768a = new C0118I();

    /* JADX INFO: renamed from: b */
    private final C0115F f29769b = new C0115F();

    /* JADX INFO: renamed from: c */
    private C0128T f29770c;

    @Override // p319i1.AbstractC6294f
    /* JADX INFO: renamed from: b */
    protected C7847E mo31217b(C6292d c6292d, ByteBuffer byteBuffer) {
        C7847E.a c6845e;
        C0128T c0128t = this.f29770c;
        if (c0128t == null || c6292d.f28065w != c0128t.m290f()) {
            C0128T c0128t2 = new C0128T(c6292d.f1843s);
            this.f29770c = c0128t2;
            c0128t2.m285a(c6292d.f1843s - c6292d.f28065w);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f29768a.m176g0(bArrArray, iLimit);
        this.f29769b.m122o(bArrArray, iLimit);
        this.f29769b.m125r(39);
        long jM115h = (((long) this.f29769b.m115h(1)) << 32) | ((long) this.f29769b.m115h(32));
        this.f29769b.m125r(20);
        int iM115h = this.f29769b.m115h(12);
        int iM115h2 = this.f29769b.m115h(8);
        this.f29768a.m180j0(14);
        if (iM115h2 == 0) {
            c6845e = new C6845e();
        } else if (iM115h2 == 255) {
            c6845e = C6841a.m32690d(this.f29768a, iM115h, jM115h);
        } else if (iM115h2 == 4) {
            c6845e = C6846f.m32692d(this.f29768a);
        } else if (iM115h2 != 5) {
            c6845e = iM115h2 != 6 ? null : C6847g.m32695d(this.f29768a, jM115h, this.f29770c);
        } else {
            c6845e = C6844d.m32691d(this.f29768a, jM115h, this.f29770c);
        }
        return c6845e == null ? new C7847E(new C7847E.a[0]) : new C7847E(c6845e);
    }
}
