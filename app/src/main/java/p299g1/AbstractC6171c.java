package p299g1;

import p010B0.C0118I;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: g1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6171c {
    /* JADX INFO: renamed from: a */
    public static boolean m30805a(InterfaceC3033t interfaceC3033t, boolean z8) {
        int i8;
        C0118I c0118i = new C0118I(16);
        boolean z9 = true;
        while (true) {
            c0118i.m173e0(8);
            if (!interfaceC3033t.mo13829e(c0118i.m175g(), 0, 8, true)) {
                return false;
            }
            long jM161V = c0118i.m161V();
            int iM142C = c0118i.m142C();
            if (jM161V != 1) {
                i8 = 8;
            } else {
                if (!interfaceC3033t.mo13829e(c0118i.m175g(), 8, 8, true)) {
                    return false;
                }
                c0118i.m178h0(16);
                jM161V = c0118i.m166a0();
                i8 = 16;
            }
            long j8 = i8;
            if (jM161V < j8) {
                return false;
            }
            int i9 = (int) (jM161V - j8);
            if (z9) {
                if (iM142C != 1718909296 || i9 < 8) {
                    return false;
                }
                c0118i.m173e0(4);
                interfaceC3033t.mo13836p(c0118i.m175g(), 0, 4);
                if (c0118i.m142C() != 1751476579) {
                    return false;
                }
                if (!z8) {
                    return true;
                }
                interfaceC3033t.mo13831g(i9 - 4);
                z9 = false;
            } else {
                if (iM142C == 1836086884) {
                    return true;
                }
                if (i9 != 0) {
                    interfaceC3033t.mo13831g(i9);
                }
            }
        }
    }
}
