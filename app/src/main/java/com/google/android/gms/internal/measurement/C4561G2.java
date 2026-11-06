package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4561G2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4561G2 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        C4561G2 c4561g2 = new C4561G2();
        zzf = c4561g2;
        AbstractC4745b5.m24398u(C4561G2.class, c4561g2);
    }

    private C4561G2() {
    }

    /* JADX INFO: renamed from: F */
    public static C4552F2 m23671F() {
        return (C4552F2) zzf.m24410q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", C4534D2.f20927a, "zze", C4570H2.f20967a});
        }
        if (i9 == 3) {
            return new C4561G2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4552F2(bArr);
        }
        if (i9 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: H */
    public final int m23673H() {
        int iM23598a = AbstractC4543E2.m23598a(this.zzd);
        if (iM23598a == 0) {
            return 1;
        }
        return iM23598a;
    }

    /* JADX INFO: renamed from: I */
    public final int m23674I() {
        int iM23688a = AbstractC4579I2.m23688a(this.zze);
        if (iM23688a == 0) {
            return 1;
        }
        return iM23688a;
    }

    /* JADX INFO: renamed from: J */
    final /* synthetic */ void m23675J(int i8) {
        this.zzd = i8 - 1;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: K */
    final /* synthetic */ void m23676K(int i8) {
        this.zze = i8 - 1;
        this.zzb |= 2;
    }
}
