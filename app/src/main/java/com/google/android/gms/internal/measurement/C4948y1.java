package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4948y1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4948y1 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private InterfaceC4799h5 zzf = AbstractC4745b5.m24393B();
    private boolean zzg;
    private C4542E1 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C4948y1 c4948y1 = new C4948y1();
        zzl = c4948y1;
        AbstractC4745b5.m24398u(C4948y1.class, c4948y1);
    }

    private C4948y1() {
    }

    /* JADX INFO: renamed from: R */
    public static C4939x1 m25081R() {
        return (C4939x1) zzl.m24410q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", C4506A1.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i9 == 3) {
            return new C4948y1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4939x1(bArr);
        }
        if (i9 == 5) {
            return zzl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m25083F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m25084G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final String m25085H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final List m25086I() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: J */
    public final int m25087J() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: K */
    public final C4506A1 m25088K(int i8) {
        return (C4506A1) this.zzf.get(i8);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m25089L() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final C4542E1 m25090M() {
        C4542E1 c4542e1 = this.zzh;
        return c4542e1 == null ? C4542E1.m23586O() : c4542e1;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m25091N() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m25092O() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m25093P() {
        return (this.zzb & 64) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m25094Q() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: S */
    final /* synthetic */ void m25095S(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: T */
    final /* synthetic */ void m25096T(int i8, C4506A1 c4506a1) {
        c4506a1.getClass();
        InterfaceC4799h5 interfaceC4799h5 = this.zzf;
        if (!interfaceC4799h5.mo24625a()) {
            this.zzf = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        this.zzf.set(i8, c4506a1);
    }
}
