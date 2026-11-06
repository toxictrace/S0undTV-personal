package p217Y0;

import androidx.media3.exoplayer.AbstractC3878a;
import java.nio.ByteBuffer;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p046F0.C0459i;
import p055G0.AbstractC0619T;
import p463y0.C7889x;

/* JADX INFO: renamed from: Y0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2932b extends AbstractC3878a {

    /* JADX INFO: renamed from: G */
    private final C0459i f12282G;

    /* JADX INFO: renamed from: H */
    private final C0118I f12283H;

    /* JADX INFO: renamed from: I */
    private InterfaceC2931a f12284I;

    /* JADX INFO: renamed from: J */
    private long f12285J;

    public C2932b() {
        super(6);
        this.f12282G = new C0459i(1);
        this.f12283H = new C0118I();
    }

    /* JADX INFO: renamed from: m0 */
    private float[] m13622m0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f12283H.m176g0(byteBuffer.array(), byteBuffer.limit());
        this.f12283H.m179i0(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i8 = 0; i8 < 3; i8++) {
            fArr[i8] = Float.intBitsToFloat(this.f12283H.m146G());
        }
        return fArr;
    }

    /* JADX INFO: renamed from: n0 */
    private void m13623n0() {
        InterfaceC2931a interfaceC2931a = this.f12284I;
        if (interfaceC2931a != null) {
            interfaceC2931a.mo13621e();
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a, androidx.media3.exoplayer.C3848G0.b
    /* JADX INFO: renamed from: B */
    public void mo4557B(int i8, Object obj) {
        if (i8 == 8) {
            this.f12284I = (InterfaceC2931a) obj;
        } else {
            super.mo4557B(i8, obj);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: X */
    protected void mo4564X() {
        m13623n0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3854J0
    /* JADX INFO: renamed from: a */
    public int mo7491a(C7889x c7889x) {
        return "application/x-camera-motion".equals(c7889x.f34893q) ? AbstractC0619T.m2822a(4) : AbstractC0619T.m2822a(0);
    }

    @Override // androidx.media3.exoplayer.AbstractC3878a
    /* JADX INFO: renamed from: a0 */
    protected void mo4567a0(long j8, boolean z8, boolean z9) {
        this.f12285J = Long.MIN_VALUE;
        m13623n0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: c */
    public boolean mo4571c() {
        return mo19183n();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: f */
    public boolean mo4575f() {
        return true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0, androidx.media3.exoplayer.InterfaceC3854J0
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.InterfaceC3852I0
    /* JADX INFO: renamed from: i */
    public void mo7493i(long j8, long j9) {
        while (!mo19183n() && this.f12285J < 100000 + j8) {
            this.f12282G.mo2111m();
            if (m19463i0(m19452N(), this.f12282G, 0) != -4 || this.f12282G.m2114p()) {
                return;
            }
            long j10 = this.f12282G.f1843s;
            this.f12285J = j10;
            boolean z8 = j10 < m19454P();
            if (this.f12284I != null && !z8) {
                this.f12282G.m2137x();
                float[] fArrM13622m0 = m13622m0((ByteBuffer) AbstractC0144e0.m396i(this.f12282G.f1841q));
                if (fArrM13622m0 != null) {
                    ((InterfaceC2931a) AbstractC0144e0.m396i(this.f12284I)).mo13620a(this.f12285J - m19459U(), fArrM13622m0);
                }
            }
        }
    }
}
