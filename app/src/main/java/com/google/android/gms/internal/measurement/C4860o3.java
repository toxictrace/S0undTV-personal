package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4860o3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4860o3 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C4860o3 c4860o3 = new C4860o3();
        zzg = c4860o3;
        AbstractC4745b5.m24398u(C4860o3.class, c4860o3);
    }

    private C4860o3() {
    }

    /* JADX INFO: renamed from: G */
    public static C4797h3 m24679G() {
        return (C4797h3) zzg.m24410q();
    }

    /* JADX INFO: renamed from: H */
    public static C4860o3 m24680H() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C4842m3.f21474a, "zze", C4806i3.f21378a, "zzf", C4824k3.f21448a});
        }
        if (i9 == 3) {
            return new C4860o3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4797h3(bArr);
        }
        if (i9 == 5) {
            return zzg;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final EnumC4815j3 m24682F() {
        EnumC4815j3 enumC4815j3M24652b = EnumC4815j3.m24652b(this.zze);
        return enumC4815j3M24652b == null ? EnumC4815j3.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : enumC4815j3M24652b;
    }

    /* JADX INFO: renamed from: I */
    final /* synthetic */ void m24683I(EnumC4815j3 enumC4815j3) {
        this.zze = enumC4815j3.mo24464a();
        this.zzb |= 2;
    }

    /* JADX INFO: renamed from: K */
    public final int m24684K() {
        int iM24675a = AbstractC4851n3.m24675a(this.zzd);
        if (iM24675a == 0) {
            return 1;
        }
        return iM24675a;
    }

    /* JADX INFO: renamed from: L */
    public final int m24685L() {
        int iM24659a = AbstractC4833l3.m24659a(this.zzf);
        if (iM24659a == 0) {
            return 1;
        }
        return iM24659a;
    }

    /* JADX INFO: renamed from: M */
    final /* synthetic */ void m24686M(int i8) {
        this.zzd = i8 - 1;
        this.zzb |= 1;
    }

    /* JADX INFO: renamed from: N */
    final /* synthetic */ void m24687N(int i8) {
        this.zzf = i8 - 1;
        this.zzb |= 4;
    }
}
