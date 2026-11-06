package p388p6;

import p141P5.C1981h;
import p204W5.C2698b;

/* JADX INFO: renamed from: p6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6912a {

    /* JADX INFO: renamed from: a */
    private final C2698b f29900a;

    /* JADX INFO: renamed from: b */
    private C6921j f29901b;

    /* JADX INFO: renamed from: c */
    private C6918g f29902c;

    /* JADX INFO: renamed from: d */
    private boolean f29903d;

    C6912a(C2698b c2698b) throws C1981h {
        int iM12703j = c2698b.m12703j();
        if (iM12703j < 21 || (iM12703j & 3) != 1) {
            throw C1981h.m9421a();
        }
        this.f29900a = c2698b;
    }

    /* JADX INFO: renamed from: a */
    private int m32808a(int i8, int i9, int i10) {
        return this.f29903d ? this.f29900a.m12700g(i9, i8) : this.f29900a.m12700g(i8, i9) ? (i10 << 1) | 1 : i10 << 1;
    }

    /* JADX INFO: renamed from: b */
    void m32809b() {
        int i8 = 0;
        while (i8 < this.f29900a.m12706p()) {
            int i9 = i8 + 1;
            for (int i10 = i9; i10 < this.f29900a.m12703j(); i10++) {
                if (this.f29900a.m12700g(i8, i10) != this.f29900a.m12700g(i10, i8)) {
                    this.f29900a.m12699e(i10, i8);
                    this.f29900a.m12699e(i8, i10);
                }
            }
            i8 = i9;
        }
    }

    /* JADX INFO: renamed from: c */
    byte[] m32810c() throws C1981h {
        C6918g c6918gM32811d = m32811d();
        C6921j c6921jM32812e = m32812e();
        EnumC6914c enumC6914c = EnumC6914c.values()[c6918gM32811d.m32838c()];
        int iM12703j = this.f29900a.m12703j();
        enumC6914c.m32820i(this.f29900a, iM12703j);
        C2698b c2698bM32849a = c6921jM32812e.m32849a();
        byte[] bArr = new byte[c6921jM32812e.m32853h()];
        int i8 = iM12703j - 1;
        boolean z8 = true;
        int i9 = i8;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i9 > 0) {
            if (i9 == 6) {
                i9--;
            }
            for (int i13 = 0; i13 < iM12703j; i13++) {
                int i14 = z8 ? i8 - i13 : i13;
                for (int i15 = 0; i15 < 2; i15++) {
                    int i16 = i9 - i15;
                    if (!c2698bM32849a.m12700g(i16, i14)) {
                        i11++;
                        i12 <<= 1;
                        if (this.f29900a.m12700g(i16, i14)) {
                            i12 |= 1;
                        }
                        if (i11 == 8) {
                            bArr[i10] = (byte) i12;
                            i10++;
                            i11 = 0;
                            i12 = 0;
                        }
                    }
                }
            }
            z8 = !z8;
            i9 -= 2;
        }
        if (i10 == c6921jM32812e.m32853h()) {
            return bArr;
        }
        throw C1981h.m9421a();
    }

    /* JADX INFO: renamed from: d */
    C6918g m32811d() throws C1981h {
        C6918g c6918g = this.f29902c;
        if (c6918g != null) {
            return c6918g;
        }
        int iM32808a = 0;
        int iM32808a2 = 0;
        for (int i8 = 0; i8 < 6; i8++) {
            iM32808a2 = m32808a(i8, 8, iM32808a2);
        }
        int iM32808a3 = m32808a(8, 7, m32808a(8, 8, m32808a(7, 8, iM32808a2)));
        for (int i9 = 5; i9 >= 0; i9--) {
            iM32808a3 = m32808a(8, i9, iM32808a3);
        }
        int iM12703j = this.f29900a.m12703j();
        int i10 = iM12703j - 7;
        for (int i11 = iM12703j - 1; i11 >= i10; i11--) {
            iM32808a = m32808a(8, i11, iM32808a);
        }
        for (int i12 = iM12703j - 8; i12 < iM12703j; i12++) {
            iM32808a = m32808a(i12, 8, iM32808a);
        }
        C6918g c6918gM32835a = C6918g.m32835a(iM32808a3, iM32808a);
        this.f29902c = c6918gM32835a;
        if (c6918gM32835a != null) {
            return c6918gM32835a;
        }
        throw C1981h.m9421a();
    }

    /* JADX INFO: renamed from: e */
    C6921j m32812e() throws C1981h {
        C6921j c6921j = this.f29901b;
        if (c6921j != null) {
            return c6921j;
        }
        int iM12703j = this.f29900a.m12703j();
        int i8 = (iM12703j - 17) / 4;
        if (i8 <= 6) {
            return C6921j.m32848i(i8);
        }
        int i9 = iM12703j - 11;
        int iM32808a = 0;
        int iM32808a2 = 0;
        for (int i10 = 5; i10 >= 0; i10--) {
            for (int i11 = iM12703j - 9; i11 >= i9; i11--) {
                iM32808a2 = m32808a(i11, i10, iM32808a2);
            }
        }
        C6921j c6921jM32846c = C6921j.m32846c(iM32808a2);
        if (c6921jM32846c != null && c6921jM32846c.m32851e() == iM12703j) {
            this.f29901b = c6921jM32846c;
            return c6921jM32846c;
        }
        for (int i12 = 5; i12 >= 0; i12--) {
            for (int i13 = iM12703j - 9; i13 >= i9; i13--) {
                iM32808a = m32808a(i12, i13, iM32808a);
            }
        }
        C6921j c6921jM32846c2 = C6921j.m32846c(iM32808a);
        if (c6921jM32846c2 == null || c6921jM32846c2.m32851e() != iM12703j) {
            throw C1981h.m9421a();
        }
        this.f29901b = c6921jM32846c2;
        return c6921jM32846c2;
    }

    /* JADX INFO: renamed from: f */
    void m32813f() {
        if (this.f29902c == null) {
            return;
        }
        EnumC6914c.values()[this.f29902c.m32838c()].m32820i(this.f29900a, this.f29900a.m12703j());
    }

    /* JADX INFO: renamed from: g */
    void m32814g(boolean z8) {
        this.f29901b = null;
        this.f29902c = null;
        this.f29903d = z8;
    }
}
