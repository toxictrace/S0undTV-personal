package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.util.C4473h;
import com.google.android.gms.common.util.InterfaceC4470e;
import com.google.android.gms.internal.measurement.AbstractC4843m4;
import com.google.android.gms.internal.measurement.C4586J0;
import com.google.android.gms.internal.measurement.C4792g7;
import com.google.android.gms.internal.measurement.EnumC4815j3;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import p027D.AbstractC0274b;
import p239a4.AbstractC3261n;
import p282e4.C5986e;
import p358m4.C6643a;
import p358m4.EnumC6663u;
import p358m4.EnumC6664v;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.X2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5140X2 implements InterfaceC4987C3 {

    /* JADX INFO: renamed from: E */
    private static volatile C5140X2 f22122E;

    /* JADX INFO: renamed from: A */
    private int f22123A;

    /* JADX INFO: renamed from: B */
    private int f22124B;

    /* JADX INFO: renamed from: D */
    final long f22126D;

    /* JADX INFO: renamed from: a */
    private final Context f22127a;

    /* JADX INFO: renamed from: b */
    private final boolean f22128b;

    /* JADX INFO: renamed from: c */
    private final C5198f f22129c;

    /* JADX INFO: renamed from: d */
    private final C5254m f22130d;

    /* JADX INFO: renamed from: e */
    private final C5002E2 f22131e;

    /* JADX INFO: renamed from: f */
    private final C5289q2 f22132f;

    /* JADX INFO: renamed from: g */
    private final C5112T2 f22133g;

    /* JADX INFO: renamed from: h */
    private final C5074N5 f22134h;

    /* JADX INFO: renamed from: i */
    private final C5365z6 f22135i;

    /* JADX INFO: renamed from: j */
    private final C5233j2 f22136j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC4470e f22137k;

    /* JADX INFO: renamed from: l */
    private final C5066M4 f22138l;

    /* JADX INFO: renamed from: m */
    private final C5347x4 f22139m;

    /* JADX INFO: renamed from: n */
    private final C4984C0 f22140n;

    /* JADX INFO: renamed from: o */
    private final C4980B4 f22141o;

    /* JADX INFO: renamed from: p */
    private final String f22142p;

    /* JADX INFO: renamed from: q */
    private C5225i2 f22143q;

    /* JADX INFO: renamed from: r */
    private C5340w5 f22144r;

    /* JADX INFO: renamed from: s */
    private C4967A f22145s;

    /* JADX INFO: renamed from: t */
    private C5209g2 f22146t;

    /* JADX INFO: renamed from: u */
    private C4996D4 f22147u;

    /* JADX INFO: renamed from: w */
    private Boolean f22149w;

    /* JADX INFO: renamed from: x */
    private long f22150x;

    /* JADX INFO: renamed from: y */
    private volatile Boolean f22151y;

    /* JADX INFO: renamed from: z */
    private volatile boolean f22152z;

    /* JADX INFO: renamed from: v */
    private boolean f22148v = false;

    /* JADX INFO: renamed from: C */
    private final AtomicInteger f22125C = new AtomicInteger(0);

    C5140X2(C5019G3 c5019g3) {
        AbstractC3261n.m14643j(c5019g3);
        Context context = c5019g3.f21880a;
        C5198f c5198f = new C5198f(context);
        this.f22129c = c5198f;
        AbstractC5132W1.f22113a = c5198f;
        this.f22127a = context;
        this.f22128b = c5019g3.f21884e;
        this.f22151y = c5019g3.f21881b;
        this.f22142p = c5019g3.f21886g;
        this.f22152z = true;
        AbstractC4843m4.m24665b(context);
        InterfaceC4470e interfaceC4470eM23448d = C4473h.m23448d();
        this.f22137k = interfaceC4470eM23448d;
        Long l8 = c5019g3.f21885f;
        this.f22126D = l8 != null ? l8.longValue() : interfaceC4470eM23448d.mo23442a();
        this.f22130d = new C5254m(this);
        C5002E2 c5002e2 = new C5002E2(this);
        c5002e2.m25172m();
        this.f22131e = c5002e2;
        C5289q2 c5289q2 = new C5289q2(this);
        c5289q2.m25172m();
        this.f22132f = c5289q2;
        C5365z6 c5365z6 = new C5365z6(this);
        c5365z6.m25172m();
        this.f22135i = c5365z6;
        this.f22136j = new C5233j2(new C5011F3(c5019g3, this));
        this.f22140n = new C4984C0(this);
        C5066M4 c5066m4 = new C5066M4(this);
        c5066m4.m25485k();
        this.f22138l = c5066m4;
        C5347x4 c5347x4 = new C5347x4(this);
        c5347x4.m25485k();
        this.f22139m = c5347x4;
        C5074N5 c5074n5 = new C5074N5(this);
        c5074n5.m25485k();
        this.f22134h = c5074n5;
        C4980B4 c4980b4 = new C4980B4(this);
        c4980b4.m25172m();
        this.f22141o = c4980b4;
        C5112T2 c5112t2 = new C5112T2(this);
        c5112t2.m25172m();
        this.f22133g = c5112t2;
        C4586J0 c4586j0 = c5019g3.f21883d;
        boolean z8 = c4586j0 == null || c4586j0.f20991o == 0;
        if (context.getApplicationContext() instanceof Application) {
            m25393t(c5347x4);
            if (c5347x4.f21719a.f22127a.getApplicationContext() instanceof Application) {
                Application application = (Application) c5347x4.f21719a.f22127a.getApplicationContext();
                if (c5347x4.f22857c == null) {
                    c5347x4.f22857c = new C5251l4(c5347x4);
                }
                if (z8) {
                    application.unregisterActivityLifecycleCallbacks(c5347x4.f22857c);
                    application.registerActivityLifecycleCallbacks(c5347x4.f22857c);
                    C5289q2 c5289q3 = c5347x4.f21719a.f22132f;
                    m25394u(c5289q3);
                    c5289q3.m25595w().m25570a("Registered activity lifecycle callback");
                }
            }
        } else {
            m25394u(c5289q2);
            c5289q2.m25590r().m25570a("Application context is not an Application");
        }
        c5112t2.m25375t(new RunnableC5126V2(this, c5019g3));
    }

    /* JADX INFO: renamed from: O */
    public static C5140X2 m25389O(Context context, C4586J0 c4586j0, Long l8) {
        Bundle bundle;
        if (c4586j0 != null) {
            Bundle bundle2 = c4586j0.f20993q;
            c4586j0 = new C4586J0(c4586j0.f20990n, c4586j0.f20991o, c4586j0.f20992p, bundle2, null);
        }
        AbstractC3261n.m14643j(context);
        AbstractC3261n.m14643j(context.getApplicationContext());
        if (f22122E == null) {
            synchronized (C5140X2.class) {
                try {
                    if (f22122E == null) {
                        f22122E = new C5140X2(new C5019G3(context, c4586j0, l8));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (c4586j0 != null && (bundle = c4586j0.f20993q) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            AbstractC3261n.m14643j(f22122E);
            f22122E.f22151y = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        AbstractC3261n.m14643j(f22122E);
        return f22122E;
    }

    /* JADX INFO: renamed from: q */
    static final void m25390q() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    /* JADX INFO: renamed from: r */
    private static final void m25391r(AbstractC5001E1 abstractC5001E1) {
        if (abstractC5001E1 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: renamed from: s */
    private static final void m25392s(AbstractC4971A3 abstractC4971A3) {
        if (abstractC4971A3 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    /* JADX INFO: renamed from: t */
    private static final void m25393t(AbstractC5201f2 abstractC5201f2) {
        if (abstractC5201f2 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC5201f2.m25483i()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC5201f2.getClass())));
        }
    }

    /* JADX INFO: renamed from: u */
    private static final void m25394u(AbstractC4979B3 abstractC4979B3) {
        if (abstractC4979B3 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC4979B3.m25170k()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC4979B3.getClass())));
        }
    }

    /* JADX INFO: renamed from: A */
    final C5112T2 m25395A() {
        return this.f22133g;
    }

    /* JADX INFO: renamed from: B */
    public final C5347x4 m25396B() {
        C5347x4 c5347x4 = this.f22139m;
        m25393t(c5347x4);
        return c5347x4;
    }

    /* JADX INFO: renamed from: C */
    public final C5365z6 m25397C() {
        C5365z6 c5365z6 = this.f22135i;
        m25392s(c5365z6);
        return c5365z6;
    }

    /* JADX INFO: renamed from: D */
    public final C5233j2 m25398D() {
        return this.f22136j;
    }

    /* JADX INFO: renamed from: E */
    public final C5225i2 m25399E() {
        m25393t(this.f22143q);
        return this.f22143q;
    }

    /* JADX INFO: renamed from: F */
    public final C4980B4 m25400F() {
        C4980B4 c4980b4 = this.f22141o;
        m25394u(c4980b4);
        return c4980b4;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m25401G() {
        return this.f22128b;
    }

    /* JADX INFO: renamed from: H */
    public final String m25402H() {
        return this.f22142p;
    }

    /* JADX INFO: renamed from: I */
    public final C5066M4 m25403I() {
        C5066M4 c5066m4 = this.f22138l;
        m25393t(c5066m4);
        return c5066m4;
    }

    /* JADX INFO: renamed from: J */
    public final C5340w5 m25404J() {
        m25393t(this.f22144r);
        return this.f22144r;
    }

    /* JADX INFO: renamed from: K */
    public final C4967A m25405K() {
        m25394u(this.f22145s);
        return this.f22145s;
    }

    /* JADX INFO: renamed from: L */
    public final C5209g2 m25406L() {
        m25393t(this.f22146t);
        return this.f22146t;
    }

    /* JADX INFO: renamed from: M */
    public final C4984C0 m25407M() {
        C4984C0 c4984c0 = this.f22140n;
        m25391r(c4984c0);
        return c4984c0;
    }

    /* JADX INFO: renamed from: N */
    public final C4996D4 m25408N() {
        m25391r(this.f22147u);
        return this.f22147u;
    }

    /* JADX INFO: renamed from: P */
    final void m25409P(boolean z8) {
        this.f22151y = Boolean.valueOf(z8);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC4987C3
    /* JADX INFO: renamed from: a */
    public final C5289q2 mo25154a() {
        C5289q2 c5289q2 = this.f22132f;
        m25394u(c5289q2);
        return c5289q2;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC4987C3
    /* JADX INFO: renamed from: b */
    public final C5112T2 mo25155b() {
        C5112T2 c5112t2 = this.f22133g;
        m25394u(c5112t2);
        return c5112t2;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC4987C3
    /* JADX INFO: renamed from: c */
    public final C5198f mo25156c() {
        return this.f22129c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m25410d() {
        return this.f22151y != null && this.f22151y.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC4987C3
    /* JADX INFO: renamed from: e */
    public final Context mo25157e() {
        return this.f22127a;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC4987C3
    /* JADX INFO: renamed from: f */
    public final InterfaceC4470e mo25158f() {
        return this.f22137k;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m25411g() {
        return m25412h() == 0;
    }

    /* JADX INFO: renamed from: h */
    public final int m25412h() {
        C5112T2 c5112t2 = this.f22133g;
        m25394u(c5112t2);
        c5112t2.mo25160h();
        C5254m c5254m = this.f22130d;
        if (c5254m.m25540L()) {
            return 1;
        }
        m25394u(c5112t2);
        c5112t2.mo25160h();
        if (!this.f22152z) {
            return 8;
        }
        C5002E2 c5002e2 = this.f22131e;
        m25392s(c5002e2);
        Boolean boolM25226t = c5002e2.m25226t();
        if (boolM25226t != null) {
            return boolM25226t.booleanValue() ? 0 : 3;
        }
        C5198f c5198f = c5254m.f21719a.f22129c;
        Boolean boolM25538J = c5254m.m25538J("firebase_analytics_collection_enabled");
        if (boolM25538J != null) {
            return boolM25538J.booleanValue() ? 0 : 4;
        }
        return (this.f22151y == null || this.f22151y.booleanValue()) ? 0 : 7;
    }

    /* JADX INFO: renamed from: i */
    public final void m25413i(boolean z8) {
        C5112T2 c5112t2 = this.f22133g;
        m25394u(c5112t2);
        c5112t2.mo25160h();
        this.f22152z = z8;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m25414j() {
        C5112T2 c5112t2 = this.f22133g;
        m25394u(c5112t2);
        c5112t2.mo25160h();
        return this.f22152z;
    }

    /* JADX INFO: renamed from: k */
    final void m25415k() {
        this.f22123A++;
    }

    /* JADX INFO: renamed from: l */
    final void m25416l() {
        this.f22125C.incrementAndGet();
    }

    /* JADX INFO: renamed from: m */
    protected final boolean m25417m() {
        if (!this.f22148v) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        C5112T2 c5112t2 = this.f22133g;
        m25394u(c5112t2);
        c5112t2.mo25160h();
        Boolean bool = this.f22149w;
        if (bool == null || this.f22150x == 0 || (!bool.booleanValue() && Math.abs(this.f22137k.mo23444c() - this.f22150x) > 1000)) {
            this.f22150x = this.f22137k.mo23444c();
            C5365z6 c5365z6 = this.f22135i;
            m25392s(c5365z6);
            boolean z8 = false;
            if (c5365z6.m26116M("android.permission.INTERNET")) {
                m25392s(c5365z6);
                if (c5365z6.m26116M("android.permission.ACCESS_NETWORK_STATE")) {
                    Context context = this.f22127a;
                    if (C5986e.m30038a(context).m30036e() || this.f22130d.m25551m() || (C5365z6.m26098j0(context) && C5365z6.m26092E(context, false))) {
                        z8 = true;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z8);
            this.f22149w = boolValueOf;
            if (boolValueOf.booleanValue()) {
                m25392s(c5365z6);
                this.f22149w = Boolean.valueOf(c5365z6.m26136o(m25406L().m25491r()));
            }
        }
        return this.f22149w.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:0x0116  */
    /* JADX INFO: renamed from: n */
    public final boolean m25418n() {
        NetworkInfo activeNetworkInfo;
        Bundle bundle;
        C5350y c5350yM26054h;
        int i8;
        String str;
        C5112T2 c5112t2 = this.f22133g;
        m25394u(c5112t2);
        c5112t2.mo25160h();
        C4980B4 c4980b4 = this.f22141o;
        m25394u(c4980b4);
        m25394u(c4980b4);
        String strM25490q = m25406L().m25490q();
        if (!this.f22130d.m25541M()) {
            C5289q2 c5289q2 = this.f22132f;
            m25394u(c5289q2);
            c5289q2.m25595w().m25570a("ADID collection is disabled from Manifest. Skipping");
            return false;
        }
        C5002E2 c5002e2 = this.f22131e;
        m25392s(c5002e2);
        Pair pairM25221o = c5002e2.m25221o(strM25490q);
        if (((Boolean) pairM25221o.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairM25221o.first)) {
            C5289q2 c5289q3 = this.f22132f;
            m25394u(c5289q3);
            c5289q3.m25595w().m25570a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return false;
        }
        m25394u(c4980b4);
        c4980b4.m25171l();
        ConnectivityManager connectivityManager = (ConnectivityManager) c4980b4.f21719a.f22127a.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
                activeNetworkInfo = null;
            }
        } else {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            C5289q2 c5289q4 = this.f22132f;
            m25394u(c5289q4);
            c5289q4.m25590r().m25570a("Network is not available for Deferred Deep Link request. Skipping");
            return false;
        }
        StringBuilder sb = new StringBuilder();
        C5340w5 c5340w5M25404J = m25404J();
        c5340w5M25404J.mo25160h();
        c5340w5M25404J.m25484j();
        if (c5340w5M25404J.m25982y()) {
            C5365z6 c5365z6 = c5340w5M25404J.f21719a.f22135i;
            m25392s(c5365z6);
            if (c5365z6.m26123W() >= 234200) {
                C5347x4 c5347x4 = this.f22139m;
                m25393t(c5347x4);
                C5140X2 c5140x2 = c5347x4.f21719a;
                c5347x4.mo25160h();
                C6643a c6643aM25971l0 = c5140x2.m25404J().m25971l0();
                if (c6643aM25971l0 != null) {
                }
                if (bundle == null) {
                    i8 = this.f22124B;
                    this.f22124B = i8 + 1;
                    if (i8 < 10) {
                    }
                    C5289q2 c5289q5 = this.f22132f;
                    m25394u(c5289q5);
                    if (i8 < 10) {
                        str = "Retrying.";
                    } else {
                        str = "Skipping.";
                    }
                    C5273o2 c5273o2M25594v = c5289q5.m25594v();
                    StringBuilder sb2 = new StringBuilder(str.length() + 60);
                    sb2.append("Failed to retrieve DMA consent from the service, ");
                    sb2.append(str);
                    sb2.append(" retryCount");
                    c5273o2M25594v.m25571b(sb2.toString(), Integer.valueOf(this.f22124B));
                    return z;
                }
                C5003E3 c5003e3M25235e = C5003E3.m25235e(bundle, 100);
                sb.append("&gcs=");
                sb.append(c5003e3M25235e.m25245k());
                c5350yM26054h = C5350y.m26054h(bundle, 100);
                sb.append("&dma=");
                sb.append(!Objects.equals(c5350yM26054h.m26062j(), Boolean.FALSE) ? 1 : 0);
                if (!TextUtils.isEmpty(c5350yM26054h.m26063k())) {
                    sb.append("&dma_cps=");
                    sb.append(c5350yM26054h.m26063k());
                }
                int i9 = !Objects.equals(C5350y.m26055i(bundle), Boolean.TRUE) ? 1 : 0;
                sb.append("&npa=");
                sb.append(i9);
                C5289q2 c5289q6 = this.f22132f;
                m25394u(c5289q6);
                c5289q6.m25595w().m25571b("Consent query parameters to Bow", sb);
            }
        } else {
            C5347x4 c5347x5 = this.f22139m;
            m25393t(c5347x5);
            C5140X2 c5140x3 = c5347x5.f21719a;
            c5347x5.mo25160h();
            C6643a c6643aM25971l1 = c5140x3.m25404J().m25971l0();
            bundle = c6643aM25971l1 != null ? c6643aM25971l1.f29324n : null;
            if (bundle == null) {
                i8 = this.f22124B;
                this.f22124B = i8 + 1;
                boolean z8 = i8 < 10;
                C5289q2 c5289q7 = this.f22132f;
                m25394u(c5289q7);
                if (i8 < 10) {
                    str = "Retrying.";
                } else {
                    str = "Skipping.";
                }
                C5273o2 c5273o2M25594v2 = c5289q7.m25594v();
                StringBuilder sb3 = new StringBuilder(str.length() + 60);
                sb3.append("Failed to retrieve DMA consent from the service, ");
                sb3.append(str);
                sb3.append(" retryCount");
                c5273o2M25594v2.m25571b(sb3.toString(), Integer.valueOf(this.f22124B));
                return z8;
            }
            C5003E3 c5003e3M25235e2 = C5003E3.m25235e(bundle, 100);
            sb.append("&gcs=");
            sb.append(c5003e3M25235e2.m25245k());
            c5350yM26054h = C5350y.m26054h(bundle, 100);
            sb.append("&dma=");
            sb.append(!Objects.equals(c5350yM26054h.m26062j(), Boolean.FALSE) ? 1 : 0);
            if (!TextUtils.isEmpty(c5350yM26054h.m26063k())) {
                sb.append("&dma_cps=");
                sb.append(c5350yM26054h.m26063k());
            }
            int i10 = !Objects.equals(C5350y.m26055i(bundle), Boolean.TRUE) ? 1 : 0;
            sb.append("&npa=");
            sb.append(i10);
            C5289q2 c5289q8 = this.f22132f;
            m25394u(c5289q8);
            c5289q8.m25595w().m25571b("Consent query parameters to Bow", sb);
        }
        C5365z6 c5365z7 = this.f22135i;
        m25392s(c5365z7);
        m25406L().f21719a.f22130d.m25529A();
        String str2 = (String) pairM25221o.first;
        C5002E2 c5002e3 = this.f22131e;
        m25392s(c5002e3);
        URL urlM26134i0 = c5365z7.m26134i0(133005L, strM25490q, str2, c5002e3.f21841v.m25167a() - 1, sb.toString());
        if (urlM26134i0 != null) {
            C4980B4 c4980b5 = this.f22141o;
            m25394u(c4980b5);
            InterfaceC5355y4 interfaceC5355y4 = new InterfaceC5355y4() { // from class: com.google.android.gms.measurement.internal.W2
                @Override // com.google.android.gms.measurement.internal.InterfaceC5355y4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo25388a(String str3, int i11, Throwable th, byte[] bArr, Map map) {
                    this.f22114a.m25419o(str3, i11, th, bArr, map);
                }
            };
            c4980b5.m25171l();
            AbstractC3261n.m14643j(urlM26134i0);
            AbstractC3261n.m14643j(interfaceC5355y4);
            C5112T2 c5112t3 = c4980b5.f21719a.f22133g;
            m25394u(c5112t3);
            c5112t3.m25378w(new RunnableC4972A4(c4980b5, strM25490q, urlM26134i0, null, null, interfaceC5355y4));
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    final /* synthetic */ void m25419o(String str, int i8, Throwable th, byte[] bArr, Map map) {
        int i9;
        if (i8 != 200 && i8 != 204) {
            i9 = 304;
            if (i8 != 304) {
                i9 = i8;
            }
            C5289q2 c5289q2 = this.f22132f;
            m25394u(c5289q2);
            c5289q2.m25590r().m25572c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i9), th);
        }
        i9 = i8;
        if (th == null) {
            C5002E2 c5002e2 = this.f22131e;
            m25392s(c5002e2);
            c5002e2.f21840u.m26071b(true);
            if (bArr == null || bArr.length == 0) {
                C5289q2 c5289q3 = this.f22132f;
                m25394u(c5289q3);
                c5289q3.m25594v().m25570a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String strOptString = jSONObject.optString("deeplink", "");
                if (TextUtils.isEmpty(strOptString)) {
                    C5289q2 c5289q4 = this.f22132f;
                    m25394u(c5289q4);
                    c5289q4.m25594v().m25570a("Deferred Deep Link is empty.");
                    return;
                }
                String strOptString2 = jSONObject.optString("gclid", "");
                String strOptString3 = jSONObject.optString("gbraid", "");
                String strOptString4 = jSONObject.optString("gad_source", "");
                double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                C5365z6 c5365z6 = this.f22135i;
                m25392s(c5365z6);
                C5140X2 c5140x2 = c5365z6.f21719a;
                if (!TextUtils.isEmpty(strOptString)) {
                    Context context = c5140x2.f22127a;
                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                    if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                        if (!TextUtils.isEmpty(strOptString3)) {
                            bundle.putString("gbraid", strOptString3);
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            bundle.putString("gad_source", strOptString4);
                        }
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f22139m.m26040t("auto", "_cmp", bundle);
                        m25392s(c5365z6);
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                Context context2 = c5365z6.f21719a.f22127a;
                                if (Build.VERSION.SDK_INT < 34) {
                                    context2.sendBroadcast(intent);
                                    return;
                                } else {
                                    context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                    return;
                                }
                            }
                            return;
                        } catch (RuntimeException e9) {
                            C5289q2 c5289q5 = c5365z6.f21719a.f22132f;
                            m25394u(c5289q5);
                            c5289q5.m25587o().m25571b("Failed to persist Deferred Deep Link. exception", e9);
                            return;
                        }
                    }
                }
                C5289q2 c5289q6 = this.f22132f;
                m25394u(c5289q6);
                c5289q6.m25590r().m25573d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                return;
            } catch (JSONException e10) {
                C5289q2 c5289q7 = this.f22132f;
                m25394u(c5289q7);
                c5289q7.m25587o().m25571b("Failed to parse the Deferred Deep Link response. exception", e10);
                return;
            }
        }
        C5289q2 c5289q8 = this.f22132f;
        m25394u(c5289q8);
        c5289q8.m25590r().m25572c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i9), th);
    }

    /* JADX INFO: renamed from: p */
    final /* synthetic */ void m25420p(C5019G3 c5019g3) {
        C5112T2 c5112t2 = this.f22133g;
        m25394u(c5112t2);
        c5112t2.mo25160h();
        C5254m c5254m = this.f22130d;
        c5254m.m25553u();
        C4967A c4967a = new C4967A(this);
        c4967a.m25172m();
        this.f22145s = c4967a;
        C4586J0 c4586j0 = c5019g3.f21883d;
        C5209g2 c5209g2 = new C5209g2(this, c5019g3.f21882c, c4586j0 == null ? 0L : c4586j0.f20990n);
        c5209g2.m25485k();
        this.f22146t = c5209g2;
        C5225i2 c5225i2 = new C5225i2(this);
        c5225i2.m25485k();
        this.f22143q = c5225i2;
        C5340w5 c5340w5 = new C5340w5(this);
        c5340w5.m25485k();
        this.f22144r = c5340w5;
        C5365z6 c5365z6 = this.f22135i;
        c5365z6.m25173n();
        this.f22131e.m25173n();
        this.f22146t.m25486l();
        C4996D4 c4996d4 = new C4996D4(this);
        c4996d4.m25485k();
        this.f22147u = c4996d4;
        c4996d4.m25486l();
        C5289q2 c5289q2 = this.f22132f;
        m25394u(c5289q2);
        C5273o2 c5273o2M25593u = c5289q2.m25593u();
        c5254m.m25529A();
        c5273o2M25593u.m25571b("App measurement initialized, version", 133005L);
        m25394u(c5289q2);
        c5289q2.m25593u().m25570a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strM25490q = c5209g2.m25490q();
        m25392s(c5365z6);
        if (c5365z6.m26117P(strM25490q, c5254m.m25546R())) {
            m25394u(c5289q2);
            c5289q2.m25593u().m25570a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            m25394u(c5289q2);
            c5289q2.m25593u().m25570a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM25490q)));
        }
        m25394u(c5289q2);
        c5289q2.m25594v().m25570a("Debug-level message logging enabled");
        int i8 = this.f22123A;
        AtomicInteger atomicInteger = this.f22125C;
        if (i8 != atomicInteger.get()) {
            m25394u(c5289q2);
            c5289q2.m25587o().m25572c("Not all components initialized", Integer.valueOf(this.f22123A), Integer.valueOf(atomicInteger.get()));
        }
        this.f22148v = true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0034  */
    /* JADX WARN: Code duplicated, block: B:13:0x006b  */
    /* JADX WARN: Code duplicated, block: B:20:0x00af  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032 A[DONT_INVERT] */
    /* JADX INFO: renamed from: v */
    protected final void m25421v(C4586J0 c4586j0) {
        C5003E3 c5003e3M25233a;
        Bundle bundle;
        C5112T2 c5112t2 = this.f22133g;
        m25394u(c5112t2);
        c5112t2.mo25160h();
        EnumC4815j3 enumC4815j3M25201q = m25408N().m25201q();
        EnumC4815j3 enumC4815j3 = EnumC4815j3.CLIENT_UPLOAD_ELIGIBLE;
        C4792g7.m24609a();
        C5177c2 c5177c2 = AbstractC5185d2.f22284R0;
        C5254m c5254m = this.f22130d;
        boolean zM25536H = c5254m.m25536H(null, c5177c2);
        boolean z8 = enumC4815j3M25201q == enumC4815j3;
        if (zM25536H) {
            C5365z6 c5365z6 = this.f22135i;
            m25392s(c5365z6);
            if (c5365z6.m26110G()) {
                C5365z6 c5365z7 = this.f22135i;
                m25392s(c5365z7);
                c5365z7.mo25160h();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                C5022G6 c5022g6 = new C5022G6(c5365z7.f21719a);
                C5140X2 c5140x2 = c5365z7.f21719a;
                AbstractC0274b.m1187j(c5140x2.f22127a, c5022g6, intentFilter, 2);
                C5289q2 c5289q2 = c5140x2.f22132f;
                m25394u(c5289q2);
                c5289q2.m25594v().m25570a("Registered app receiver");
                if (z8) {
                    m25408N().m25199o(((Long) AbstractC5185d2.f22253C.m25442b(null)).longValue());
                }
            } else if (z8) {
                z8 = true;
                C5365z6 c5365z8 = this.f22135i;
                m25392s(c5365z8);
                c5365z8.mo25160h();
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter2.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                C5022G6 c5022g7 = new C5022G6(c5365z8.f21719a);
                C5140X2 c5140x3 = c5365z8.f21719a;
                AbstractC0274b.m1187j(c5140x3.f22127a, c5022g7, intentFilter2, 2);
                C5289q2 c5289q3 = c5140x3.f22132f;
                m25394u(c5289q3);
                c5289q3.m25594v().m25570a("Registered app receiver");
                if (z8) {
                    m25408N().m25199o(((Long) AbstractC5185d2.f22253C.m25442b(null)).longValue());
                }
            }
        } else if (z8) {
            z8 = true;
            C5365z6 c5365z9 = this.f22135i;
            m25392s(c5365z9);
            c5365z9.mo25160h();
            IntentFilter intentFilter3 = new IntentFilter();
            intentFilter3.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intentFilter3.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
            C5022G6 c5022g8 = new C5022G6(c5365z9.f21719a);
            C5140X2 c5140x4 = c5365z9.f21719a;
            AbstractC0274b.m1187j(c5140x4.f22127a, c5022g8, intentFilter3, 2);
            C5289q2 c5289q4 = c5140x4.f22132f;
            m25394u(c5289q4);
            c5289q4.m25594v().m25570a("Registered app receiver");
            if (z8) {
                m25408N().m25199o(((Long) AbstractC5185d2.f22253C.m25442b(null)).longValue());
            }
        }
        C5002E2 c5002e2 = this.f22131e;
        m25392s(c5002e2);
        C5003E3 c5003e3M25229w = c5002e2.m25229w();
        int iM25243b = c5003e3M25229w.m25243b();
        EnumC6663u enumC6663uM25543O = c5254m.m25543O("google_analytics_default_allow_ad_storage", false);
        EnumC6663u enumC6663uM25543O2 = c5254m.m25543O("google_analytics_default_allow_analytics_storage", false);
        EnumC6663u enumC6663u = EnumC6663u.UNINITIALIZED;
        if (enumC6663uM25543O == enumC6663u && enumC6663uM25543O2 == enumC6663u) {
            if (!TextUtils.isEmpty(m25406L().m25491r())) {
                C5347x4 c5347x4 = this.f22139m;
                m25393t(c5347x4);
                c5347x4.m26035q0(new C5003E3(null, null, -10), false);
            }
            c5003e3M25233a = null;
        } else {
            m25392s(c5002e2);
            if (c5002e2.m25228v(-10)) {
                c5003e3M25233a = C5003E3.m25233a(enumC6663uM25543O, enumC6663uM25543O2, -10);
            } else {
                if (!TextUtils.isEmpty(m25406L().m25491r()) && (iM25243b == 0 || iM25243b == 30 || iM25243b == 10 || iM25243b == 40)) {
                    C5347x4 c5347x5 = this.f22139m;
                    m25393t(c5347x5);
                    c5347x5.m26035q0(new C5003E3(null, null, -10), false);
                }
                c5003e3M25233a = null;
            }
        }
        if (c5003e3M25233a != null) {
            C5347x4 c5347x6 = this.f22139m;
            m25393t(c5347x6);
            c5347x6.m26035q0(c5003e3M25233a, true);
            c5003e3M25229w = c5003e3M25233a;
        }
        C5347x4 c5347x7 = this.f22139m;
        m25393t(c5347x7);
        c5347x7.m26030o(c5003e3M25229w);
        m25392s(c5002e2);
        int iM26057b = c5002e2.m25227u().m26057b();
        EnumC6663u enumC6663uM25543O3 = c5254m.m25543O("google_analytics_default_allow_ad_personalization_signals", true);
        if (enumC6663uM25543O3 != enumC6663u) {
            C5289q2 c5289q5 = this.f22132f;
            m25394u(c5289q5);
            c5289q5.m25595w().m25571b("Default ad personalization consent from Manifest", enumC6663uM25543O3);
        }
        EnumC6663u enumC6663uM25543O4 = c5254m.m25543O("google_analytics_default_allow_ad_user_data", true);
        if (enumC6663uM25543O4 != enumC6663u && C5003E3.m25242u(-10, iM26057b)) {
            m25393t(c5347x7);
            c5347x7.m26033p0(C5350y.m26052a(enumC6663uM25543O4, -10), true);
        } else if (!TextUtils.isEmpty(m25406L().m25491r()) && (iM26057b == 0 || iM26057b == 30)) {
            m25393t(c5347x7);
            c5347x7.m26033p0(new C5350y((Boolean) null, -10, (Boolean) null, (String) null), true);
        } else if (TextUtils.isEmpty(m25406L().m25491r()) && c4586j0 != null && (bundle = c4586j0.f20993q) != null && C5003E3.m25242u(30, iM26057b)) {
            C5350y c5350yM26054h = C5350y.m26054h(bundle, 30);
            if (c5350yM26054h.m26059d()) {
                m25393t(c5347x7);
                c5347x7.m26033p0(c5350yM26054h, true);
            }
        }
        Boolean boolM25538J = c5254m.m25538J("google_analytics_tcf_data_enabled");
        if (boolM25538J == null || boolM25538J.booleanValue()) {
            C5289q2 c5289q6 = this.f22132f;
            m25394u(c5289q6);
            c5289q6.m25594v().m25570a("TCF client enabled.");
            m25393t(c5347x7);
            c5347x7.m26038s();
            m25393t(c5347x7);
            c5347x7.m26036r();
        }
        m25392s(c5002e2);
        C4978B2 c4978b2 = c5002e2.f21825f;
        if (c4978b2.m25167a() == 0) {
            C5289q2 c5289q7 = this.f22132f;
            m25394u(c5289q7);
            long j8 = this.f22126D;
            c5289q7.m25595w().m25571b("Persisting first open", Long.valueOf(j8));
            m25392s(c5002e2);
            c4978b2.m25168b(j8);
        }
        m25393t(c5347x7);
        c5347x7.f22872r.m25261c();
        if (m25417m()) {
            if (!TextUtils.isEmpty(m25406L().m25491r())) {
                C5365z6 c5365z10 = this.f22135i;
                m25392s(c5365z10);
                String strM25491r = m25406L().m25491r();
                m25392s(c5002e2);
                c5002e2.mo25160h();
                if (c5365z10.m26137p(strM25491r, c5002e2.m25222p().getString("gmp_app_id", null))) {
                    C5289q2 c5289q8 = this.f22132f;
                    m25394u(c5289q8);
                    c5289q8.m25593u().m25570a("Rechecking which service to use due to a GMP App Id change");
                    m25392s(c5002e2);
                    c5002e2.mo25160h();
                    Boolean boolM25226t = c5002e2.m25226t();
                    SharedPreferences.Editor editorEdit = c5002e2.m25222p().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolM25226t != null) {
                        c5002e2.m25225s(boolM25226t);
                    }
                    m25399E().m25500o();
                    this.f22144r.m25939A();
                    this.f22144r.m25980w();
                    m25392s(c5002e2);
                    c4978b2.m25168b(this.f22126D);
                    m25392s(c5002e2);
                    c5002e2.f21827h.m25194b(null);
                }
                m25392s(c5002e2);
                String strM25491r2 = m25406L().m25491r();
                c5002e2.mo25160h();
                SharedPreferences.Editor editorEdit2 = c5002e2.m25222p().edit();
                editorEdit2.putString("gmp_app_id", strM25491r2);
                editorEdit2.apply();
            }
            m25392s(c5002e2);
            if (!c5002e2.m25229w().m25248o(EnumC6664v.ANALYTICS_STORAGE)) {
                m25392s(c5002e2);
                c5002e2.f21827h.m25194b(null);
            }
            m25393t(c5347x7);
            m25392s(c5002e2);
            c5347x7.m25997E(c5002e2.f21827h.m25193a());
            C5365z6 c5365z11 = this.f22135i;
            m25392s(c5365z11);
            try {
                c5365z11.f21719a.f22127a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            } catch (ClassNotFoundException unused) {
                C5002E2 c5002e3 = this.f22131e;
                m25392s(c5002e3);
                C4994D2 c4994d2 = c5002e3.f21842w;
                if (!TextUtils.isEmpty(c4994d2.m25193a())) {
                    C5289q2 c5289q9 = this.f22132f;
                    m25394u(c5289q9);
                    c5289q9.m25590r().m25570a("Remote config removed with active feature rollouts");
                    m25392s(c5002e3);
                    c4994d2.m25194b(null);
                }
            }
            if (!TextUtils.isEmpty(m25406L().m25491r())) {
                boolean zM25411g = m25411g();
                C5002E2 c5002e4 = this.f22131e;
                m25392s(c5002e4);
                if (!c5002e4.m25232z() && !this.f22130d.m25540L()) {
                    m25392s(c5002e4);
                    c5002e4.m25231y(!zM25411g);
                }
                if (zM25411g) {
                    C5347x4 c5347x8 = this.f22139m;
                    m25393t(c5347x8);
                    c5347x8.m26000H();
                }
                C5074N5 c5074n5 = this.f22134h;
                m25393t(c5074n5);
                c5074n5.f21987e.m25295a();
                m25404J().m25974q(new AtomicReference());
                C5340w5 c5340w5M25404J = m25404J();
                m25392s(c5002e4);
                c5340w5M25404J.m25979v(c5002e4.f21845z.m25152a());
            }
        } else if (m25411g()) {
            C5365z6 c5365z12 = this.f22135i;
            m25392s(c5365z12);
            if (!c5365z12.m26116M("android.permission.INTERNET")) {
                C5289q2 c5289q10 = this.f22132f;
                m25394u(c5289q10);
                c5289q10.m25587o().m25570a("App is missing INTERNET permission");
            }
            m25392s(c5365z12);
            if (!c5365z12.m26116M("android.permission.ACCESS_NETWORK_STATE")) {
                C5289q2 c5289q11 = this.f22132f;
                m25394u(c5289q11);
                c5289q11.m25587o().m25570a("App is missing ACCESS_NETWORK_STATE permission");
            }
            Context context = this.f22127a;
            if (!C5986e.m30038a(context).m30036e() && !this.f22130d.m25551m()) {
                if (!C5365z6.m26098j0(context)) {
                    C5289q2 c5289q12 = this.f22132f;
                    m25394u(c5289q12);
                    c5289q12.m25587o().m25570a("AppMeasurementReceiver not registered/enabled");
                }
                if (!C5365z6.m26092E(context, false)) {
                    C5289q2 c5289q13 = this.f22132f;
                    m25394u(c5289q13);
                    c5289q13.m25587o().m25570a("AppMeasurementService not registered/enabled");
                }
            }
            C5289q2 c5289q14 = this.f22132f;
            m25394u(c5289q14);
            c5289q14.m25587o().m25570a("Uploading is not possible. App measurement disabled");
        }
        C4792g7.m24609a();
        if (this.f22130d.m25536H(null, AbstractC5185d2.f22284R0)) {
            C5365z6 c5365z13 = this.f22135i;
            m25392s(c5365z13);
            if (c5365z13.m26110G()) {
                long jMax = Math.max(500L, ((((long) ((Integer) AbstractC5185d2.f22362y0.m25442b(null)).intValue()) * 1000) + ((long) new Random().nextInt(5000))) - this.f22137k.mo23444c());
                if (jMax > 500) {
                    C5289q2 c5289q15 = this.f22132f;
                    m25394u(c5289q15);
                    c5289q15.m25595w().m25571b("Waiting to fetch trigger URIs until some time after boot. Delay in millis", Long.valueOf(jMax));
                }
                C5347x4 c5347x9 = this.f22139m;
                m25393t(c5347x9);
                c5347x9.m26039s0(jMax);
            }
        }
        C5002E2 c5002e5 = this.f22131e;
        m25392s(c5002e5);
        c5002e5.f21835p.m26071b(true);
    }

    /* JADX INFO: renamed from: w */
    public final C5254m m25422w() {
        return this.f22130d;
    }

    /* JADX INFO: renamed from: x */
    public final C5002E2 m25423x() {
        C5002E2 c5002e2 = this.f22131e;
        m25392s(c5002e2);
        return c5002e2;
    }

    /* JADX INFO: renamed from: y */
    public final C5289q2 m25424y() {
        C5289q2 c5289q2 = this.f22132f;
        if (c5289q2 == null || !c5289q2.m25170k()) {
            return null;
        }
        return c5289q2;
    }

    /* JADX INFO: renamed from: z */
    public final C5074N5 m25425z() {
        C5074N5 c5074n5 = this.f22134h;
        m25393t(c5074n5);
        return c5074n5;
    }
}
