package p428u1;

import java.util.Arrays;
import java.util.List;
import p010B0.C0118I;
import p019C0.AbstractC0237j;
import p019C0.AbstractC0241n;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p226Z0.AbstractC3014b0;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: u1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7425h extends AbstractC7426i {

    /* JADX INFO: renamed from: o */
    private static final byte[] f32202o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: p */
    private static final byte[] f32203p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: n */
    private boolean f32204n;

    C7425h() {
    }

    /* JADX INFO: renamed from: n */
    private static boolean m34969n(C0118I c0118i, byte[] bArr) {
        if (c0118i.m167b() < bArr.length) {
            return false;
        }
        int iM177h = c0118i.m177h();
        byte[] bArr2 = new byte[bArr.length];
        c0118i.m189x(bArr2, 0, bArr.length);
        c0118i.m179i0(iM177h);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m34970o(C0118I c0118i) {
        return m34969n(c0118i, f32202o);
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: f */
    protected long mo34952f(C0118I c0118i) {
        return m34976c(AbstractC0237j.m927e(c0118i.m175g()));
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: h */
    protected boolean mo34953h(C0118I c0118i, long j8, AbstractC7426i.b bVar) {
        if (m34969n(c0118i, f32202o)) {
            byte[] bArrCopyOf = Arrays.copyOf(c0118i.m175g(), c0118i.m182l());
            int iM925c = AbstractC0237j.m925c(bArrCopyOf);
            List listM923a = AbstractC0237j.m923a(bArrCopyOf);
            if (bVar.f32218a != null) {
                return true;
            }
            bVar.f32218a = new C7889x.b().m37112c0("audio/ogg").m37095G0("audio/opus").m37108Y(iM925c).m37096H0(48000).m37126q0(listM923a).m37104U();
            return true;
        }
        byte[] bArr = f32203p;
        if (!m34969n(c0118i, bArr)) {
            AbstractC1315o.m5662p(bVar.f32218a);
            return false;
        }
        AbstractC1315o.m5662p(bVar.f32218a);
        if (this.f32204n) {
            return true;
        }
        this.f32204n = true;
        c0118i.m180j0(bArr.length);
        C7847E c7847eM13893b = AbstractC3014b0.m13893b(AbstractC1451w.m6730y(AbstractC0241n.m972k(c0118i, false, false).f886b));
        if (c7847eM13893b == null) {
            return true;
        }
        bVar.f32218a = bVar.f32218a.m37038b().m37133x0(c7847eM13893b.m36741b(bVar.f32218a.f34889m)).m37104U();
        return true;
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: l */
    protected void mo34954l(boolean z8) {
        super.mo34954l(z8);
        if (z8) {
            this.f32204n = false;
        }
    }
}
