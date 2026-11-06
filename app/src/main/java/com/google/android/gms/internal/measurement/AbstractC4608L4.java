package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4608L4 extends AbstractC4942x4 {

    /* JADX INFO: renamed from: b */
    private static final Logger f21018b = Logger.getLogger(AbstractC4608L4.class.getName());

    /* JADX INFO: renamed from: c */
    private static final boolean f21019c = AbstractC4773e6.m24509f();

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f21020d = 0;

    /* JADX INFO: renamed from: a */
    C4617M4 f21021a;

    /* synthetic */ AbstractC4608L4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: E */
    public static int m23771E(int i8) {
        return (352 - (Integer.numberOfLeadingZeros(i8) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: a */
    public static int m23772a(long j8) {
        return (640 - (Long.numberOfLeadingZeros(j8) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: b */
    public static int m23773b(String str) {
        int length;
        try {
            length = AbstractC4800h6.m24628b(str);
        } catch (C4791g6 unused) {
            length = str.getBytes(AbstractC4808i5.f21380a).length;
        }
        return m23771E(length) + length;
    }

    /* JADX INFO: renamed from: c */
    public static int m23774c(InterfaceC4519B5 interfaceC4519B5) {
        int iMo23559a = interfaceC4519B5.mo23559a();
        return m23771E(iMo23559a) + iMo23559a;
    }

    /* JADX INFO: renamed from: d */
    static int m23775d(InterfaceC4519B5 interfaceC4519B5, InterfaceC4618M5 interfaceC4618M5) {
        int iMo24403f = ((AbstractC4897s4) interfaceC4519B5).mo24403f(interfaceC4618M5);
        return m23771E(iMo24403f) + iMo24403f;
    }

    /* JADX INFO: renamed from: g */
    static int m23776g(int i8, InterfaceC4519B5 interfaceC4519B5, InterfaceC4618M5 interfaceC4618M5) {
        int iM23771E = m23771E(i8 << 3);
        return iM23771E + iM23771E + ((AbstractC4897s4) interfaceC4519B5).mo24403f(interfaceC4618M5);
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo23704A(long j8);

    /* JADX INFO: renamed from: B */
    public abstract void mo23705B(byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: C */
    public abstract void mo23706C(String str);

    /* JADX INFO: renamed from: D */
    public abstract int mo23707D();

    /* JADX INFO: renamed from: e */
    public final void m23778e() {
        if (mo23707D() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: f */
    final void m23779f(String str, C4791g6 c4791g6) throws C4599K4 {
        f21018b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c4791g6);
        byte[] bytes = str.getBytes(AbstractC4808i5.f21380a);
        try {
            int length = bytes.length;
            mo23724x(length);
            mo23705B(bytes, 0, length);
        } catch (IndexOutOfBoundsException e9) {
            throw new C4599K4(e9);
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo23709i(int i8, int i9);

    /* JADX INFO: renamed from: j */
    public abstract void mo23710j(int i8, int i9);

    /* JADX INFO: renamed from: k */
    public abstract void mo23711k(int i8, int i9);

    /* JADX INFO: renamed from: l */
    public abstract void mo23712l(int i8, int i9);

    /* JADX INFO: renamed from: m */
    public abstract void mo23713m(int i8, long j8);

    /* JADX INFO: renamed from: n */
    public abstract void mo23714n(int i8, long j8);

    /* JADX INFO: renamed from: o */
    public abstract void mo23715o(int i8, boolean z8);

    /* JADX INFO: renamed from: p */
    public abstract void mo23716p(int i8, String str);

    /* JADX INFO: renamed from: q */
    public abstract void mo23717q(int i8, AbstractC4563G4 abstractC4563G4);

    /* JADX INFO: renamed from: r */
    public abstract void mo23718r(AbstractC4563G4 abstractC4563G4);

    /* JADX INFO: renamed from: s */
    abstract void mo23719s(byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: t */
    abstract void mo23720t(int i8, InterfaceC4519B5 interfaceC4519B5, InterfaceC4618M5 interfaceC4618M5);

    /* JADX INFO: renamed from: u */
    public abstract void mo23721u(InterfaceC4519B5 interfaceC4519B5);

    /* JADX INFO: renamed from: v */
    public abstract void mo23722v(byte b9);

    /* JADX INFO: renamed from: w */
    public abstract void mo23723w(int i8);

    /* JADX INFO: renamed from: x */
    public abstract void mo23724x(int i8);

    /* JADX INFO: renamed from: y */
    public abstract void mo23725y(int i8);

    /* JADX INFO: renamed from: z */
    public abstract void mo23726z(long j8);
}
