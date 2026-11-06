package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5337w2 {

    /* JADX INFO: renamed from: A */
    private Long f22787A;

    /* JADX INFO: renamed from: B */
    private long f22788B;

    /* JADX INFO: renamed from: C */
    private String f22789C;

    /* JADX INFO: renamed from: D */
    private int f22790D;

    /* JADX INFO: renamed from: E */
    private int f22791E;

    /* JADX INFO: renamed from: F */
    private long f22792F;

    /* JADX INFO: renamed from: G */
    private String f22793G;

    /* JADX INFO: renamed from: H */
    private byte[] f22794H;

    /* JADX INFO: renamed from: I */
    private int f22795I;

    /* JADX INFO: renamed from: J */
    private long f22796J;

    /* JADX INFO: renamed from: K */
    private long f22797K;

    /* JADX INFO: renamed from: L */
    private long f22798L;

    /* JADX INFO: renamed from: M */
    private long f22799M;

    /* JADX INFO: renamed from: N */
    private long f22800N;

    /* JADX INFO: renamed from: O */
    private long f22801O;

    /* JADX INFO: renamed from: P */
    private String f22802P;

    /* JADX INFO: renamed from: Q */
    private boolean f22803Q;

    /* JADX INFO: renamed from: R */
    private long f22804R;

    /* JADX INFO: renamed from: S */
    private long f22805S;

    /* JADX INFO: renamed from: a */
    private final C5140X2 f22806a;

    /* JADX INFO: renamed from: b */
    private final String f22807b;

    /* JADX INFO: renamed from: c */
    private String f22808c;

    /* JADX INFO: renamed from: d */
    private String f22809d;

    /* JADX INFO: renamed from: e */
    private String f22810e;

    /* JADX INFO: renamed from: f */
    private String f22811f;

    /* JADX INFO: renamed from: g */
    private long f22812g;

    /* JADX INFO: renamed from: h */
    private long f22813h;

    /* JADX INFO: renamed from: i */
    private long f22814i;

    /* JADX INFO: renamed from: j */
    private String f22815j;

    /* JADX INFO: renamed from: k */
    private long f22816k;

    /* JADX INFO: renamed from: l */
    private String f22817l;

    /* JADX INFO: renamed from: m */
    private long f22818m;

    /* JADX INFO: renamed from: n */
    private long f22819n;

    /* JADX INFO: renamed from: o */
    private boolean f22820o;

    /* JADX INFO: renamed from: p */
    private boolean f22821p;

    /* JADX INFO: renamed from: q */
    private Boolean f22822q;

    /* JADX INFO: renamed from: r */
    private long f22823r;

    /* JADX INFO: renamed from: s */
    private List f22824s;

    /* JADX INFO: renamed from: t */
    private String f22825t;

    /* JADX INFO: renamed from: u */
    private boolean f22826u;

    /* JADX INFO: renamed from: v */
    private long f22827v;

    /* JADX INFO: renamed from: w */
    private long f22828w;

    /* JADX INFO: renamed from: x */
    private int f22829x;

    /* JADX INFO: renamed from: y */
    private boolean f22830y;

    /* JADX INFO: renamed from: z */
    private Long f22831z;

    C5337w2(C5140X2 c5140x2, String str) {
        AbstractC3261n.m14643j(c5140x2);
        AbstractC3261n.m14637d(str);
        this.f22806a = c5140x2;
        this.f22807b = str;
        c5140x2.mo25155b().mo25160h();
    }

    /* JADX INFO: renamed from: A */
    public final boolean m25844A() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22803Q;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m25845A0(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22813h != j8;
        this.f22813h = j8;
    }

    /* JADX INFO: renamed from: B */
    public final int m25846B() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22790D;
    }

    /* JADX INFO: renamed from: B0 */
    public final long m25847B0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22814i;
    }

    /* JADX INFO: renamed from: C */
    public final void m25848C(int i8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22790D != i8;
        this.f22790D = i8;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m25849C0(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22814i != j8;
        this.f22814i = j8;
    }

    /* JADX INFO: renamed from: D */
    public final int m25850D() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22791E;
    }

    /* JADX INFO: renamed from: D0 */
    public final String m25851D0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22815j;
    }

    /* JADX INFO: renamed from: E */
    public final void m25852E(int i8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22791E != i8;
        this.f22791E = i8;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m25853E0(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22815j, str);
        this.f22815j = str;
    }

    /* JADX INFO: renamed from: F */
    public final void m25854F(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22792F != j8;
        this.f22792F = j8;
    }

    /* JADX INFO: renamed from: F0 */
    public final long m25855F0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22816k;
    }

    /* JADX INFO: renamed from: G */
    public final long m25856G() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22792F;
    }

    /* JADX INFO: renamed from: G0 */
    public final void m25857G0(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22816k != j8;
        this.f22816k = j8;
    }

    /* JADX INFO: renamed from: H */
    public final void m25858H(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22793G != str;
        this.f22793G = str;
    }

    /* JADX INFO: renamed from: H0 */
    public final String m25859H0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22817l;
    }

    /* JADX INFO: renamed from: I */
    public final String m25860I() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22793G;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m25861I0(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22817l, str);
        this.f22817l = str;
    }

    /* JADX INFO: renamed from: J */
    public final void m25862J(byte[] bArr) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22794H != bArr;
        this.f22794H = bArr;
    }

    /* JADX INFO: renamed from: J0 */
    public final long m25863J0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22818m;
    }

    /* JADX INFO: renamed from: K */
    public final byte[] m25864K() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22794H;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m25865K0(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22818m != j8;
        this.f22818m = j8;
    }

    /* JADX INFO: renamed from: L */
    public final void m25866L(int i8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22795I != i8;
        this.f22795I = i8;
    }

    /* JADX INFO: renamed from: L0 */
    public final long m25867L0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22819n;
    }

    /* JADX INFO: renamed from: M */
    public final int m25868M() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22795I;
    }

    /* JADX INFO: renamed from: N */
    public final String m25869N() {
        this.f22806a.mo25155b().mo25160h();
        String str = this.f22802P;
        m25870O(null);
        return str;
    }

    /* JADX INFO: renamed from: O */
    public final void m25870O(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22802P, str);
        this.f22802P = str;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m25871P() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22821p;
    }

    /* JADX INFO: renamed from: Q */
    public final void m25872Q(boolean z8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22821p != z8;
        this.f22821p = z8;
    }

    /* JADX INFO: renamed from: R */
    public final Boolean m25873R() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22822q;
    }

    /* JADX INFO: renamed from: S */
    public final void m25874S(Boolean bool) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22822q, bool);
        this.f22822q = bool;
    }

    /* JADX INFO: renamed from: T */
    public final List m25875T() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22824s;
    }

    /* JADX INFO: renamed from: U */
    public final void m25876U(List list) {
        this.f22806a.mo25155b().mo25160h();
        if (Objects.equals(this.f22824s, list)) {
            return;
        }
        this.f22803Q = true;
        this.f22824s = list != null ? new ArrayList(list) : null;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m25877V() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22826u;
    }

    /* JADX INFO: renamed from: W */
    public final void m25878W(boolean z8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22826u != z8;
        this.f22826u = z8;
    }

    /* JADX INFO: renamed from: X */
    public final long m25879X() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22827v;
    }

    /* JADX INFO: renamed from: Y */
    public final void m25880Y(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22827v != j8;
        this.f22827v = j8;
    }

    /* JADX INFO: renamed from: Z */
    public final long m25881Z() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22828w;
    }

    /* JADX INFO: renamed from: a */
    public final void m25882a(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22819n != j8;
        this.f22819n = j8;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m25883a0(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22828w != j8;
        this.f22828w = j8;
    }

    /* JADX INFO: renamed from: b */
    public final long m25884b() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22823r;
    }

    /* JADX INFO: renamed from: b0 */
    public final int m25885b0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22829x;
    }

    /* JADX INFO: renamed from: c */
    public final void m25886c(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22823r != j8;
        this.f22823r = j8;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m25887c0(int i8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22829x != i8;
        this.f22829x = i8;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m25888d() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22820o;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m25889d0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22830y;
    }

    /* JADX INFO: renamed from: e */
    public final void m25890e(boolean z8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22820o != z8;
        this.f22820o = z8;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m25891e0(boolean z8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22830y != z8;
        this.f22830y = z8;
    }

    /* JADX INFO: renamed from: f */
    public final void m25892f(long j8) {
        AbstractC3261n.m14634a(j8 >= 0);
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22812g != j8;
        this.f22812g = j8;
    }

    /* JADX INFO: renamed from: f0 */
    public final Long m25893f0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22831z;
    }

    /* JADX INFO: renamed from: g */
    public final long m25894g() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22812g;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m25895g0(Long l8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22831z, l8);
        this.f22831z = l8;
    }

    /* JADX INFO: renamed from: h */
    public final long m25896h() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22804R;
    }

    /* JADX INFO: renamed from: h0 */
    public final Long m25897h0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22787A;
    }

    /* JADX INFO: renamed from: i */
    public final void m25898i(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22804R != j8;
        this.f22804R = j8;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m25899i0(Long l8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22787A, l8);
        this.f22787A = l8;
    }

    /* JADX INFO: renamed from: j */
    public final long m25900j() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22805S;
    }

    /* JADX INFO: renamed from: j0 */
    public final long m25901j0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22788B;
    }

    /* JADX INFO: renamed from: k */
    public final void m25902k(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22805S != j8;
        this.f22805S = j8;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m25903k0(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22788B != j8;
        this.f22788B = j8;
    }

    /* JADX INFO: renamed from: l */
    public final void m25904l() {
        C5140X2 c5140x2 = this.f22806a;
        c5140x2.mo25155b().mo25160h();
        long j8 = this.f22812g + 1;
        if (j8 > 2147483647L) {
            c5140x2.mo25154a().m25590r().m25571b("Bundle index overflow. appId", C5289q2.m25582x(this.f22807b));
            j8 = 0;
        }
        this.f22803Q = true;
        this.f22812g = j8;
    }

    /* JADX INFO: renamed from: l0 */
    public final String m25905l0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22789C;
    }

    /* JADX INFO: renamed from: m */
    public final void m25906m(long j8) {
        C5140X2 c5140x2 = this.f22806a;
        c5140x2.mo25155b().mo25160h();
        long j9 = this.f22812g + j8;
        if (j9 > 2147483647L) {
            c5140x2.mo25154a().m25590r().m25571b("Bundle index overflow. appId", C5289q2.m25582x(this.f22807b));
            j9 = (-1) + j8;
        }
        long j10 = this.f22792F + 1;
        if (j10 > 2147483647L) {
            c5140x2.mo25154a().m25590r().m25571b("Delivery index overflow. appId", C5289q2.m25582x(this.f22807b));
            j10 = 0;
        }
        this.f22803Q = true;
        this.f22812g = j9;
        this.f22792F = j10;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m25907m0(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22789C != str;
        this.f22789C = str;
    }

    /* JADX INFO: renamed from: n */
    public final long m25908n() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22796J;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m25909n0() {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q = false;
    }

    /* JADX INFO: renamed from: o */
    public final void m25910o(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22796J != j8;
        this.f22796J = j8;
    }

    /* JADX INFO: renamed from: o0 */
    public final String m25911o0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22807b;
    }

    /* JADX INFO: renamed from: p */
    public final long m25912p() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22797K;
    }

    /* JADX INFO: renamed from: p0 */
    public final String m25913p0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22808c;
    }

    /* JADX INFO: renamed from: q */
    public final void m25914q(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22797K != j8;
        this.f22797K = j8;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m25915q0(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22808c, str);
        this.f22808c = str;
    }

    /* JADX INFO: renamed from: r */
    public final long m25916r() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22798L;
    }

    /* JADX INFO: renamed from: r0 */
    public final String m25917r0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22809d;
    }

    /* JADX INFO: renamed from: s */
    public final void m25918s(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22798L != j8;
        this.f22798L = j8;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m25919s0(String str) {
        this.f22806a.mo25155b().mo25160h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f22803Q |= true ^ Objects.equals(this.f22809d, str);
        this.f22809d = str;
    }

    /* JADX INFO: renamed from: t */
    public final long m25920t() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22799M;
    }

    /* JADX INFO: renamed from: t0 */
    public final String m25921t0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22825t;
    }

    /* JADX INFO: renamed from: u */
    public final void m25922u(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22799M != j8;
        this.f22799M = j8;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m25923u0(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22825t, str);
        this.f22825t = str;
    }

    /* JADX INFO: renamed from: v */
    public final long m25924v() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22801O;
    }

    /* JADX INFO: renamed from: v0 */
    public final String m25925v0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22810e;
    }

    /* JADX INFO: renamed from: w */
    public final void m25926w(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22801O != j8;
        this.f22801O = j8;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m25927w0(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22810e, str);
        this.f22810e = str;
    }

    /* JADX INFO: renamed from: x */
    public final long m25928x() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22800N;
    }

    /* JADX INFO: renamed from: x0 */
    public final String m25929x0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22811f;
    }

    /* JADX INFO: renamed from: y */
    public final void m25930y(long j8) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= this.f22800N != j8;
        this.f22800N = j8;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m25931y0(String str) {
        this.f22806a.mo25155b().mo25160h();
        this.f22803Q |= !Objects.equals(this.f22811f, str);
        this.f22811f = str;
    }

    /* JADX INFO: renamed from: z */
    public final String m25932z() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22802P;
    }

    /* JADX INFO: renamed from: z0 */
    public final long m25933z0() {
        this.f22806a.mo25155b().mo25160h();
        return this.f22813h;
    }
}
