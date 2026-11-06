package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4914u3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4914u3 zzf;
    private int zzb;
    private String zzd = "";
    private InterfaceC4799h5 zze = AbstractC4745b5.m24393B();

    static {
        C4914u3 c4914u3 = new C4914u3();
        zzf = c4914u3;
        AbstractC4745b5.m24398u(C4914u3.class, c4914u3);
    }

    private C4914u3() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", C4517B3.class});
        }
        if (i9 == 3) {
            return new C4914u3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4905t3(bArr);
        }
        if (i9 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final String m24975F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final List m24976G() {
        return this.zze;
    }
}
