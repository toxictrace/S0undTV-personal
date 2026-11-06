package p284e6;

import java.util.Map;
import p141P5.C1977d;
import p141P5.C1981h;
import p204W5.C2698b;
import p204W5.C2701e;
import p222Y5.C2975a;
import p222Y5.C2977c;
import p222Y5.C2979e;

/* JADX INFO: renamed from: e6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6022c {

    /* JADX INFO: renamed from: a */
    private final C2977c f27090a = new C2977c(C2975a.f12455o);

    /* JADX INFO: renamed from: a */
    private int m30407a(byte[] bArr, int i8, int i9, int i10, int i11) throws C1977d {
        int i12 = i9 + i10;
        int i13 = i11 == 0 ? 1 : 2;
        int[] iArr = new int[i12 / i13];
        for (int i14 = 0; i14 < i12; i14++) {
            if (i11 == 0 || i14 % 2 == i11 - 1) {
                iArr[i14 / i13] = bArr[i14 + i8] & 255;
            }
        }
        try {
            int iM13796a = this.f27090a.m13796a(iArr, i10 / i13);
            for (int i15 = 0; i15 < i9; i15++) {
                if (i11 == 0 || i15 % 2 == i11 - 1) {
                    bArr[i15 + i8] = (byte) iArr[i15 / i13];
                }
            }
            return iM13796a;
        } catch (C2979e unused) {
            throw C1977d.m9417a();
        }
    }

    /* JADX INFO: renamed from: b */
    public C2701e m30408b(C2698b c2698b, Map map) throws C1981h, C1977d {
        int iM30407a;
        byte[] bArr;
        byte[] bArrM30397a = new C6020a(c2698b).m30397a();
        int iM30407a2 = m30407a(bArrM30397a, 0, 10, 10, 0);
        int i8 = bArrM30397a[0] & 15;
        if (i8 == 2 || i8 == 3 || i8 == 4) {
            iM30407a = iM30407a2 + m30407a(bArrM30397a, 20, 84, 40, 1) + m30407a(bArrM30397a, 20, 84, 40, 2);
            bArr = new byte[94];
        } else {
            if (i8 != 5) {
                throw C1981h.m9421a();
            }
            iM30407a = iM30407a2 + m30407a(bArrM30397a, 20, 68, 56, 1) + m30407a(bArrM30397a, 20, 68, 56, 2);
            bArr = new byte[78];
        }
        System.arraycopy(bArrM30397a, 0, bArr, 0, 10);
        System.arraycopy(bArrM30397a, 20, bArr, 10, bArr.length - 10);
        C2701e c2701eM30398a = AbstractC6021b.m30398a(bArr, i8);
        c2701eM30398a.m12737n(Integer.valueOf(iM30407a));
        return c2701eM30398a;
    }
}
