package p419t1;

import p010B0.C0118I;
import p226Z0.InterfaceC3006V;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: t1.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7324w {

    /* JADX INFO: renamed from: a */
    private static final int[] f31733a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: a */
    private static boolean m34516a(int i8) {
        if ((i8 >>> 8) == 3368816) {
            return true;
        }
        for (int i9 : f31733a) {
            if (i9 == i8) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC3006V m34517b(InterfaceC3033t interfaceC3033t) {
        return m34518c(interfaceC3033t, true);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0162  */
    /* JADX WARN: Code duplicated, block: B:104:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0168  */
    /* JADX WARN: Code duplicated, block: B:107:0x016b  */
    /* JADX WARN: Code duplicated, block: B:109:0x016e A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    private static InterfaceC3006V m34518c(InterfaceC3033t interfaceC3033t, boolean z8) {
        InterfaceC3006V interfaceC3006V;
        int i8;
        long jM152M;
        int i9;
        int i10;
        int i11;
        boolean z9;
        int[] iArr;
        long jMo13826b = interfaceC3033t.mo13826b();
        long j8 = -1;
        long j9 = 4096;
        if (jMo13826b != -1 && jMo13826b <= 4096) {
            j9 = jMo13826b;
        }
        int i12 = (int) j9;
        C0118I c0118i = new C0118I(64);
        int i13 = 0;
        int i14 = 0;
        boolean z10 = false;
        while (true) {
            if (i14 < i12) {
                c0118i.m173e0(8);
                if (interfaceC3033t.mo13829e(c0118i.m175g(), i13, 8, true)) {
                    long jM161V = c0118i.m161V();
                    int iM142C = c0118i.m142C();
                    if (jM161V == 1) {
                        interfaceC3033t.mo13836p(c0118i.m175g(), 8, 8);
                        i9 = 16;
                        c0118i.m178h0(16);
                        jM152M = c0118i.m152M();
                    } else {
                        if (jM161V == 0) {
                            long jMo13826b2 = interfaceC3033t.mo13826b();
                            if (jMo13826b2 != j8) {
                                jM161V = (jMo13826b2 - interfaceC3033t.mo13830f()) + ((long) 8);
                            }
                        }
                        jM152M = jM161V;
                        i9 = 8;
                    }
                    long j10 = i9;
                    if (jM152M < j10) {
                        interfaceC3006V = null;
                        if (iM142C != 1718773093 || i9 != 8) {
                            return new C7302a(iM142C, jM152M, i9);
                        }
                        jM152M = j10;
                    } else {
                        interfaceC3006V = null;
                    }
                    int i15 = i14 + i9;
                    if (iM142C == 1836019574 || iM142C == 1970628964) {
                        i12 += (int) jM152M;
                        i10 = iM142C;
                        if (jMo13826b != -1 && i12 > jMo13826b) {
                            i12 = (int) jMo13826b;
                        }
                        if (i10 == 1836019574) {
                            i14 = i15;
                            j8 = -1;
                            i13 = 0;
                        }
                    } else {
                        i10 = iM142C;
                    }
                    if (i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086) {
                        i13 = 0;
                        i14 = i15;
                    } else if (i10 == 1836019558 || i10 == 1836475768) {
                        i8 = 1;
                    } else {
                        if (i10 == 1835295092) {
                            z10 = true;
                        }
                        if ((i10 != 1937007212 || jM152M <= 1000000) && (((long) i15) + jM152M) - j10 < i12) {
                            int i16 = (int) (jM152M - j10);
                            i14 = i15 + i16;
                            if (i10 != 1718909296) {
                                i11 = 0;
                                if (i16 != 0) {
                                    interfaceC3033t.mo13831g(i16);
                                }
                            } else {
                                if (i16 < 8) {
                                    return new C7302a(i10, i16, 8);
                                }
                                c0118i.m173e0(i16);
                                i11 = 0;
                                interfaceC3033t.mo13836p(c0118i.m175g(), 0, i16);
                                int iM142C2 = c0118i.m142C();
                                if (m34516a(iM142C2)) {
                                    z10 = true;
                                }
                                c0118i.m180j0(4);
                                int iM167b = c0118i.m167b() / 4;
                                if (!z10 && iM167b > 0) {
                                    int[] iArr2 = new int[iM167b];
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 >= iM167b) {
                                            z9 = z10;
                                            iArr = iArr2;
                                            break;
                                        }
                                        int iM142C3 = c0118i.m142C();
                                        iArr2[i17] = iM142C3;
                                        if (m34516a(iM142C3)) {
                                            z9 = true;
                                            iArr = iArr2;
                                            break;
                                        }
                                        i17++;
                                    }
                                } else {
                                    z9 = z10;
                                    iArr = interfaceC3006V;
                                }
                                if (!z9) {
                                    return new C7301B(iM142C2, iArr);
                                }
                                z10 = z9;
                            }
                            i13 = i11;
                        } else {
                            i8 = 0;
                        }
                    }
                    jMo13826b = jMo13826b;
                    j8 = -1;
                }
                if (!z10) {
                    return C7320s.f31720a;
                }
                if (z8 != i8) {
                    return i8 != 0 ? C7310i.f31669b : C7310i.f31670c;
                }
                return interfaceC3006V;
            }
            interfaceC3006V = null;
            i8 = i13;
            if (!z10) {
                return C7320s.f31720a;
            }
            if (z8 != i8) {
                if (i8 != 0) {
                }
            }
            return interfaceC3006V;
        }
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC3006V m34519d(InterfaceC3033t interfaceC3033t) {
        return m34518c(interfaceC3033t, false);
    }
}
