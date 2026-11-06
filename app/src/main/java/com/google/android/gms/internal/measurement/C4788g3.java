package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4788g3 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4788g3 zzf;
    private int zzb;
    private int zzd;
    private InterfaceC4790g5 zze = AbstractC4745b5.m24402z();

    static {
        C4788g3 c4788g3 = new C4788g3();
        zzf = c4788g3;
        AbstractC4745b5.m24398u(C4788g3.class, c4788g3);
    }

    private C4788g3() {
    }

    /* JADX INFO: renamed from: K */
    public static C4779f3 m24592K() {
        return (C4779f3) zzf.m24410q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i9 == 3) {
            return new C4788g3();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4779f3(bArr);
        }
        if (i9 == 5) {
            return zzf;
        }
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m24594F() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: G */
    public final int m24595G() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: H */
    public final List m24596H() {
        return this.zze;
    }

    /* JADX INFO: renamed from: I */
    public final int m24597I() {
        return this.zze.size();
    }

    /* JADX INFO: renamed from: J */
    public final long m24598J(int i8) {
        return this.zze.mo24608p(i8);
    }

    /* JADX INFO: renamed from: L */
    final /* synthetic */ void m24599L(int i8) {
        this.zzb |= 1;
        this.zzd = i8;
    }

    /* JADX INFO: renamed from: M */
    final /* synthetic */ void m24600M(Iterable iterable) {
        InterfaceC4790g5 interfaceC4790g5 = this.zze;
        if (!interfaceC4790g5.mo24625a()) {
            this.zze = AbstractC4745b5.m24392A(interfaceC4790g5);
        }
        AbstractC4897s4.m24769g(iterable, this.zze);
    }
}
