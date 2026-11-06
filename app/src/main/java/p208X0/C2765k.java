package p208X0;

import java.util.Arrays;

/* JADX INFO: renamed from: X0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2765k {

    /* JADX INFO: renamed from: c */
    private boolean f11536c;

    /* JADX INFO: renamed from: e */
    private int f11538e;

    /* JADX INFO: renamed from: h */
    private long f11541h;

    /* JADX INFO: renamed from: i */
    private final a f11542i;

    /* JADX INFO: renamed from: a */
    private b f11534a = new b();

    /* JADX INFO: renamed from: b */
    private b f11535b = new b();

    /* JADX INFO: renamed from: d */
    private long f11537d = -9223372036854775807L;

    /* JADX INFO: renamed from: f */
    private float f11539f = -1.0f;

    /* JADX INFO: renamed from: g */
    private float f11540g = -1.0f;

    /* JADX INFO: renamed from: X0.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12969a(float f9);
    }

    /* JADX INFO: renamed from: X0.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private long f11543a;

        /* JADX INFO: renamed from: b */
        private long f11544b;

        /* JADX INFO: renamed from: c */
        private long f11545c;

        /* JADX INFO: renamed from: d */
        private long f11546d;

        /* JADX INFO: renamed from: e */
        private long f11547e;

        /* JADX INFO: renamed from: f */
        private long f11548f;

        /* JADX INFO: renamed from: g */
        private final boolean[] f11549g = new boolean[15];

        /* JADX INFO: renamed from: h */
        private int f11550h;

        /* JADX INFO: renamed from: c */
        private static int m12988c(long j8) {
            return (int) (j8 % 15);
        }

        /* JADX INFO: renamed from: a */
        public long m12989a() {
            long j8 = this.f11547e;
            if (j8 == 0) {
                return 0L;
            }
            return this.f11548f / j8;
        }

        /* JADX INFO: renamed from: b */
        public long m12990b() {
            return this.f11548f;
        }

        /* JADX INFO: renamed from: d */
        public boolean m12991d() {
            long j8 = this.f11546d;
            if (j8 == 0) {
                return false;
            }
            return this.f11549g[m12988c(j8 - 1)];
        }

        /* JADX INFO: renamed from: e */
        public boolean m12992e() {
            return this.f11546d > 15 && this.f11550h == 0;
        }

        /* JADX INFO: renamed from: f */
        public void m12993f(long j8) {
            long j9 = this.f11546d;
            if (j9 == 0) {
                this.f11543a = j8;
            } else if (j9 == 1) {
                long j10 = j8 - this.f11543a;
                this.f11544b = j10;
                this.f11548f = j10;
                this.f11547e = 1L;
            } else {
                long j11 = j8 - this.f11545c;
                int iM12988c = m12988c(j9);
                if (Math.abs(j11 - this.f11544b) <= 1000000) {
                    this.f11547e++;
                    this.f11548f += j11;
                    boolean[] zArr = this.f11549g;
                    if (zArr[iM12988c]) {
                        zArr[iM12988c] = false;
                        this.f11550h--;
                    }
                } else {
                    boolean[] zArr2 = this.f11549g;
                    if (!zArr2[iM12988c]) {
                        zArr2[iM12988c] = true;
                        this.f11550h++;
                    }
                }
            }
            this.f11546d++;
            this.f11545c = j8;
        }

        /* JADX INFO: renamed from: g */
        public void m12994g() {
            this.f11546d = 0L;
            this.f11547e = 0L;
            this.f11548f = 0L;
            this.f11550h = 0;
            Arrays.fill(this.f11549g, false);
        }
    }

    public C2765k(a aVar) {
        this.f11542i = aVar;
    }

    /* JADX INFO: renamed from: e */
    private void m12983e() {
        boolean zM12992e = this.f11534a.m12992e();
        float fM12989a = zM12992e ? (float) (1.0E9d / this.f11534a.m12989a()) : this.f11539f;
        float f9 = this.f11540g;
        if (fM12989a == f9) {
            return;
        }
        if (fM12989a != -1.0f && f9 != -1.0f) {
            if (Math.abs(fM12989a - this.f11540g) < ((!zM12992e || this.f11534a.m12990b() < 5000000000L) ? 1.0f : 0.1f)) {
                return;
            }
        } else if (fM12989a == -1.0f && this.f11538e < 30) {
            return;
        }
        this.f11540g = fM12989a;
        this.f11542i.mo12969a(fM12989a);
    }

    /* JADX INFO: renamed from: a */
    public long m12984a() {
        if (this.f11534a.m12992e()) {
            return this.f11534a.m12989a();
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public long m12985b() {
        return this.f11541h;
    }

    /* JADX INFO: renamed from: c */
    public void m12986c(float f9) {
        this.f11539f = f9;
        this.f11534a.m12994g();
        this.f11535b.m12994g();
        this.f11536c = false;
        this.f11537d = -9223372036854775807L;
        this.f11538e = 0;
        m12983e();
    }

    /* JADX INFO: renamed from: d */
    public void m12987d(long j8) {
        if (j8 == this.f11537d) {
            return;
        }
        this.f11541h++;
        this.f11534a.m12993f(j8);
        if (this.f11534a.m12992e()) {
            this.f11536c = false;
        } else if (this.f11537d != -9223372036854775807L) {
            if (!this.f11536c || this.f11535b.m12991d()) {
                this.f11535b.m12994g();
                this.f11535b.m12993f(this.f11537d);
            }
            this.f11536c = true;
            this.f11535b.m12993f(j8);
        }
        if (this.f11536c && this.f11535b.m12992e()) {
            b bVar = this.f11534a;
            this.f11534a = this.f11535b;
            this.f11535b = bVar;
            this.f11536c = false;
        }
        this.f11537d = j8;
        this.f11538e = this.f11534a.m12992e() ? 0 : this.f11538e + 1;
        m12983e();
    }
}
