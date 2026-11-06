package p383p1;

import p010B0.C0118I;
import p010B0.C0128T;

/* JADX INFO: renamed from: p1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6847g extends AbstractC6842b {

    /* JADX INFO: renamed from: a */
    public final long f29801a;

    /* JADX INFO: renamed from: b */
    public final long f29802b;

    private C6847g(long j8, long j9) {
        this.f29801a = j8;
        this.f29802b = j9;
    }

    /* JADX INFO: renamed from: d */
    static C6847g m32695d(C0118I c0118i, long j8, C0128T c0128t) {
        long jM32696e = m32696e(c0118i, j8);
        return new C6847g(jM32696e, c0128t.m286b(jM32696e));
    }

    /* JADX INFO: renamed from: e */
    static long m32696e(C0118I c0118i, long j8) {
        long jM159T = c0118i.m159T();
        if ((128 & jM159T) != 0) {
            return 8589934591L & ((((jM159T & 1) << 32) | c0118i.m161V()) + j8);
        }
        return -9223372036854775807L;
    }

    @Override // p383p1.AbstractC6842b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f29801a + ", playbackPositionUs= " + this.f29802b + " }";
    }
}
