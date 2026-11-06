package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4588J2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4588J2 zzd;
    private InterfaceC4799h5 zzb = AbstractC4745b5.m24393B();

    static {
        C4588J2 c4588j2 = new C4588J2();
        zzd = c4588j2;
        AbstractC4745b5.m24398u(C4588J2.class, c4588j2);
    }

    private C4588J2() {
    }

    /* JADX INFO: renamed from: G */
    public static C4525C2 m23698G() {
        return (C4525C2) zzd.m24410q();
    }

    /* JADX INFO: renamed from: H */
    public static C4588J2 m23699H() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C4561G2.class});
        }
        if (i9 == 3) {
            return new C4588J2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4525C2(bArr);
        }
        if (i9 == 5) {
            return zzd;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final List m23701F() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: I */
    final /* synthetic */ void m23702I(Iterable iterable) {
        InterfaceC4799h5 interfaceC4799h5 = this.zzb;
        if (!interfaceC4799h5.mo24625a()) {
            this.zzb = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        AbstractC4897s4.m24769g(iterable, this.zzb);
    }
}
