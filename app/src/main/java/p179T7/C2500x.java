package p179T7;

import p098K7.AbstractC1489j;
import p169S6.AbstractC2364j;
import p276d8.C5926h;
import p276d8.InterfaceC5922f;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T7.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2500x {

    /* JADX INFO: renamed from: c */
    private static final byte[] f10669c;

    /* JADX INFO: renamed from: a */
    public static final C2500x f10667a = new C2500x();

    /* JADX INFO: renamed from: b */
    private static final int[] f10668b = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* JADX INFO: renamed from: d */
    private static final a f10670d = new a();

    static {
        byte[] bArr = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        f10669c = bArr;
        int length = bArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            f10667a.m11935a(i8, f10668b[i8], f10669c[i8]);
        }
    }

    private C2500x() {
    }

    /* JADX INFO: renamed from: a */
    private final void m11935a(int i8, int i9, int i10) {
        a aVar = new a(i8, i10);
        a aVar2 = f10670d;
        while (i10 > 8) {
            i10 -= 8;
            int i11 = (i9 >>> i10) & 255;
            a[] aVarArrM11939a = aVar2.m11939a();
            AbstractC6232n.m31000b(aVarArrM11939a);
            a aVar3 = aVarArrM11939a[i11];
            if (aVar3 == null) {
                aVar3 = new a();
                aVarArrM11939a[i11] = aVar3;
            }
            aVar2 = aVar3;
        }
        int i12 = 8 - i10;
        int i13 = (i9 << i12) & 255;
        a[] aVarArrM11939a2 = aVar2.m11939a();
        AbstractC6232n.m31000b(aVarArrM11939a2);
        AbstractC2364j.m10994q(aVarArrM11939a2, aVar, i13, (1 << i12) + i13);
    }

    /* JADX INFO: renamed from: b */
    public final void m11936b(InterfaceC5924g interfaceC5924g, long j8, InterfaceC5922f interfaceC5922f) {
        AbstractC6232n.m31003e(interfaceC5924g, "source");
        AbstractC6232n.m31003e(interfaceC5922f, "sink");
        a aVar = f10670d;
        int iM6921b = 0;
        int iM11941c = 0;
        for (long j9 = 0; j9 < j8; j9++) {
            iM6921b = (iM6921b << 8) | AbstractC1489j.m6921b(interfaceC5924g.readByte(), 255);
            iM11941c += 8;
            while (iM11941c >= 8) {
                a[] aVarArrM11939a = aVar.m11939a();
                AbstractC6232n.m31000b(aVarArrM11939a);
                aVar = aVarArrM11939a[(iM6921b >>> (iM11941c - 8)) & 255];
                AbstractC6232n.m31000b(aVar);
                if (aVar.m11939a() == null) {
                    interfaceC5922f.writeByte(aVar.m11940b());
                    iM11941c -= aVar.m11941c();
                    aVar = f10670d;
                } else {
                    iM11941c -= 8;
                }
            }
        }
        while (iM11941c > 0) {
            a[] aVarArrM11939a2 = aVar.m11939a();
            AbstractC6232n.m31000b(aVarArrM11939a2);
            a aVar2 = aVarArrM11939a2[(iM6921b << (8 - iM11941c)) & 255];
            AbstractC6232n.m31000b(aVar2);
            if (aVar2.m11939a() != null || aVar2.m11941c() > iM11941c) {
                return;
            }
            interfaceC5922f.writeByte(aVar2.m11940b());
            iM11941c -= aVar2.m11941c();
            aVar = f10670d;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11937c(C5926h c5926h, InterfaceC5922f interfaceC5922f) {
        AbstractC6232n.m31003e(c5926h, "source");
        AbstractC6232n.m31003e(interfaceC5922f, "sink");
        int size = c5926h.size();
        long j8 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            int iM6921b = AbstractC1489j.m6921b(c5926h.m29788n(i9), 255);
            int i10 = f10668b[iM6921b];
            byte b9 = f10669c[iM6921b];
            j8 = (j8 << b9) | ((long) i10);
            i8 += b9;
            while (i8 >= 8) {
                i8 -= 8;
                interfaceC5922f.writeByte((int) (j8 >> i8));
            }
        }
        if (i8 > 0) {
            interfaceC5922f.writeByte((int) ((j8 << (8 - i8)) | (255 >>> i8)));
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m11938d(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        int size = c5926h.size();
        long j8 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            j8 += (long) f10669c[AbstractC1489j.m6921b(c5926h.m29788n(i8), 255)];
        }
        return (int) ((j8 + ((long) 7)) >> 3);
    }

    /* JADX INFO: renamed from: T7.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final a[] f10671a;

        /* JADX INFO: renamed from: b */
        private final int f10672b;

        /* JADX INFO: renamed from: c */
        private final int f10673c;

        public a() {
            this.f10671a = new a[256];
            this.f10672b = 0;
            this.f10673c = 0;
        }

        /* JADX INFO: renamed from: a */
        public final a[] m11939a() {
            return this.f10671a;
        }

        /* JADX INFO: renamed from: b */
        public final int m11940b() {
            return this.f10672b;
        }

        /* JADX INFO: renamed from: c */
        public final int m11941c() {
            return this.f10673c;
        }

        public a(int i8, int i9) {
            this.f10671a = null;
            this.f10672b = i8;
            int i10 = i9 & 7;
            this.f10673c = i10 == 0 ? 8 : i10;
        }
    }
}
