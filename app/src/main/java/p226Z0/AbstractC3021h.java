package p226Z0;

import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Z0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3021h {
    /* JADX INFO: renamed from: a */
    public static void m13952a(long j8, C0118I c0118i, InterfaceC3010Z[] interfaceC3010ZArr) {
        while (true) {
            if (c0118i.m167b() <= 1) {
                return;
            }
            int iM13954c = m13954c(c0118i);
            int iM13954c2 = m13954c(c0118i);
            int iM177h = c0118i.m177h() + iM13954c2;
            if (iM13954c2 == -1 || iM13954c2 > c0118i.m167b()) {
                AbstractC0172u.m613h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM177h = c0118i.m182l();
            } else if (iM13954c == 4 && iM13954c2 >= 8) {
                int iM159T = c0118i.m159T();
                int iM168b0 = c0118i.m168b0();
                int iM142C = iM168b0 == 49 ? c0118i.m142C() : 0;
                int iM159T2 = c0118i.m159T();
                if (iM168b0 == 47) {
                    c0118i.m180j0(1);
                }
                boolean z8 = iM159T == 181 && (iM168b0 == 49 || iM168b0 == 47) && iM159T2 == 3;
                if (iM168b0 == 49) {
                    z8 &= iM142C == 1195456820;
                }
                if (z8) {
                    m13953b(j8, c0118i, interfaceC3010ZArr);
                }
            }
            c0118i.m179i0(iM177h);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m13953b(long j8, C0118I c0118i, InterfaceC3010Z[] interfaceC3010ZArr) {
        int iM159T = c0118i.m159T();
        if ((iM159T & 64) != 0) {
            c0118i.m180j0(1);
            int i8 = (iM159T & 31) * 3;
            int iM177h = c0118i.m177h();
            for (InterfaceC3010Z interfaceC3010Z : interfaceC3010ZArr) {
                c0118i.m179i0(iM177h);
                interfaceC3010Z.mo9803e(c0118i, i8);
                AbstractC1315o.m5667u(j8 != -9223372036854775807L);
                interfaceC3010Z.mo9804f(j8, 1, i8, 0, null);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m13954c(C0118I c0118i) {
        int i8 = 0;
        while (c0118i.m167b() != 0) {
            int iM159T = c0118i.m159T();
            i8 += iM159T;
            if (iM159T != 255) {
                return i8;
            }
        }
        return -1;
    }
}
