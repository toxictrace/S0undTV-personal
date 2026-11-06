package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.W1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4700W1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4700W1 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        C4700W1 c4700w1 = new C4700W1();
        zzf = c4700w1;
        AbstractC4745b5.m24398u(C4700W1.class, c4700w1);
    }

    private C4700W1() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i9 == 3) {
            return new C4700W1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4692V1(bArr);
        }
        if (i9 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m24049F() {
        return this.zzd;
    }
}
