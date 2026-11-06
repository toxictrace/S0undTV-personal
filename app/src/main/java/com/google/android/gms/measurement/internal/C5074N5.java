package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC4893s0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.N5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5074N5 extends AbstractC5201f2 {

    /* JADX INFO: renamed from: c */
    private Handler f21985c;

    /* JADX INFO: renamed from: d */
    private boolean f21986d;

    /* JADX INFO: renamed from: e */
    protected final C5067M5 f21987e;

    /* JADX INFO: renamed from: f */
    protected final C5060L5 f21988f;

    /* JADX INFO: renamed from: g */
    protected final C5037I5 f21989g;

    C5074N5(C5140X2 c5140x2) {
        super(c5140x2);
        this.f21986d = true;
        this.f21987e = new C5067M5(this);
        this.f21988f = new C5060L5(this);
        this.f21989g = new C5037I5(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void m25301q() {
        mo25160h();
        if (this.f21985c == null) {
            this.f21985c = new HandlerC4893s0(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC5201f2
    /* JADX INFO: renamed from: m */
    protected final boolean mo25197m() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    final void m25299o(boolean z8) {
        mo25160h();
        this.f21986d = z8;
    }

    /* JADX INFO: renamed from: p */
    final boolean m25300p() {
        mo25160h();
        return this.f21986d;
    }

    /* JADX INFO: renamed from: r */
    final /* synthetic */ void m25302r(long j8) {
        mo25160h();
        m25301q();
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.mo25154a().m25595w().m25571b("Activity resumed, time", Long.valueOf(j8));
        if (c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22292V0)) {
            if (c5140x2.m25422w().m25542N() || this.f21986d) {
                this.f21988f.m25272a(j8);
            }
        } else if (c5140x2.m25422w().m25542N() || c5140x2.m25423x().f21839t.m26070a()) {
            this.f21988f.m25272a(j8);
        }
        this.f21989g.m25265a();
        C5067M5 c5067m5 = this.f21987e;
        C5074N5 c5074n5 = c5067m5.f21973a;
        c5074n5.mo25160h();
        if (c5074n5.f21719a.m25411g()) {
            c5067m5.m25296b(c5074n5.f21719a.mo25158f().mo23442a(), false);
        }
    }

    /* JADX INFO: renamed from: s */
    final /* synthetic */ void m25303s(long j8) {
        mo25160h();
        m25301q();
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.mo25154a().m25595w().m25571b("Activity paused, time", Long.valueOf(j8));
        this.f21989g.m25266b(j8);
        if (c5140x2.m25422w().m25542N()) {
            this.f21988f.m25273b(j8);
        }
    }

    /* JADX INFO: renamed from: t */
    final /* synthetic */ Handler m25304t() {
        return this.f21985c;
    }
}
