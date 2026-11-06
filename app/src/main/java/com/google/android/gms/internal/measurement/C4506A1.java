package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.A1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4506A1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4506A1 zzh;
    private int zzb;
    private C4596K1 zzd;
    private C4542E1 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        C4506A1 c4506a1 = new C4506A1();
        zzh = c4506a1;
        AbstractC4745b5.m24398u(C4506A1.class, c4506a1);
    }

    private C4506A1() {
    }

    /* JADX INFO: renamed from: N */
    public static C4506A1 m23507N() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C4506A1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4957z1(bArr);
        }
        if (i9 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m23510F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final C4596K1 m23511G() {
        C4596K1 c4596k1 = this.zzd;
        return c4596k1 == null ? C4596K1.m23733M() : c4596k1;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m23512H() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final C4542E1 m23513I() {
        C4542E1 c4542e1 = this.zze;
        return c4542e1 == null ? C4542E1.m23586O() : c4542e1;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m23514J() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m23515K() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m23516L() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final String m23517M() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: O */
    final /* synthetic */ void m23518O(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
