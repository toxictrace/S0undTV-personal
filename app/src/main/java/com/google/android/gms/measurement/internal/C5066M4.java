package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.C4604L0;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.M4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5066M4 extends AbstractC5201f2 {

    /* JADX INFO: renamed from: c */
    private volatile C5004E4 f21963c;

    /* JADX INFO: renamed from: d */
    private volatile C5004E4 f21964d;

    /* JADX INFO: renamed from: e */
    protected C5004E4 f21965e;

    /* JADX INFO: renamed from: f */
    private final Map f21966f;

    /* JADX INFO: renamed from: g */
    private C4604L0 f21967g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f21968h;

    /* JADX INFO: renamed from: i */
    private volatile C5004E4 f21969i;

    /* JADX INFO: renamed from: j */
    private C5004E4 f21970j;

    /* JADX INFO: renamed from: k */
    private boolean f21971k;

    /* JADX INFO: renamed from: l */
    private final Object f21972l;

    public C5066M4(C5140X2 c5140x2) {
        super(c5140x2);
        this.f21972l = new Object();
        this.f21966f = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: F */
    private final void m25276F(String str, C5004E4 c5004e4, boolean z8) {
        C5004E4 c5004e5;
        C5004E4 c5004e6 = this.f21963c == null ? this.f21964d : this.f21963c;
        if (c5004e4.f21850b == null) {
            c5004e5 = new C5004E4(c5004e4.f21849a, str != null ? m25286r(str, "Activity") : null, c5004e4.f21851c, c5004e4.f21853e, c5004e4.f21854f);
        } else {
            c5004e5 = c5004e4;
        }
        this.f21964d = this.f21963c;
        this.f21963c = c5004e5;
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.mo25155b().m25375t(new RunnableC5020G4(this, c5004e5, c5004e6, c5140x2.mo25158f().mo23444c(), z8));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX INFO: renamed from: G */
    private final void m25277G(C5004E4 c5004e4, C5004E4 c5004e5, long j8, boolean z8, Bundle bundle) {
        boolean z9;
        long j9;
        mo25160h();
        boolean z10 = false;
        if (c5004e5 != null) {
            if (c5004e5.f21851c == c5004e4.f21851c && Objects.equals(c5004e5.f21850b, c5004e4.f21850b) && Objects.equals(c5004e5.f21849a, c5004e4.f21849a)) {
                z9 = false;
            } else {
                z9 = true;
            }
        } else {
            z9 = true;
        }
        if (z8 && this.f21965e != null) {
            z10 = true;
        }
        if (z9) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            C5365z6.m26099k0(c5004e4, bundle2, true);
            if (c5004e5 != null) {
                String str = c5004e5.f21849a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = c5004e5.f21850b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", c5004e5.f21851c);
            }
            if (z10) {
                C5060L5 c5060l5 = this.f21719a.m25425z().f21988f;
                long j10 = j8 - c5060l5.f21954b;
                c5060l5.f21954b = j8;
                if (j10 > 0) {
                    this.f21719a.m25397C().m26126Z(bundle2, j10);
                }
            }
            C5140X2 c5140x2 = this.f21719a;
            if (!c5140x2.m25422w().m25542N()) {
                bundle2.putLong("_mst", 1L);
            }
            boolean z11 = c5004e4.f21853e;
            String str3 = true != z11 ? "auto" : "app";
            long jMo23442a = c5140x2.mo25158f().mo23442a();
            if (z11) {
                long j11 = c5004e4.f21854f;
                if (j11 == 0) {
                    j9 = jMo23442a;
                } else {
                    j9 = j11;
                }
            } else {
                j9 = jMo23442a;
            }
            this.f21719a.m25396B().m26042u(str3, "_vs", j9, bundle2);
        }
        if (z10) {
            m25278o(this.f21965e, true, j8);
        }
        this.f21965e = c5004e4;
        if (c5004e4.f21853e) {
            this.f21970j = c5004e4;
        }
        this.f21719a.m25404J().m25978u(c5004e4);
    }

    /* JADX INFO: renamed from: o */
    private final void m25278o(C5004E4 c5004e4, boolean z8, long j8) {
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.m25407M().m25182k(c5140x2.mo25158f().mo23444c());
        if (!c5140x2.m25425z().f21988f.m25275d(c5004e4 != null && c5004e4.f21852d, z8, j8) || c5004e4 == null) {
            return;
        }
        c5004e4.f21852d = false;
    }

    /* JADX INFO: renamed from: p */
    private final C5004E4 m25279p(C4604L0 c4604l0) {
        AbstractC3261n.m14643j(c4604l0);
        Integer numValueOf = Integer.valueOf(c4604l0.f21013n);
        Map map = this.f21966f;
        C5004E4 c5004e4 = (C5004E4) map.get(numValueOf);
        if (c5004e4 == null) {
            C5004E4 c5004e5 = new C5004E4(null, m25286r(c4604l0.f21014o, "Activity"), this.f21719a.m25397C().m26138p0());
            map.put(numValueOf, c5004e5);
            c5004e4 = c5004e5;
        }
        return this.f21969i != null ? this.f21969i : c5004e4;
    }

    /* JADX INFO: renamed from: A */
    final /* synthetic */ void m25280A(Bundle bundle, C5004E4 c5004e4, C5004E4 c5004e5, long j8) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        m25277G(c5004e4, c5004e5, j8, true, this.f21719a.m25397C().m26144t(null, "screen_view", bundle, null, false));
    }

    /* JADX INFO: renamed from: B */
    final /* synthetic */ void m25281B(C5004E4 c5004e4, C5004E4 c5004e5, long j8, boolean z8, Bundle bundle) {
        m25277G(c5004e4, c5004e5, j8, z8, null);
    }

    /* JADX INFO: renamed from: C */
    final /* synthetic */ void m25282C(C5004E4 c5004e4, boolean z8, long j8) {
        m25278o(c5004e4, false, j8);
    }

    /* JADX INFO: renamed from: D */
    final /* synthetic */ C5004E4 m25283D() {
        return this.f21970j;
    }

    /* JADX INFO: renamed from: E */
    final /* synthetic */ void m25284E(C5004E4 c5004e4) {
        this.f21970j = null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC5201f2
    /* JADX INFO: renamed from: m */
    protected final boolean mo25197m() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final C5004E4 m25285q(boolean z8) {
        m25484j();
        mo25160h();
        if (!z8) {
            return this.f21965e;
        }
        C5004E4 c5004e4 = this.f21965e;
        return c5004e4 != null ? c5004e4 : this.f21970j;
    }

    /* JADX INFO: renamed from: r */
    final String m25286r(String str, String str2) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str3 = length > 0 ? strArrSplit[length - 1] : "";
        C5140X2 c5140x2 = this.f21719a;
        return str3.length() > c5140x2.m25422w().m25556x(null, false) ? str3.substring(0, c5140x2.m25422w().m25556x(null, false)) : str3;
    }

    /* JADX INFO: renamed from: s */
    public final void m25287s(Bundle bundle, long j8) {
        synchronized (this.f21972l) {
            try {
                if (!this.f21971k) {
                    this.f21719a.mo25154a().m25592t().m25570a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > this.f21719a.m25422w().m25556x(null, false))) {
                    this.f21719a.mo25154a().m25592t().m25571b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > this.f21719a.m25422w().m25556x(null, false))) {
                    this.f21719a.mo25154a().m25592t().m25571b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    C4604L0 c4604l0 = this.f21967g;
                    string2 = c4604l0 != null ? m25286r(c4604l0.f21014o, "Activity") : "Activity";
                }
                C5004E4 c5004e4 = this.f21963c;
                if (this.f21968h && c5004e4 != null) {
                    this.f21968h = false;
                    boolean zEquals = Objects.equals(c5004e4.f21850b, string2);
                    boolean zEquals2 = Objects.equals(c5004e4.f21849a, string);
                    if (zEquals && zEquals2) {
                        this.f21719a.mo25154a().m25592t().m25570a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                C5140X2 c5140x2 = this.f21719a;
                c5140x2.mo25154a().m25595w().m25572c("Logging screen view with name, class", string == null ? "null" : string, string2 == null ? "null" : string2);
                C5004E4 c5004e5 = this.f21963c == null ? this.f21964d : this.f21963c;
                C5004E4 c5004e6 = new C5004E4(string, string2, c5140x2.m25397C().m26138p0(), true, j8);
                this.f21963c = c5004e6;
                this.f21964d = c5004e5;
                this.f21969i = c5004e6;
                c5140x2.mo25155b().m25375t(new RunnableC5012F4(this, bundle, c5004e6, c5004e5, c5140x2.mo25158f().mo23444c()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m25288t(C4604L0 c4604l0, String str, String str2) {
        C5140X2 c5140x2 = this.f21719a;
        if (!c5140x2.m25422w().m25542N()) {
            c5140x2.mo25154a().m25592t().m25570a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        C5004E4 c5004e4 = this.f21963c;
        if (c5004e4 == null) {
            c5140x2.mo25154a().m25592t().m25570a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        Map map = this.f21966f;
        Integer numValueOf = Integer.valueOf(c4604l0.f21013n);
        if (map.get(numValueOf) == null) {
            c5140x2.mo25154a().m25592t().m25570a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = m25286r(c4604l0.f21014o, "Activity");
        }
        String str3 = c5004e4.f21850b;
        String str4 = c5004e4.f21849a;
        boolean zEquals = Objects.equals(str3, str2);
        boolean zEquals2 = Objects.equals(str4, str);
        if (zEquals && zEquals2) {
            c5140x2.mo25154a().m25592t().m25570a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > c5140x2.m25422w().m25556x(null, false))) {
            c5140x2.mo25154a().m25592t().m25571b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > c5140x2.m25422w().m25556x(null, false))) {
            c5140x2.mo25154a().m25592t().m25571b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        c5140x2.mo25154a().m25595w().m25572c("Setting current screen to name, class", str == null ? "null" : str, str2);
        C5004E4 c5004e5 = new C5004E4(str, str2, c5140x2.m25397C().m26138p0());
        map.put(numValueOf, c5004e5);
        m25276F(c4604l0.f21014o, c5004e5, true);
    }

    /* JADX INFO: renamed from: u */
    public final C5004E4 m25289u() {
        return this.f21963c;
    }

    /* JADX INFO: renamed from: v */
    public final void m25290v(C4604L0 c4604l0, Bundle bundle) {
        Bundle bundle2;
        if (!this.f21719a.m25422w().m25542N() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f21966f.put(Integer.valueOf(c4604l0.f21013n), new C5004E4(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    /* JADX INFO: renamed from: w */
    public final void m25291w(C4604L0 c4604l0) {
        Object obj = this.f21972l;
        synchronized (obj) {
            this.f21971k = true;
            if (!Objects.equals(c4604l0, this.f21967g)) {
                synchronized (obj) {
                    this.f21967g = c4604l0;
                    this.f21968h = false;
                    C5140X2 c5140x2 = this.f21719a;
                    if (c5140x2.m25422w().m25542N()) {
                        this.f21969i = null;
                        c5140x2.mo25155b().m25375t(new RunnableC5059L4(this));
                    }
                }
            }
        }
        C5140X2 c5140x3 = this.f21719a;
        if (!c5140x3.m25422w().m25542N()) {
            this.f21963c = this.f21969i;
            c5140x3.mo25155b().m25375t(new RunnableC5028H4(this));
            return;
        }
        m25276F(c4604l0.f21014o, m25279p(c4604l0), false);
        C4984C0 c4984c0M25407M = this.f21719a.m25407M();
        C5140X2 c5140x4 = c4984c0M25407M.f21719a;
        c5140x4.mo25155b().m25375t(new RunnableC5167b0(c4984c0M25407M, c5140x4.mo25158f().mo23444c()));
    }

    /* JADX INFO: renamed from: x */
    public final void m25292x(C4604L0 c4604l0) {
        synchronized (this.f21972l) {
            this.f21971k = false;
            this.f21968h = true;
        }
        C5140X2 c5140x2 = this.f21719a;
        long jMo23444c = c5140x2.mo25158f().mo23444c();
        if (!c5140x2.m25422w().m25542N()) {
            this.f21963c = null;
            c5140x2.mo25155b().m25375t(new RunnableC5036I4(this, jMo23444c));
        } else {
            C5004E4 c5004e4M25279p = m25279p(c4604l0);
            this.f21964d = this.f21963c;
            this.f21963c = null;
            c5140x2.mo25155b().m25375t(new RunnableC5044J4(this, c5004e4M25279p, jMo23444c));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m25293y(C4604L0 c4604l0, Bundle bundle) {
        C5004E4 c5004e4;
        if (!this.f21719a.m25422w().m25542N() || bundle == null || (c5004e4 = (C5004E4) this.f21966f.get(Integer.valueOf(c4604l0.f21013n))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", c5004e4.f21851c);
        bundle2.putString("name", c5004e4.f21849a);
        bundle2.putString("referrer_name", c5004e4.f21850b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX INFO: renamed from: z */
    public final void m25294z(C4604L0 c4604l0) {
        synchronized (this.f21972l) {
            try {
                if (Objects.equals(this.f21967g, c4604l0)) {
                    this.f21967g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f21719a.m25422w().m25542N()) {
            this.f21966f.remove(Integer.valueOf(c4604l0.f21013n));
        }
    }
}
