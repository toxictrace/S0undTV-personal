package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4760d2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4760d2 zzh;
    private int zzb;
    private String zzd = "";
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        C4760d2 c4760d2 = new C4760d2();
        zzh = c4760d2;
        AbstractC4745b5.m24398u(C4760d2.class, c4760d2);
    }

    private C4760d2() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C4760d2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4751c2(bArr);
        }
        if (i9 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m24448F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m24449G() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m24450H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m24451I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m24452J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m24453K() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final int m24454L() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: M */
    final /* synthetic */ void m24455M(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }
}
