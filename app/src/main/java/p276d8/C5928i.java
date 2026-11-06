package p276d8;

import java.io.IOException;
import java.util.zip.Deflater;
import p286e8.AbstractC6046v;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5928i implements InterfaceC5917c0 {

    /* JADX INFO: renamed from: n */
    private final InterfaceC5922f f26447n;

    /* JADX INFO: renamed from: o */
    private final Deflater f26448o;

    /* JADX INFO: renamed from: p */
    private boolean f26449p;

    public C5928i(InterfaceC5922f interfaceC5922f, Deflater deflater) {
        AbstractC6232n.m31003e(interfaceC5922f, "sink");
        AbstractC6232n.m31003e(deflater, "deflater");
        this.f26447n = interfaceC5922f;
        this.f26448o = deflater;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX INFO: renamed from: a */
    private final void m29810a(boolean z8) throws IOException {
        C5920e buffer = this.f26447n.mo29628d();
        C5911Z segment;
        while (true) {
            segment = buffer.m29741e1(1);
            int deflated;
            try {
                Deflater deflater = this.f26448o;
                byte[] data = segment.f26394a;
                int offset = segment.f26396c;
                int length = 8192 - offset;
                deflated = z8
                        ? deflater.deflate(data, offset, length, Deflater.SYNC_FLUSH)
                        : deflater.deflate(data, offset, length);
            } catch (IllegalStateException e) {
                throw new IOException("Deflater already closed", e);
            } catch (NullPointerException e) {
                throw new IOException("Deflater already closed", e);
            }

            if (deflated > 0) {
                segment.f26396c += deflated;
                buffer.m29729S0(buffer.size() + ((long) deflated));
                this.f26447n.mo29625T();
            } else if (this.f26448o.needsInput()) {
                break;
            }
        }
        if (segment.f26395b == segment.f26396c) {
            buffer.f26420n = segment.m29658b();
            C5913a0.m29668b(segment);
        }
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: K0 */
    public void mo7943K0(C5920e c5920e, long j8) throws IOException {
        AbstractC6232n.m31003e(c5920e, "source");
        AbstractC5914b.m29671b(c5920e.size(), 0L, j8);
        while (j8 > 0) {
            C5911Z c5911z = c5920e.f26420n;
            AbstractC6232n.m31000b(c5911z);
            int iMin = (int) Math.min(j8, c5911z.f26396c - c5911z.f26395b);
            this.f26448o.setInput(c5911z.f26394a, c5911z.f26395b, iMin);
            m29810a(false);
            long j9 = iMin;
            c5920e.m29729S0(c5920e.size() - j9);
            int i8 = c5911z.f26395b + iMin;
            c5911z.f26395b = i8;
            if (i8 == c5911z.f26396c) {
                c5920e.f26420n = c5911z.m29658b();
                C5913a0.m29668b(c5911z);
            }
            j8 -= j9;
        }
        this.f26448o.setInput(AbstractC6046v.m30511b(), 0, 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m29811b() throws IOException {
        this.f26448o.finish();
        m29810a(false);
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f26449p) {
            return;
        }
        m29811b();
        th = null;
        try {
            this.f26448o.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f26447n.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f26449p = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo11118e() {
        return this.f26447n.mo11118e();
    }

    @Override // p276d8.InterfaceC5917c0, java.io.Flushable
    public void flush() throws IOException {
        m29810a(true);
        this.f26447n.flush();
    }

    public String toString() {
        return "DeflaterSink(" + this.f26447n + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5928i(InterfaceC5917c0 interfaceC5917c0, Deflater deflater) {
        this(AbstractC5900N.m29562b(interfaceC5917c0), deflater);
        AbstractC6232n.m31003e(interfaceC5917c0, "sink");
        AbstractC6232n.m31003e(deflater, "deflater");
    }
}
