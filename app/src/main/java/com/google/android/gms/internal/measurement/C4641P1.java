package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.P1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4641P1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4641P1 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        C4641P1 c4641p1 = new C4641P1();
        zzf = c4641p1;
        AbstractC4745b5.m24398u(C4641P1.class, c4641p1);
    }

    private C4641P1() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            InterfaceC4772e5 interfaceC4772e5 = C4667S1.f21162a;
            return AbstractC4745b5.m24399w(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", interfaceC4772e5, "zze", interfaceC4772e5});
        }
        if (i9 == 3) {
            return new C4641P1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4632O1(bArr);
        }
        if (i9 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public final int m23920G() {
        int iM24010a = AbstractC4684U1.m24010a(this.zzd);
        if (iM24010a == 0) {
            return 1;
        }
        return iM24010a;
    }

    /* JADX INFO: renamed from: H */
    public final int m23921H() {
        int iM24010a = AbstractC4684U1.m24010a(this.zze);
        if (iM24010a == 0) {
            return 1;
        }
        return iM24010a;
    }
}
