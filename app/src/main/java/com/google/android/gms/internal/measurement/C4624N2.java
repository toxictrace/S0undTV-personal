package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4624N2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4624N2 zzj;
    private int zzb;
    private InterfaceC4799h5 zzd = AbstractC4745b5.m24393B();
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;

    static {
        C4624N2 c4624n2 = new C4624N2();
        zzj = c4624n2;
        AbstractC4745b5.m24398u(C4624N2.class, c4624n2);
    }

    private C4624N2() {
    }

    /* JADX INFO: renamed from: P */
    public static C4615M2 m23852P() {
        return (C4615M2) zzj.m24410q();
    }

    /* JADX INFO: renamed from: a0 */
    private final void m23854a0() {
        InterfaceC4799h5 interfaceC4799h5 = this.zzd;
        if (interfaceC4799h5.mo24625a()) {
            return;
        }
        this.zzd = AbstractC4745b5.m24394C(interfaceC4799h5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004", new Object[]{"zzb", "zzd", C4659R2.class, "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i9 == 3) {
            return new C4624N2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4615M2(bArr);
        }
        if (i9 == 5) {
            return zzj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m23855F() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: G */
    public final int m23856G() {
        return this.zzd.size();
    }

    /* JADX INFO: renamed from: H */
    public final C4659R2 m23857H(int i8) {
        return (C4659R2) this.zzd.get(i8);
    }

    /* JADX INFO: renamed from: I */
    public final String m23858I() {
        return this.zze;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m23859J() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final long m23860K() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m23861L() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: M */
    public final long m23862M() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m23863N() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: O */
    public final int m23864O() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: Q */
    final /* synthetic */ void m23865Q(int i8, C4659R2 c4659r2) {
        c4659r2.getClass();
        m23854a0();
        this.zzd.set(i8, c4659r2);
    }

    /* JADX INFO: renamed from: R */
    final /* synthetic */ void m23866R(C4659R2 c4659r2) {
        c4659r2.getClass();
        m23854a0();
        this.zzd.add(c4659r2);
    }

    /* JADX INFO: renamed from: S */
    final /* synthetic */ void m23867S(Iterable iterable) {
        m23854a0();
        AbstractC4897s4.m24769g(iterable, this.zzd);
    }

    /* JADX INFO: renamed from: T */
    final /* synthetic */ void m23868T() {
        this.zzd = AbstractC4745b5.m24393B();
    }

    /* JADX INFO: renamed from: U */
    final /* synthetic */ void m23869U(int i8) {
        m23854a0();
        this.zzd.remove(i8);
    }

    /* JADX INFO: renamed from: V */
    final /* synthetic */ void m23870V(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* JADX INFO: renamed from: W */
    final /* synthetic */ void m23871W(long j8) {
        this.zzb |= 2;
        this.zzf = j8;
    }

    /* JADX INFO: renamed from: X */
    final /* synthetic */ void m23872X(long j8) {
        this.zzb |= 4;
        this.zzg = j8;
    }

    /* JADX INFO: renamed from: Y */
    final /* synthetic */ void m23873Y(long j8) {
        this.zzb |= 16;
        this.zzi = j8;
    }
}
