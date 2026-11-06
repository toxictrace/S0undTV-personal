package com.s0und.s0undtv.fragments;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.leanback.app.C3619h;
import androidx.leanback.app.C3620i;
import androidx.leanback.widget.AbstractC3712T;
import androidx.leanback.widget.AbstractC3727d0;
import androidx.leanback.widget.AbstractC3741k0;
import androidx.leanback.widget.AbstractC3747n0;
import androidx.leanback.widget.AbstractC3764u;
import androidx.leanback.widget.C3663E;
import androidx.leanback.widget.C3687O;
import androidx.leanback.widget.C3688P;
import androidx.leanback.widget.C3720a;
import androidx.leanback.widget.C3724c;
import androidx.leanback.widget.C3734h;
import androidx.leanback.widget.C3738j;
import androidx.leanback.widget.C3766v;
import androidx.leanback.widget.HorizontalGridView;
import androidx.leanback.widget.InterfaceC3717X;
import androidx.leanback.widget.InterfaceC3730f;
import com.bumptech.glide.C4450n;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.AbstractC5839k;
import com.s0und.s0undtv.AbstractC5841m;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.activities.FollowActivity;
import com.s0und.s0undtv.activities.PlayerActivity;
import com.s0und.s0undtv.activities.VODPlayerActivity;
import com.s0und.s0undtv.database.AppDatabase;
import com.s0und.s0undtv.fragments.ChannelDetailsFragment;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.DateTime;
import p025C6.AbstractC0270a;
import p025C6.AbstractC0271b;
import p034D6.C0358h;
import p070H6.AbstractC0965g;
import p070H6.C0964f;
import p070H6.C0967i;
import p070H6.C0968j;
import p079I6.C1167o;
import p092K1.C1385b;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1639b0;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.InterfaceC1613C;
import p124N6.C1757c;
import p156R2.EnumC2248a;
import p174T2.AbstractC2441l;
import p174T2.C2448s;
import p277e.AbstractC5949c;
import p277e.C5947a;
import p277e.InterfaceC5948b;
import p287f.C6049c;
import p296f8.C6137c;
import p317i.AbstractC6285a;
import p330j3.C6471h;
import p330j3.InterfaceC6470g;
import p339k3.InterfaceC6531j;
import p354m0.AbstractC6596g;
import p357m3.C6626b;
import p421t3.C7332a;
import p421t3.C7333b;
import p433u6.AbstractC7437d;
import p433u6.InterfaceC7443j;
import p469y6.EnumC7932i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class ChannelDetailsFragment extends C3619h {

    /* JADX INFO: renamed from: A1 */
    private String f25387A1;

    /* JADX INFO: renamed from: B1 */
    private String f25388B1;

    /* JADX INFO: renamed from: C1 */
    private String f25389C1;

    /* JADX INFO: renamed from: D1 */
    private String f25390D1;

    /* JADX INFO: renamed from: E1 */
    C3687O f25391E1;

    /* JADX INFO: renamed from: F1 */
    C3687O f25392F1;

    /* JADX INFO: renamed from: G1 */
    C3687O f25393G1;

    /* JADX INFO: renamed from: H1 */
    C3687O f25394H1;

    /* JADX INFO: renamed from: I1 */
    private C3720a f25395I1;

    /* JADX INFO: renamed from: J1 */
    private C3720a f25396J1;

    /* JADX INFO: renamed from: K1 */
    private C3720a f25397K1;

    /* JADX INFO: renamed from: L1 */
    private C3724c f25398L1;

    /* JADX INFO: renamed from: M1 */
    private Context f25399M1;

    /* JADX INFO: renamed from: N1 */
    private C3738j f25400N1;

    /* JADX INFO: renamed from: O1 */
    private DisplayMetrics f25401O1;

    /* JADX INFO: renamed from: U1 */
    private View f25407U1;

    /* JADX INFO: renamed from: V1 */
    private HorizontalGridView f25408V1;

    /* JADX INFO: renamed from: W1 */
    private View f25409W1;

    /* JADX INFO: renamed from: X1 */
    private TextView f25410X1;

    /* JADX INFO: renamed from: Y1 */
    private TextView f25411Y1;

    /* JADX INFO: renamed from: Z1 */
    private int f25412Z1;

    /* JADX INFO: renamed from: a2 */
    private C3724c f25413a2;

    /* JADX INFO: renamed from: b2 */
    private C0358h f25414b2;

    /* JADX INFO: renamed from: c2 */
    private boolean f25415c2;

    /* JADX INFO: renamed from: d2 */
    private boolean f25416d2;

    /* JADX INFO: renamed from: e2 */
    private C0358h f25417e2;

    /* JADX INFO: renamed from: h2 */
    private boolean f25420h2;

    /* JADX INFO: renamed from: i2 */
    private boolean f25421i2;

    /* JADX INFO: renamed from: j2 */
    AbstractC5949c f25422j2;

    /* JADX INFO: renamed from: u1 */
    private final String f25423u1 = getClass().getSimpleName();

    /* JADX INFO: renamed from: v1 */
    private final String f25424v1 = "FOLLOW";

    /* JADX INFO: renamed from: w1 */
    private final String f25425w1 = "UNFOLLOW";

    /* JADX INFO: renamed from: x1 */
    private final String f25426x1 = "FAVORITE";

    /* JADX INFO: renamed from: y1 */
    private final String f25427y1 = "LIVE";

    /* JADX INFO: renamed from: z1 */
    private final String f25428z1 = "OFFLINE";

    /* JADX INFO: renamed from: P1 */
    private String f25402P1 = "";

    /* JADX INFO: renamed from: Q1 */
    private String f25403Q1 = "";

    /* JADX INFO: renamed from: R1 */
    private String f25404R1 = "";

    /* JADX INFO: renamed from: S1 */
    private String f25405S1 = "";

    /* JADX INFO: renamed from: T1 */
    private String f25406T1 = "";

    /* JADX INFO: renamed from: f2 */
    private int f25418f2 = 280;

    /* JADX INFO: renamed from: g2 */
    private C3620i f25419g2 = new C3620i(this);

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.ChannelDetailsFragment$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5778a implements InterfaceC6470g {
        C5778a() {
        }

        @Override // p330j3.InterfaceC6470g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean mo4208l(Bitmap bitmap, Object obj, InterfaceC6531j interfaceC6531j, EnumC2248a enumC2248a, boolean z8) {
            if (bitmap == null || ChannelDetailsFragment.this.m17243w() == null || ChannelDetailsFragment.this.f25400N1 == null) {
                return false;
            }
            ChannelDetailsFragment.this.f25400N1.m18617o(ChannelDetailsFragment.this.m17243w(), bitmap);
            if (ChannelDetailsFragment.this.f25404R1 != null && !ChannelDetailsFragment.this.f25404R1.isEmpty()) {
                return false;
            }
            ChannelDetailsFragment.this.m28990K3(bitmap);
            return false;
        }

        @Override // p330j3.InterfaceC6470g
        /* JADX INFO: renamed from: m */
        public boolean mo4209m(C2448s c2448s, Object obj, InterfaceC6531j interfaceC6531j, boolean z8) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.ChannelDetailsFragment$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5779b implements InterfaceC6470g {
        C5779b() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m28993a(C5779b c5779b, Bitmap bitmap) {
            ChannelDetailsFragment.this.f25419g2.m17749c();
            ChannelDetailsFragment.this.f25419g2.m17755i(bitmap);
            ChannelDetailsFragment.this.m28990K3(bitmap);
        }

        @Override // p330j3.InterfaceC6470g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo4208l(final Bitmap bitmap, Object obj, InterfaceC6531j interfaceC6531j, EnumC2248a enumC2248a, boolean z8) {
            if (bitmap == null || ChannelDetailsFragment.this.m17243w() == null || ChannelDetailsFragment.this.f25419g2 == null) {
                return false;
            }
            AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: com.s0und.s0undtv.fragments.a
                @Override // p102L2.AbstractC1541a.d
                /* JADX INFO: renamed from: a */
                public final void mo95a() {
                    ChannelDetailsFragment.C5779b.m28993a(this.f25552a, bitmap);
                }
            });
            return false;
        }

        @Override // p330j3.InterfaceC6470g
        /* JADX INFO: renamed from: m */
        public boolean mo4209m(C2448s c2448s, Object obj, InterfaceC6531j interfaceC6531j, boolean z8) {
            ChannelDetailsFragment.this.m28930H3();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.ChannelDetailsFragment$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5780c extends AbstractC0965g {
        C5780c(AbstractC3727d0 abstractC3727d0) {
            super(abstractC3727d0);
        }

        @Override // androidx.leanback.widget.AbstractC3764u, androidx.leanback.widget.AbstractC3747n0
        /* JADX INFO: renamed from: k */
        protected AbstractC3747n0.b mo18326k(ViewGroup viewGroup) {
            AbstractC3747n0.b bVarMo18326k = super.mo18326k(viewGroup);
            ChannelDetailsFragment.this.f25407U1 = bVarMo18326k.f16892n.findViewById(AbstractC6596g.f29149w);
            ChannelDetailsFragment.this.f25408V1 = (HorizontalGridView) bVarMo18326k.f16892n.findViewById(AbstractC6596g.f29147v);
            TypedValue typedValue = new TypedValue();
            ChannelDetailsFragment.this.m17243w().getTheme().resolveAttribute(AbstractC5839k.f25663b, typedValue, true);
            ChannelDetailsFragment.this.f25407U1.setBackgroundColor(typedValue.data);
            ChannelDetailsFragment.this.f25409W1 = bVarMo18326k.f16892n.findViewById(AbstractC6596g.f29145u);
            TypedValue typedValue2 = new TypedValue();
            ChannelDetailsFragment.this.m17243w().getTheme().resolveAttribute(AbstractC5839k.f25665d, typedValue2, true);
            ChannelDetailsFragment.this.f25409W1.setBackgroundColor(typedValue2.data);
            ChannelDetailsFragment.this.f25410X1 = (TextView) bVarMo18326k.f16892n.findViewById(AbstractC5842n.f25824Q1);
            ChannelDetailsFragment.this.f25411Y1 = (TextView) bVarMo18326k.f16892n.findViewById(AbstractC5842n.f25910o1);
            ChannelDetailsFragment.this.f25410X1.setText(ChannelDetailsFragment.this.f25402P1);
            ChannelDetailsFragment.this.f25411Y1.setText(ChannelDetailsFragment.this.f25405S1);
            ChannelDetailsFragment.this.m28929G3();
            return bVarMo18326k;
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.ChannelDetailsFragment$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5781d implements InterfaceC3717X {
        C5781d() {
        }

        @Override // androidx.leanback.widget.InterfaceC3730f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17868a(AbstractC3727d0.a aVar, Object obj, AbstractC3747n0.b bVar, AbstractC3741k0 abstractC3741k0) {
            if (obj instanceof C0358h) {
                C0358h c0358h = (C0358h) obj;
                if (c0358h.m1527h() == AbstractC1641d.b.CLIP) {
                    ChannelDetailsFragment.this.m28949U3(c0358h, abstractC3741k0);
                } else {
                    Intent intent = new Intent(ChannelDetailsFragment.this.m17243w(), (Class<?>) VODPlayerActivity.class);
                    intent.putExtra(ChannelDetailsFragment.this.m17206c0(AbstractC5844p.f26054Q), c0358h);
                    ChannelDetailsFragment.this.m17189S1(intent);
                }
            }
            if (obj instanceof C3720a) {
                String string = ((C3720a) obj).m18528c().toString();
                string.getClass();
                switch (string) {
                    case "OFFLINE":
                        ChannelDetailsFragment.this.m28931I3();
                        break;
                    case "LIVE":
                        ChannelDetailsFragment.this.m28932J3();
                        break;
                    case "UNFOLLOW":
                        ChannelDetailsFragment.this.m28947T3();
                        break;
                    case "FAVORITE":
                        ChannelDetailsFragment.this.m28967d4();
                        break;
                    case "FOLLOW":
                        ChannelDetailsFragment.this.m28947T3();
                        break;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E3 */
    public void m28927E3() {
        C3720a c3720a = this.f25396J1;
        if (c3720a == null) {
            return;
        }
        if (this.f25421i2) {
            c3720a.m18530e(AbstractC6285a.m31210b(this.f25399M1, AbstractC5841m.f25737H));
        } else {
            c3720a.m18530e(AbstractC6285a.m31210b(this.f25399M1, AbstractC5841m.f25738I));
        }
        this.f25413a2.m18550x(0, 3);
    }

    /* JADX INFO: renamed from: F3 */
    private void m28928F3() {
        C3720a c3720a = this.f25395I1;
        if (c3720a == null) {
            return;
        }
        if (this.f25420h2) {
            c3720a.m18532g("UNFOLLOW");
            this.f25395I1.m18530e(AbstractC6285a.m31210b(this.f25399M1, AbstractC5841m.f25764q));
        } else {
            c3720a.m18532g("FOLLOW");
            this.f25395I1.m18530e(AbstractC6285a.m31210b(this.f25399M1, AbstractC5841m.f25765r));
        }
        this.f25413a2.m18550x(0, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G3 */
    public void m28929G3() {
        String str = this.f25403Q1;
        if (str != null && !str.isEmpty()) {
            ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f25399M1).mo7841l().mo7808F0(this.f25403Q1).mo7794h(AbstractC2441l.f10268d)).mo7800k0(true)).mo7785a(new C6471h().mo7797i0(new C6626b(Integer.valueOf(DateTime.now().getDayOfYear())))).mo7806D0(new C5778a()).m23324J0();
        }
        String str2 = this.f25404R1;
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f25399M1).mo7841l().mo7808F0(this.f25404R1).mo7794h(AbstractC2441l.f10268d)).mo7800k0(true)).mo7785a(((C6471h) new C6471h().mo7784Z(1920, 540)).mo7789c()).mo7785a(new C6471h().mo7797i0(new C6626b(Integer.valueOf(DateTime.now().getDayOfYear())))).mo7806D0(new C5779b()).m23324J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H3 */
    public void m28930H3() {
        m28933L3();
        m28941Q3();
        m28945S3();
        m28934M3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I3 */
    public void m28931I3() {
        if (this.f25414b2 == null) {
            return;
        }
        C0358h c0358h = new C0358h();
        c0358h.m1524f0(this.f25414b2.m1531j());
        c0358h.m1526g0(this.f25414b2.m1533k());
        c0358h.m1552t0(this.f25414b2.m1561y());
        c0358h.m1520d0(AbstractC1641d.b.STREAM);
        c0358h.m1511Y(this.f25414b2.m1517c());
        c0358h.m1497N0("0");
        Intent intent = new Intent(m17243w(), (Class<?>) PlayerActivity.class);
        intent.putExtra(m17206c0(AbstractC5844p.f26054Q), c0358h);
        m17189S1(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J3 */
    public void m28932J3() {
        if (this.f25417e2 == null) {
            return;
        }
        Intent intent = new Intent(m17243w(), (Class<?>) PlayerActivity.class);
        intent.putExtra(m17206c0(AbstractC5844p.f26054Q), this.f25417e2);
        intent.setFlags(131072);
        startActivityForResult(intent, 3);
        m17243w().finish();
    }

    /* JADX INFO: renamed from: L3 */
    private void m28933L3() {
        if (this.f25406T1.isEmpty()) {
            return;
        }
        final C1167o c1167o = new C1167o(new C0964f(this.f25412Z1), this.f25399M1);
        if (m17216j0()) {
            AbstractC0270a.m1130B(this.f25399M1, this.f25406T1, "", "archive", new InterfaceC1613C() { // from class: A6.c
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    ChannelDetailsFragment.m28958Z2(this.f194a, c1167o, exc, (C5675j) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: M3 */
    private void m28934M3() {
        if (this.f25406T1.isEmpty()) {
            return;
        }
        final C1167o c1167o = new C1167o(new C0964f(this.f25412Z1), this.f25399M1);
        if (m17216j0()) {
            AbstractC0270a.m1138f(this.f25399M1, this.f25406T1, "", new InterfaceC1613C() { // from class: A6.v
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    ChannelDetailsFragment.m28946T2(this.f272a, c1167o, exc, (C5675j) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: N2 */
    public static /* synthetic */ void m28935N2(ChannelDetailsFragment channelDetailsFragment) {
        channelDetailsFragment.f25421i2 = true;
        channelDetailsFragment.m28927E3();
        C6137c.m30717c().m30731n(new C1757c(C1757c.a.FAVORITE_CHANGED));
    }

    /* JADX INFO: renamed from: O2 */
    public static /* synthetic */ void m28936O2(ChannelDetailsFragment channelDetailsFragment, C1167o c1167o, ArrayList arrayList) {
        channelDetailsFragment.getClass();
        c1167o.m5186L(0, arrayList);
        if (c1167o.mo5194p() <= 0) {
            channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25393G1);
            return;
        }
        int iM18549w = channelDetailsFragment.f25398L1.m18549w(channelDetailsFragment.f25393G1);
        if (iM18549w == -1) {
            return;
        }
        C3687O c3687o = new C3687O(AbstractC1641d.n.VOD_CHANNEL_UPLOADED.ordinal(), new C3663E(channelDetailsFragment.f25389C1), c1167o);
        channelDetailsFragment.f25393G1 = c3687o;
        channelDetailsFragment.f25398L1.m18552z(iM18549w, c3687o);
    }

    /* JADX INFO: renamed from: O3 */
    private void m28937O3() {
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: A6.q
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                ChannelDetailsFragment.m28956Y2(this.f254a);
            }
        });
    }

    /* JADX INFO: renamed from: P2 */
    public static /* synthetic */ void m28938P2(final ChannelDetailsFragment channelDetailsFragment, final C1167o c1167o, Exception exc, final C5675j c5675j) {
        channelDetailsFragment.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25392F1);
                return;
            }
        }
        if (c5675j == null) {
            channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25392F1);
            return;
        }
        final C5654f c5654fM28318C = c5675j.m28318C("data");
        if (c5654fM28318C != null && c5654fM28318C.size() != 0) {
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: A6.i
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    ChannelDetailsFragment.m28969f3(this.f223a, c5654fM28318C, c5675j, c1167o);
                }
            });
            return;
        }
        channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25392F1);
    }

    /* JADX INFO: renamed from: P3 */
    private void m28939P3() {
        if (AbstractC1640c.f7086g) {
            AbstractC0270a.m1145m(this.f25399M1, this.f25406T1, new InterfaceC1613C() { // from class: A6.l
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    ChannelDetailsFragment.m28962b3(this.f238a, exc, (C5675j) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Q3 */
    private void m28941Q3() {
        if (this.f25406T1.isEmpty()) {
            return;
        }
        final C1167o c1167o = new C1167o(new C0964f(this.f25412Z1), this.f25399M1);
        if (m17216j0()) {
            AbstractC0270a.m1130B(this.f25399M1, this.f25406T1, "", "highlight", new InterfaceC1613C() { // from class: A6.b
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    ChannelDetailsFragment.m28938P2(this.f189a, c1167o, exc, (C5675j) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: R2 */
    public static /* synthetic */ void m28942R2(final ChannelDetailsFragment channelDetailsFragment, C5654f c5654f, C5675j c5675j, final C1167o c1167o) {
        channelDetailsFragment.getClass();
        final ArrayList arrayListM1171m = AbstractC0271b.m1171m(c5654f, AbstractC1641d.n.VOD_CHANNEL_ARCHIVED, channelDetailsFragment.f25403Q1);
        if (channelDetailsFragment.m17216j0()) {
            String strM1162d = AbstractC0271b.m1162d(c5675j);
            if (!strM1162d.isEmpty()) {
                c1167o.f4653i = strM1162d;
            }
            AbstractC1639b0.m7720a(channelDetailsFragment.f25399M1, arrayListM1171m);
            AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: A6.j
                @Override // p102L2.AbstractC1541a.d
                /* JADX INFO: renamed from: a */
                public final void mo95a() {
                    ChannelDetailsFragment.m28964c3(this.f229a, c1167o, arrayListM1171m);
                }
            });
        }
    }

    /* JADX INFO: renamed from: R3 */
    private void m28943R3() {
        C0358h c0358h = this.f25414b2;
        if (c0358h == null) {
            return;
        }
        AbstractC0270a.m1155w(this.f25399M1, c0358h.m1561y(), new InterfaceC1613C() { // from class: A6.t
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                ChannelDetailsFragment.m28968e3(this.f266a, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: S2 */
    public static /* synthetic */ void m28944S2(final ChannelDetailsFragment channelDetailsFragment, final C1167o c1167o, Exception exc, final C5675j c5675j) {
        channelDetailsFragment.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25393G1);
                return;
            }
        }
        if (c5675j == null) {
            channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25393G1);
            return;
        }
        final C5654f c5654fM28318C = c5675j.m28318C("data");
        if (c5654fM28318C != null && c5654fM28318C.size() != 0) {
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: A6.h
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    ChannelDetailsFragment.m28966d3(this.f217a, c5654fM28318C, c5675j, c1167o);
                }
            });
            return;
        }
        channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25393G1);
    }

    /* JADX INFO: renamed from: S3 */
    private void m28945S3() {
        if (this.f25406T1.isEmpty()) {
            return;
        }
        final C1167o c1167o = new C1167o(new C0964f(this.f25412Z1), this.f25399M1);
        if (m17216j0()) {
            AbstractC0270a.m1130B(this.f25399M1, this.f25406T1, "", "upload", new InterfaceC1613C() { // from class: A6.d
                @Override // p115M6.InterfaceC1613C
                /* JADX INFO: renamed from: a */
                public final void mo87a(Exception exc, Object obj) {
                    ChannelDetailsFragment.m28944S2(this.f197a, c1167o, exc, (C5675j) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: T2 */
    public static /* synthetic */ void m28946T2(final ChannelDetailsFragment channelDetailsFragment, final C1167o c1167o, Exception exc, final C5675j c5675j) {
        channelDetailsFragment.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25394H1);
                return;
            }
        }
        if (c5675j == null) {
            channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25394H1);
            return;
        }
        final C5654f c5654fM28318C = c5675j.m28318C("data");
        if (c5654fM28318C != null && c5654fM28318C.size() != 0) {
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: A6.f
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    ChannelDetailsFragment.m28950V2(this.f205a, c5654fM28318C, c5675j, c1167o);
                }
            });
            return;
        }
        channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25394H1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T3 */
    public void m28947T3() {
        Intent intent = new Intent(m17243w(), (Class<?>) FollowActivity.class);
        intent.putExtra("Stream", this.f25414b2);
        this.f25422j2.m29870a(intent);
    }

    /* JADX INFO: renamed from: U2 */
    public static /* synthetic */ void m28948U2(ChannelDetailsFragment channelDetailsFragment, C5947a c5947a) {
        channelDetailsFragment.getClass();
        if (c5947a.m29867c() == 36797) {
            channelDetailsFragment.f25415c2 = true;
            channelDetailsFragment.f25416d2 = channelDetailsFragment.f25420h2;
            channelDetailsFragment.m28939P3();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U3 */
    public void m28949U3(C0358h c0358h, AbstractC3741k0 abstractC3741k0) {
        if (abstractC3741k0 instanceof C3687O) {
            AbstractC3712T abstractC3712TM18378g = ((C3687O) abstractC3741k0).m18378g();
            ArrayList arrayList = new ArrayList();
            int size = 0;
            for (int i8 = 0; i8 < abstractC3712TM18378g.mo5194p(); i8++) {
                Object objMo5191a = abstractC3712TM18378g.mo5191a(i8);
                if (objMo5191a instanceof C0358h) {
                    C0358h c0358h2 = (C0358h) objMo5191a;
                    if (c0358h2.m1527h() == AbstractC1641d.b.CLIP) {
                        if (c0358h2.m1537m() != null && c0358h2.m1537m().equals(c0358h.m1537m())) {
                            size = arrayList.size();
                        }
                        arrayList.add(c0358h2);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Intent intent = new Intent(m17243w(), (Class<?>) VODPlayerActivity.class);
            intent.putExtra("clip_playlist", arrayList);
            intent.putExtra("clip_index", size);
            m17189S1(intent);
        }
    }

    /* JADX INFO: renamed from: V2 */
    public static /* synthetic */ void m28950V2(final ChannelDetailsFragment channelDetailsFragment, C5654f c5654f, C5675j c5675j, final C1167o c1167o) {
        if (channelDetailsFragment.m17216j0()) {
            final ArrayList arrayListM1161c = AbstractC0271b.m1161c(c5654f, AbstractC1641d.n.VOD_CHANNEL_CLIPS, channelDetailsFragment.f25403Q1);
            String strM1162d = AbstractC0271b.m1162d(c5675j);
            if (!strM1162d.isEmpty()) {
                c1167o.f4653i = strM1162d;
            }
            AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: A6.m
                @Override // p102L2.AbstractC1541a.d
                /* JADX INFO: renamed from: a */
                public final void mo95a() {
                    ChannelDetailsFragment.m28972i3(this.f241a, c1167o, arrayListM1161c);
                }
            });
        }
    }

    /* JADX INFO: renamed from: V3 */
    private void m28951V3() {
        if (this.f25406T1.isEmpty()) {
            return;
        }
        AbstractC7437d.f32313a.m35057f(this.f25399M1, this.f25406T1, new InterfaceC7443j() { // from class: A6.s
            @Override // p433u6.InterfaceC7443j
            /* JADX INFO: renamed from: a */
            public final void mo90a() {
                ChannelDetailsFragment.m28954X2(this.f262a);
            }
        });
    }

    /* JADX INFO: renamed from: W2 */
    public static /* synthetic */ void m28952W2(ChannelDetailsFragment channelDetailsFragment, C1167o c1167o, ArrayList arrayList) {
        channelDetailsFragment.getClass();
        c1167o.m5186L(0, arrayList);
        if (c1167o.mo5194p() <= 0) {
            channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25392F1);
            return;
        }
        int iM18549w = channelDetailsFragment.f25398L1.m18549w(channelDetailsFragment.f25392F1);
        if (iM18549w == -1) {
            return;
        }
        C3687O c3687o = new C3687O(AbstractC1641d.n.VOD_CHANNEL_HIGHLIGHTS.ordinal(), new C3663E(channelDetailsFragment.f25388B1), c1167o);
        channelDetailsFragment.f25392F1 = c3687o;
        channelDetailsFragment.f25398L1.m18552z(iM18549w, c3687o);
    }

    /* JADX INFO: renamed from: W3 */
    private void m28953W3(C1385b.d dVar) {
        float[] fArrM6291c = dVar.m6291c();
        C7333b c7333bM34568c = new C7332a(fArrM6291c[0], fArrM6291c[1], fArrM6291c[2] * 2.0f, 1.0f).m34568c();
        this.f25407U1.setBackgroundColor(Color.rgb(c7333bM34568c.m34571c(), c7333bM34568c.m34570b(), c7333bM34568c.m34569a()));
    }

    /* JADX INFO: renamed from: X2 */
    public static /* synthetic */ void m28954X2(ChannelDetailsFragment channelDetailsFragment) {
        channelDetailsFragment.f25421i2 = false;
        channelDetailsFragment.m28927E3();
        C6137c.m30717c().m30731n(new C1757c(C1757c.a.FAVORITE_CHANGED));
    }

    /* JADX INFO: renamed from: X3 */
    private void m28955X3() {
        this.f25397K1.m18532g("OFFLINE");
        this.f25397K1.m18530e(null);
        this.f25413a2.m18550x(0, 3);
    }

    /* JADX INFO: renamed from: Y2 */
    public static /* synthetic */ void m28956Y2(final ChannelDetailsFragment channelDetailsFragment) {
        List listMo37208b = AppDatabase.m28918c0(channelDetailsFragment.f25399M1).mo28919a0().mo37208b(channelDetailsFragment.f25406T1, EnumC7932i.CHANNEL.name());
        if (listMo37208b == null) {
            return;
        }
        channelDetailsFragment.f25421i2 = listMo37208b.size() > 0;
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: A6.u
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                this.f269a.m28927E3();
            }
        });
    }

    /* JADX INFO: renamed from: Y3 */
    private void m28957Y3() {
        this.f25397K1.m18532g("LIVE");
        this.f25397K1.m18530e(AbstractC6285a.m31210b(this.f25399M1, AbstractC5841m.f25766s));
        this.f25413a2.m18550x(0, 3);
    }

    /* JADX INFO: renamed from: Z2 */
    public static /* synthetic */ void m28958Z2(final ChannelDetailsFragment channelDetailsFragment, final C1167o c1167o, Exception exc, final C5675j c5675j) {
        channelDetailsFragment.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25391E1);
                return;
            }
        }
        if (c5675j == null) {
            channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25391E1);
            return;
        }
        final C5654f c5654fM28318C = c5675j.m28318C("data");
        if (c5654fM28318C != null && c5654fM28318C.size() != 0) {
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: A6.g
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    ChannelDetailsFragment.m28942R2(this.f210a, c5654fM28318C, c5675j, c1167o);
                }
            });
            return;
        }
        channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25391E1);
    }

    /* JADX INFO: renamed from: Z3 */
    private void m28959Z3() {
        if (this.f25406T1.isEmpty()) {
            return;
        }
        AbstractC7437d.f32313a.m35059i(this.f25399M1, this.f25406T1, new InterfaceC7443j() { // from class: A6.r
            @Override // p433u6.InterfaceC7443j
            /* JADX INFO: renamed from: a */
            public final void mo90a() {
                ChannelDetailsFragment.m28935N2(this.f258a);
            }
        });
    }

    /* JADX INFO: renamed from: a3 */
    public static /* synthetic */ void m28960a3(final ChannelDetailsFragment channelDetailsFragment, Bitmap bitmap) {
        channelDetailsFragment.getClass();
        final C1385b c1385bM6288a = C1385b.m6270b(bitmap).m6288a();
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: A6.e
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                ChannelDetailsFragment.m28970g3(this.f201a, c1385bM6288a);
            }
        });
    }

    /* JADX INFO: renamed from: a4 */
    private void m28961a4(final C1385b.d dVar) {
        int childCount = this.f25408V1.getChildCount();
        float[] fArrM6291c = dVar.m6291c();
        C7333b c7333bM34568c = new C7332a(fArrM6291c[0], fArrM6291c[1], fArrM6291c[2] / 2.0f, 1.0f).m34568c();
        final int iRgb = Color.rgb(c7333bM34568c.m34571c(), c7333bM34568c.m34570b(), c7333bM34568c.m34569a());
        for (int i8 = 0; i8 < childCount; i8++) {
            Button button = (Button) this.f25408V1.getChildAt(i8);
            button.setTextColor(dVar.m6290b());
            if (i8 == 0) {
                button.setBackgroundColor(iRgb);
                button.setTextColor(-1);
            }
            button.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: A6.o
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z8) {
                    ChannelDetailsFragment.m28971h3(iRgb, dVar, view, z8);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b3 */
    public static /* synthetic */ void m28962b3(ChannelDetailsFragment channelDetailsFragment, Exception exc, C5675j c5675j) {
        C5654f c5654fM28318C;
        channelDetailsFragment.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(exc);
                return;
            }
        }
        if (c5675j == null || (c5654fM28318C = c5675j.m28318C("data")) == null) {
            return;
        }
        if (c5654fM28318C.size() > 0) {
            channelDetailsFragment.f25420h2 = true;
            channelDetailsFragment.m28928F3();
        } else {
            channelDetailsFragment.f25420h2 = false;
            channelDetailsFragment.m28928F3();
        }
        if (!channelDetailsFragment.f25415c2 || channelDetailsFragment.f25416d2 == channelDetailsFragment.f25420h2) {
            return;
        }
        C6137c.m30717c().m30731n(new C1757c(C1757c.a.FOLLOW_CHANNEL_CHANGED));
    }

    /* JADX INFO: renamed from: b4 */
    private void m28963b4() {
        mo17730E2(m28991N3());
    }

    /* JADX INFO: renamed from: c3 */
    public static /* synthetic */ void m28964c3(ChannelDetailsFragment channelDetailsFragment, C1167o c1167o, ArrayList arrayList) {
        channelDetailsFragment.getClass();
        c1167o.m5186L(0, arrayList);
        if (c1167o.mo5194p() <= 0) {
            channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25391E1);
            return;
        }
        int iM18549w = channelDetailsFragment.f25398L1.m18549w(channelDetailsFragment.f25391E1);
        if (iM18549w == -1) {
            return;
        }
        C3687O c3687o = new C3687O(AbstractC1641d.n.VOD_CHANNEL_ARCHIVED.ordinal(), new C3663E(channelDetailsFragment.f25387A1), c1167o);
        channelDetailsFragment.f25391E1 = c3687o;
        channelDetailsFragment.f25398L1.m18552z(iM18549w, c3687o);
    }

    /* JADX INFO: renamed from: c4 */
    private void m28965c4() {
        C5780c c5780c = new C5780c(new C0968j(m17243w()));
        C3766v c3766v = new C3766v();
        c3766v.m18787c(m17243w(), "t_for_transition");
        c5780c.m18743S(c3766v);
        c5780c.m18744T(false);
        m17612q2();
        new C3688P().m18402b0(false);
        C3734h c3734h = new C3734h();
        c3734h.m18593c(C3738j.class, c5780c);
        c3734h.m18593c(C3687O.class, new C3688P());
        this.f25398L1 = new C3724c(c3734h);
        this.f25400N1 = new C3738j(new C0967i(this.f25402P1, ""));
        this.f25413a2 = new C3724c();
        this.f25395I1 = new C3720a(1L);
        this.f25396J1 = new C3720a(2L, "FAVORITE");
        C3720a c3720a = new C3720a(3L, "N\\A");
        this.f25397K1 = c3720a;
        this.f25413a2.m18546t(c3720a);
        this.f25413a2.m18546t(this.f25395I1);
        this.f25413a2.m18546t(this.f25396J1);
        this.f25400N1.m18616n(this.f25413a2);
        this.f25398L1.m18546t(this.f25400N1);
        this.f25398L1.m18546t(this.f25391E1);
        this.f25398L1.m18546t(this.f25392F1);
        this.f25398L1.m18546t(this.f25393G1);
        this.f25398L1.m18546t(this.f25394H1);
        m17728C2(this.f25398L1);
        m28939P3();
        m28937O3();
        m28943R3();
        new Handler().postDelayed(new Runnable() { // from class: A6.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f252n.m17614s2();
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: d3 */
    public static /* synthetic */ void m28966d3(final ChannelDetailsFragment channelDetailsFragment, C5654f c5654f, C5675j c5675j, final C1167o c1167o) {
        if (channelDetailsFragment.m17216j0()) {
            final ArrayList arrayListM1171m = AbstractC0271b.m1171m(c5654f, AbstractC1641d.n.VOD_CHANNEL_UPLOADED, channelDetailsFragment.f25403Q1);
            String strM1162d = AbstractC0271b.m1162d(c5675j);
            if (!strM1162d.isEmpty()) {
                c1167o.f4653i = strM1162d;
            }
            AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: A6.n
                @Override // p102L2.AbstractC1541a.d
                /* JADX INFO: renamed from: a */
                public final void mo95a() {
                    ChannelDetailsFragment.m28936O2(this.f245a, c1167o, arrayListM1171m);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d4 */
    public void m28967d4() {
        if (this.f25421i2) {
            m28951V3();
        } else {
            m28959Z3();
        }
    }

    /* JADX INFO: renamed from: e3 */
    public static /* synthetic */ void m28968e3(ChannelDetailsFragment channelDetailsFragment, Exception exc, C5675j c5675j) {
        channelDetailsFragment.getClass();
        if (c5675j == null) {
            return;
        }
        try {
            C5654f c5654fM28182l = c5675j.m28317B("data").m28186v() ? null : c5675j.m28317B("data").m28182l();
            if (c5654fM28182l != null && c5654fM28182l.size() != 0) {
                channelDetailsFragment.m28957Y3();
                channelDetailsFragment.f25417e2 = AbstractC0271b.m1167i(c5654fM28182l.m28181z(0).m28183m(), AbstractC1641d.n.GAME);
                return;
            }
            channelDetailsFragment.m28955X3();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: f3 */
    public static /* synthetic */ void m28969f3(final ChannelDetailsFragment channelDetailsFragment, C5654f c5654f, C5675j c5675j, final C1167o c1167o) {
        if (channelDetailsFragment.m17216j0()) {
            final ArrayList arrayListM1171m = AbstractC0271b.m1171m(c5654f, AbstractC1641d.n.VOD_CHANNEL_HIGHLIGHTS, channelDetailsFragment.f25403Q1);
            String strM1162d = AbstractC0271b.m1162d(c5675j);
            if (!strM1162d.isEmpty()) {
                c1167o.f4653i = strM1162d;
            }
            AbstractC1639b0.m7720a(channelDetailsFragment.f25399M1, arrayListM1171m);
            AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: A6.k
                @Override // p102L2.AbstractC1541a.d
                /* JADX INFO: renamed from: a */
                public final void mo95a() {
                    ChannelDetailsFragment.m28952W2(this.f234a, c1167o, arrayListM1171m);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:38:0x0104  */
    /* JADX WARN: Code duplicated, block: B:42:0x0115  */
    /* JADX WARN: Code duplicated, block: B:43:0x012d  */
    /* JADX INFO: renamed from: g3 */
    public static /* synthetic */ void m28970g3(ChannelDetailsFragment channelDetailsFragment, C1385b c1385b) {
        boolean z8;
        View view;
        View view2;
        C3620i c3620i;
        String str;
        String str2;
        View view3;
        View view4;
        channelDetailsFragment.getClass();
        C1385b.d dVarM6281l = c1385b.m6281l();
        C1385b.d dVarM6277g = c1385b.m6277g();
        C1385b.d dVarM6278h = c1385b.m6278h();
        C1385b.d dVarM6279j = c1385b.m6279j();
        C1385b.d dVarM6276f = c1385b.m6276f();
        if (dVarM6281l == null || (view4 = channelDetailsFragment.f25407U1) == null) {
            if (dVarM6278h == null || (view = channelDetailsFragment.f25407U1) == null) {
                z8 = false;
            } else {
                view.setBackgroundColor(dVarM6278h.m6293e());
                channelDetailsFragment.m28961a4(dVarM6278h);
            }
            boolean z9 = z8;
            if (dVarM6277g == null && (view3 = channelDetailsFragment.f25409W1) != null) {
                view3.setBackgroundColor(dVarM6277g.m6293e());
                channelDetailsFragment.f25412Z1 = dVarM6277g.m6293e();
                channelDetailsFragment.f25410X1.setTextColor(dVarM6277g.m6290b());
                channelDetailsFragment.f25411Y1.setTextColor(dVarM6277g.m6290b());
                if (!z8) {
                    channelDetailsFragment.m28953W3(dVarM6277g);
                }
                if (!z9) {
                    channelDetailsFragment.m28961a4(dVarM6277g);
                }
            } else if (dVarM6279j == null && (view2 = channelDetailsFragment.f25409W1) != null) {
                view2.setBackgroundColor(dVarM6279j.m6293e());
                channelDetailsFragment.f25412Z1 = dVarM6279j.m6293e();
                channelDetailsFragment.f25410X1.setTextColor(dVarM6279j.m6290b());
                channelDetailsFragment.f25411Y1.setTextColor(dVarM6279j.m6290b());
            } else if (dVarM6277g == null && dVarM6279j == null && dVarM6281l != null) {
                try {
                    float[] fArrM6291c = dVarM6281l.m6291c();
                    float f9 = fArrM6291c[2];
                    C7333b c7333bM34568c = new C7332a(fArrM6291c[0], fArrM6291c[1], f9 / 2.0f, 1.0f).m34568c();
                    C7333b c7333bM34568c2 = new C7332a(fArrM6291c[0], fArrM6291c[1], f9 / 4.0f, 1.0f).m34568c();
                    int iRgb = Color.rgb(c7333bM34568c.m34571c(), c7333bM34568c.m34570b(), c7333bM34568c.m34569a());
                    channelDetailsFragment.f25409W1.setBackgroundColor(iRgb);
                    channelDetailsFragment.f25412Z1 = iRgb;
                    channelDetailsFragment.f25419g2.m17756j(Color.rgb(c7333bM34568c2.m34571c(), c7333bM34568c2.m34570b(), c7333bM34568c2.m34569a()));
                } catch (Exception e9) {
                    e9.printStackTrace();
                    AbstractC1642e.m7753b(e9);
                }
            }
            c3620i = channelDetailsFragment.f25419g2;
            if (c3620i != null) {
                if (dVarM6276f != null) {
                    c3620i.m17756j(dVarM6276f.m6293e());
                    str2 = channelDetailsFragment.f25404R1;
                    if (str2 != null || str2.isEmpty()) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1920, 540, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.eraseColor(dVarM6276f.m6293e());
                        channelDetailsFragment.f25419g2.m17749c();
                        channelDetailsFragment.f25419g2.m17755i(bitmapCreateBitmap);
                    }
                } else if (dVarM6281l != null && ((str = channelDetailsFragment.f25404R1) == null || str.isEmpty())) {
                    float[] fArrM6291c2 = dVarM6281l.m6291c();
                    C7333b c7333bM34568c3 = new C7332a(fArrM6291c2[0], fArrM6291c2[1], fArrM6291c2[2] / 4.0f, 1.0f).m34568c();
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(1920, 540, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap2.eraseColor(Color.rgb(c7333bM34568c3.m34571c(), c7333bM34568c3.m34570b(), c7333bM34568c3.m34569a()));
                    channelDetailsFragment.f25419g2.m17749c();
                    channelDetailsFragment.f25419g2.m17755i(bitmapCreateBitmap2);
                    channelDetailsFragment.f25419g2.m17756j(Color.rgb(c7333bM34568c3.m34571c(), c7333bM34568c3.m34570b(), c7333bM34568c3.m34569a()));
                }
            }
            channelDetailsFragment.m28930H3();
        }
        view4.setBackgroundColor(dVarM6281l.m6293e());
        channelDetailsFragment.m28961a4(dVarM6281l);
        z8 = true;
        boolean z10 = z8;
        if (dVarM6277g == null) {
            if (dVarM6279j == null) {
                if (dVarM6277g == null) {
                    float[] fArrM6291c3 = dVarM6281l.m6291c();
                    float f10 = fArrM6291c3[2];
                    C7333b c7333bM34568c4 = new C7332a(fArrM6291c3[0], fArrM6291c3[1], f10 / 2.0f, 1.0f).m34568c();
                    C7333b c7333bM34568c5 = new C7332a(fArrM6291c3[0], fArrM6291c3[1], f10 / 4.0f, 1.0f).m34568c();
                    int iRgb2 = Color.rgb(c7333bM34568c4.m34571c(), c7333bM34568c4.m34570b(), c7333bM34568c4.m34569a());
                    channelDetailsFragment.f25409W1.setBackgroundColor(iRgb2);
                    channelDetailsFragment.f25412Z1 = iRgb2;
                    channelDetailsFragment.f25419g2.m17756j(Color.rgb(c7333bM34568c5.m34571c(), c7333bM34568c5.m34570b(), c7333bM34568c5.m34569a()));
                }
            } else if (dVarM6277g == null) {
                float[] fArrM6291c4 = dVarM6281l.m6291c();
                float f11 = fArrM6291c4[2];
                C7333b c7333bM34568c6 = new C7332a(fArrM6291c4[0], fArrM6291c4[1], f11 / 2.0f, 1.0f).m34568c();
                C7333b c7333bM34568c7 = new C7332a(fArrM6291c4[0], fArrM6291c4[1], f11 / 4.0f, 1.0f).m34568c();
                int iRgb3 = Color.rgb(c7333bM34568c6.m34571c(), c7333bM34568c6.m34570b(), c7333bM34568c6.m34569a());
                channelDetailsFragment.f25409W1.setBackgroundColor(iRgb3);
                channelDetailsFragment.f25412Z1 = iRgb3;
                channelDetailsFragment.f25419g2.m17756j(Color.rgb(c7333bM34568c7.m34571c(), c7333bM34568c7.m34570b(), c7333bM34568c7.m34569a()));
            }
        } else if (dVarM6279j == null) {
            if (dVarM6277g == null) {
                float[] fArrM6291c5 = dVarM6281l.m6291c();
                float f12 = fArrM6291c5[2];
                C7333b c7333bM34568c8 = new C7332a(fArrM6291c5[0], fArrM6291c5[1], f12 / 2.0f, 1.0f).m34568c();
                C7333b c7333bM34568c9 = new C7332a(fArrM6291c5[0], fArrM6291c5[1], f12 / 4.0f, 1.0f).m34568c();
                int iRgb4 = Color.rgb(c7333bM34568c8.m34571c(), c7333bM34568c8.m34570b(), c7333bM34568c8.m34569a());
                channelDetailsFragment.f25409W1.setBackgroundColor(iRgb4);
                channelDetailsFragment.f25412Z1 = iRgb4;
                channelDetailsFragment.f25419g2.m17756j(Color.rgb(c7333bM34568c9.m34571c(), c7333bM34568c9.m34570b(), c7333bM34568c9.m34569a()));
            }
        } else if (dVarM6277g == null) {
            float[] fArrM6291c6 = dVarM6281l.m6291c();
            float f13 = fArrM6291c6[2];
            C7333b c7333bM34568c10 = new C7332a(fArrM6291c6[0], fArrM6291c6[1], f13 / 2.0f, 1.0f).m34568c();
            C7333b c7333bM34568c11 = new C7332a(fArrM6291c6[0], fArrM6291c6[1], f13 / 4.0f, 1.0f).m34568c();
            int iRgb5 = Color.rgb(c7333bM34568c10.m34571c(), c7333bM34568c10.m34570b(), c7333bM34568c10.m34569a());
            channelDetailsFragment.f25409W1.setBackgroundColor(iRgb5);
            channelDetailsFragment.f25412Z1 = iRgb5;
            channelDetailsFragment.f25419g2.m17756j(Color.rgb(c7333bM34568c11.m34571c(), c7333bM34568c11.m34570b(), c7333bM34568c11.m34569a()));
        }
        c3620i = channelDetailsFragment.f25419g2;
        if (c3620i != null) {
            if (dVarM6276f != null) {
                c3620i.m17756j(dVarM6276f.m6293e());
                str2 = channelDetailsFragment.f25404R1;
                if (str2 != null) {
                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(1920, 540, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap3.eraseColor(dVarM6276f.m6293e());
                    channelDetailsFragment.f25419g2.m17749c();
                    channelDetailsFragment.f25419g2.m17755i(bitmapCreateBitmap3);
                } else {
                    Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(1920, 540, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap4.eraseColor(dVarM6276f.m6293e());
                    channelDetailsFragment.f25419g2.m17749c();
                    channelDetailsFragment.f25419g2.m17755i(bitmapCreateBitmap4);
                }
            } else if (dVarM6281l != null) {
                float[] fArrM6291c7 = dVarM6281l.m6291c();
                C7333b c7333bM34568c12 = new C7332a(fArrM6291c7[0], fArrM6291c7[1], fArrM6291c7[2] / 4.0f, 1.0f).m34568c();
                Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(1920, 540, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap5.eraseColor(Color.rgb(c7333bM34568c12.m34571c(), c7333bM34568c12.m34570b(), c7333bM34568c12.m34569a()));
                channelDetailsFragment.f25419g2.m17749c();
                channelDetailsFragment.f25419g2.m17755i(bitmapCreateBitmap5);
                channelDetailsFragment.f25419g2.m17756j(Color.rgb(c7333bM34568c12.m34571c(), c7333bM34568c12.m34570b(), c7333bM34568c12.m34569a()));
            }
        }
        channelDetailsFragment.m28930H3();
    }

    /* JADX INFO: renamed from: h3 */
    public static /* synthetic */ void m28971h3(int i8, C1385b.d dVar, View view, boolean z8) {
        if (z8) {
            view.setBackgroundColor(i8);
            ((Button) view).setTextColor(-1);
        } else {
            view.setBackgroundColor(0);
            ((Button) view).setTextColor(dVar.m6290b());
        }
    }

    /* JADX INFO: renamed from: i3 */
    public static /* synthetic */ void m28972i3(ChannelDetailsFragment channelDetailsFragment, C1167o c1167o, ArrayList arrayList) {
        channelDetailsFragment.getClass();
        c1167o.m5186L(0, arrayList);
        if (c1167o.mo5194p() <= 0) {
            channelDetailsFragment.f25398L1.m18551y(channelDetailsFragment.f25394H1);
            return;
        }
        int iM18549w = channelDetailsFragment.f25398L1.m18549w(channelDetailsFragment.f25394H1);
        if (iM18549w == -1) {
            return;
        }
        C3687O c3687o = new C3687O(AbstractC1641d.n.VOD_CHANNEL_CLIPS.ordinal(), new C3663E(channelDetailsFragment.f25390D1), c1167o);
        channelDetailsFragment.f25394H1 = c3687o;
        channelDetailsFragment.f25398L1.m18552z(iM18549w, c3687o);
    }

    @Override // androidx.leanback.app.C3619h
    /* JADX INFO: renamed from: A2 */
    protected void mo17726A2(AbstractC3764u abstractC3764u, AbstractC3764u.d dVar, int i8, int i9, int i10) {
        super.mo17726A2(abstractC3764u, dVar, i8, i9, i10);
        View view = dVar.f16892n;
        if (i9 == 0) {
            View viewFindViewById = view.findViewById(AbstractC6596g.f29145u);
            viewFindViewById.getLayoutParams().height = AbstractC1639b0.m7724e(this.f25418f2, this.f25401O1);
            viewFindViewById.requestLayout();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: E0 */
    public void mo14116E0() {
        this.f25398L1.m18548v();
        super.mo14116E0();
    }

    @Override // androidx.leanback.app.C3619h
    /* JADX INFO: renamed from: E2 */
    public void mo17730E2(InterfaceC3730f interfaceC3730f) {
        super.mo17730E2(interfaceC3730f);
    }

    /* JADX INFO: renamed from: K3 */
    public void m28990K3(final Bitmap bitmap) {
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: A6.w
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                ChannelDetailsFragment.m28960a3(this.f274a, bitmap);
            }
        });
    }

    /* JADX INFO: renamed from: N3 */
    protected InterfaceC3717X m28991N3() {
        return new C5781d();
    }

    @Override // androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
        super.mo14118V0(bundle);
        bundle.putString("channel_name", this.f25402P1);
        bundle.putString("logo_image", this.f25403Q1);
        bundle.putString("banner_image", this.f25404R1);
        bundle.putString("details_text", this.f25405S1);
        bundle.putString("channel_id", this.f25406T1);
    }

    @Override // androidx.leanback.app.C3619h, androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: W0 */
    public void mo14119W0() {
        super.mo14119W0();
    }

    @Override // androidx.leanback.app.C3619h, androidx.leanback.app.AbstractC3615d, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        String str;
        super.mo14123z0(bundle);
        this.f25399M1 = m17243w().getApplicationContext();
        this.f25387A1 = m17206c0(AbstractC5844p.f26058R0);
        this.f25388B1 = m17206c0(AbstractC5844p.f26052P0);
        this.f25389C1 = m17206c0(AbstractC5844p.f26076X0);
        this.f25390D1 = m17206c0(AbstractC5844p.f26028H0);
        this.f25391E1 = new C3687O(AbstractC1641d.n.VOD_CHANNEL_ARCHIVED.ordinal(), new C3663E(this.f25387A1), new C3724c());
        this.f25392F1 = new C3687O(AbstractC1641d.n.VOD_CHANNEL_HIGHLIGHTS.ordinal(), new C3663E(this.f25388B1), new C3724c());
        this.f25393G1 = new C3687O(AbstractC1641d.n.VOD_CHANNEL_UPLOADED.ordinal(), new C3663E(this.f25389C1), new C3724c());
        this.f25394H1 = new C3687O(AbstractC1641d.n.VOD_CHANNEL_CLIPS.ordinal(), new C3663E(this.f25390D1), new C3724c());
        this.f25401O1 = new DisplayMetrics();
        m17243w().getWindowManager().getDefaultDisplay().getMetrics(this.f25401O1);
        C0358h c0358h = (C0358h) m17243w().getIntent().getSerializableExtra(m17197W().getString(AbstractC5844p.f26054Q));
        this.f25414b2 = c0358h;
        this.f25402P1 = c0358h.m1531j();
        this.f25403Q1 = this.f25414b2.m1517c();
        this.f25404R1 = this.f25414b2.m1519d();
        C0358h c0358h2 = this.f25414b2;
        if (c0358h2 != null) {
            try {
                if (c0358h2.m1488J() != null && !this.f25414b2.m1488J().isEmpty()) {
                    this.f25405S1 = "Title: " + this.f25414b2.m1488J() + "\n\n";
                }
                if (this.f25414b2.m1543p() != null && !this.f25414b2.m1543p().isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f25405S1);
                    if (this.f25414b2.m1543p().length() > 0) {
                        str = "Description: " + this.f25414b2.m1543p();
                    } else {
                        str = "";
                    }
                    sb.append(str);
                    this.f25405S1 = sb.toString();
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                this.f25405S1 = "";
            }
            this.f25406T1 = this.f25414b2.m1561y() + "";
        }
        this.f25422j2 = m17251z1(new C6049c(), new InterfaceC5948b() { // from class: A6.a
            @Override // p277e.InterfaceC5948b
            /* JADX INFO: renamed from: a */
            public final void mo97a(Object obj) {
                ChannelDetailsFragment.m28948U2(this.f187a, (C5947a) obj);
            }
        });
        m28965c4();
        m28963b4();
    }
}
