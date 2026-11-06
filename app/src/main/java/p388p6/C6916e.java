package p388p6;

import java.util.Map;
import p141P5.C1977d;
import p141P5.C1981h;
import p204W5.C2698b;
import p204W5.C2701e;
import p222Y5.C2975a;
import p222Y5.C2977c;
import p222Y5.C2979e;

/* JADX INFO: renamed from: p6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6916e {

    /* JADX INFO: renamed from: a */
    private final C2977c f29917a = new C2977c(C2975a.f12452l);

    /* JADX INFO: renamed from: a */
    private int m32829a(byte[] bArr, int i8) throws C1977d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i9 = 0; i9 < length; i9++) {
            iArr[i9] = bArr[i9] & 255;
        }
        try {
            int iM13796a = this.f29917a.m13796a(iArr, bArr.length - i8);
            for (int i10 = 0; i10 < i8; i10++) {
                bArr[i10] = (byte) iArr[i10];
            }
            return iM13796a;
        } catch (C2979e unused) {
            throw C1977d.m9417a();
        }
    }

    /* JADX INFO: renamed from: c */
    private C2701e m32830c(C6912a c6912a, Map map) throws C1981h {
        C6921j c6921jM32812e = c6912a.m32812e();
        EnumC6917f enumC6917fM32839d = c6912a.m32811d().m32839d();
        C6913b[] c6913bArrM32815b = C6913b.m32815b(c6912a.m32810c(), c6921jM32812e, enumC6917fM32839d);
        int iM32817c = 0;
        for (C6913b c6913b : c6913bArrM32815b) {
            iM32817c += c6913b.m32817c();
        }
        byte[] bArr = new byte[iM32817c];
        int iM32829a = 0;
        int i8 = 0;
        for (C6913b c6913b2 : c6913bArrM32815b) {
            byte[] bArrM32816a = c6913b2.m32816a();
            int iM32817c2 = c6913b2.m32817c();
            iM32829a += m32829a(bArrM32816a, iM32817c2);
            int i9 = 0;
            while (i9 < iM32817c2) {
                bArr[i8] = bArrM32816a[i9];
                i9++;
                i8++;
            }
        }
        C2701e c2701eM32821a = AbstractC6915d.m32821a(bArr, c6921jM32812e, enumC6917fM32839d, map);
        c2701eM32821a.m12737n(Integer.valueOf(iM32829a));
        return c2701eM32821a;
    }

    /* JADX INFO: renamed from: b */
    public C2701e m32831b(C2698b c2698b, Map map) throws C1981h, C1977d {
        C1977d e9;
        C6912a c6912a = new C6912a(c2698b);
        C1981h c1981h = null;
        try {
            return m32830c(c6912a, map);
        } catch (C1977d e10) {
            e9 = e10;
            try {
                c6912a.m32813f();
                c6912a.m32814g(true);
                c6912a.m32812e();
                c6912a.m32811d();
                c6912a.m32809b();
                C2701e c2701eM32830c = m32830c(c6912a, map);
                c2701eM32830c.m12739p(new C6920i(true));
                return c2701eM32830c;
            } catch (C1977d | C1981h unused) {
                if (c1981h != null) {
                    throw c1981h;
                }
                throw e9;
            }
        } catch (C1981h e11) {
            e9 = null;
            c1981h = e11;
            c6912a.m32813f();
            c6912a.m32814g(true);
            c6912a.m32812e();
            c6912a.m32811d();
            c6912a.m32809b();
            C2701e c2701eM32830c2 = m32830c(c6912a, map);
            c2701eM32830c2.m12739p(new C6920i(true));
            return c2701eM32830c2;
        }
    }
}
