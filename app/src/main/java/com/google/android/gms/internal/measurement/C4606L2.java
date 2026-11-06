package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4606L2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4606L2 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        C4606L2 c4606l2 = new C4606L2();
        zzf = c4606l2;
        AbstractC4745b5.m24398u(C4606L2.class, c4606l2);
    }

    private C4606L2() {
    }

    /* JADX INFO: renamed from: J */
    public static C4597K2 m23761J() {
        return (C4597K2) zzf.m24410q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i9 == 3) {
            return new C4606L2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4597K2(bArr);
        }
        if (i9 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m23763F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m23764G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m23765H() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final long m23766I() {
        return this.zze;
    }

    /* JADX INFO: renamed from: K */
    final /* synthetic */ void m23767K(int i8) {
        this.zzb |= 1;
        this.zzd = i8;
    }

    /* JADX INFO: renamed from: L */
    final /* synthetic */ void m23768L(long j8) {
        this.zzb |= 2;
        this.zze = j8;
    }
}
