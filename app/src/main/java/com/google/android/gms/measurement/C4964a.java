package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.C5140X2;
import com.google.android.gms.measurement.internal.C5347x4;
import java.util.List;
import java.util.Map;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4964a extends AbstractC4966c {

    /* JADX INFO: renamed from: a */
    private final C5140X2 f21708a;

    /* JADX INFO: renamed from: b */
    private final C5347x4 f21709b;

    public C4964a(C5140X2 c5140x2) {
        super(null);
        AbstractC3261n.m14643j(c5140x2);
        this.f21708a = c5140x2;
        this.f21709b = c5140x2.m25396B();
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: a */
    public final void mo25135a(String str, String str2, Bundle bundle) {
        this.f21709b.m26032p(str, str2, bundle);
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: b */
    public final void mo25136b(Bundle bundle) {
        this.f21709b.m26005M(bundle);
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: c */
    public final void mo25137c(String str) {
        C5140X2 c5140x2 = this.f21708a;
        c5140x2.m25407M().m25181j(str, c5140x2.mo25158f().mo23444c());
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: d */
    public final void mo25138d(String str) {
        C5140X2 c5140x2 = this.f21708a;
        c5140x2.m25407M().m25180i(str, c5140x2.mo25158f().mo23444c());
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: e */
    public final void mo25139e(String str, String str2, Bundle bundle) {
        this.f21708a.m25396B().m26007O(str, str2, bundle);
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: f */
    public final List mo25140f(String str, String str2) {
        return this.f21709b.m26008P(str, str2);
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: g */
    public final String mo25141g() {
        return this.f21709b.m26010R();
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: h */
    public final String mo25142h() {
        return this.f21709b.m26009Q();
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: i */
    public final int mo25143i(String str) {
        this.f21709b.m26004L(str);
        return 25;
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: j */
    public final long mo25144j() {
        return this.f21708a.m25397C().m26138p0();
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: k */
    public final String mo25145k() {
        return this.f21709b.m25996D();
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: l */
    public final String mo25146l() {
        return this.f21709b.m26011S();
    }

    @Override // p358m4.InterfaceC6634H
    /* JADX INFO: renamed from: m */
    public final Map mo25147m(String str, String str2, boolean z8) {
        return this.f21709b.m25995C(str, str2, z8);
    }
}
