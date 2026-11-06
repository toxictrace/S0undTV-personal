package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4778f2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4778f2 zzu;
    private int zzb;
    private long zzd;
    private int zzf;
    private boolean zzk;
    private C4724Z1 zzp;
    private C4814j2 zzq;
    private C4868p2 zzr;
    private C4832l2 zzs;
    private C4796h2 zzt;
    private String zze = "";
    private InterfaceC4799h5 zzg = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zzh = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zzi = AbstractC4745b5.m24393B();
    private String zzj = "";
    private InterfaceC4799h5 zzl = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zzm = AbstractC4745b5.m24393B();
    private String zzn = "";
    private String zzo = "";

    static {
        C4778f2 c4778f2 = new C4778f2();
        zzu = c4778f2;
        AbstractC4745b5.m24398u(C4778f2.class, c4778f2);
    }

    private C4778f2() {
    }

    /* JADX INFO: renamed from: V */
    public static C4769e2 m24563V() {
        return (C4769e2) zzu.m24410q();
    }

    /* JADX INFO: renamed from: W */
    public static C4778f2 m24564W() {
        return zzu;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzu, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C4850n2.class, "zzh", C4760d2.class, "zzi", C4930w1.class, "zzj", "zzk", "zzl", C4941x3.class, "zzm", C4742b2.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i9 == 3) {
            return new C4778f2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4769e2(bArr);
        }
        if (i9 == 5) {
            return zzu;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m24566F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final long m24567G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m24568H() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: I */
    public final String m24569I() {
        return this.zze;
    }

    /* JADX INFO: renamed from: J */
    public final List m24570J() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: K */
    public final int m24571K() {
        return this.zzh.size();
    }

    /* JADX INFO: renamed from: L */
    public final C4760d2 m24572L(int i8) {
        return (C4760d2) this.zzh.get(i8);
    }

    /* JADX INFO: renamed from: M */
    public final List m24573M() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: N */
    public final List m24574N() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: O */
    public final int m24575O() {
        return this.zzl.size();
    }

    /* JADX INFO: renamed from: P */
    public final List m24576P() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: Q */
    public final String m24577Q() {
        return this.zzn;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m24578R() {
        return (this.zzb & 128) != 0;
    }

    /* JADX INFO: renamed from: S */
    public final C4724Z1 m24579S() {
        C4724Z1 c4724z1 = this.zzp;
        return c4724z1 == null ? C4724Z1.m24200L() : c4724z1;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m24580T() {
        return (this.zzb & 512) != 0;
    }

    /* JADX INFO: renamed from: U */
    public final C4868p2 m24581U() {
        C4868p2 c4868p2 = this.zzr;
        return c4868p2 == null ? C4868p2.m24693J() : c4868p2;
    }

    /* JADX INFO: renamed from: X */
    final /* synthetic */ void m24582X(int i8, C4760d2 c4760d2) {
        c4760d2.getClass();
        InterfaceC4799h5 interfaceC4799h5 = this.zzh;
        if (!interfaceC4799h5.mo24625a()) {
            this.zzh = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        this.zzh.set(i8, c4760d2);
    }

    /* JADX INFO: renamed from: Y */
    final /* synthetic */ void m24583Y() {
        this.zzi = AbstractC4745b5.m24393B();
    }

    /* JADX INFO: renamed from: Z */
    final /* synthetic */ void m24584Z() {
        this.zzl = AbstractC4745b5.m24393B();
    }
}
