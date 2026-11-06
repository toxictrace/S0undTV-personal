package p073I0;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: I0.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1039N {

    /* JADX INFO: renamed from: a */
    private final a f4175a;

    /* JADX INFO: renamed from: b */
    private final int f4176b;

    /* JADX INFO: renamed from: c */
    private final C1099v0.a f4177c;

    /* JADX INFO: renamed from: d */
    private int f4178d;

    /* JADX INFO: renamed from: e */
    private long f4179e;

    /* JADX INFO: renamed from: f */
    private long f4180f;

    /* JADX INFO: renamed from: g */
    private long f4181g;

    /* JADX INFO: renamed from: h */
    private long f4182h;

    /* JADX INFO: renamed from: i */
    private long f4183i;

    /* JADX INFO: renamed from: I0.N$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final AudioTrack f4184a;

        /* JADX INFO: renamed from: b */
        private final AudioTimestamp f4185b = new AudioTimestamp();

        /* JADX INFO: renamed from: c */
        private long f4186c;

        /* JADX INFO: renamed from: d */
        private long f4187d;

        /* JADX INFO: renamed from: e */
        private long f4188e;

        /* JADX INFO: renamed from: f */
        private boolean f4189f;

        /* JADX INFO: renamed from: g */
        private long f4190g;

        public a(AudioTrack audioTrack) {
            this.f4184a = audioTrack;
        }

        /* JADX INFO: renamed from: a */
        public void m4699a() {
            this.f4189f = true;
        }

        /* JADX INFO: renamed from: b */
        public long m4700b() {
            return this.f4188e;
        }

        /* JADX INFO: renamed from: c */
        public long m4701c() {
            return this.f4185b.nanoTime / 1000;
        }

        /* JADX INFO: renamed from: d */
        public boolean m4702d() {
            boolean timestamp = this.f4184a.getTimestamp(this.f4185b);
            if (timestamp) {
                long j8 = this.f4185b.framePosition;
                long j9 = this.f4187d;
                if (j9 > j8) {
                    if (this.f4189f) {
                        this.f4190g += j9;
                        this.f4189f = false;
                    } else {
                        this.f4186c++;
                    }
                }
                this.f4187d = j8;
                this.f4188e = j8 + this.f4190g + (this.f4186c << 32);
            }
            return timestamp;
        }
    }

    public C1039N(AudioTrack audioTrack, C1099v0.a aVar) {
        this.f4175a = new a(audioTrack);
        this.f4176b = audioTrack.getSampleRate();
        this.f4177c = aVar;
        m4698j();
    }

    /* JADX INFO: renamed from: a */
    private void m4688a(long j8, float f9, long j9) {
        long jM4701c = this.f4175a.m4701c();
        long jM4689b = m4689b(j8, f9);
        if (Math.abs(jM4701c - j8) > 5000000) {
            this.f4177c.mo4767d(this.f4175a.m4700b(), jM4701c, j8, j9);
            m4692k(4);
        } else if (Math.abs(jM4689b - j9) > 5000000) {
            this.f4177c.mo4766c(this.f4175a.m4700b(), jM4701c, j8, j9);
            m4692k(4);
        } else if (this.f4178d == 4) {
            m4698j();
        }
    }

    /* JADX INFO: renamed from: b */
    private long m4689b(long j8, float f9) {
        return m4690c(this.f4175a.m4700b(), this.f4175a.m4701c(), j8, f9);
    }

    /* JADX INFO: renamed from: c */
    private long m4690c(long j8, long j9, long j10, float f9) {
        return AbstractC0144e0.m404k1(j8, this.f4176b) + AbstractC0144e0.m406l0(j10 - j9, f9);
    }

    /* JADX INFO: renamed from: g */
    private boolean m4691g(long j8, float f9) {
        long jM4700b = this.f4175a.m4700b();
        long j9 = this.f4182h;
        if (jM4700b <= j9) {
            return false;
        }
        return Math.abs(m4689b(j8, f9) - m4690c(j9, this.f4183i, j8, f9)) < 1000;
    }

    /* JADX INFO: renamed from: k */
    private void m4692k(int i8) {
        this.f4178d = i8;
        if (i8 == 0) {
            this.f4181g = 0L;
            this.f4182h = -1L;
            this.f4183i = -9223372036854775807L;
            this.f4179e = System.nanoTime() / 1000;
            this.f4180f = 10000L;
            return;
        }
        if (i8 == 1) {
            this.f4180f = 10000L;
            return;
        }
        if (i8 == 2 || i8 == 3) {
            this.f4180f = 10000000L;
        } else {
            if (i8 != 4) {
                throw new IllegalStateException();
            }
            this.f4180f = 500000L;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4693d() {
        this.f4175a.m4699a();
    }

    /* JADX INFO: renamed from: e */
    public long m4694e(long j8, float f9) {
        return m4689b(j8, f9);
    }

    /* JADX INFO: renamed from: f */
    public boolean m4695f() {
        return this.f4178d == 2;
    }

    /* JADX INFO: renamed from: h */
    public boolean m4696h() {
        int i8 = this.f4178d;
        return i8 == 0 || i8 == 1;
    }

    /* JADX INFO: renamed from: i */
    public void m4697i(long j8, float f9, long j9, boolean z8) {
        if (z8 || j8 - this.f4181g >= this.f4180f) {
            this.f4181g = j8;
            boolean zM4702d = this.f4175a.m4702d();
            if (zM4702d) {
                m4688a(j8, f9, j9);
            }
            int i8 = this.f4178d;
            if (i8 == 0) {
                if (!zM4702d) {
                    if (j8 - this.f4179e > 500000) {
                        m4692k(3);
                        return;
                    }
                    return;
                } else {
                    if (this.f4175a.m4701c() >= this.f4179e) {
                        this.f4182h = this.f4175a.m4700b();
                        this.f4183i = this.f4175a.m4701c();
                        m4692k(1);
                        return;
                    }
                    return;
                }
            }
            if (i8 == 1) {
                if (!zM4702d) {
                    m4698j();
                    return;
                }
                if (m4691g(j8, f9)) {
                    m4692k(2);
                    return;
                } else if (j8 - this.f4179e > 2000000) {
                    m4692k(3);
                    return;
                } else {
                    this.f4182h = this.f4175a.m4700b();
                    this.f4183i = this.f4175a.m4701c();
                    return;
                }
            }
            if (i8 == 2) {
                if (zM4702d) {
                    return;
                }
                m4698j();
            } else if (i8 != 3) {
                if (i8 != 4) {
                    throw new IllegalStateException();
                }
            } else if (zM4702d) {
                m4698j();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m4698j() {
        m4692k(0);
    }
}
