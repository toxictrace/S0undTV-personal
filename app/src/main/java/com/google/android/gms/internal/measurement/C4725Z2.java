package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4725Z2 extends AbstractC4745b5 implements InterfaceC4528C5 {
    private static final C4725Z2 zzat;
    private int zzA;
    private boolean zzD;
    private int zzG;
    private int zzH;
    private int zzI;
    private long zzK;
    private long zzL;
    private int zzO;
    private C4752c3 zzQ;
    private long zzS;
    private long zzT;
    private int zzW;
    private boolean zzX;
    private boolean zzZ;
    private C4677T2 zzaa;
    private long zzae;
    private boolean zzaf;
    private boolean zzah;
    private int zzaj;
    private C4958z2 zzal;
    private int zzam;
    private C4922v2 zzan;
    private C4860o3 zzap;
    private long zzaq;
    private C4588J2 zzas;
    private int zzb;
    private int zzd;
    private int zze;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private int zzq;
    private long zzu;
    private long zzv;
    private boolean zzx;
    private long zzz;
    private InterfaceC4799h5 zzf = AbstractC4745b5.m24393B();
    private InterfaceC4799h5 zzg = AbstractC4745b5.m24393B();
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";
    private String zzr = "";
    private String zzs = "";
    private String zzt = "";
    private String zzw = "";
    private String zzy = "";
    private String zzB = "";
    private String zzC = "";
    private InterfaceC4799h5 zzE = AbstractC4745b5.m24393B();
    private String zzF = "";
    private String zzJ = "";
    private String zzM = "";
    private String zzN = "";
    private String zzP = "";
    private InterfaceC4781f5 zzR = AbstractC4745b5.m24401y();
    private String zzU = "";
    private String zzV = "";
    private String zzY = "";
    private String zzab = "";
    private InterfaceC4799h5 zzac = AbstractC4745b5.m24393B();
    private String zzad = "";
    private String zzag = "";
    private String zzai = "";
    private String zzak = "";
    private String zzao = "";
    private String zzar = "";

    static {
        C4725Z2 c4725z2 = new C4725Z2();
        zzat = c4725z2;
        AbstractC4745b5.m24398u(C4725Z2.class, c4725z2);
    }

    private C4725Z2() {
    }

    /* JADX INFO: renamed from: j2 */
    private final void m24209j2() {
        InterfaceC4799h5 interfaceC4799h5 = this.zzf;
        if (interfaceC4799h5.mo24625a()) {
            return;
        }
        this.zzf = AbstractC4745b5.m24394C(interfaceC4799h5);
    }

    /* JADX INFO: renamed from: k0 */
    public static C4717Y2 m24210k0() {
        return (C4717Y2) zzat.m24410q();
    }

    /* JADX INFO: renamed from: k2 */
    private final void m24211k2() {
        InterfaceC4799h5 interfaceC4799h5 = this.zzg;
        if (interfaceC4799h5.mo24625a()) {
            return;
        }
        this.zzg = AbstractC4745b5.m24394C(interfaceC4799h5);
    }

    /* JADX INFO: renamed from: l0 */
    public static C4717Y2 m24212l0(C4725Z2 c4725z2) {
        AbstractC4727Z4 abstractC4727Z4M24410q = zzat.m24410q();
        abstractC4727Z4M24410q.m24374t(c4725z2);
        return (C4717Y2) abstractC4727Z4M24410q;
    }

    /* JADX INFO: renamed from: A0 */
    final /* synthetic */ void m24213A0(long j8) {
        this.zzb |= 16;
        this.zzk = j8;
    }

    /* JADX INFO: renamed from: A1 */
    final /* synthetic */ void m24214A1(C4958z2 c4958z2) {
        c4958z2.getClass();
        this.zzal = c4958z2;
        this.zzd |= 4194304;
    }

    /* JADX INFO: renamed from: A2 */
    public final String m24215A2() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: B0 */
    final /* synthetic */ void m24216B0() {
        this.zzb &= -17;
        this.zzk = 0L;
    }

    /* JADX INFO: renamed from: B1 */
    final /* synthetic */ void m24217B1(int i8) {
        this.zzd |= 8388608;
        this.zzam = i8;
    }

    /* JADX INFO: renamed from: B2 */
    public final String m24218B2() {
        return this.zzn;
    }

    /* JADX INFO: renamed from: C0 */
    final /* synthetic */ void m24219C0(long j8) {
        this.zzb |= 32;
        this.zzl = j8;
    }

    /* JADX INFO: renamed from: C1 */
    final /* synthetic */ void m24220C1(C4922v2 c4922v2) {
        c4922v2.getClass();
        this.zzan = c4922v2;
        this.zzd |= 16777216;
    }

    /* JADX INFO: renamed from: C2 */
    public final String m24221C2() {
        return this.zzo;
    }

    /* JADX INFO: renamed from: D0 */
    final /* synthetic */ void m24222D0() {
        this.zzb &= -33;
        this.zzl = 0L;
    }

    /* JADX INFO: renamed from: D1 */
    final /* synthetic */ void m24223D1(C4860o3 c4860o3) {
        this.zzap = c4860o3;
        this.zzd |= 67108864;
    }

    /* JADX INFO: renamed from: D2 */
    public final String m24224D2() {
        return this.zzp;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4745b5
    /* JADX INFO: renamed from: E */
    protected final Object mo23509E(int i8, Object obj, Object obj2) {
        int i9 = i8 - 1;
        if (i9 == 0) {
            return (byte) 1;
        }
        if (i9 == 2) {
            return AbstractC4745b5.m24399w(zzat, "\u0004C\u0000\u0002\u0001VC\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=", new Object[]{"zzb", "zzd", "zze", "zzf", C4624N2.class, "zzg", C4878q3.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzk", "zzD", "zzE", C4516B2.class, "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", C4877q2.f21536a, "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas"});
        }
        if (i9 == 3) {
            return new C4725Z2();
        }
        byte[] bArr = null;
        if (i9 == 4) {
            return new C4717Y2(bArr);
        }
        if (i9 == 5) {
            return zzat;
        }
        throw null;
    }

    /* JADX INFO: renamed from: E0 */
    final /* synthetic */ void m24225E0(String str) {
        this.zzb |= 64;
        this.zzm = "android";
    }

    /* JADX INFO: renamed from: E1 */
    final /* synthetic */ void m24226E1(long j8) {
        this.zzd |= 134217728;
        this.zzaq = j8;
    }

    /* JADX INFO: renamed from: E2 */
    public final boolean m24227E2() {
        return (this.zzb & 1024) != 0;
    }

    /* JADX INFO: renamed from: F */
    public final String m24228F() {
        return this.zzs;
    }

    /* JADX INFO: renamed from: F0 */
    final /* synthetic */ void m24229F0(String str) {
        str.getClass();
        this.zzb |= 128;
        this.zzn = str;
    }

    /* JADX INFO: renamed from: F1 */
    final /* synthetic */ void m24230F1(String str) {
        this.zzd |= 268435456;
        this.zzar = "";
    }

    /* JADX INFO: renamed from: F2 */
    public final int m24231F2() {
        return this.zzq;
    }

    /* JADX INFO: renamed from: G */
    public final String m24232G() {
        return this.zzt;
    }

    /* JADX INFO: renamed from: G0 */
    public final boolean m24233G0() {
        return (this.zzd & 2) != 0;
    }

    /* JADX INFO: renamed from: G1 */
    final /* synthetic */ void m24234G1(C4588J2 c4588j2) {
        c4588j2.getClass();
        this.zzas = c4588j2;
        this.zzd |= 536870912;
    }

    /* JADX INFO: renamed from: G2 */
    public final String m24235G2() {
        return this.zzr;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m24236H() {
        return (this.zzb & 16384) != 0;
    }

    /* JADX INFO: renamed from: H0 */
    public final int m24237H0() {
        return this.zzO;
    }

    /* JADX INFO: renamed from: H1 */
    final /* synthetic */ void m24238H1(String str) {
        str.getClass();
        this.zzb |= 256;
        this.zzo = str;
    }

    /* JADX INFO: renamed from: I */
    public final long m24239I() {
        return this.zzu;
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m24240I0() {
        return (this.zzd & 16) != 0;
    }

    /* JADX INFO: renamed from: I1 */
    final /* synthetic */ void m24241I1() {
        this.zzb &= -257;
        this.zzo = zzat.zzo;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m24242J() {
        return (this.zzb & 32768) != 0;
    }

    /* JADX INFO: renamed from: J0 */
    public final long m24243J0() {
        return this.zzS;
    }

    /* JADX INFO: renamed from: J1 */
    final /* synthetic */ void m24244J1(String str) {
        str.getClass();
        this.zzb |= 512;
        this.zzp = str;
    }

    /* JADX INFO: renamed from: K */
    public final long m24245K() {
        return this.zzv;
    }

    /* JADX INFO: renamed from: K0 */
    public final boolean m24246K0() {
        return (this.zzd & 128) != 0;
    }

    /* JADX INFO: renamed from: K1 */
    final /* synthetic */ void m24247K1(int i8) {
        this.zzb |= 1024;
        this.zzq = i8;
    }

    /* JADX INFO: renamed from: L */
    public final String m24248L() {
        return this.zzw;
    }

    /* JADX INFO: renamed from: L0 */
    public final String m24249L0() {
        return this.zzV;
    }

    /* JADX INFO: renamed from: L1 */
    final /* synthetic */ void m24250L1(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzr = str;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m24251M() {
        return (this.zzb & 131072) != 0;
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m24252M0() {
        return (this.zzd & 8192) != 0;
    }

    /* JADX INFO: renamed from: M1 */
    final /* synthetic */ void m24253M1(String str) {
        str.getClass();
        this.zzb |= 4096;
        this.zzs = str;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m24254N() {
        return this.zzx;
    }

    /* JADX INFO: renamed from: N0 */
    public final String m24255N0() {
        return this.zzab;
    }

    /* JADX INFO: renamed from: N1 */
    final /* synthetic */ void m24256N1(String str) {
        str.getClass();
        this.zzb |= 8192;
        this.zzt = str;
    }

    /* JADX INFO: renamed from: O */
    public final String m24257O() {
        return this.zzy;
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m24258O0() {
        return (this.zzd & 32768) != 0;
    }

    /* JADX INFO: renamed from: O1 */
    final /* synthetic */ void m24259O1(long j8) {
        this.zzb |= 16384;
        this.zzu = j8;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m24260P() {
        return (this.zzb & 524288) != 0;
    }

    /* JADX INFO: renamed from: P0 */
    public final long m24261P0() {
        return this.zzae;
    }

    /* JADX INFO: renamed from: P1 */
    final /* synthetic */ void m24262P1(long j8) {
        this.zzb |= 32768;
        this.zzv = 133005L;
    }

    /* JADX INFO: renamed from: Q */
    public final long m24263Q() {
        return this.zzz;
    }

    /* JADX INFO: renamed from: Q0 */
    public final boolean m24264Q0() {
        return this.zzaf;
    }

    /* JADX INFO: renamed from: Q1 */
    final /* synthetic */ void m24265Q1(String str) {
        str.getClass();
        this.zzb |= 65536;
        this.zzw = str;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m24266R() {
        return (this.zzb & 1048576) != 0;
    }

    /* JADX INFO: renamed from: R0 */
    public final boolean m24267R0() {
        return (this.zzd & 131072) != 0;
    }

    /* JADX INFO: renamed from: R1 */
    final /* synthetic */ void m24268R1() {
        this.zzb &= -65537;
        this.zzw = zzat.zzw;
    }

    /* JADX INFO: renamed from: S */
    public final int m24269S() {
        return this.zzA;
    }

    /* JADX INFO: renamed from: S0 */
    public final String m24270S0() {
        return this.zzag;
    }

    /* JADX INFO: renamed from: S1 */
    final /* synthetic */ void m24271S1(boolean z8) {
        this.zzb |= 131072;
        this.zzx = z8;
    }

    /* JADX INFO: renamed from: T */
    public final String m24272T() {
        return this.zzB;
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m24273T0() {
        return (this.zzd & 262144) != 0;
    }

    /* JADX INFO: renamed from: T1 */
    final /* synthetic */ void m24274T1() {
        this.zzb &= -131073;
        this.zzx = false;
    }

    /* JADX INFO: renamed from: U */
    public final String m24275U() {
        return this.zzC;
    }

    /* JADX INFO: renamed from: U0 */
    public final boolean m24276U0() {
        return this.zzah;
    }

    /* JADX INFO: renamed from: U1 */
    final /* synthetic */ void m24277U1(String str) {
        str.getClass();
        this.zzb |= 262144;
        this.zzy = str;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m24278V() {
        return (this.zzb & 8388608) != 0;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m24279V0() {
        return (this.zzd & 524288) != 0;
    }

    /* JADX INFO: renamed from: V1 */
    final /* synthetic */ void m24280V1() {
        this.zzb &= -262145;
        this.zzy = zzat.zzy;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m24281W() {
        return this.zzD;
    }

    /* JADX INFO: renamed from: W0 */
    public final String m24282W0() {
        return this.zzai;
    }

    /* JADX INFO: renamed from: W1 */
    final /* synthetic */ void m24283W1(long j8) {
        this.zzb |= 524288;
        this.zzz = j8;
    }

    /* JADX INFO: renamed from: X */
    public final List m24284X() {
        return this.zzE;
    }

    /* JADX INFO: renamed from: X0 */
    public final int m24285X0() {
        return this.zzaj;
    }

    /* JADX INFO: renamed from: X1 */
    final /* synthetic */ void m24286X1(int i8) {
        this.zzb |= 1048576;
        this.zzA = i8;
    }

    /* JADX INFO: renamed from: Y */
    public final String m24287Y() {
        return this.zzF;
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m24288Y0() {
        return (this.zzd & 4194304) != 0;
    }

    /* JADX INFO: renamed from: Y1 */
    final /* synthetic */ void m24289Y1(String str) {
        this.zzb |= 2097152;
        this.zzB = str;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m24290Z() {
        return (this.zzb & 33554432) != 0;
    }

    /* JADX INFO: renamed from: Z0 */
    public final C4958z2 m24291Z0() {
        C4958z2 c4958z2 = this.zzal;
        return c4958z2 == null ? C4958z2.m25111N() : c4958z2;
    }

    /* JADX INFO: renamed from: Z1 */
    final /* synthetic */ void m24292Z1() {
        this.zzb &= -2097153;
        this.zzB = zzat.zzB;
    }

    /* JADX INFO: renamed from: a0 */
    public final int m24293a0() {
        return this.zzG;
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m24294a1() {
        return (this.zzd & 8388608) != 0;
    }

    /* JADX INFO: renamed from: a2 */
    final /* synthetic */ void m24295a2(String str) {
        str.getClass();
        this.zzb |= 4194304;
        this.zzC = str;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m24296b0() {
        return (this.zzb & 536870912) != 0;
    }

    /* JADX INFO: renamed from: b1 */
    public final int m24297b1() {
        return this.zzam;
    }

    /* JADX INFO: renamed from: b2 */
    final /* synthetic */ void m24298b2(boolean z8) {
        this.zzb |= 8388608;
        this.zzD = z8;
    }

    /* JADX INFO: renamed from: c0 */
    public final long m24299c0() {
        return this.zzK;
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m24300c1() {
        return (this.zzd & 16777216) != 0;
    }

    /* JADX INFO: renamed from: c2 */
    final /* synthetic */ void m24301c2(Iterable iterable) {
        InterfaceC4799h5 interfaceC4799h5 = this.zzE;
        if (!interfaceC4799h5.mo24625a()) {
            this.zzE = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        AbstractC4897s4.m24769g(iterable, this.zzE);
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m24302d0() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: d1 */
    public final C4922v2 m24303d1() {
        C4922v2 c4922v2 = this.zzan;
        return c4922v2 == null ? C4922v2.m24993g0() : c4922v2;
    }

    /* JADX INFO: renamed from: d2 */
    final /* synthetic */ void m24304d2() {
        this.zzE = AbstractC4745b5.m24393B();
    }

    /* JADX INFO: renamed from: e0 */
    public final String m24305e0() {
        return this.zzM;
    }

    /* JADX INFO: renamed from: e1 */
    public final boolean m24306e1() {
        return (this.zzd & 67108864) != 0;
    }

    /* JADX INFO: renamed from: e2 */
    final /* synthetic */ void m24307e2(String str) {
        str.getClass();
        this.zzb |= 16777216;
        this.zzF = str;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m24308f0() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: f1 */
    public final C4860o3 m24309f1() {
        C4860o3 c4860o3 = this.zzap;
        return c4860o3 == null ? C4860o3.m24680H() : c4860o3;
    }

    /* JADX INFO: renamed from: f2 */
    final /* synthetic */ void m24310f2(int i8) {
        this.zzb |= 33554432;
        this.zzG = i8;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m24311g0() {
        return (this.zzd & 134217728) != 0;
    }

    /* JADX INFO: renamed from: g1 */
    public final int m24312g1() {
        return this.zze;
    }

    /* JADX INFO: renamed from: g2 */
    final /* synthetic */ void m24313g2() {
        this.zzb &= -268435457;
        this.zzJ = zzat.zzJ;
    }

    /* JADX INFO: renamed from: h0 */
    public final long m24314h0() {
        return this.zzaq;
    }

    /* JADX INFO: renamed from: h1 */
    final /* synthetic */ void m24315h1(long j8) {
        this.zzb |= 536870912;
        this.zzK = j8;
    }

    /* JADX INFO: renamed from: h2 */
    public final List m24316h2() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m24317i0() {
        return (this.zzd & 536870912) != 0;
    }

    /* JADX INFO: renamed from: i1 */
    final /* synthetic */ void m24318i1(String str) {
        str.getClass();
        this.zzb |= Integer.MIN_VALUE;
        this.zzM = str;
    }

    /* JADX INFO: renamed from: j0 */
    public final C4588J2 m24319j0() {
        C4588J2 c4588j2 = this.zzas;
        return c4588j2 == null ? C4588J2.m23699H() : c4588j2;
    }

    /* JADX INFO: renamed from: j1 */
    final /* synthetic */ void m24320j1() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzM = zzat.zzM;
    }

    /* JADX INFO: renamed from: k1 */
    final /* synthetic */ void m24321k1(int i8) {
        this.zzd |= 2;
        this.zzO = i8;
    }

    /* JADX INFO: renamed from: l1 */
    final /* synthetic */ void m24322l1(C4752c3 c4752c3) {
        c4752c3.getClass();
        this.zzQ = c4752c3;
        this.zzd |= 8;
    }

    /* JADX INFO: renamed from: l2 */
    public final int m24323l2() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: m0 */
    final /* synthetic */ void m24324m0(int i8) {
        this.zzb |= 1;
        this.zze = 1;
    }

    /* JADX INFO: renamed from: m1 */
    final /* synthetic */ void m24325m1(Iterable iterable) {
        InterfaceC4781f5 interfaceC4781f5 = this.zzR;
        if (!interfaceC4781f5.mo24625a()) {
            int size = interfaceC4781f5.size();
            this.zzR = interfaceC4781f5.mo23754s(size + size);
        }
        AbstractC4897s4.m24769g(iterable, this.zzR);
    }

    /* JADX INFO: renamed from: m2 */
    public final C4624N2 m24326m2(int i8) {
        return (C4624N2) this.zzf.get(i8);
    }

    /* JADX INFO: renamed from: n0 */
    final /* synthetic */ void m24327n0(int i8, C4624N2 c4624n2) {
        c4624n2.getClass();
        m24209j2();
        this.zzf.set(i8, c4624n2);
    }

    /* JADX INFO: renamed from: n1 */
    final /* synthetic */ void m24328n1(long j8) {
        this.zzd |= 16;
        this.zzS = j8;
    }

    /* JADX INFO: renamed from: n2 */
    public final List m24329n2() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: o0 */
    final /* synthetic */ void m24330o0(C4624N2 c4624n2) {
        c4624n2.getClass();
        m24209j2();
        this.zzf.add(c4624n2);
    }

    /* JADX INFO: renamed from: o1 */
    final /* synthetic */ void m24331o1(long j8) {
        this.zzd |= 32;
        this.zzT = j8;
    }

    /* JADX INFO: renamed from: o2 */
    public final int m24332o2() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: p0 */
    final /* synthetic */ void m24333p0(Iterable iterable) {
        m24209j2();
        AbstractC4897s4.m24769g(iterable, this.zzf);
    }

    /* JADX INFO: renamed from: p1 */
    final /* synthetic */ void m24334p1(String str) {
        this.zzd |= 128;
        this.zzV = str;
    }

    /* JADX INFO: renamed from: p2 */
    public final C4878q3 m24335p2(int i8) {
        return (C4878q3) this.zzg.get(i8);
    }

    /* JADX INFO: renamed from: q0 */
    final /* synthetic */ void m24336q0() {
        this.zzf = AbstractC4745b5.m24393B();
    }

    /* JADX INFO: renamed from: q1 */
    final /* synthetic */ void m24337q1(String str) {
        str.getClass();
        this.zzd |= 8192;
        this.zzab = str;
    }

    /* JADX INFO: renamed from: q2 */
    public final boolean m24338q2() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: r0 */
    final /* synthetic */ void m24339r0(int i8) {
        m24209j2();
        this.zzf.remove(i8);
    }

    /* JADX INFO: renamed from: r1 */
    final /* synthetic */ void m24340r1() {
        this.zzd &= -8193;
        this.zzab = zzat.zzab;
    }

    /* JADX INFO: renamed from: r2 */
    public final long m24341r2() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: s0 */
    final /* synthetic */ void m24342s0(int i8, C4878q3 c4878q3) {
        c4878q3.getClass();
        m24211k2();
        this.zzg.set(i8, c4878q3);
    }

    /* JADX INFO: renamed from: s1 */
    final /* synthetic */ void m24343s1(Iterable iterable) {
        InterfaceC4799h5 interfaceC4799h5 = this.zzac;
        if (!interfaceC4799h5.mo24625a()) {
            this.zzac = AbstractC4745b5.m24394C(interfaceC4799h5);
        }
        AbstractC4897s4.m24769g(iterable, this.zzac);
    }

    /* JADX INFO: renamed from: s2 */
    public final boolean m24344s2() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: t0 */
    final /* synthetic */ void m24345t0(C4878q3 c4878q3) {
        c4878q3.getClass();
        m24211k2();
        this.zzg.add(c4878q3);
    }

    /* JADX INFO: renamed from: t1 */
    final /* synthetic */ void m24346t1(String str) {
        str.getClass();
        this.zzd |= 16384;
        this.zzad = str;
    }

    /* JADX INFO: renamed from: t2 */
    public final long m24347t2() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: u0 */
    final /* synthetic */ void m24348u0(Iterable iterable) {
        m24211k2();
        AbstractC4897s4.m24769g(iterable, this.zzg);
    }

    /* JADX INFO: renamed from: u1 */
    final /* synthetic */ void m24349u1(long j8) {
        this.zzd |= 32768;
        this.zzae = j8;
    }

    /* JADX INFO: renamed from: u2 */
    public final boolean m24350u2() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: v0 */
    final /* synthetic */ void m24351v0(int i8) {
        m24211k2();
        this.zzg.remove(i8);
    }

    /* JADX INFO: renamed from: v1 */
    final /* synthetic */ void m24352v1(boolean z8) {
        this.zzd |= 65536;
        this.zzaf = z8;
    }

    /* JADX INFO: renamed from: v2 */
    public final long m24353v2() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: w0 */
    final /* synthetic */ void m24354w0(long j8) {
        this.zzb |= 2;
        this.zzh = j8;
    }

    /* JADX INFO: renamed from: w1 */
    final /* synthetic */ void m24355w1(String str) {
        this.zzd |= 131072;
        this.zzag = str;
    }

    /* JADX INFO: renamed from: w2 */
    public final boolean m24356w2() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: x0 */
    final /* synthetic */ void m24357x0() {
        this.zzb &= -3;
        this.zzh = 0L;
    }

    /* JADX INFO: renamed from: x1 */
    final /* synthetic */ void m24358x1(boolean z8) {
        this.zzd |= 262144;
        this.zzah = z8;
    }

    /* JADX INFO: renamed from: x2 */
    public final long m24359x2() {
        return this.zzk;
    }

    /* JADX INFO: renamed from: y0 */
    final /* synthetic */ void m24360y0(long j8) {
        this.zzb |= 4;
        this.zzi = j8;
    }

    /* JADX INFO: renamed from: y1 */
    final /* synthetic */ void m24361y1(String str) {
        str.getClass();
        this.zzd |= 524288;
        this.zzai = str;
    }

    /* JADX INFO: renamed from: y2 */
    public final boolean m24362y2() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: z0 */
    final /* synthetic */ void m24363z0(long j8) {
        this.zzb |= 8;
        this.zzj = j8;
    }

    /* JADX INFO: renamed from: z1 */
    final /* synthetic */ void m24364z1(int i8) {
        this.zzd |= 1048576;
        this.zzaj = i8;
    }

    /* JADX INFO: renamed from: z2 */
    public final long m24365z2() {
        return this.zzl;
    }
}
