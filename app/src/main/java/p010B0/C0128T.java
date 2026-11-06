package p010B0;

import android.os.SystemClock;
import java.util.concurrent.TimeoutException;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: B0.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0128T {

    /* JADX INFO: renamed from: a */
    private long f450a;

    /* JADX INFO: renamed from: b */
    private long f451b;

    /* JADX INFO: renamed from: c */
    private long f452c;

    /* JADX INFO: renamed from: d */
    private final ThreadLocal f453d = new ThreadLocal();

    public C0128T(long j8) {
        m292i(j8);
    }

    /* JADX INFO: renamed from: h */
    public static long m282h(long j8) {
        return AbstractC0144e0.m407l1(j8, 1000000L, 90000L);
    }

    /* JADX INFO: renamed from: k */
    public static long m283k(long j8) {
        return AbstractC0144e0.m407l1(j8, 90000L, 1000000L);
    }

    /* JADX INFO: renamed from: l */
    public static long m284l(long j8) {
        return m283k(j8) % 8589934592L;
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m285a(long j8) {
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!m291g()) {
                long jLongValue = this.f450a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) AbstractC1315o.m5662p((Long) this.f453d.get())).longValue();
                }
                this.f451b = jLongValue - j8;
                notifyAll();
            }
            this.f452c = j8;
            return j8 + this.f451b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized long m286b(long j8) {
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j9 = this.f452c;
            if (j9 != -9223372036854775807L) {
                long jM283k = m283k(j9);
                long j10 = (4294967296L + jM283k) / 8589934592L;
                long j11 = ((j10 - 1) * 8589934592L) + j8;
                j8 += j10 * 8589934592L;
                if (Math.abs(j11 - jM283k) < Math.abs(j8 - jM283k)) {
                    j8 = j11;
                }
            }
            return m285a(m282h(j8));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized long m287c(long j8) {
        if (j8 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j9 = this.f452c;
        if (j9 != -9223372036854775807L) {
            long jM283k = m283k(j9);
            long j10 = jM283k / 8589934592L;
            Long.signum(j10);
            long j11 = (j10 * 8589934592L) + j8;
            j8 += (j10 + 1) * 8589934592L;
            if (j11 >= jM283k) {
                j8 = j11;
            }
        }
        return m285a(m282h(j8));
    }

    /* JADX INFO: renamed from: d */
    public synchronized long m288d() {
        long j8;
        j8 = this.f450a;
        if (j8 == Long.MAX_VALUE || j8 == 9223372036854775806L) {
            j8 = -9223372036854775807L;
        }
        return j8;
    }

    /* JADX INFO: renamed from: e */
    public synchronized long m289e() {
        long j8;
        try {
            j8 = this.f452c;
        } catch (Throwable th) {
            throw th;
        }
        return j8 != -9223372036854775807L ? j8 + this.f451b : m288d();
    }

    /* JADX INFO: renamed from: f */
    public synchronized long m290f() {
        return this.f451b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized boolean m291g() {
        return this.f451b != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m292i(long j8) {
        this.f450a = j8;
        this.f451b = j8 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f452c = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m293j(boolean z8, long j8, long j9) {
        try {
            AbstractC1315o.m5667u(this.f450a == 9223372036854775806L);
            if (m291g()) {
                return;
            }
            if (z8) {
                this.f453d.set(Long.valueOf(j8));
            } else {
                long jElapsedRealtime = 0;
                long j10 = j9;
                while (!m291g()) {
                    if (j9 == 0) {
                        wait();
                    } else {
                        AbstractC1315o.m5667u(j10 > 0);
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        wait(j10);
                        jElapsedRealtime += SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j9 && !m291g()) {
                            throw new TimeoutException("TimestampAdjuster failed to initialize in " + j9 + " milliseconds");
                        }
                        j10 = j9 - jElapsedRealtime;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
