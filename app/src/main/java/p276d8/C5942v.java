package p276d8;

import java.io.EOFException;
import java.io.IOException;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: d8.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C5942v extends AbstractC5935o {

    /* JADX INFO: renamed from: o */
    private final long f26488o;

    /* JADX INFO: renamed from: p */
    private final boolean f26489p;

    /* JADX INFO: renamed from: q */
    private long f26490q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5942v(InterfaceC5921e0 interfaceC5921e0, long j8, boolean z8) {
        super(interfaceC5921e0);
        AbstractC6232n.m31003e(interfaceC5921e0, "delegate");
        this.f26488o = j8;
        this.f26489p = z8;
        if (j8 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
    }

    /* JADX INFO: renamed from: b */
    private final void m29860b(C5920e c5920e, long j8) throws EOFException {
        C5920e c5920e2 = new C5920e();
        c5920e2.mo29624P(c5920e);
        c5920e.mo7943K0(c5920e2, j8);
        c5920e2.m29735a();
    }

    @Override // p276d8.AbstractC5935o, p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    public long mo6870p(C5920e c5920e, long j8) throws IOException {
        long jE;
        AbstractC6232n.m31003e(c5920e, "sink");
        long j9 = this.f26488o - this.f26490q;
        if (j9 < 0) {
            throw new IOException("expected " + this.f26488o + " bytes but got " + this.f26490q);
        }
        if (this.f26489p) {
            jE = AbstractC6584d.m32091e(j8, j9 + 1);
        } else {
            if (j9 == 0) {
                return -1L;
            }
            jE = AbstractC6584d.m32091e(j8, j9);
        }
        long jMo6870p = super.mo6870p(c5920e, jE);
        if (jMo6870p == -1) {
            if (j9 == 0) {
                return -1L;
            }
            throw new EOFException("expected " + this.f26488o + " bytes but got " + this.f26490q);
        }
        long j10 = this.f26490q + jMo6870p;
        this.f26490q = j10;
        long j11 = j10 - this.f26488o;
        if (j11 <= 0) {
            return jMo6870p;
        }
        m29860b(c5920e, c5920e.size() - j11);
        throw new IOException("expected " + this.f26488o + " bytes but got " + this.f26490q);
    }
}
