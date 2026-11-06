package p446w1;

import java.io.EOFException;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3009Y;
import p226Z0.InterfaceC3010Z;
import p463y0.AbstractC7848F;
import p463y0.C7889x;
import p463y0.InterfaceC7880o;

/* JADX INFO: renamed from: w1.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7682w implements InterfaceC3010Z {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3010Z f32975a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7679t.a f32976b;

    /* JADX INFO: renamed from: h */
    private InterfaceC7679t f32982h;

    /* JADX INFO: renamed from: i */
    private C7889x f32983i;

    /* JADX INFO: renamed from: j */
    private boolean f32984j;

    /* JADX INFO: renamed from: c */
    private final C7663d f32977c = new C7663d();

    /* JADX INFO: renamed from: e */
    private int f32979e = 0;

    /* JADX INFO: renamed from: f */
    private int f32980f = 0;

    /* JADX INFO: renamed from: g */
    private byte[] f32981g = AbstractC0144e0.f474f;

    /* JADX INFO: renamed from: d */
    private final C0118I f32978d = new C0118I();

    public C7682w(InterfaceC3010Z interfaceC3010Z, InterfaceC7679t.a aVar) {
        this.f32975a = interfaceC3010Z;
        this.f32976b = aVar;
    }

    /* JADX INFO: renamed from: i */
    private void m35361i(int i8) {
        int length = this.f32981g.length;
        int i9 = this.f32980f;
        if (length - i9 >= i8) {
            return;
        }
        int i10 = i9 - this.f32979e;
        int iMax = Math.max(i10 * 2, i8 + i10);
        byte[] bArr = this.f32981g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f32979e, bArr2, 0, i10);
        this.f32979e = 0;
        this.f32980f = i10;
        this.f32981g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m35362j(C7664e c7664e, long j8, int i8) {
        AbstractC1315o.m5662p(this.f32983i);
        byte[] bArrM35329a = this.f32977c.m35329a(c7664e.f32934a, c7664e.f32936c);
        this.f32978d.m174f0(bArrM35329a);
        this.f32975a.mo9803e(this.f32978d, bArrM35329a.length);
        long j9 = c7664e.f32935b;
        if (j9 == -9223372036854775807L) {
            AbstractC1315o.m5667u(this.f32983i.f34898v == Long.MAX_VALUE);
        } else {
            long j10 = this.f32983i.f34898v;
            j8 = j10 == Long.MAX_VALUE ? j8 + j9 : j9 + j10;
        }
        this.f32975a.mo9804f(j8, i8 | 1, bArrM35329a.length, 0, null);
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: a */
    public int mo9801a(InterfaceC7880o interfaceC7880o, int i8, boolean z8, int i9) throws EOFException {
        if (this.f32982h == null) {
            return this.f32975a.mo9801a(interfaceC7880o, i8, z8, i9);
        }
        m35361i(i8);
        int i10 = interfaceC7880o.read(this.f32981g, this.f32980f, i8);
        if (i10 != -1) {
            this.f32980f += i10;
            return i10;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo9915b(long j8) {
        AbstractC3009Y.m13869a(this, j8);
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: c */
    public void mo9917c(C7889x c7889x) {
        AbstractC1315o.m5662p(c7889x.f34893q);
        AbstractC1315o.m5650d(AbstractC7848F.m36759k(c7889x.f34893q) == 3);
        if (!c7889x.equals(this.f32983i)) {
            this.f32983i = c7889x;
            this.f32982h = this.f32976b.mo35333a(c7889x) ? this.f32976b.mo35334b(c7889x) : null;
        }
        if (this.f32982h == null) {
            this.f32975a.mo9917c(c7889x);
        } else {
            this.f32975a.mo9917c(c7889x.m37038b().m37095G0("application/x-media3-cues").m37110a0(c7889x.f34893q).m37100L0(Long.MAX_VALUE).m37114e0(this.f32976b.mo35335c(c7889x)).m37104U());
        }
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: d */
    public void mo9802d(C0118I c0118i, int i8, int i9) {
        if (this.f32982h == null) {
            this.f32975a.mo9802d(c0118i, i8, i9);
            return;
        }
        m35361i(i8);
        c0118i.m189x(this.f32981g, this.f32980f, i8);
        this.f32980f += i8;
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo9803e(C0118I c0118i, int i8) {
        AbstractC3009Y.m13871c(this, c0118i, i8);
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: f */
    public void mo9804f(final long j8, final int i8, int i9, int i10, InterfaceC3010Z.a aVar) {
        if (this.f32982h == null) {
            this.f32975a.mo9804f(j8, i8, i9, i10, aVar);
            return;
        }
        AbstractC1315o.m5651e(aVar == null, "DRM on subtitles is not supported");
        int i11 = (this.f32980f - i10) - i9;
        try {
            this.f32982h.mo52b(this.f32981g, i11, i9, InterfaceC7679t.b.m35358b(), new InterfaceC0157l() { // from class: w1.v
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    this.f32972a.m35362j((C7664e) obj, j8, i8);
                }
            });
        } catch (RuntimeException e9) {
            if (!this.f32984j) {
                throw e9;
            }
            AbstractC0172u.m614i("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e9);
        }
        int i12 = i11 + i9;
        this.f32979e = i12;
        if (i12 == this.f32980f) {
            this.f32979e = 0;
            this.f32980f = 0;
        }
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: g */
    public /* synthetic */ int mo9805g(InterfaceC7880o interfaceC7880o, int i8, boolean z8) {
        return AbstractC3009Y.m13870b(this, interfaceC7880o, i8, z8);
    }

    /* JADX INFO: renamed from: k */
    public void m35363k(boolean z8) {
        this.f32984j = z8;
    }
}
