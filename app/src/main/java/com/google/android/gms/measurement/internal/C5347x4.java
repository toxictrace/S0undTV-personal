package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.common.util.AbstractC4471f;
import com.google.android.gms.common.util.AbstractC4481p;
import com.google.android.gms.internal.measurement.C4792g7;
import com.google.android.gms.internal.measurement.EnumC4870p4;
import com.google.android.gms.internal.measurement.EnumC4879q4;
import com.google.common.util.concurrent.AbstractC5568e;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p095K4.AbstractC1397C;
import p095K4.AbstractC1435h0;
import p095K4.AbstractC1451w;
import p095K4.AbstractC1453y;
import p128O1.AbstractC1776a;
import p239a4.AbstractC3261n;
import p358m4.AbstractC6631E;
import p358m4.AbstractC6632F;
import p358m4.AbstractC6633G;
import p358m4.AbstractC6638L;
import p358m4.AbstractC6662t;
import p358m4.AbstractC6665w;
import p358m4.AbstractC6667y;
import p358m4.C6640N;
import p358m4.EnumC6636J;
import p358m4.EnumC6637K;
import p358m4.EnumC6664v;
import p358m4.InterfaceC6627A;
import p358m4.InterfaceC6668z;
import p408s.C7161a;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.x4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5347x4 extends AbstractC5201f2 {

    /* JADX INFO: renamed from: c */
    protected C5251l4 f22857c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6668z f22858d;

    /* JADX INFO: renamed from: e */
    private final Set f22859e;

    /* JADX INFO: renamed from: f */
    private boolean f22860f;

    /* JADX INFO: renamed from: g */
    private final AtomicReference f22861g;

    /* JADX INFO: renamed from: h */
    private final Object f22862h;

    /* JADX INFO: renamed from: i */
    private boolean f22863i;

    /* JADX INFO: renamed from: j */
    private int f22864j;

    /* JADX INFO: renamed from: k */
    private AbstractC5342x f22865k;

    /* JADX INFO: renamed from: l */
    private AbstractC5342x f22866l;

    /* JADX INFO: renamed from: m */
    private PriorityQueue f22867m;

    /* JADX INFO: renamed from: n */
    private boolean f22868n;

    /* JADX INFO: renamed from: o */
    private C5003E3 f22869o;

    /* JADX INFO: renamed from: p */
    private final AtomicLong f22870p;

    /* JADX INFO: renamed from: q */
    private long f22871q;

    /* JADX INFO: renamed from: r */
    final C5030H6 f22872r;

    /* JADX INFO: renamed from: s */
    protected boolean f22873s;

    /* JADX INFO: renamed from: t */
    private AbstractC5342x f22874t;

    /* JADX INFO: renamed from: u */
    private SharedPreferences.OnSharedPreferenceChangeListener f22875u;

    /* JADX INFO: renamed from: v */
    private AbstractC5342x f22876v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC5357y6 f22877w;

    protected C5347x4(C5140X2 c5140x2) {
        super(c5140x2);
        this.f22859e = new CopyOnWriteArraySet();
        this.f22862h = new Object();
        this.f22863i = false;
        this.f22864j = 1;
        this.f22873s = true;
        this.f22877w = new C5171b4(this);
        this.f22861g = new AtomicReference();
        this.f22869o = C5003E3.f21846c;
        this.f22871q = -1L;
        this.f22870p = new AtomicLong(0L);
        this.f22872r = new C5030H6(c5140x2);
    }

    /* JADX INFO: renamed from: e0 */
    private final EnumC6636J m25990e0(final C5143X5 c5143x5) {
        try {
            URL url = new URI(c5143x5.f22159p).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String strM25492s = this.f21719a.m25406L().m25492s();
            C5140X2 c5140x2 = this.f21719a;
            C5273o2 c5273o2M25595w = c5140x2.mo25154a().m25595w();
            Long lValueOf = Long.valueOf(c5143x5.f22157n);
            c5273o2M25595w.m25573d("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, c5143x5.f22159p, Integer.valueOf(c5143x5.f22158o.length));
            if (!TextUtils.isEmpty(c5143x5.f22163t)) {
                c5140x2.mo25154a().m25595w().m25572c("[sgtm] Uploading data from app. row_id", lValueOf, c5143x5.f22163t);
            }
            HashMap map = new HashMap();
            Bundle bundle = c5143x5.f22160q;
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    map.put(str, string);
                }
            }
            C4980B4 c4980b4M25400F = c5140x2.m25400F();
            byte[] bArr = c5143x5.f22158o;
            InterfaceC5355y4 interfaceC5355y4 = new InterfaceC5355y4() { // from class: com.google.android.gms.measurement.internal.m4
                /* JADX WARN: Code duplicated, block: B:10:0x0016  */
                /* JADX WARN: Code duplicated, block: B:11:0x002e A[PHI: r8
                  0x002e: PHI (r8v7 int) = (r8v1 int), (r8v0 int) binds: [B:9:0x0014, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:13:0x0064  */
                /* JADX WARN: Code duplicated, block: B:14:0x0067  */
                @Override // com.google.android.gms.measurement.internal.InterfaceC5355y4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo25388a(String str2, int i8, Throwable th, byte[] bArr2, Map map2) {
                    EnumC6636J enumC6636J;
                    C5347x4 c5347x4 = this.f22540a;
                    c5347x4.mo25160h();
                    C5143X5 c5143x6 = c5143x5;
                    if (i8 == 200 || i8 == 204) {
                        if (th == null) {
                            c5347x4.f21719a.mo25154a().m25595w().m25571b("[sgtm] Upload succeeded for row_id", Long.valueOf(c5143x6.f22157n));
                            enumC6636J = EnumC6636J.SUCCESS;
                        } else {
                            c5347x4.f21719a.mo25154a().m25590r().m25573d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(c5143x6.f22157n), Integer.valueOf(i8), th);
                            if (Arrays.asList(((String) AbstractC5185d2.f22353u.m25442b(null)).split(",")).contains(String.valueOf(i8))) {
                                enumC6636J = EnumC6636J.BACKOFF;
                            } else {
                                enumC6636J = EnumC6636J.FAILURE;
                            }
                        }
                    } else if (i8 == 304) {
                        i8 = 304;
                        if (th == null) {
                            c5347x4.f21719a.mo25154a().m25595w().m25571b("[sgtm] Upload succeeded for row_id", Long.valueOf(c5143x6.f22157n));
                            enumC6636J = EnumC6636J.SUCCESS;
                        } else {
                            c5347x4.f21719a.mo25154a().m25590r().m25573d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(c5143x6.f22157n), Integer.valueOf(i8), th);
                            if (Arrays.asList(((String) AbstractC5185d2.f22353u.m25442b(null)).split(",")).contains(String.valueOf(i8))) {
                                enumC6636J = EnumC6636J.BACKOFF;
                            } else {
                                enumC6636J = EnumC6636J.FAILURE;
                            }
                        }
                    } else {
                        c5347x4.f21719a.mo25154a().m25590r().m25573d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(c5143x6.f22157n), Integer.valueOf(i8), th);
                        if (Arrays.asList(((String) AbstractC5185d2.f22353u.m25442b(null)).split(",")).contains(String.valueOf(i8))) {
                            enumC6636J = EnumC6636J.BACKOFF;
                        } else {
                            enumC6636J = EnumC6636J.FAILURE;
                        }
                    }
                    AtomicReference atomicReference2 = atomicReference;
                    C5340w5 c5340w5M25404J = c5347x4.f21719a.m25404J();
                    long j8 = c5143x6.f22157n;
                    c5340w5M25404J.m25970k0(new C5206g(j8, enumC6636J.m32158a(), c5143x6.f22162s));
                    c5347x4.f21719a.mo25154a().m25595w().m25572c("[sgtm] Updated status for row_id", Long.valueOf(j8), enumC6636J);
                    synchronized (atomicReference2) {
                        atomicReference2.set(enumC6636J);
                        atomicReference2.notifyAll();
                    }
                }
            };
            c4980b4M25400F.m25171l();
            AbstractC3261n.m14643j(url);
            AbstractC3261n.m14643j(bArr);
            AbstractC3261n.m14643j(interfaceC5355y4);
            c4980b4M25400F.f21719a.mo25155b().m25378w(new RunnableC4972A4(c4980b4M25400F, strM25492s, url, bArr, map, interfaceC5355y4));
            try {
                C5140X2 c5140x3 = c5140x2.m25397C().f21719a;
                long jMo23442a = c5140x3.mo25158f().mo23442a() + 60000;
                synchronized (atomicReference) {
                    for (long jMo23442a2 = 60000; atomicReference.get() == null && jMo23442a2 > 0; jMo23442a2 = jMo23442a - c5140x3.mo25158f().mo23442a()) {
                        try {
                            atomicReference.wait(jMo23442a2);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.f21719a.mo25154a().m25590r().m25570a("[sgtm] Interrupted waiting for uploading batch");
            }
            return atomicReference.get() == null ? EnumC6636J.UNKNOWN : (EnumC6636J) atomicReference.get();
        } catch (MalformedURLException | URISyntaxException e9) {
            this.f21719a.mo25154a().m25587o().m25573d("[sgtm] Bad upload url for row_id", c5143x5.f22159p, Long.valueOf(c5143x5.f22157n), e9);
            return EnumC6636J.FAILURE;
        }
    }

    /* JADX INFO: renamed from: f0 */
    private final void m25991f0(Boolean bool, boolean z8) {
        mo25160h();
        m25484j();
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.mo25154a().m25594v().m25571b("Setting app measurement enabled (FE)", bool);
        c5140x2.m25423x().m25225s(bool);
        if (z8) {
            C5002E2 c5002e2M25423x = c5140x2.m25423x();
            C5140X2 c5140x3 = c5002e2M25423x.f21719a;
            c5002e2M25423x.mo25160h();
            SharedPreferences.Editor editorEdit = c5002e2M25423x.m25222p().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.f21719a.m25414j() || !(bool == null || bool.booleanValue())) {
            m26017Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final void m26017Y() {
        C5347x4 c5347x4;
        mo25160h();
        C5140X2 c5140x2 = this.f21719a;
        String strM25193a = c5140x2.m25423x().f21833n.m25193a();
        if (strM25193a == null) {
            c5347x4 = this;
        } else if ("unset".equals(strM25193a)) {
            c5347x4 = this;
            c5347x4.m25994B("app", "_npa", null, c5140x2.mo25158f().mo23442a());
        } else {
            m25994B("app", "_npa", Long.valueOf(true != "true".equals(strM25193a) ? 0L : 1L), c5140x2.mo25158f().mo23442a());
            c5347x4 = this;
        }
        if (!c5347x4.f21719a.m25411g() || !c5347x4.f22873s) {
            c5140x2.mo25154a().m25594v().m25570a("Updating Scion state (FE)");
            c5347x4.f21719a.m25404J().m25957X();
        } else {
            c5140x2.mo25154a().m25594v().m25570a("Recording app launch after enabling measurement for the first time (FE)");
            m26000H();
            c5347x4.f21719a.m25425z().f21987e.m25295a();
            c5140x2.mo25155b().m25375t(new RunnableC5072N3(this));
        }
    }

    /* JADX INFO: renamed from: A */
    final void m25993A(String str, String str2, long j8, Object obj) {
        this.f21719a.mo25155b().m25375t(new RunnableC5106S3(this, str, str2, obj, j8));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX INFO: renamed from: B */
    final void m25994B(String str, String str2, Object obj, long j8) {
        AbstractC3261n.m14637d(str);
        AbstractC3261n.m14637d(str2);
        mo25160h();
        m25484j();
        Object obj2 = obj;
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    long j9 = true != "false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    C5140X2 c5140x2 = this.f21719a;
                    Long lValueOf = Long.valueOf(j9);
                    c5140x2.m25423x().f21833n.m25194b(lValueOf.longValue() == 1 ? "true" : "false");
                    obj = lValueOf;
                } else if (obj == null) {
                    this.f21719a.m25423x().f21833n.m25194b("unset");
                    obj = obj;
                }
                str2 = "_npa";
            } else if (obj == null) {
                this.f21719a.m25423x().f21833n.m25194b("unset");
                obj = obj;
                str2 = "_npa";
            }
            this.f21719a.mo25154a().m25595w().m25572c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
            obj2 = obj;
        }
        String str4 = str2;
        Object obj3 = obj2;
        C5140X2 c5140x3 = this.f21719a;
        if (!c5140x3.m25411g()) {
            this.f21719a.mo25154a().m25595w().m25570a("User property not set since app measurement is disabled");
        } else if (c5140x3.m25417m()) {
            this.f21719a.m25404J().m25972o(new C5333v6(str4, j8, obj3, str));
        }
    }

    /* JADX INFO: renamed from: C */
    public final Map m25995C(String str, String str2, boolean z8) {
        C5140X2 c5140x2 = this.f21719a;
        if (c5140x2.mo25155b().m25371p()) {
            c5140x2.mo25154a().m25587o().m25570a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        c5140x2.mo25156c();
        if (C5198f.m25482a()) {
            c5140x2.mo25154a().m25587o().m25570a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f21719a.mo25155b().m25376u(atomicReference, 5000L, "get user properties", new RunnableC5155Z3(this, atomicReference, null, str, str2, z8));
        List<C5333v6> list = (List) atomicReference.get();
        if (list == null) {
            c5140x2.mo25154a().m25587o().m25571b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z8));
            return Collections.EMPTY_MAP;
        }
        C7161a c7161a = new C7161a(list.size());
        for (C5333v6 c5333v6 : list) {
            Object objM25843d = c5333v6.m25843d();
            if (objM25843d != null) {
                c7161a.put(c5333v6.f22777o, objM25843d);
            }
        }
        return c7161a;
    }

    /* JADX INFO: renamed from: D */
    public final String m25996D() {
        return (String) this.f22861g.get();
    }

    /* JADX INFO: renamed from: E */
    final void m25997E(String str) {
        this.f22861g.set(str);
    }

    /* JADX INFO: renamed from: F */
    public final void m25998F() {
        mo25160h();
        C5140X2 c5140x2 = this.f21719a;
        if (c5140x2.m25423x().f21840u.m26070a()) {
            c5140x2.mo25154a().m25594v().m25570a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jM25167a = c5140x2.m25423x().f21841v.m25167a();
        c5140x2.m25423x().f21841v.m25168b(1 + jM25167a);
        c5140x2.m25422w();
        if (jM25167a >= 5) {
            c5140x2.mo25154a().m25590r().m25570a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            c5140x2.m25423x().f21840u.m26071b(true);
        } else {
            if (this.f22874t == null) {
                this.f22874t = new C5120U3(this, this.f21719a);
            }
            this.f22874t.m25986b(0L);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m25999G(long j8) {
        this.f22861g.set(null);
        this.f21719a.mo25155b().m25375t(new RunnableC5127V3(this, j8));
    }

    /* JADX INFO: renamed from: H */
    public final void m26000H() {
        mo25160h();
        m25484j();
        if (this.f21719a.m25417m()) {
            C5140X2 c5140x2 = this.f21719a;
            C5254m c5254mM25422w = c5140x2.m25422w();
            c5254mM25422w.f21719a.mo25156c();
            Boolean boolM25538J = c5254mM25422w.m25538J("google_analytics_deferred_deep_link_enabled");
            if (boolM25538J != null && boolM25538J.booleanValue()) {
                c5140x2.mo25154a().m25594v().m25570a("Deferred Deep Link feature enabled.");
                c5140x2.mo25155b().m25375t(new Runnable() { // from class: com.google.android.gms.measurement.internal.v4
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f22774n.m25998F();
                    }
                });
            }
            this.f21719a.m25404J().m25976s();
            this.f22873s = false;
            C5002E2 c5002e2M25423x = c5140x2.m25423x();
            c5002e2M25423x.mo25160h();
            String string = c5002e2M25423x.m25222p().getString("previous_os_version", null);
            c5002e2M25423x.f21719a.m25405K().m25171l();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = c5002e2M25423x.m25222p().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            c5140x2.m25405K().m25171l();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            m26040t("auto", "_ou", bundle);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m26001I(InterfaceC6668z interfaceC6668z) {
        InterfaceC6668z interfaceC6668z2;
        mo25160h();
        m25484j();
        if (interfaceC6668z != null && interfaceC6668z != (interfaceC6668z2 = this.f22858d)) {
            AbstractC3261n.m14647n(interfaceC6668z2 == null, "EventInterceptor already set.");
        }
        this.f22858d = interfaceC6668z;
    }

    /* JADX INFO: renamed from: J */
    public final void m26002J(InterfaceC6627A interfaceC6627A) {
        m25484j();
        AbstractC3261n.m14643j(interfaceC6627A);
        if (this.f22859e.add(interfaceC6627A)) {
            return;
        }
        this.f21719a.mo25154a().m25590r().m25570a("OnEventListener already registered");
    }

    /* JADX INFO: renamed from: K */
    public final void m26003K(InterfaceC6627A interfaceC6627A) {
        m25484j();
        AbstractC3261n.m14643j(interfaceC6627A);
        if (this.f22859e.remove(interfaceC6627A)) {
            return;
        }
        this.f21719a.mo25154a().m25590r().m25570a("OnEventListener had not been registered");
    }

    /* JADX INFO: renamed from: L */
    public final int m26004L(String str) {
        AbstractC3261n.m14637d(str);
        this.f21719a.m25422w();
        return 25;
    }

    /* JADX INFO: renamed from: M */
    public final void m26005M(Bundle bundle) {
        m26006N(bundle, this.f21719a.mo25158f().mo23442a());
    }

    /* JADX INFO: renamed from: N */
    public final void m26006N(Bundle bundle, long j8) {
        AbstractC3261n.m14643j(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f21719a.mo25154a().m25590r().m25570a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        AbstractC3261n.m14643j(bundle2);
        AbstractC6662t.m32175b(bundle2, "app_id", String.class, null);
        AbstractC6662t.m32175b(bundle2, "origin", String.class, null);
        AbstractC6662t.m32175b(bundle2, "name", String.class, null);
        AbstractC6662t.m32175b(bundle2, "value", Object.class, null);
        AbstractC6662t.m32175b(bundle2, "trigger_event_name", String.class, null);
        AbstractC6662t.m32175b(bundle2, "trigger_timeout", Long.class, 0L);
        AbstractC6662t.m32175b(bundle2, "timed_out_event_name", String.class, null);
        AbstractC6662t.m32175b(bundle2, "timed_out_event_params", Bundle.class, null);
        AbstractC6662t.m32175b(bundle2, "triggered_event_name", String.class, null);
        AbstractC6662t.m32175b(bundle2, "triggered_event_params", Bundle.class, null);
        AbstractC6662t.m32175b(bundle2, "time_to_live", Long.class, 0L);
        AbstractC6662t.m32175b(bundle2, "expired_event_name", String.class, null);
        AbstractC6662t.m32175b(bundle2, "expired_event_params", Bundle.class, null);
        AbstractC3261n.m14637d(bundle2.getString("name"));
        AbstractC3261n.m14637d(bundle2.getString("origin"));
        AbstractC3261n.m14643j(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j8);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        C5140X2 c5140x2 = this.f21719a;
        if (c5140x2.m25397C().m26155y0(string) != 0) {
            c5140x2.mo25154a().m25587o().m25571b("Invalid conditional user property name", c5140x2.m25398D().m25513c(string));
            return;
        }
        if (c5140x2.m25397C().m26154y(string, obj) != 0) {
            c5140x2.mo25154a().m25587o().m25572c("Invalid conditional user property value", c5140x2.m25398D().m25513c(string), obj);
            return;
        }
        Object objM26156z = c5140x2.m25397C().m26156z(string, obj);
        if (objM26156z == null) {
            c5140x2.mo25154a().m25587o().m25572c("Unable to normalize conditional user property value", c5140x2.m25398D().m25513c(string), obj);
            return;
        }
        AbstractC6662t.m32174a(bundle2, objM26156z);
        long j9 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            c5140x2.m25422w();
            if (j9 > 15552000000L || j9 < 1) {
                c5140x2.mo25154a().m25587o().m25572c("Invalid conditional user property timeout", c5140x2.m25398D().m25513c(string), Long.valueOf(j9));
                return;
            }
        }
        long j10 = bundle2.getLong("time_to_live");
        c5140x2.m25422w();
        if (j10 > 15552000000L || j10 < 1) {
            c5140x2.mo25154a().m25587o().m25572c("Invalid conditional user property time to live", c5140x2.m25398D().m25513c(string), Long.valueOf(j10));
        } else {
            c5140x2.mo25155b().m25375t(new RunnableC5134W3(this, bundle2));
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m26007O(String str, String str2, Bundle bundle) {
        C5140X2 c5140x2 = this.f21719a;
        long jMo23442a = c5140x2.mo25158f().mo23442a();
        AbstractC3261n.m14637d(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jMo23442a);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        c5140x2.mo25155b().m25375t(new RunnableC5141X3(this, bundle2));
    }

    /* JADX INFO: renamed from: P */
    public final ArrayList m26008P(String str, String str2) {
        C5140X2 c5140x2 = this.f21719a;
        if (c5140x2.mo25155b().m25371p()) {
            c5140x2.mo25154a().m25587o().m25570a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        c5140x2.mo25156c();
        if (C5198f.m25482a()) {
            c5140x2.mo25154a().m25587o().m25570a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f21719a.mo25155b().m25376u(atomicReference, 5000L, "get conditional user properties", new RunnableC5148Y3(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return C5365z6.m26097h0(list);
        }
        c5140x2.mo25154a().m25587o().m25571b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    /* JADX INFO: renamed from: Q */
    public final String m26009Q() {
        C5004E4 c5004e4M25289u = this.f21719a.m25403I().m25289u();
        if (c5004e4M25289u != null) {
            return c5004e4M25289u.f21849a;
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public final String m26010R() {
        C5004E4 c5004e4M25289u = this.f21719a.m25403I().m25289u();
        if (c5004e4M25289u != null) {
            return c5004e4M25289u.f21850b;
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public final String m26011S() {
        try {
            return AbstractC6638L.m32161a(this.f21719a.mo25157e(), "google_app_id", this.f21719a.m25402H());
        } catch (IllegalStateException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("getGoogleAppId failed with exception", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: T */
    final /* synthetic */ void m26012T(SharedPreferences sharedPreferences, String str) {
        C5140X2 c5140x2 = this.f21719a;
        if (!c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22303a1)) {
            if (Objects.equals(str, "IABTCF_TCString")) {
                c5140x2.mo25154a().m25595w().m25570a("IABTCF_TCString change picked up in listener.");
                ((AbstractC5342x) AbstractC3261n.m14643j(this.f22876v)).m25986b(500L);
                return;
            }
            return;
        }
        if (Objects.equals(str, "IABTCF_TCString") || Objects.equals(str, "IABTCF_gdprApplies") || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            c5140x2.mo25154a().m25595w().m25570a("IABTCF_TCString change picked up in listener.");
            ((AbstractC5342x) AbstractC3261n.m14643j(this.f22876v)).m25986b(500L);
        }
    }

    /* JADX INFO: renamed from: U */
    final /* synthetic */ void m26013U(Bundle bundle) {
        Bundle bundle2;
        int i8;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            C5140X2 c5140x2 = this.f21719a;
            bundle2 = new Bundle(c5140x2.m25423x().f21845z.m25152a());
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                i8 = 0;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Object obj = bundle.get(next);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    if (c5140x2.m25397C().m26107B0(obj)) {
                        c5140x2.m25397C().m26106B(this.f22877w, null, 27, null, null, 0);
                    }
                    c5140x2.mo25154a().m25592t().m25572c("Invalid default event parameter type. Name, value", next, obj);
                } else if (C5365z6.m26094N(next)) {
                    c5140x2.mo25154a().m25592t().m25571b("Invalid default event parameter name. Name", next);
                } else if (obj == null) {
                    bundle2.remove(next);
                } else if (c5140x2.m25397C().m26108C0("param", next, c5140x2.m25422w().m25556x(null, false), obj)) {
                    c5140x2.m25397C().m26104A(bundle2, next, obj);
                }
            }
            c5140x2.m25397C();
            int iM25554v = c5140x2.m25422w().m25554v();
            if (bundle2.size() > iM25554v) {
                for (String str : new TreeSet(bundle2.keySet())) {
                    i8++;
                    if (i8 > iM25554v) {
                        bundle2.remove(str);
                    }
                }
                c5140x2.m25397C().m26106B(this.f22877w, null, 26, null, null, 0);
                c5140x2.mo25154a().m25592t().m25570a("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        C5140X2 c5140x3 = this.f21719a;
        c5140x3.m25423x().f21845z.m25153b(bundle2);
        if (!bundle.isEmpty() || c5140x3.m25422w().m25536H(null, AbstractC5185d2.f22296X0)) {
            this.f21719a.m25404J().m25979v(bundle2);
        }
    }

    /* JADX INFO: renamed from: V */
    final /* synthetic */ void m26014V(int i8) {
        if (this.f22865k == null) {
            this.f22865k = new C5058L3(this, this.f21719a);
        }
        this.f22865k.m25986b(((long) i8) * 1000);
    }

    /* JADX INFO: renamed from: W */
    final /* synthetic */ void m26015W(Boolean bool, boolean z8) {
        m25991f0(bool, true);
    }

    /* JADX INFO: renamed from: X */
    final /* synthetic */ void m26016X(C5003E3 c5003e3, long j8, boolean z8, boolean z9) {
        mo25160h();
        m25484j();
        C5140X2 c5140x2 = this.f21719a;
        C5003E3 c5003e3M25229w = c5140x2.m25423x().m25229w();
        if (j8 <= this.f22871q && C5003E3.m25242u(c5003e3M25229w.m25243b(), c5003e3.m25243b())) {
            c5140x2.mo25154a().m25593u().m25571b("Dropped out-of-date consent setting, proposed settings", c5003e3);
            return;
        }
        C5002E2 c5002e2M25423x = c5140x2.m25423x();
        C5140X2 c5140x3 = c5002e2M25423x.f21719a;
        c5002e2M25423x.mo25160h();
        int iM25243b = c5003e3.m25243b();
        if (!c5002e2M25423x.m25228v(iM25243b)) {
            c5140x2.mo25154a().m25593u().m25571b("Lower precedence consent source ignored, proposed source", Integer.valueOf(c5003e3.m25243b()));
            return;
        }
        C5140X2 c5140x4 = this.f21719a;
        SharedPreferences.Editor editorEdit = c5002e2M25423x.m25222p().edit();
        editorEdit.putString("consent_settings", c5003e3.m25246l());
        editorEdit.putInt("consent_source", iM25243b);
        editorEdit.apply();
        c5140x2.mo25154a().m25595w().m25571b("Setting storage consent(FE)", c5003e3);
        this.f22871q = j8;
        if (c5140x4.m25404J().m25942D()) {
            c5140x4.m25404J().m25959Z(z8);
        } else {
            c5140x4.m25404J().m25958Y(z8);
        }
        if (z9) {
            c5140x4.m25404J().m25974q(new AtomicReference());
        }
    }

    /* JADX INFO: renamed from: Z */
    final /* synthetic */ void m26018Z(boolean z8) {
        this.f22863i = false;
    }

    /* JADX INFO: renamed from: a0 */
    final /* synthetic */ int m26019a0() {
        return this.f22864j;
    }

    /* JADX INFO: renamed from: b0 */
    final /* synthetic */ void m26020b0(int i8) {
        this.f22864j = i8;
    }

    /* JADX INFO: renamed from: c0 */
    final /* synthetic */ AbstractC5342x m26021c0() {
        return this.f22874t;
    }

    /* JADX INFO: renamed from: d0 */
    final /* synthetic */ int m26022d0(Throwable th) {
        String message = th.getMessage();
        this.f22868n = false;
        if (message == null) {
            return 2;
        }
        if (!(th instanceof IllegalStateException) && !message.contains("garbage collected") && !th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (!message.contains("Background")) {
            return 1;
        }
        this.f22868n = true;
        return 1;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m26023h0() {
        C5140X2 c5140x2 = this.f21719a;
        if (!(c5140x2.mo25157e().getApplicationContext() instanceof Application) || this.f22857c == null) {
            return;
        }
        ((Application) c5140x2.mo25157e().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f22857c);
    }

    /* JADX INFO: renamed from: i0 */
    public final Boolean m26024i0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f21719a.mo25155b().m25376u(atomicReference, 15000L, "boolean test flag value", new RunnableC5113T3(this, atomicReference));
    }

    /* JADX INFO: renamed from: j0 */
    public final String m26025j0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f21719a.mo25155b().m25376u(atomicReference, 15000L, "String test flag value", new RunnableC5179c4(this, atomicReference));
    }

    /* JADX INFO: renamed from: k0 */
    public final Long m26026k0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f21719a.mo25155b().m25376u(atomicReference, 15000L, "long test flag value", new RunnableC5187d4(this, atomicReference));
    }

    /* JADX INFO: renamed from: l0 */
    public final Integer m26027l0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f21719a.mo25155b().m25376u(atomicReference, 15000L, "int test flag value", new RunnableC5195e4(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC5201f2
    /* JADX INFO: renamed from: m */
    protected final boolean mo25197m() {
        return false;
    }

    /* JADX INFO: renamed from: m0 */
    public final Double m26028m0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f21719a.mo25155b().m25376u(atomicReference, 15000L, "double test flag value", new RunnableC5203f4(this, atomicReference));
    }

    /* JADX INFO: renamed from: n0 */
    public final void m26029n0(Boolean bool) {
        m25484j();
        this.f21719a.mo25155b().m25375t(new RunnableC5211g4(this, bool));
    }

    /* JADX INFO: renamed from: o */
    final void m26030o(C5003E3 c5003e3) {
        mo25160h();
        boolean z8 = (c5003e3.m25248o(EnumC6664v.ANALYTICS_STORAGE) && c5003e3.m25248o(EnumC6664v.AD_STORAGE)) || this.f21719a.m25404J().m25941C();
        C5140X2 c5140x2 = this.f21719a;
        if (z8 != c5140x2.m25414j()) {
            c5140x2.m25413i(z8);
            C5002E2 c5002e2M25423x = this.f21719a.m25423x();
            C5140X2 c5140x3 = c5002e2M25423x.f21719a;
            c5002e2M25423x.mo25160h();
            Boolean boolValueOf = c5002e2M25423x.m25222p().contains("measurement_enabled_from_api") ? Boolean.valueOf(c5002e2M25423x.m25222p().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z8 || boolValueOf == null || boolValueOf.booleanValue()) {
                m25991f0(Boolean.valueOf(z8), false);
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    final void m26031o0(Bundle bundle, int i8, long j8) {
        Object obj;
        String string;
        m25484j();
        C5003E3 c5003e3 = C5003E3.f21846c;
        EnumC6664v[] enumC6664vArrM25196f = EnumC4995D3.STORAGE.m25196f();
        int length = enumC6664vArrM25196f.length;
        int i9 = 0;
        while (true) {
            obj = null;
            if (i9 >= length) {
                break;
            }
            String str = enumC6664vArrM25196f[i9].f29340n;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i9++;
        }
        if (obj != null) {
            C5140X2 c5140x2 = this.f21719a;
            c5140x2.mo25154a().m25592t().m25571b("Ignoring invalid consent setting", obj);
            c5140x2.mo25154a().m25592t().m25570a("Valid consent values are 'granted', 'denied'");
        }
        boolean zM25371p = this.f21719a.mo25155b().m25371p();
        C5003E3 c5003e3M25235e = C5003E3.m25235e(bundle, i8);
        if (c5003e3M25235e.m25244c()) {
            m26035q0(c5003e3M25235e, zM25371p);
        }
        C5350y c5350yM26054h = C5350y.m26054h(bundle, i8);
        if (c5350yM26054h.m26059d()) {
            m26033p0(c5350yM26054h, zM25371p);
        }
        Boolean boolM26055i = C5350y.m26055i(bundle);
        if (boolM26055i != null) {
            String str2 = i8 == -30 ? "tcf" : "app";
            if (zM25371p) {
                m25994B(str2, "allow_personalized_ads", boolM26055i.toString(), j8);
            } else {
                m26051z(str2, "allow_personalized_ads", boolM26055i.toString(), false, j8);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m26032p(String str, String str2, Bundle bundle) {
        m26034q(str, str2, bundle, true, true, this.f21719a.mo25158f().mo23442a());
    }

    /* JADX INFO: renamed from: p0 */
    final void m26033p0(C5350y c5350y, boolean z8) {
        RunnableC5219h4 runnableC5219h4 = new RunnableC5219h4(this, c5350y);
        if (!z8) {
            this.f21719a.mo25155b().m25375t(runnableC5219h4);
        } else {
            mo25160h();
            runnableC5219h4.run();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m26034q(String str, String str2, Bundle bundle, boolean z8, boolean z9, long j8) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            this.f21719a.m25403I().m25287s(bundle2, j8);
            return;
        }
        boolean z10 = true;
        if (z9 && this.f22858d != null && !C5365z6.m26094N(str2)) {
            z10 = false;
        }
        boolean z11 = z10;
        if (str == null) {
            str = "app";
        }
        m26048x(str, str2, j8, bundle2, z9, z11, z8, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:56:0x00d0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: q0 */
    public final void m26035q0(com.google.android.gms.measurement.internal.C5003E3 r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C5347x4.m26035q0(com.google.android.gms.measurement.internal.E3, boolean):void");
    }

    /* JADX INFO: renamed from: r */
    public final void m26036r() {
        C5081O5 c5081o5;
        C5081O5 c5081o6;
        EnumC4879q4 enumC4879q4;
        mo25160h();
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.mo25154a().m25594v().m25570a("Handle tcf update.");
        SharedPreferences sharedPreferencesM25223q = c5140x2.m25423x().m25223q();
        HashMap map = new HashMap();
        C5177c2 c5177c2 = AbstractC5185d2.f22303a1;
        if (((Boolean) c5177c2.m25442b(null)).booleanValue()) {
            AbstractC1451w abstractC1451w = AbstractC5095Q5.f22035a;
            EnumC4870p4 enumC4870p4 = EnumC4870p4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            EnumC5088P5 enumC5088P5 = EnumC5088P5.CONSENT;
            Map.Entry entryM32156a = AbstractC6633G.m32156a(enumC4870p4, enumC5088P5);
            int i8 = 2;
            EnumC4870p4 enumC4870p5 = EnumC4870p4.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            int i9 = 1;
            EnumC5088P5 enumC5088P6 = EnumC5088P5.FLEXIBLE_LEGITIMATE_INTEREST;
            AbstractC1453y abstractC1453yM6754n = AbstractC1453y.m6754n(entryM32156a, AbstractC6633G.m32156a(enumC4870p5, enumC5088P6), AbstractC6633G.m32156a(EnumC4870p4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, enumC5088P5), AbstractC6633G.m32156a(EnumC4870p4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, enumC5088P5), AbstractC6633G.m32156a(EnumC4870p4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, enumC5088P6), AbstractC6633G.m32156a(EnumC4870p4.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, enumC5088P6), AbstractC6633G.m32156a(EnumC4870p4.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, enumC5088P6));
            AbstractC1397C abstractC1397CM6362C = AbstractC1397C.m6362C("CH");
            char[] cArr = new char[5];
            boolean zContains = sharedPreferencesM25223q.contains("IABTCF_TCString");
            int iM25350b = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_CmpSdkID");
            int iM25350b2 = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_PolicyVersion");
            int iM25350b3 = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_gdprApplies");
            int iM25350b4 = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_PurposeOneTreatment");
            int iM25350b5 = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_EnableAdvertiserConsentMode");
            String strM25349a = AbstractC5095Q5.m25349a(sharedPreferencesM25223q, "IABTCF_PublisherCC");
            AbstractC1453y.a aVarM6747a = AbstractC1453y.m6747a();
            AbstractC1435h0 it = abstractC1453yM6754n.keySet().iterator();
            while (it.hasNext()) {
                EnumC4870p4 enumC4870p6 = (EnumC4870p4) it.next();
                int iMo24464a = enumC4870p6.mo24464a();
                StringBuilder sb = new StringBuilder(String.valueOf(iMo24464a).length() + 28);
                sb.append("IABTCF_PublisherRestrictions");
                sb.append(iMo24464a);
                String strM25349a2 = AbstractC5095Q5.m25349a(sharedPreferencesM25223q, sb.toString());
                if (TextUtils.isEmpty(strM25349a2) || strM25349a2.length() < 755) {
                    enumC4879q4 = EnumC4879q4.PURPOSE_RESTRICTION_UNDEFINED;
                } else {
                    int iDigit = Character.digit(strM25349a2.charAt(754), 10);
                    if (iDigit < 0 || iDigit > EnumC4879q4.values().length || iDigit == 0) {
                        enumC4879q4 = EnumC4879q4.PURPOSE_RESTRICTION_NOT_ALLOWED;
                    } else if (iDigit != i9) {
                        enumC4879q4 = iDigit != i8 ? EnumC4879q4.PURPOSE_RESTRICTION_UNDEFINED : EnumC4879q4.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                    } else {
                        enumC4879q4 = EnumC4879q4.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    }
                }
                aVarM6747a.m6765g(enumC4870p6, enumC4879q4);
                i8 = 2;
                i9 = 1;
            }
            AbstractC1453y abstractC1453yM6764d = aVarM6747a.m6764d();
            String strM25349a3 = AbstractC5095Q5.m25349a(sharedPreferencesM25223q, "IABTCF_PurposeConsents");
            String strM25349a4 = AbstractC5095Q5.m25349a(sharedPreferencesM25223q, "IABTCF_VendorConsents");
            boolean z8 = !TextUtils.isEmpty(strM25349a4) && strM25349a4.length() >= 755 && strM25349a4.charAt(754) == '1';
            String strM25349a5 = AbstractC5095Q5.m25349a(sharedPreferencesM25223q, "IABTCF_PurposeLegitimateInterests");
            String strM25349a6 = AbstractC5095Q5.m25349a(sharedPreferencesM25223q, "IABTCF_VendorLegitimateInterests");
            boolean z9 = !TextUtils.isEmpty(strM25349a6) && strM25349a6.length() >= 755 && strM25349a6.charAt(754) == '1';
            cArr[0] = '2';
            c5081o5 = new C5081O5(AbstractC5095Q5.m25352d(abstractC1453yM6754n, abstractC1453yM6764d, abstractC1397CM6362C, cArr, iM25350b, iM25350b5, iM25350b3, iM25350b2, iM25350b4, strM25349a, strM25349a3, strM25349a5, z8, z9, zContains));
        } else {
            String strM25349a7 = AbstractC5095Q5.m25349a(sharedPreferencesM25223q, "IABTCF_VendorConsents");
            if (!"".equals(strM25349a7) && strM25349a7.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strM25349a7.charAt(754)));
            }
            int iM25350b6 = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_gdprApplies");
            if (iM25350b6 != -1) {
                map.put("gdprApplies", String.valueOf(iM25350b6));
            }
            int iM25350b7 = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_EnableAdvertiserConsentMode");
            if (iM25350b7 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(iM25350b7));
            }
            int iM25350b8 = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_PolicyVersion");
            if (iM25350b8 != -1) {
                map.put("PolicyVersion", String.valueOf(iM25350b8));
            }
            String strM25349a8 = AbstractC5095Q5.m25349a(sharedPreferencesM25223q, "IABTCF_PurposeConsents");
            if (!"".equals(strM25349a8)) {
                map.put("PurposeConsents", strM25349a8);
            }
            int iM25350b9 = AbstractC5095Q5.m25350b(sharedPreferencesM25223q, "IABTCF_CmpSdkID");
            if (iM25350b9 != -1) {
                map.put("CmpSdkID", String.valueOf(iM25350b9));
            }
            c5081o5 = new C5081O5(map);
        }
        c5140x2.mo25154a().m25595w().m25571b("Tcf preferences read", c5081o5);
        if (!c5140x2.m25422w().m25536H(null, c5177c2)) {
            if (c5140x2.m25423x().m25230x(c5081o5)) {
                Bundle bundleM25309b = c5081o5.m25309b();
                c5140x2.mo25154a().m25595w().m25571b("Consent generated from Tcf", bundleM25309b);
                if (bundleM25309b != Bundle.EMPTY) {
                    m26031o0(bundleM25309b, -30, c5140x2.mo25158f().mo23442a());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", c5081o5.m25312e());
                m26040t("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        C5002E2 c5002e2M25423x = c5140x2.m25423x();
        c5002e2M25423x.mo25160h();
        String string = c5002e2M25423x.m25222p().getString("stored_tcf_param", "");
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            c5081o6 = new C5081O5(map2);
        } else {
            for (String str : string.split(";")) {
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length >= 2 && AbstractC5095Q5.f22035a.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            c5081o6 = new C5081O5(map2);
        }
        if (c5140x2.m25423x().m25230x(c5081o5)) {
            Bundle bundleM25309b2 = c5081o5.m25309b();
            c5140x2.mo25154a().m25595w().m25571b("Consent generated from Tcf", bundleM25309b2);
            if (bundleM25309b2 != Bundle.EMPTY) {
                m26031o0(bundleM25309b2, -30, c5140x2.mo25158f().mo23442a());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfm", c5081o5.m25311d(c5081o6));
            bundle2.putString("_tcfd2", c5081o5.m25310c());
            bundle2.putString("_tcfd", c5081o5.m25312e());
            m26040t("auto", "_tcf", bundle2);
        }
    }

    /* JADX INFO: renamed from: r0 */
    final void m26037r0(Runnable runnable) {
        m25484j();
        C5140X2 c5140x2 = this.f21719a;
        if (c5140x2.mo25155b().m25371p()) {
            c5140x2.mo25154a().m25587o().m25570a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        if (c5140x2.mo25155b().m25372q()) {
            c5140x2.mo25154a().m25587o().m25570a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        c5140x2.mo25156c();
        if (C5198f.m25482a()) {
            c5140x2.mo25154a().m25587o().m25570a("Cannot retrieve and upload batches from main thread");
            return;
        }
        c5140x2.mo25154a().m25595w().m25570a("[sgtm] Started client-side batch upload work.");
        boolean z8 = false;
        int size = 0;
        int i8 = 0;
        while (!z8) {
            c5140x2.mo25154a().m25595w().m25570a("[sgtm] Getting upload batches from service (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            c5140x2.mo25155b().m25376u(atomicReference, 10000L, "[sgtm] Getting upload batches", new Runnable() { // from class: com.google.android.gms.measurement.internal.w4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f22835n.f21719a.m25404J().m25969j0(atomicReference, C6640N.m32164d(EnumC6637K.SGTM_CLIENT));
                }
            });
            C5157Z5 c5157z5 = (C5157Z5) atomicReference.get();
            if (c5157z5 == null) {
                break;
            }
            List list = c5157z5.f22192n;
            if (!list.isEmpty()) {
                c5140x2.mo25154a().m25595w().m25571b("[sgtm] Retrieved upload batches. count", Integer.valueOf(list.size()));
                size += list.size();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z8 = false;
                        break;
                    }
                    EnumC6636J enumC6636JM25990e0 = m25990e0((C5143X5) it.next());
                    if (enumC6636JM25990e0 == EnumC6636J.SUCCESS) {
                        i8++;
                    } else if (enumC6636JM25990e0 == EnumC6636J.BACKOFF) {
                        z8 = true;
                        break;
                    }
                }
            } else {
                break;
            }
        }
        c5140x2.mo25154a().m25595w().m25572c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(size), Integer.valueOf(i8));
        runnable.run();
    }

    /* JADX INFO: renamed from: s */
    public final void m26038s() {
        mo25160h();
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.mo25154a().m25594v().m25570a("Register tcfPrefChangeListener.");
        if (this.f22875u == null) {
            this.f22876v = new C5093Q3(this, this.f21719a);
            this.f22875u = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.measurement.internal.s4
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.f22695a.m26012T(sharedPreferences, str);
                }
            };
        }
        c5140x2.m25423x().m25223q().registerOnSharedPreferenceChangeListener(this.f22875u);
    }

    /* JADX INFO: renamed from: s0 */
    final void m26039s0(long j8) {
        mo25160h();
        if (this.f22866l == null) {
            this.f22866l = new C5035I3(this, this.f21719a);
        }
        this.f22866l.m25986b(j8);
    }

    /* JADX INFO: renamed from: t */
    final void m26040t(String str, String str2, Bundle bundle) {
        mo25160h();
        m26042u(str, str2, this.f21719a.mo25158f().mo23442a(), bundle);
    }

    /* JADX INFO: renamed from: t0 */
    final void m26041t0() {
        mo25160h();
        AbstractC5342x abstractC5342x = this.f22866l;
        if (abstractC5342x != null) {
            abstractC5342x.m25988d();
        }
    }

    /* JADX INFO: renamed from: u */
    final void m26042u(String str, String str2, long j8, Bundle bundle) {
        mo25160h();
        boolean z8 = true;
        if (this.f22858d != null && !C5365z6.m26094N(str2)) {
            z8 = false;
        }
        m26044v(str, str2, j8, bundle, true, z8, true, null);
    }

    /* JADX INFO: renamed from: u0 */
    final void m26043u0() {
        C4792g7.m24609a();
        C5140X2 c5140x2 = this.f21719a;
        if (c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22284R0)) {
            if (c5140x2.mo25155b().m25371p()) {
                c5140x2.mo25154a().m25587o().m25570a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            c5140x2.mo25156c();
            if (C5198f.m25482a()) {
                c5140x2.mo25154a().m25587o().m25570a("Cannot get trigger URIs from main thread");
                return;
            }
            m25484j();
            c5140x2.mo25154a().m25595w().m25570a("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            c5140x2.mo25155b().m25376u(atomicReference, 10000L, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.o4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C5347x4 c5347x4 = this.f22587n;
                    c5347x4.f21719a.m25404J().m25968i0(atomicReference, c5347x4.f21719a.m25423x().f21834o.m25152a());
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                c5140x2.mo25154a().m25589q().m25570a("Timed out waiting for get trigger URIs");
            } else {
                c5140x2.mo25155b().m25375t(new Runnable() { // from class: com.google.android.gms.measurement.internal.p4
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C5347x4 c5347x4 = this.f22602n;
                        c5347x4.mo25160h();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        List<C5108S5> list2 = list;
                        SparseArray sparseArrayM25224r = c5347x4.f21719a.m25423x().m25224r();
                        for (C5108S5 c5108s5 : list2) {
                            int i8 = c5108s5.f22072p;
                            if (!sparseArrayM25224r.contains(i8) || ((Long) sparseArrayM25224r.get(i8)).longValue() < c5108s5.f22071o) {
                                c5347x4.m26047w0().add(c5108s5);
                            }
                        }
                        c5347x4.m26049x0();
                    }
                });
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x03de  */
    /* JADX WARN: Code duplicated, block: B:133:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:136:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:138:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:139:0x040a  */
    /* JADX WARN: Code duplicated, block: B:141:0x040e  */
    /* JADX WARN: Code duplicated, block: B:142:0x041e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0421  */
    /* JADX WARN: Code duplicated, block: B:149:0x042f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0439  */
    /* JADX WARN: Code duplicated, block: B:152:0x043c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0443  */
    /* JADX WARN: Code duplicated, block: B:156:0x044d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0469  */
    /* JADX WARN: Code duplicated, block: B:162:0x0475 A[LOOP:2: B:160:0x046f->B:162:0x0475, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x048a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    protected final void m26044v(String str, String str2, long j8, Bundle bundle, boolean z8, boolean z9, boolean z10, String str3) {
        boolean z11;
        int i8;
        long j9;
        long j10;
        long j11;
        String str4;
        ArrayList arrayList;
        int size;
        int i9;
        int i10;
        Bundle bundleM26118Q;
        String str5;
        Bundle bundle2;
        Iterator it;
        String str6;
        Object obj;
        Bundle[] bundleArr;
        String str7 = str;
        AbstractC3261n.m14637d(str7);
        AbstractC3261n.m14643j(bundle);
        mo25160h();
        m25484j();
        C5140X2 c5140x2 = this.f21719a;
        if (!c5140x2.m25411g()) {
            this.f21719a.mo25154a().m25594v().m25570a("Event not sent since app measurement is disabled");
            return;
        }
        List listM25496w = this.f21719a.m25406L().m25496w();
        if (listM25496w != null && !listM25496w.contains(str2)) {
            this.f21719a.mo25154a().m25594v().m25572c("Dropping non-safelisted event. event name, origin", str2, str7);
            return;
        }
        if (!this.f22860f) {
            this.f22860f = true;
            try {
                try {
                    (!c5140x2.m25401G() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f21719a.mo25157e().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f21719a.mo25157e());
                } catch (Exception e9) {
                    this.f21719a.mo25154a().m25590r().m25571b("Failed to invoke Tag Manager's initialize() method", e9);
                }
            } catch (ClassNotFoundException unused) {
                this.f21719a.mo25154a().m25593u().m25570a("Tag Manager is not found and thus will not be used");
            }
        }
        C5140X2 c5140x3 = this.f21719a;
        if (!c5140x3.m25422w().m25536H(null, AbstractC5185d2.f22321g1) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            c5140x3.mo25156c();
            m25994B("auto", "_lgclid", bundle.getString("gclid"), c5140x3.mo25158f().mo23442a());
        }
        C5347x4 c5347x4 = this;
        c5140x3.mo25156c();
        if (z8 && C5365z6.m26096U(str2)) {
            c5140x3.m25397C().m26150w(bundle, c5140x3.m25423x().f21845z.m25152a());
        }
        if (!z10) {
            c5140x3.mo25156c();
            if (!"_iap".equals(str2)) {
                C5140X2 c5140x4 = c5347x4.f21719a;
                C5365z6 c5365z6M25397C = c5140x4.m25397C();
                int i11 = 2;
                if (c5365z6M25397C.m26145t0("event", str2)) {
                    if (c5365z6M25397C.m26149v0("event", AbstractC6665w.f29341a, AbstractC6665w.f29342b, str2)) {
                        c5365z6M25397C.f21719a.m25422w();
                        if (c5365z6M25397C.m26151w0("event", 40, str2)) {
                            i11 = 0;
                        }
                    } else {
                        i11 = 13;
                    }
                }
                if (i11 != 0) {
                    c5140x3.mo25154a().m25589q().m25571b("Invalid public event name. Event will not be logged (FE)", c5140x3.m25398D().m25511a(str2));
                    C5365z6 c5365z6M25397C2 = c5140x4.m25397C();
                    c5140x4.m25422w();
                    c5140x4.m25397C().m26106B(c5347x4.f22877w, null, i11, "_ev", c5365z6M25397C2.m26139q(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        c5140x3.mo25156c();
        C5140X2 c5140x5 = c5347x4.f21719a;
        C5004E4 c5004e4M25285q = c5140x5.m25403I().m25285q(false);
        if (c5004e4M25285q != null && !bundle.containsKey("_sc")) {
            c5004e4M25285q.f21852d = true;
        }
        C5365z6.m26099k0(c5004e4M25285q, bundle, z8 && !z10);
        boolean zEquals = "am".equals(str7);
        boolean zM26094N = C5365z6.m26094N(str2);
        if (!z8 || c5347x4.f22858d == null || zM26094N) {
            z11 = zEquals;
        } else {
            if (!zEquals) {
                c5140x3.mo25154a().m25594v().m25572c("Passing event to registered event handler (FE)", c5140x3.m25398D().m25511a(str2), c5140x3.m25398D().m25515e(bundle));
                AbstractC3261n.m14643j(c5347x4.f22858d);
                c5347x4.f22858d.mo25517a(str7, str2, bundle, j8);
                return;
            }
            z11 = true;
        }
        C5140X2 c5140x6 = c5347x4.f21719a;
        if (c5140x6.m25417m()) {
            int iM26153x0 = c5140x3.m25397C().m26153x0(str2);
            if (iM26153x0 != 0) {
                c5140x3.mo25154a().m25589q().m25571b("Invalid event name. Event will not be logged (FE)", c5140x3.m25398D().m25511a(str2));
                C5365z6 c5365z6M25397C3 = c5140x3.m25397C();
                c5140x3.m25422w();
                c5140x6.m25397C().m26106B(c5347x4.f22877w, str3, iM26153x0, "_ev", c5365z6M25397C3.m26139q(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleM26144t = c5140x3.m25397C().m26144t(str3, str2, bundle, AbstractC4471f.m23446b("_o", "_sn", "_sc", "_si"), z10);
            AbstractC3261n.m14643j(bundleM26144t);
            c5140x3.mo25156c();
            if (c5140x5.m25403I().m25285q(false) == null || !"_ae".equals(str2)) {
                i8 = 0;
                j9 = 0;
            } else {
                C5060L5 c5060l5 = c5140x5.m25425z().f21988f;
                j9 = 0;
                long jMo23444c = c5060l5.f21956d.f21719a.mo25158f().mo23444c();
                i8 = 0;
                long j12 = jMo23444c - c5060l5.f21954b;
                c5060l5.f21954b = jMo23444c;
                if (j12 > 0) {
                    c5140x3.m25397C().m26126Z(bundleM26144t, j12);
                }
            }
            if (!"auto".equals(str7) && "_ssr".equals(str2)) {
                C5365z6 c5365z6M25397C4 = c5140x3.m25397C();
                String string = bundleM26144t.getString("_ffr");
                if (AbstractC4481p.m23471a(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                C5140X2 c5140x7 = c5365z6M25397C4.f21719a;
                if (Objects.equals(string, c5140x7.m25423x().f21842w.m25193a())) {
                    c5140x7.mo25154a().m25594v().m25570a("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                c5140x7.m25423x().f21842w.m25194b(string);
            } else if ("_ae".equals(str2)) {
                String strM25193a = c5140x3.m25397C().f21719a.m25423x().f21842w.m25193a();
                if (!TextUtils.isEmpty(strM25193a)) {
                    bundleM26144t.putString("_ffr", strM25193a);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundleM26144t);
            boolean zM25300p = c5140x3.m25422w().m25536H(null, AbstractC5185d2.f22292V0) ? c5140x5.m25425z().m25300p() : c5140x3.m25423x().f21839t.m26070a();
            if (c5140x3.m25423x().f21836q.m25167a() > j9) {
                j11 = j8;
                if (c5140x3.m25423x().m25220A(j11) && zM25300p) {
                    c5140x3.mo25154a().m25595w().m25570a("Current session is expired, remove the session number, ID, and engagement time");
                    long j13 = j9;
                    arrayList2 = arrayList2;
                    j10 = j13;
                    str4 = "_ae";
                    m25994B("auto", "_sid", null, c5140x3.mo25158f().mo23442a());
                    m25994B("auto", "_sno", null, c5140x3.mo25158f().mo23442a());
                    m25994B("auto", "_se", null, c5140x3.mo25158f().mo23442a());
                    c5347x4 = this;
                    c5140x3.m25423x().f21837r.m25168b(j10);
                } else {
                    j10 = j9;
                }
                if (bundleM26144t.getLong("extend_session", j10) == 1) {
                    c5140x3.mo25154a().m25595w().m25570a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    c5140x6.m25425z().f21987e.m25296b(j11, true);
                }
                arrayList = new ArrayList(bundleM26144t.keySet());
                Collections.sort(arrayList);
                size = arrayList.size();
                for (i9 = i8; i9 < size; i9++) {
                    str6 = (String) arrayList.get(i9);
                    if (str6 != null) {
                        c5140x3.m25397C();
                        obj = bundleM26144t.get(str6);
                        if (obj instanceof Bundle) {
                            bundleArr = new Bundle[1];
                            bundleArr[i8] = (Bundle) obj;
                        } else if (obj instanceof Parcelable[]) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj;
                            bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                        } else if (obj instanceof ArrayList) {
                            ArrayList arrayList3 = (ArrayList) obj;
                            bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                        } else {
                            bundleArr = null;
                        }
                        if (bundleArr != null) {
                            bundleM26144t.putParcelableArray(str6, bundleArr);
                        }
                    }
                }
                i10 = i8;
                while (i10 < arrayList2.size()) {
                    ArrayList arrayList4 = arrayList2;
                    bundleM26118Q = (Bundle) arrayList4.get(i10);
                    if (i10 != 0) {
                        str5 = "_ep";
                    } else {
                        str5 = str2;
                    }
                    bundleM26118Q.putString("_o", str7);
                    if (z9) {
                        bundleM26118Q = c5140x3.m25397C().m26118Q(bundleM26118Q, null);
                    }
                    String str8 = str7;
                    bundle2 = bundleM26118Q;
                    c5140x5.m25404J().m25962c0(new C5015G(str5, new C4999E(bundleM26118Q), str8, j11), str3);
                    if (!z11) {
                        it = c5347x4.f22859e.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC6627A) it.next()).mo25163a(str, str2, new Bundle(bundle2), j8);
                        }
                    }
                    i10++;
                    str7 = str;
                    j11 = j8;
                    arrayList2 = arrayList4;
                }
                c5140x3.mo25156c();
                if (c5140x5.m25403I().m25285q(i8) == null && str4.equals(str2)) {
                    c5140x5.m25425z().f21988f.m25275d(true, true, c5140x3.mo25158f().mo23444c());
                    return;
                }
            }
            j10 = j9;
            j11 = j8;
            str4 = "_ae";
            if (bundleM26144t.getLong("extend_session", j10) == 1) {
                c5140x3.mo25154a().m25595w().m25570a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                c5140x6.m25425z().f21987e.m25296b(j11, true);
            }
            arrayList = new ArrayList(bundleM26144t.keySet());
            Collections.sort(arrayList);
            size = arrayList.size();
            while (i9 < size) {
                str6 = (String) arrayList.get(i9);
                if (str6 != null) {
                    c5140x3.m25397C();
                    obj = bundleM26144t.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[i8] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr2 = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr2, parcelableArr2.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList5 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList5.toArray(new Bundle[arrayList5.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleM26144t.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            i10 = i8;
            while (i10 < arrayList2.size()) {
                ArrayList arrayList6 = arrayList2;
                bundleM26118Q = (Bundle) arrayList6.get(i10);
                if (i10 != 0) {
                    str5 = "_ep";
                } else {
                    str5 = str2;
                }
                bundleM26118Q.putString("_o", str7);
                if (z9) {
                    bundleM26118Q = c5140x3.m25397C().m26118Q(bundleM26118Q, null);
                }
                String str9 = str7;
                bundle2 = bundleM26118Q;
                c5140x5.m25404J().m25962c0(new C5015G(str5, new C4999E(bundleM26118Q), str9, j11), str3);
                if (!z11) {
                    it = c5347x4.f22859e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC6627A) it.next()).mo25163a(str, str2, new Bundle(bundle2), j8);
                    }
                }
                i10++;
                str7 = str;
                j11 = j8;
                arrayList2 = arrayList6;
            }
            c5140x3.mo25156c();
            if (c5140x5.m25403I().m25285q(i8) == null) {
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    final boolean m26045v0() {
        return this.f22868n;
    }

    /* JADX INFO: renamed from: w */
    public final void m26046w(String str, String str2, Bundle bundle, String str3) {
        C5140X2.m25390q();
        m26048x("auto", str2, this.f21719a.mo25158f().mo23442a(), bundle, false, true, true, str3);
    }

    /* JADX INFO: renamed from: w0 */
    final PriorityQueue m26047w0() {
        if (this.f22867m == null) {
            AbstractC6632F.m32155a();
            this.f22867m = AbstractC6631E.m32154a(Comparator.comparing(C5291q4.f22631a, C5299r4.f22685n));
        }
        return this.f22867m;
    }

    /* JADX INFO: renamed from: x */
    protected final void m26048x(String str, String str2, long j8, Bundle bundle, boolean z8, boolean z9, boolean z10, String str3) {
        int i8 = C5365z6.f22928k;
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i9 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i9 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i9];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i9] = new Bundle((Bundle) parcelable);
                        }
                        i9++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i9 < list.size()) {
                        Object obj2 = list.get(i9);
                        if (obj2 instanceof Bundle) {
                            list.set(i9, new Bundle((Bundle) obj2));
                        }
                        i9++;
                    }
                }
            }
        }
        this.f21719a.mo25155b().m25375t(new RunnableC5099R3(this, str, str2, j8, bundle2, z8, z9, z10, str3));
    }

    /* JADX INFO: renamed from: x0 */
    final void m26049x0() {
        C5108S5 c5108s5;
        mo25160h();
        this.f22868n = false;
        if (m26047w0().isEmpty() || this.f22863i || (c5108s5 = (C5108S5) m26047w0().poll()) == null) {
            return;
        }
        C5140X2 c5140x2 = this.f21719a;
        AbstractC1776a abstractC1776aM26111H = c5140x2.m25397C().m26111H();
        if (abstractC1776aM26111H != null) {
            this.f22863i = true;
            C5273o2 c5273o2M25595w = c5140x2.mo25154a().m25595w();
            String str = c5108s5.f22070n;
            c5273o2M25595w.m25571b("Registering trigger URI", str);
            InterfaceFutureC5571h interfaceFutureC5571hMo8458c = abstractC1776aM26111H.mo8458c(Uri.parse(str));
            if (interfaceFutureC5571hMo8458c != null) {
                AbstractC5568e.m27764a(interfaceFutureC5571hMo8458c, new C5051K3(this, c5108s5), new ExecutorC5043J3(this));
            } else {
                this.f22863i = false;
                m26047w0().add(c5108s5);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m26050y(String str, String str2, Object obj, boolean z8) {
        m26051z("auto", "_ldl", obj, true, this.f21719a.mo25158f().mo23442a());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    /* JADX INFO: renamed from: z */
    public final void m26051z(String str, String str2, Object obj, boolean z8, long j8) {
        int i8;
        int iM26155y0;
        String str3;
        C5140X2 c5140x2;
        int iM26154y;
        Object objM26156z;
        if (!z8) {
            C5365z6 c5365z6M25397C = this.f21719a.m25397C();
            if (!c5365z6M25397C.m26145t0("user property", str2)) {
                i8 = 6;
            } else if (c5365z6M25397C.m26149v0("user property", AbstractC6667y.f29349a, null, str2)) {
                c5365z6M25397C.f21719a.m25422w();
                if (c5365z6M25397C.m26151w0("user property", 24, str2)) {
                    i8 = 0;
                } else {
                    i8 = 6;
                }
            } else {
                iM26155y0 = 15;
            }
            if (i8 != 0) {
                C5140X2 c5140x3 = this.f21719a;
                C5365z6 c5365z6M25397C2 = c5140x3.m25397C();
                c5140x3.m25422w();
                this.f21719a.m25397C().m26106B(this.f22877w, null, i8, "_ev", c5365z6M25397C2.m26139q(str2, 24, true), str2 != null ? str2.length() : 0);
                return;
            }
            if (str == null) {
                str3 = "app";
            } else {
                str3 = str;
            }
            if (obj != null) {
                m25993A(str3, str2, j8, null);
                return;
            }
            c5140x2 = this.f21719a;
            iM26154y = c5140x2.m25397C().m26154y(str2, obj);
            if (iM26154y != 0) {
                objM26156z = c5140x2.m25397C().m26156z(str2, obj);
                if (objM26156z != null) {
                    m25993A(str3, str2, j8, objM26156z);
                    return;
                }
                return;
            }
            C5365z6 c5365z6M25397C3 = c5140x2.m25397C();
            c5140x2.m25422w();
            this.f21719a.m25397C().m26106B(this.f22877w, null, iM26154y, "_ev", c5365z6M25397C3.m26139q(str2, 24, true), (!(obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
        }
        iM26155y0 = this.f21719a.m25397C().m26155y0(str2);
        i8 = iM26155y0;
        if (i8 != 0) {
            C5140X2 c5140x4 = this.f21719a;
            C5365z6 c5365z6M25397C4 = c5140x4.m25397C();
            c5140x4.m25422w();
            if (str2 != null) {
            }
            this.f21719a.m25397C().m26106B(this.f22877w, null, i8, "_ev", c5365z6M25397C4.m26139q(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        if (obj != null) {
            m25993A(str3, str2, j8, null);
            return;
        }
        c5140x2 = this.f21719a;
        iM26154y = c5140x2.m25397C().m26154y(str2, obj);
        if (iM26154y != 0) {
            objM26156z = c5140x2.m25397C().m26156z(str2, obj);
            if (objM26156z != null) {
                m25993A(str3, str2, j8, objM26156z);
                return;
            }
            return;
        }
        C5365z6 c5365z6M25397C5 = c5140x2.m25397C();
        c5140x2.m25422w();
        this.f21719a.m25397C().m26106B(this.f22877w, null, iM26154y, "_ev", c5365z6M25397C5.m26139q(str2, 24, true), (!(obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
    }
}
