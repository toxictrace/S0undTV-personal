package p241a6;

import p141P5.C1977d;
import p141P5.C1981h;
import p204W5.C2698b;
import p204W5.C2701e;
import p222Y5.C2975a;
import p222Y5.C2977c;
import p222Y5.C2979e;

/* JADX INFO: renamed from: a6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3284d {

    /* JADX INFO: renamed from: a */
    private final C2977c f13267a = new C2977c(C2975a.f12453m);

    /* JADX INFO: renamed from: a */
    private int m14704a(byte[] bArr, int i8) throws C1977d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i9 = 0; i9 < length; i9++) {
            iArr[i9] = bArr[i9] & 255;
        }
        try {
            int iM13796a = this.f13267a.m13796a(iArr, bArr.length - i8);
            for (int i10 = 0; i10 < i8; i10++) {
                bArr[i10] = (byte) iArr[i10];
            }
            return iM13796a;
        } catch (C2979e unused) {
            throw C1977d.m9417a();
        }
    }

    /* JADX INFO: renamed from: b */
    public C2701e m14705b(C2698b c2698b) throws C1981h {
        C3281a c3281a = new C3281a(c2698b);
        C3282b[] c3282bArrM14690b = C3282b.m14690b(c3281a.m14689c(), c3281a.m14688b());
        int iM14692c = 0;
        for (C3282b c3282b : c3282bArrM14690b) {
            iM14692c += c3282b.m14692c();
        }
        byte[] bArr = new byte[iM14692c];
        int length = c3282bArrM14690b.length;
        int iM14704a = 0;
        for (int i8 = 0; i8 < length; i8++) {
            C3282b c3282b2 = c3282bArrM14690b[i8];
            byte[] bArrM14691a = c3282b2.m14691a();
            int iM14692c2 = c3282b2.m14692c();
            iM14704a += m14704a(bArrM14691a, iM14692c2);
            for (int i9 = 0; i9 < iM14692c2; i9++) {
                bArr[(i9 * length) + i8] = bArrM14691a[i9];
            }
        }
        C2701e c2701eM14693a = AbstractC3283c.m14693a(bArr);
        c2701eM14693a.m12737n(Integer.valueOf(iM14704a));
        return c2701eM14693a;
    }
}
