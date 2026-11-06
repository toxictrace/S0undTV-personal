package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4623N1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4623N1 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C4623N1 c4623n1 = new C4623N1();
        zzg = c4623n1;
        AbstractC4745b5.m24398u(C4623N1.class, c4623n1);
    }

    private C4623N1() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C4667S1.f21162a, "zze", C4650Q1.f21136a, "zzf", C4708X1.f21255a});
        }
        if (i9 == 3) {
            return new C4623N1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4614M1(bArr);
        }
        if (i9 == 5) {
            return zzg;
        }
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public final int m23849G() {
        int iM24010a = AbstractC4684U1.m24010a(this.zzd);
        if (iM24010a == 0) {
            return 1;
        }
        return iM24010a;
    }

    /* JADX INFO: renamed from: H */
    public final int m23850H() {
        int iM23952a = AbstractC4658R1.m23952a(this.zze);
        if (iM23952a == 0) {
            return 1;
        }
        return iM23952a;
    }

    /* JADX INFO: renamed from: I */
    public final int m23851I() {
        int iM24081a = AbstractC4716Y1.m24081a(this.zzf);
        if (iM24081a == 0) {
            return 1;
        }
        return iM24081a;
    }
}
