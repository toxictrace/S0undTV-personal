package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4742b2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4742b2 zzg;
    private int zzb;
    private String zzd = "";
    private InterfaceC4799h5 zze = AbstractC4745b5.m24393B();
    private boolean zzf;

    static {
        C4742b2 c4742b2 = new C4742b2();
        zzg = c4742b2;
        AbstractC4745b5.m24398u(C4742b2.class, c4742b2);
    }

    private C4742b2() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", C4832l2.class, "zzf"});
        }
        if (i9 == 3) {
            return new C4742b2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4733a2(bArr);
        }
        if (i9 == 5) {
            return zzg;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m24390F() {
        return this.zzd;
    }
}
