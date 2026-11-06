package androidx.media3.exoplayer;

import android.os.SystemClock;
import p010B0.AbstractC0144e0;
import p055G0.InterfaceC0614N;
import p131O4.AbstractC1800j;
import p463y0.C7843A;

/* JADX INFO: renamed from: androidx.media3.exoplayer.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3882c implements InterfaceC0614N {

    /* JADX INFO: renamed from: a */
    private final float f17662a;

    /* JADX INFO: renamed from: b */
    private final float f17663b;

    /* JADX INFO: renamed from: c */
    private final long f17664c;

    /* JADX INFO: renamed from: d */
    private final float f17665d;

    /* JADX INFO: renamed from: e */
    private final long f17666e;

    /* JADX INFO: renamed from: f */
    private final long f17667f;

    /* JADX INFO: renamed from: g */
    private final float f17668g;

    /* JADX INFO: renamed from: h */
    private long f17669h;

    /* JADX INFO: renamed from: i */
    private long f17670i;

    /* JADX INFO: renamed from: j */
    private long f17671j;

    /* JADX INFO: renamed from: k */
    private long f17672k;

    /* JADX INFO: renamed from: l */
    private long f17673l;

    /* JADX INFO: renamed from: m */
    private long f17674m;

    /* JADX INFO: renamed from: n */
    private float f17675n;

    /* JADX INFO: renamed from: o */
    private float f17676o;

    /* JADX INFO: renamed from: p */
    private float f17677p;

    /* JADX INFO: renamed from: q */
    private long f17678q;

    /* JADX INFO: renamed from: r */
    private long f17679r;

    /* JADX INFO: renamed from: s */
    private long f17680s;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private float f17681a = 0.97f;

        /* JADX INFO: renamed from: b */
        private float f17682b = 1.03f;

        /* JADX INFO: renamed from: c */
        private long f17683c = 1000;

        /* JADX INFO: renamed from: d */
        private float f17684d = 1.0E-7f;

        /* JADX INFO: renamed from: e */
        private long f17685e = AbstractC0144e0.m365W0(20);

        /* JADX INFO: renamed from: f */
        private long f17686f = AbstractC0144e0.m365W0(500);

        /* JADX INFO: renamed from: g */
        private float f17687g = 0.999f;

        /* JADX INFO: renamed from: a */
        public C3882c m19482a() {
            return new C3882c(this.f17681a, this.f17682b, this.f17683c, this.f17684d, this.f17685e, this.f17686f, this.f17687g);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m19478f(long j8) {
        long j9 = this.f17679r + (this.f17680s * 3);
        if (this.f17674m > j9) {
            float fM365W0 = AbstractC0144e0.m365W0(this.f17664c);
            this.f17674m = AbstractC1800j.m8582d(j9, this.f17671j, this.f17674m - (((long) ((this.f17677p - 1.0f) * fM365W0)) + ((long) ((this.f17675n - 1.0f) * fM365W0))));
            return;
        }
        long jM420q = AbstractC0144e0.m420q(j8 - ((long) (Math.max(0.0f, this.f17677p - 1.0f) / this.f17665d)), this.f17674m, j9);
        this.f17674m = jM420q;
        long j10 = this.f17673l;
        if (j10 == -9223372036854775807L || jM420q <= j10) {
            return;
        }
        this.f17674m = j10;
    }

    /* JADX INFO: renamed from: g */
    private void m19479g() {
        long j8;
        long j9 = this.f17669h;
        if (j9 != -9223372036854775807L) {
            j8 = this.f17670i;
            if (j8 == -9223372036854775807L) {
                long j10 = this.f17672k;
                if (j10 != -9223372036854775807L && j9 < j10) {
                    j9 = j10;
                }
                j8 = this.f17673l;
                if (j8 == -9223372036854775807L || j9 <= j8) {
                    j8 = j9;
                }
            }
        } else {
            j8 = -9223372036854775807L;
        }
        if (this.f17671j == j8) {
            return;
        }
        this.f17671j = j8;
        this.f17674m = j8;
        this.f17679r = -9223372036854775807L;
        this.f17680s = -9223372036854775807L;
        this.f17678q = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    private static long m19480h(long j8, long j9, float f9) {
        return (long) ((j8 * f9) + ((1.0f - f9) * j9));
    }

    /* JADX INFO: renamed from: i */
    private void m19481i(long j8, long j9) {
        long j10 = j8 - j9;
        long j11 = this.f17679r;
        if (j11 == -9223372036854775807L) {
            this.f17679r = j10;
            this.f17680s = 0L;
        } else {
            long jMax = Math.max(j10, m19480h(j11, j10, this.f17668g));
            this.f17679r = jMax;
            this.f17680s = m19480h(this.f17680s, Math.abs(j10 - jMax), this.f17668g);
        }
    }

    @Override // p055G0.InterfaceC0614N
    /* JADX INFO: renamed from: a */
    public void mo2806a(C7843A.g gVar) {
        this.f17669h = AbstractC0144e0.m365W0(gVar.f34266a);
        this.f17672k = AbstractC0144e0.m365W0(gVar.f34267b);
        this.f17673l = AbstractC0144e0.m365W0(gVar.f34268c);
        float f9 = gVar.f34269d;
        if (f9 == -3.4028235E38f) {
            f9 = this.f17662a;
        }
        this.f17676o = f9;
        float f10 = gVar.f34270e;
        if (f10 == -3.4028235E38f) {
            f10 = this.f17663b;
        }
        this.f17675n = f10;
        if (f9 == 1.0f && f10 == 1.0f) {
            this.f17669h = -9223372036854775807L;
        }
        m19479g();
    }

    @Override // p055G0.InterfaceC0614N
    /* JADX INFO: renamed from: b */
    public float mo2807b(long j8, long j9) {
        if (this.f17669h == -9223372036854775807L) {
            return 1.0f;
        }
        m19481i(j8, j9);
        if (this.f17678q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f17678q < this.f17664c) {
            return this.f17677p;
        }
        this.f17678q = SystemClock.elapsedRealtime();
        m19478f(j8);
        long j10 = j8 - this.f17674m;
        if (Math.abs(j10) < this.f17666e) {
            this.f17677p = 1.0f;
        } else {
            this.f17677p = AbstractC0144e0.m414o((this.f17665d * j10) + 1.0f, this.f17676o, this.f17675n);
        }
        return this.f17677p;
    }

    @Override // p055G0.InterfaceC0614N
    /* JADX INFO: renamed from: c */
    public long mo2808c() {
        return this.f17674m;
    }

    @Override // p055G0.InterfaceC0614N
    /* JADX INFO: renamed from: d */
    public void mo2809d() {
        long j8 = this.f17674m;
        if (j8 == -9223372036854775807L) {
            return;
        }
        long j9 = j8 + this.f17667f;
        this.f17674m = j9;
        long j10 = this.f17673l;
        if (j10 != -9223372036854775807L && j9 > j10) {
            this.f17674m = j10;
        }
        this.f17678q = -9223372036854775807L;
    }

    @Override // p055G0.InterfaceC0614N
    /* JADX INFO: renamed from: e */
    public void mo2810e(long j8) {
        this.f17670i = j8;
        m19479g();
    }

    private C3882c(float f9, float f10, long j8, float f11, long j9, long j10, float f12) {
        this.f17662a = f9;
        this.f17663b = f10;
        this.f17664c = j8;
        this.f17665d = f11;
        this.f17666e = j9;
        this.f17667f = j10;
        this.f17668g = f12;
        this.f17669h = -9223372036854775807L;
        this.f17670i = -9223372036854775807L;
        this.f17672k = -9223372036854775807L;
        this.f17673l = -9223372036854775807L;
        this.f17676o = f9;
        this.f17675n = f10;
        this.f17677p = 1.0f;
        this.f17678q = -9223372036854775807L;
        this.f17671j = -9223372036854775807L;
        this.f17674m = -9223372036854775807L;
        this.f17679r = -9223372036854775807L;
        this.f17680s = -9223372036854775807L;
    }
}
