package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4516B2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4516B2 zzh;
    private int zzb;
    private int zzd;
    private C4770e3 zze;
    private C4770e3 zzf;
    private boolean zzg;

    static {
        C4516B2 c4516b2 = new C4516B2();
        zzh = c4516b2;
        AbstractC4745b5.m24398u(C4516B2.class, c4516b2);
    }

    private C4516B2() {
    }

    /* JADX INFO: renamed from: M */
    public static C4507A2 m23532M() {
        return (C4507A2) zzh.m24410q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i9 == 3) {
            return new C4516B2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4507A2(bArr);
        }
        if (i9 == 5) {
            return zzh;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m23534F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m23535G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final C4770e3 m23536H() {
        C4770e3 c4770e3 = this.zze;
        return c4770e3 == null ? C4770e3.m24481O() : c4770e3;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m23537I() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final C4770e3 m23538J() {
        C4770e3 c4770e3 = this.zzf;
        return c4770e3 == null ? C4770e3.m24481O() : c4770e3;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m23539K() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m23540L() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: N */
    final /* synthetic */ void m23541N(int i8) {
        this.zzb |= 1;
        this.zzd = i8;
    }

    /* JADX INFO: renamed from: O */
    final /* synthetic */ void m23542O(C4770e3 c4770e3) {
        c4770e3.getClass();
        this.zze = c4770e3;
        this.zzb |= 2;
    }

    /* JADX INFO: renamed from: P */
    final /* synthetic */ void m23543P(C4770e3 c4770e3) {
        this.zzf = c4770e3;
        this.zzb |= 4;
    }

    /* JADX INFO: renamed from: Q */
    final /* synthetic */ void m23544Q(boolean z8) {
        this.zzb |= 8;
        this.zzg = z8;
    }
}
