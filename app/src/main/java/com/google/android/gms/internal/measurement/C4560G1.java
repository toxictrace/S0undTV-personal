package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4560G1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4560G1 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private C4506A1 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        C4560G1 c4560g1 = new C4560G1();
        zzj = c4560g1;
        AbstractC4745b5.m24398u(C4560G1.class, c4560g1);
    }

    private C4560G1() {
    }

    /* JADX INFO: renamed from: N */
    public static C4551F1 m23660N() {
        return (C4551F1) zzj.m24410q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i9 == 3) {
            return new C4560G1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4551F1(bArr);
        }
        if (i9 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m23662F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m23663G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final String m23664H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final C4506A1 m23665I() {
        C4506A1 c4506a1 = this.zzf;
        return c4506a1 == null ? C4506A1.m23507N() : c4506a1;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m23666J() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m23667K() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m23668L() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m23669M() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: O */
    final /* synthetic */ void m23670O(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
