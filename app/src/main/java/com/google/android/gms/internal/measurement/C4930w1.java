package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4930w1 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4930w1 zzi;
    private int zzb;
    private int zzd;
    private InterfaceC4799h5 zze = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zzf = AbstractC4745b5.m24393B();
    private boolean zzg;
    private boolean zzh;

    static {
        C4930w1 c4930w1 = new C4930w1();
        zzi = c4930w1;
        AbstractC4745b5.m24398u(C4930w1.class, c4930w1);
    }

    private C4930w1() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", C4560G1.class, "zzf", C4948y1.class, "zzg", "zzh"});
        }
        if (i9 == 3) {
            return new C4930w1();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4921v1(bArr);
        }
        if (i9 == 5) {
            return zzi;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m25037F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m25038G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final List m25039H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final int m25040I() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: J */
    public final C4560G1 m25041J(int i8) {
        return (C4560G1) this.zze.get(i8);
    }

    /* JADX INFO: renamed from: K */
    public final List m25042K() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: L */
    public final int m25043L() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: M */
    public final C4948y1 m25044M(int i8) {
        return (C4948y1) this.zzf.get(i8);
    }

    /* JADX INFO: renamed from: N */
    final /* synthetic */ void m25045N(int i8, C4560G1 c4560g1) {
        c4560g1.getClass();
        InterfaceC4799h5 interfaceC4799h5 = this.zze;
        if (!interfaceC4799h5.mo24625a()) {
            this.zze = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        this.zze.set(i8, c4560g1);
    }

    /* JADX INFO: renamed from: O */
    final /* synthetic */ void m25046O(int i8, C4948y1 c4948y1) {
        c4948y1.getClass();
        InterfaceC4799h5 interfaceC4799h5 = this.zzf;
        if (!interfaceC4799h5.mo24625a()) {
            this.zzf = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        this.zzf.set(i8, c4948y1);
    }
}
