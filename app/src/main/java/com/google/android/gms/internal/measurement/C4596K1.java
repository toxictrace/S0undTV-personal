package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.K1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4596K1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4596K1 zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private InterfaceC4799h5 zzg = AbstractC4745b5.m24393B();

    static {
        C4596K1 c4596k1 = new C4596K1();
        zzh = c4596k1;
        AbstractC4745b5.m24398u(C4596K1.class, c4596k1);
    }

    private C4596K1() {
    }

    /* JADX INFO: renamed from: M */
    public static C4596K1 m23733M() {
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
            return AbstractC4745b5.m24399w(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", C4578I1.f20975a, "zze", "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C4596K1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4569H1(bArr);
        }
        if (i9 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m23735F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m23736G() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final String m23737H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m23738I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m23739J() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: K */
    public final List m23740K() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: L */
    public final int m23741L() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: O */
    public final int m23742O() {
        int iM23697a = AbstractC4587J1.m23697a(this.zzd);
        if (iM23697a == 0) {
            return 1;
        }
        return iM23697a;
    }
}
