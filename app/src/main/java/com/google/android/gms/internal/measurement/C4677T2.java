package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.T2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4677T2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4677T2 zzg;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private C4940x2 zzf;

    static {
        C4677T2 c4677t2 = new C4677T2();
        zzg = c4677t2;
        AbstractC4745b5.m24398u(C4677T2.class, c4677t2);
    }

    private C4677T2() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i9 == 3) {
            return new C4677T2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4668S2(bArr);
        }
        if (i9 == 5) {
            return zzg;
        }
        throw null;
    }
}
