package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4922v2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4922v2 zzn;
    private int zzb;
    private long zzg;
    private long zzk;
    private C4925v5 zzl = C4925v5.m25027a();
    private C4925v5 zzm = C4925v5.m25027a();
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        C4922v2 c4922v2 = new C4922v2();
        zzn = c4922v2;
        AbstractC4745b5.m24398u(C4922v2.class, c4922v2);
    }

    private C4922v2() {
    }

    /* JADX INFO: renamed from: f0 */
    public static C4886r2 m24992f0() {
        return (C4886r2) zzn.m24410q();
    }

    /* JADX INFO: renamed from: g0 */
    public static C4922v2 m24993g0() {
        return zzn;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzn, "\u0004\n\u0000\u0001\u0001\n\n\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", AbstractC4895s2.f21564a, "zzm", AbstractC4904t2.f21575a});
        }
        if (i9 == 3) {
            return new C4922v2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4886r2(bArr);
        }
        if (i9 == 5) {
            return zzn;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    final /* synthetic */ void m24994F(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    /* JADX INFO: renamed from: G */
    final /* synthetic */ void m24995G() {
        this.zzb &= -17;
        this.zzh = zzn.zzh;
    }

    /* JADX INFO: renamed from: H */
    final /* synthetic */ void m24996H(String str) {
        this.zzb |= 32;
        this.zzi = str;
    }

    /* JADX INFO: renamed from: I */
    final /* synthetic */ void m24997I() {
        this.zzb &= -33;
        this.zzi = zzn.zzi;
    }

    /* JADX INFO: renamed from: J */
    final /* synthetic */ void m24998J(String str) {
        this.zzb |= 64;
        this.zzj = str;
    }

    /* JADX INFO: renamed from: K */
    final /* synthetic */ void m24999K() {
        this.zzb &= -65;
        this.zzj = zzn.zzj;
    }

    /* JADX INFO: renamed from: L */
    final /* synthetic */ void m25000L(long j8) {
        this.zzb |= 128;
        this.zzk = j8;
    }

    /* JADX INFO: renamed from: M */
    final /* synthetic */ Map m25001M() {
        if (!this.zzl.m25033e()) {
            this.zzl = this.zzl.m25031c();
        }
        return this.zzl;
    }

    /* JADX INFO: renamed from: N */
    final /* synthetic */ Map m25002N() {
        if (!this.zzm.m25033e()) {
            this.zzm = this.zzm.m25031c();
        }
        return this.zzm;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m25003P() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final String m25004Q() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m25005R() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final String m25006S() {
        return this.zze;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m25007T() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final String m25008U() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m25009V() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: W */
    public final long m25010W() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m25011X() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: Y */
    public final String m25012Y() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m25013Z() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: a0 */
    public final String m25014a0() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m25015b0() {
        return (this.zzb & 64) != 0;
    }

    /* JADX INFO: renamed from: c0 */
    public final String m25016c0() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m25017d0() {
        return (this.zzb & 128) != 0;
    }

    /* JADX INFO: renamed from: e0 */
    public final long m25018e0() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: h0 */
    final /* synthetic */ void m25019h0(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: i0 */
    final /* synthetic */ void m25020i0() {
        this.zzb &= -2;
        this.zzd = zzn.zzd;
    }

    /* JADX INFO: renamed from: j0 */
    final /* synthetic */ void m25021j0(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: k0 */
    final /* synthetic */ void m25022k0() {
        this.zzb &= -3;
        this.zze = zzn.zze;
    }

    /* JADX INFO: renamed from: l0 */
    final /* synthetic */ void m25023l0(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: m0 */
    final /* synthetic */ void m25024m0() {
        this.zzb &= -5;
        this.zzf = zzn.zzf;
    }

    /* JADX INFO: renamed from: n0 */
    final /* synthetic */ void m25025n0(long j8) {
        this.zzb |= 8;
        this.zzg = j8;
    }
}
