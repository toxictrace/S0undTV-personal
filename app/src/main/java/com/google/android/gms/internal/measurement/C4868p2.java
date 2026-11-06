package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4868p2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4868p2 zzi;
    private int zzb;
    private int zzg;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        C4868p2 c4868p2 = new C4868p2();
        zzi = c4868p2;
        AbstractC4745b5.m24398u(C4868p2.class, c4868p2);
    }

    private C4868p2() {
    }

    /* JADX INFO: renamed from: J */
    public static C4868p2 m24693J() {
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
            return AbstractC4745b5.m24399w(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i9 == 3) {
            return new C4868p2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4859o2(bArr);
        }
        if (i9 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m24695F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final String m24696G() {
        return this.zze;
    }

    /* JADX INFO: renamed from: H */
    public final int m24697H() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: I */
    public final String m24698I() {
        return this.zzh;
    }
}
