package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4517B3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4517B3 zzj;
    private int zzb;
    private int zzd;
    private InterfaceC4799h5 zze = AbstractC4745b5.m24393B();
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;
    private double zzi;

    static {
        C4517B3 c4517b3 = new C4517B3();
        zzj = c4517b3;
        AbstractC4745b5.m24398u(C4517B3.class, c4517b3);
    }

    private C4517B3() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", C4959z3.f21697a, "zze", C4517B3.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i9 == 3) {
            return new C4517B3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4950y3(bArr);
        }
        if (i9 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m23546F() {
        return this.zze;
    }

    /* JADX INFO: renamed from: G */
    public final String m23547G() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m23548H() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final String m23549I() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m23550J() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m23551K() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m23552L() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final double m23553M() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: O */
    public final int m23554O() {
        int iM23523a = AbstractC4508A3.m23523a(this.zzd);
        if (iM23523a == 0) {
            return 1;
        }
        return iM23523a;
    }
}
