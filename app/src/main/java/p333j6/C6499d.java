package p333j6;

import android.support.v4.media.session.AbstractC3307b;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import p141P5.C1995v;
import p141P5.EnumC1974a;
import p141P5.EnumC1980g;
import p141P5.InterfaceC1994u;
import p204W5.C2698b;
import p369n6.C6737d;
import p369n6.EnumC6736c;

/* JADX INFO: renamed from: j6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6499d implements InterfaceC1994u {
    /* JADX INFO: renamed from: b */
    private static C2698b m31836b(byte[][] bArr, int i8) {
        int i9 = i8 * 2;
        C2698b c2698b = new C2698b(bArr[0].length + i9, bArr.length + i9);
        c2698b.m12696b();
        int iM12703j = (c2698b.m12703j() - i8) - 1;
        int i10 = 0;
        while (i10 < bArr.length) {
            byte[] bArr2 = bArr[i10];
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                if (bArr2[i11] == 1) {
                    c2698b.m12710u(i11 + i8, iM12703j);
                }
            }
            i10++;
            iM12703j--;
        }
        return c2698b;
    }

    /* JADX INFO: renamed from: c */
    private static C2698b m31837c(C6737d c6737d, String str, int i8, int i9, int i10, int i11, boolean z8) throws C1995v {
        boolean z9;
        c6737d.m32344e(str, i8, z8);
        byte[][] bArrM32333b = c6737d.m32345f().m32333b(1, 4);
        if ((i10 > i9) != (bArrM32333b[0].length < bArrM32333b.length)) {
            bArrM32333b = m31838d(bArrM32333b);
            z9 = true;
        } else {
            z9 = false;
        }
        int iMin = Math.min(i9 / bArrM32333b[0].length, i10 / bArrM32333b.length);
        if (iMin <= 1) {
            return m31836b(bArrM32333b, i11);
        }
        byte[][] bArrM32333b2 = c6737d.m32345f().m32333b(iMin, iMin * 4);
        if (z9) {
            bArrM32333b2 = m31838d(bArrM32333b2);
        }
        return m31836b(bArrM32333b2, i11);
    }

    /* JADX INFO: renamed from: d */
    private static byte[][] m31838d(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i8 = 0; i8 < bArr.length; i8++) {
            int length = (bArr.length - i8) - 1;
            for (int i9 = 0; i9 < bArr[0].length; i9++) {
                bArr2[i9][length] = bArr[i8][i9];
            }
        }
        return bArr2;
    }

    @Override // p141P5.InterfaceC1994u
    /* JADX INFO: renamed from: a */
    public C2698b mo9435a(String str, EnumC1974a enumC1974a, int i8, int i9, Map map) {
        if (enumC1974a != EnumC1974a.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got " + enumC1974a);
        }
        C6737d c6737d = new C6737d();
        boolean z8 = false;
        int i10 = 30;
        int i11 = 2;
        if (map != null) {
            EnumC1980g enumC1980g = EnumC1980g.PDF417_COMPACT;
            if (map.containsKey(enumC1980g)) {
                c6737d.m32346h(Boolean.parseBoolean(map.get(enumC1980g).toString()));
            }
            EnumC1980g enumC1980g2 = EnumC1980g.PDF417_COMPACTION;
            if (map.containsKey(enumC1980g2)) {
                c6737d.m32347i(EnumC6736c.valueOf(map.get(enumC1980g2).toString()));
            }
            EnumC1980g enumC1980g3 = EnumC1980g.PDF417_DIMENSIONS;
            if (map.containsKey(enumC1980g3)) {
                AbstractC3307b.m14783a(map.get(enumC1980g3));
                throw null;
            }
            EnumC1980g enumC1980g4 = EnumC1980g.MARGIN;
            i10 = map.containsKey(enumC1980g4) ? Integer.parseInt(map.get(enumC1980g4).toString()) : 30;
            EnumC1980g enumC1980g5 = EnumC1980g.ERROR_CORRECTION;
            i11 = map.containsKey(enumC1980g5) ? Integer.parseInt(map.get(enumC1980g5).toString()) : 2;
            EnumC1980g enumC1980g6 = EnumC1980g.CHARACTER_SET;
            if (map.containsKey(enumC1980g6)) {
                c6737d.m32348j(Charset.forName(map.get(enumC1980g6).toString()));
            }
            EnumC1980g enumC1980g7 = EnumC1980g.PDF417_AUTO_ECI;
            if (map.containsKey(enumC1980g7) && Boolean.parseBoolean(map.get(enumC1980g7).toString())) {
                z8 = true;
            }
        }
        return m31837c(c6737d, str, i11, i8, i9, i10, z8);
    }
}
