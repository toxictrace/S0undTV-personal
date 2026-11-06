package p065H1;

import android.util.Pair;
import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0156k0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3033t;
import p463y0.C7849G;

/* JADX INFO: renamed from: H1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0886d {

    /* JADX INFO: renamed from: a */
    private static final byte[] f3523a = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: b */
    private static final byte[] f3524b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    /* JADX INFO: renamed from: H1.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f3525a;

        /* JADX INFO: renamed from: b */
        public final long f3526b;

        private a(int i8, long j8) {
            this.f3525a = i8;
            this.f3526b = j8;
        }

        /* JADX INFO: renamed from: a */
        public static a m3952a(InterfaceC3033t interfaceC3033t, C0118I c0118i) {
            interfaceC3033t.mo13836p(c0118i.m175g(), 0, 8);
            c0118i.m179i0(0);
            return new a(c0118i.m142C(), c0118i.m149J());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3947a(InterfaceC3033t interfaceC3033t) {
        C0118I c0118i = new C0118I(8);
        int i8 = a.m3952a(interfaceC3033t, c0118i).f3525a;
        if (i8 != 1380533830 && i8 != 1380333108) {
            return false;
        }
        interfaceC3033t.mo13836p(c0118i.m175g(), 0, 4);
        c0118i.m179i0(0);
        int iM142C = c0118i.m142C();
        if (iM142C == 1463899717) {
            return true;
        }
        AbstractC0172u.m608c("WavHeaderReader", "Unsupported form type: " + iM142C);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static C0885c m3948b(InterfaceC3033t interfaceC3033t) throws C7849G {
        byte[] bArr;
        byte[] bArr2;
        int i8;
        int i9;
        C0118I c0118i = new C0118I(16);
        a aVarM3950d = m3950d(1718449184, interfaceC3033t, c0118i);
        AbstractC1315o.m5667u(aVarM3950d.f3526b >= 16);
        interfaceC3033t.mo13836p(c0118i.m175g(), 0, 16);
        c0118i.m179i0(0);
        int iM151L = c0118i.m151L();
        int iM151L2 = c0118i.m151L();
        int iM150K = c0118i.m150K();
        int iM150K2 = c0118i.m150K();
        int iM151L3 = c0118i.m151L();
        int iM151L4 = c0118i.m151L();
        int i10 = ((int) aVarM3950d.f3526b) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            interfaceC3033t.mo13836p(bArr, 0, i10);
            if (iM151L == 65534 && i10 == 24) {
                C0118I c0118i2 = new C0118I(bArr);
                c0118i2.m151L();
                int iM151L5 = c0118i2.m151L();
                if (iM151L5 != 0 && iM151L5 != iM151L4) {
                    throw C7849G.m36774e("validBits ( " + iM151L5 + ")  != bitsPerSample( " + iM151L4 + ") are not supported");
                }
                int iM150K3 = c0118i2.m150K();
                if (!AbstractC0156k0.m526b(iM150K3, iM151L2)) {
                    throw C7849G.m36774e("Channel mask " + iM150K3 + " is invalid or does not match channel count " + iM151L2);
                }
                int iM151L6 = c0118i2.m151L();
                byte[] bArr3 = new byte[14];
                c0118i2.m189x(bArr3, 0, 14);
                if (!Arrays.equals(bArr3, f3523a) && !Arrays.equals(bArr3, f3524b)) {
                    throw C7849G.m36774e("invalid wav format extension guid");
                }
                bArr2 = bArr;
                i9 = iM150K3;
                i8 = iM151L6;
            }
            interfaceC3033t.mo13834k((int) (interfaceC3033t.mo13830f() - interfaceC3033t.getPosition()));
            return new C0885c(i8, iM151L2, iM150K, iM150K2, iM151L3, iM151L4, bArr2, i9);
        }
        bArr = AbstractC0144e0.f474f;
        bArr2 = bArr;
        i8 = iM151L;
        i9 = 0;
        interfaceC3033t.mo13834k((int) (interfaceC3033t.mo13830f() - interfaceC3033t.getPosition()));
        return new C0885c(i8, iM151L2, iM150K, iM150K2, iM151L3, iM151L4, bArr2, i9);
    }

    /* JADX INFO: renamed from: c */
    public static long m3949c(InterfaceC3033t interfaceC3033t) {
        C0118I c0118i = new C0118I(8);
        a aVarM3952a = a.m3952a(interfaceC3033t, c0118i);
        if (aVarM3952a.f3525a != 1685272116) {
            interfaceC3033t.mo13833j();
            return -1L;
        }
        interfaceC3033t.mo13831g(8);
        c0118i.m179i0(0);
        interfaceC3033t.mo13836p(c0118i.m175g(), 0, 8);
        long jM147H = c0118i.m147H();
        interfaceC3033t.mo13834k(((int) aVarM3952a.f3526b) + 8);
        return jM147H;
    }

    /* JADX INFO: renamed from: d */
    private static a m3950d(int i8, InterfaceC3033t interfaceC3033t, C0118I c0118i) throws C7849G {
        a aVarM3952a = a.m3952a(interfaceC3033t, c0118i);
        while (aVarM3952a.f3525a != i8) {
            AbstractC0172u.m613h("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarM3952a.f3525a);
            long j8 = aVarM3952a.f3526b;
            long j9 = 8 + j8;
            if (j8 % 2 != 0) {
                j9 = 9 + j8;
            }
            if (j9 > 2147483647L) {
                throw C7849G.m36774e("Chunk is too large (~2GB+) to skip; id: " + aVarM3952a.f3525a);
            }
            interfaceC3033t.mo13834k((int) j9);
            aVarM3952a = a.m3952a(interfaceC3033t, c0118i);
        }
        return aVarM3952a;
    }

    /* JADX INFO: renamed from: e */
    public static Pair m3951e(InterfaceC3033t interfaceC3033t) throws C7849G {
        interfaceC3033t.mo13833j();
        a aVarM3950d = m3950d(1684108385, interfaceC3033t, new C0118I(8));
        interfaceC3033t.mo13834k(8);
        return Pair.create(Long.valueOf(interfaceC3033t.getPosition()), Long.valueOf(aVarM3950d.f3526b));
    }
}
