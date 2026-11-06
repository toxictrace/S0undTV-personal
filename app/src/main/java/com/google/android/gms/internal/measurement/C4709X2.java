package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.X2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4709X2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4709X2 zzh;
    private int zzb;
    private InterfaceC4799h5 zzd = AbstractC4745b5.m24393B();
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        C4709X2 c4709x2 = new C4709X2();
        zzh = c4709x2;
        AbstractC4745b5.m24398u(C4709X2.class, c4709x2);
    }

    private C4709X2() {
    }

    /* JADX INFO: renamed from: M */
    public static C4685U2 m24051M() {
        return (C4685U2) zzh.m24410q();
    }

    /* JADX INFO: renamed from: N */
    public static C4685U2 m24052N(C4709X2 c4709x2) {
        AbstractC4727Z4 abstractC4727Z4M24410q = zzh.m24410q();
        abstractC4727Z4M24410q.m24374t(c4709x2);
        return (C4685U2) abstractC4727Z4M24410q;
    }

    /* JADX INFO: renamed from: V */
    private final void m24054V() {
        InterfaceC4799h5 interfaceC4799h5 = this.zzd;
        if (interfaceC4799h5.mo24625a()) {
            return;
        }
        this.zzd = AbstractC4745b5.m24394C(interfaceC4799h5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", C4725Z2.class, "zze", "zzf", "zzg", C4701W2.f21249a});
        }
        if (i9 == 3) {
            return new C4709X2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4685U2(bArr);
        }
        if (i9 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m24055F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final int m24056G() {
        return this.zzd.size();
    }

    /* JADX INFO: renamed from: H */
    public final C4725Z2 m24057H(int i8) {
        return (C4725Z2) this.zzd.get(i8);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m24058I() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final String m24059J() {
        return this.zze;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m24060K() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final String m24061L() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: O */
    final /* synthetic */ void m24062O(int i8, C4725Z2 c4725z2) {
        c4725z2.getClass();
        m24054V();
        this.zzd.set(i8, c4725z2);
    }

    /* JADX INFO: renamed from: P */
    final /* synthetic */ void m24063P(C4725Z2 c4725z2) {
        c4725z2.getClass();
        m24054V();
        this.zzd.add(c4725z2);
    }

    /* JADX INFO: renamed from: Q */
    final /* synthetic */ void m24064Q(Iterable iterable) {
        m24054V();
        AbstractC4897s4.m24769g(iterable, this.zzd);
    }

    /* JADX INFO: renamed from: R */
    final /* synthetic */ void m24065R() {
        this.zzd = AbstractC4745b5.m24393B();
    }

    /* JADX INFO: renamed from: S */
    final /* synthetic */ void m24066S(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: T */
    final /* synthetic */ void m24067T(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }
}
