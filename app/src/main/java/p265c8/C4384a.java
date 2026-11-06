package p265c8;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import p264c7.AbstractC4373c;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.C5928i;
import p276d8.InterfaceC5917c0;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c8.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4384a implements Closeable {

    /* JADX INFO: renamed from: n */
    private final boolean f20334n;

    /* JADX INFO: renamed from: o */
    private final C5920e f20335o;

    /* JADX INFO: renamed from: p */
    private final Deflater f20336p;

    /* JADX INFO: renamed from: q */
    private final C5928i f20337q;

    public C4384a(boolean z8) {
        this.f20334n = z8;
        C5920e c5920e = new C5920e();
        this.f20335o = c5920e;
        Deflater deflater = new Deflater(-1, true);
        this.f20336p = deflater;
        this.f20337q = new C5928i((InterfaceC5917c0) c5920e, deflater);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m22959b(C5920e c5920e, C5926h c5926h) {
        return c5920e.m29747k0(c5920e.size() - ((long) c5926h.size()), c5926h);
    }

    /* JADX INFO: renamed from: a */
    public final void m22960a(C5920e c5920e) throws IOException {
        AbstractC6232n.m31003e(c5920e, "buffer");
        if (this.f20335o.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f20334n) {
            this.f20336p.reset();
        }
        this.f20337q.mo7943K0(c5920e, c5920e.size());
        this.f20337q.flush();
        if (m22959b(this.f20335o, AbstractC4385b.f20338a)) {
            long size = this.f20335o.size() - ((long) 4);
            C5920e.a aVarM29719A0 = C5920e.m29719A0(this.f20335o, null, 1, null);
            try {
                aVarM29719A0.m29761c(size);
                AbstractC4373c.m22937a(aVarM29719A0, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(aVarM29719A0, th);
                    throw th2;
                }
            }
        } else {
            this.f20335o.writeByte(0);
        }
        C5920e c5920e2 = this.f20335o;
        c5920e.mo7943K0(c5920e2, c5920e2.size());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f20337q.close();
    }
}
