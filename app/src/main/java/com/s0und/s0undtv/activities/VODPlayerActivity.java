package com.s0und.s0undtv.activities;

import android.animation.Animator;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.p245ui.DefaultTimeBar;
import androidx.media3.p245ui.InterfaceC3953F;
import androidx.media3.p245ui.PlayerControlView;
import androidx.preference.C4032f;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.activities.VODPlayerActivity;
import com.s0und.s0undtv.database.AppDatabase;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.joda.time.DateTime;
import org.joda.time.DateTimeConstants;
import org.joda.time.DateTimeZone;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.format.PeriodFormatterBuilder;
import p001A0.C0005c;
import p016B6.AbstractC0203a;
import p016B6.AbstractC0205c;
import p025C6.AbstractC0270a;
import p025C6.AbstractC0271b;
import p028D0.InterfaceC0299s;
import p034D6.C0357g;
import p034D6.C0358h;
import p034D6.C0359i;
import p034D6.C0362l;
import p034D6.C0363m;
import p055G0.C0627c;
import p055G0.C0628d;
import p064H0.AbstractC0808b;
import p064H0.InterfaceC0811c;
import p070H6.C0979u;
import p073I0.InterfaceC1037M;
import p079I6.C1155c;
import p079I6.C1173u;
import p082J0.C1199Q;
import p083J1.AbstractC1259x;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1622L;
import p115M6.AbstractC1638b;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p145Q0.C2034B;
import p145Q0.C2059a0;
import p145Q0.C2102y;
import p460x6.AbstractHandlerThreadC7798j;
import p460x6.C7790b;
import p460x6.C7799k;
import p460x6.HandlerThreadC7809u;
import p463y0.AbstractC7850H;
import p463y0.C7843A;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7851I;
import p463y0.C7859Q;
import p463y0.C7860S;
import p463y0.C7864W;
import p463y0.C7883r;
import p463y0.C7889x;
import p463y0.InterfaceC7852J;
import p469y6.C7933j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class VODPlayerActivity extends PlayerActivity implements PlayerControlView.InterfaceC3967m {

    /* JADX INFO: renamed from: A4 */
    Runnable f25316A4;

    /* JADX INFO: renamed from: B4 */
    HandlerThreadC7809u f25317B4;

    /* JADX INFO: renamed from: I4 */
    private long f25324I4;

    /* JADX INFO: renamed from: K4 */
    private Handler f25326K4;

    /* JADX INFO: renamed from: L4 */
    private Handler f25327L4;

    /* JADX INFO: renamed from: l4 */
    private ArrayList f25328l4;

    /* JADX INFO: renamed from: m4 */
    private int f25329m4;

    /* JADX INFO: renamed from: n4 */
    private boolean f25330n4;

    /* JADX INFO: renamed from: o4 */
    private String f25331o4;

    /* JADX INFO: renamed from: p4 */
    private boolean f25332p4;

    /* JADX INFO: renamed from: q4 */
    private C7933j f25333q4;

    /* JADX INFO: renamed from: r4 */
    private TextView f25334r4;

    /* JADX INFO: renamed from: s4 */
    private TextView f25335s4;

    /* JADX INFO: renamed from: t4 */
    private int f25336t4;

    /* JADX INFO: renamed from: u4 */
    private Handler f25337u4;

    /* JADX INFO: renamed from: v4 */
    private Button f25338v4;

    /* JADX INFO: renamed from: w4 */
    private Button f25339w4;

    /* JADX INFO: renamed from: x4 */
    private ArrayList f25340x4;

    /* JADX INFO: renamed from: y4 */
    private C0979u f25341y4;

    /* JADX INFO: renamed from: z4 */
    Runnable f25342z4;

    /* JADX INFO: renamed from: C4 */
    private boolean f25318C4 = false;

    /* JADX INFO: renamed from: D4 */
    private int f25319D4 = DateTimeConstants.MILLIS_PER_SECOND;

    /* JADX INFO: renamed from: E4 */
    private int f25320E4 = 50;

    /* JADX INFO: renamed from: F4 */
    private boolean f25321F4 = true;

    /* JADX INFO: renamed from: G4 */
    ArrayList f25322G4 = new ArrayList();

    /* JADX INFO: renamed from: H4 */
    private final HashSet f25323H4 = new HashSet();

    /* JADX INFO: renamed from: J4 */
    final int f25325J4 = 10;

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5755a implements InterfaceC3953F.a {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ DefaultTimeBar f25343n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ VODPlayerActivity f25344o;

        C5755a(VODPlayerActivity vODPlayerActivity, DefaultTimeBar defaultTimeBar) {
            this.f25343n = defaultTimeBar;
            this.f25344o = vODPlayerActivity;
        }

        @Override // androidx.media3.p245ui.InterfaceC3953F.a
        /* JADX INFO: renamed from: G */
        public void mo20030G(InterfaceC3953F interfaceC3953F, long j8) {
            this.f25344o.m28851O4(this.f25343n, j8);
        }

        @Override // androidx.media3.p245ui.InterfaceC3953F.a
        /* JADX INFO: renamed from: N */
        public void mo20031N(InterfaceC3953F interfaceC3953F, long j8) {
            this.f25344o.m28851O4(this.f25343n, j8);
        }

        @Override // androidx.media3.p245ui.InterfaceC3953F.a
        /* JADX INFO: renamed from: R */
        public void mo20032R(InterfaceC3953F interfaceC3953F, long j8, boolean z8) {
            this.f25344o.f25341y4.m4237f();
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5760f implements InterfaceC0811c {
        C5760f() {
        }

        /* JADX INFO: renamed from: q */
        public static /* synthetic */ void m28892q(C5760f c5760f) {
            if (VODPlayerActivity.this.m28709b3()) {
                VODPlayerActivity.this.m28740n1();
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void mo3558A(InterfaceC0811c.a aVar, int i8, long j8, long j9) {
            AbstractC0808b.m3751m(this, aVar, i8, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: B */
        public /* synthetic */ void mo3559B(InterfaceC0811c.a aVar, C7859Q c7859q) {
            AbstractC0808b.m3744i0(this, aVar, c7859q);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: C */
        public /* synthetic */ void mo3560C(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3774z(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: D */
        public /* synthetic */ void mo3561D(InterfaceC0811c.a aVar, String str) {
            AbstractC0808b.m3733d(this, aVar, str);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: E */
        public /* synthetic */ void mo3562E(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3750l0(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: F */
        public /* synthetic */ void mo3563F(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3703C(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: G */
        public /* synthetic */ void mo3564G(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3771w(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: H */
        public /* synthetic */ void mo3565H(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3732c0(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: I */
        public /* synthetic */ void mo3566I(InterfaceC0811c.a aVar, float f9) {
            AbstractC0808b.m3770v0(this, aVar, f9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: J */
        public /* synthetic */ void mo3567J(InterfaceC0811c.a aVar, C7889x c7889x, C0628d c0628d) {
            AbstractC0808b.m3739g(this, aVar, c7889x, c0628d);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: K */
        public /* synthetic */ void mo3568K(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3745j(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: L */
        public /* synthetic */ void mo3569L(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3702B(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo3570M(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b, int i8) {
            AbstractC0808b.m3712L(this, aVar, c2102y, c2034b, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: N */
        public /* synthetic */ void mo3571N(InterfaceC0811c.a aVar, int i8, int i9) {
            AbstractC0808b.m3740g0(this, aVar, i8, i9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: P */
        public /* synthetic */ void mo3574P(InterfaceC0811c.a aVar, InterfaceC1037M.c cVar) {
            AbstractC0808b.m3747k(this, aVar, cVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ void mo3575Q(InterfaceC0811c.a aVar, C7889x c7889x, C0628d c0628d) {
            AbstractC0808b.m3764s0(this, aVar, c7889x, c0628d);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: R */
        public /* synthetic */ void mo3576R(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3737f(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: S */
        public /* synthetic */ void mo3577S(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3773y(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: T */
        public /* synthetic */ void mo3578T(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            AbstractC0808b.m3722V(this, aVar, abstractC7850H);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: U */
        public void mo3579U(InterfaceC0811c.a aVar, int i8) {
            if (3 == i8) {
                if (VODPlayerActivity.this.m28691V2() && VODPlayerActivity.this.m28694W2()) {
                    VODPlayerActivity.this.f24990E.setVisibility(8);
                }
                if (VODPlayerActivity.this.m28709b3()) {
                    VODPlayerActivity.this.f25158l3 = new Handler();
                    VODPlayerActivity.this.f25158l3.postDelayed(new Runnable() { // from class: com.s0und.s0undtv.activities.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            VODPlayerActivity.C5760f.m28892q(this.f25358n);
                        }
                    }, 3000L);
                }
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: V */
        public /* synthetic */ void mo3580V(InterfaceC0811c.a aVar, long j8) {
            AbstractC0808b.m3741h(this, aVar, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: W */
        public /* synthetic */ void mo3581W(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3736e0(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: X */
        public /* synthetic */ void mo3582X(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3743i(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Y */
        public /* synthetic */ void mo3583Y(InterfaceC0811c.a aVar, C7860S c7860s) {
            AbstractC0808b.m3746j0(this, aVar, c7860s);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Z */
        public /* synthetic */ void mo3584Z(InterfaceC0811c.a aVar, long j8, int i8) {
            AbstractC0808b.m3762r0(this, aVar, j8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo3585a(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3713M(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: a0 */
        public /* synthetic */ void mo3586a0(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3742h0(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo3587b(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3708H(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo3589c(InterfaceC0811c.a aVar, C7883r c7883r) {
            AbstractC0808b.m3761r(this, aVar, c7883r);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: c0 */
        public /* synthetic */ void mo3590c0(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            AbstractC0808b.m3721U(this, aVar, abstractC7850H);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo3591d(InterfaceC0811c.a aVar, C7843A c7843a, int i8) {
            AbstractC0808b.m3714N(this, aVar, c7843a, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: d0 */
        public /* synthetic */ void mo3592d0(InterfaceC0811c.a aVar, InterfaceC7852J.b bVar) {
            AbstractC0808b.m3753n(this, aVar, bVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo3593e(InterfaceC0811c.a aVar, String str, long j8) {
            AbstractC0808b.m3752m0(this, aVar, str, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: e0 */
        public /* synthetic */ void mo3594e0(InterfaceC0811c.a aVar, C7864W c7864w) {
            AbstractC0808b.m3768u0(this, aVar, c7864w);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo3595f(InterfaceC0811c.a aVar, String str) {
            AbstractC0808b.m3756o0(this, aVar, str);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: f0 */
        public /* synthetic */ void mo3596f0(InterfaceC0811c.a aVar, int i8, int i9, int i10, float f9) {
            AbstractC0808b.m3766t0(this, aVar, i8, i9, i10, f9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void mo3597g(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3772x(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: g0 */
        public /* synthetic */ void mo3598g0(InterfaceC0811c.a aVar, int i8, boolean z8) {
            AbstractC0808b.m3763s(this, aVar, i8, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo3599h(InterfaceC0811c.a aVar, C7851I c7851i) {
            AbstractC0808b.m3718R(this, aVar, c7851i);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: h0 */
        public /* synthetic */ void mo3600h0(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3711K(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo3601i(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3725Y(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: i0 */
        public /* synthetic */ void mo3602i0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3707G(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo3603j(InterfaceC0811c.a aVar, InterfaceC1037M.c cVar) {
            AbstractC0808b.m3749l(this, aVar, cVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: j0 */
        public /* synthetic */ void mo3604j0(InterfaceC0811c.a aVar, C2034B c2034b) {
            AbstractC0808b.m3765t(this, aVar, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void mo3605k(InterfaceC0811c.a aVar, C7847E c7847e) {
            AbstractC0808b.m3716P(this, aVar, c7847e);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: k0 */
        public /* synthetic */ void mo3606k0(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3760q0(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: l */
        public /* synthetic */ void mo3607l(InterfaceC0811c.a aVar, boolean z8, int i8) {
            AbstractC0808b.m3717Q(this, aVar, z8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: l0 */
        public /* synthetic */ void mo3608l0(InterfaceC0811c.a aVar, C7845C c7845c) {
            AbstractC0808b.m3715O(this, aVar, c7845c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void mo3609m(InterfaceC7852J interfaceC7852J, InterfaceC0811c.b bVar) {
            AbstractC0808b.m3705E(this, interfaceC7852J, bVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: m0 */
        public /* synthetic */ void mo3610m0(InterfaceC0811c.a aVar, int i8, int i9, boolean z8) {
            AbstractC0808b.m3730b0(this, aVar, i8, i9, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void mo3611n(InterfaceC0811c.a aVar, int i8, long j8) {
            AbstractC0808b.m3704D(this, aVar, i8, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: n0 */
        public /* synthetic */ void mo3612n0(InterfaceC0811c.a aVar, boolean z8, int i8) {
            AbstractC0808b.m3724X(this, aVar, z8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void mo3613o(InterfaceC0811c.a aVar, String str, long j8, long j9) {
            AbstractC0808b.m3731c(this, aVar, str, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: o0 */
        public /* synthetic */ void mo3614o0(InterfaceC0811c.a aVar, String str, long j8) {
            AbstractC0808b.m3729b(this, aVar, str, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void mo3615p(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3709I(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: p0 */
        public /* synthetic */ void mo3616p0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3706F(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: q0 */
        public /* synthetic */ void mo3618q0(InterfaceC0811c.a aVar, List list) {
            AbstractC0808b.m3759q(this, aVar, list);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void mo3619r(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3758p0(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: r0 */
        public /* synthetic */ void mo3620r0(InterfaceC0811c.a aVar, C1199Q c1199q) {
            AbstractC0808b.m3769v(this, aVar, c1199q);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: s0 */
        public /* synthetic */ void mo3622s0(InterfaceC0811c.a aVar, InterfaceC7852J.e eVar, InterfaceC7852J.e eVar2, int i8) {
            AbstractC0808b.m3726Z(this, aVar, eVar, eVar2, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: t */
        public /* synthetic */ void mo3623t(InterfaceC0811c.a aVar, String str, long j8, long j9) {
            AbstractC0808b.m3754n0(this, aVar, str, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: t0 */
        public /* synthetic */ void mo3624t0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3738f0(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void mo3625u(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b, IOException iOException, boolean z8) {
            AbstractC0808b.m3710J(this, aVar, c2102y, c2034b, iOException, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: u0 */
        public /* synthetic */ void mo3626u0(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3767u(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void mo3627v(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3720T(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: v0 */
        public /* synthetic */ void mo3628v0(InterfaceC0811c.a aVar, int i8, long j8, long j9) {
            AbstractC0808b.m3755o(this, aVar, i8, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void mo3629w(InterfaceC0811c.a aVar, Object obj, long j8) {
            AbstractC0808b.m3728a0(this, aVar, obj, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: w0 */
        public /* synthetic */ void mo3630w0(InterfaceC0811c.a aVar, C0005c c0005c) {
            AbstractC0808b.m3757p(this, aVar, c0005c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void mo3631x(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3701A(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: x0 */
        public /* synthetic */ void mo3632x0(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3735e(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void mo3633y(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3734d0(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: y0 */
        public /* synthetic */ void mo3634y0(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3727a(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void mo3635z(InterfaceC0811c.a aVar, C2034B c2034b) {
            AbstractC0808b.m3748k0(this, aVar, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: z0 */
        public /* synthetic */ void mo3636z0(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3723W(this, aVar);
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5761g implements InterfaceC0811c {

        /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$g$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (VODPlayerActivity.this.f25203v.getVisibility() == 0) {
                    VODPlayerActivity vODPlayerActivity = VODPlayerActivity.this;
                    if (vODPlayerActivity.f25137h2) {
                        vODPlayerActivity.m28719f1();
                    }
                }
                if (VODPlayerActivity.this.f24995F.getVisibility() == 8) {
                    VODPlayerActivity vODPlayerActivity2 = VODPlayerActivity.this;
                    if (vODPlayerActivity2.f25147j2 && !vODPlayerActivity2.f25191s2) {
                        vODPlayerActivity2.m28692W0();
                        return;
                    }
                }
                if (VODPlayerActivity.this.f24995F.getVisibility() == 8) {
                    VODPlayerActivity vODPlayerActivity3 = VODPlayerActivity.this;
                    if (vODPlayerActivity3.f25147j2 && vODPlayerActivity3.f25191s2) {
                        vODPlayerActivity3.f25103a3.m28797c();
                    }
                }
            }
        }

        C5761g() {
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void mo3558A(InterfaceC0811c.a aVar, int i8, long j8, long j9) {
            AbstractC0808b.m3751m(this, aVar, i8, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: B */
        public /* synthetic */ void mo3559B(InterfaceC0811c.a aVar, C7859Q c7859q) {
            AbstractC0808b.m3744i0(this, aVar, c7859q);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: C */
        public /* synthetic */ void mo3560C(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3774z(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: D */
        public /* synthetic */ void mo3561D(InterfaceC0811c.a aVar, String str) {
            AbstractC0808b.m3733d(this, aVar, str);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: E */
        public /* synthetic */ void mo3562E(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3750l0(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: F */
        public /* synthetic */ void mo3563F(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3703C(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: G */
        public /* synthetic */ void mo3564G(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3771w(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: H */
        public /* synthetic */ void mo3565H(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3732c0(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: I */
        public /* synthetic */ void mo3566I(InterfaceC0811c.a aVar, float f9) {
            AbstractC0808b.m3770v0(this, aVar, f9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: J */
        public /* synthetic */ void mo3567J(InterfaceC0811c.a aVar, C7889x c7889x, C0628d c0628d) {
            AbstractC0808b.m3739g(this, aVar, c7889x, c0628d);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: K */
        public /* synthetic */ void mo3568K(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3745j(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: L */
        public /* synthetic */ void mo3569L(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3702B(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo3570M(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b, int i8) {
            AbstractC0808b.m3712L(this, aVar, c2102y, c2034b, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: N */
        public /* synthetic */ void mo3571N(InterfaceC0811c.a aVar, int i8, int i9) {
            AbstractC0808b.m3740g0(this, aVar, i8, i9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: P */
        public /* synthetic */ void mo3574P(InterfaceC0811c.a aVar, InterfaceC1037M.c cVar) {
            AbstractC0808b.m3747k(this, aVar, cVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ void mo3575Q(InterfaceC0811c.a aVar, C7889x c7889x, C0628d c0628d) {
            AbstractC0808b.m3764s0(this, aVar, c7889x, c0628d);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: R */
        public /* synthetic */ void mo3576R(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3737f(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: S */
        public /* synthetic */ void mo3577S(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3773y(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: T */
        public /* synthetic */ void mo3578T(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            AbstractC0808b.m3722V(this, aVar, abstractC7850H);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: U */
        public void mo3579U(InterfaceC0811c.a aVar, int i8) {
            VODPlayerActivity vODPlayerActivity;
            ExoPlayer exoPlayer;
            VODPlayerActivity.this.m28725h1(i8);
            if (VODPlayerActivity.this.f25330n4 && 4 == i8) {
                VODPlayerActivity.this.m28846J4();
                return;
            }
            if (VODPlayerActivity.this.f25330n4 && 3 == i8) {
                VODPlayerActivity.this.m28737l1();
                C0358h c0358hM1575k = VODPlayerActivity.this.m28762x2().m1575k();
                if (c0358hM1575k != null && c0358hM1575k.m1537m() != null && !c0358hM1575k.m1537m().equals(VODPlayerActivity.this.f25331o4)) {
                    VODPlayerActivity.this.f25331o4 = c0358hM1575k.m1537m();
                    VODPlayerActivity.this.m28853Q4(c0358hM1575k);
                }
            }
            if (3 == i8) {
                VODPlayerActivity vODPlayerActivity2 = VODPlayerActivity.this;
                if (vODPlayerActivity2.f25132g2) {
                    return;
                }
                vODPlayerActivity2.f25132g2 = true;
                vODPlayerActivity2.m28847K4();
                VODPlayerActivity.this.m28737l1();
                if (VODPlayerActivity.this.f25333q4 != null && (exoPlayer = (vODPlayerActivity = VODPlayerActivity.this).f25130g0) != null) {
                    exoPlayer.mo36779F(vODPlayerActivity.f25333q4.m37239k() * DateTimeConstants.MILLIS_PER_SECOND);
                }
                new Handler().postDelayed(new a(), 3000L);
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: V */
        public /* synthetic */ void mo3580V(InterfaceC0811c.a aVar, long j8) {
            AbstractC0808b.m3741h(this, aVar, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: W */
        public /* synthetic */ void mo3581W(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3736e0(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: X */
        public /* synthetic */ void mo3582X(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3743i(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Y */
        public /* synthetic */ void mo3583Y(InterfaceC0811c.a aVar, C7860S c7860s) {
            AbstractC0808b.m3746j0(this, aVar, c7860s);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: Z */
        public /* synthetic */ void mo3584Z(InterfaceC0811c.a aVar, long j8, int i8) {
            AbstractC0808b.m3762r0(this, aVar, j8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo3585a(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3713M(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: a0 */
        public /* synthetic */ void mo3586a0(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3742h0(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo3587b(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3708H(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo3589c(InterfaceC0811c.a aVar, C7883r c7883r) {
            AbstractC0808b.m3761r(this, aVar, c7883r);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: c0 */
        public /* synthetic */ void mo3590c0(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            AbstractC0808b.m3721U(this, aVar, abstractC7850H);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo3591d(InterfaceC0811c.a aVar, C7843A c7843a, int i8) {
            AbstractC0808b.m3714N(this, aVar, c7843a, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: d0 */
        public /* synthetic */ void mo3592d0(InterfaceC0811c.a aVar, InterfaceC7852J.b bVar) {
            AbstractC0808b.m3753n(this, aVar, bVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo3593e(InterfaceC0811c.a aVar, String str, long j8) {
            AbstractC0808b.m3752m0(this, aVar, str, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: e0 */
        public /* synthetic */ void mo3594e0(InterfaceC0811c.a aVar, C7864W c7864w) {
            AbstractC0808b.m3768u0(this, aVar, c7864w);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo3595f(InterfaceC0811c.a aVar, String str) {
            AbstractC0808b.m3756o0(this, aVar, str);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: f0 */
        public /* synthetic */ void mo3596f0(InterfaceC0811c.a aVar, int i8, int i9, int i10, float f9) {
            AbstractC0808b.m3766t0(this, aVar, i8, i9, i10, f9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void mo3597g(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3772x(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: g0 */
        public /* synthetic */ void mo3598g0(InterfaceC0811c.a aVar, int i8, boolean z8) {
            AbstractC0808b.m3763s(this, aVar, i8, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo3599h(InterfaceC0811c.a aVar, C7851I c7851i) {
            AbstractC0808b.m3718R(this, aVar, c7851i);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: h0 */
        public /* synthetic */ void mo3600h0(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3711K(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: i */
        public void mo3601i(InterfaceC0811c.a aVar, int i8) {
            if (i8 == 1) {
                VODPlayerActivity.this.f25321F4 = true;
                VODPlayerActivity.this.f25322G4 = new ArrayList();
                VODPlayerActivity.this.f25323H4.clear();
                if (VODPlayerActivity.this.m28762x2() == null || VODPlayerActivity.this.m28762x2().m1568d() == null) {
                    return;
                }
                VODPlayerActivity.this.m28762x2().m1568d().m36184O();
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: i0 */
        public void mo3602i0(InterfaceC0811c.a aVar, boolean z8) {
            if (z8) {
                VODPlayerActivity.this.m28725h1(3);
            } else {
                VODPlayerActivity.this.m28725h1(1);
            }
            AbstractC0808b.m3707G(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo3603j(InterfaceC0811c.a aVar, InterfaceC1037M.c cVar) {
            AbstractC0808b.m3749l(this, aVar, cVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: j0 */
        public void mo3604j0(InterfaceC0811c.a aVar, C2034B c2034b) {
            VODPlayerActivity.this.m28722g1(c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void mo3605k(InterfaceC0811c.a aVar, C7847E c7847e) {
            AbstractC0808b.m3716P(this, aVar, c7847e);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: k0 */
        public /* synthetic */ void mo3606k0(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3760q0(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: l */
        public void mo3607l(InterfaceC0811c.a aVar, boolean z8, int i8) {
            Log.d("VODPlayerActivity2", "onPlayWhenReadyChanged: " + z8);
            if (z8) {
                VODPlayerActivity.this.f25318C4 = false;
            } else {
                VODPlayerActivity.this.f25318C4 = true;
            }
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: l0 */
        public /* synthetic */ void mo3608l0(InterfaceC0811c.a aVar, C7845C c7845c) {
            AbstractC0808b.m3715O(this, aVar, c7845c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void mo3609m(InterfaceC7852J interfaceC7852J, InterfaceC0811c.b bVar) {
            AbstractC0808b.m3705E(this, interfaceC7852J, bVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: m0 */
        public /* synthetic */ void mo3610m0(InterfaceC0811c.a aVar, int i8, int i9, boolean z8) {
            AbstractC0808b.m3730b0(this, aVar, i8, i9, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void mo3611n(InterfaceC0811c.a aVar, int i8, long j8) {
            AbstractC0808b.m3704D(this, aVar, i8, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: n0 */
        public /* synthetic */ void mo3612n0(InterfaceC0811c.a aVar, boolean z8, int i8) {
            AbstractC0808b.m3724X(this, aVar, z8, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void mo3613o(InterfaceC0811c.a aVar, String str, long j8, long j9) {
            AbstractC0808b.m3731c(this, aVar, str, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: o0 */
        public /* synthetic */ void mo3614o0(InterfaceC0811c.a aVar, String str, long j8) {
            AbstractC0808b.m3729b(this, aVar, str, j8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void mo3615p(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b) {
            AbstractC0808b.m3709I(this, aVar, c2102y, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: p0 */
        public /* synthetic */ void mo3616p0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3706F(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: q0 */
        public /* synthetic */ void mo3618q0(InterfaceC0811c.a aVar, List list) {
            AbstractC0808b.m3759q(this, aVar, list);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void mo3619r(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3758p0(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: r0 */
        public /* synthetic */ void mo3620r0(InterfaceC0811c.a aVar, C1199Q c1199q) {
            AbstractC0808b.m3769v(this, aVar, c1199q);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: s0 */
        public /* synthetic */ void mo3622s0(InterfaceC0811c.a aVar, InterfaceC7852J.e eVar, InterfaceC7852J.e eVar2, int i8) {
            AbstractC0808b.m3726Z(this, aVar, eVar, eVar2, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: t */
        public /* synthetic */ void mo3623t(InterfaceC0811c.a aVar, String str, long j8, long j9) {
            AbstractC0808b.m3754n0(this, aVar, str, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: t0 */
        public /* synthetic */ void mo3624t0(InterfaceC0811c.a aVar, boolean z8) {
            AbstractC0808b.m3738f0(this, aVar, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void mo3625u(InterfaceC0811c.a aVar, C2102y c2102y, C2034B c2034b, IOException iOException, boolean z8) {
            AbstractC0808b.m3710J(this, aVar, c2102y, c2034b, iOException, z8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: u0 */
        public /* synthetic */ void mo3626u0(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3767u(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: v */
        public /* synthetic */ void mo3627v(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3720T(this, aVar, i8);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: v0 */
        public /* synthetic */ void mo3628v0(InterfaceC0811c.a aVar, int i8, long j8, long j9) {
            AbstractC0808b.m3755o(this, aVar, i8, j8, j9);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: w */
        public void mo3629w(InterfaceC0811c.a aVar, Object obj, long j8) {
            VODPlayerActivity.this.m28650H3();
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: w0 */
        public /* synthetic */ void mo3630w0(InterfaceC0811c.a aVar, C0005c c0005c) {
            AbstractC0808b.m3757p(this, aVar, c0005c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void mo3631x(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3701A(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: x0 */
        public /* synthetic */ void mo3632x0(InterfaceC0811c.a aVar, C0627c c0627c) {
            AbstractC0808b.m3735e(this, aVar, c0627c);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void mo3633y(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3734d0(this, aVar);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: y0 */
        public /* synthetic */ void mo3634y0(InterfaceC0811c.a aVar, Exception exc) {
            AbstractC0808b.m3727a(this, aVar, exc);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void mo3635z(InterfaceC0811c.a aVar, C2034B c2034b) {
            AbstractC0808b.m3748k0(this, aVar, c2034b);
        }

        @Override // p064H0.InterfaceC0811c
        /* JADX INFO: renamed from: z0 */
        public /* synthetic */ void mo3636z0(InterfaceC0811c.a aVar) {
            AbstractC0808b.m3723W(this, aVar);
        }
    }

    /* JADX INFO: renamed from: A4 */
    private void m28839A4() {
        if (this.f25130g0 == null) {
            return;
        }
        AbstractC1638b.m7719a(this.f25188s, "playback_speed");
        if (m28679R2()) {
            m28719f1();
        }
        if (m28718e3()) {
            m28702Z1();
        }
        if (m28697X2()) {
            m28701Z0();
        }
        if (m28724g3()) {
            m28708b2();
        }
        if (this.f25088X2.m28823h()) {
            this.f25088X2.mo28772a();
        }
        if (this.f25093Y2.m28823h()) {
            this.f25093Y2.mo28772a();
        }
        if (!m28700Y2()) {
            mo28696X1();
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.m20787H2(1);
        this.f25002G1.setLayoutManager(linearLayoutManager);
        C1155c c1155c = new C1155c(this.f25042O1, new C1155c.a() { // from class: v6.Y0
            @Override // p079I6.C1155c.a
            /* JADX INFO: renamed from: a */
            public final void mo5154a(C0357g c0357g) {
                VODPlayerActivity.m28857U3(this.f32724a, c0357g);
            }
        });
        this.f25007H1 = c1155c;
        this.f25002G1.setAdapter(c1155c);
        int iM5150Q = this.f25007H1.m5150Q(this.f25130g0.mo19382e().f34455a);
        this.f25002G1.mo18574F1(iM5150Q);
        new Handler().postDelayed(new PlayerActivity.RunnableC5717H(this.f25002G1, iM5150Q), this.f25109b4 + 50);
    }

    /* JADX INFO: renamed from: B4 */
    private void m28840B4() {
        final C0358h c0358hM1575k;
        if (this.f25130g0 == null || (c0358hM1575k = m28762x2().m1575k()) == null) {
            return;
        }
        C7933j c7933j = this.f25333q4;
        if (c7933j == null) {
            final C7933j c7933jM28738l3 = m28738l3();
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.g1
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    VODPlayerActivity.m28859W3(this.f32753a, c0358hM1575k, c7933jM28738l3);
                }
            });
            return;
        }
        c7933j.m37253y((int) (this.f25130g0.getCurrentPosition() / 1000));
        this.f25333q4.m37251w(new DateTime(DateTimeZone.UTC).toString());
        if (c0358hM1575k.m1533k() != null && this.f25333q4.m37233e() == null) {
            this.f25333q4.m37249u(c0358hM1575k.m1533k());
        }
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.h1
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                VODPlayerActivity.m28871i4(this.f32759a);
            }
        });
    }

    /* JADX INFO: renamed from: C4 */
    private void m28841C4() {
        try {
            ExoPlayer exoPlayer = this.f25130g0;
            if (exoPlayer != null && exoPlayer.isPlaying()) {
                float currentPosition = (this.f25130g0.getCurrentPosition() / 1000.0f) + m28842E4();
                ArrayList arrayList = new ArrayList();
                if (this.f25322G4.size() == 0) {
                    return;
                }
                ArrayList arrayList2 = this.f25322G4;
                int size = arrayList2.size();
                int i8 = 0;
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList2.get(i9);
                    i9++;
                    C7799k c7799k = (C7799k) obj;
                    if (c7799k.m36310h() < currentPosition) {
                        if (!this.f25142i2) {
                            m28762x2().m1568d().m36186Q(c7799k);
                            this.f24995F.mo18583w1(m28762x2().m1568d().mo5153m() - 1);
                        }
                        arrayList.add(c7799k);
                    }
                }
                int size2 = arrayList.size();
                while (i8 < size2) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    this.f25322G4.remove((C7799k) obj2);
                }
            }
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: E4 */
    private long m28842E4() {
        if (!this.f25330n4 || m28762x2().m1575k() == null) {
            return 0L;
        }
        return m28762x2().m1575k().m1539n();
    }

    /* JADX INFO: renamed from: F4 */
    private String m28843F4(int i8) {
        return new PeriodFormatterBuilder().printZeroAlways().minimumPrintedDigits(2).appendHours().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendMinutes().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendSeconds().toFormatter().print(new Period(0, 0, 0, i8).normalizedStandard(PeriodType.time()));
    }

    /* JADX INFO: renamed from: H4 */
    private void m28844H4() {
        Message messageObtain = Message.obtain();
        messageObtain.arg1 = 4;
        this.f25317B4.m36258f().sendMessage(messageObtain);
    }

    /* JADX INFO: renamed from: I4 */
    private void m28845I4() {
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.f1
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                VODPlayerActivity.m28868f4(this.f32749a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J4 */
    public void m28846J4() {
        ArrayList arrayList = this.f25328l4;
        if (arrayList == null) {
            return;
        }
        int i8 = this.f25329m4 + 1;
        this.f25329m4 = i8;
        if (i8 >= arrayList.size()) {
            finish();
            return;
        }
        C0358h c0358h = (C0358h) this.f25328l4.get(this.f25329m4);
        c0358h.m1548r0(null);
        m28762x2().m1584t(c0358h);
        mo28656J3(m28762x2(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K4 */
    public void m28847K4() {
        this.f25324I4 = this.f25130g0.getDuration() / 200;
    }

    /* JADX INFO: renamed from: L4 */
    private void m28848L4() {
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: v6.e1
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                VODPlayerActivity.m28855S3(this.f32744a);
            }
        });
    }

    /* JADX INFO: renamed from: M4 */
    private void m28849M4() {
        try {
            this.f25328l4 = (ArrayList) getIntent().getSerializableExtra("clip_playlist");
        } catch (Exception unused) {
            this.f25328l4 = null;
        }
        ArrayList arrayList = this.f25328l4;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f25330n4 = true;
        int intExtra = getIntent().getIntExtra("clip_index", 0);
        this.f25329m4 = intExtra;
        if (intExtra < 0 || intExtra >= this.f25328l4.size()) {
            this.f25329m4 = 0;
        }
        m28762x2().m1584t((C0358h) this.f25328l4.get(this.f25329m4));
        this.f25338v4.setVisibility(8);
        this.f25339w4.setVisibility(8);
    }

    /* JADX INFO: renamed from: N4 */
    private void m28850N4() {
        PlayerControlView playerControlView = this.f25120e0;
        View viewFindViewById = playerControlView.findViewById(AbstractC1259x.f5004K);
        View viewFindViewById2 = playerControlView.findViewById(AbstractC1259x.f5032q);
        this.f25341y4 = new C0979u(this, playerControlView.findViewById(AbstractC5842n.f25911o2), findViewById(AbstractC5842n.f25915p2));
        final DefaultTimeBar defaultTimeBar = (DefaultTimeBar) playerControlView.findViewById(AbstractC1259x.f5001H);
        if (defaultTimeBar != null) {
            defaultTimeBar.mo20018a(new C5755a(this, defaultTimeBar));
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: v6.Q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VODPlayerActivity.m28863a4(this.f32702n, defaultTimeBar, view);
            }
        });
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: v6.Z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VODPlayerActivity.m28858V3(this.f32726n, defaultTimeBar, view);
            }
        });
        this.f25339w4.setOnClickListener(new View.OnClickListener() { // from class: v6.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VODPlayerActivity.m28869g4(this.f32729n, view);
            }
        });
        this.f25339w4.setOnKeyListener(new View.OnKeyListener() { // from class: v6.b1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i8, KeyEvent keyEvent) {
                return VODPlayerActivity.m28870h4(view, i8, keyEvent);
            }
        });
        this.f25339w4.setOnLongClickListener(new View.OnLongClickListener() { // from class: v6.c1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return VODPlayerActivity.m28867e4(this.f32735n, view);
            }
        });
        this.f25338v4.setOnClickListener(new View.OnClickListener() { // from class: v6.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VODPlayerActivity.m28862Z3(this.f32740n, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O4 */
    public void m28851O4(View view, long j8) {
        ExoPlayer exoPlayer = this.f25130g0;
        if (exoPlayer != null) {
            this.f25341y4.m4242r(j8, exoPlayer.getDuration(), view);
        }
    }

    /* JADX INFO: renamed from: P4 */
    private void m28852P4(View view) {
        if (view == null) {
            return;
        }
        m28851O4(view, this.f25130g0.getCurrentPosition());
        this.f25341y4.m4238g(1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q4 */
    public void m28853Q4(C0358h c0358h) {
        m28854R4();
        if (!this.f25161m2 || c0358h == null || c0358h.m1521e() == 0) {
            return;
        }
        this.f25332p4 = true;
        mo28672P1(m28762x2(), false);
        this.f25332p4 = false;
    }

    /* JADX INFO: renamed from: R4 */
    private void m28854R4() {
        Handler handler = this.f25326K4;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.f25327L4;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        HandlerThreadC7809u handlerThreadC7809u = this.f25317B4;
        if (handlerThreadC7809u != null) {
            handlerThreadC7809u.mo36176C();
        }
        this.f25321F4 = true;
        this.f25322G4 = new ArrayList();
        this.f25323H4.clear();
        if (m28762x2() == null || m28762x2().m1568d() == null) {
            return;
        }
        m28762x2().m1568d().m36184O();
    }

    /* JADX INFO: renamed from: S3 */
    public static /* synthetic */ void m28855S3(final VODPlayerActivity vODPlayerActivity) {
        if (vODPlayerActivity.m28762x2().m1575k() != null) {
            try {
                C0358h c0358hM1575k = vODPlayerActivity.m28762x2().m1575k();
                AbstractC1642e.m7755d("vod_id", c0358hM1575k.m1521e() + "");
                vODPlayerActivity.f25340x4 = AbstractC0205c.f654a.m757d(AbstractC0203a.m751g(vODPlayerActivity.f25188s, c0358hM1575k.m1521e()));
                final String str = vODPlayerActivity.getString(AbstractC5844p.f26084a) + " (" + vODPlayerActivity.f25340x4.size() + ")";
                AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: v6.W0
                    @Override // p102L2.AbstractC1541a.d
                    /* JADX INFO: renamed from: a */
                    public final void mo95a() {
                        this.f32719a.f25338v4.setText(str);
                    }
                });
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
    }

    /* JADX INFO: renamed from: T3 */
    public static /* synthetic */ void m28856T3(VODPlayerActivity vODPlayerActivity) {
        if (!vODPlayerActivity.f25318C4) {
            vODPlayerActivity.m28885w4();
        }
        Handler handler = vODPlayerActivity.f25326K4;
        if (handler != null) {
            handler.postDelayed(vODPlayerActivity.f25342z4, vODPlayerActivity.f25319D4);
        }
    }

    /* JADX INFO: renamed from: U3 */
    public static /* synthetic */ void m28857U3(VODPlayerActivity vODPlayerActivity, C0357g c0357g) {
        vODPlayerActivity.f25130g0.mo36787h(c0357g.m1469b());
        vODPlayerActivity.f25339w4.setText(c0357g.m1468a());
        vODPlayerActivity.mo28696X1();
    }

    /* JADX INFO: renamed from: V3 */
    public static /* synthetic */ void m28858V3(VODPlayerActivity vODPlayerActivity, DefaultTimeBar defaultTimeBar, View view) {
        ExoPlayer exoPlayer = vODPlayerActivity.f25130g0;
        if (exoPlayer != null) {
            exoPlayer.mo36779F(exoPlayer.getCurrentPosition() + vODPlayerActivity.f25324I4);
            vODPlayerActivity.m28852P4(defaultTimeBar);
        }
    }

    /* JADX INFO: renamed from: W3 */
    public static /* synthetic */ void m28859W3(VODPlayerActivity vODPlayerActivity, C0358h c0358h, C7933j c7933j) {
        C7933j c7933jMo37256b = AppDatabase.m28918c0(vODPlayerActivity.f25188s).mo28920b0().mo37256b(c0358h.m1521e());
        vODPlayerActivity.f25333q4 = c7933jMo37256b;
        if (c7933jMo37256b == null) {
            AppDatabase.m28918c0(vODPlayerActivity.f25188s).mo28920b0().mo37260f(c7933j);
        }
    }

    /* JADX INFO: renamed from: Y3 */
    public static /* synthetic */ void m28861Y3(VODPlayerActivity vODPlayerActivity) {
        if (!vODPlayerActivity.f25318C4) {
            vODPlayerActivity.m28841C4();
        }
        Handler handler = vODPlayerActivity.f25327L4;
        if (handler != null) {
            handler.postDelayed(vODPlayerActivity.f25316A4, vODPlayerActivity.f25320E4);
        }
    }

    /* JADX INFO: renamed from: Z3 */
    public static /* synthetic */ void m28862Z3(final VODPlayerActivity vODPlayerActivity, View view) {
        ArrayList arrayList = vODPlayerActivity.f25340x4;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: v6.S0
            @Override // java.lang.Runnable
            public final void run() {
                this.f32710n.m28655J2();
            }
        }, 10L);
        vODPlayerActivity.m28886z4();
    }

    /* JADX INFO: renamed from: a4 */
    public static /* synthetic */ void m28863a4(VODPlayerActivity vODPlayerActivity, DefaultTimeBar defaultTimeBar, View view) {
        ExoPlayer exoPlayer = vODPlayerActivity.f25130g0;
        if (exoPlayer != null) {
            exoPlayer.mo36779F(exoPlayer.getCurrentPosition() - vODPlayerActivity.f25324I4);
            vODPlayerActivity.m28852P4(defaultTimeBar);
        }
    }

    /* JADX INFO: renamed from: b4 */
    public static /* synthetic */ void m28864b4(VODPlayerActivity vODPlayerActivity, long j8) {
        vODPlayerActivity.m28655J2();
        vODPlayerActivity.mo28705a2();
        vODPlayerActivity.f25130g0.mo36779F(j8);
    }

    /* JADX INFO: renamed from: d4 */
    public static /* synthetic */ void m28866d4(VODPlayerActivity vODPlayerActivity, int i8) {
        vODPlayerActivity.f25336t4 = 0;
        vODPlayerActivity.m28890x4(i8);
        vODPlayerActivity.f25341y4.m4237f();
    }

    /* JADX INFO: renamed from: e4 */
    public static /* synthetic */ boolean m28867e4(VODPlayerActivity vODPlayerActivity, View view) {
        ExoPlayer exoPlayer = vODPlayerActivity.f25130g0;
        if (exoPlayer == null) {
            return false;
        }
        exoPlayer.mo36787h(1.0f);
        vODPlayerActivity.f25339w4.setText("1x");
        return true;
    }

    /* JADX INFO: renamed from: f4 */
    public static /* synthetic */ void m28868f4(VODPlayerActivity vODPlayerActivity) {
        if (vODPlayerActivity.m28762x2().m1575k() == null) {
            return;
        }
        vODPlayerActivity.f25333q4 = AppDatabase.m28918c0(vODPlayerActivity.f25188s).mo28920b0().mo37256b(vODPlayerActivity.m28762x2().m1575k().m1521e());
    }

    /* JADX INFO: renamed from: g4 */
    public static /* synthetic */ void m28869g4(final VODPlayerActivity vODPlayerActivity, View view) {
        if (vODPlayerActivity.f25130g0 == null || vODPlayerActivity.f25115d0 == null) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: v6.T0
            @Override // java.lang.Runnable
            public final void run() {
                this.f32712n.m28655J2();
            }
        }, 10L);
        vODPlayerActivity.m28839A4();
    }

    /* JADX INFO: renamed from: h4 */
    public static /* synthetic */ boolean m28870h4(View view, int i8, KeyEvent keyEvent) {
        return i8 == 23 && keyEvent.isLongPress();
    }

    /* JADX INFO: renamed from: i4 */
    public static /* synthetic */ void m28871i4(VODPlayerActivity vODPlayerActivity) {
        vODPlayerActivity.m28889S4();
        AppDatabase.m28918c0(vODPlayerActivity.f25188s).mo28920b0().mo37257c(vODPlayerActivity.f25333q4);
    }

    /* JADX INFO: renamed from: w4 */
    private void m28885w4() {
        try {
            ExoPlayer exoPlayer = this.f25130g0;
            if (exoPlayer != null && exoPlayer.isPlaying()) {
                long currentPosition = (this.f25130g0.getCurrentPosition() / 1000) + m28842E4();
                if (!this.f25321F4 && this.f25317B4.m36453E()) {
                    if (this.f25322G4.size() == 0) {
                        m28844H4();
                        return;
                    }
                    ArrayList arrayList = this.f25322G4;
                    if (((C7799k) arrayList.get(arrayList.size() - 1)).m36310h() - currentPosition < 10.0d) {
                        m28844H4();
                        return;
                    }
                    return;
                }
                Message messageObtain = Message.obtain();
                messageObtain.arg1 = 3;
                messageObtain.obj = Long.valueOf(currentPosition);
                this.f25317B4.m36258f().sendMessage(messageObtain);
                this.f25321F4 = false;
            }
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: z4 */
    private void m28886z4() {
        if (this.f25130g0 == null) {
            return;
        }
        AbstractC1638b.m7719a(this.f25188s, "vod_chapters");
        if (m28679R2()) {
            m28719f1();
        }
        if (m28718e3()) {
            m28702Z1();
        }
        if (m28697X2()) {
            m28701Z0();
        }
        if (m28724g3()) {
            m28708b2();
        }
        if (m28700Y2()) {
            mo28696X1();
        }
        if (this.f25088X2.m28823h()) {
            this.f25088X2.mo28772a();
        }
        if (this.f25093Y2.m28823h()) {
            this.f25093Y2.mo28772a();
        }
        if (!m28721f3()) {
            mo28705a2();
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.m20787H2(1);
        this.f25017J1.setLayoutManager(linearLayoutManager);
        C1173u c1173u = new C1173u(this.f25188s, this.f25340x4, new C1173u.a() { // from class: v6.X0
            @Override // p079I6.C1173u.a
            /* JADX INFO: renamed from: a */
            public final void mo5213a(long j8) {
                VODPlayerActivity.m28864b4(this.f32722a, j8);
            }
        });
        this.f25022K1 = c1173u;
        this.f25017J1.setAdapter(c1173u);
        int iM28888G4 = m28888G4();
        if (iM28888G4 != -1) {
            this.f25017J1.mo18574F1(iM28888G4);
        }
        new Handler().postDelayed(new PlayerActivity.RunnableC5717H(this.f25017J1, iM28888G4), this.f25109b4 + 50);
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: C3 */
    void mo28637C3(String str) {
        C7933j c7933j = new C7933j();
        this.f25333q4 = c7933j;
        c7933j.m37245q(Long.parseLong(str));
        m28889S4();
    }

    /* JADX INFO: renamed from: D4 */
    InterfaceC0811c m28887D4() {
        return new C5761g();
    }

    /* JADX INFO: renamed from: G4 */
    int m28888G4() {
        ExoPlayer exoPlayer;
        if (this.f25340x4 == null || (exoPlayer = this.f25130g0) == null) {
            return -1;
        }
        long currentPosition = exoPlayer.getCurrentPosition();
        ArrayList arrayList = this.f25340x4;
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            C0363m c0363m = (C0363m) obj;
            int i10 = i8 + 1;
            C0363m c0363m2 = this.f25340x4.size() <= i10 ? null : (C0363m) this.f25340x4.get(i10);
            if ((c0363m.m1617d() <= currentPosition && c0363m2 != null && c0363m2.m1617d() > currentPosition) || (c0363m.m1617d() <= currentPosition && c0363m2 == null)) {
                return i8;
            }
            i8 = i10;
        }
        return -1;
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: I3 */
    void mo28653I3(C0359i c0359i) {
        if (!this.f25330n4) {
            super.mo28653I3(c0359i);
            return;
        }
        try {
            C0358h c0358hM1575k = c0359i.m1575k();
            if (c0358hM1575k != null && !c0358hM1575k.m1502Q().isEmpty()) {
                String strM1613b = ((C0362l) c0358hM1575k.m1502Q().get(0)).m1613b();
                InterfaceC0299s interfaceC0299sM7626b = AbstractC1622L.m7626b("S0undTV", new HashMap());
                C2059a0 c2059a0Mo9681d = new C2059a0.b(interfaceC0299sM7626b).mo9681d(new C7843A.c().m36604f(Uri.parse(strM1613b)).m36599a());
                if (c0359i.m1572h() != null) {
                    c0359i.m1572h().mo19129m(c2059a0Mo9681d);
                    c0359i.m1572h().mo19375a();
                    c0359i.m1572h().mo36786g();
                    return;
                }
                return;
            }
            if (c0359i.m1573i() != null) {
                c0359i.m1573i().setCustomErrorMessage(getString(AbstractC5844p.f26149q0));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: J3 */
    void mo28656J3(C0359i c0359i, boolean z8) {
        if (c0359i.m1575k() == null && this.f25333q4 != null) {
            C0358h c0358h = new C0358h();
            c0358h.m1514a0(this.f25333q4.m37229a() + "");
            c0358h.m1524f0(this.f25333q4.m37232d());
            c0358h.m1520d0(AbstractC1641d.b.VOD);
            c0359i.m1584t(c0358h);
        }
        if (!this.f25330n4 && this.f25341y4 != null && c0359i.m1575k() != null) {
            this.f25341y4.m4239i(c0359i.m1575k().m1521e());
        }
        this.f25097Z1 = AbstractC1641d.g.VOD;
        super.mo28656J3(c0359i, z8);
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: M2 */
    void mo28666M2() {
        super.mo28666M2();
        this.f25125f0 = true;
        this.f25120e0.setPlayer(this.f25130g0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: P1 */
    public void mo28672P1(C0359i c0359i, boolean z8) {
        if (c0359i == null) {
            return;
        }
        if ((!this.f25330n4 || this.f25332p4) && c0359i.m1576l() != C0359i.b.MULTIVIEW) {
            C7790b c7790b = new C7790b(this.f25188s, this.f25067T1.m1439c(), this.f25053Q2[1], null);
            c0359i.m1578n(c7790b);
            this.f24995F.setAdapter(c7790b);
            C0358h c0358hM1575k = c0359i.m1575k();
            m28704a1();
            HandlerThreadC7809u handlerThreadC7809uM36287E = new AbstractHandlerThreadC7798j.b().m36295u(this.f25188s).m36299y(AbstractHandlerThreadC7798j.c.VOD).m36292r(c0358hM1575k.m1533k()).m36291q(c0358hM1575k.m1561y()).m36298x(this.f25154k4).m36297w(this.f25067T1.m1440d()).m36296v(this.f25067T1.m1438b()).m36294t(this.f25131g1).m36293s(0).m36283A(this.f24998F2).m36286D(c0358hM1575k.m1521e()).m36285C(this.f25003G2).m36284B(this.f25180q1).m36287E();
            this.f25317B4 = handlerThreadC7809uM36287E;
            c0359i.m1579o(handlerThreadC7809uM36287E);
            this.f25326K4 = new Handler();
            this.f25342z4 = new Runnable() { // from class: v6.U0
                @Override // java.lang.Runnable
                public final void run() {
                    VODPlayerActivity.m28856T3(this.f32715n);
                }
            };
            this.f25327L4 = new Handler();
            this.f25316A4 = new Runnable() { // from class: v6.V0
                @Override // java.lang.Runnable
                public final void run() {
                    VODPlayerActivity.m28861Y3(this.f32717n);
                }
            };
            this.f25326K4.post(this.f25342z4);
            this.f25327L4.post(this.f25316A4);
        }
    }

    /* JADX INFO: renamed from: S4 */
    void m28889S4() {
        C5675j c5675jM1131C;
        C7933j c7933j = this.f25333q4;
        if (c7933j == null || (c5675jM1131C = AbstractC0270a.m1131C(this.f25188s, c7933j.m37229a())) == null || c5675jM1131C.size() <= 0) {
            return;
        }
        try {
            C5654f c5654fM28318C = c5675jM1131C.m28318C("data");
            if (c5654fM28318C != null && c5654fM28318C.size() != 0) {
                ArrayList arrayListM1171m = AbstractC0271b.m1171m(c5654fM28318C, AbstractC1641d.n.VOD_HISTORY, this.f25333q4.m37238j());
                if (arrayListM1171m.size() == 0) {
                    return;
                }
                C0358h c0358h = (C0358h) arrayListM1171m.get(0);
                if (c0358h.m1523f() != null) {
                    this.f25333q4.m37227B(c0358h.m1523f());
                }
                if (c0358h.m1476D() != null) {
                    this.f25333q4.m37254z(c0358h.m1476D());
                }
                if (c0358h.m1494M() > 0) {
                    this.f25333q4.m37228C(c0358h.m1494M());
                }
                if (c0358h.m1517c() != null) {
                    this.f25333q4.m37252x(c0358h.m1517c());
                }
                if (c0358h.m1531j() != null) {
                    this.f25333q4.m37248t(c0358h.m1531j());
                }
                if (c0358h.m1488J() != null) {
                    this.f25333q4.m37226A(c0358h.m1488J());
                }
                if (c0358h.m1561y() > 0) {
                    this.f25333q4.m37247s(c0358h.m1561y());
                }
                if (c0358h.m1551t() != null) {
                    this.f25333q4.m37246r(c0358h.m1551t());
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: U0 */
    protected void mo28686U0(C7799k c7799k) {
        super.mo28686U0(c7799k);
        String strM36309g = c7799k.m36309g();
        if (strM36309g == null || strM36309g.isEmpty() || this.f25323H4.add(strM36309g)) {
            this.f25322G4.add(c7799k);
        }
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: X1 */
    protected void mo28696X1() {
        if (m28700Y2()) {
            this.f25012I1.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5757c());
        } else {
            this.f25012I1.animate().alpha(1.0f).setDuration(this.f25109b4).setListener(new C5756b());
        }
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: a2 */
    protected void mo28705a2() {
        if (m28721f3()) {
            this.f25027L1.animate().alpha(0.0f).setDuration(this.f25109b4).setListener(new C5759e());
        } else {
            this.f25027L1.animate().alpha(1.0f).setDuration(this.f25109b4).setListener(new C5758d());
        }
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: e1 */
    void mo28716e1() {
        super.mo28716e1();
        Handler handler = this.f25326K4;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f25326K4 = null;
        }
        Handler handler2 = this.f25327L4;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f25327L4 = null;
        }
        Handler handler3 = this.f25337u4;
        if (handler3 != null) {
            handler3.removeCallbacksAndMessages(null);
            this.f25337u4 = null;
        }
        C0979u c0979u = this.f25341y4;
        if (c0979u != null) {
            c0979u.m4240o();
        }
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: e2 */
    void mo28717e2(String str) {
        long currentPosition = this.f25130g0.getCurrentPosition();
        super.mo28717e2(str);
        this.f25130g0.mo36779F(currentPosition);
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: g2 */
    void mo28723g2(final int i8) {
        try {
            if (m28703Z2()) {
                return;
            }
            Handler handler = this.f25337u4;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            int currentPosition = 0;
            if (i8 == 21) {
                if (this.f25334r4.getVisibility() == 8) {
                    this.f25334r4.setVisibility(0);
                }
                if (this.f25335s4.getVisibility() == 0) {
                    this.f25335s4.setVisibility(8);
                    this.f25336t4 = 0;
                }
                this.f25336t4 += 10;
                ExoPlayer exoPlayer = this.f25130g0;
                if (exoPlayer != null) {
                    exoPlayer.mo36779F(exoPlayer.getCurrentPosition() - 10000);
                    StringBuilder sb = new StringBuilder();
                    sb.append("-");
                    sb.append(this.f25336t4);
                    sb.append("s (");
                    sb.append(m28843F4(((int) this.f25130g0.getCurrentPosition()) < 0 ? 0 : (int) this.f25130g0.getCurrentPosition()));
                    sb.append(") ");
                    sb.append(new String(Character.toChars(9194)));
                    this.f25334r4.setText(sb.toString());
                    this.f25341y4.m4241p(this.f25130g0.getCurrentPosition());
                }
            }
            if (i8 == 22) {
                if (this.f25335s4.getVisibility() == 8) {
                    this.f25335s4.setVisibility(0);
                }
                if (this.f25334r4.getVisibility() == 0) {
                    this.f25334r4.setVisibility(8);
                    this.f25336t4 = 0;
                }
                this.f25336t4 += 10;
                ExoPlayer exoPlayer2 = this.f25130g0;
                if (exoPlayer2 != null) {
                    exoPlayer2.mo36779F(exoPlayer2.getCurrentPosition() + 10000);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(new String(Character.toChars(9193)));
                    sb2.append(" ");
                    sb2.append(this.f25336t4);
                    sb2.append("s (");
                    if (((int) this.f25130g0.getCurrentPosition()) >= 0) {
                        currentPosition = (int) this.f25130g0.getCurrentPosition();
                    }
                    sb2.append(m28843F4(currentPosition));
                    sb2.append(")");
                    this.f25335s4.setText(sb2.toString());
                    this.f25341y4.m4241p(this.f25130g0.getCurrentPosition());
                }
            }
            Handler handler2 = new Handler();
            this.f25337u4 = handler2;
            handler2.postDelayed(new Runnable() { // from class: v6.R0
                @Override // java.lang.Runnable
                public final void run() {
                    VODPlayerActivity.m28866d4(this.f32704n, i8);
                }
            }, 1000L);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: i3 */
    void mo28730i3() {
        super.mo28730i3();
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
        if (sharedPreferencesM20542c != null) {
            this.f25176p2 = AbstractC1641d.q.values()[Integer.parseInt(sharedPreferencesM20542c.getString("prefs_VOD_video_quality_v3", "0"))];
            this.f25028L2 = sharedPreferencesM20542c.getBoolean("pref_dev_use_vod_token", false);
            this.f25033M2 = sharedPreferencesM20542c.getBoolean("pref_dev_show_errors", false);
        }
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: j2 */
    void mo28732j2() {
        m28762x2().m1577m(m28887D4());
        m28765y2().m1577m(m28891y4());
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity
    /* JADX INFO: renamed from: m3 */
    protected void mo28739m3(C7799k c7799k) {
        super.mo28739m3(c7799k);
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f25144i4 = false;
        this.f25334r4 = (TextView) findViewById(AbstractC5842n.f25927s2);
        this.f25335s4 = (TextView) findViewById(AbstractC5842n.f25907n2);
        this.f25339w4 = (Button) this.f25120e0.findViewById(AbstractC5842n.f25874f1);
        this.f25338v4 = (Button) this.f25120e0.findViewById(AbstractC5842n.f25783D);
        m28849M4();
        m28850N4();
    }

    @Override // android.app.Activity
    public void onLocalVoiceInteractionStarted() {
        super.onLocalVoiceInteractionStarted();
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity, android.app.Activity
    protected void onStart() {
        if (!this.f25330n4) {
            m28845I4();
            m28848L4();
            if (m28762x2().m1575k() != null) {
                this.f25341y4.m4239i(m28762x2().m1575k().m1521e());
            }
        }
        super.onStart();
    }

    @Override // com.s0und.s0undtv.activities.PlayerActivity, android.app.Activity
    protected void onStop() {
        this.f25132g2 = false;
        if (!this.f25330n4) {
            m28840B4();
        }
        super.onStop();
    }

    /* JADX INFO: renamed from: x4 */
    void m28890x4(int i8) {
        TextView textView = i8 == 21 ? this.f25334r4 : this.f25335s4;
        if (textView.getVisibility() == 0) {
            textView.animate().alpha(0.0f).setDuration(250L).setListener(new C5762h(this, textView));
        }
    }

    /* JADX INFO: renamed from: y4 */
    InterfaceC0811c m28891y4() {
        return new C5760f();
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5756b implements Animator.AnimatorListener {
        C5756b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            VODPlayerActivity.this.f25012I1.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5757c implements Animator.AnimatorListener {
        C5757c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            VODPlayerActivity.this.f25012I1.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5758d implements Animator.AnimatorListener {
        C5758d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            VODPlayerActivity.this.f25027L1.setVisibility(0);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5759e implements Animator.AnimatorListener {
        C5759e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            VODPlayerActivity.this.f25027L1.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.VODPlayerActivity$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5762h implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TextView f25352a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ VODPlayerActivity f25353b;

        C5762h(VODPlayerActivity vODPlayerActivity, TextView textView) {
            this.f25352a = textView;
            this.f25353b = vODPlayerActivity;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f25352a.setVisibility(8);
            this.f25352a.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    @Override // androidx.media3.p245ui.PlayerControlView.InterfaceC3967m
    /* JADX INFO: renamed from: N */
    public void mo20163N(int i8) {
    }
}
