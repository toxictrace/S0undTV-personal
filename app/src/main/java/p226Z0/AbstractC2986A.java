package p226Z0;

import java.util.Arrays;
import java.util.List;
import p010B0.C0115F;
import p010B0.C0118I;
import p019C0.AbstractC0241n;
import p095K4.AbstractC1451w;
import p346l1.C6568a;
import p364n1.C6696i;
import p463y0.C7847E;
import p463y0.C7849G;

/* JADX INFO: renamed from: Z0.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2986A {

    /* JADX INFO: renamed from: Z0.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C2988C f12471a;

        public a(C2988C c2988c) {
            this.f12471a = c2988c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13804a(InterfaceC3033t interfaceC3033t) {
        C0118I c0118i = new C0118I(4);
        interfaceC3033t.mo13836p(c0118i.m175g(), 0, 4);
        return c0118i.m161V() == 1716281667;
    }

    /* JADX INFO: renamed from: b */
    public static int m13805b(InterfaceC3033t interfaceC3033t) throws C7849G {
        interfaceC3033t.mo13833j();
        C0118I c0118i = new C0118I(2);
        interfaceC3033t.mo13836p(c0118i.m175g(), 0, 2);
        int iM168b0 = c0118i.m168b0();
        if ((iM168b0 >> 2) == 16382) {
            interfaceC3033t.mo13833j();
            return iM168b0;
        }
        interfaceC3033t.mo13833j();
        throw C7849G.m36770a("First frame does not start with sync code.", null);
    }

    /* JADX INFO: renamed from: c */
    public static C7847E m13806c(InterfaceC3033t interfaceC3033t, boolean z8, boolean z9) throws Throwable {
        C6696i.a aVar;
        if (z8) {
            aVar = z9 ? C6696i.f29410c : null;
        } else {
            aVar = C6696i.f29409b;
        }
        C7847E c7847eM13846a = new C2996K().m13846a(interfaceC3033t, aVar, 0);
        if (c7847eM13846a == null || c7847eM13846a.m36748j() == 0) {
            return null;
        }
        return c7847eM13846a;
    }

    /* JADX INFO: renamed from: d */
    public static C7847E m13807d(InterfaceC3033t interfaceC3033t, boolean z8, boolean z9) throws Throwable {
        interfaceC3033t.mo13833j();
        long jMo13830f = interfaceC3033t.mo13830f();
        C7847E c7847eM13806c = m13806c(interfaceC3033t, z8, z9);
        interfaceC3033t.mo13834k((int) (interfaceC3033t.mo13830f() - jMo13830f));
        return c7847eM13806c;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m13808e(InterfaceC3033t interfaceC3033t, a aVar, boolean z8) {
        interfaceC3033t.mo13833j();
        C0115F c0115f = new C0115F(new byte[4]);
        interfaceC3033t.mo13836p(c0115f.f381a, 0, 4);
        boolean zM114g = c0115f.m114g();
        int iM115h = c0115f.m115h(7);
        int iM115h2 = c0115f.m115h(24) + 4;
        if (iM115h == 0) {
            aVar.f12471a = m13811h(interfaceC3033t);
            return zM114g;
        }
        C2988C c2988c = aVar.f12471a;
        if (c2988c == null) {
            throw new IllegalArgumentException();
        }
        if (iM115h == 3) {
            aVar.f12471a = c2988c.m13818b(m13810g(interfaceC3033t, iM115h2));
            return zM114g;
        }
        if (iM115h == 4) {
            aVar.f12471a = c2988c.m13819c(m13813j(interfaceC3033t, iM115h2));
            return zM114g;
        }
        if (iM115h != 6) {
            interfaceC3033t.mo13834k(iM115h2);
            return zM114g;
        }
        if (z8) {
            interfaceC3033t.mo13834k(iM115h2);
            return zM114g;
        }
        C0118I c0118i = new C0118I(iM115h2);
        interfaceC3033t.readFully(c0118i.m175g(), 0, iM115h2);
        c0118i.m180j0(4);
        aVar.f12471a = c2988c.m13817a(AbstractC1451w.m6716C(C6568a.m32034d(c0118i)));
        return zM114g;
    }

    /* JADX INFO: renamed from: f */
    public static C2988C.a m13809f(C0118I c0118i) {
        c0118i.m180j0(1);
        int iM162W = c0118i.m162W();
        long jM177h = ((long) c0118i.m177h()) + ((long) iM162W);
        int i8 = iM162W / 18;
        long[] jArrCopyOf = new long[i8];
        long[] jArrCopyOf2 = new long[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            long jM152M = c0118i.m152M();
            if (jM152M == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i9);
                break;
            }
            jArrCopyOf[i9] = jM152M;
            jArrCopyOf2[i9] = c0118i.m152M();
            c0118i.m180j0(2);
        }
        c0118i.m180j0((int) (jM177h - ((long) c0118i.m177h())));
        return new C2988C.a(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: renamed from: g */
    private static C2988C.a m13810g(InterfaceC3033t interfaceC3033t, int i8) {
        C0118I c0118i = new C0118I(i8);
        interfaceC3033t.readFully(c0118i.m175g(), 0, i8);
        return m13809f(c0118i);
    }

    /* JADX INFO: renamed from: h */
    private static C2988C m13811h(InterfaceC3033t interfaceC3033t) {
        byte[] bArr = new byte[38];
        interfaceC3033t.readFully(bArr, 0, 38);
        return new C2988C(bArr, 4);
    }

    /* JADX INFO: renamed from: i */
    public static void m13812i(InterfaceC3033t interfaceC3033t) throws C7849G {
        C0118I c0118i = new C0118I(4);
        interfaceC3033t.readFully(c0118i.m175g(), 0, 4);
        if (c0118i.m161V() != 1716281667) {
            throw C7849G.m36770a("Failed to read FLAC stream marker.", null);
        }
    }

    /* JADX INFO: renamed from: j */
    private static List m13813j(InterfaceC3033t interfaceC3033t, int i8) {
        C0118I c0118i = new C0118I(i8);
        interfaceC3033t.readFully(c0118i.m175g(), 0, i8);
        c0118i.m180j0(4);
        return Arrays.asList(AbstractC0241n.m972k(c0118i, false, false).f886b);
    }
}
