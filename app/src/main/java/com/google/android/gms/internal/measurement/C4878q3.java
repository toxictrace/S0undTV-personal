package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4878q3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4878q3 zzj;
    private int zzb;
    private long zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private float zzh;
    private double zzi;

    static {
        C4878q3 c4878q3 = new C4878q3();
        zzj = c4878q3;
        AbstractC4745b5.m24398u(C4878q3.class, c4878q3);
    }

    private C4878q3() {
    }

    /* JADX INFO: renamed from: Q */
    public static C4869p3 m24715Q() {
        return (C4869p3) zzj.m24410q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i9 == 3) {
            return new C4878q3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4869p3(bArr);
        }
        if (i9 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m24717F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final long m24718G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final String m24719H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m24720I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final String m24721J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m24722K() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final long m24723L() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m24724M() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final float m24725N() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m24726O() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: P */
    public final double m24727P() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: R */
    final /* synthetic */ void m24728R(long j8) {
        this.zzb |= 1;
        this.zzd = j8;
    }

    /* JADX INFO: renamed from: S */
    final /* synthetic */ void m24729S(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: T */
    final /* synthetic */ void m24730T(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    /* JADX INFO: renamed from: U */
    final /* synthetic */ void m24731U() {
        this.zzb &= -5;
        this.zzf = zzj.zzf;
    }

    /* JADX INFO: renamed from: V */
    final /* synthetic */ void m24732V(long j8) {
        this.zzb |= 8;
        this.zzg = j8;
    }

    /* JADX INFO: renamed from: W */
    final /* synthetic */ void m24733W() {
        this.zzb &= -9;
        this.zzg = 0L;
    }

    /* JADX INFO: renamed from: X */
    final /* synthetic */ void m24734X(double d9) {
        this.zzb |= 32;
        this.zzi = d9;
    }

    /* JADX INFO: renamed from: Y */
    final /* synthetic */ void m24735Y() {
        this.zzb &= -33;
        this.zzi = 0.0d;
    }
}
