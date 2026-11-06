package p401r1;

import p010B0.C0118I;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: r1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7094f {

    /* JADX INFO: renamed from: a */
    private final C0118I f30960a = new C0118I(8);

    /* JADX INFO: renamed from: b */
    private int f30961b;

    /* JADX INFO: renamed from: a */
    private long m33484a(InterfaceC3033t interfaceC3033t) {
        int i8 = 0;
        interfaceC3033t.mo13836p(this.f30960a.m175g(), 0, 1);
        int i9 = this.f30960a.m175g()[0] & 255;
        if (i9 == 0) {
            return Long.MIN_VALUE;
        }
        int i10 = 128;
        int i11 = 0;
        while ((i9 & i10) == 0) {
            i10 >>= 1;
            i11++;
        }
        int i12 = i9 & (~i10);
        interfaceC3033t.mo13836p(this.f30960a.m175g(), 1, i11);
        while (i8 < i11) {
            i8++;
            i12 = (this.f30960a.m175g()[i8] & 255) + (i12 << 8);
        }
        this.f30961b += i11 + 1;
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public boolean m33485b(InterfaceC3033t interfaceC3033t) {
        long jMo13826b = interfaceC3033t.mo13826b();
        long j8 = 1024;
        if (jMo13826b != -1 && jMo13826b <= 1024) {
            j8 = jMo13826b;
        }
        int i8 = (int) j8;
        interfaceC3033t.mo13836p(this.f30960a.m175g(), 0, 4);
        long jM161V = this.f30960a.m161V();
        this.f30961b = 4;
        while (jM161V != 440786851) {
            int i9 = this.f30961b + 1;
            this.f30961b = i9;
            if (i9 == i8) {
                return false;
            }
            interfaceC3033t.mo13836p(this.f30960a.m175g(), 0, 1);
            jM161V = ((jM161V << 8) & (-256)) | ((long) (this.f30960a.m175g()[0] & 255));
        }
        long jM33484a = m33484a(interfaceC3033t);
        long j9 = this.f30961b;
        if (jM33484a != Long.MIN_VALUE && (jMo13826b == -1 || j9 + jM33484a < jMo13826b)) {
            while (true) {
                int i10 = this.f30961b;
                long j10 = j9 + jM33484a;
                if (i10 < j10) {
                    if (m33484a(interfaceC3033t) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jM33484a2 = m33484a(interfaceC3033t);
                    if (jM33484a2 < 0 || jM33484a2 > 2147483647L) {
                        return false;
                    }
                    if (jM33484a2 != 0) {
                        int i11 = (int) jM33484a2;
                        interfaceC3033t.mo13831g(i11);
                        this.f30961b += i11;
                    }
                } else if (i10 == j10) {
                    return true;
                }
            }
        }
        return false;
    }
}
