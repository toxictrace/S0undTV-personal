package p056G1;

import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.C0128T;
import p226Z0.AbstractC3019f;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: G1.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0651A extends AbstractC3019f {

    /* JADX INFO: renamed from: G1.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements AbstractC3019f.f {

        /* JADX INFO: renamed from: a */
        private final C0128T f2556a;

        /* JADX INFO: renamed from: b */
        private final C0118I f2557b;

        /* JADX INFO: renamed from: c */
        private AbstractC3019f.e m2907c(C0118I c0118i, long j8, long j9) {
            int iM177h = -1;
            int iM177h2 = -1;
            long j10 = -9223372036854775807L;
            while (c0118i.m167b() >= 4) {
                if (C0651A.m2906k(c0118i.m175g(), c0118i.m177h()) != 442) {
                    c0118i.m180j0(1);
                } else {
                    c0118i.m180j0(4);
                    long jM2918l = C0652B.m2918l(c0118i);
                    if (jM2918l != -9223372036854775807L) {
                        long jM286b = this.f2556a.m286b(jM2918l);
                        if (jM286b > j8) {
                            return j10 == -9223372036854775807L ? AbstractC3019f.e.m13948d(jM286b, j9) : AbstractC3019f.e.m13949e(j9 + ((long) iM177h2));
                        }
                        if (100000 + jM286b > j8) {
                            return AbstractC3019f.e.m13949e(j9 + ((long) c0118i.m177h()));
                        }
                        iM177h2 = c0118i.m177h();
                        j10 = jM286b;
                    }
                    m2908d(c0118i);
                    iM177h = c0118i.m177h();
                }
            }
            return j10 != -9223372036854775807L ? AbstractC3019f.e.m13950f(j10, j9 + ((long) iM177h)) : AbstractC3019f.e.f12638d;
        }

        /* JADX INFO: renamed from: d */
        private static void m2908d(C0118I c0118i) {
            int iM2906k;
            int iM182l = c0118i.m182l();
            if (c0118i.m167b() < 10) {
                c0118i.m179i0(iM182l);
                return;
            }
            c0118i.m180j0(9);
            int iM159T = c0118i.m159T() & 7;
            if (c0118i.m167b() < iM159T) {
                c0118i.m179i0(iM182l);
                return;
            }
            c0118i.m180j0(iM159T);
            if (c0118i.m167b() < 4) {
                c0118i.m179i0(iM182l);
                return;
            }
            if (C0651A.m2906k(c0118i.m175g(), c0118i.m177h()) == 443) {
                c0118i.m180j0(4);
                int iM168b0 = c0118i.m168b0();
                if (c0118i.m167b() < iM168b0) {
                    c0118i.m179i0(iM182l);
                    return;
                }
                c0118i.m180j0(iM168b0);
            }
            while (c0118i.m167b() >= 4 && (iM2906k = C0651A.m2906k(c0118i.m175g(), c0118i.m177h())) != 442 && iM2906k != 441 && (iM2906k >>> 8) == 1) {
                c0118i.m180j0(4);
                if (c0118i.m167b() < 2) {
                    c0118i.m179i0(iM182l);
                    return;
                }
                c0118i.m179i0(Math.min(c0118i.m182l(), c0118i.m177h() + c0118i.m168b0()));
            }
        }

        @Override // p226Z0.AbstractC3019f.f
        /* JADX INFO: renamed from: a */
        public AbstractC3019f.e mo2909a(InterfaceC3033t interfaceC3033t, long j8) {
            long position = interfaceC3033t.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC3033t.mo13826b() - position);
            this.f2557b.m173e0(iMin);
            interfaceC3033t.mo13836p(this.f2557b.m175g(), 0, iMin);
            return m2907c(this.f2557b, j8, position);
        }

        @Override // p226Z0.AbstractC3019f.f
        /* JADX INFO: renamed from: b */
        public void mo2910b() {
            this.f2557b.m174f0(AbstractC0144e0.f474f);
        }

        private b(C0128T c0128t) {
            this.f2556a = c0128t;
            this.f2557b = new C0118I();
        }
    }

    public C0651A(C0128T c0128t, long j8, long j9) {
        super(new AbstractC3019f.b(), new b(c0128t), j8, 0L, j8 + 1, 0L, j9, 188L, DateTimeConstants.MILLIS_PER_SECOND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static int m2906k(byte[] bArr, int i8) {
        return (bArr[i8 + 3] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8 + 2] & 255) << 8);
    }
}
