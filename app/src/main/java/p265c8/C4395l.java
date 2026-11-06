package p265c8;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import p098K7.AbstractC1489j;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.InterfaceC5922f;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c8.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4395l implements Closeable {

    /* JADX INFO: renamed from: n */
    private final boolean f20409n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC5922f f20410o;

    /* JADX INFO: renamed from: p */
    private final Random f20411p;

    /* JADX INFO: renamed from: q */
    private final boolean f20412q;

    /* JADX INFO: renamed from: r */
    private final boolean f20413r;

    /* JADX INFO: renamed from: s */
    private final long f20414s;

    /* JADX INFO: renamed from: t */
    private final C5920e f20415t;

    /* JADX INFO: renamed from: u */
    private final C5920e f20416u;

    /* JADX INFO: renamed from: v */
    private boolean f20417v;

    /* JADX INFO: renamed from: w */
    private C4384a f20418w;

    /* JADX INFO: renamed from: x */
    private final byte[] f20419x;

    /* JADX INFO: renamed from: y */
    private final C5920e.a f20420y;

    public C4395l(boolean z8, InterfaceC5922f interfaceC5922f, Random random, boolean z9, boolean z10, long j8) {
        AbstractC6232n.m31003e(interfaceC5922f, "sink");
        AbstractC6232n.m31003e(random, "random");
        this.f20409n = z8;
        this.f20410o = interfaceC5922f;
        this.f20411p = random;
        this.f20412q = z9;
        this.f20413r = z10;
        this.f20414s = j8;
        this.f20415t = new C5920e();
        this.f20416u = interfaceC5922f.mo29628d();
        this.f20419x = z8 ? new byte[4] : null;
        this.f20420y = z8 ? new C5920e.a() : null;
    }

    /* JADX INFO: renamed from: b */
    private final void m23009b(int i8, C5926h c5926h) throws IOException {
        if (this.f20417v) {
            throw new IOException("closed");
        }
        int size = c5926h.size();
        if (size > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f20416u.writeByte(i8 | 128);
        if (this.f20409n) {
            this.f20416u.writeByte(size | 128);
            Random random = this.f20411p;
            byte[] bArr = this.f20419x;
            AbstractC6232n.m31000b(bArr);
            random.nextBytes(bArr);
            this.f20416u.write(this.f20419x);
            if (size > 0) {
                long size2 = this.f20416u.size();
                this.f20416u.mo29623N(c5926h);
                C5920e c5920e = this.f20416u;
                C5920e.a aVar = this.f20420y;
                AbstractC6232n.m31000b(aVar);
                c5920e.m29758y0(aVar);
                this.f20420y.m29762k(size2);
                C4393j.f20391a.m23001b(this.f20420y, this.f20419x);
                this.f20420y.close();
            }
        } else {
            this.f20416u.writeByte(size);
            this.f20416u.mo29623N(c5926h);
        }
        this.f20410o.flush();
    }

    /* JADX INFO: renamed from: a */
    public final void m23010a(int i8, C5926h c5926h) {
        C5926h c5926hM29723H0 = C5926h.f26437r;
        if (i8 != 0 || c5926h != null) {
            if (i8 != 0) {
                C4393j.f20391a.m23002c(i8);
            }
            C5920e c5920e = new C5920e();
            c5920e.writeShort(i8);
            if (c5926h != null) {
                c5920e.mo29623N(c5926h);
            }
            c5926hM29723H0 = c5920e.m29723H0();
        }
        try {
            m23009b(8, c5926hM29723H0);
        } finally {
            this.f20417v = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m23011c(int i8, C5926h c5926h) throws IOException {
        AbstractC6232n.m31003e(c5926h, "data");
        if (this.f20417v) {
            throw new IOException("closed");
        }
        this.f20415t.mo29623N(c5926h);
        int i9 = i8 | 128;
        if (this.f20412q && c5926h.size() >= this.f20414s) {
            C4384a c4384a = this.f20418w;
            if (c4384a == null) {
                c4384a = new C4384a(this.f20413r);
                this.f20418w = c4384a;
            }
            c4384a.m22960a(this.f20415t);
            i9 = i8 | 192;
        }
        long size = this.f20415t.size();
        this.f20416u.writeByte(i9);
        int i10 = this.f20409n ? 128 : 0;
        if (size <= 125) {
            this.f20416u.writeByte(i10 | ((int) size));
        } else if (size <= 65535) {
            this.f20416u.writeByte(i10 | 126);
            this.f20416u.writeShort((int) size);
        } else {
            this.f20416u.writeByte(i10 | 127);
            this.f20416u.m29750m1(size);
        }
        if (this.f20409n) {
            Random random = this.f20411p;
            byte[] bArr = this.f20419x;
            AbstractC6232n.m31000b(bArr);
            random.nextBytes(bArr);
            this.f20416u.write(this.f20419x);
            if (size > 0) {
                C5920e c5920e = this.f20415t;
                C5920e.a aVar = this.f20420y;
                AbstractC6232n.m31000b(aVar);
                c5920e.m29758y0(aVar);
                this.f20420y.m29762k(0L);
                C4393j.f20391a.m23001b(this.f20420y, this.f20419x);
                this.f20420y.close();
            }
        }
        this.f20416u.mo7943K0(this.f20415t, size);
        this.f20410o.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C4384a c4384a = this.f20418w;
        if (c4384a != null) {
            AbstractC1489j.m6925f(c4384a);
        }
        AbstractC1489j.m6925f(this.f20410o);
    }

    /* JADX INFO: renamed from: k */
    public final void m23012k(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "payload");
        m23009b(9, c5926h);
    }

    /* JADX INFO: renamed from: m */
    public final void m23013m(C5926h c5926h) throws IOException {
        AbstractC6232n.m31003e(c5926h, "payload");
        m23009b(10, c5926h);
    }
}
