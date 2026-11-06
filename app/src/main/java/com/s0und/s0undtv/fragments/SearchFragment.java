package com.s0und.s0undtv.fragments;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.ImageView;
import androidx.fragment.app.AbstractActivityC3595j;
import androidx.leanback.widget.AbstractC3712T;
import androidx.leanback.widget.AbstractC3727d0;
import androidx.leanback.widget.AbstractC3741k0;
import androidx.leanback.widget.AbstractC3747n0;
import androidx.leanback.widget.C3663E;
import androidx.leanback.widget.C3687O;
import androidx.leanback.widget.C3688P;
import androidx.leanback.widget.C3724c;
import androidx.leanback.widget.InterfaceC3717X;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.p245ui.PlayerView;
import androidx.preference.C4032f;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.activities.ChannelDetailsActivity;
import com.s0und.s0undtv.activities.ContextMenuActivity;
import com.s0und.s0undtv.activities.PlayerActivity;
import com.s0und.s0undtv.activities.StreamCategoryActivity;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import p001A0.C0005c;
import p018C.AbstractC0212a;
import p028D0.InterfaceC0299s;
import p034D6.C0358h;
import p043E6.C0416b;
import p043E6.C0429o;
import p055G0.C0627c;
import p055G0.C0628d;
import p061G6.C0737e;
import p064H0.AbstractC0808b;
import p064H0.InterfaceC0811c;
import p070H6.AbstractC0966h;
import p070H6.C0964f;
import p073I0.InterfaceC1037M;
import p082J0.C1199Q;
import p115M6.AbstractC1622L;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1620J;
import p124N6.C1755a;
import p124N6.C1757c;
import p145Q0.C2034B;
import p145Q0.C2102y;
import p145Q0.InterfaceC2039G;
import p172T0.C2398o;
import p181U0.C2515j;
import p296f8.C6137c;
import p296f8.InterfaceC6147m;
import p433u6.AbstractC7452s;
import p433u6.InterfaceC7449p;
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
import p478z6.C8005c;
import p478z6.C8007e;
import p478z6.C8008f;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class SearchFragment extends C5825t implements C5825t.h {

    /* JADX INFO: renamed from: f1 */
    private static final InterfaceC0299s f25492f1;

    /* JADX INFO: renamed from: g1 */
    private static final InterfaceC2039G.a f25493g1;

    /* JADX INFO: renamed from: O0 */
    private C3724c f25495O0;

    /* JADX INFO: renamed from: Q0 */
    private RunnableC5800e f25497Q0;

    /* JADX INFO: renamed from: R0 */
    private Context f25498R0;

    /* JADX INFO: renamed from: V0 */
    private WeakReference f25502V0;

    /* JADX INFO: renamed from: W0 */
    private C0358h f25503W0;

    /* JADX INFO: renamed from: X0 */
    private ExoPlayer f25504X0;

    /* JADX INFO: renamed from: Y0 */
    private C2515j f25505Y0;

    /* JADX INFO: renamed from: Z0 */
    private C8007e f25506Z0;

    /* JADX INFO: renamed from: b1 */
    private WeakReference f25508b1;

    /* JADX INFO: renamed from: c1 */
    private WeakReference f25509c1;

    /* JADX INFO: renamed from: d1 */
    private boolean f25510d1;

    /* JADX INFO: renamed from: N0 */
    private int f25494N0 = 666;

    /* JADX INFO: renamed from: P0 */
    private Handler f25496P0 = new Handler();

    /* JADX INFO: renamed from: S0 */
    private int f25499S0 = 0;

    /* JADX INFO: renamed from: T0 */
    private int f25500T0 = 1;

    /* JADX INFO: renamed from: U0 */
    private int f25501U0 = 2;

    /* JADX INFO: renamed from: a1 */
    private boolean f25507a1 = false;

    /* JADX INFO: renamed from: e1 */
    private boolean f25511e1 = false;

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.SearchFragment$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5796a extends HashMap {
        C5796a() {
            put("Referer", "https://player.twitch.tv");
            put("Origin", "https://player.twitch.tv");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.SearchFragment$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5797b implements InterfaceC3717X {
        C5797b() {
        }

        @Override // androidx.leanback.widget.InterfaceC3730f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17868a(AbstractC3727d0.a aVar, Object obj, AbstractC3747n0.b bVar, AbstractC3741k0 abstractC3741k0) {
            if (obj instanceof C0358h) {
                C0358h c0358h = (C0358h) obj;
                int i8 = C5799d.f25515b[c0358h.m1527h().ordinal()];
                if (i8 == 1) {
                    SearchFragment.this.m29164M2();
                    SearchFragment.this.f25502V0 = new WeakReference(aVar);
                    SearchFragment.this.f25503W0 = c0358h;
                    Intent intent = new Intent(SearchFragment.this.m17243w(), (Class<?>) PlayerActivity.class);
                    intent.putExtra(SearchFragment.this.m17206c0(AbstractC5844p.f26054Q), c0358h);
                    SearchFragment.this.m17189S1(intent);
                    return;
                }
                if (i8 != 2) {
                    if (i8 != 3) {
                        return;
                    }
                    Intent intent2 = new Intent(SearchFragment.this.m17243w(), (Class<?>) ChannelDetailsActivity.class);
                    intent2.putExtra(SearchFragment.this.m17206c0(AbstractC5844p.f26054Q), c0358h);
                    SearchFragment searchFragment = SearchFragment.this;
                    searchFragment.m17194U1(intent2, 5, ActivityOptions.makeSceneTransitionAnimation(searchFragment.m17243w(), new Pair[0]).toBundle());
                    return;
                }
                Intent intent3 = new Intent(SearchFragment.this.m17243w(), (Class<?>) StreamCategoryActivity.class);
                intent3.putExtra("game", c0358h);
                try {
                    intent3.putExtra("background-url", new URI(c0358h.m1525g()));
                } catch (URISyntaxException e9) {
                    e9.printStackTrace();
                    AbstractC1642e.m7753b(e9);
                }
                intent3.putExtra("activity-title", c0358h.m1488J() + " (" + c0358h.m1504R() + ")");
                SearchFragment searchFragment2 = SearchFragment.this;
                searchFragment2.m17194U1(intent3, 4, ActivityOptions.makeSceneTransitionAnimation(searchFragment2.m17243w(), new Pair[0]).toBundle());
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.SearchFragment$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5798c implements InterfaceC0811c {
        C5798c() {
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
        public /* synthetic */ void mo3579U(InterfaceC0811c.a aVar, int i8) {
            AbstractC0808b.m3719S(this, aVar, i8);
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
        public void mo3590c0(InterfaceC0811c.a aVar, AbstractC7850H abstractC7850H) {
            if (SearchFragment.this.f25508b1 != null && SearchFragment.this.f25508b1.get() != null) {
                ((ImageView) SearchFragment.this.f25508b1.get()).setVisibility(4);
            }
            AbstractC1642e.m7753b(abstractC7850H);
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
        public void mo3612n0(InterfaceC0811c.a aVar, boolean z8, int i8) {
            if (3 != i8 || SearchFragment.this.f25508b1 == null || SearchFragment.this.f25508b1.get() == null) {
                return;
            }
            ((ImageView) SearchFragment.this.f25508b1.get()).setVisibility(8);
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

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.SearchFragment$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class C5799d {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f25514a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f25515b;

        static {
            int[] iArr = new int[AbstractC1641d.b.values().length];
            f25515b = iArr;
            try {
                iArr[AbstractC1641d.b.STREAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25515b[AbstractC1641d.b.GAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25515b[AbstractC1641d.b.CHANNEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[C1757c.a.values().length];
            f25514a = iArr2;
            try {
                iArr2[C1757c.a.CONTEXT_MENU.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.SearchFragment$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC5800e implements Runnable {

        /* JADX INFO: renamed from: n */
        String f25516n;

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m29187a(RunnableC5800e runnableC5800e, C3724c c3724c, List list) {
            runnableC5800e.getClass();
            if (list.size() == 0) {
                SearchFragment searchFragment = SearchFragment.this;
                searchFragment.m29160I2(searchFragment.f25499S0);
                return;
            }
            c3724c.m18547u(0, list);
            if (SearchFragment.this.f25495O0.mo5194p() > 0) {
                SearchFragment searchFragment2 = SearchFragment.this;
                searchFragment2.m29161J2(searchFragment2.f25499S0, new C3687O(new C3663E(SearchFragment.this.f25499S0, SearchFragment.this.f25498R0.getString(AbstractC5844p.f26064T0)), c3724c));
            }
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m29188b(RunnableC5800e runnableC5800e, C3724c c3724c, List list) {
            runnableC5800e.getClass();
            if (list.size() == 0) {
                SearchFragment searchFragment = SearchFragment.this;
                searchFragment.m29160I2(searchFragment.f25500T0);
                return;
            }
            c3724c.m18547u(0, list);
            if (SearchFragment.this.f25495O0.mo5194p() > 0) {
                SearchFragment searchFragment2 = SearchFragment.this;
                searchFragment2.m29161J2(searchFragment2.f25500T0, new C3687O(new C3663E(SearchFragment.this.f25500T0, SearchFragment.this.f25498R0.getString(AbstractC5844p.f26025G0)), c3724c));
            }
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m29189c(RunnableC5800e runnableC5800e, C3724c c3724c, List list) {
            runnableC5800e.getClass();
            if (list.size() == 0) {
                SearchFragment searchFragment = SearchFragment.this;
                searchFragment.m29160I2(searchFragment.f25501U0);
                return;
            }
            c3724c.m18547u(0, list);
            if (SearchFragment.this.f25495O0.mo5194p() > 0) {
                SearchFragment searchFragment2 = SearchFragment.this;
                searchFragment2.m29161J2(searchFragment2.f25501U0, new C3687O(new C3663E(SearchFragment.this.f25501U0, SearchFragment.this.f25498R0.getString(AbstractC5844p.f26049O0)), c3724c));
            }
        }

        /* JADX INFO: renamed from: d */
        private void m29190d() {
            SearchFragment.this.f25495O0.m18545s(SearchFragment.this.f25499S0, new C3687O(new C3663E(SearchFragment.this.f25499S0, ""), new C3724c()));
            SearchFragment.this.f25495O0.m18545s(SearchFragment.this.f25500T0, new C3687O(new C3663E(SearchFragment.this.f25500T0, ""), new C3724c()));
            SearchFragment.this.f25495O0.m18545s(SearchFragment.this.f25501U0, new C3687O(new C3663E(SearchFragment.this.f25501U0, ""), new C3724c()));
        }

        /* JADX INFO: renamed from: e */
        public void m29191e(String str) {
            this.f25516n = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            m29190d();
            if (SearchFragment.this.f25504X0 != null) {
                SearchFragment.this.f25504X0.stop();
                SearchFragment.this.f25504X0.mo36793o();
            }
            if (this.f25516n.isEmpty()) {
                return;
            }
            final C3724c c3724c = new C3724c(new C0964f(AbstractC1641d.b.STREAM, SearchFragment.this.f25507a1, SearchFragment.this.f25511e1));
            final C3724c c3724c2 = new C3724c(new C0964f(AbstractC1641d.b.CHANNEL));
            final C3724c c3724c3 = new C3724c(new C0964f(AbstractC1641d.b.GAME));
            this.f25516n.replace(" ", "+");
            try {
                if (!SearchFragment.this.m17216j0()) {
                    return;
                } else {
                    AbstractC7452s.f32421a.m35107f(SearchFragment.this.f25498R0, this.f25516n, new InterfaceC7449p() { // from class: com.s0und.s0undtv.fragments.q
                        @Override // p433u6.InterfaceC7449p
                        /* JADX INFO: renamed from: a */
                        public final void mo29304a(List list) {
                            SearchFragment.RunnableC5800e.m29187a(this.f25608a, c3724c, list);
                        }
                    });
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
            try {
                if (!SearchFragment.this.m17216j0()) {
                    return;
                } else {
                    AbstractC7452s.f32421a.m35105c(SearchFragment.this.f25498R0, this.f25516n, new InterfaceC7449p() { // from class: com.s0und.s0undtv.fragments.r
                        @Override // p433u6.InterfaceC7449p
                        /* JADX INFO: renamed from: a */
                        public final void mo29304a(List list) {
                            SearchFragment.RunnableC5800e.m29188b(this.f25610a, c3724c2, list);
                        }
                    });
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                AbstractC1642e.m7753b(e10);
            }
            try {
                if (SearchFragment.this.m17216j0()) {
                    AbstractC7452s.f32421a.m35106d(SearchFragment.this.f25498R0, this.f25516n, new InterfaceC7449p() { // from class: com.s0und.s0undtv.fragments.s
                        @Override // p433u6.InterfaceC7449p
                        /* JADX INFO: renamed from: a */
                        public final void mo29304a(List list) {
                            SearchFragment.RunnableC5800e.m29189c(this.f25612a, c3724c3, list);
                        }
                    });
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                AbstractC1642e.m7753b(e11);
            }
        }

        private RunnableC5800e() {
            this.f25516n = "";
        }
    }

    static {
        InterfaceC0299s interfaceC0299sM7626b = AbstractC1622L.m7626b("S0undTV", new C5796a());
        f25492f1 = interfaceC0299sM7626b;
        f25493g1 = new HlsMediaSource.Factory(interfaceC0299sM7626b).m19555n(new C8005c());
    }

    /* JADX INFO: renamed from: G2 */
    private void m29158G2() {
        C0358h c0358hM29165N2 = m29165N2();
        if (c0358hM29165N2 == null) {
            new C0416b(this.f25498R0, m17206c0(AbstractC5844p.f26141o0), new C0429o(20.0f, 5, 1000L), 1);
            return;
        }
        Intent intent = new Intent(this.f25498R0, (Class<?>) ContextMenuActivity.class);
        intent.putExtra("current_item", c0358hM29165N2);
        m17189S1(intent);
    }

    /* JADX INFO: renamed from: H2 */
    private void m29159H2() {
        final AbstractC3727d0.a aVarMo18411i;
        Object objMo18410h;
        AbstractC3747n0.b bVarM17880n2 = m29312Z1().m17880n2(m29312Z1().mo17584a2());
        if (bVarM17880n2 == null || (aVarMo18411i = bVarM17880n2.mo18411i()) == null || (objMo18410h = bVarM17880n2.mo18410h()) == null || !(objMo18410h instanceof C0358h)) {
            return;
        }
        final C0358h c0358h = (C0358h) objMo18410h;
        if (c0358h.m1527h() == AbstractC1641d.b.STREAM && this.f25507a1) {
            if (c0358h.m1559x() != null) {
                m29163L2(aVarMo18411i, c0358h);
            } else {
                C0737e.m3472p(this.f25498R0, c0358h, false, new Runnable() { // from class: A6.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f173n.m29163L2(aVarMo18411i, c0358h);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I2 */
    public void m29160I2(int i8) {
        if (this.f25495O0.mo5194p() == 0) {
            return;
        }
        for (int i9 = 0; i9 < this.f25495O0.mo5194p(); i9++) {
            C3687O c3687o = (C3687O) this.f25495O0.mo5191a(i9);
            if (c3687o.m18623a().m18047c() == i8) {
                this.f25495O0.m18551y(c3687o);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J2 */
    public void m29161J2(int i8, C3687O c3687o) {
        if (this.f25495O0.mo5194p() == 0) {
            return;
        }
        for (int i9 = 0; i9 < this.f25495O0.mo5194p(); i9++) {
            if (((C3687O) this.f25495O0.mo5191a(i9)).m18623a().m18047c() == i8) {
                this.f25495O0.m18552z(i9, c3687o);
            }
        }
    }

    /* JADX INFO: renamed from: K2 */
    private void m29162K2() {
        if (this.f25503W0 == null || this.f25502V0.get() == null) {
            return;
        }
        m29163L2((AbstractC3727d0.a) this.f25502V0.get(), this.f25503W0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L2 */
    public void m29163L2(AbstractC3727d0.a aVar, C0358h c0358h) {
        try {
            if (this.f25504X0 == null) {
                return;
            }
            C0358h c0358hM29165N2 = m29165N2();
            if (c0358hM29165N2 != null && c0358h != null) {
                if (c0358hM29165N2.m1561y() != c0358h.m1561y()) {
                    return;
                }
                this.f25504X0.stop();
                this.f25504X0.mo36793o();
            }
            AbstractC0966h abstractC0966h = (AbstractC0966h) aVar.f16892n;
            PlayerView playerView = abstractC0966h.getPlayerView();
            playerView.setPlayer(this.f25504X0);
            playerView.setVisibility(0);
            this.f25508b1 = new WeakReference(abstractC0966h.getMainImageView());
            this.f25509c1 = new WeakReference(playerView);
            playerView.setErrorMessageProvider(new C1620J(m17243w(), 3, false));
            if (c0358h.m1559x() == null) {
                return;
            }
            C7843A c7843aM36599a = new C7843A.c().m36604f(Uri.parse(c0358h.m1559x())).m36599a();
            ExoPlayer exoPlayer = this.f25504X0;
            if (exoPlayer != null) {
                exoPlayer.mo36785d0(c7843aM36599a);
                this.f25504X0.mo19375a();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M2 */
    public void m29164M2() {
        C8007e c8007e = this.f25506Z0;
        if (c8007e != null) {
            c8007e.m37543b();
            this.f25506Z0 = null;
        }
        ExoPlayer exoPlayer = this.f25504X0;
        if (exoPlayer != null) {
            exoPlayer.stop();
            this.f25504X0.mo36793o();
            this.f25504X0.mo19128b();
            this.f25504X0 = null;
        }
    }

    /* JADX INFO: renamed from: N2 */
    private C0358h m29165N2() {
        Object objMo18410h;
        AbstractC3747n0.b bVarM17880n2 = m29312Z1().m17880n2(m29312Z1().mo17584a2());
        if (bVarM17880n2 == null || bVarM17880n2.mo18411i() == null || (objMo18410h = bVarM17880n2.mo18410h()) == null || !(objMo18410h instanceof C0358h)) {
            return null;
        }
        return (C0358h) objMo18410h;
    }

    /* JADX INFO: renamed from: P2 */
    private boolean m29166P2(String str) {
        AbstractActivityC3595j abstractActivityC3595jM17243w = m17243w();
        return abstractActivityC3595jM17243w.getPackageManager().checkPermission(str, abstractActivityC3595jM17243w.getPackageName()) == 0;
    }

    /* JADX INFO: renamed from: Q2 */
    private void m29167Q2() {
        if (this.f25504X0 == null) {
            this.f25505Y0 = new C2515j.b(this.f25498R0).m11993a();
            C8008f.a aVar = new C8008f.a();
            C7859Q.c cVar = new C7859Q.c(this.f25498R0);
            int[] iArr = AbstractC1640c.f7072V;
            C7859Q c7859qMo11254J = cVar.mo11258Q(iArr[0], iArr[1]).mo11254J();
            C2398o c2398o = new C2398o(this.f25498R0, aVar);
            c2398o.mo11211n(c7859qMo11254J);
            ExoPlayer exoPlayerM19139g = new ExoPlayer.C3843b(this.f25498R0, f25493g1).m19141i(c2398o).m19139g();
            this.f25504X0 = exoPlayerM19139g;
            exoPlayerM19139g.mo19359J(true);
            this.f25506Z0 = new C8007e(this.f25504X0, aVar);
            if (this.f25510d1) {
                this.f25504X0.mo19384f(1.0f);
            } else {
                this.f25504X0.mo19384f(0.0f);
            }
            this.f25504X0.mo19130y(new C5798c());
        }
    }

    /* JADX INFO: renamed from: R2 */
    private void m29168R2() {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this.f25498R0);
        if (sharedPreferencesM20542c != null) {
            this.f25507a1 = sharedPreferencesM20542c.getBoolean("pref_show_stream_preview", false);
            this.f25510d1 = sharedPreferencesM20542c.getBoolean("pref_preview_main_playaudio", true);
            this.f25511e1 = sharedPreferencesM20542c.getBoolean("pref_preview_texture_view", true);
        }
    }

    /* JADX INFO: renamed from: S2 */
    private void m29169S2() {
        if (AbstractC0212a.m764p(m17243w(), "android.permission.RECORD_AUDIO")) {
            return;
        }
        AbstractC0212a.m763o(m17243w(), new String[]{"android.permission.RECORD_AUDIO"}, this.f25494N0);
    }

    @Override // com.s0und.s0undtv.fragments.C5825t, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: E0 */
    public void mo14116E0() {
        this.f25495O0.m18548v();
        super.mo14116E0();
    }

    /* JADX INFO: renamed from: F2 */
    public void m29180F2(C1757c c1757c) {
        if (C5799d.f25514a[c1757c.m8383a().ordinal()] != 1) {
            return;
        }
        m29158G2();
    }

    /* JADX INFO: renamed from: O2 */
    protected InterfaceC3717X m29181O2() {
        return new C5797b();
    }

    @Override // com.s0und.s0undtv.fragments.C5825t, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: U0 */
    public void mo14117U0() {
        super.mo14117U0();
        m29167Q2();
        m29162K2();
    }

    @Override // com.s0und.s0undtv.fragments.C5825t, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: W0 */
    public void mo14119W0() {
        C6137c.m30717c().m30732p(this);
        super.mo14119W0();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: X0 */
    public void mo14120X0() {
        m29164M2();
        C6137c.m30717c().m30734s(this);
        super.mo14120X0();
    }

    @Override // com.s0und.s0undtv.fragments.C5825t.h
    /* JADX INFO: renamed from: f */
    public boolean mo29182f(String str) {
        this.f25495O0.m18548v();
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        this.f25497Q0.m29191e(str);
        this.f25496P0.removeCallbacks(this.f25497Q0);
        this.f25496P0.postDelayed(this.f25497Q0, 300L);
        return true;
    }

    @Override // com.s0und.s0undtv.fragments.C5825t.h
    /* JADX INFO: renamed from: h */
    public boolean mo29183h(String str) {
        this.f25495O0.m18548v();
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        this.f25497Q0.m29191e(str);
        this.f25496P0.removeCallbacks(this.f25497Q0);
        this.f25496P0.postDelayed(this.f25497Q0, 300L);
        return true;
    }

    @Override // com.s0und.s0undtv.fragments.C5825t.h
    /* JADX INFO: renamed from: l */
    public AbstractC3712T mo29184l() {
        return this.f25495O0;
    }

    @Override // com.s0und.s0undtv.fragments.C5825t
    /* JADX INFO: renamed from: l2 */
    public void mo29185l2() {
        try {
            String str = Build.MANUFACTURER;
            if ((str == null || !str.equals("Amazon")) && SpeechRecognizer.isRecognitionAvailable(this.f25498R0)) {
                super.mo29185l2();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    @InterfaceC6147m(threadMode = ThreadMode.MAIN)
    public void onFocusChanged(C1755a c1755a) {
        if (c1755a.m8381a()) {
            m29159H2();
            return;
        }
        ExoPlayer exoPlayer = this.f25504X0;
        if (exoPlayer != null) {
            exoPlayer.stop();
            this.f25504X0.mo36793o();
        }
    }

    @InterfaceC6147m(sticky = true)
    public void onKeyPress(C1757c c1757c) {
        m29180F2(c1757c);
    }

    @Override // com.s0und.s0undtv.fragments.C5825t, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        super.mo14123z0(bundle);
        this.f25498R0 = m17243w().getApplicationContext();
        this.f25495O0 = new C3724c(new C3688P());
        m29168R2();
        m29318j2(this);
        m29317h2(m29181O2());
        this.f25497Q0 = new RunnableC5800e();
        try {
            if (m29166P2("android.permission.RECORD_AUDIO")) {
                return;
            }
            m29169S2();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
