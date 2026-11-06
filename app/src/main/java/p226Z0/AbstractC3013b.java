package p226Z0;

import java.nio.ByteBuffer;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.C0115F;
import p010B0.C0118I;
import p463y0.C7884s;
import p463y0.C7889x;

/* JADX INFO: renamed from: Z0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3013b {

    /* JADX INFO: renamed from: a */
    private static final int[] f12567a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    private static final int[] f12568b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f12569c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    private static final int[] f12570d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    private static final int[] f12571e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f */
    private static final int[] f12572f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: Z0.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f12573a;

        /* JADX INFO: renamed from: b */
        public final int f12574b;

        /* JADX INFO: renamed from: c */
        public final int f12575c;

        /* JADX INFO: renamed from: d */
        public final int f12576d;

        /* JADX INFO: renamed from: e */
        public final int f12577e;

        /* JADX INFO: renamed from: f */
        public final int f12578f;

        /* JADX INFO: renamed from: g */
        public final int f12579g;

        private b(String str, int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f12573a = str;
            this.f12574b = i8;
            this.f12576d = i9;
            this.f12575c = i10;
            this.f12577e = i11;
            this.f12578f = i12;
            this.f12579g = i13;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m13882a(int i8, int i9, int i10) {
        return (i8 * i9) / (i10 * 32);
    }

    /* JADX INFO: renamed from: b */
    public static int m13883b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i8 = iPosition; i8 <= iLimit; i8++) {
            if ((AbstractC0144e0.m352Q(byteBuffer, i8 + 4) & (-2)) == -126718022) {
                return i8 - iPosition;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private static int m13884c(int i8, int i9) {
        int i10 = i9 / 2;
        if (i8 < 0) {
            return -1;
        }
        int[] iArr = f12568b;
        if (i8 >= iArr.length || i9 < 0) {
            return -1;
        }
        int[] iArr2 = f12572f;
        if (i10 >= iArr2.length) {
            return -1;
        }
        int i11 = iArr[i8];
        if (i11 == 44100) {
            return (iArr2[i10] + (i9 % 2)) * 2;
        }
        int i12 = f12571e[i10];
        return i11 == 32000 ? i12 * 6 : i12 * 4;
    }

    /* JADX INFO: renamed from: d */
    public static C7889x m13885d(C0118I c0118i, String str, String str2, C7884s c7884s) {
        C0115F c0115f = new C0115F();
        c0115f.m120m(c0118i);
        int i8 = f12568b[c0115f.m115h(2)];
        c0115f.m125r(8);
        int i9 = f12570d[c0115f.m115h(3)];
        if (c0115f.m115h(1) != 0) {
            i9++;
        }
        int i10 = f12571e[c0115f.m115h(5)] * DateTimeConstants.MILLIS_PER_SECOND;
        c0115f.m110c();
        c0118i.m179i0(c0115f.m111d());
        return new C7889x.b().m37125p0(str).m37095G0("audio/ac3").m37108Y(i9).m37096H0(i8).m37118i0(c7884s).m37129t0(str2).m37107X(i10).m37089A0(i10).m37104U();
    }

    /* JADX INFO: renamed from: e */
    public static int m13886e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f12567a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* JADX INFO: renamed from: f */
    public static b m13887f(C0115F c0115f) {
        int iM13884c;
        int i8;
        int i9;
        int i10;
        String str;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iM112e = c0115f.m112e();
        c0115f.m125r(40);
        boolean z8 = c0115f.m115h(5) > 10;
        c0115f.m123p(iM112e);
        int i17 = -1;
        if (z8) {
            c0115f.m125r(16);
            int iM115h = c0115f.m115h(2);
            if (iM115h == 0) {
                i17 = 0;
            } else if (iM115h == 1) {
                i17 = 1;
            } else if (iM115h == 2) {
                i17 = 2;
            }
            c0115f.m125r(3);
            iM13884c = (c0115f.m115h(11) + 1) * 2;
            int iM115h2 = c0115f.m115h(2);
            if (iM115h2 == 3) {
                i8 = f12569c[c0115f.m115h(2)];
                i12 = 3;
                i13 = 6;
            } else {
                int iM115h3 = c0115f.m115h(2);
                int i18 = f12567a[iM115h3];
                i12 = iM115h3;
                i8 = f12568b[iM115h2];
                i13 = i18;
            }
            i10 = i13 * 256;
            int iM13882a = m13882a(iM13884c, i8, i13);
            int iM115h4 = c0115f.m115h(3);
            boolean zM114g = c0115f.m114g();
            i9 = f12570d[iM115h4] + (zM114g ? 1 : 0);
            c0115f.m125r(10);
            if (c0115f.m114g()) {
                c0115f.m125r(8);
            }
            if (iM115h4 == 0) {
                c0115f.m125r(5);
                if (c0115f.m114g()) {
                    c0115f.m125r(8);
                }
            }
            if (i17 == 1 && c0115f.m114g()) {
                c0115f.m125r(16);
            }
            if (c0115f.m114g()) {
                if (iM115h4 > 2) {
                    c0115f.m125r(2);
                }
                if ((iM115h4 & 1) == 0 || iM115h4 <= 2) {
                    i15 = 6;
                } else {
                    i15 = 6;
                    c0115f.m125r(6);
                }
                if ((iM115h4 & 4) != 0) {
                    c0115f.m125r(i15);
                }
                if (zM114g && c0115f.m114g()) {
                    c0115f.m125r(5);
                }
                if (i17 == 0) {
                    if (c0115f.m114g()) {
                        i16 = 6;
                        c0115f.m125r(6);
                    } else {
                        i16 = 6;
                    }
                    if (iM115h4 == 0 && c0115f.m114g()) {
                        c0115f.m125r(i16);
                    }
                    if (c0115f.m114g()) {
                        c0115f.m125r(i16);
                    }
                    int iM115h5 = c0115f.m115h(2);
                    if (iM115h5 == 1) {
                        c0115f.m125r(5);
                    } else if (iM115h5 == 2) {
                        c0115f.m125r(12);
                    } else if (iM115h5 == 3) {
                        int iM115h6 = c0115f.m115h(5);
                        if (c0115f.m114g()) {
                            c0115f.m125r(5);
                            if (c0115f.m114g()) {
                                c0115f.m125r(4);
                            }
                            if (c0115f.m114g()) {
                                c0115f.m125r(4);
                            }
                            if (c0115f.m114g()) {
                                c0115f.m125r(4);
                            }
                            if (c0115f.m114g()) {
                                c0115f.m125r(4);
                            }
                            if (c0115f.m114g()) {
                                c0115f.m125r(4);
                            }
                            if (c0115f.m114g()) {
                                c0115f.m125r(4);
                            }
                            if (c0115f.m114g()) {
                                c0115f.m125r(4);
                            }
                            if (c0115f.m114g()) {
                                if (c0115f.m114g()) {
                                    c0115f.m125r(4);
                                }
                                if (c0115f.m114g()) {
                                    c0115f.m125r(4);
                                }
                            }
                        }
                        if (c0115f.m114g()) {
                            c0115f.m125r(5);
                            if (c0115f.m114g()) {
                                c0115f.m125r(7);
                                if (c0115f.m114g()) {
                                    c0115f.m125r(8);
                                }
                            }
                        }
                        c0115f.m125r((iM115h6 + 2) * 8);
                        c0115f.m110c();
                    }
                    if (iM115h4 < 2) {
                        if (c0115f.m114g()) {
                            c0115f.m125r(14);
                        }
                        if (iM115h4 == 0 && c0115f.m114g()) {
                            c0115f.m125r(14);
                        }
                    }
                    if (c0115f.m114g()) {
                        if (i12 == 0) {
                            c0115f.m125r(5);
                        } else {
                            for (int i19 = 0; i19 < i13; i19++) {
                                if (c0115f.m114g()) {
                                    c0115f.m125r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c0115f.m114g()) {
                c0115f.m125r(5);
                if (iM115h4 == 2) {
                    c0115f.m125r(4);
                }
                if (iM115h4 >= 6) {
                    c0115f.m125r(2);
                }
                if (c0115f.m114g()) {
                    c0115f.m125r(8);
                }
                if (iM115h4 == 0 && c0115f.m114g()) {
                    c0115f.m125r(8);
                }
                if (iM115h2 < 3) {
                    c0115f.m124q();
                }
            }
            if (i17 == 0 && i12 != 3) {
                c0115f.m124q();
            }
            if (i17 == 2 && (i12 == 3 || c0115f.m114g())) {
                i14 = 6;
                c0115f.m125r(6);
            } else {
                i14 = 6;
            }
            str = (c0115f.m114g() && c0115f.m115h(i14) == 1 && c0115f.m115h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i11 = iM13882a;
        } else {
            c0115f.m125r(32);
            int iM115h7 = c0115f.m115h(2);
            String str2 = iM115h7 == 3 ? null : "audio/ac3";
            int iM115h8 = c0115f.m115h(6);
            int i20 = f12571e[iM115h8 / 2] * DateTimeConstants.MILLIS_PER_SECOND;
            iM13884c = m13884c(iM115h7, iM115h8);
            c0115f.m125r(8);
            int iM115h9 = c0115f.m115h(3);
            if ((iM115h9 & 1) != 0 && iM115h9 != 1) {
                c0115f.m125r(2);
            }
            if ((iM115h9 & 4) != 0) {
                c0115f.m125r(2);
            }
            if (iM115h9 == 2) {
                c0115f.m125r(2);
            }
            int[] iArr = f12568b;
            i8 = iM115h7 < iArr.length ? iArr[iM115h7] : -1;
            i9 = f12570d[iM115h9] + (c0115f.m114g() ? 1 : 0);
            i10 = 1536;
            str = str2;
            i11 = i20;
        }
        return new b(str, i17, i9, i8, iM13884c, i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public static int m13888g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b9 = bArr[4];
        return m13884c((b9 & 192) >> 6, b9 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX INFO: renamed from: h */
    public static C7889x m13889h(C0118I c0118i, String str, String str2, C7884s c7884s) {
        String str3;
        C0115F c0115f = new C0115F();
        c0115f.m120m(c0118i);
        int iM115h = c0115f.m115h(13) * DateTimeConstants.MILLIS_PER_SECOND;
        c0115f.m125r(3);
        int i8 = f12568b[c0115f.m115h(2)];
        c0115f.m125r(10);
        int i9 = f12570d[c0115f.m115h(3)];
        if (c0115f.m115h(1) != 0) {
            i9++;
        }
        c0115f.m125r(3);
        int iM115h2 = c0115f.m115h(4);
        c0115f.m125r(1);
        if (iM115h2 > 0) {
            c0115f.m125r(6);
            if (c0115f.m115h(1) != 0) {
                i9 += 2;
            }
            c0115f.m125r(1);
        }
        if (c0115f.m109b() > 7) {
            c0115f.m125r(7);
            if (c0115f.m115h(1) != 0) {
                str3 = "audio/eac3-joc";
            } else {
                str3 = "audio/eac3";
            }
        } else {
            str3 = "audio/eac3";
        }
        c0115f.m110c();
        c0118i.m179i0(c0115f.m111d());
        return new C7889x.b().m37125p0(str).m37095G0(str3).m37108Y(i9).m37096H0(i8).m37118i0(c7884s).m37129t0(str2).m37089A0(iM115h).m37104U();
    }

    /* JADX INFO: renamed from: i */
    public static int m13890i(ByteBuffer byteBuffer, int i8) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i8) + ((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* JADX INFO: renamed from: j */
    public static int m13891j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b9 = bArr[7];
            if ((b9 & 254) == 186) {
                return 40 << ((bArr[(b9 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
