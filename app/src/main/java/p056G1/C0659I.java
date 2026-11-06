package p056G1;

import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.C0128T;
import p226Z0.AbstractC3019f;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: G1.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0659I extends AbstractC3019f {

    /* JADX INFO: renamed from: G1.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements AbstractC3019f.f {

        /* JADX INFO: renamed from: a */
        private final C0128T f2597a;

        /* JADX INFO: renamed from: b */
        private final C0118I f2598b = new C0118I();

        /* JADX INFO: renamed from: c */
        private final int f2599c;

        /* JADX INFO: renamed from: d */
        private final int f2600d;

        public a(int i8, C0128T c0128t, int i9) {
            this.f2599c = i8;
            this.f2597a = c0128t;
            this.f2600d = i9;
        }

        /* JADX INFO: renamed from: c */
        private AbstractC3019f.e m2956c(C0118I c0118i, long j8, long j9) {
            int iM2995a;
            int iM2995a2;
            int iM182l = c0118i.m182l();
            long j10 = -1;
            long j11 = -1;
            long j12 = -9223372036854775807L;
            while (c0118i.m167b() >= 188 && (iM2995a2 = (iM2995a = AbstractC0664N.m2995a(c0118i.m175g(), c0118i.m177h(), iM182l)) + 188) <= iM182l) {
                long jM2997c = AbstractC0664N.m2997c(c0118i, iM2995a, this.f2599c);
                if (jM2997c != -9223372036854775807L) {
                    long jM286b = this.f2597a.m286b(jM2997c);
                    if (jM286b > j8) {
                        return j12 == -9223372036854775807L ? AbstractC3019f.e.m13948d(jM286b, j9) : AbstractC3019f.e.m13949e(j9 + j11);
                    }
                    if (100000 + jM286b > j8) {
                        return AbstractC3019f.e.m13949e(j9 + ((long) iM2995a));
                    }
                    j11 = iM2995a;
                    j12 = jM286b;
                }
                c0118i.m179i0(iM2995a2);
                j10 = iM2995a2;
            }
            return j12 != -9223372036854775807L ? AbstractC3019f.e.m13950f(j12, j9 + j10) : AbstractC3019f.e.f12638d;
        }

        @Override // p226Z0.AbstractC3019f.f
        /* JADX INFO: renamed from: a */
        public AbstractC3019f.e mo2909a(InterfaceC3033t interfaceC3033t, long j8) {
            long position = interfaceC3033t.getPosition();
            int iMin = (int) Math.min(this.f2600d, interfaceC3033t.mo13826b() - position);
            this.f2598b.m173e0(iMin);
            interfaceC3033t.mo13836p(this.f2598b.m175g(), 0, iMin);
            return m2956c(this.f2598b, j8, position);
        }

        @Override // p226Z0.AbstractC3019f.f
        /* JADX INFO: renamed from: b */
        public void mo2910b() {
            this.f2598b.m174f0(AbstractC0144e0.f474f);
        }
    }

    public C0659I(C0128T c0128t, long j8, long j9, int i8, int i9) {
        super(new AbstractC3019f.b(), new a(i8, c0128t, i9), j8, 0L, j8 + 1, 0L, j9, 188L, 940);
    }
}
