package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4896s3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4896s3 zzd;
    private InterfaceC4799h5 zzb = AbstractC4745b5.m24393B();

    static {
        C4896s3 c4896s3 = new C4896s3();
        zzd = c4896s3;
        AbstractC4745b5.m24398u(C4896s3.class, c4896s3);
    }

    private C4896s3() {
    }

    /* JADX INFO: renamed from: H */
    public static C4896s3 m24765H() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C4914u3.class});
        }
        if (i9 == 3) {
            return new C4896s3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4887r3(bArr);
        }
        if (i9 == 5) {
            return zzd;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m24767F() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: G */
    public final int m24768G() {
        return this.zzb.size();
    }
}
