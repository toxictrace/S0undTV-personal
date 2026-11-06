package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4724Z1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4724Z1 zzi;
    private int zzb;
    private boolean zzg;
    private InterfaceC4799h5 zzd = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zze = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zzf = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zzh = AbstractC4745b5.m24393B();

    static {
        C4724Z1 c4724z1 = new C4724Z1();
        zzi = c4724z1;
        AbstractC4745b5.m24398u(C4724Z1.class, c4724z1);
    }

    private C4724Z1() {
    }

    /* JADX INFO: renamed from: L */
    public static C4724Z1 m24200L() {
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
            return AbstractC4745b5.m24399w(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", C4623N1.class, "zze", C4641P1.class, "zzf", C4700W1.class, "zzg", "zzh", C4623N1.class});
        }
        if (i9 == 3) {
            return new C4724Z1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4605L1(bArr);
        }
        if (i9 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m24202F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final List m24203G() {
        return this.zze;
    }

    /* JADX INFO: renamed from: H */
    public final List m24204H() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m24205I() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m24206J() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: K */
    public final List m24207K() {
        return this.zzh;
    }
}
