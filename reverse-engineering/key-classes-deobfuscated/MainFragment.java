package com.s0und.s0undtv.fragments;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.util.TypedValue;
import android.view.View;
import androidx.leanback.app.C3613b;
import androidx.leanback.app.C3617f;
import androidx.leanback.app.C3622k;
import androidx.leanback.app.C3627p;
import androidx.leanback.widget.AbstractC3727d0;
import androidx.leanback.widget.AbstractC3741k0;
import androidx.leanback.widget.AbstractC3744m;
import androidx.leanback.widget.AbstractC3747n0;
import androidx.leanback.widget.C3663E;
import androidx.leanback.widget.C3685M;
import androidx.leanback.widget.C3687O;
import androidx.leanback.widget.C3688P;
import androidx.leanback.widget.C3724c;
import androidx.leanback.widget.C3767v0;
import androidx.leanback.widget.InterfaceC3717X;
import androidx.leanback.widget.InterfaceC3718Y;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.preference.C4032f;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.C4450n;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.AbstractC5839k;
import com.s0und.s0undtv.AbstractC5841m;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.activities.AboutActivity;
import com.s0und.s0undtv.activities.AltLoginActivity;
import com.s0und.s0undtv.activities.AltLoginV2Activity;
import com.s0und.s0undtv.activities.ChangeLogActivity;
import com.s0und.s0undtv.activities.ChannelDetailsActivity;
import com.s0und.s0undtv.activities.DeviceCodeLoginActivity;
import com.s0und.s0undtv.activities.LoginActivity;
import com.s0und.s0undtv.activities.LoginTurboActivity;
import com.s0und.s0undtv.activities.LogoutDialogActivity;
import com.s0und.s0undtv.activities.OnboardingActivity;
import com.s0und.s0undtv.activities.PlayerActivity;
import com.s0und.s0undtv.activities.PrivacyPolicyActivity;
import com.s0und.s0undtv.activities.SearchActivity;
import com.s0und.s0undtv.activities.SettingsActivity;
import com.s0und.s0undtv.activities.StreamCategoryActivity;
import com.s0und.s0undtv.activities.VODPlayerActivity;
import com.s0und.s0undtv.database.AppDatabase;
import com.s0und.s0undtv.fragments.MainFragment;
import com.s0und.s0undtv.helpers.C5829a;
import com.s0und.s0undtv.helpers.C5834f;
import com.s0und.s0undtv.helpers.UpdateHelper;
import com.s0und.s0undtv.notification.NotificationService;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.joda.time.DateTime;
import org.joda.time.DateTimeConstants;
import org.joda.time.DateTimeZone;
import org.joda.time.Days;
import org.joda.time.Minutes;
import org.joda.time.Period;
import org.joda.time.ReadableInstant;
import p025C6.AbstractC0270a;
import p025C6.AbstractC0271b;
import p027D.AbstractC0274b;
import p034D6.C0358h;
import p043E6.C0416b;
import p043E6.C0429o;
import p061G6.C0737e;
import p070H6.C0964f;
import p070H6.C0971m;
import p070H6.C0972n;
import p070H6.C0974p;
import p079I6.C1167o;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1638b;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.AbstractC1653p;
import p115M6.EnumC1619I;
import p115M6.InterfaceC1613C;
import p117N.AbstractC1687p;
import p124N6.C1756b;
import p124N6.C1757c;
import p124N6.C1758d;
import p174T2.AbstractC2441l;
import p277e.AbstractC5949c;
import p277e.C5947a;
import p277e.InterfaceC5948b;
import p287f.C6049c;
import p296f8.C6137c;
import p296f8.InterfaceC6147m;
import p330j3.C6471h;
import p339k3.AbstractC6524c;
import p348l3.InterfaceC6572b;
import p357m3.C6626b;
import p433u6.AbstractC7439f;
import p433u6.AbstractC7440g;
import p433u6.AbstractC7441h;
import p433u6.AbstractC7451r;
import p433u6.AbstractC7454u;
import p433u6.InterfaceC7445l;
import p433u6.InterfaceC7446m;
import p433u6.InterfaceC7448o;
import p433u6.InterfaceC7450q;
import p433u6.InterfaceC7455v;
import p460x6.AbstractC7803o;
import p469y6.C7933j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class MainFragment extends C5807b {

    /* JADX INFO: renamed from: v2 */
    private static final AbstractC1641d.n[] f25449v2 = {AbstractC1641d.n.LIVE_CHANNEL_HISTORY, AbstractC1641d.n.FOLLOWED, AbstractC1641d.n.FOLLOWED_GAMES, AbstractC1641d.n.PAST_BROADCAST, AbstractC1641d.n.FOLLOWED_CHANNELS, AbstractC1641d.n.VOD_HISTORY, AbstractC1641d.n.LANGUAGE, AbstractC1641d.n.TOP_GAMES, AbstractC1641d.n.TOP_STREAMS, AbstractC1641d.n.SETTINGS};

    /* JADX INFO: renamed from: w2 */
    private static final AbstractC3744m f25450w2 = new C5786a();

    /* JADX INFO: renamed from: c2 */
    private C3724c f25451c2;

    /* JADX INFO: renamed from: h2 */
    private AbstractC3727d0 f25456h2;

    /* JADX INFO: renamed from: j2 */
    private C0971m f25458j2;

    /* JADX INFO: renamed from: p2 */
    private UpdateHelper f25464p2;

    /* JADX INFO: renamed from: q2 */
    DateTime f25465q2;

    /* JADX INFO: renamed from: r2 */
    AbstractC5949c f25466r2;

    /* JADX INFO: renamed from: s2 */
    AbstractC5949c f25467s2;

    /* JADX INFO: renamed from: t2 */
    AbstractC5949c f25468t2;

    /* JADX INFO: renamed from: u2 */
    AbstractC5949c f25469u2;

    /* JADX INFO: renamed from: d2 */
    private final Map f25452d2 = new EnumMap(AbstractC1641d.n.class);

    /* JADX INFO: renamed from: e2 */
    private final Map f25453e2 = new EnumMap(AbstractC1641d.n.class);

    /* JADX INFO: renamed from: f2 */
    private final Set f25454f2 = EnumSet.noneOf(AbstractC1641d.n.class);

    /* JADX INFO: renamed from: g2 */
    private final Map f25455g2 = new EnumMap(AbstractC1641d.b.class);

    /* JADX INFO: renamed from: i2 */
    private String f25457i2 = "";

    /* JADX INFO: renamed from: k2 */
    private boolean f25459k2 = false;

    /* JADX INFO: renamed from: l2 */
    private boolean f25460l2 = true;

    /* JADX INFO: renamed from: m2 */
    private boolean f25461m2 = false;

    /* JADX INFO: renamed from: n2 */
    private int f25462n2 = 0;

    /* JADX INFO: renamed from: o2 */
    private boolean f25463o2 = false;

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.MainFragment$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5786a extends AbstractC3744m {
        C5786a() {
        }

        @Override // androidx.leanback.widget.AbstractC3744m
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo17966a(C0358h c0358h, C0358h c0358h2) {
            return Objects.equals(c0358h.m1488J(), c0358h2.m1488J()) && Objects.equals(c0358h.m1531j(), c0358h2.m1531j()) && Objects.equals(c0358h.m1551t(), c0358h2.m1551t()) && Objects.equals(c0358h.m1504R(), c0358h2.m1504R()) && Objects.equals(c0358h.m1492L(), c0358h2.m1492L()) && Objects.equals(c0358h.m1523f(), c0358h2.m1523f()) && Objects.equals(c0358h.m1517c(), c0358h2.m1517c()) && c0358h.m1508V() == c0358h2.m1508V() && c0358h.m1506T() == c0358h2.m1506T() && Objects.equals(c0358h.m1498O(), c0358h2.m1498O()) && c0358h.m1496N() == c0358h2.m1496N();
        }

        @Override // androidx.leanback.widget.AbstractC3744m
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo17967b(C0358h c0358h, C0358h c0358h2) {
            return c0358h.m1527h() == c0358h2.m1527h() && c0358h.m1561y() == c0358h2.m1561y() && c0358h.m1553u() == c0358h2.m1553u() && c0358h.m1507U() == c0358h2.m1507U() && c0358h.m1521e() == c0358h2.m1521e();
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.MainFragment$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5787b implements AbstractC1653p.a {
        C5787b() {
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: a */
        public void mo7860a(String str) {
            MainFragment.this.m29035A5(str);
            MainFragment.this.m29101k5();
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: b */
        public void mo7861b() {
            MainFragment.this.m29035A5("");
            MainFragment.this.m29101k5();
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: c */
        public void mo7862c() {
            MainFragment.this.m29035A5("");
            MainFragment.this.m29103l5();
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: d */
        public void mo7863d() {
            MainFragment mainFragment = MainFragment.this;
            mainFragment.m29035A5(mainFragment.m17206c0(AbstractC5844p.f26045N));
            MainFragment.this.m29101k5();
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.MainFragment$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5789d extends C3617f.n {
        C5789d() {
        }

        @Override // androidx.leanback.app.C3617f.n
        /* JADX INFO: renamed from: a */
        public void mo17681a(boolean z8) {
            super.mo17681a(z8);
        }

        @Override // androidx.leanback.app.C3617f.n
        /* JADX INFO: renamed from: b */
        public void mo17682b(boolean z8) {
            super.mo17682b(z8);
            if (MainFragment.this.m17644G2()) {
                MainFragment.this.m29292q3();
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.MainFragment$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5790e implements InterfaceC3718Y {
        C5790e() {
        }

        @Override // androidx.leanback.widget.InterfaceC3732g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo17703a(AbstractC3727d0.a aVar, Object obj, AbstractC3747n0.b bVar, AbstractC3741k0 abstractC3741k0) {
            if (MainFragment.this.m17216j0()) {
                if ((obj instanceof C0358h) && ((C0358h) obj).m1527h() != AbstractC1641d.b.STREAM) {
                    MainFragment.this.m29292q3();
                }
                if (obj instanceof C0971m) {
                    MainFragment.this.m29292q3();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.MainFragment$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5791f implements InterfaceC3717X {
        C5791f() {
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m29140b(C5791f c5791f, Exception exc, C5675j c5675j) {
            C0358h c0358hM1168j;
            c5791f.getClass();
            if (c5675j == null || (c0358hM1168j = AbstractC0271b.m1168j(c5675j)) == null) {
                return;
            }
            MainFragment mainFragment = MainFragment.this;
            if (mainFragment.f25556J1 == null || mainFragment.m17243w() == null) {
                return;
            }
            MainFragment.this.f25465q2 = DateTime.now();
            Intent intent = new Intent(MainFragment.this.f25556J1, (Class<?>) ChannelDetailsActivity.class);
            intent.putExtra(MainFragment.this.m17206c0(AbstractC5844p.f26054Q), c0358hM1168j);
            MainFragment.this.f25468t2.m29870a(intent);
        }

        @Override // androidx.leanback.widget.InterfaceC3730f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo17868a(AbstractC3727d0.a aVar, Object obj, AbstractC3747n0.b bVar, AbstractC3741k0 abstractC3741k0) {
            if (MainFragment.this.m17216j0()) {
                if (obj instanceof C0358h) {
                    C0358h c0358h = (C0358h) obj;
                    int i8 = C5792g.f25476b[c0358h.m1527h().ordinal()];
                    if (i8 == 1) {
                        MainFragment.this.m29298w3();
                        if (MainFragment.this.m29039D4()) {
                            return;
                        }
                        MainFragment.this.f25465q2 = DateTime.now();
                        Intent intent = (!AbstractC1640c.f7066P || (AbstractC1687p.m7992a(Locale.getDefault()) == 0 ? (byte) 1 : (byte) 0) == 0) ? new Intent(MainFragment.this.m17243w(), (Class<?>) PlayerActivity.class) : new Intent(MainFragment.this.m17243w(), (Class<?>) OnboardingActivity.class);
                        intent.putExtra(MainFragment.this.m17206c0(AbstractC5844p.f26054Q), c0358h);
                        intent.setFlags(131072);
                        MainFragment.this.f25468t2.m29870a(intent);
                        return;
                    }
                    if (i8 != 2) {
                        if (i8 == 3) {
                            MainFragment.this.f25465q2 = DateTime.now();
                            Intent intent2 = new Intent(MainFragment.this.m17243w(), (Class<?>) ChannelDetailsActivity.class);
                            intent2.putExtra(MainFragment.this.m17206c0(AbstractC5844p.f26054Q), c0358h);
                            MainFragment.this.f25468t2.m29870a(intent2);
                            return;
                        }
                        if (i8 != 4) {
                            return;
                        }
                        MainFragment.this.f25465q2 = DateTime.now();
                        Intent intent3 = new Intent(MainFragment.this.m17243w(), (Class<?>) VODPlayerActivity.class);
                        intent3.setFlags(131072);
                        intent3.putExtra(MainFragment.this.m17206c0(AbstractC5844p.f26054Q), c0358h);
                        MainFragment.this.f25468t2.m29870a(intent3);
                        return;
                    }
                    MainFragment.this.f25465q2 = DateTime.now();
                    Intent intent4 = new Intent(MainFragment.this.m17243w(), (Class<?>) StreamCategoryActivity.class);
                    intent4.putExtra("game", c0358h);
                    try {
                        intent4.putExtra("background-url", new URI(c0358h.m1525g()));
                    } catch (URISyntaxException e9) {
                        e9.printStackTrace();
                        AbstractC1642e.m7753b(e9);
                    }
                    intent4.putExtra("activity-title", c0358h.m1488J() + " (" + c0358h.m1504R() + ")");
                    MainFragment.this.f25467s2.m29870a(intent4);
                    return;
                }
                if (obj instanceof C0971m) {
                    C0971m c0971m = (C0971m) obj;
                    String strM4213a = c0971m.m4213a();
                    strM4213a.getClass();
                    switch (strM4213a) {
                        case "Logout":
                            MainFragment.this.m29047H4();
                            break;
                        case "Refresh":
                            MainFragment.this.m29126x4();
                            MainFragment.this.m29053K4();
                            break;
                        case "Login with Turbo":
                            MainFragment.this.m29045G4();
                            break;
                        case "Changelog":
                            MainFragment.this.m29037C4();
                            break;
                        case "Preview audio":
                            MainFragment.this.m29290o3();
                            break;
                        case "Privacy policy":
                            MainFragment.this.m29049I4();
                            break;
                        case "Test":
                            MainFragment.this.m29045G4();
                            break;
                        case "About":
                            MainFragment.this.m29034A4();
                            break;
                        case "Login (LAN)":
                            MainFragment.this.m29041E4();
                            break;
                        case "Login (Web)":
                            MainFragment.this.m29043F4();
                            break;
                        case "Settings":
                            MainFragment.this.m29051J4();
                            break;
                        case "Login (Preferred)":
                            MainFragment.this.m29036B4();
                            break;
                    }
                    if (c0971m.m4215c()) {
                        AbstractC0270a.m1158z(MainFragment.this.f25556J1, AbstractC1640c.f7081c, new InterfaceC1613C() { // from class: com.s0und.s0undtv.fragments.o
                            @Override // p115M6.InterfaceC1613C
                            /* JADX INFO: renamed from: a */
                            public final void mo87a(Exception exc, Object obj2) {
                                MainFragment.C5791f.m29140b(this.f25602a, exc, (C5675j) obj2);
                            }
                        });
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.MainFragment$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class C5792g {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f25475a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f25476b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f25477c;

        static {
            int[] iArr = new int[C1757c.a.values().length];
            f25477c = iArr;
            try {
                iArr[C1757c.a.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25477c[C1757c.a.SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25477c[C1757c.a.FOLLOW_CHANNEL_CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25477c[C1757c.a.FAVORITE_CHANGED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25477c[C1757c.a.FOLLOW_GAME_CHANGED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25477c[C1757c.a.CONTEXT_MENU.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25477c[C1757c.a.TEST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[AbstractC1641d.b.values().length];
            f25476b = iArr2;
            try {
                iArr2[AbstractC1641d.b.STREAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25476b[AbstractC1641d.b.GAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25476b[AbstractC1641d.b.CHANNEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f25476b[AbstractC1641d.b.VOD.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr3 = new int[AbstractC1641d.n.values().length];
            f25475a = iArr3;
            try {
                iArr3[AbstractC1641d.n.LIVE_CHANNEL_HISTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f25475a[AbstractC1641d.n.FOLLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f25475a[AbstractC1641d.n.LANGUAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f25475a[AbstractC1641d.n.TOP_STREAMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f25475a[AbstractC1641d.n.FOLLOWED_GAMES.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f25475a[AbstractC1641d.n.TOP_GAMES.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f25475a[AbstractC1641d.n.FOLLOWED_CHANNELS.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f25475a[AbstractC1641d.n.PAST_BROADCAST.ordinal()] = 8;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f25475a[AbstractC1641d.n.VOD_HISTORY.ordinal()] = 9;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f25475a[AbstractC1641d.n.SETTINGS.ordinal()] = 10;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.MainFragment$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class C5793h {

        /* JADX INFO: renamed from: a */
        private final boolean f25478a;

        /* JADX INFO: renamed from: b */
        private int f25479b = 0;

        /* JADX INFO: renamed from: c */
        private boolean f25480c = false;

        C5793h(boolean z8) {
            this.f25478a = z8;
        }

        /* JADX INFO: renamed from: e */
        private void m29143e() {
            if (!this.f25480c || this.f25479b > 0) {
                return;
            }
            if (this.f25478a) {
                MainFragment.this.f25459k2 = false;
            }
            if (MainFragment.this.m17216j0()) {
                try {
                    MainFragment.this.m29111p5();
                } catch (Exception e9) {
                    e9.printStackTrace();
                    AbstractC1642e.m7753b(e9);
                }
                if (this.f25478a && MainFragment.this.f25460l2) {
                    MainFragment.this.f25460l2 = false;
                    MainFragment.this.m29126x4();
                }
                MainFragment mainFragment = MainFragment.this;
                if (mainFragment.f25565S1) {
                    mainFragment.m29295t3();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: b */
        public void m29144b(AbstractC1641d.n nVar, List list, String str) {
            m29145c(nVar, list, str, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: c */
        public void m29145c(final AbstractC1641d.n nVar, final List list, final String str, final String str2) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: com.s0und.s0undtv.fragments.p
                    @Override // p102L2.AbstractC1541a.d
                    /* JADX INFO: renamed from: a */
                    public final void mo95a() {
                        this.f25603a.m29145c(nVar, list, str, str2);
                    }
                });
                return;
            }
            if (MainFragment.this.f25453e2.get(nVar) == this) {
                MainFragment.this.f25453e2.remove(nVar);
                try {
                    if (MainFragment.this.m17216j0()) {
                        MainFragment.this.m29064Q4(nVar, list, str, str2);
                    }
                } catch (Exception e9) {
                    e9.printStackTrace();
                    AbstractC1642e.m7753b(e9);
                }
            }
            this.f25479b--;
            m29143e();
        }

        /* JADX INFO: renamed from: d */
        void m29146d(AbstractC1641d.n nVar) {
            m29145c(nVar, Collections.EMPTY_LIST, null, null);
        }

        /* JADX INFO: renamed from: f */
        void m29147f(AbstractC1641d.n nVar) {
            this.f25479b++;
            MainFragment.this.f25453e2.put(nVar, this);
        }

        /* JADX INFO: renamed from: g */
        void m29148g() {
            this.f25480c = true;
            m29143e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A4 */
    public void m29034A4() {
        if (m17216j0()) {
            m17192T1(new Intent(m17243w(), (Class<?>) AboutActivity.class), ActivityOptions.makeSceneTransitionAnimation(m17243w(), new Pair[0]).toBundle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A5 */
    public void m29035A5(String str) {
        if (m17216j0()) {
            if (str.length() > 0) {
                m17625d2(str);
                return;
            }
            if (!AbstractC1640c.f7086g) {
                m17625d2(m17206c0(AbstractC5844p.f26048O));
            } else if (AbstractC1640c.m7726b()) {
                m17625d2(m17206c0(AbstractC5844p.f26051P));
            } else {
                m17625d2("");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B4 */
    public void m29036B4() {
        if (m17216j0()) {
            this.f25466r2.m29870a(new Intent(m17243w(), (Class<?>) DeviceCodeLoginActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C4 */
    public void m29037C4() {
        if (m17216j0()) {
            m29056M4();
            this.f25469u2.m29870a(new Intent(m17243w(), (Class<?>) ChangeLogActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D4 */
    public boolean m29039D4() {
        if (!AbstractC1640c.m7726b()) {
            return false;
        }
        m29037C4();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E4 */
    public void m29041E4() {
        if (m17216j0()) {
            this.f25466r2.m29870a(new Intent(m17243w(), (Class<?>) AltLoginV2Activity.class));
        }
    }

    /* JADX INFO: renamed from: F3 */
    public static /* synthetic */ void m29042F3(MainFragment mainFragment, C5947a c5947a) {
        mainFragment.m29293r3();
        mainFragment.m29120u4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F4 */
    public void m29043F4() {
        if (m17216j0()) {
            this.f25466r2.m29870a(new Intent(m17243w(), (Class<?>) LoginActivity.class));
        }
    }

    /* JADX INFO: renamed from: G3 */
    public static /* synthetic */ void m29044G3(MainFragment mainFragment, C5793h c5793h, List list) {
        mainFragment.getClass();
        c5793h.m29144b(AbstractC1641d.n.FOLLOWED_CHANNELS, list, mainFragment.f25556J1.getString(AbstractC5844p.f26037K0, Integer.valueOf(list.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G4 */
    public void m29045G4() {
        if (m17216j0()) {
            Intent intent = new Intent(m17243w(), (Class<?>) LoginTurboActivity.class);
            m29126x4();
            this.f25466r2.m29870a(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H4 */
    public void m29047H4() {
        if (m17216j0()) {
            this.f25466r2.m29870a(new Intent(m17243w(), (Class<?>) LogoutDialogActivity.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I4 */
    public void m29049I4() {
        if (m17216j0()) {
            m17192T1(new Intent(m17243w(), (Class<?>) PrivacyPolicyActivity.class), ActivityOptions.makeSceneTransitionAnimation(m17243w(), new Pair[0]).toBundle());
        }
    }

    /* JADX INFO: renamed from: J3 */
    public static /* synthetic */ void m29050J3(MainFragment mainFragment, AtomicBoolean atomicBoolean) {
        mainFragment.getClass();
        if (atomicBoolean.get()) {
            Context context = mainFragment.f25556J1;
            new C0416b(context, context.getString(AbstractC5844p.f26091b2), new C0429o(20.0f, 5, 4000L), 1);
        }
        if (mainFragment.m17216j0() && mainFragment.m29097i5(AbstractC1641d.n.VOD_HISTORY)) {
            C5793h c5793h = mainFragment.new C5793h(false);
            mainFragment.m29093g5(c5793h);
            c5793h.m29148g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J4 */
    public void m29051J4() {
        if (m17216j0()) {
            Intent intent = new Intent(m17243w(), (Class<?>) SettingsActivity.class);
            m29126x4();
            this.f25466r2.m29870a(intent);
        }
    }

    /* JADX INFO: renamed from: K3 */
    public static /* synthetic */ int m29052K3(C0358h c0358h, C0358h c0358h2) {
        return c0358h2.m1505S() - c0358h.m1505S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K4 */
    public void m29053K4() {
        if (!this.f25459k2 && m17216j0()) {
            this.f25459k2 = true;
            m29129z4();
            this.f25464p2 = new C5829a(this.f25556J1);
            AbstractC1653p.m7850f(this.f25556J1);
            AbstractC1653p.m7856l(this.f25556J1, new C5787b());
        }
    }

    /* JADX INFO: renamed from: L3 */
    public static /* synthetic */ void m29054L3(MainFragment mainFragment, C5793h c5793h) {
        mainFragment.getClass();
        try {
            AppDatabase appDatabaseM28918c0 = AppDatabase.m28918c0(mainFragment.f25556J1);
            if (mainFragment.f25463o2) {
                ArrayList arrayList = new ArrayList();
                for (C7933j c7933j : appDatabaseM28918c0.mo28920b0().getAll()) {
                    if (c7933j.m37244p()) {
                        c7933j.m37251w(null);
                        arrayList.add(c7933j);
                    }
                }
                if (!arrayList.isEmpty()) {
                    appDatabaseM28918c0.mo28920b0().mo37255a(arrayList);
                }
            }
            List listMo37261g = appDatabaseM28918c0.mo28920b0().mo37261g();
            Collections.sort(listMo37261g, new Comparator() { // from class: A6.L
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((C7933j) obj2).m37236h().compareTo((ReadableInstant) ((C7933j) obj).m37236h());
                }
            });
            List listM7852h = AbstractC1653p.m7852h(listMo37261g);
            if (!listM7852h.isEmpty() && mainFragment.f25461m2 && mainFragment.f25462n2 > 0) {
                C0358h c0358h = (C0358h) listM7852h.get(0);
                if (c0358h.m1472B() != null) {
                    if (Days.daysBetween(c0358h.m1472B(), new DateTime(DateTimeZone.UTC)).getDays() >= mainFragment.f25462n2) {
                        listM7852h = Collections.EMPTY_LIST;
                    }
                }
            }
            c5793h.m29144b(AbstractC1641d.n.VOD_HISTORY, listM7852h, null);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            c5793h.m29146d(AbstractC1641d.n.VOD_HISTORY);
        }
    }

    /* JADX INFO: renamed from: M3 */
    public static /* synthetic */ void m29055M3(MainFragment mainFragment, View view) {
        mainFragment.getClass();
        mainFragment.f25468t2.m29870a(new Intent(mainFragment.m17243w(), (Class<?>) SearchActivity.class));
    }

    /* JADX INFO: renamed from: M4 */
    private void m29056M4() {
        Context context = this.f25556J1;
        if (context != null) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("User", 0).edit();
            editorEdit.putString("VersionName", "beta_147");
            editorEdit.putInt("VersionCode", 147);
            editorEdit.apply();
        }
    }

    /* JADX INFO: renamed from: N3 */
    public static /* synthetic */ void m29057N3(MainFragment mainFragment, C5654f c5654f, C5793h c5793h, String str) {
        mainFragment.getClass();
        try {
            Context context = mainFragment.f25556J1;
            AbstractC1641d.n nVar = AbstractC1641d.n.LANGUAGE;
            c5793h.m29145c(nVar, AbstractC0271b.m1160b(context, nVar, c5654f), AbstractC1640c.f7092m, str);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            c5793h.m29146d(AbstractC1641d.n.LANGUAGE);
        }
    }

    /* JADX INFO: renamed from: N4 */
    private void m29058N4() {
        m17189S1(new Intent(m17243w(), (Class<?>) AltLoginActivity.class));
    }

    /* JADX INFO: renamed from: O4 */
    private void m29060O4() {
        if (AbstractC1640c.f7088i.isEmpty()) {
            return;
        }
        ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f25556J1).mo7842m().mo7808F0(AbstractC1640c.f7088i).mo7794h(AbstractC2441l.f10268d)).mo7800k0(true)).mo7785a(new C6471h().mo7797i0(new C6626b(Integer.valueOf(DateTime.now().getDayOfYear())))).m23326y0(new C5788c());
    }

    /* JADX INFO: renamed from: P3 */
    public static /* synthetic */ void m29061P3(MainFragment mainFragment, C5947a c5947a) {
        mainFragment.m29129z4();
        mainFragment.m29035A5("");
    }

    /* JADX INFO: renamed from: P4 */
    private void m29062P4(AbstractC1641d.n nVar, String str) {
        this.f25452d2.put(nVar, new C3687O(nVar.ordinal(), new C3663E(nVar.ordinal(), str), new C1167o(m29087d5(nVar), this.f25556J1)));
    }

    /* JADX INFO: renamed from: Q3 */
    public static /* synthetic */ void m29063Q3(final MainFragment mainFragment, long j8, final AtomicBoolean atomicBoolean) {
        Context context = mainFragment.f25556J1;
        if (context == null) {
            return;
        }
        C7933j c7933jMo37256b = AppDatabase.m28918c0(context).mo28920b0().mo37256b(j8);
        if (c7933jMo37256b != null) {
            c7933jMo37256b.m37251w(null);
            AppDatabase.m28918c0(mainFragment.f25556J1).mo28920b0().mo37257c(c7933jMo37256b);
            atomicBoolean.set(true);
        }
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: A6.J
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                MainFragment.m29050J3(this.f163a, atomicBoolean);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q4 */
    public void m29064Q4(AbstractC1641d.n nVar, List list, String str, String str2) {
        if (m29097i5(nVar)) {
            C3687O c3687o = (C3687O) this.f25452d2.get(nVar);
            C1167o c1167o = (C1167o) c3687o.m18378g();
            if (str2 != null) {
                c1167o.f4653i = str2;
            }
            c1167o.m5190Z(list, f25450w2);
            if (list.isEmpty()) {
                this.f25454f2.add(nVar);
            } else {
                this.f25454f2.remove(nVar);
                if (str != null) {
                    m29117s5(c3687o, str);
                }
                if (!m29099j5(nVar)) {
                    this.f25451c2.m18545s(m29085c5(nVar), c3687o);
                }
            }
            m29115r5();
        }
    }

    /* JADX INFO: renamed from: R3 */
    public static /* synthetic */ void m29065R3(MainFragment mainFragment, C5654f c5654f, C5793h c5793h, String str) {
        mainFragment.getClass();
        try {
            Context context = mainFragment.f25556J1;
            AbstractC1641d.n nVar = AbstractC1641d.n.TOP_STREAMS;
            c5793h.m29145c(nVar, AbstractC0271b.m1160b(context, nVar, c5654f), null, str);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            c5793h.m29146d(AbstractC1641d.n.TOP_STREAMS);
        }
    }

    /* JADX INFO: renamed from: S3 */
    public static /* synthetic */ void m29066S3(final MainFragment mainFragment, final C5793h c5793h, Exception exc, C5675j c5675j) {
        mainFragment.getClass();
        final C5654f c5654fM29077Y4 = m29077Y4(exc, c5675j);
        if (c5654fM29077Y4 == null) {
            c5793h.m29146d(AbstractC1641d.n.TOP_STREAMS);
        } else {
            final String strM1162d = AbstractC0271b.m1162d(c5675j);
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: com.s0und.s0undtv.fragments.j
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    MainFragment.m29065R3(this.f25588a, c5654fM29077Y4, c5793h, strM1162d);
                }
            });
        }
    }

    /* JADX INFO: renamed from: S4 */
    private static AbstractC1641d.b m29067S4(AbstractC1641d.n nVar) {
        switch (C5792g.f25475a[nVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return AbstractC1641d.b.STREAM;
            case 5:
            case 6:
                return AbstractC1641d.b.GAME;
            case 7:
                return AbstractC1641d.b.CHANNEL;
            case 8:
                return AbstractC1641d.b.VOD;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: T3 */
    public static /* synthetic */ void m29068T3(final MainFragment mainFragment, final C5793h c5793h, Exception exc, C5675j c5675j) {
        mainFragment.getClass();
        final C5654f c5654fM29077Y4 = m29077Y4(exc, c5675j);
        if (c5654fM29077Y4 == null) {
            c5793h.m29146d(AbstractC1641d.n.FOLLOWED);
        } else {
            final String string = mainFragment.f25556J1.getString(AbstractC5844p.f26040L0, Integer.valueOf(c5654fM29077Y4.size()));
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: com.s0und.s0undtv.fragments.e
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    MainFragment.m29070V3(this.f25578a, c5654fM29077Y4, c5793h, string);
                }
            });
        }
    }

    /* JADX INFO: renamed from: U3 */
    public static /* synthetic */ void m29069U3(final MainFragment mainFragment, final C5793h c5793h, Exception exc, C5675j c5675j) {
        mainFragment.getClass();
        final C5654f c5654fM29077Y4 = m29077Y4(exc, c5675j);
        if (c5654fM29077Y4 == null) {
            c5793h.m29146d(AbstractC1641d.n.LANGUAGE);
        } else {
            final String strM1162d = AbstractC0271b.m1162d(c5675j);
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: com.s0und.s0undtv.fragments.l
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    MainFragment.m29057N3(this.f25594a, c5654fM29077Y4, c5793h, strM1162d);
                }
            });
        }
    }

    /* JADX INFO: renamed from: V3 */
    public static /* synthetic */ void m29070V3(MainFragment mainFragment, C5654f c5654f, C5793h c5793h, String str) {
        mainFragment.getClass();
        try {
            Context context = mainFragment.f25556J1;
            AbstractC1641d.n nVar = AbstractC1641d.n.FOLLOWED;
            ArrayList arrayListM1160b = AbstractC0271b.m1160b(context, nVar, c5654f);
            Collections.sort(arrayListM1160b, new Comparator() { // from class: A6.K
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return MainFragment.m29052K3((C0358h) obj, (C0358h) obj2);
                }
            });
            AbstractC1653p.m7853i(arrayListM1160b);
            c5793h.m29144b(nVar, arrayListM1160b, str);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            c5793h.m29146d(AbstractC1641d.n.FOLLOWED);
        }
    }

    /* JADX INFO: renamed from: V4 */
    private void m29071V4(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.FOLLOWED);
        AbstractC0270a.m1146n(this.f25556J1, new InterfaceC1613C() { // from class: com.s0und.s0undtv.fragments.n
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                MainFragment.m29068T3(this.f25600a, c5793h, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: W4 */
    private void m29073W4(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.FOLLOWED_CHANNELS);
        AbstractC7439f.f32338a.m35068d(this.f25556J1, new InterfaceC7445l() { // from class: com.s0und.s0undtv.fragments.m
            @Override // p433u6.InterfaceC7445l
            /* JADX INFO: renamed from: a */
            public final void mo29303a(List list) {
                MainFragment.m29044G3(this.f25598a, c5793h, list);
            }
        });
    }

    /* JADX INFO: renamed from: X3 */
    public static /* synthetic */ void m29074X3(MainFragment mainFragment, C5793h c5793h, ArrayList arrayList) {
        mainFragment.getClass();
        AbstractC1653p.m7854j(arrayList);
        c5793h.m29144b(AbstractC1641d.n.FOLLOWED_GAMES, arrayList, mainFragment.f25556J1.getString(AbstractC5844p.f26046N0, Integer.valueOf(arrayList.size())));
    }

    /* JADX INFO: renamed from: X4 */
    private void m29075X4(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.FOLLOWED_GAMES);
        AbstractC7440g.f32352a.m35073c(this.f25556J1, new InterfaceC7446m() { // from class: com.s0und.s0undtv.fragments.k
            @Override // p433u6.InterfaceC7446m
            /* JADX INFO: renamed from: a */
            public final void mo29302a(ArrayList arrayList) {
                MainFragment.m29074X3(this.f25592a, c5793h, arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: Y4 */
    private static C5654f m29077Y4(Exception exc, C5675j c5675j) {
        if (exc != null) {
            exc.printStackTrace();
            AbstractC1642e.m7753b(exc);
        }
        if (c5675j == null) {
            return null;
        }
        try {
            C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C == null || c5654fM28318C.size() == 0) {
                return null;
            }
            return c5654fM28318C;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: Z4 */
    private void m29079Z4(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.LANGUAGE);
        AbstractC0270a.m1152t(this.f25556J1, "", new InterfaceC1613C() { // from class: com.s0und.s0undtv.fragments.f
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                MainFragment.m29069U3(this.f25582a, c5793h, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a5 */
    private void m29081a5(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.LIVE_CHANNEL_HISTORY);
        AbstractC7441h.f32370a.m35090k(this.f25556J1, new InterfaceC7455v() { // from class: com.s0und.s0undtv.fragments.i
            @Override // p433u6.InterfaceC7455v
            /* JADX INFO: renamed from: a */
            public final void mo7376a(ArrayList arrayList) {
                c5793h.m29144b(AbstractC1641d.n.LIVE_CHANNEL_HISTORY, arrayList, null);
            }
        });
    }

    /* JADX INFO: renamed from: b5 */
    private void m29083b5(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.PAST_BROADCAST);
        AbstractC7451r.f32394a.m35100e(this.f25556J1, new InterfaceC7448o() { // from class: com.s0und.s0undtv.fragments.c
            @Override // p433u6.InterfaceC7448o
            /* JADX INFO: renamed from: a */
            public final void mo29301a(List list) {
                c5793h.m29144b(AbstractC1641d.n.PAST_BROADCAST, list, null);
            }
        }, new ArrayList());
    }

    /* JADX INFO: renamed from: c5 */
    private int m29085c5(AbstractC1641d.n nVar) {
        int i8 = 0;
        for (AbstractC1641d.n nVar2 : f25449v2) {
            if (nVar2 == nVar) {
                break;
            }
            if (m29099j5(nVar2)) {
                i8++;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: d5 */
    private AbstractC3727d0 m29087d5(AbstractC1641d.n nVar) {
        if (nVar == AbstractC1641d.n.VOD_HISTORY) {
            return this.f25456h2;
        }
        AbstractC1641d.b bVarM29067S4 = m29067S4(nVar);
        if (bVarM29067S4 == null) {
            return null;
        }
        return (AbstractC3727d0) this.f25455g2.get(bVarM29067S4);
    }

    /* JADX INFO: renamed from: e5 */
    private void m29089e5(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.TOP_GAMES);
        AbstractC7454u.f32457a.m35112c(this.f25556J1, "", new InterfaceC7450q() { // from class: com.s0und.s0undtv.fragments.g
            @Override // p433u6.InterfaceC7450q
            /* JADX INFO: renamed from: a */
            public final void mo5155a(ArrayList arrayList, String str) {
                c5793h.m29145c(AbstractC1641d.n.TOP_GAMES, arrayList, null, str);
            }
        });
    }

    /* JADX INFO: renamed from: f5 */
    private void m29091f5(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.TOP_STREAMS);
        AbstractC0270a.m1157y(this.f25556J1, "", new InterfaceC1613C() { // from class: com.s0und.s0undtv.fragments.h
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                MainFragment.m29066S3(this.f25585a, c5793h, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g5 */
    private void m29093g5(final C5793h c5793h) {
        c5793h.m29147f(AbstractC1641d.n.VOD_HISTORY);
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: com.s0und.s0undtv.fragments.d
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                MainFragment.m29054L3(this.f25576a, c5793h);
            }
        });
    }

    /* JADX INFO: renamed from: h5 */
    private void m29095h5() {
        this.f25452d2.clear();
        this.f25453e2.clear();
        this.f25454f2.clear();
        this.f25457i2 = "";
        m29130z5();
        m29062P4(AbstractC1641d.n.LIVE_CHANNEL_HISTORY, m17206c0(AbstractC5844p.f26055Q0));
        m29062P4(AbstractC1641d.n.FOLLOWED, m17206c0(AbstractC5844p.f26031I0));
        m29062P4(AbstractC1641d.n.FOLLOWED_GAMES, m17206c0(AbstractC5844p.f26043M0));
        m29062P4(AbstractC1641d.n.PAST_BROADCAST, m17206c0(AbstractC5844p.f26058R0));
        m29062P4(AbstractC1641d.n.FOLLOWED_CHANNELS, m17206c0(AbstractC5844p.f26034J0));
        m29062P4(AbstractC1641d.n.LANGUAGE, "");
        m29062P4(AbstractC1641d.n.TOP_GAMES, m17206c0(AbstractC5844p.f26070V0));
        m29062P4(AbstractC1641d.n.TOP_STREAMS, m17206c0(AbstractC5844p.f26073W0));
        m29062P4(AbstractC1641d.n.VOD_HISTORY, m17206c0(AbstractC5844p.f26079Y0));
        this.f25559M1 = new C3724c(new C0972n());
        Map map = this.f25452d2;
        AbstractC1641d.n nVar = AbstractC1641d.n.SETTINGS;
        map.put(nVar, new C3687O(nVar.ordinal(), new C3663E(nVar.ordinal(), m17206c0(AbstractC5844p.f26061S0)), this.f25559M1));
        C3724c c3724c = new C3724c(new C3688P());
        this.f25451c2 = c3724c;
        mo17648N2(c3724c);
    }

    /* JADX INFO: renamed from: i5 */
    private boolean m29097i5(AbstractC1641d.n nVar) {
        boolean z8 = AbstractC1640c.f7086g;
        switch (C5792g.f25475a[nVar.ordinal()]) {
            case 1:
                return z8 && AbstractC1640c.f7100u;
            case 2:
                return z8 && AbstractC1640c.f7099t;
            case 3:
                return z8 && AbstractC1640c.f7094o;
            case 4:
                return z8 && AbstractC1640c.f7098s;
            case 5:
                return z8 && AbstractC1640c.f7101v;
            case 6:
                return z8 && AbstractC1640c.f7097r;
            case 7:
                return z8 && AbstractC1640c.f7102w;
            case 8:
                return z8 && AbstractC1640c.f7103x;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return AbstractC1640c.f7104y;
            case DateTimeConstants.OCTOBER /* 10 */:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: j5 */
    private boolean m29099j5(AbstractC1641d.n nVar) {
        return this.f25451c2.m18549w(this.f25452d2.get(nVar)) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k5 */
    public void m29101k5() {
        this.f25459k2 = false;
        if (m17216j0()) {
            m29127x5(EnumSet.of(AbstractC1641d.n.SETTINGS));
            m29105m5();
            m29296u3(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l5 */
    public void m29103l5() {
        if (!m17216j0()) {
            this.f25459k2 = false;
            return;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(AbstractC1641d.n.class);
        for (AbstractC1641d.n nVar : f25449v2) {
            if (m29097i5(nVar)) {
                enumSetNoneOf.add(nVar);
            }
        }
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) enumSetNoneOf);
        enumSetCopyOf.removeAll(this.f25454f2);
        enumSetCopyOf.add(AbstractC1641d.n.SETTINGS);
        m29127x5(enumSetCopyOf);
        m29105m5();
        C5793h c5793h = new C5793h(true);
        if (enumSetNoneOf.contains(AbstractC1641d.n.LIVE_CHANNEL_HISTORY)) {
            m29081a5(c5793h);
        }
        if (enumSetNoneOf.contains(AbstractC1641d.n.FOLLOWED)) {
            m29071V4(c5793h);
        }
        if (enumSetNoneOf.contains(AbstractC1641d.n.FOLLOWED_GAMES)) {
            m29075X4(c5793h);
        }
        if (enumSetNoneOf.contains(AbstractC1641d.n.VOD_HISTORY)) {
            m29093g5(c5793h);
        }
        if (enumSetNoneOf.contains(AbstractC1641d.n.FOLLOWED_CHANNELS)) {
            m29073W4(c5793h);
        }
        if (enumSetNoneOf.contains(AbstractC1641d.n.PAST_BROADCAST)) {
            m29083b5(c5793h);
        }
        if (enumSetNoneOf.contains(AbstractC1641d.n.LANGUAGE)) {
            m29079Z4(c5793h);
        }
        if (enumSetNoneOf.contains(AbstractC1641d.n.TOP_GAMES)) {
            m29089e5(c5793h);
        }
        if (enumSetNoneOf.contains(AbstractC1641d.n.TOP_STREAMS)) {
            m29091f5(c5793h);
        }
        c5793h.m29148g();
    }

    /* JADX INFO: renamed from: m5 */
    private void m29105m5() {
        if (m17216j0()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C0971m("Refresh", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25762o)));
            arrayList.add(new C0971m("Settings", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25772y)));
            if (this.f25565S1) {
                if (this.f25566T1) {
                    arrayList.add(new C0971m("Preview audio", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25730A)));
                } else {
                    arrayList.add(new C0971m("Preview audio", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25773z)));
                }
            }
            if (AbstractC1640c.f7086g) {
                C0971m c0971m = new C0971m(AbstractC1640c.f7084e, null, true);
                this.f25458j2 = c0971m;
                arrayList.add(c0971m);
                arrayList.add(new C0971m("Logout", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25754g)));
            } else {
                this.f25458j2 = null;
                arrayList.add(new C0971m("Login (Preferred)", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25761n)));
                arrayList.add(new C0971m("Login (LAN)", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25761n)));
                arrayList.add(new C0971m("Login (Web)", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25761n)));
            }
            arrayList.add(new C0971m("About", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25758k)));
            arrayList.add(new C0971m("Changelog", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25757j)));
            arrayList.add(new C0971m("Privacy policy", AbstractC0274b.m1182e(this.f25556J1, AbstractC5841m.f25759l)));
            this.f25559M1.m18544A(arrayList, null);
            if (this.f25458j2 != null) {
                m29060O4();
            }
        }
    }

    /* JADX INFO: renamed from: n5 */
    private void m29107n5() {
        C3613b.m17539i(m17243w()).m17546a(m17243w().getWindow());
        m17243w().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
    }

    /* JADX INFO: renamed from: o5 */
    private boolean m29109o5(int i8, C3687O c3687o) {
        C3627p c3627pM17670z2 = m17670z2();
        AbstractC3747n0.b bVarM17880n2 = c3627pM17670z2 == null ? null : c3627pM17670z2.m17880n2(i8);
        AbstractC3727d0 abstractC3727d0M18476c = this.f25451c2.m18476c(c3687o);
        if (bVarM17880n2 == null || bVarM17880n2.m18661b() == null || !(abstractC3727d0M18476c instanceof AbstractC3747n0)) {
            return false;
        }
        ((AbstractC3747n0) abstractC3727d0M18476c).m18652n().mo4192c(bVarM17880n2.m18661b(), c3687o);
        C3622k c3622kM17669y2 = m17669y2();
        if (c3622kM17669y2 == null || c3622kM17669y2.m17585b2() == null) {
            return true;
        }
        RecyclerView.AbstractC4075F abstractC4075FM20930c0 = c3622kM17669y2.m17585b2().m20930c0(i8);
        if (!(abstractC4075FM20930c0 instanceof C3685M.d)) {
            return true;
        }
        C3685M.d dVar = (C3685M.d) abstractC4075FM20930c0;
        dVar.m18369Q().mo4192c(dVar.m18370R(), c3687o);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p5 */
    public void m29111p5() {
        for (AbstractC1641d.n nVar : f25449v2) {
            if (nVar != AbstractC1641d.n.SETTINGS && !this.f25453e2.containsKey(nVar) && m29099j5(nVar) && ((C3687O) this.f25452d2.get(nVar)).m18378g().mo5194p() == 0) {
                m29113q5(nVar);
            }
        }
    }

    /* JADX INFO: renamed from: q5 */
    private void m29113q5(AbstractC1641d.n nVar) {
        C3687O c3687o = (C3687O) this.f25452d2.get(nVar);
        this.f25451c2.m18551y(c3687o);
        if (c3687o.m18378g() instanceof C1167o) {
            ((C1167o) c3687o.m18378g()).m5187N();
        }
    }

    /* JADX INFO: renamed from: r5 */
    private void m29115r5() {
        if (this.f25460l2 && AbstractC1640c.f7086g) {
            for (int i8 = 0; i8 < this.f25451c2.mo5194p(); i8++) {
                C3687O c3687o = (C3687O) this.f25451c2.mo5191a(i8);
                AbstractC1641d.n nVar = AbstractC1641d.n.values()[(int) c3687o.m18624b()];
                if (this.f25453e2.containsKey(nVar)) {
                    return;
                }
                if (c3687o.m18378g().mo5194p() != 0 && nVar != AbstractC1641d.n.LIVE_CHANNEL_HISTORY) {
                    this.f25460l2 = false;
                    m29296u3(i8);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: s5 */
    private void m29117s5(C3687O c3687o, String str) {
        if (str == null) {
            str = "";
        }
        if (c3687o.m18623a() == null || !str.equals(c3687o.m18623a().m18048d())) {
            c3687o.m18627e(new C3663E(c3687o.m18624b(), str));
            int iM18549w = this.f25451c2.m18549w(c3687o);
            if (iM18549w < 0 || m29109o5(iM18549w, c3687o)) {
                return;
            }
            this.f25451c2.m18550x(iM18549w, 1);
        }
    }

    /* JADX INFO: renamed from: t5 */
    private void m29119t5(String str) {
        str.getClass();
        if (str.equals("normal")) {
            AbstractC1640c.f7054D = 800;
            AbstractC1640c.f7055E = 450;
        } else if (str.equals("small")) {
            AbstractC1640c.f7054D = 560;
            AbstractC1640c.f7055E = 315;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u4 */
    public void m29120u4() {
        if (AbstractC1640c.f7051A && this.f25465q2 != null) {
            try {
                int minutes = Minutes.standardMinutesIn(new Period(this.f25465q2, DateTime.now())).getMinutes();
                Minutes minutes2 = Minutes.minutes(AbstractC1640c.f7052B);
                if (AbstractC1640c.f7052B == 0) {
                    m29053K4();
                } else if (minutes >= minutes2.getMinutes()) {
                    m29053K4();
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
    }

    /* JADX INFO: renamed from: u5 */
    private void m29121u5() {
        this.f25466r2 = m17251z1(new C6049c(), new InterfaceC5948b() { // from class: A6.N
            @Override // p277e.InterfaceC5948b
            /* JADX INFO: renamed from: a */
            public final void mo97a(Object obj) {
                this.f168a.m29053K4();
            }
        });
        this.f25467s2 = m17251z1(new C6049c(), new InterfaceC5948b() { // from class: A6.O
            @Override // p277e.InterfaceC5948b
            /* JADX INFO: renamed from: a */
            public final void mo97a(Object obj) {
                MainFragment.m29042F3(this.f169a, (C5947a) obj);
            }
        });
        this.f25468t2 = m17251z1(new C6049c(), new InterfaceC5948b() { // from class: A6.P
            @Override // p277e.InterfaceC5948b
            /* JADX INFO: renamed from: a */
            public final void mo97a(Object obj) {
                this.f170a.m29120u4();
            }
        });
        this.f25469u2 = m17251z1(new C6049c(), new InterfaceC5948b() { // from class: A6.Q
            @Override // p277e.InterfaceC5948b
            /* JADX INFO: renamed from: a */
            public final void mo97a(Object obj) {
                MainFragment.m29061P3(this.f171a, (C5947a) obj);
            }
        });
    }

    /* JADX INFO: renamed from: v4 */
    private void m29122v4() {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this.f25556J1);
        if (sharedPreferencesM20542c != null) {
            try {
                boolean z8 = sharedPreferencesM20542c.getBoolean("pref_notification_on", false);
                if (z8) {
                    AbstractC1638b.m7719a(this.f25556J1, "notification_service");
                }
                if (z8 && ((atomicBoolean2 = NotificationService.f25949D) == null || !atomicBoolean2.get())) {
                    m29135y5();
                } else {
                    if (z8 || (atomicBoolean = NotificationService.f25949D) == null || !atomicBoolean.get()) {
                        return;
                    }
                    NotificationService.f25950E = new AtomicBoolean(true);
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
    }

    /* JADX INFO: renamed from: v5 */
    private void m29123v5() {
        m17657Y2(m29133T4());
        m17658Z2(m29134U4());
        m17650P2(m29132R4());
        m17622a2(new View.OnClickListener() { // from class: A6.S
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainFragment.m29055M3(this.f172n, view);
            }
        });
    }

    /* JADX INFO: renamed from: w4 */
    private void m29124w4(final long j8) {
        try {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: A6.M
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    MainFragment.m29063Q3(this.f165a, j8, atomicBoolean);
                }
            });
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: w5 */
    private void m29125w5() {
        TypedValue typedValue = new TypedValue();
        m17243w().getTheme().resolveAttribute(AbstractC5839k.f25663b, typedValue, true);
        m17649O2(typedValue.data);
        TypedValue typedValue2 = new TypedValue();
        m17243w().getTheme().resolveAttribute(AbstractC5839k.f25664c, typedValue2, true);
        m17623b2(typedValue2.data);
        m17654U2(true);
        m17653T2(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x4 */
    public void m29126x4() {
        try {
            if (this.f25451c2 != null && AbstractC1640c.f7086g) {
                C3687O c3687o = (C3687O) this.f25452d2.get(AbstractC1641d.n.LIVE_CHANNEL_HISTORY);
                int iM18549w = this.f25451c2.m18549w(c3687o);
                int i8 = (!AbstractC1640c.f7100u || iM18549w < 0 || c3687o.m18378g().mo5194p() <= 0) ? 0 : iM18549w + 1;
                if (i8 >= this.f25451c2.mo5194p()) {
                    i8 = 0;
                }
                m29296u3(i8);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            C3724c c3724c = this.f25451c2;
            if (c3724c == null || c3724c.mo5194p() <= 0) {
                return;
            }
            m29296u3(0);
        }
    }

    /* JADX INFO: renamed from: x5 */
    private void m29127x5(Set set) {
        for (AbstractC1641d.n nVar : f25449v2) {
            boolean zM29099j5 = m29099j5(nVar);
            if (set.contains(nVar) && !zM29099j5) {
                this.f25451c2.m18545s(m29085c5(nVar), this.f25452d2.get(nVar));
            } else if (!set.contains(nVar) && zM29099j5) {
                m29113q5(nVar);
            }
        }
    }

    /* JADX INFO: renamed from: y4 */
    private void m29128y4(C1757c c1757c) {
        switch (C5792g.f25477c[c1757c.m8383a().ordinal()]) {
            case 1:
                m29053K4();
                break;
            case 2:
                m29051J4();
                break;
            case 3:
            case 4:
                C5793h c5793h = new C5793h(false);
                if (m29097i5(AbstractC1641d.n.FOLLOWED)) {
                    m29071V4(c5793h);
                }
                if (m29097i5(AbstractC1641d.n.FOLLOWED_CHANNELS)) {
                    m29073W4(c5793h);
                }
                if (m29097i5(AbstractC1641d.n.PAST_BROADCAST)) {
                    m29083b5(c5793h);
                }
                c5793h.m29148g();
                break;
            case 5:
                C5793h c5793h2 = new C5793h(false);
                if (m29097i5(AbstractC1641d.n.FOLLOWED_GAMES)) {
                    m29075X4(c5793h2);
                }
                c5793h2.m29148g();
                break;
            case 6:
                m29294s3();
                break;
            case 7:
                m29058N4();
                break;
        }
        C6137c.m30717c().m30733q();
    }

    /* JADX INFO: renamed from: z4 */
    private void m29129z4() {
        ExoPlayer exoPlayer;
        AbstractC1640c.f7063M = AbstractC1640c.m7728d();
        AbstractC7803o.m36401c();
        this.f25557K1 = this.f25556J1.getSharedPreferences("User", 0);
        this.f25558L1 = C4032f.m20542c(this.f25556J1);
        SharedPreferences sharedPreferences = this.f25557K1;
        if (sharedPreferences != null) {
            AbstractC1640c.f7079b = sharedPreferences.getString("TOKEN", "");
            AbstractC1640c.f7077a = EnumC1619I.m7614i(this.f25556J1).m7618k();
            AbstractC1640c.f7090k = this.f25557K1.getString("VersionName", "");
            AbstractC1640c.f7091l = this.f25557K1.getInt("VersionCode", 0);
        }
        SharedPreferences sharedPreferences2 = this.f25558L1;
        if (sharedPreferences2 != null) {
            m29119t5(sharedPreferences2.getString("prefs_video_card_size", "normal"));
            AbstractC1640c.f7094o = this.f25558L1.getBoolean("pref_show_language_row", false);
            AbstractC1640c.f7095p = this.f25558L1.getBoolean("pref_show_language_row_games", false);
            AbstractC1640c.f7096q = this.f25558L1.getBoolean("pref_language_row_as_primary", false);
            AbstractC1640c.f7097r = this.f25558L1.getBoolean("pref_show_top_games", true);
            AbstractC1640c.f7098s = this.f25558L1.getBoolean("pref_show_top_streamers", true);
            AbstractC1640c.f7099t = this.f25558L1.getBoolean("pref_show_Followed", true);
            AbstractC1640c.f7100u = this.f25558L1.getBoolean("pref_show_LiveStreamHistory", true);
            AbstractC1640c.f7101v = this.f25558L1.getBoolean("pref_show_FollowedGames", true);
            AbstractC1640c.f7102w = this.f25558L1.getBoolean("pref_show_FollowedChannels", true);
            AbstractC1640c.f7103x = this.f25558L1.getBoolean("pref_show_PastBroadcasts", true);
            AbstractC1640c.f7104y = this.f25558L1.getBoolean("pref_show_VodHistory", false);
            AbstractC1640c.f7105z = this.f25558L1.getBoolean("pref_show_game_clips", false);
            AbstractC1640c.f7051A = this.f25558L1.getBoolean("pref_autorefresh_parent", false);
            AbstractC1640c.f7052B = Integer.parseInt(this.f25558L1.getString("prefs_autorefresh_minutes", "30"));
            AbstractC1640c.f7053C = this.f25558L1.getBoolean("pref_dev_show_errors", false);
            C0737e.m3473q(this.f25558L1);
            this.f25565S1 = this.f25558L1.getBoolean("pref_show_stream_preview", true);
            this.f25566T1 = this.f25558L1.getBoolean("pref_preview_main_playaudio", true);
            this.f25461m2 = this.f25558L1.getBoolean("pref_vod_auto_hide", false);
            this.f25462n2 = Integer.parseInt(this.f25558L1.getString("pref_vod_auto_hide_days", "0"));
            this.f25463o2 = this.f25558L1.getBoolean("pref_vod_remove_watched", false);
            if (!this.f25565S1 && (exoPlayer = this.f25562P1) != null) {
                exoPlayer.stop();
                this.f25562P1.mo36793o();
            }
            String string = this.f25558L1.getString("prefs_languagerow", "");
            if (!string.equals("")) {
                AbstractC1640c.f7092m = (String) AbstractC1640c.m7729e().get(string);
                AbstractC1640c.f7093n = string;
            }
            AbstractC1640c.f7060J = this.f25558L1.getBoolean("pref_favorites_in_front_of_followed", true);
        }
        C5834f.m29338a(this.f25556J1);
        m29130z5();
    }

    /* JADX INFO: renamed from: z5 */
    private void m29130z5() {
        String str = this.f25565S1 + "|" + this.f25567U1 + "|" + AbstractC1640c.f7054D + "|" + DateTime.now().getDayOfYear();
        if (str.equals(this.f25457i2)) {
            return;
        }
        this.f25457i2 = str;
        Map map = this.f25455g2;
        AbstractC1641d.b bVar = AbstractC1641d.b.STREAM;
        map.put(bVar, new C0964f(bVar, this.f25565S1, this.f25567U1));
        Map map2 = this.f25455g2;
        AbstractC1641d.b bVar2 = AbstractC1641d.b.GAME;
        map2.put(bVar2, new C0964f(bVar2, this.f25565S1, false));
        Map map3 = this.f25455g2;
        AbstractC1641d.b bVar3 = AbstractC1641d.b.CHANNEL;
        map3.put(bVar3, new C0964f(bVar3, this.f25565S1, false));
        Map map4 = this.f25455g2;
        AbstractC1641d.b bVar4 = AbstractC1641d.b.VOD;
        map4.put(bVar4, new C0964f(bVar4, this.f25565S1, false));
        this.f25456h2 = new C0974p();
        for (Map.Entry entry : this.f25452d2.entrySet()) {
            AbstractC3727d0 abstractC3727d0M29087d5 = m29087d5((AbstractC1641d.n) entry.getKey());
            if (abstractC3727d0M29087d5 != null) {
                ((C3687O) entry.getValue()).m18378g().m18487o(new C3767v0(abstractC3727d0M29087d5));
            }
        }
    }

    @Override // androidx.leanback.app.C3617f, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: E0 */
    public void mo14116E0() {
        super.mo14116E0();
    }

    /* JADX INFO: renamed from: L4 */
    void m29131L4() {
        if (m17243w() != null) {
            C3613b c3613bM17539i = C3613b.m17539i(m17243w());
            TypedValue typedValue = new TypedValue();
            m17243w().getTheme().resolveAttribute(AbstractC5839k.f25666e, typedValue, true);
            c3613bM17539i.m17561v(typedValue.data);
        }
    }

    @Override // androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: P0 */
    public void mo17179P0() {
        super.mo17179P0();
    }

    /* JADX INFO: renamed from: R4 */
    protected C3617f.n m29132R4() {
        return new C5789d();
    }

    /* JADX INFO: renamed from: T4 */
    protected InterfaceC3717X m29133T4() {
        return new C5791f();
    }

    @Override // androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: U0 */
    public void mo14117U0() {
        m29131L4();
        if (this.f25565S1) {
            m29300z3();
        }
        if (AbstractC1640c.f7058H) {
            AbstractC1640c.f7058H = false;
            m29053K4();
        } else if (this.f25565S1) {
            m29295t3();
        }
        m29122v4();
        ComponentCallbacks2C4420d.m23165d(this.f25556J1).m23175c();
        super.mo14117U0();
    }

    /* JADX INFO: renamed from: U4 */
    protected InterfaceC3718Y m29134U4() {
        return new C5790e();
    }

    @Override // com.s0und.s0undtv.fragments.C5807b, androidx.leanback.app.C3617f, androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: W0 */
    public void mo14119W0() {
        super.mo14119W0();
    }

    @Override // com.s0und.s0undtv.fragments.C5807b, androidx.leanback.app.C3617f, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: X0 */
    public void mo14120X0() {
        m29298w3();
        super.mo14120X0();
    }

    @Override // com.s0und.s0undtv.fragments.C5807b, androidx.leanback.app.AbstractC3615d, androidx.leanback.app.C3616e, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: Y0 */
    public void mo17200Y0(View view, Bundle bundle) {
        super.mo17200Y0(view, bundle);
        m29125w5();
        m29107n5();
        m29095h5();
        this.f25460l2 = true;
        this.f25459k2 = false;
        m29053K4();
        m29123v5();
    }

    @InterfaceC6147m
    public void onFocusChanged(C1756b c1756b) {
        m29124w4(c1756b.m8382a());
    }

    @InterfaceC6147m(sticky = true)
    public void onKeyPress(C1757c c1757c) {
        m29128y4(c1757c);
    }

    @InterfaceC6147m
    public void onLiveStreamHistoryRemoveChannel(C1758d c1758d) {
        C1167o c1167o = (C1167o) ((C3687O) this.f25452d2.get(AbstractC1641d.n.LIVE_CHANNEL_HISTORY)).m18378g();
        for (Object obj : c1167o.m5192a0()) {
            if (((C0358h) obj).m1561y() == c1758d.m8385a()) {
                c1167o.m5189Y(obj);
                break;
            }
        }
        if (c1167o.mo5194p() == 0) {
            AbstractC1641d.n nVar = AbstractC1641d.n.LIVE_CHANNEL_HISTORY;
            if (m29099j5(nVar)) {
                m29113q5(nVar);
            }
        }
    }

    /* JADX INFO: renamed from: y5 */
    public void m29135y5() {
        AbstractC0274b.m1190m(this.f25556J1, new Intent(m17243w(), (Class<?>) NotificationService.class));
    }

    @Override // androidx.leanback.app.C3617f, androidx.leanback.app.AbstractC3615d, androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        super.mo14123z0(bundle);
        m29121u5();
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.MainFragment$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5788c extends AbstractC6524c {
        C5788c() {
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo4256j(Drawable drawable, InterfaceC6572b interfaceC6572b) {
            if (MainFragment.this.f25458j2 != null) {
                MainFragment mainFragment = MainFragment.this;
                if (mainFragment.f25559M1 != null) {
                    mainFragment.f25458j2.m4216d(drawable);
                    MainFragment mainFragment2 = MainFragment.this;
                    MainFragment.this.f25559M1.m18550x(mainFragment2.f25559M1.m18549w(mainFragment2.f25458j2), 1);
                }
            }
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: n */
        public void mo4257n(Drawable drawable) {
        }
    }
}
