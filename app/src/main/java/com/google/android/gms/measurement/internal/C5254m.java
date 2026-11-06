package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.util.AbstractC4480o;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p239a4.AbstractC3261n;
import p282e4.C5986e;
import p358m4.EnumC6663u;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5254m extends AbstractC4971A3 {

    /* JADX INFO: renamed from: b */
    private Boolean f22527b;

    /* JADX INFO: renamed from: c */
    private String f22528c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5246l f22529d;

    /* JADX INFO: renamed from: e */
    private Boolean f22530e;

    C5254m(C5140X2 c5140x2) {
        super(c5140x2);
        this.f22529d = C5238k.f22501a;
    }

    /* JADX INFO: renamed from: n */
    public static final long m25523n() {
        return ((Long) AbstractC5185d2.f22313e.m25442b(null)).longValue();
    }

    /* JADX INFO: renamed from: o */
    public static final int m25524o() {
        return Math.max(0, ((Integer) AbstractC5185d2.f22328j.m25442b(null)).intValue());
    }

    /* JADX INFO: renamed from: p */
    public static final long m25525p() {
        return ((Integer) AbstractC5185d2.f22334l.m25442b(null)).intValue();
    }

    /* JADX INFO: renamed from: q */
    public static final long m25526q() {
        return ((Long) AbstractC5185d2.f22285S.m25442b(null)).longValue();
    }

    /* JADX INFO: renamed from: r */
    public static final long m25527r() {
        return ((Long) AbstractC5185d2.f22275N.m25442b(null)).longValue();
    }

    /* JADX INFO: renamed from: s */
    private final String m25528s(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            AbstractC3261n.m14643j(str3);
            return str3;
        } catch (ClassNotFoundException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("Could not find SystemProperties class", e9);
            return "";
        } catch (IllegalAccessException e10) {
            this.f21719a.mo25154a().m25587o().m25571b("Could not access SystemProperties.get()", e10);
            return "";
        } catch (NoSuchMethodException e11) {
            this.f21719a.mo25154a().m25587o().m25571b("Could not find SystemProperties.get() method", e11);
            return "";
        } catch (InvocationTargetException e12) {
            this.f21719a.mo25154a().m25587o().m25571b("SystemProperties.get() threw an exception", e12);
            return "";
        }
    }

    /* JADX INFO: renamed from: A */
    public final long m25529A() {
        this.f21719a.mo25156c();
        return 133005L;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m25530B() {
        if (this.f22530e == null) {
            synchronized (this) {
                try {
                    if (this.f22530e == null) {
                        C5140X2 c5140x2 = this.f21719a;
                        ApplicationInfo applicationInfo = c5140x2.mo25157e().getApplicationInfo();
                        String strM23469a = AbstractC4480o.m23469a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z8 = false;
                            if (str != null && str.equals(strM23469a)) {
                                z8 = true;
                            }
                            this.f22530e = Boolean.valueOf(z8);
                        }
                        if (this.f22530e == null) {
                            this.f22530e = Boolean.TRUE;
                            c5140x2.mo25154a().m25587o().m25570a("My process not in the list of running processes");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f22530e.booleanValue();
    }

    /* JADX INFO: renamed from: C */
    public final String m25531C(String str, C5177c2 c5177c2) {
        return TextUtils.isEmpty(str) ? (String) c5177c2.m25442b(null) : (String) c5177c2.m25442b(this.f22529d.mo25339d(str, c5177c2.m25441a()));
    }

    /* JADX INFO: renamed from: D */
    public final long m25532D(String str, C5177c2 c5177c2) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) c5177c2.m25442b(null)).longValue();
        }
        String strMo25339d = this.f22529d.mo25339d(str, c5177c2.m25441a());
        if (TextUtils.isEmpty(strMo25339d)) {
            return ((Long) c5177c2.m25442b(null)).longValue();
        }
        try {
            return ((Long) c5177c2.m25442b(Long.valueOf(Long.parseLong(strMo25339d)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c5177c2.m25442b(null)).longValue();
        }
    }

    /* JADX INFO: renamed from: E */
    public final int m25533E(String str, C5177c2 c5177c2) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) c5177c2.m25442b(null)).intValue();
        }
        String strMo25339d = this.f22529d.mo25339d(str, c5177c2.m25441a());
        if (TextUtils.isEmpty(strMo25339d)) {
            return ((Integer) c5177c2.m25442b(null)).intValue();
        }
        try {
            return ((Integer) c5177c2.m25442b(Integer.valueOf(Integer.parseInt(strMo25339d)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c5177c2.m25442b(null)).intValue();
        }
    }

    /* JADX INFO: renamed from: F */
    public final int m25534F(String str, C5177c2 c5177c2, int i8, int i9) {
        return Math.max(Math.min(m25533E(str, c5177c2), i9), i8);
    }

    /* JADX INFO: renamed from: G */
    public final double m25535G(String str, C5177c2 c5177c2) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) c5177c2.m25442b(null)).doubleValue();
        }
        String strMo25339d = this.f22529d.mo25339d(str, c5177c2.m25441a());
        if (TextUtils.isEmpty(strMo25339d)) {
            return ((Double) c5177c2.m25442b(null)).doubleValue();
        }
        try {
            return ((Double) c5177c2.m25442b(Double.valueOf(Double.parseDouble(strMo25339d)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c5177c2.m25442b(null)).doubleValue();
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m25536H(String str, C5177c2 c5177c2) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) c5177c2.m25442b(null)).booleanValue();
        }
        String strMo25339d = this.f22529d.mo25339d(str, c5177c2.m25441a());
        return TextUtils.isEmpty(strMo25339d) ? ((Boolean) c5177c2.m25442b(null)).booleanValue() : ((Boolean) c5177c2.m25442b(Boolean.valueOf("1".equals(strMo25339d)))).booleanValue();
    }

    /* JADX INFO: renamed from: I */
    final Bundle m25537I() {
        try {
            C5140X2 c5140x2 = this.f21719a;
            if (c5140x2.mo25157e().getPackageManager() == null) {
                c5140x2.mo25154a().m25587o().m25570a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoM30033b = C5986e.m30038a(c5140x2.mo25157e()).m30033b(c5140x2.mo25157e().getPackageName(), 128);
            if (applicationInfoM30033b != null) {
                return applicationInfoM30033b.metaData;
            }
            c5140x2.mo25154a().m25587o().m25570a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("Failed to load metadata: Package name not found", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: J */
    final Boolean m25538J(String str) {
        AbstractC3261n.m14637d(str);
        Bundle bundleM25537I = m25537I();
        if (bundleM25537I == null) {
            this.f21719a.mo25154a().m25587o().m25570a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleM25537I.containsKey(str)) {
            return Boolean.valueOf(bundleM25537I.getBoolean(str));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0043 A[Catch: NotFoundException -> 0x0048, TRY_LEAVE, TryCatch #0 {NotFoundException -> 0x0048, blocks: (B:11:0x002e, B:14:0x0043), top: B:19:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: K */
    final List m25539K(String str) {
        Integer numValueOf;
        String[] stringArray;
        AbstractC3261n.m14637d("analytics.safelisted_events");
        Bundle bundleM25537I = m25537I();
        if (bundleM25537I != null) {
            if (bundleM25537I.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleM25537I.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = this.f21719a.mo25157e().getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e9) {
                    this.f21719a.mo25154a().m25587o().m25571b("Failed to load string array from metadata: resource not found", e9);
                }
            }
            return null;
        }
        this.f21719a.mo25154a().m25587o().m25570a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = this.f21719a.mo25157e().getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                return null;
            }
            return Arrays.asList(stringArray);
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m25540L() {
        this.f21719a.mo25156c();
        Boolean boolM25538J = m25538J("firebase_analytics_collection_deactivated");
        return boolM25538J != null && boolM25538J.booleanValue();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m25541M() {
        Boolean boolM25538J = m25538J("google_analytics_adid_collection_enabled");
        return boolM25538J == null || boolM25538J.booleanValue();
    }

    /* JADX INFO: renamed from: N */
    public final boolean m25542N() {
        Boolean boolM25538J = m25538J("google_analytics_automatic_screen_reporting_enabled");
        return boolM25538J == null || boolM25538J.booleanValue();
    }

    /* JADX INFO: renamed from: O */
    public final EnumC6663u m25543O(String str, boolean z8) {
        Object obj;
        AbstractC3261n.m14637d(str);
        C5140X2 c5140x2 = this.f21719a;
        Bundle bundleM25537I = m25537I();
        if (bundleM25537I == null) {
            c5140x2.mo25154a().m25587o().m25570a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleM25537I.get(str);
        }
        if (obj == null) {
            return EnumC6663u.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return EnumC6663u.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return EnumC6663u.DENIED;
        }
        if (z8 && "eu_consent_policy".equals(obj)) {
            return EnumC6663u.POLICY;
        }
        c5140x2.mo25154a().m25590r().m25571b("Invalid manifest metadata for", str);
        return EnumC6663u.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m25544P() {
        Boolean boolM25538J = m25538J("google_analytics_sgtm_upload_enabled");
        if (boolM25538J == null) {
            return false;
        }
        return boolM25538J.booleanValue();
    }

    /* JADX INFO: renamed from: Q */
    public final void m25545Q(String str) {
        this.f22528c = str;
    }

    /* JADX INFO: renamed from: R */
    public final String m25546R() {
        return this.f22528c;
    }

    /* JADX INFO: renamed from: i */
    public final String m25547i() {
        return m25528s("debug.firebase.analytics.app", "");
    }

    /* JADX INFO: renamed from: j */
    public final String m25548j() {
        return m25528s("debug.deferred.deeplink", "");
    }

    /* JADX INFO: renamed from: k */
    public final boolean m25549k(String str) {
        return "1".equals(this.f22529d.mo25339d(str, "gaia_collection_enabled"));
    }

    /* JADX INFO: renamed from: l */
    public final boolean m25550l(String str) {
        return "1".equals(this.f22529d.mo25339d(str, "measurement.event_sampling_enabled"));
    }

    /* JADX INFO: renamed from: m */
    final boolean m25551m() {
        if (this.f22527b == null) {
            Boolean boolM25538J = m25538J("app_measurement_lite");
            this.f22527b = boolM25538J;
            if (boolM25538J == null) {
                this.f22527b = Boolean.FALSE;
            }
        }
        return this.f22527b.booleanValue() || !this.f21719a.m25401G();
    }

    /* JADX INFO: renamed from: t */
    final void m25552t(InterfaceC5246l interfaceC5246l) {
        this.f22529d = interfaceC5246l;
    }

    /* JADX INFO: renamed from: u */
    final String m25553u() {
        this.f21719a.mo25156c();
        return "FA";
    }

    /* JADX INFO: renamed from: v */
    public final int m25554v() {
        return this.f21719a.m25397C().m26122V(201500000, true) ? 100 : 25;
    }

    /* JADX INFO: renamed from: w */
    public final int m25555w(String str) {
        return m25534F(str, AbstractC5185d2.f22297Y, 25, 100);
    }

    /* JADX INFO: renamed from: x */
    final int m25556x(String str, boolean z8) {
        if (z8) {
            return m25534F(str, AbstractC5185d2.f22326i0, 100, 500);
        }
        return 500;
    }

    /* JADX INFO: renamed from: y */
    final int m25557y(String str, boolean z8) {
        return Math.max(m25556x(str, z8), 256);
    }

    /* JADX INFO: renamed from: z */
    final int m25558z(String str) {
        return m25534F(str, AbstractC5185d2.f22295X, 500, 2000);
    }
}
