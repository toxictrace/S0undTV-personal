package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4958z2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4958z2 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        C4958z2 c4958z2 = new C4958z2();
        zzk = c4958z2;
        AbstractC4745b5.m24398u(C4958z2.class, c4958z2);
    }

    private C4958z2() {
    }

    /* JADX INFO: renamed from: M */
    public static C4949y2 m25110M() {
        return (C4949y2) zzk.m24410q();
    }

    /* JADX INFO: renamed from: N */
    public static C4958z2 m25111N() {
        return zzk;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i9 == 3) {
            return new C4958z2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4949y2(bArr);
        }
        if (i9 == 5) {
            return zzk;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m25113F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m25114G() {
        return this.zze;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m25115H() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m25116I() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m25117J() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m25118K() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m25119L() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: O */
    final /* synthetic */ void m25120O(boolean z8) {
        this.zzb |= 1;
        this.zzd = z8;
    }

    /* JADX INFO: renamed from: P */
    final /* synthetic */ void m25121P(boolean z8) {
        this.zzb |= 2;
        this.zze = z8;
    }

    /* JADX INFO: renamed from: Q */
    final /* synthetic */ void m25122Q(boolean z8) {
        this.zzb |= 4;
        this.zzf = z8;
    }

    /* JADX INFO: renamed from: R */
    final /* synthetic */ void m25123R(boolean z8) {
        this.zzb |= 8;
        this.zzg = z8;
    }

    /* JADX INFO: renamed from: S */
    final /* synthetic */ void m25124S(boolean z8) {
        this.zzb |= 16;
        this.zzh = z8;
    }

    /* JADX INFO: renamed from: T */
    final /* synthetic */ void m25125T(boolean z8) {
        this.zzb |= 32;
        this.zzi = z8;
    }

    /* JADX INFO: renamed from: U */
    final /* synthetic */ void m25126U(boolean z8) {
        this.zzb |= 64;
        this.zzj = z8;
    }
}
