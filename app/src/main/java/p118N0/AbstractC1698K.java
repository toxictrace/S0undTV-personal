package p118N0;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import androidx.media3.exoplayer.AbstractC3878a;
import androidx.media3.exoplayer.C3880b;
import androidx.media3.exoplayer.C3917m;
import androidx.media3.exoplayer.InterfaceC3852I0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p010B0.AbstractC0129U;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0151i;
import p010B0.AbstractC0172u;
import p010B0.C0127S;
import p010B0.InterfaceC0126Q;
import p019C0.AbstractC0237j;
import p046F0.C0459i;
import p046F0.InterfaceC0452b;
import p055G0.C0613M;
import p055G0.C0627c;
import p055G0.C0628d;
import p064H0.C0767G1;
import p073I0.C1032J0;
import p082J0.AbstractC1217m;
import p082J0.C1189G;
import p082J0.InterfaceC1218n;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1397C;
import p095K4.AbstractC1435h0;
import p145Q0.InterfaceC2071g0;
import p463y0.AbstractC7844B;
import p463y0.AbstractC7856N;
import p463y0.AbstractC7878m;
import p463y0.C7889x;

/* JADX INFO: renamed from: N0.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1698K extends AbstractC3878a {

    /* JADX INFO: renamed from: a1 */
    private static final byte[] f7415a1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A0 */
    private boolean f7416A0;

    /* JADX INFO: renamed from: B0 */
    private boolean f7417B0;

    /* JADX INFO: renamed from: C0 */
    private int f7418C0;

    /* JADX INFO: renamed from: D0 */
    private int f7419D0;

    /* JADX INFO: renamed from: E0 */
    private int f7420E0;

    /* JADX INFO: renamed from: F0 */
    private boolean f7421F0;

    /* JADX INFO: renamed from: G */
    private final Context f7422G;

    /* JADX INFO: renamed from: G0 */
    private boolean f7423G0;

    /* JADX INFO: renamed from: H */
    private final InterfaceC1739x.b f7424H;

    /* JADX INFO: renamed from: H0 */
    private boolean f7425H0;

    /* JADX INFO: renamed from: I */
    private final InterfaceC1703P f7426I;

    /* JADX INFO: renamed from: I0 */
    private long f7427I0;

    /* JADX INFO: renamed from: J */
    private final boolean f7428J;

    /* JADX INFO: renamed from: J0 */
    private long f7429J0;

    /* JADX INFO: renamed from: K */
    private final float f7430K;

    /* JADX INFO: renamed from: K0 */
    private boolean f7431K0;

    /* JADX INFO: renamed from: L */
    private final C0459i f7432L;

    /* JADX INFO: renamed from: L0 */
    private boolean f7433L0;

    /* JADX INFO: renamed from: M */
    private final C0459i f7434M;

    /* JADX INFO: renamed from: M0 */
    private boolean f7435M0;

    /* JADX INFO: renamed from: N */
    private final C0459i f7436N;

    /* JADX INFO: renamed from: N0 */
    private boolean f7437N0;

    /* JADX INFO: renamed from: O */
    private final C1729n f7438O;

    /* JADX INFO: renamed from: O0 */
    private C3917m f7439O0;

    /* JADX INFO: renamed from: P */
    private final MediaCodec.BufferInfo f7440P;

    /* JADX INFO: renamed from: P0 */
    protected C0627c f7441P0;

    /* JADX INFO: renamed from: Q */
    private final ArrayDeque f7442Q;

    /* JADX INFO: renamed from: Q0 */
    private e f7443Q0;

    /* JADX INFO: renamed from: R */
    private final C1032J0 f7444R;

    /* JADX INFO: renamed from: R0 */
    private long f7445R0;

    /* JADX INFO: renamed from: S */
    private final AtomicInteger f7446S;

    /* JADX INFO: renamed from: S0 */
    private boolean f7447S0;

    /* JADX INFO: renamed from: T */
    private C7889x f7448T;

    /* JADX INFO: renamed from: T0 */
    private boolean f7449T0;

    /* JADX INFO: renamed from: U */
    private C7889x f7450U;

    /* JADX INFO: renamed from: U0 */
    private boolean f7451U0;

    /* JADX INFO: renamed from: V */
    private InterfaceC1218n f7452V;

    /* JADX INFO: renamed from: V0 */
    private long f7453V0;

    /* JADX INFO: renamed from: W */
    private InterfaceC1218n f7454W;

    /* JADX INFO: renamed from: W0 */
    private long f7455W0;

    /* JADX INFO: renamed from: X */
    private InterfaceC3852I0.a f7456X;

    /* JADX INFO: renamed from: X0 */
    private C3880b f7457X0;

    /* JADX INFO: renamed from: Y */
    private MediaCrypto f7458Y;

    /* JADX INFO: renamed from: Y0 */
    private C3880b f7459Y0;

    /* JADX INFO: renamed from: Z */
    private long f7460Z;

    /* JADX INFO: renamed from: Z0 */
    private AbstractC1397C f7461Z0;

    /* JADX INFO: renamed from: a0 */
    private float f7462a0;

    /* JADX INFO: renamed from: b0 */
    private float f7463b0;

    /* JADX INFO: renamed from: c0 */
    private InterfaceC1739x f7464c0;

    /* JADX INFO: renamed from: d0 */
    private C7889x f7465d0;

    /* JADX INFO: renamed from: e0 */
    private MediaFormat f7466e0;

    /* JADX INFO: renamed from: f0 */
    private boolean f7467f0;

    /* JADX INFO: renamed from: g0 */
    private float f7468g0;

    /* JADX INFO: renamed from: h0 */
    private ArrayDeque f7469h0;

    /* JADX INFO: renamed from: i0 */
    private c f7470i0;

    /* JADX INFO: renamed from: j0 */
    private C1690C f7471j0;

    /* JADX INFO: renamed from: k0 */
    private int f7472k0;

    /* JADX INFO: renamed from: l0 */
    private boolean f7473l0;

    /* JADX INFO: renamed from: m0 */
    private boolean f7474m0;

    /* JADX INFO: renamed from: n0 */
    private boolean f7475n0;

    /* JADX INFO: renamed from: o0 */
    private boolean f7476o0;

    /* JADX INFO: renamed from: p0 */
    private boolean f7477p0;

    /* JADX INFO: renamed from: q0 */
    private long f7478q0;

    /* JADX INFO: renamed from: r0 */
    private boolean f7479r0;

    /* JADX INFO: renamed from: s0 */
    private long f7480s0;

    /* JADX INFO: renamed from: t0 */
    private int f7481t0;

    /* JADX INFO: renamed from: u0 */
    private int f7482u0;

    /* JADX INFO: renamed from: v0 */
    private ByteBuffer f7483v0;

    /* JADX INFO: renamed from: w0 */
    private boolean f7484w0;

    /* JADX INFO: renamed from: x0 */
    private boolean f7485x0;

    /* JADX INFO: renamed from: y0 */
    private boolean f7486y0;

    /* JADX INFO: renamed from: z0 */
    private boolean f7487z0;

    /* JADX INFO: renamed from: N0.K$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {
        /* JADX INFO: renamed from: a */
        public static void m8125a(InterfaceC1739x.a aVar, C0767G1 c0767g1) {
            LogSessionId logSessionIdM3650a = c0767g1.m3650a();
            if (logSessionIdM3650a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f7583b.setString("log-session-id", logSessionIdM3650a.getStringId());
        }
    }

    /* JADX INFO: renamed from: N0.K$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class d implements InterfaceC1739x.c {
        private d() {
        }

        @Override // p118N0.InterfaceC1739x.c
        /* JADX INFO: renamed from: a */
        public void mo8129a() {
            if (AbstractC1698K.this.f7456X != null) {
                AbstractC1698K.this.f7456X.mo19191b();
            }
        }

        @Override // p118N0.InterfaceC1739x.c
        /* JADX INFO: renamed from: b */
        public void mo8130b() {
            if (AbstractC1698K.this.f7456X != null) {
                AbstractC1698K.this.f7456X.mo19191b();
            }
        }
    }

    /* JADX INFO: renamed from: N0.K$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e {

        /* JADX INFO: renamed from: i */
        private static final e f7494i = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, 0);

        /* JADX INFO: renamed from: a */
        private final long f7495a;

        /* JADX INFO: renamed from: b */
        private final long f7496b;

        /* JADX INFO: renamed from: c */
        private final long f7497c;

        /* JADX INFO: renamed from: d */
        private final C0127S f7498d;

        /* JADX INFO: renamed from: e */
        private long f7499e;

        /* JADX INFO: renamed from: f */
        private int f7500f;

        /* JADX INFO: renamed from: g */
        private boolean f7501g;

        /* JADX INFO: renamed from: h */
        private long f7502h;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public boolean m8144n() {
            return (this.f7500f & 1) != 0;
        }

        private e(long j8, long j9, long j10, long j11, int i8) {
            this.f7495a = j8;
            this.f7496b = j9;
            this.f7497c = j10;
            this.f7499e = j11;
            this.f7500f = i8;
            this.f7498d = new C0127S();
            this.f7502h = -9223372036854775807L;
        }
    }

    public AbstractC1698K(Context context, int i8, InterfaceC1739x.b bVar, InterfaceC1703P interfaceC1703P, boolean z8, float f9) {
        super(i8);
        this.f7422G = context.getApplicationContext();
        this.f7424H = bVar;
        this.f7426I = (InterfaceC1703P) AbstractC1315o.m5662p(interfaceC1703P);
        this.f7428J = z8;
        this.f7430K = f9;
        this.f7446S = new AtomicInteger();
        this.f7432L = C0459i.m2134z();
        this.f7434M = new C0459i(0);
        this.f7436N = new C0459i(2);
        C1729n c1729n = new C1729n();
        this.f7438O = c1729n;
        this.f7440P = new MediaCodec.BufferInfo();
        this.f7462a0 = 1.0f;
        this.f7463b0 = 1.0f;
        this.f7460Z = -9223372036854775807L;
        this.f7442Q = new ArrayDeque();
        this.f7443Q0 = e.f7494i;
        c1729n.m2136w(0);
        c1729n.f1841q.order(ByteOrder.nativeOrder());
        this.f7444R = new C1032J0();
        this.f7468g0 = -1.0f;
        this.f7472k0 = 0;
        this.f7418C0 = 0;
        this.f7481t0 = -1;
        this.f7482u0 = -1;
        this.f7480s0 = -9223372036854775807L;
        this.f7427I0 = -9223372036854775807L;
        this.f7429J0 = -9223372036854775807L;
        this.f7445R0 = -9223372036854775807L;
        this.f7478q0 = -9223372036854775807L;
        this.f7419D0 = 0;
        this.f7420E0 = 0;
        this.f7441P0 = new C0627c();
        this.f7451U0 = false;
        this.f7453V0 = 0L;
        this.f7455W0 = -9223372036854775807L;
        this.f7461Z0 = AbstractC1397C.m6361B();
        C3880b c3880b = C3880b.f17658b;
        this.f7457X0 = c3880b;
        this.f7459Y0 = c3880b;
    }

    /* JADX INFO: renamed from: A0 */
    private void m8039A0() throws C3917m {
        if (!this.f7421F0) {
            m8047F1();
        } else {
            this.f7419D0 = 1;
            this.f7420E0 = 3;
        }
    }

    /* JADX INFO: renamed from: B0 */
    private boolean m8040B0() throws C3917m {
        if (this.f7421F0) {
            this.f7419D0 = 1;
            if (mo8106Y1()) {
                this.f7420E0 = 3;
                return false;
            }
            this.f7420E0 = 2;
        } else {
            m8067g2();
        }
        return true;
    }

    /* JADX INFO: renamed from: B1 */
    private void m8041B1() throws C3917m {
        int i8 = this.f7420E0;
        if (i8 == 1) {
            m8048G0();
            return;
        }
        if (i8 == 2) {
            m8048G0();
            m8067g2();
        } else if (i8 == 3) {
            m8047F1();
        } else {
            this.f7433L0 = true;
            mo4560H1();
        }
    }

    /* JADX INFO: renamed from: C0 */
    private boolean m8042C0(long j8, long j9) throws C3917m {
        InterfaceC1739x interfaceC1739x = (InterfaceC1739x) AbstractC1315o.m5662p(this.f7464c0);
        if (!m8062e1()) {
            int iMo8202m = interfaceC1739x.mo8202m(this.f7440P);
            if (iMo8202m < 0) {
                if (iMo8202m == -2) {
                    m8044D1();
                    return true;
                }
                if (this.f7477p0 && (this.f7431K0 || this.f7419D0 == 2)) {
                    m8041B1();
                }
                long j10 = this.f7478q0;
                if (j10 != -9223372036854775807L && j10 + 100 < m19450L().mo243a()) {
                    m8041B1();
                }
                return false;
            }
            long j11 = this.f7455W0;
            this.f7485x0 = j11 != -9223372036854775807L && this.f7440P.presentationTimeUs <= j11;
            MediaCodec.BufferInfo bufferInfo = this.f7440P;
            bufferInfo.presentationTimeUs -= this.f7453V0;
            if (this.f7476o0) {
                this.f7476o0 = false;
                interfaceC1739x.mo8203n(iMo8202m, false);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m8041B1();
                return false;
            }
            this.f7482u0 = iMo8202m;
            ByteBuffer byteBufferMo8207r = interfaceC1739x.mo8207r(iMo8202m);
            this.f7483v0 = byteBufferMo8207r;
            if (byteBufferMo8207r != null) {
                byteBufferMo8207r.position(this.f7440P.offset);
                ByteBuffer byteBuffer = this.f7483v0;
                MediaCodec.BufferInfo bufferInfo2 = this.f7440P;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            m8114h2(this.f7440P.presentationTimeUs);
        }
        boolean z8 = this.f7443Q0.m8144n() && this.f7443Q0.f7499e != -9223372036854775807L && this.f7440P.presentationTimeUs - m8105Y0() >= this.f7443Q0.f7499e;
        this.f7484w0 = this.f7485x0 || this.f7451U0 || this.f7440P.presentationTimeUs < m19454P() || z8;
        boolean z9 = (this.f7443Q0.f7502h == -9223372036854775807L || this.f7443Q0.f7502h > this.f7440P.presentationTimeUs || z8) ? false : true;
        ByteBuffer byteBuffer2 = this.f7483v0;
        int i8 = this.f7482u0;
        MediaCodec.BufferInfo bufferInfo3 = this.f7440P;
        if (mo4558C1(j8, j9, interfaceC1739x, byteBuffer2, i8, bufferInfo3.flags, 1, bufferInfo3.presentationTimeUs, this.f7484w0, z9, (C7889x) AbstractC1315o.m5662p(this.f7450U))) {
            mo8124y1(this.f7440P.presentationTimeUs);
            boolean z10 = (this.f7440P.flags & 4) != 0;
            if (!z10 && this.f7423G0 && z9) {
                this.f7478q0 = m19450L().mo243a();
            }
            m8054N1();
            if (!z10) {
                return true;
            }
            m8041B1();
        }
        return false;
    }

    /* JADX INFO: renamed from: D0 */
    private boolean m8043D0(C1690C c1690c, C7889x c7889x, InterfaceC1218n interfaceC1218n, InterfaceC1218n interfaceC1218n2) {
        InterfaceC0452b interfaceC0452bMo5257h;
        InterfaceC0452b interfaceC0452bMo5257h2;
        if (interfaceC1218n == interfaceC1218n2) {
            return false;
        }
        if (interfaceC1218n2 != null && interfaceC1218n != null && (interfaceC0452bMo5257h = interfaceC1218n2.mo5257h()) != null && (interfaceC0452bMo5257h2 = interfaceC1218n.mo5257h()) != null && interfaceC0452bMo5257h.getClass().equals(interfaceC0452bMo5257h2.getClass())) {
            if (!(interfaceC0452bMo5257h instanceof C1189G)) {
                return false;
            }
            if (!interfaceC1218n2.mo5251b().equals(interfaceC1218n.mo5251b())) {
                return true;
            }
            UUID uuid = AbstractC7878m.f34764f;
            if (!uuid.equals(interfaceC1218n.mo5251b()) && !uuid.equals(interfaceC1218n2.mo5251b())) {
                return !c1690c.f7403g && (interfaceC1218n2.getState() == 2 || ((interfaceC1218n2.getState() == 3 || interfaceC1218n2.getState() == 4) && interfaceC1218n2.mo5255f((String) AbstractC1315o.m5662p(c7889x.f34893q))));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: D1 */
    private void m8044D1() {
        this.f7425H0 = true;
        MediaFormat mediaFormatMo8196g = ((InterfaceC1739x) AbstractC1315o.m5662p(this.f7464c0)).mo8196g();
        if (this.f7472k0 != 0 && mediaFormatMo8196g.getInteger("width") == 32 && mediaFormatMo8196g.getInteger("height") == 32) {
            this.f7476o0 = true;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m8077s0(mediaFormatMo8196g);
        }
        this.f7466e0 = mediaFormatMo8196g;
        this.f7467f0 = true;
    }

    /* JADX INFO: renamed from: E1 */
    private boolean m8045E1(int i8) throws C3917m {
        C0613M c0613mM19452N = m19452N();
        this.f7432L.mo2111m();
        int iM19463i0 = m19463i0(c0613mM19452N, this.f7432L, i8 | 4);
        if (iM19463i0 == -5) {
            mo4582v1(c0613mM19452N);
            return true;
        }
        if (iM19463i0 != -4 || !this.f7432L.m2114p()) {
            return false;
        }
        this.f7431K0 = true;
        m8041B1();
        return false;
    }

    /* JADX INFO: renamed from: F0 */
    private boolean m8046F0() throws C3917m {
        int i8;
        m8060V0().f7500f = ((InterfaceC2071g0) AbstractC1315o.m5662p(mo19181h())).mo9738b();
        if (this.f7464c0 == null || (i8 = this.f7419D0) == 2 || this.f7431K0) {
            return false;
        }
        if (i8 == 0 && m8104X1()) {
            m8039A0();
        }
        InterfaceC1739x interfaceC1739x = (InterfaceC1739x) AbstractC1315o.m5662p(this.f7464c0);
        if (this.f7481t0 < 0) {
            int iMo8201l = interfaceC1739x.mo8201l();
            this.f7481t0 = iMo8201l;
            if (iMo8201l < 0) {
                return false;
            }
            this.f7434M.f1841q = interfaceC1739x.mo8205p(iMo8201l);
            this.f7434M.mo2111m();
        }
        if (this.f7419D0 == 1) {
            if (!this.f7477p0) {
                this.f7423G0 = true;
                interfaceC1739x.mo8193d(this.f7481t0, 0, 0, 0L, 4);
                m8053M1();
            }
            this.f7419D0 = 2;
            return false;
        }
        if (this.f7475n0) {
            this.f7475n0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC1315o.m5662p(this.f7434M.f1841q);
            byte[] bArr = f7415a1;
            byteBuffer.put(bArr);
            interfaceC1739x.mo8193d(this.f7481t0, 0, bArr.length, 0L, 0);
            m8053M1();
            this.f7421F0 = true;
            return true;
        }
        if (this.f7418C0 == 1) {
            for (int i9 = 0; i9 < ((C7889x) AbstractC1315o.m5662p(this.f7465d0)).f34896t.size(); i9++) {
                ((ByteBuffer) AbstractC1315o.m5662p(this.f7434M.f1841q)).put((byte[]) this.f7465d0.f34896t.get(i9));
            }
            this.f7418C0 = 2;
        }
        int iPosition = ((ByteBuffer) AbstractC1315o.m5662p(this.f7434M.f1841q)).position();
        final C0613M c0613mM19452N = m19452N();
        try {
            interfaceC1739x.mo8209t(new InterfaceC0126Q() { // from class: N0.J
                @Override // p010B0.InterfaceC0126Q
                public final void run() {
                    AbstractC1698K abstractC1698K = this.f7413a;
                    abstractC1698K.f7446S.set(abstractC1698K.m19463i0(c0613mM19452N, abstractC1698K.f7434M, 0));
                }
            });
            int i10 = this.f7446S.get();
            if (i10 == -3) {
                if (mo19183n()) {
                    m8060V0().f7502h = m8058T0();
                }
                return false;
            }
            if (i10 == -5) {
                if (this.f7418C0 == 2) {
                    this.f7434M.mo2111m();
                    this.f7418C0 = 1;
                }
                mo4582v1(c0613mM19452N);
                return true;
            }
            if (this.f7434M.m2114p()) {
                m8060V0().f7502h = m8058T0();
                if (this.f7418C0 == 2) {
                    this.f7434M.mo2111m();
                    this.f7418C0 = 1;
                }
                this.f7431K0 = true;
                if (!this.f7421F0) {
                    m8041B1();
                    return false;
                }
                if (!this.f7477p0) {
                    this.f7423G0 = true;
                    interfaceC1739x.mo8193d(this.f7481t0, 0, 0, 0L, 4);
                    m8053M1();
                }
                return false;
            }
            if (!this.f7421F0 && !this.f7434M.m2116r()) {
                this.f7434M.mo2111m();
                this.f7441P0.f2526d++;
                if (this.f7418C0 == 2) {
                    this.f7418C0 = 1;
                }
                return true;
            }
            C0459i c0459i = this.f7434M;
            long j8 = c0459i.f1843s;
            if (mo8100U1(c0459i)) {
                return true;
            }
            boolean zM2138y = this.f7434M.m2138y();
            if (zM2138y) {
                this.f7434M.f1840p.m2121b(iPosition);
            }
            if (this.f7435M0) {
                e eVarM8060V0 = m8060V0();
                eVarM8060V0.f7498d.m276a(j8, (C7889x) AbstractC1315o.m5662p(this.f7448T));
                eVarM8060V0.f7501g = true;
                this.f7435M0 = false;
            }
            if (this.f7451U0) {
                long j9 = this.f7427I0;
                long j10 = this.f7453V0;
                this.f7455W0 = j9 + j10;
                if (j8 <= j9) {
                    this.f7453V0 = j10 + (j9 - j8) + 1;
                }
                this.f7427I0 = j8;
                this.f7429J0 = j8;
                this.f7451U0 = false;
            }
            this.f7427I0 = Math.max(this.f7427I0, j8);
            long jM19457S = m19457S();
            if (jM19457S == -9223372036854775807L || j8 - m8060V0().f7497c < jM19457S) {
                this.f7429J0 = Math.max(this.f7429J0, j8);
            }
            if (mo19183n() || this.f7434M.m2117s()) {
                m8060V0().f7502h = m8058T0();
            }
            this.f7434M.m2137x();
            if (this.f7434M.m2113o()) {
                mo4573d1(this.f7434M);
            }
            mo8085A1(this.f7434M);
            int iMo8092L0 = mo8092L0(this.f7434M);
            long j11 = j8 + this.f7453V0;
            if (zM2138y) {
                ((InterfaceC1739x) AbstractC1315o.m5662p(interfaceC1739x)).mo8190a(this.f7481t0, 0, this.f7434M.f1840p, j11, iMo8092L0);
            } else {
                ((InterfaceC1739x) AbstractC1315o.m5662p(interfaceC1739x)).mo8193d(this.f7481t0, 0, ((ByteBuffer) AbstractC1315o.m5662p(this.f7434M.f1841q)).limit(), j11, iMo8092L0);
            }
            m8053M1();
            this.f7421F0 = true;
            this.f7418C0 = 0;
            this.f7441P0.f2525c++;
            return true;
        } catch (C0459i.a e9) {
            mo4578r1(e9);
            m8045E1(0);
            m8048G0();
            return true;
        }
    }

    /* JADX INFO: renamed from: F1 */
    private void m8047F1() throws C3917m {
        m8087G1();
        m8120o1();
    }

    /* JADX INFO: renamed from: G0 */
    private void m8048G0() {
        try {
            ((InterfaceC1739x) AbstractC1315o.m5662p(this.f7464c0)).flush();
        } finally {
            mo8089J1();
        }
    }

    /* JADX INFO: renamed from: I0 */
    private boolean m8049I0() {
        if (this.f7464c0 == null) {
            return false;
        }
        if (mo8106Y1()) {
            m8087G1();
            return true;
        }
        if (mo8101V1()) {
            m8048G0();
        } else if (this.f7421F0) {
            this.f7451U0 = true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I1 */
    private void m8050I1() {
        m8052L1();
        this.f7416A0 = false;
        this.f7438O.mo2111m();
        this.f7436N.mo2111m();
        this.f7487z0 = false;
        this.f7444R.m4606d();
    }

    /* JADX INFO: renamed from: J0 */
    private List m8051J0(boolean z8) {
        C7889x c7889x = (C7889x) AbstractC1315o.m5662p(this.f7448T);
        List listMo4562Q0 = mo4562Q0(this.f7426I, c7889x, z8);
        if (!listMo4562Q0.isEmpty() || !z8) {
            return listMo4562Q0;
        }
        List listMo4562Q1 = mo4562Q0(this.f7426I, c7889x, false);
        if (!listMo4562Q1.isEmpty()) {
            AbstractC0172u.m613h("MediaCodecRenderer", "Drm session requires secure decoder for " + c7889x.f34893q + ", but no secure decoder available. Trying to proceed with " + listMo4562Q1 + ".");
        }
        return listMo4562Q1;
    }

    /* JADX INFO: renamed from: L1 */
    private void m8052L1() {
        this.f7427I0 = -9223372036854775807L;
        this.f7429J0 = -9223372036854775807L;
        m8060V0().f7502h = -9223372036854775807L;
        this.f7445R0 = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: M1 */
    private void m8053M1() {
        this.f7481t0 = -1;
        this.f7434M.f1841q = null;
    }

    /* JADX INFO: renamed from: N1 */
    private void m8054N1() {
        this.f7482u0 = -1;
        this.f7483v0 = null;
    }

    /* JADX INFO: renamed from: O1 */
    private void m8055O1(InterfaceC1218n interfaceC1218n) {
        AbstractC1217m.m5391a(this.f7452V, interfaceC1218n);
        this.f7452V = interfaceC1218n;
    }

    /* JADX INFO: renamed from: P1 */
    private void m8056P1(e eVar) {
        this.f7443Q0 = eVar;
        if (eVar.f7497c != -9223372036854775807L) {
            this.f7447S0 = true;
            mo4585x1(eVar.f7497c);
        }
    }

    /* JADX INFO: renamed from: S1 */
    private void m8057S1(InterfaceC1218n interfaceC1218n) {
        AbstractC1217m.m5391a(this.f7454W, interfaceC1218n);
        this.f7454W = interfaceC1218n;
    }

    /* JADX INFO: renamed from: T0 */
    private long m8058T0() {
        return m8060V0().m8144n() ? this.f7429J0 : this.f7427I0;
    }

    /* JADX INFO: renamed from: T1 */
    private boolean m8059T1(long j8) {
        return this.f7460Z == -9223372036854775807L || m19450L().mo245c() - j8 < this.f7460Z;
    }

    /* JADX INFO: renamed from: V0 */
    private e m8060V0() {
        return !this.f7442Q.isEmpty() ? (e) this.f7442Q.getLast() : this.f7443Q0;
    }

    /* JADX INFO: renamed from: c2 */
    protected static boolean m8061c2(C7889x c7889x) {
        int i8 = c7889x.f34875U;
        return i8 == 0 || i8 == 2;
    }

    /* JADX INFO: renamed from: e1 */
    private boolean m8062e1() {
        return this.f7482u0 >= 0;
    }

    /* JADX INFO: renamed from: e2 */
    private void m8063e2(C7889x c7889x) {
        if (this.f7464c0 == null || this.f7420E0 == 3 || getState() == 0) {
            return;
        }
        float fMo4561O0 = mo4561O0(this.f7463b0, (C7889x) AbstractC1315o.m5662p(c7889x), m19458T());
        float f9 = this.f7468g0;
        if (f9 == fMo4561O0 || fMo4561O0 == -1.0f) {
            return;
        }
        if (f9 != -1.0f || fMo4561O0 > this.f7430K) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo4561O0);
            ((InterfaceC1739x) AbstractC1315o.m5662p(this.f7464c0)).mo8192c(bundle);
            this.f7468g0 = fMo4561O0;
        }
    }

    /* JADX INFO: renamed from: f1 */
    private boolean m8064f1() {
        if (!this.f7438O.m8270G()) {
            return true;
        }
        long jM19454P = m19454P();
        return m8070l1(jM19454P, this.f7438O.m8268E()) == m8070l1(jM19454P, this.f7436N.f1843s);
    }

    /* JADX INFO: renamed from: f2 */
    private void m8065f2(AbstractC1397C abstractC1397C) {
        if (this.f7461Z0.equals(abstractC1397C)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            HashSet hashSet = new HashSet(abstractC1397C);
            HashSet hashSet2 = new HashSet();
            AbstractC1435h0 it = this.f7461Z0.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!hashSet.remove(str)) {
                    hashSet2.add(str);
                }
            }
            InterfaceC1739x interfaceC1739xM8090K0 = m8090K0();
            if (interfaceC1739xM8090K0 != null) {
                if (!hashSet2.isEmpty()) {
                    interfaceC1739xM8090K0.mo8199j(new ArrayList(hashSet2));
                }
                if (!hashSet.isEmpty()) {
                    interfaceC1739xM8090K0.mo8195f(new ArrayList(hashSet));
                }
            }
        }
        this.f7461Z0 = abstractC1397C;
    }

    /* JADX INFO: renamed from: g1 */
    private void m8066g1(C7889x c7889x) {
        m8082y0();
        String str = c7889x.f34893q;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f7438O.m8271H(32);
        } else {
            this.f7438O.m8271H(1);
        }
        this.f7486y0 = true;
    }

    /* JADX INFO: renamed from: g2 */
    private void m8067g2() throws C3917m {
        InterfaceC0452b interfaceC0452bMo5257h = ((InterfaceC1218n) AbstractC1315o.m5662p(this.f7454W)).mo5257h();
        if (interfaceC0452bMo5257h instanceof C1189G) {
            try {
                ((MediaCrypto) AbstractC1315o.m5662p(this.f7458Y)).setMediaDrmSession(((C1189G) interfaceC0452bMo5257h).f4715b);
            } catch (MediaCryptoException e9) {
                throw m19448J(e9, this.f7448T, 6006);
            }
        }
        m8055O1(this.f7454W);
        this.f7419D0 = 0;
        this.f7420E0 = 0;
    }

    /* JADX INFO: renamed from: h1 */
    private void m8068h1(C1690C c1690c, MediaCrypto mediaCrypto) {
        boolean z8;
        this.f7471j0 = c1690c;
        C7889x c7889x = (C7889x) AbstractC1315o.m5662p(this.f7448T);
        String str = c1690c.f7397a;
        float fMo4561O0 = mo4561O0(this.f7463b0, c7889x, m19458T());
        if (fMo4561O0 <= this.f7430K) {
            fMo4561O0 = -1.0f;
        }
        long jMo245c = m19450L().mo245c();
        InterfaceC1739x.a aVarMo4565X0 = mo4565X0(c1690c, c7889x, mediaCrypto, fMo4561O0);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 31) {
            b.m8125a(aVarMo4565X0, m19456R());
        }
        try {
            AbstractC0129U.m294a("createCodec:" + str);
            InterfaceC1739x interfaceC1739xMo8210a = this.f7424H.mo8210a(aVarMo4565X0);
            this.f7464c0 = interfaceC1739xMo8210a;
            this.f7479r0 = interfaceC1739xMo8210a.mo8198i(new d());
            AbstractC0129U.m295b();
            long jMo245c2 = m19450L().mo245c();
            if (c1690c.m8023s(this.f7422G, c7889x)) {
                z8 = false;
            } else {
                z8 = false;
                AbstractC0172u.m613h("MediaCodecRenderer", AbstractC0144e0.m332G("Format exceeds selected codec's capabilities [%s, %s]", C7889x.m37037h(c7889x), str));
            }
            this.f7468g0 = fMo4561O0;
            this.f7465d0 = c7889x;
            this.f7472k0 = m8078t0(str);
            this.f7473l0 = m8081w0(str);
            this.f7474m0 = m8079u0(str);
            this.f7477p0 = m8080v0(c1690c);
            if (((InterfaceC1739x) AbstractC1315o.m5662p(this.f7464c0)).mo8194e()) {
                this.f7417B0 = true;
                this.f7418C0 = 1;
                this.f7475n0 = this.f7472k0 != 0 ? true : z8;
            }
            if (getState() == 2) {
                this.f7480s0 = m19450L().mo245c() + 1000;
            }
            this.f7441P0.f2523a++;
            long j8 = jMo245c2 - jMo245c;
            if (i8 >= 31 && !this.f7461Z0.isEmpty()) {
                ((InterfaceC1739x) AbstractC1315o.m5662p(m8090K0())).mo8195f(new ArrayList(this.f7461Z0));
            }
            mo4579s1(str, aVarMo4565X0, jMo245c2, j8);
        } catch (Throwable th) {
            AbstractC0129U.m295b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: i1 */
    private boolean m8069i1() throws C3917m {
        AbstractC1315o.m5667u(this.f7458Y == null);
        InterfaceC1218n interfaceC1218n = this.f7452V;
        InterfaceC0452b interfaceC0452bMo5257h = interfaceC1218n.mo5257h();
        if (AbstractC7844B.m36653a() && C1189G.f4713d && (interfaceC0452bMo5257h instanceof C1189G)) {
            int state = interfaceC1218n.getState();
            if (state == 1) {
                InterfaceC1218n.a aVar = (InterfaceC1218n.a) AbstractC1315o.m5662p(interfaceC1218n.mo5256g());
                throw m19448J(aVar, this.f7448T, aVar.f4830n);
            }
            if (state != 4) {
                return false;
            }
        }
        if (interfaceC0452bMo5257h == null) {
            return interfaceC1218n.mo5256g() != null;
        }
        if (interfaceC0452bMo5257h instanceof C1189G) {
            C1189G c1189g = (C1189G) interfaceC0452bMo5257h;
            try {
                this.f7458Y = new MediaCrypto(c1189g.f4714a, c1189g.f4715b);
            } catch (MediaCryptoException e9) {
                throw m19448J(e9, this.f7448T, 6006);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l1 */
    private boolean m8070l1(long j8, long j9) {
        if (j9 >= j8) {
            return false;
        }
        C7889x c7889x = this.f7450U;
        return (c7889x != null && Objects.equals(c7889x.f34893q, "audio/opus") && AbstractC0237j.m929g(j8, j9)) ? false : true;
    }

    /* JADX INFO: renamed from: m1 */
    private static boolean m8072m1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* JADX INFO: renamed from: p0 */
    private void m8074p0() throws C3917m {
        AbstractC1315o.m5667u(!this.f7431K0);
        C0613M c0613mM19452N = m19452N();
        this.f7436N.mo2111m();
        do {
            this.f7436N.mo2111m();
            int iM19463i0 = m19463i0(c0613mM19452N, this.f7436N, 0);
            if (iM19463i0 == -5) {
                mo4582v1(c0613mM19452N);
                return;
            }
            if (iM19463i0 == -4) {
                if (!this.f7436N.m2114p()) {
                    this.f7427I0 = Math.max(this.f7427I0, this.f7436N.f1843s);
                    if (mo19183n() || this.f7434M.m2117s()) {
                        m8060V0().f7502h = this.f7427I0;
                    }
                    if (this.f7435M0) {
                        C7889x c7889x = (C7889x) AbstractC1315o.m5662p(this.f7448T);
                        this.f7450U = c7889x;
                        if (Objects.equals(c7889x.f34893q, "audio/opus") && !this.f7450U.f34896t.isEmpty()) {
                            this.f7450U = this.f7450U.m37038b().m37119j0(AbstractC0237j.m928f((byte[]) this.f7450U.f34896t.get(0))).m37104U();
                        }
                        mo4584w1(this.f7450U, null);
                        this.f7435M0 = false;
                    }
                    this.f7436N.m2137x();
                    C7889x c7889x2 = this.f7450U;
                    if (c7889x2 != null && Objects.equals(c7889x2.f34893q, "audio/opus")) {
                        if (this.f7436N.m2113o()) {
                            C0459i c0459i = this.f7436N;
                            c0459i.f1839o = this.f7450U;
                            mo4573d1(c0459i);
                        }
                        if (AbstractC0237j.m929g(m19454P(), this.f7436N.f1843s)) {
                            this.f7444R.m4605a(this.f7436N, this.f7450U.f34896t);
                        }
                    }
                    if (!m8064f1()) {
                        break;
                    }
                } else {
                    this.f7431K0 = true;
                    m8060V0().f7502h = this.f7427I0;
                    return;
                }
            } else {
                if (iM19463i0 != -3) {
                    throw new IllegalStateException();
                }
                if (mo19183n()) {
                    m8060V0().f7502h = this.f7427I0;
                    return;
                }
                return;
            }
        } while (this.f7438O.m8266B(this.f7436N));
        this.f7487z0 = true;
    }

    /* JADX INFO: renamed from: p1 */
    private void m8075p1(MediaCrypto mediaCrypto, boolean z8) throws c {
        C7889x c7889x = (C7889x) AbstractC1315o.m5662p(this.f7448T);
        if (this.f7469h0 == null) {
            try {
                List listM8051J0 = m8051J0(z8);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f7469h0 = arrayDeque;
                if (this.f7428J) {
                    arrayDeque.addAll(listM8051J0);
                } else if (!listM8051J0.isEmpty()) {
                    this.f7469h0.add((C1690C) listM8051J0.get(0));
                }
                this.f7470i0 = null;
            } catch (AbstractC1712Z.c e9) {
                throw new c(c7889x, e9, z8, -49998);
            }
        }
        if (this.f7469h0.isEmpty()) {
            throw new c(c7889x, (Throwable) null, z8, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) AbstractC1315o.m5662p(this.f7469h0);
        while (this.f7464c0 == null) {
            C1690C c1690c = (C1690C) AbstractC1315o.m5662p((C1690C) arrayDeque2.peekFirst());
            if (!mo8121q1(c7889x) || !mo8103W1(c1690c)) {
                return;
            }
            try {
                m8068h1(c1690c, mediaCrypto);
            } catch (Exception e10) {
                AbstractC0172u.m614i("MediaCodecRenderer", "Failed to initialize decoder: " + c1690c, e10);
                arrayDeque2.removeFirst();
                c cVar = new c(c7889x, e10, z8, c1690c);
                mo4578r1(cVar);
                if (this.f7470i0 == null) {
                    this.f7470i0 = cVar;
                } else {
                    this.f7470i0 = this.f7470i0.m8128c(cVar);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f7470i0;
                }
            }
        }
        this.f7469h0 = null;
    }

    /* JADX INFO: renamed from: q0 */
    private boolean m8076q0(long j8, long j9) throws C3917m {
        boolean z8;
        AbstractC1315o.m5667u(!this.f7433L0);
        if (this.f7438O.m8270G()) {
            C1729n c1729n = this.f7438O;
            z8 = false;
            if (!mo4558C1(j8, j9, null, c1729n.f1841q, this.f7482u0, 0, c1729n.m8269F(), this.f7438O.m8267D(), m8070l1(m19454P(), this.f7438O.m8268E()), this.f7438O.m2114p(), (C7889x) AbstractC1315o.m5662p(this.f7450U))) {
                return false;
            }
            mo8124y1(this.f7438O.m8268E());
            this.f7438O.mo2111m();
        } else {
            z8 = false;
        }
        if (this.f7431K0) {
            this.f7433L0 = true;
            return z8;
        }
        if (this.f7487z0) {
            AbstractC1315o.m5667u(this.f7438O.m8266B(this.f7436N));
            this.f7487z0 = z8;
        }
        if (this.f7416A0) {
            if (this.f7438O.m8270G()) {
                return true;
            }
            m8082y0();
            this.f7416A0 = z8;
            m8120o1();
            if (!this.f7486y0) {
                return z8;
            }
        }
        m8074p0();
        if (this.f7438O.m8270G()) {
            this.f7438O.m2137x();
        }
        if (this.f7438O.m8270G() || this.f7431K0 || this.f7416A0) {
            return true;
        }
        return z8;
    }

    /* JADX INFO: renamed from: s0 */
    private void m8077s0(MediaFormat mediaFormat) {
        if (this.f7461Z0.isEmpty()) {
            return;
        }
        C3880b c3880bM19471a = C3880b.m19466d(mediaFormat, this.f7461Z0).m19471a();
        if (c3880bM19471a.equals(this.f7459Y0)) {
            return;
        }
        this.f7459Y0 = c3880bM19471a;
        mo4580t1(c3880bM19471a);
    }

    /* JADX INFO: renamed from: t0 */
    private int m8078t0(String str) {
        if (!AbstractC7844B.m36653a()) {
            return 0;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = Build.MODEL;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i8 < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
            String str3 = Build.DEVICE;
            if ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: u0 */
    private static boolean m8079u0(String str) {
        return AbstractC7844B.m36653a() && Build.VERSION.SDK_INT == 23 && "OMX.google.vorbis.decoder".equals(str);
    }

    /* JADX INFO: renamed from: v0 */
    private static boolean m8080v0(C1690C c1690c) {
        if (!AbstractC7844B.m36653a()) {
            return false;
        }
        String str = c1690c.f7397a;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i8 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && c1690c.f7403g;
        }
        return true;
    }

    /* JADX INFO: renamed from: w0 */
    private static boolean m8081w0(String str) {
        return AbstractC7844B.m36653a() && Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: y0 */
    private void m8082y0() {
        this.f7486y0 = false;
        m8050I1();
    }

    /* JADX INFO: renamed from: z0 */
    private boolean m8083z0() {
        if (this.f7421F0) {
            this.f7419D0 = 1;
            if (mo8106Y1()) {
                this.f7420E0 = 3;
                return false;
            }
            this.f7420E0 = 1;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a, androidx.media3.exoplayer.InterfaceC3854J0
    /* JADX INFO: renamed from: A */
    public final int mo8084A() {
        return 8;
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a, androidx.media3.exoplayer.C3848G0.b
    /* JADX INFO: renamed from: B */
    public void mo4557B(int i8, Object obj) {
        if (i8 == 11) {
            this.f7456X = (InterfaceC3852I0.a) AbstractC1315o.m5662p((InterfaceC3852I0.a) obj);
            return;
        }
        if (i8 != 21) {
            if (i8 != 22) {
                super.mo4557B(i8, obj);
                return;
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    m8065f2((AbstractC1397C) AbstractC1315o.m5662p(obj));
                    return;
                }
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f7457X0 = (C3880b) AbstractC1315o.m5662p(obj);
            InterfaceC1739x interfaceC1739xM8090K0 = m8090K0();
            if (interfaceC1739xM8090K0 != null) {
                interfaceC1739xM8090K0.mo8192c(this.f7457X0.m19470f());
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    protected abstract boolean mo4558C1(long j8, long j9, InterfaceC1739x interfaceC1739x, ByteBuffer byteBuffer, int i8, int i9, int i10, long j10, boolean z8, boolean z9, C7889x c7889x);

    /* JADX INFO: renamed from: E0 */
    public void m8086E0() {
        this.f7449T0 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G1 */
    protected void m8087G1() {
        try {
            InterfaceC1739x interfaceC1739x = this.f7464c0;
            if (interfaceC1739x != null) {
                interfaceC1739x.mo8191b();
                this.f7441P0.f2524b++;
                mo4581u1(((C1690C) AbstractC1315o.m5662p(this.f7471j0)).f7397a);
            }
            this.f7464c0 = null;
            try {
                MediaCrypto mediaCrypto = this.f7458Y;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f7458Y = null;
                m8055O1(null);
                m8091K1();
            }
        } catch (Throwable th) {
            this.f7464c0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.f7458Y;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f7458Y = null;
                m8055O1(null);
                m8091K1();
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    protected final boolean m8088H0() throws C3917m {
        boolean zM8049I0 = m8049I0();
        if (zM8049I0) {
            m8120o1();
        }
        return zM8049I0;
    }

    /* JADX INFO: renamed from: H1 */
    protected abstract void mo4560H1();

    /* JADX INFO: renamed from: J1 */
    protected void mo8089J1() {
        m8053M1();
        m8054N1();
        m8052L1();
        this.f7480s0 = -9223372036854775807L;
        this.f7423G0 = false;
        this.f7478q0 = -9223372036854775807L;
        this.f7421F0 = false;
        this.f7475n0 = false;
        this.f7476o0 = false;
        this.f7485x0 = false;
        this.f7484w0 = false;
        this.f7419D0 = 0;
        this.f7420E0 = 0;
        this.f7418C0 = this.f7417B0 ? 1 : 0;
        this.f7451U0 = false;
        this.f7453V0 = 0L;
        this.f7455W0 = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: K0 */
    protected final InterfaceC1739x m8090K0() {
        return this.f7464c0;
    }

    /* JADX INFO: renamed from: K1 */
    protected void m8091K1() {
        mo8089J1();
        this.f7439O0 = null;
        this.f7469h0 = null;
        this.f7471j0 = null;
        this.f7465d0 = null;
        this.f7466e0 = null;
        this.f7467f0 = false;
        this.f7425H0 = false;
        this.f7468g0 = -1.0f;
        this.f7472k0 = 0;
        this.f7473l0 = false;
        this.f7474m0 = false;
        this.f7477p0 = false;
        this.f7479r0 = false;
        this.f7417B0 = false;
        this.f7418C0 = 0;
    }

    /* JADX INFO: renamed from: L0 */
    protected int mo8092L0(C0459i c0459i) {
        return 0;
    }

    /* JADX INFO: renamed from: M0 */
    protected final C1690C m8093M0() {
        return this.f7471j0;
    }

    /* JADX INFO: renamed from: N0 */
    protected final C7889x m8094N0() {
        return this.f7465d0;
    }

    /* JADX INFO: renamed from: O0 */
    protected abstract float mo4561O0(float f9, C7889x c7889x, C7889x[] c7889xArr);

    /* JADX INFO: renamed from: P0 */
    protected final MediaFormat m8095P0() {
        return this.f7466e0;
    }

    /* JADX INFO: renamed from: Q0 */
    protected abstract List mo4562Q0(InterfaceC1703P interfaceC1703P, C7889x c7889x, boolean z8);

    /* JADX INFO: renamed from: Q1 */
    protected final void m8096Q1() {
        this.f7437N0 = true;
    }

    /* JADX INFO: renamed from: R0 */
    protected long mo4563R0(long j8, long j9, boolean z8) {
        return super.mo8118o(j8, j9);
    }

    /* JADX INFO: renamed from: R1 */
    protected final void m8097R1(C3917m c3917m) {
        this.f7439O0 = c3917m;
    }

    /* JADX INFO: renamed from: S0 */
    protected long m8098S0() {
        return this.f7427I0;
    }

    /* JADX INFO: renamed from: U0 */
    protected long m8099U0() {
        return this.f7443Q0.f7502h;
    }

    /* JADX INFO: renamed from: U1 */
    protected boolean mo8100U1(C0459i c0459i) {
        if (!m8108Z1(c0459i)) {
            return false;
        }
        c0459i.mo2111m();
        this.f7441P0.f2526d++;
        return true;
    }

    /* JADX INFO: renamed from: V1 */
    protected boolean mo8101V1() {
        return this.f7421F0;
    }

    /* JADX INFO: renamed from: W0 */
    protected final long m8102W0() {
        return this.f7445R0;
    }

    /* JADX INFO: renamed from: W1 */
    protected boolean mo8103W1(C1690C c1690c) {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: X */
    protected void mo4564X() {
        this.f7448T = null;
        m8056P1(e.f7494i);
        this.f7442Q.clear();
        if (this.f7486y0) {
            m8082y0();
        } else {
            m8049I0();
        }
    }

    /* JADX INFO: renamed from: X0 */
    protected abstract InterfaceC1739x.a mo4565X0(C1690C c1690c, C7889x c7889x, MediaCrypto mediaCrypto, float f9);

    /* JADX INFO: renamed from: X1 */
    protected boolean m8104X1() {
        return false;
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: Y */
    protected void mo4566Y(boolean z8, boolean z9) {
        this.f7441P0 = new C0627c();
    }

    /* JADX INFO: renamed from: Y0 */
    protected final long m8105Y0() {
        return this.f7443Q0.f7497c;
    }

    /* JADX INFO: renamed from: Y1 */
    protected boolean mo8106Y1() {
        int i8 = this.f7420E0;
        if (i8 == 3 || ((this.f7473l0 && !this.f7425H0) || (this.f7474m0 && (this.f7423G0 || this.f7419D0 == 1)))) {
            return true;
        }
        if (i8 != 2) {
            return false;
        }
        try {
            m8067g2();
            return false;
        } catch (C3917m e9) {
            AbstractC0172u.m614i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e9);
            return true;
        }
    }

    /* JADX INFO: renamed from: Z0 */
    protected final long m8107Z0() {
        return this.f7443Q0.f7496b;
    }

    /* JADX INFO: renamed from: Z1 */
    protected boolean m8108Z1(C0459i c0459i) {
        return false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3854J0
    /* JADX INFO: renamed from: a */
    public final int mo7491a(C7889x c7889x) throws C3917m {
        try {
            return mo4570b2(this.f7426I, c7889x);
        } catch (AbstractC1712Z.c e9) {
            throw m19448J(e9, c7889x, 4002);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: a0 */
    protected void mo4567a0(long j8, boolean z8, boolean z9) throws C3917m {
        if (!this.f7442Q.isEmpty()) {
            this.f7443Q0 = (e) this.f7442Q.getLast();
        }
        this.f7442Q.clear();
        if (z9) {
            this.f7431K0 = false;
            this.f7433L0 = false;
            this.f7437N0 = false;
            if (this.f7486y0) {
                m8050I1();
            } else {
                m8088H0();
            }
            if (this.f7443Q0.f7498d.m281l() > 0) {
                this.f7435M0 = true;
            }
            this.f7443Q0.f7498d.m277c();
            this.f7443Q0.f7501g = false;
        }
    }

    /* JADX INFO: renamed from: a1 */
    protected float m8109a1() {
        return this.f7462a0;
    }

    /* JADX INFO: renamed from: a2 */
    protected boolean mo4568a2(C7889x c7889x) {
        return false;
    }

    /* JADX INFO: renamed from: b1 */
    protected long m8110b1() {
        return this.f7453V0;
    }

    /* JADX INFO: renamed from: b2 */
    protected abstract int mo4570b2(InterfaceC1703P interfaceC1703P, C7889x c7889x);

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: c */
    public boolean mo4571c() {
        return this.f7433L0;
    }

    /* JADX INFO: renamed from: c1 */
    protected final InterfaceC3852I0.a m8111c1() {
        return this.f7456X;
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: d0 */
    protected void mo4572d0() {
        try {
            m8082y0();
            m8087G1();
        } finally {
            m8057S1(null);
        }
    }

    /* JADX INFO: renamed from: d1 */
    protected abstract void mo4573d1(C0459i c0459i);

    /* JADX INFO: renamed from: d2 */
    protected final void m8112d2() {
        m8063e2(this.f7465d0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void mo7492g0(p463y0.C7889x[] r14, long r15, long r17, p145Q0.InterfaceC2039G.b r19) {
        /*
            r13 = this;
            long r7 = r13.m19457S()
            Q0.g0 r14 = r13.mo19181h()
            java.lang.Object r14 = p086J4.AbstractC1315o.m5662p(r14)
            Q0.g0 r14 = (p145Q0.InterfaceC2071g0) r14
            int r9 = r14.mo9738b()
            N0.K$e r14 = r13.f7443Q0
            long r0 = p118N0.AbstractC1698K.e.m8136f(r14)
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r14 != 0) goto L3a
            N0.K$e r0 = new N0.K$e
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9)
            r13.m8056P1(r0)
            boolean r14 = r13.f7449T0
            if (r14 == 0) goto L70
            r13.mo4588z1()
            return
        L3a:
            java.util.ArrayDeque r14 = r13.f7442Q
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L71
            long r0 = r13.f7427I0
            int r14 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r14 == 0) goto L52
            long r2 = r13.f7445R0
            int r14 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r14 == 0) goto L71
            int r14 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r14 < 0) goto L71
        L52:
            N0.K$e r0 = new N0.K$e
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9)
            r13.m8056P1(r0)
            N0.K$e r14 = r13.f7443Q0
            long r0 = p118N0.AbstractC1698K.e.m8136f(r14)
            int r14 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r14 == 0) goto L70
            r13.mo4588z1()
        L70:
            return
        L71:
            java.util.ArrayDeque r14 = r13.f7442Q
            N0.K$e r0 = new N0.K$e
            long r1 = r13.f7427I0
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9)
            r14.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p118N0.AbstractC1698K.mo7492g0(y0.x[], long, long, Q0.G$b):void");
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: h0 */
    protected void mo8113h0(AbstractC7856N abstractC7856N) {
        m8060V0().f7499e = m19457S();
    }

    /* JADX INFO: renamed from: h2 */
    protected final void m8114h2(long j8) {
        C7889x c7889x = (C7889x) this.f7443Q0.f7498d.m280j(j8);
        if (c7889x == null && this.f7447S0 && this.f7466e0 != null) {
            c7889x = (C7889x) this.f7443Q0.f7498d.m279i();
        }
        if (c7889x != null) {
            this.f7450U = c7889x;
        } else if (!this.f7467f0 || this.f7450U == null) {
            return;
        }
        mo4584w1((C7889x) AbstractC1315o.m5662p(this.f7450U), this.f7466e0);
        this.f7467f0 = false;
        this.f7447S0 = false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: i */
    public void mo7493i(long j8, long j9) throws C3917m {
        boolean z8 = false;
        if (this.f7437N0) {
            this.f7437N0 = false;
            m8041B1();
        }
        C3917m c3917m = this.f7439O0;
        if (c3917m != null) {
            this.f7439O0 = null;
            throw c3917m;
        }
        try {
            if (this.f7433L0) {
                mo4560H1();
                return;
            }
            if (this.f7448T != null || m8045E1(2)) {
                m8120o1();
                if (this.f7486y0) {
                    AbstractC0129U.m294a("bypassRender");
                    while (m8076q0(j8, j9)) {
                    }
                    AbstractC0129U.m295b();
                } else if (this.f7464c0 != null) {
                    long jMo245c = m19450L().mo245c();
                    AbstractC0129U.m294a("drainAndFeed");
                    while (m8042C0(j8, j9) && m8059T1(jMo245c)) {
                    }
                    while (m8046F0() && m8059T1(jMo245c)) {
                    }
                    AbstractC0129U.m295b();
                } else {
                    this.f7441P0.f2526d += m19464k0(j8);
                    m8045E1(1);
                }
                this.f7441P0.m2872c();
            }
        } catch (MediaCodec.CryptoException e9) {
            throw m19448J(e9, this.f7448T, AbstractC0144e0.m382d0(e9.getErrorCode()));
        } catch (IllegalStateException e10) {
            if (!m8072m1(e10)) {
                throw e10;
            }
            mo4578r1(e10);
            if ((e10 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e10).isRecoverable()) {
                z8 = true;
            }
            if (z8) {
                m8087G1();
            }
            C1688A c1688aMo8123x0 = mo8123x0(e10, m8093M0());
            throw m19449K(c1688aMo8123x0, this.f7448T, z8, c1688aMo8123x0.f7395p == 1101 ? 4006 : 4003);
        }
    }

    /* JADX INFO: renamed from: j1 */
    protected final boolean m8115j1() {
        return this.f7486y0;
    }

    /* JADX INFO: renamed from: k1 */
    protected final boolean m8116k1(C7889x c7889x) {
        return this.f7454W == null && mo4568a2(c7889x);
    }

    /* JADX INFO: renamed from: n1 */
    protected final boolean m8117n1() {
        if (this.f7448T == null) {
            return false;
        }
        if (m19461W() || m8062e1()) {
            return true;
        }
        return this.f7480s0 != -9223372036854775807L && m19450L().mo245c() < this.f7480s0;
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a, androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: o */
    public final long mo8118o(long j8, long j9) {
        return mo4563R0(j8, j9, this.f7479r0);
    }

    /* JADX INFO: renamed from: o0 */
    protected final void m8119o0(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f7457X0.m19467b(mediaFormat);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX INFO: renamed from: o1 */
    protected final void m8120o1() throws C3917m {
        C7889x c7889x;
        boolean z8;
        if (this.f7464c0 != null || this.f7486y0 || (c7889x = this.f7448T) == null) {
            return;
        }
        if (m8116k1(c7889x)) {
            m8066g1(c7889x);
            return;
        }
        m8055O1(this.f7454W);
        if (this.f7452V == null || m8069i1()) {
            try {
                InterfaceC1218n interfaceC1218n = this.f7452V;
                if (interfaceC1218n == null || !(interfaceC1218n.getState() == 3 || this.f7452V.getState() == 4)) {
                    z8 = false;
                } else if (this.f7452V.mo5255f((String) AbstractC1315o.m5662p(c7889x.f34893q))) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                m8075p1(this.f7458Y, z8);
            } catch (c e9) {
                throw m19448J(e9, c7889x, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f7458Y;
        if (mediaCrypto == null || this.f7464c0 != null) {
            return;
        }
        mediaCrypto.release();
        this.f7458Y = null;
    }

    /* JADX INFO: renamed from: q1 */
    protected boolean mo8121q1(C7889x c7889x) {
        return true;
    }

    /* JADX INFO: renamed from: r0 */
    protected abstract C0628d mo4577r0(C1690C c1690c, C7889x c7889x, C7889x c7889x2, boolean z8);

    /* JADX INFO: renamed from: r1 */
    protected abstract void mo4578r1(Exception exc);

    /* JADX INFO: renamed from: s1 */
    protected abstract void mo4579s1(String str, InterfaceC1739x.a aVar, long j8, long j9);

    /* JADX INFO: renamed from: t1 */
    protected abstract void mo4580t1(C3880b c3880b);

    /* JADX INFO: renamed from: u1 */
    protected abstract void mo4581u1(String str);

    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    /* JADX INFO: renamed from: v1 */
    protected C0628d mo4582v1(C0613M c0613m) throws C3917m {
        int i8;
        boolean z8 = true;
        this.f7435M0 = true;
        C7889x c7889xM37104U = (C7889x) AbstractC1315o.m5662p(c0613m.f2482b);
        String str = c7889xM37104U.f34893q;
        if (str == null) {
            throw m19448J(new IllegalArgumentException("Sample MIME type is null."), c7889xM37104U, 4005);
        }
        if ((Objects.equals(str, "video/av01") || Objects.equals(c7889xM37104U.f34893q, "video/x-vnd.on2.vp9") || (Objects.equals(c7889xM37104U.f34893q, "video/dolby-vision") && Objects.equals(AbstractC0151i.m494v(c7889xM37104U), "video/av01"))) && !c7889xM37104U.f34896t.isEmpty()) {
            c7889xM37104U = c7889xM37104U.m37038b().m37126q0(null).m37104U();
        }
        C7889x c7889x = c7889xM37104U;
        m8057S1(c0613m.f2481a);
        this.f7448T = c7889x;
        if (this.f7486y0) {
            this.f7416A0 = true;
            return null;
        }
        InterfaceC1739x interfaceC1739x = this.f7464c0;
        if (interfaceC1739x == null) {
            this.f7469h0 = null;
            m8120o1();
            return null;
        }
        C1690C c1690c = (C1690C) AbstractC1315o.m5662p(this.f7471j0);
        C7889x c7889x2 = (C7889x) AbstractC1315o.m5662p(this.f7465d0);
        if (m8043D0(c1690c, c7889x, this.f7452V, this.f7454W)) {
            m8039A0();
            return new C0628d(c1690c.f7397a, c7889x2, c7889x, 0, 128);
        }
        boolean z9 = this.f7454W != this.f7452V;
        C0628d c0628dMo4577r0 = mo4577r0(c1690c, c7889x2, c7889x, m8060V0().f7501g);
        int i9 = c0628dMo4577r0.f2538d;
        if (i9 != 0) {
            if (i9 == 1) {
                m8063e2(c7889x);
                this.f7465d0 = c7889x;
                if (!z9 ? !m8083z0() : !m8040B0()) {
                    i8 = 2;
                }
            } else if (i9 == 2) {
                m8063e2(c7889x);
                this.f7417B0 = true;
                this.f7418C0 = 1;
                int i10 = this.f7472k0;
                if (i10 != 2 && (i10 != 1 || c7889x.f34900x != c7889x2.f34900x || c7889x.f34901y != c7889x2.f34901y)) {
                    z8 = false;
                }
                this.f7475n0 = z8;
                this.f7465d0 = c7889x;
                if (z9 && !m8040B0()) {
                    i8 = 2;
                }
            } else {
                if (i9 != 3) {
                    throw new IllegalStateException();
                }
                m8063e2(c7889x);
                this.f7465d0 = c7889x;
                if (z9 && !m8040B0()) {
                    i8 = 2;
                }
            }
            return (c0628dMo4577r0.f2538d != 0 || (this.f7464c0 == interfaceC1739x && this.f7420E0 != 3)) ? c0628dMo4577r0 : new C0628d(c1690c.f7397a, c7889x2, c7889x, 0, i8);
        }
        m8039A0();
        i8 = 0;
        if (c0628dMo4577r0.f2538d != 0) {
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a, androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: w */
    public void mo8122w(float f9, float f10) {
        this.f7462a0 = f9;
        this.f7463b0 = f10;
        m8063e2(this.f7465d0);
    }

    /* JADX INFO: renamed from: w1 */
    protected abstract void mo4584w1(C7889x c7889x, MediaFormat mediaFormat);

    /* JADX INFO: renamed from: x0 */
    protected C1688A mo8123x0(Throwable th, C1690C c1690c) {
        return new C1688A(th, c1690c);
    }

    /* JADX INFO: renamed from: y1 */
    protected void mo8124y1(long j8) {
        this.f7445R0 = Math.max(j8, this.f7445R0);
        while (!this.f7442Q.isEmpty() && j8 >= ((e) this.f7442Q.peek()).f7495a) {
            m8056P1((e) AbstractC1315o.m5662p((e) this.f7442Q.poll()));
            mo4588z1();
        }
    }

    /* JADX INFO: renamed from: N0.K$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c extends Exception {

        /* JADX INFO: renamed from: n */
        public final String f7488n;

        /* JADX INFO: renamed from: o */
        public final boolean f7489o;

        /* JADX INFO: renamed from: p */
        public final C1690C f7490p;

        /* JADX INFO: renamed from: q */
        public final String f7491q;

        /* JADX INFO: renamed from: r */
        public final c f7492r;

        public c(C7889x c7889x, Throwable th, boolean z8, int i8) {
            this("Decoder init failed: [" + i8 + "], " + c7889x, th, c7889x.f34893q, z8, null, m8127b(i8), null);
        }

        /* JADX INFO: renamed from: b */
        private static String m8127b(int i8) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i8 < 0 ? "neg_" : "") + Math.abs(i8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public c m8128c(c cVar) {
            return new c(getMessage(), getCause(), this.f7488n, this.f7489o, this.f7490p, this.f7491q, cVar);
        }

        public c(C7889x c7889x, Throwable th, boolean z8, C1690C c1690c) {
            this("Decoder init failed: " + c1690c.f7397a + ", " + c7889x, th, c7889x.f34893q, z8, c1690c, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
        }

        private c(String str, Throwable th, String str2, boolean z8, C1690C c1690c, String str3, c cVar) {
            super(str, th);
            this.f7488n = str2;
            this.f7489o = z8;
            this.f7490p = c1690c;
            this.f7491q = str3;
            this.f7492r = cVar;
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: e0 */
    protected void mo4574e0() {
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: f0 */
    protected void mo4576f0() {
    }

    /* JADX INFO: renamed from: z1 */
    protected void mo4588z1() {
    }

    /* JADX INFO: renamed from: A1 */
    protected void mo8085A1(C0459i c0459i) {
    }

    /* JADX INFO: renamed from: x1 */
    protected void mo4585x1(long j8) {
    }
}
