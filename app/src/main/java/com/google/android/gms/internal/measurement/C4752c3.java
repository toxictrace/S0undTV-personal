package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4752c3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4752c3 zzf;
    private int zzb;
    private int zzd = 1;
    private InterfaceC4799h5 zze = AbstractC4745b5.m24393B();

    static {
        C4752c3 c4752c3 = new C4752c3();
        zzf = c4752c3;
        AbstractC4745b5.m24398u(C4752c3.class, c4752c3);
    }

    private C4752c3() {
    }

    /* JADX INFO: renamed from: F */
    public static C4734a3 m24435F() {
        return (C4734a3) zzf.m24410q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", C4743b3.f21299a, "zze", C4642P2.class});
        }
        if (i9 == 3) {
            return new C4752c3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4734a3(bArr);
        }
        if (i9 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: G */
    final /* synthetic */ void m24437G(C4642P2 c4642p2) {
        c4642p2.getClass();
        InterfaceC4799h5 interfaceC4799h5 = this.zze;
        if (!interfaceC4799h5.mo24625a()) {
            this.zze = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        this.zze.add(c4642p2);
    }
}
