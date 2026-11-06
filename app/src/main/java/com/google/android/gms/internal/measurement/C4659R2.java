package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.R2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4659R2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4659R2 zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private InterfaceC4799h5 zzi = AbstractC4745b5.m24393B();

    static {
        C4659R2 c4659r2 = new C4659R2();
        zzj = c4659r2;
        AbstractC4745b5.m24398u(C4659R2.class, c4659r2);
    }

    private C4659R2() {
    }

    /* JADX INFO: renamed from: R */
    public static C4651Q2 m23953R() {
        return (C4651Q2) zzj.m24410q();
    }

    /* JADX INFO: renamed from: d0 */
    private final void m23955d0() {
        InterfaceC4799h5 interfaceC4799h5 = this.zzi;
        if (interfaceC4799h5.mo24625a()) {
            return;
        }
        this.zzi = AbstractC4745b5.m24394C(interfaceC4799h5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", C4659R2.class});
        }
        if (i9 == 3) {
            return new C4659R2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4651Q2(bArr);
        }
        if (i9 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m23956F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final String m23957G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m23958H() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final String m23959I() {
        return this.zze;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m23960J() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final long m23961K() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m23962L() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final float m23963M() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m23964N() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: O */
    public final double m23965O() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: P */
    public final List m23966P() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: Q */
    public final int m23967Q() {
        return this.zzi.size();
    }

    /* JADX INFO: renamed from: S */
    final /* synthetic */ void m23968S(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    /* JADX INFO: renamed from: T */
    final /* synthetic */ void m23969T(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    /* JADX INFO: renamed from: U */
    final /* synthetic */ void m23970U() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    /* JADX INFO: renamed from: V */
    final /* synthetic */ void m23971V(long j8) {
        this.zzb |= 4;
        this.zzf = j8;
    }

    /* JADX INFO: renamed from: W */
    final /* synthetic */ void m23972W() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    /* JADX INFO: renamed from: X */
    final /* synthetic */ void m23973X(double d9) {
        this.zzb |= 16;
        this.zzh = d9;
    }

    /* JADX INFO: renamed from: Y */
    final /* synthetic */ void m23974Y() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    /* JADX INFO: renamed from: Z */
    final /* synthetic */ void m23975Z(C4659R2 c4659r2) {
        c4659r2.getClass();
        m23955d0();
        this.zzi.add(c4659r2);
    }

    /* JADX INFO: renamed from: a0 */
    final /* synthetic */ void m23976a0(Iterable iterable) {
        m23955d0();
        AbstractC4897s4.m24769g(iterable, this.zzi);
    }

    /* JADX INFO: renamed from: b0 */
    final /* synthetic */ void m23977b0() {
        this.zzi = AbstractC4745b5.m24393B();
    }
}
