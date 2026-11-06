package p073I0;

import android.media.AudioTrack;
import android.os.Build;
import java.lang.reflect.Method;
import p010B0.AbstractC0144e0;
import p010B0.InterfaceC0149h;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: I0.v0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1099v0 {

    /* JADX INFO: renamed from: A */
    private boolean f4302A;

    /* JADX INFO: renamed from: B */
    private long f4303B;

    /* JADX INFO: renamed from: a */
    private final a f4304a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0149h f4305b;

    /* JADX INFO: renamed from: c */
    private final long[] f4306c;

    /* JADX INFO: renamed from: d */
    private final AudioTrack f4307d;

    /* JADX INFO: renamed from: e */
    private final int f4308e;

    /* JADX INFO: renamed from: f */
    private final long f4309f;

    /* JADX INFO: renamed from: g */
    private final boolean f4310g;

    /* JADX INFO: renamed from: h */
    private C1039N f4311h;

    /* JADX INFO: renamed from: i */
    private float f4312i;

    /* JADX INFO: renamed from: j */
    private long f4313j;

    /* JADX INFO: renamed from: k */
    private long f4314k;

    /* JADX INFO: renamed from: l */
    private long f4315l;

    /* JADX INFO: renamed from: m */
    private Method f4316m;

    /* JADX INFO: renamed from: n */
    private long f4317n;

    /* JADX INFO: renamed from: o */
    private long f4318o;

    /* JADX INFO: renamed from: p */
    private long f4319p;

    /* JADX INFO: renamed from: q */
    private long f4320q;

    /* JADX INFO: renamed from: r */
    private long f4321r;

    /* JADX INFO: renamed from: s */
    private int f4322s;

    /* JADX INFO: renamed from: t */
    private int f4323t;

    /* JADX INFO: renamed from: u */
    private long f4324u;

    /* JADX INFO: renamed from: v */
    private long f4325v;

    /* JADX INFO: renamed from: w */
    private long f4326w;

    /* JADX INFO: renamed from: x */
    private long f4327x;

    /* JADX INFO: renamed from: y */
    private long f4328y;

    /* JADX INFO: renamed from: z */
    private long f4329z;

    /* JADX INFO: renamed from: I0.v0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4764a(long j8);

        /* JADX INFO: renamed from: b */
        void mo4765b(long j8);

        /* JADX INFO: renamed from: c */
        void mo4766c(long j8, long j9, long j10, long j11);

        /* JADX INFO: renamed from: d */
        void mo4767d(long j8, long j9, long j10, long j11);
    }

    public C1099v0(a aVar, InterfaceC0149h interfaceC0149h, AudioTrack audioTrack, int i8, int i9, int i10) {
        this.f4304a = (a) AbstractC1315o.m5662p(aVar);
        this.f4305b = interfaceC0149h;
        this.f4307d = audioTrack;
        try {
            this.f4316m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f4306c = new long[10];
        this.f4329z = -9223372036854775807L;
        this.f4328y = -9223372036854775807L;
        this.f4311h = new C1039N(audioTrack, aVar);
        int sampleRate = audioTrack.getSampleRate();
        this.f4308e = sampleRate;
        boolean zM345M0 = AbstractC0144e0.m345M0(i8);
        this.f4310g = zM345M0;
        this.f4309f = zM345M0 ? AbstractC0144e0.m404k1(i10 / i9, sampleRate) : -9223372036854775807L;
        this.f4320q = 0L;
        this.f4321r = 0L;
        this.f4302A = false;
        this.f4303B = 0L;
        this.f4324u = -9223372036854775807L;
        this.f4325v = -9223372036854775807L;
        this.f4318o = 0L;
        this.f4317n = 0L;
        this.f4312i = 1.0f;
        this.f4313j = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: c */
    private long m4880c() {
        if (this.f4324u != -9223372036854775807L) {
            return Math.min(this.f4327x, m4883f());
        }
        long jMo245c = this.f4305b.mo245c();
        if (jMo245c - this.f4319p >= 5) {
            m4888q(jMo245c);
            this.f4319p = jMo245c;
        }
        return this.f4320q + this.f4303B + (this.f4321r << 32);
    }

    /* JADX INFO: renamed from: d */
    private long m4881d(long j8) {
        long jM406l0;
        if (this.f4323t == 0) {
            jM406l0 = this.f4324u != -9223372036854775807L ? AbstractC0144e0.m404k1(m4883f(), this.f4308e) : m4882e();
        } else {
            jM406l0 = AbstractC0144e0.m406l0(j8 + this.f4314k, this.f4312i);
        }
        long jMax = Math.max(0L, jM406l0 - this.f4317n);
        return this.f4324u != -9223372036854775807L ? Math.min(AbstractC0144e0.m404k1(this.f4327x, this.f4308e), jMax) : jMax;
    }

    /* JADX INFO: renamed from: e */
    private long m4882e() {
        return AbstractC0144e0.m404k1(m4880c(), this.f4308e);
    }

    /* JADX INFO: renamed from: f */
    private long m4883f() {
        if (((AudioTrack) AbstractC1315o.m5662p(this.f4307d)).getPlayState() == 2) {
            return this.f4326w;
        }
        return this.f4326w + AbstractC0144e0.m330F(AbstractC0144e0.m406l0(AbstractC0144e0.m365W0(this.f4305b.mo245c()) - this.f4324u, this.f4312i), this.f4308e);
    }

    /* JADX INFO: renamed from: j */
    private void m4884j() {
        long jMo244b = this.f4305b.mo244b() / 1000;
        if (jMo244b - this.f4315l >= 30000) {
            long jM4882e = m4882e();
            if (jM4882e != 0) {
                this.f4306c[this.f4322s] = AbstractC0144e0.m424r0(jM4882e, this.f4312i) - jMo244b;
                this.f4322s = (this.f4322s + 1) % 10;
                int i8 = this.f4323t;
                if (i8 < 10) {
                    this.f4323t = i8 + 1;
                }
                this.f4315l = jMo244b;
                this.f4314k = 0L;
                int i9 = 0;
                while (true) {
                    int i10 = this.f4323t;
                    if (i9 >= i10) {
                        break;
                    }
                    this.f4314k += this.f4306c[i9] / ((long) i10);
                    i9++;
                }
            } else {
                return;
            }
        }
        this.f4311h.m4697i(jMo244b, this.f4312i, m4881d(jMo244b), m4886l(jMo244b));
    }

    /* JADX INFO: renamed from: k */
    private void m4885k(long j8) {
        long j9 = this.f4313j;
        if (j9 == -9223372036854775807L || j8 < j9) {
            return;
        }
        long jMo243a = this.f4305b.mo243a() - AbstractC0144e0.m323B1(AbstractC0144e0.m424r0(j8 - j9, this.f4312i));
        this.f4313j = -9223372036854775807L;
        this.f4304a.mo4764a(jMo243a);
    }

    /* JADX INFO: renamed from: l */
    private boolean m4886l(long j8) {
        Method method;
        long j9 = this.f4317n;
        if (this.f4310g && (method = this.f4316m) != null && j8 - this.f4318o >= 500000) {
            try {
                long jIntValue = (((long) ((Integer) AbstractC0144e0.m396i((Integer) method.invoke(AbstractC1315o.m5662p(this.f4307d), null))).intValue()) * 1000) - this.f4309f;
                this.f4317n = jIntValue;
                long jMax = Math.max(jIntValue, 0L);
                this.f4317n = jMax;
                if (jMax > 10000000) {
                    this.f4304a.mo4765b(jMax);
                    this.f4317n = 0L;
                }
            } catch (Exception unused) {
                this.f4316m = null;
            }
            this.f4318o = j8;
        }
        return j9 != this.f4317n;
    }

    /* JADX INFO: renamed from: n */
    private void m4887n() {
        this.f4314k = 0L;
        this.f4323t = 0;
        this.f4322s = 0;
        this.f4315l = 0L;
        this.f4328y = -9223372036854775807L;
        this.f4329z = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: q */
    private void m4888q(long j8) {
        AudioTrack audioTrack = (AudioTrack) AbstractC1315o.m5662p(this.f4307d);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (Build.VERSION.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.f4320q > 0 && playState == 3) {
                if (this.f4325v == -9223372036854775807L) {
                    this.f4325v = j8;
                    return;
                }
                return;
            }
            this.f4325v = -9223372036854775807L;
        }
        long j9 = this.f4320q;
        if (j9 > playbackHeadPosition) {
            if (this.f4302A) {
                this.f4303B += j9;
                this.f4302A = false;
            } else {
                this.f4321r++;
            }
        }
        this.f4320q = playbackHeadPosition;
    }

    /* JADX INFO: renamed from: a */
    public void m4889a() {
        this.f4302A = true;
        this.f4311h.m4693d();
    }

    /* JADX INFO: renamed from: b */
    public long m4890b(long j8) {
        AudioTrack audioTrack = (AudioTrack) AbstractC1315o.m5662p(this.f4307d);
        if (audioTrack.getPlayState() == 3) {
            m4884j();
        }
        long jMo244b = this.f4305b.mo244b() / 1000;
        boolean zM4695f = this.f4311h.m4695f();
        long jM4694e = zM4695f ? this.f4311h.m4694e(jMo244b, this.f4312i) : m4881d(jMo244b);
        long jM404k1 = AbstractC0144e0.m404k1(j8, this.f4308e);
        if (jM4694e >= jM404k1) {
            m4887n();
            this.f4311h.m4698j();
            return jM404k1;
        }
        int playState = audioTrack.getPlayState();
        if (playState != 3) {
            if (playState == 1) {
                m4885k(jM4694e);
            }
            return jM4694e;
        }
        if (zM4695f || !this.f4311h.m4696h()) {
            m4885k(jM4694e);
        }
        long j9 = this.f4329z;
        if (j9 != -9223372036854775807L) {
            long j10 = jM4694e - this.f4328y;
            long jM406l0 = AbstractC0144e0.m406l0(jMo244b - j9, this.f4312i);
            long j11 = this.f4328y + jM406l0;
            long jAbs = Math.abs(j11 - jM4694e);
            if (j10 != 0 && jAbs < 1000000) {
                long j12 = (jM406l0 * 10) / 100;
                jM4694e = AbstractC0144e0.m420q(jM4694e, j11 - j12, j11 + j12);
            }
        }
        this.f4329z = jMo244b;
        this.f4328y = jM4694e;
        return jM4694e;
    }

    /* JADX INFO: renamed from: g */
    public void m4891g(long j8) {
        this.f4326w = m4880c();
        this.f4324u = AbstractC0144e0.m365W0(this.f4305b.mo245c());
        this.f4327x = j8;
    }

    /* JADX INFO: renamed from: h */
    public boolean m4892h() {
        return ((AudioTrack) AbstractC1315o.m5662p(this.f4307d)).getPlayState() == 3;
    }

    /* JADX INFO: renamed from: i */
    public boolean m4893i(long j8) {
        return this.f4325v != -9223372036854775807L && j8 > 0 && this.f4305b.mo245c() - this.f4325v >= 200;
    }

    /* JADX INFO: renamed from: m */
    public void m4894m() {
        m4887n();
        if (this.f4324u == -9223372036854775807L) {
            this.f4311h.m4698j();
        }
        this.f4326w = m4880c();
    }

    /* JADX INFO: renamed from: o */
    public void m4895o(float f9) {
        this.f4312i = f9;
        this.f4311h.m4698j();
        m4887n();
    }

    /* JADX INFO: renamed from: p */
    public void m4896p() {
        if (this.f4324u != -9223372036854775807L) {
            this.f4324u = AbstractC0144e0.m365W0(this.f4305b.mo245c());
        }
        this.f4313j = m4882e();
        this.f4311h.m4698j();
    }
}
