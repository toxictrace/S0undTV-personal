package p109M0;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.AbstractC3878a;
import androidx.media3.exoplayer.C3917m;
import androidx.media3.exoplayer.image.ImageOutput;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p010B0.AbstractC0129U;
import p046F0.C0459i;
import p055G0.AbstractC0619T;
import p055G0.C0613M;
import p086J4.AbstractC1315o;
import p463y0.C7889x;

/* JADX INFO: renamed from: M0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1599f extends AbstractC3878a {

    /* JADX INFO: renamed from: G */
    private final InterfaceC1595b.a f6886G;

    /* JADX INFO: renamed from: H */
    private final C0459i f6887H;

    /* JADX INFO: renamed from: I */
    private final ArrayDeque f6888I;

    /* JADX INFO: renamed from: J */
    private boolean f6889J;

    /* JADX INFO: renamed from: K */
    private boolean f6890K;

    /* JADX INFO: renamed from: L */
    private a f6891L;

    /* JADX INFO: renamed from: M */
    private long f6892M;

    /* JADX INFO: renamed from: N */
    private long f6893N;

    /* JADX INFO: renamed from: O */
    private int f6894O;

    /* JADX INFO: renamed from: P */
    private int f6895P;

    /* JADX INFO: renamed from: Q */
    private C7889x f6896Q;

    /* JADX INFO: renamed from: R */
    private InterfaceC1595b f6897R;

    /* JADX INFO: renamed from: S */
    private C0459i f6898S;

    /* JADX INFO: renamed from: T */
    private ImageOutput f6899T;

    /* JADX INFO: renamed from: U */
    private InterfaceC1597d f6900U;

    /* JADX INFO: renamed from: V */
    private Bitmap f6901V;

    /* JADX INFO: renamed from: W */
    private boolean f6902W;

    /* JADX INFO: renamed from: X */
    private b f6903X;

    /* JADX INFO: renamed from: Y */
    private b f6904Y;

    /* JADX INFO: renamed from: Z */
    private int f6905Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f6906a0;

    /* JADX INFO: renamed from: M0.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: c */
        public static final a f6907c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a */
        public final long f6908a;

        /* JADX INFO: renamed from: b */
        public final long f6909b;

        public a(long j8, long j9) {
            this.f6908a = j8;
            this.f6909b = j9;
        }
    }

    /* JADX INFO: renamed from: M0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final int f6910a;

        /* JADX INFO: renamed from: b */
        private final long f6911b;

        /* JADX INFO: renamed from: c */
        private Bitmap f6912c;

        public b(int i8, long j8) {
            this.f6910a = i8;
            this.f6911b = j8;
        }

        /* JADX INFO: renamed from: a */
        public long m7496a() {
            return this.f6911b;
        }

        /* JADX INFO: renamed from: b */
        public Bitmap m7497b() {
            return this.f6912c;
        }

        /* JADX INFO: renamed from: c */
        public int m7498c() {
            return this.f6910a;
        }

        /* JADX INFO: renamed from: d */
        public boolean m7499d() {
            return this.f6912c != null;
        }

        /* JADX INFO: renamed from: e */
        public void m7500e(Bitmap bitmap) {
            this.f6912c = bitmap;
        }
    }

    public C1599f(InterfaceC1595b.a aVar, ImageOutput imageOutput) {
        super(4);
        this.f6886G = aVar;
        this.f6899T = m7483q0(imageOutput);
        this.f6887H = C0459i.m2134z();
        this.f6891L = a.f6907c;
        this.f6888I = new ArrayDeque();
        this.f6893N = -9223372036854775807L;
        this.f6892M = -9223372036854775807L;
        this.f6894O = 0;
        this.f6895P = 1;
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m7478A0() {
        boolean z8 = getState() == 2;
        int i8 = this.f6895P;
        if (i8 == 0) {
            return z8;
        }
        if (i8 == 1) {
            return true;
        }
        if (i8 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m7479m0(C7889x c7889x) {
        int iMo7473a = this.f6886G.mo7473a(c7889x);
        return iMo7473a == AbstractC0619T.m2822a(4) || iMo7473a == AbstractC0619T.m2822a(3);
    }

    /* JADX INFO: renamed from: n0 */
    private Bitmap m7480n0(int i8) {
        AbstractC1315o.m5662p(this.f6901V);
        int width = this.f6901V.getWidth() / ((C7889x) AbstractC1315o.m5662p(this.f6896Q)).f34873S;
        int height = this.f6901V.getHeight() / ((C7889x) AbstractC1315o.m5662p(this.f6896Q)).f34874T;
        int i9 = this.f6896Q.f34873S;
        return Bitmap.createBitmap(this.f6901V, (i8 % i9) * width, (i8 / i9) * height, width, height);
    }

    /* JADX INFO: renamed from: o0 */
    private boolean m7481o0(long j8, long j9) throws C3917m {
        if (this.f6901V != null && this.f6903X == null) {
            return false;
        }
        if (this.f6895P == 0 && getState() != 2) {
            return false;
        }
        if (this.f6901V == null) {
            AbstractC1315o.m5662p(this.f6897R);
            AbstractC1598e abstractC1598eMo2129c = this.f6897R.mo2129c();
            if (abstractC1598eMo2129c == null) {
                return false;
            }
            if (((AbstractC1598e) AbstractC1315o.m5662p(abstractC1598eMo2129c)).m2114p()) {
                if (this.f6894O == 3) {
                    m7489y0();
                    AbstractC1315o.m5662p(this.f6896Q);
                    m7487u0();
                } else {
                    ((AbstractC1598e) AbstractC1315o.m5662p(abstractC1598eMo2129c)).mo2139v();
                    if (this.f6888I.isEmpty()) {
                        this.f6890K = true;
                    }
                }
                return false;
            }
            AbstractC1315o.m5663q(abstractC1598eMo2129c.f6885r, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f6901V = abstractC1598eMo2129c.f6885r;
            ((AbstractC1598e) AbstractC1315o.m5662p(abstractC1598eMo2129c)).mo2139v();
        }
        if (!this.f6902W || this.f6901V == null || this.f6903X == null) {
            return false;
        }
        AbstractC1315o.m5662p(this.f6896Q);
        C7889x c7889x = this.f6896Q;
        int i8 = c7889x.f34873S;
        boolean z8 = ((i8 == 1 && c7889x.f34874T == 1) || i8 == -1 || c7889x.f34874T == -1) ? false : true;
        if (!this.f6903X.m7499d()) {
            b bVar = this.f6903X;
            bVar.m7500e(z8 ? m7480n0(bVar.m7498c()) : (Bitmap) AbstractC1315o.m5662p(this.f6901V));
        }
        if (!m7495x0(j8, j9, (Bitmap) AbstractC1315o.m5662p(this.f6903X.m7497b()), this.f6903X.m7496a())) {
            return false;
        }
        m7488w0(((b) AbstractC1315o.m5662p(this.f6903X)).m7496a());
        this.f6895P = 3;
        if (!z8 || ((b) AbstractC1315o.m5662p(this.f6903X)).m7498c() == (((C7889x) AbstractC1315o.m5662p(this.f6896Q)).f34874T * ((C7889x) AbstractC1315o.m5662p(this.f6896Q)).f34873S) - 1) {
            this.f6901V = null;
        }
        this.f6903X = this.f6904Y;
        this.f6904Y = null;
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    private boolean m7482p0(long j8) {
        if (this.f6902W && this.f6903X != null) {
            return false;
        }
        C0613M c0613mM19452N = m19452N();
        InterfaceC1595b interfaceC1595b = this.f6897R;
        if (interfaceC1595b == null || this.f6894O == 3 || this.f6889J) {
            return false;
        }
        if (this.f6898S == null) {
            C0459i c0459i = (C0459i) interfaceC1595b.mo2131f();
            this.f6898S = c0459i;
            if (c0459i == null) {
                return false;
            }
        }
        if (this.f6894O == 2) {
            AbstractC1315o.m5662p(this.f6898S);
            this.f6898S.m2119u(4);
            ((InterfaceC1595b) AbstractC1315o.m5662p(this.f6897R)).m7476e(this.f6898S);
            this.f6898S = null;
            this.f6894O = 3;
            return false;
        }
        int iM19463i0 = m19463i0(c0613mM19452N, this.f6898S, 0);
        if (iM19463i0 == -5) {
            this.f6896Q = (C7889x) AbstractC1315o.m5662p(c0613mM19452N.f2482b);
            this.f6906a0 = true;
            this.f6894O = 2;
            return true;
        }
        if (iM19463i0 != -4) {
            if (iM19463i0 == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f6898S.m2137x();
        ByteBuffer byteBuffer = this.f6898S.f1841q;
        boolean z8 = (byteBuffer != null && byteBuffer.remaining() > 0) || ((C0459i) AbstractC1315o.m5662p(this.f6898S)).m2114p();
        if (z8) {
            ((C0459i) AbstractC1315o.m5662p(this.f6898S)).f1839o = this.f6896Q;
            ((InterfaceC1595b) AbstractC1315o.m5662p(this.f6897R)).m7476e((C0459i) AbstractC1315o.m5662p(this.f6898S));
            this.f6905Z = 0;
        }
        m7486t0(j8, (C0459i) AbstractC1315o.m5662p(this.f6898S));
        if (((C0459i) AbstractC1315o.m5662p(this.f6898S)).m2114p()) {
            this.f6889J = true;
            this.f6898S = null;
            return false;
        }
        this.f6893N = Math.max(this.f6893N, ((C0459i) AbstractC1315o.m5662p(this.f6898S)).f1843s);
        if (z8) {
            this.f6898S = null;
        } else {
            ((C0459i) AbstractC1315o.m5662p(this.f6898S)).mo2111m();
        }
        return !this.f6902W;
    }

    /* JADX INFO: renamed from: q0 */
    private static ImageOutput m7483q0(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f17951a : imageOutput;
    }

    /* JADX INFO: renamed from: r0 */
    private boolean m7484r0(b bVar) {
        return ((C7889x) AbstractC1315o.m5662p(this.f6896Q)).f34873S == -1 || this.f6896Q.f34874T == -1 || bVar.m7498c() == (((C7889x) AbstractC1315o.m5662p(this.f6896Q)).f34874T * this.f6896Q.f34873S) - 1;
    }

    /* JADX INFO: renamed from: s0 */
    private void m7485s0(int i8) {
        this.f6895P = Math.min(this.f6895P, i8);
    }

    /* JADX INFO: renamed from: t0 */
    private void m7486t0(long j8, C0459i c0459i) {
        boolean z8 = true;
        if (c0459i.m2114p()) {
            this.f6902W = true;
            return;
        }
        b bVar = new b(this.f6905Z, c0459i.f1843s);
        this.f6904Y = bVar;
        this.f6905Z++;
        if (!this.f6902W) {
            long jM7496a = bVar.m7496a();
            boolean z9 = jM7496a - 30000 <= j8 && j8 <= 30000 + jM7496a;
            b bVar2 = this.f6903X;
            boolean z10 = bVar2 != null && bVar2.m7496a() <= j8 && j8 < jM7496a;
            boolean zM7484r0 = m7484r0((b) AbstractC1315o.m5662p(this.f6904Y));
            if (!z9 && !z10 && !zM7484r0) {
                z8 = false;
            }
            this.f6902W = z8;
            if (z10 && !z9) {
                return;
            }
        }
        this.f6903X = this.f6904Y;
        this.f6904Y = null;
    }

    /* JADX INFO: renamed from: u0 */
    private boolean m7487u0() throws C3917m {
        if (!m7494v0()) {
            return false;
        }
        if (!this.f6906a0) {
            return true;
        }
        if (!m7479m0((C7889x) AbstractC1315o.m5662p(this.f6896Q))) {
            throw m19448J(new C1596c("Provided decoder factory can't create decoder for format."), this.f6896Q, 4005);
        }
        InterfaceC1595b interfaceC1595b = this.f6897R;
        if (interfaceC1595b != null) {
            interfaceC1595b.mo2128b();
        }
        this.f6897R = this.f6886G.mo7474b();
        this.f6906a0 = false;
        return true;
    }

    /* JADX INFO: renamed from: w0 */
    private void m7488w0(long j8) {
        this.f6892M = j8;
        while (!this.f6888I.isEmpty() && j8 >= ((a) this.f6888I.peek()).f6908a) {
            this.f6891L = (a) this.f6888I.removeFirst();
        }
    }

    /* JADX INFO: renamed from: y0 */
    private void m7489y0() {
        this.f6898S = null;
        this.f6894O = 0;
        this.f6893N = -9223372036854775807L;
        InterfaceC1595b interfaceC1595b = this.f6897R;
        if (interfaceC1595b != null) {
            interfaceC1595b.mo2128b();
            this.f6897R = null;
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m7490z0(ImageOutput imageOutput) {
        this.f6899T = m7483q0(imageOutput);
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a, androidx.media3.exoplayer.C3848G0.b
    /* JADX INFO: renamed from: B */
    public void mo4557B(int i8, Object obj) {
        if (i8 == 15) {
            m7490z0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        } else if (i8 != 23) {
            super.mo4557B(i8, obj);
        } else {
            this.f6900U = (InterfaceC1597d) obj;
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: X */
    protected void mo4564X() {
        this.f6896Q = null;
        this.f6891L = a.f6907c;
        this.f6888I.clear();
        m7489y0();
        this.f6899T.mo19696a();
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: Y */
    protected void mo4566Y(boolean z8, boolean z9) {
        this.f6895P = z9 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3854J0
    /* JADX INFO: renamed from: a */
    public int mo7491a(C7889x c7889x) {
        return this.f6886G.mo7473a(c7889x);
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: a0 */
    protected void mo4567a0(long j8, boolean z8, boolean z9) {
        m7485s0(1);
        this.f6890K = false;
        this.f6889J = false;
        this.f6901V = null;
        this.f6903X = null;
        this.f6904Y = null;
        this.f6902W = false;
        this.f6898S = null;
        InterfaceC1595b interfaceC1595b = this.f6897R;
        if (interfaceC1595b != null) {
            interfaceC1595b.flush();
        }
        this.f6888I.clear();
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: b0 */
    protected void mo4569b0() {
        m7489y0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: c */
    public boolean mo4571c() {
        return this.f6890K;
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: d0 */
    protected void mo4572d0() {
        m7489y0();
        m7485s0(1);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: f */
    public boolean mo4575f() {
        int i8 = this.f6895P;
        if (i8 != 3) {
            return i8 == 0 && this.f6902W;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void mo7492g0(p463y0.C7889x[] r5, long r6, long r8, p145Q0.InterfaceC2039G.b r10) {
        /*
            r4 = this;
            super.mo7492g0(r5, r6, r8, r10)
            r5 = r4
            M0.f$a r6 = r5.f6891L
            long r6 = r6.f6909b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L37
            java.util.ArrayDeque r6 = r5.f6888I
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L2a
            long r6 = r5.f6893N
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L37
            long r2 = r5.f6892M
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L2a
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L2a
            goto L37
        L2a:
            java.util.ArrayDeque r6 = r5.f6888I
            M0.f$a r7 = new M0.f$a
            long r0 = r5.f6893N
            r7.<init>(r0, r8)
            r6.add(r7)
            return
        L37:
            M0.f$a r6 = new M0.f$a
            r6.<init>(r0, r8)
            r5.f6891L = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p109M0.C1599f.mo7492g0(y0.x[], long, long, Q0.G$b):void");
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0, androidx.media3.exoplayer.InterfaceC3854J0
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: i */
    public void mo7493i(long j8, long j9) throws C3917m {
        if (this.f6890K) {
            return;
        }
        if (this.f6896Q == null) {
            C0613M c0613mM19452N = m19452N();
            this.f6887H.mo2111m();
            int iM19463i0 = m19463i0(c0613mM19452N, this.f6887H, 2);
            if (iM19463i0 != -5) {
                if (iM19463i0 == -4) {
                    AbstractC1315o.m5667u(this.f6887H.m2114p());
                    this.f6889J = true;
                    this.f6890K = true;
                    return;
                }
                return;
            }
            this.f6896Q = (C7889x) AbstractC1315o.m5662p(c0613mM19452N.f2482b);
            this.f6906a0 = true;
        }
        if (this.f6897R != null || m7487u0()) {
            try {
                AbstractC0129U.m294a("drainAndFeedDecoder");
                while (m7481o0(j8, j9)) {
                }
                while (m7482p0(j8)) {
                }
                AbstractC0129U.m295b();
            } catch (C1596c e9) {
                throw m19448J(e9, null, 4003);
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    protected boolean m7494v0() {
        return true;
    }

    /* JADX INFO: renamed from: x0 */
    protected boolean m7495x0(long j8, long j9, Bitmap bitmap, long j10) {
        long j11 = j10 - j8;
        if (!m7478A0() && j11 >= 30000) {
            return false;
        }
        InterfaceC1597d interfaceC1597d = this.f6900U;
        if (interfaceC1597d != null) {
            interfaceC1597d.mo7477a(j10 - this.f6891L.f6909b, (C7889x) AbstractC1315o.m5662p(this.f6896Q));
        }
        this.f6899T.onImageAvailable(j10 - this.f6891L.f6909b, bitmap);
        return true;
    }
}
