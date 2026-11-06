package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4542E1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4542E1 zzi;
    private int zzb;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        C4542E1 c4542e1 = new C4542E1();
        zzi = c4542e1;
        AbstractC4745b5.m24398u(C4542E1.class, c4542e1);
    }

    private C4542E1() {
    }

    /* JADX INFO: renamed from: O */
    public static C4542E1 m23586O() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", C4524C1.f20922a, "zze", "zzf", "zzg", "zzh"});
        }
        if (i9 == 3) {
            return new C4542E1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4515B1(bArr);
        }
        if (i9 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m23588F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m23589G() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m23590H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m23591I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final String m23592J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m23593K() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final String m23594L() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m23595M() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final String m23596N() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: Q */
    public final int m23597Q() {
        int iM23576a = AbstractC4533D1.m23576a(this.zzd);
        if (iM23576a == 0) {
            return 1;
        }
        return iM23576a;
    }
}
