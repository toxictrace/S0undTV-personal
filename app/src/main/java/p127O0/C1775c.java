package p127O0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC3878a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p010B0.AbstractC0144e0;
import p055G0.AbstractC0619T;
import p055G0.C0613M;
import p086J4.AbstractC1315o;
import p145Q0.InterfaceC2039G;
import p319i1.C6292d;
import p319i1.InterfaceC6291c;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: O0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1775c extends AbstractC3878a implements Handler.Callback {

    /* JADX INFO: renamed from: G */
    private final InterfaceC1773a f7812G;

    /* JADX INFO: renamed from: H */
    private final InterfaceC1774b f7813H;

    /* JADX INFO: renamed from: I */
    private final Handler f7814I;

    /* JADX INFO: renamed from: J */
    private final C6292d f7815J;

    /* JADX INFO: renamed from: K */
    private final boolean f7816K;

    /* JADX INFO: renamed from: L */
    private InterfaceC6291c f7817L;

    /* JADX INFO: renamed from: M */
    private boolean f7818M;

    /* JADX INFO: renamed from: N */
    private boolean f7819N;

    /* JADX INFO: renamed from: O */
    private long f7820O;

    /* JADX INFO: renamed from: P */
    private C7847E f7821P;

    /* JADX INFO: renamed from: Q */
    private long f7822Q;

    public C1775c(InterfaceC1774b interfaceC1774b, Looper looper) {
        this(interfaceC1774b, looper, InterfaceC1773a.f7811a);
    }

    /* JADX INFO: renamed from: m0 */
    private void m8450m0(C7847E c7847e, List list) {
        for (int i8 = 0; i8 < c7847e.m36748j(); i8++) {
            C7889x c7889xMo863a = c7847e.m36743e(i8).mo863a();
            if (c7889xMo863a == null || !this.f7812G.mo8447a(c7889xMo863a)) {
                list.add(c7847e.m36743e(i8));
            } else {
                InterfaceC6291c interfaceC6291cMo8448b = this.f7812G.mo8448b(c7889xMo863a);
                byte[] bArr = (byte[]) AbstractC1315o.m5662p(c7847e.m36743e(i8).mo865c());
                this.f7815J.mo2111m();
                this.f7815J.m2136w(bArr.length);
                ((ByteBuffer) AbstractC0144e0.m396i(this.f7815J.f1841q)).put(bArr);
                this.f7815J.m2137x();
                C7847E c7847eMo31216a = interfaceC6291cMo8448b.mo31216a(this.f7815J);
                if (c7847eMo31216a != null) {
                    m8450m0(c7847eMo31216a, list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    private long m8451n0(long j8) {
        AbstractC1315o.m5667u(j8 != -9223372036854775807L);
        AbstractC1315o.m5667u(this.f7822Q != -9223372036854775807L);
        return j8 - this.f7822Q;
    }

    /* JADX INFO: renamed from: o0 */
    private void m8452o0(C7847E c7847e) {
        Handler handler = this.f7814I;
        if (handler != null) {
            handler.obtainMessage(1, c7847e).sendToTarget();
        } else {
            m8453p0(c7847e);
        }
    }

    /* JADX INFO: renamed from: p0 */
    private void m8453p0(C7847E c7847e) {
        this.f7813H.mo8449j(c7847e);
    }

    /* JADX INFO: renamed from: q0 */
    private boolean m8454q0(long j8) {
        boolean z8;
        C7847E c7847e = this.f7821P;
        if (c7847e == null || (!this.f7816K && c7847e.f34436b > m8451n0(j8))) {
            z8 = false;
        } else {
            m8452o0(this.f7821P);
            this.f7821P = null;
            z8 = true;
        }
        if (this.f7818M && this.f7821P == null) {
            this.f7819N = true;
        }
        return z8;
    }

    /* JADX INFO: renamed from: r0 */
    private void m8455r0(long j8) {
        if (this.f7818M || this.f7821P != null) {
            return;
        }
        this.f7815J.mo2111m();
        C0613M c0613mM19452N = m19452N();
        int iM19463i0 = m19463i0(c0613mM19452N, this.f7815J, 5);
        if (iM19463i0 != -3 || this.f7815J.m2114p()) {
            if (iM19463i0 != -4 || this.f7815J.m2114p()) {
                if (iM19463i0 == -4 || iM19463i0 == -3) {
                    long jM19457S = m19457S();
                    long jM19459U = j8 - m19459U();
                    if (jM19457S == -9223372036854775807L || jM19459U < jM19457S - 1000000) {
                        return;
                    }
                }
            } else if (!this.f7816K && j8 < this.f7815J.f1843s - 1000000) {
                return;
            }
            int iM19463i1 = m19463i0(c0613mM19452N, this.f7815J, 0);
            if (iM19463i1 != -4) {
                if (iM19463i1 == -5) {
                    this.f7820O = ((C7889x) AbstractC1315o.m5662p(c0613mM19452N.f2482b)).f34898v;
                    return;
                }
                return;
            }
            if (this.f7815J.m2114p()) {
                this.f7818M = true;
                return;
            }
            if (this.f7815J.f1843s >= m19454P()) {
                C6292d c6292d = this.f7815J;
                c6292d.f28065w = this.f7820O;
                c6292d.m2137x();
                C7847E c7847eMo31216a = ((InterfaceC6291c) AbstractC0144e0.m396i(this.f7817L)).mo31216a(this.f7815J);
                if (c7847eMo31216a != null) {
                    ArrayList arrayList = new ArrayList(c7847eMo31216a.m36748j());
                    m8450m0(c7847eMo31216a, arrayList);
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    this.f7821P = new C7847E(m8451n0(this.f7815J.f1843s), arrayList);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: X */
    protected void mo4564X() {
        this.f7821P = null;
        this.f7817L = null;
        this.f7822Q = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3854J0
    /* JADX INFO: renamed from: a */
    public int mo7491a(C7889x c7889x) {
        if (this.f7812G.mo8447a(c7889x)) {
            return AbstractC0619T.m2822a(c7889x.f34875U == 0 ? 4 : 2);
        }
        return AbstractC0619T.m2822a(0);
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: a0 */
    protected void mo4567a0(long j8, boolean z8, boolean z9) {
        this.f7821P = null;
        this.f7818M = false;
        this.f7819N = false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: c */
    public boolean mo4571c() {
        return this.f7819N;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: f */
    public boolean mo4575f() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: g0 */
    protected void mo7492g0(C7889x[] c7889xArr, long j8, long j9, InterfaceC2039G.b bVar) {
        this.f7817L = this.f7812G.mo8448b(c7889xArr[0]);
        C7847E c7847e = this.f7821P;
        if (c7847e != null) {
            this.f7821P = c7847e.m36742c((c7847e.f34436b + this.f7822Q) - j9);
        }
        this.f7822Q = j9;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0, androidx.media3.exoplayer.InterfaceC3854J0
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        m8453p0((C7847E) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: i */
    public void mo7493i(long j8, long j9) {
        boolean zM8454q0 = true;
        while (zM8454q0) {
            m8455r0(j8);
            zM8454q0 = m8454q0(j8);
        }
    }

    public C1775c(InterfaceC1774b interfaceC1774b, Looper looper, InterfaceC1773a interfaceC1773a) {
        this(interfaceC1774b, looper, interfaceC1773a, false);
    }

    public C1775c(InterfaceC1774b interfaceC1774b, Looper looper, InterfaceC1773a interfaceC1773a, boolean z8) {
        super(5);
        this.f7813H = (InterfaceC1774b) AbstractC1315o.m5662p(interfaceC1774b);
        this.f7814I = looper == null ? null : AbstractC0144e0.m447z(looper, this);
        this.f7812G = (InterfaceC1773a) AbstractC1315o.m5662p(interfaceC1773a);
        this.f7816K = z8;
        this.f7815J = new C6292d();
        this.f7822Q = -9223372036854775807L;
    }
}
