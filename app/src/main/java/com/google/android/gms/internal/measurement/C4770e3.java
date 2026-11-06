package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4770e3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4770e3 zzg;
    private InterfaceC4790g5 zzb = AbstractC4745b5.m24402z();
    private InterfaceC4790g5 zzd = AbstractC4745b5.m24402z();
    private InterfaceC4799h5 zze = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zzf = AbstractC4745b5.m24393B();

    static {
        C4770e3 c4770e3 = new C4770e3();
        zzg = c4770e3;
        AbstractC4745b5.m24398u(C4770e3.class, c4770e3);
    }

    private C4770e3() {
    }

    /* JADX INFO: renamed from: N */
    public static C4761d3 m24480N() {
        return (C4761d3) zzg.m24410q();
    }

    /* JADX INFO: renamed from: O */
    public static C4770e3 m24481O() {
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
            return AbstractC4745b5.m24399w(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", C4606L2.class, "zzf", C4788g3.class});
        }
        if (i9 == 3) {
            return new C4770e3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4761d3(bArr);
        }
        if (i9 == 5) {
            return zzg;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m24483F() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: G */
    public final int m24484G() {
        return this.zzb.size();
    }

    /* JADX INFO: renamed from: H */
    public final List m24485H() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: I */
    public final int m24486I() {
        return this.zzd.size();
    }

    /* JADX INFO: renamed from: J */
    public final List m24487J() {
        return this.zze;
    }

    /* JADX INFO: renamed from: K */
    public final int m24488K() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: L */
    public final List m24489L() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: M */
    public final int m24490M() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: P */
    final /* synthetic */ void m24491P(Iterable iterable) {
        InterfaceC4790g5 interfaceC4790g5 = this.zzb;
        if (!interfaceC4790g5.mo24625a()) {
            this.zzb = AbstractC4745b5.m24392A(interfaceC4790g5);
        }
        AbstractC4897s4.m24769g(iterable, this.zzb);
    }

    /* JADX INFO: renamed from: Q */
    final /* synthetic */ void m24492Q() {
        this.zzb = AbstractC4745b5.m24402z();
    }

    /* JADX INFO: renamed from: R */
    final /* synthetic */ void m24493R(Iterable iterable) {
        InterfaceC4790g5 interfaceC4790g5 = this.zzd;
        if (!interfaceC4790g5.mo24625a()) {
            this.zzd = AbstractC4745b5.m24392A(interfaceC4790g5);
        }
        AbstractC4897s4.m24769g(iterable, this.zzd);
    }

    /* JADX INFO: renamed from: S */
    final /* synthetic */ void m24494S() {
        this.zzd = AbstractC4745b5.m24402z();
    }

    /* JADX INFO: renamed from: T */
    final /* synthetic */ void m24495T(Iterable iterable) {
        InterfaceC4799h5 interfaceC4799h5 = this.zze;
        if (!interfaceC4799h5.mo24625a()) {
            this.zze = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        AbstractC4897s4.m24769g(iterable, this.zze);
    }

    /* JADX INFO: renamed from: U */
    final /* synthetic */ void m24496U() {
        this.zze = AbstractC4745b5.m24393B();
    }

    /* JADX INFO: renamed from: V */
    final /* synthetic */ void m24497V(Iterable iterable) {
        InterfaceC4799h5 interfaceC4799h5 = this.zzf;
        if (!interfaceC4799h5.mo24625a()) {
            this.zzf = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        AbstractC4897s4.m24769g(iterable, this.zzf);
    }

    /* JADX INFO: renamed from: W */
    final /* synthetic */ void m24498W() {
        this.zzf = AbstractC4745b5.m24393B();
    }
}
