package p289f1;

import java.util.Collections;
import p010B0.C0118I;
import p226Z0.AbstractC3011a;
import p226Z0.InterfaceC3010Z;
import p463y0.C7889x;

/* JADX INFO: renamed from: f1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6055a extends AbstractC6059e {

    /* JADX INFO: renamed from: e */
    private static final int[] f27164e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b */
    private boolean f27165b;

    /* JADX INFO: renamed from: c */
    private boolean f27166c;

    /* JADX INFO: renamed from: d */
    private int f27167d;

    public C6055a(InterfaceC3010Z interfaceC3010Z) {
        super(interfaceC3010Z);
    }

    @Override // p289f1.AbstractC6059e
    /* JADX INFO: renamed from: b */
    protected boolean mo30542b(C0118I c0118i) throws AbstractC6059e.a {
        if (this.f27165b) {
            c0118i.m180j0(1);
        } else {
            int iM159T = c0118i.m159T();
            int i8 = (iM159T >> 4) & 15;
            this.f27167d = i8;
            if (i8 == 2) {
                this.f27188a.mo9917c(new C7889x.b().m37112c0("video/x-flv").m37095G0("audio/mpeg").m37108Y(1).m37096H0(f27164e[(iM159T >> 2) & 3]).m37104U());
                this.f27166c = true;
            } else if (i8 == 7 || i8 == 8) {
                this.f27188a.mo9917c(new C7889x.b().m37112c0("video/x-flv").m37095G0(i8 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").m37108Y(1).m37096H0(8000).m37104U());
                this.f27166c = true;
            } else if (i8 != 10) {
                throw new AbstractC6059e.a("Audio format not supported: " + this.f27167d);
            }
            this.f27165b = true;
        }
        return true;
    }

    @Override // p289f1.AbstractC6059e
    /* JADX INFO: renamed from: c */
    protected boolean mo30543c(C0118I c0118i, long j8) {
        if (this.f27167d == 2) {
            int iM167b = c0118i.m167b();
            this.f27188a.mo9803e(c0118i, iM167b);
            this.f27188a.mo9804f(j8, 1, iM167b, 0, null);
            return true;
        }
        int iM159T = c0118i.m159T();
        if (iM159T != 0 || this.f27166c) {
            if (this.f27167d == 10 && iM159T != 1) {
                return false;
            }
            int iM167b2 = c0118i.m167b();
            this.f27188a.mo9803e(c0118i, iM167b2);
            this.f27188a.mo9804f(j8, 1, iM167b2, 0, null);
            return true;
        }
        int iM167b3 = c0118i.m167b();
        byte[] bArr = new byte[iM167b3];
        c0118i.m189x(bArr, 0, iM167b3);
        AbstractC3011a.b bVarM13876e = AbstractC3011a.m13876e(bArr);
        this.f27188a.mo9917c(new C7889x.b().m37112c0("video/x-flv").m37095G0("audio/mp4a-latm").m37110a0(bVarM13876e.f12559c).m37108Y(bVarM13876e.f12558b).m37096H0(bVarM13876e.f12557a).m37126q0(Collections.singletonList(bArr)).m37104U());
        this.f27166c = true;
        return false;
    }
}
