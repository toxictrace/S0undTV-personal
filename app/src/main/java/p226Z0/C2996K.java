package p226Z0;

import java.io.EOFException;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p364n1.C6696i;
import p463y0.C7847E;

/* JADX INFO: renamed from: Z0.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2996K {

    /* JADX INFO: renamed from: a */
    private final C0118I f12511a = new C0118I(10);

    /* JADX INFO: renamed from: b */
    private boolean m13845b(InterfaceC3033t interfaceC3033t, int i8) {
        int i9 = 0;
        do {
            int i10 = i9 % 10;
            int i11 = i10 + 10;
            if (i10 == 0 && i9 != 0) {
                System.arraycopy(this.f12511a.m175g(), 10, this.f12511a.m175g(), 0, 9);
            }
            int i12 = i9 != 0 ? 1 : 10;
            try {
                interfaceC3033t.mo13836p(this.f12511a.m175g(), i11 - i12, i12);
                this.f12511a.m179i0(i10);
                this.f12511a.m178h0(i11);
                if (this.f12511a.m187u() == 4801587) {
                    this.f12511a.m180j0(3);
                    if (C6696i.m32198B(this.f12511a.m159T())) {
                        this.f12511a.m179i0(i10);
                        return true;
                    }
                } else if (AbstractC2998M.m13860j(this.f12511a.m185s()) != -1) {
                    return false;
                }
                if (i9 == 0) {
                    this.f12511a.m172e(20);
                }
                i9++;
            } catch (EOFException unused) {
            }
        } while (i9 <= i8);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C7847E m13846a(InterfaceC3033t interfaceC3033t, C6696i.a aVar, int i8) throws Throwable {
        C7847E c7847eM32224f = null;
        int i9 = 0;
        while (m13845b(interfaceC3033t, i8)) {
            int iM177h = this.f12511a.m177h();
            this.f12511a.m180j0(6);
            int iM158S = this.f12511a.m158S();
            int i10 = iM158S + 10;
            if (interfaceC3033t.mo13826b() != -1 && interfaceC3033t.mo13830f() + ((long) iM158S) > interfaceC3033t.mo13826b()) {
                AbstractC0172u.m613h("Id3Peeker", "Skipping ID3 tag with tagLength=" + i10 + " greater than input length=" + interfaceC3033t.mo13826b());
                break;
            }
            if (c7847eM32224f == null) {
                byte[] bArr = new byte[i10];
                System.arraycopy(this.f12511a.m175g(), iM177h, bArr, 0, 10);
                interfaceC3033t.mo13836p(bArr, 10, iM158S);
                c7847eM32224f = new C6696i(aVar).m32224f(bArr, i10);
            } else {
                interfaceC3033t.mo13831g(iM158S);
            }
            i9 += i10;
        }
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13831g(i9);
        return c7847eM32224f;
    }
}
