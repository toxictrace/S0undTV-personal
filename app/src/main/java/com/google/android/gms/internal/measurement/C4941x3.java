package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4941x3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4941x3 zzf;
    private int zzb;
    private InterfaceC4799h5 zzd = AbstractC4745b5.m24393B();
    private C4896s3 zze;

    static {
        C4941x3 c4941x3 = new C4941x3();
        zzf = c4941x3;
        AbstractC4745b5.m24398u(C4941x3.class, c4941x3);
    }

    private C4941x3() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", C4517B3.class, "zze"});
        }
        if (i9 == 3) {
            return new C4941x3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4923v3(bArr);
        }
        if (i9 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m25076F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final C4896s3 m25077G() {
        C4896s3 c4896s3 = this.zze;
        return c4896s3 == null ? C4896s3.m24765H() : c4896s3;
    }
}
