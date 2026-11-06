package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4550F0;
import com.google.android.gms.internal.measurement.C4620M7;
import com.google.android.gms.internal.measurement.C4623N1;
import com.google.android.gms.internal.measurement.C4629N7;
import com.google.android.gms.internal.measurement.C4641P1;
import com.google.android.gms.internal.measurement.C4700W1;
import com.google.android.gms.internal.measurement.C4724Z1;
import com.google.android.gms.internal.measurement.C4742b2;
import com.google.android.gms.internal.measurement.C4751c2;
import com.google.android.gms.internal.measurement.C4769e2;
import com.google.android.gms.internal.measurement.C4776f0;
import com.google.android.gms.internal.measurement.C4778f2;
import com.google.android.gms.internal.measurement.C4826k5;
import com.google.android.gms.internal.measurement.C4850n2;
import com.google.android.gms.internal.measurement.C4862o5;
import com.google.android.gms.internal.measurement.C4914u3;
import com.google.android.gms.internal.measurement.C4941x3;
import com.google.android.gms.internal.measurement.InterfaceC4891r7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import p239a4.AbstractC3261n;
import p358m4.AbstractC6665w;
import p358m4.EnumC6663u;
import p358m4.EnumC6664v;
import p408s.C7161a;
import p408s.C7171k;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.P2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5085P2 extends AbstractC5173b6 implements InterfaceC5246l {

    /* JADX INFO: renamed from: d */
    private final Map f22005d;

    /* JADX INFO: renamed from: e */
    final Map f22006e;

    /* JADX INFO: renamed from: f */
    final Map f22007f;

    /* JADX INFO: renamed from: g */
    final Map f22008g;

    /* JADX INFO: renamed from: h */
    private final Map f22009h;

    /* JADX INFO: renamed from: i */
    private final Map f22010i;

    /* JADX INFO: renamed from: j */
    final C7171k f22011j;

    /* JADX INFO: renamed from: k */
    final InterfaceC4891r7 f22012k;

    /* JADX INFO: renamed from: l */
    private final Map f22013l;

    /* JADX INFO: renamed from: m */
    private final Map f22014m;

    /* JADX INFO: renamed from: n */
    private final Map f22015n;

    C5085P2(C5293q6 c5293q6) {
        super(c5293q6);
        this.f22005d = new C7161a();
        this.f22006e = new C7161a();
        this.f22007f = new C7161a();
        this.f22008g = new C7161a();
        this.f22009h = new C7161a();
        this.f22013l = new C7161a();
        this.f22014m = new C7161a();
        this.f22015n = new C7161a();
        this.f22010i = new C7161a();
        this.f22011j = new C5034I2(this, 20);
        this.f22012k = new C5042J2(this);
    }

    /* JADX INFO: renamed from: q */
    private final void m25313q(String str) {
        m25432j();
        mo25160h();
        AbstractC3261n.m14637d(str);
        Map map = this.f22009h;
        if (map.get(str) == null) {
            C5278p c5278pM25763N0 = this.f22118b.m25634F0().m25763N0(str);
            if (c5278pM25763N0 != null) {
                C4769e2 c4769e2 = (C4769e2) m25316t(str, c5278pM25763N0.f22593a).m24411r();
                m25314r(str, c4769e2);
                this.f22005d.put(str, m25317u((C4778f2) c4769e2.m24373s()));
                map.put(str, (C4778f2) c4769e2.m24373s());
                m25315s(str, (C4778f2) c4769e2.m24373s());
                this.f22013l.put(str, c4769e2.m24475D());
                this.f22014m.put(str, c5278pM25763N0.f22594b);
                this.f22015n.put(str, c5278pM25763N0.f22595c);
                return;
            }
            this.f22005d.put(str, null);
            this.f22007f.put(str, null);
            this.f22006e.put(str, null);
            this.f22008g.put(str, null);
            map.put(str, null);
            this.f22013l.put(str, null);
            this.f22014m.put(str, null);
            this.f22015n.put(str, null);
            this.f22010i.put(str, null);
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m25314r(String str, C4769e2 c4769e2) {
        HashSet hashSet = new HashSet();
        C7161a c7161a = new C7161a();
        C7161a c7161a2 = new C7161a();
        C7161a c7161a3 = new C7161a();
        Iterator it = c4769e2.m24474C().iterator();
        while (it.hasNext()) {
            hashSet.add(((C4742b2) it.next()).m24390F());
        }
        for (int i8 = 0; i8 < c4769e2.m24476w(); i8++) {
            C4751c2 c4751c2 = (C4751c2) c4769e2.m24477x(i8).m24411r();
            if (c4751c2.m24431w().isEmpty()) {
                this.f21719a.mo25154a().m25590r().m25570a("EventConfig contained null event name");
            } else {
                String strM24431w = c4751c2.m24431w();
                String strM32177b = AbstractC6665w.m32177b(c4751c2.m24431w());
                if (!TextUtils.isEmpty(strM32177b)) {
                    c4751c2.m24432x(strM32177b);
                    c4769e2.m24478y(i8, c4751c2);
                }
                if (c4751c2.m24433y() && c4751c2.m24434z()) {
                    c7161a.put(strM24431w, Boolean.TRUE);
                }
                if (c4751c2.m24427A() && c4751c2.m24428B()) {
                    c7161a2.put(c4751c2.m24431w(), Boolean.TRUE);
                }
                if (c4751c2.m24429C()) {
                    if (c4751c2.m24430D() < 2 || c4751c2.m24430D() > 65535) {
                        this.f21719a.mo25154a().m25590r().m25572c("Invalid sampling rate. Event name, sample rate", c4751c2.m24431w(), Integer.valueOf(c4751c2.m24430D()));
                    } else {
                        c7161a3.put(c4751c2.m24431w(), Integer.valueOf(c4751c2.m24430D()));
                    }
                }
            }
        }
        this.f22006e.put(str, hashSet);
        this.f22007f.put(str, c7161a);
        this.f22008g.put(str, c7161a2);
        this.f22010i.put(str, c7161a3);
    }

    /* JADX INFO: renamed from: s */
    private final void m25315s(final String str, C4778f2 c4778f2) {
        if (c4778f2.m24575O() == 0) {
            this.f22011j.m33846g(str);
            return;
        }
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.mo25154a().m25595w().m25571b("EES programs found", Integer.valueOf(c4778f2.m24575O()));
        C4941x3 c4941x3 = (C4941x3) c4778f2.m24574N().get(0);
        try {
            C4776f0 c4776f0 = new C4776f0();
            c4776f0.m24556a("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.O2
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C4862o5("internal.remoteConfig", new C5050K2(this.f21993a, str));
                }
            });
            c4776f0.m24556a("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.L2
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    final C5085P2 c5085p2 = this.f21949a;
                    final String str2 = str;
                    return new C4629N7("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.N2
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            C5085P2 c5085p3 = c5085p2;
                            C5318u c5318uM25634F0 = c5085p3.f22118b.m25634F0();
                            String str3 = str2;
                            C5337w2 c5337w2M25757J0 = c5318uM25634F0.m25757J0(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            c5085p3.f21719a.m25422w().m25529A();
                            map.put("gmp_version", 133005L);
                            if (c5337w2M25757J0 != null) {
                                String strM25851D0 = c5337w2M25757J0.m25851D0();
                                if (strM25851D0 != null) {
                                    map.put("app_version", strM25851D0);
                                }
                                map.put("app_version_int", Long.valueOf(c5337w2M25757J0.m25855F0()));
                                map.put("dynamite_version", Long.valueOf(c5337w2M25757J0.m25884b()));
                            }
                            return map;
                        }
                    });
                }
            });
            c4776f0.m24556a("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.M2
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C4620M7(this.f21960a.f22012k);
                }
            });
            c4776f0.m24561f(c4941x3);
            this.f22011j.m33845f(str, c4776f0);
            c5140x2.mo25154a().m25595w().m25572c("EES program loaded for appId, activities", str, Integer.valueOf(c4941x3.m25077G().m24768G()));
            Iterator it = c4941x3.m25077G().m24767F().iterator();
            while (it.hasNext()) {
                c5140x2.mo25154a().m25595w().m25571b("EES program activity", ((C4914u3) it.next()).m24975F());
            }
        } catch (C4550F0 unused) {
            this.f21719a.mo25154a().m25587o().m25571b("Failed to load EES program. appId", str);
        }
    }

    /* JADX INFO: renamed from: t */
    private final C4778f2 m25316t(String str, byte[] bArr) {
        if (bArr == null) {
            return C4778f2.m24564W();
        }
        try {
            C4778f2 c4778f2 = (C4778f2) ((C4769e2) C5325u6.m25807W(C4778f2.m24563V(), bArr)).m24373s();
            this.f21719a.mo25154a().m25595w().m25572c("Parsed config. version, gmp_app_id", c4778f2.m24566F() ? Long.valueOf(c4778f2.m24567G()) : null, c4778f2.m24568H() ? c4778f2.m24569I() : null);
            return c4778f2;
        } catch (C4826k5 e9) {
            this.f21719a.mo25154a().m25590r().m25572c("Unable to merge remote config. appId", C5289q2.m25582x(str), e9);
            return C4778f2.m24564W();
        } catch (RuntimeException e10) {
            this.f21719a.mo25154a().m25590r().m25572c("Unable to merge remote config. appId", C5289q2.m25582x(str), e10);
            return C4778f2.m24564W();
        }
    }

    /* JADX INFO: renamed from: u */
    private static final Map m25317u(C4778f2 c4778f2) {
        C7161a c7161a = new C7161a();
        if (c4778f2 != null) {
            for (C4850n2 c4850n2 : c4778f2.m24570J()) {
                c7161a.put(c4850n2.m24673F(), c4850n2.m24674G());
            }
        }
        return c7161a;
    }

    /* JADX INFO: renamed from: v */
    private static final EnumC6664v m25318v(int i8) {
        int i9 = i8 - 1;
        if (i9 == 1) {
            return EnumC6664v.AD_STORAGE;
        }
        if (i9 == 2) {
            return EnumC6664v.ANALYTICS_STORAGE;
        }
        if (i9 == 3) {
            return EnumC6664v.AD_USER_DATA;
        }
        if (i9 != 4) {
            return null;
        }
        return EnumC6664v.AD_PERSONALIZATION;
    }

    /* JADX INFO: renamed from: A */
    protected final void m25319A(String str) {
        mo25160h();
        this.f22014m.put(str, null);
    }

    /* JADX INFO: renamed from: B */
    final void m25320B(String str) {
        mo25160h();
        this.f22009h.remove(str);
    }

    /* JADX INFO: renamed from: C */
    protected final boolean m25321C(String str, byte[] bArr, String str2, String str3) {
        m25432j();
        mo25160h();
        AbstractC3261n.m14637d(str);
        C4769e2 c4769e2 = (C4769e2) m25316t(str, bArr).m24411r();
        m25314r(str, c4769e2);
        m25315s(str, (C4778f2) c4769e2.m24373s());
        this.f22009h.put(str, (C4778f2) c4769e2.m24373s());
        this.f22013l.put(str, c4769e2.m24475D());
        this.f22014m.put(str, str2);
        this.f22015n.put(str, str3);
        this.f22005d.put(str, m25317u((C4778f2) c4769e2.m24373s()));
        this.f22118b.m25634F0().m25769Y(str, new ArrayList(c4769e2.m24479z()));
        try {
            c4769e2.m24472A();
            bArr = ((C4778f2) c4769e2.m24373s()).m24770e();
        } catch (RuntimeException e9) {
            this.f21719a.mo25154a().m25590r().m25572c("Unable to serialize reduced-size config. Storing full config instead. appId", C5289q2.m25582x(str), e9);
        }
        C5318u c5318uM25634F0 = this.f22118b.m25634F0();
        AbstractC3261n.m14637d(str);
        c5318uM25634F0.mo25160h();
        c5318uM25634F0.m25432j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (c5318uM25634F0.m25787u0().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                c5318uM25634F0.f21719a.mo25154a().m25587o().m25571b("Failed to update remote config (got 0). appId", C5289q2.m25582x(str));
            }
        } catch (SQLiteException e10) {
            c5318uM25634F0.f21719a.mo25154a().m25587o().m25572c("Error storing remote config. appId", C5289q2.m25582x(str), e10);
        }
        c4769e2.m24473B();
        this.f22009h.put(str, (C4778f2) c4769e2.m24373s());
        return true;
    }

    /* JADX INFO: renamed from: D */
    final boolean m25322D(String str, String str2) {
        Boolean bool;
        mo25160h();
        m25313q(str);
        if (m25326H(str) && C5365z6.m26094N(str2)) {
            return true;
        }
        if (m25327I(str) && C5365z6.m26103r0(str2)) {
            return true;
        }
        Map map = (Map) this.f22007f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: E */
    final boolean m25323E(String str, String str2) {
        Boolean bool;
        mo25160h();
        m25313q(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f22008g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: F */
    final Set m25324F(String str) {
        mo25160h();
        m25313q(str);
        return (Set) this.f22006e.get(str);
    }

    /* JADX INFO: renamed from: G */
    final int m25325G(String str, String str2) {
        Integer num;
        mo25160h();
        m25313q(str);
        Map map = (Map) this.f22010i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: H */
    final boolean m25326H(String str) {
        return "1".equals(mo25339d(str, "measurement.upload.blacklist_internal"));
    }

    /* JADX INFO: renamed from: I */
    final boolean m25327I(String str) {
        return "1".equals(mo25339d(str, "measurement.upload.blacklist_public"));
    }

    /* JADX INFO: renamed from: J */
    final boolean m25328J(String str) {
        mo25160h();
        m25313q(str);
        Map map = this.f22006e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("device_model") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    final boolean m25329K(String str) {
        mo25160h();
        m25313q(str);
        Map map = this.f22006e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("os_version") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    final boolean m25330L(String str) {
        mo25160h();
        m25313q(str);
        Map map = this.f22006e;
        return map.get(str) != null && ((Set) map.get(str)).contains("user_id");
    }

    /* JADX INFO: renamed from: M */
    final boolean m25331M(String str) {
        mo25160h();
        m25313q(str);
        Map map = this.f22006e;
        return map.get(str) != null && ((Set) map.get(str)).contains("google_signals");
    }

    /* JADX INFO: renamed from: N */
    final boolean m25332N(String str) {
        mo25160h();
        m25313q(str);
        Map map = this.f22006e;
        return map.get(str) != null && ((Set) map.get(str)).contains("app_instance_id");
    }

    /* JADX INFO: renamed from: O */
    final boolean m25333O(String str) {
        mo25160h();
        m25313q(str);
        Map map = this.f22006e;
        return map.get(str) != null && ((Set) map.get(str)).contains("enhanced_user_id");
    }

    /* JADX INFO: renamed from: P */
    final boolean m25334P(String str, EnumC6664v enumC6664v) {
        mo25160h();
        m25313q(str);
        C4724Z1 c4724z1M25336R = m25336R(str);
        if (c4724z1M25336R == null) {
            return false;
        }
        for (C4623N1 c4623n1 : c4724z1M25336R.m24202F()) {
            if (enumC6664v == m25318v(c4623n1.m23849G())) {
                if (c4623n1.m23850H() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    final EnumC6664v m25335Q(String str, EnumC6664v enumC6664v) {
        mo25160h();
        m25313q(str);
        C4724Z1 c4724z1M25336R = m25336R(str);
        if (c4724z1M25336R == null) {
            return null;
        }
        for (C4641P1 c4641p1 : c4724z1M25336R.m24203G()) {
            if (enumC6664v == m25318v(c4641p1.m23920G())) {
                return m25318v(c4641p1.m23921H());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    final C4724Z1 m25336R(String str) {
        mo25160h();
        m25313q(str);
        C4778f2 c4778f2M25344w = m25344w(str);
        if (c4778f2M25344w == null || !c4778f2M25344w.m24578R()) {
            return null;
        }
        return c4778f2M25344w.m24579S();
    }

    /* JADX INFO: renamed from: S */
    final boolean m25337S(String str) {
        mo25160h();
        m25313q(str);
        C4724Z1 c4724z1M25336R = m25336R(str);
        return c4724z1M25336R == null || !c4724z1M25336R.m24205I() || c4724z1M25336R.m24206J();
    }

    /* JADX INFO: renamed from: T */
    final SortedSet m25338T(String str) {
        mo25160h();
        m25313q(str);
        TreeSet treeSet = new TreeSet();
        C4724Z1 c4724z1M25336R = m25336R(str);
        if (c4724z1M25336R != null) {
            Iterator it = c4724z1M25336R.m24204H().iterator();
            while (it.hasNext()) {
                treeSet.add(((C4700W1) it.next()).m24049F());
            }
        }
        return treeSet;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC5246l
    /* JADX INFO: renamed from: d */
    public final String mo25339d(String str, String str2) {
        mo25160h();
        m25313q(str);
        Map map = (Map) this.f22005d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC5173b6
    /* JADX INFO: renamed from: l */
    protected final boolean mo25191l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    final EnumC6663u m25340m(String str, EnumC6664v enumC6664v) {
        mo25160h();
        m25313q(str);
        C4724Z1 c4724z1M25336R = m25336R(str);
        if (c4724z1M25336R == null) {
            return EnumC6663u.UNINITIALIZED;
        }
        for (C4623N1 c4623n1 : c4724z1M25336R.m24207K()) {
            if (m25318v(c4623n1.m23849G()) == enumC6664v) {
                int iM23850H = c4623n1.m23850H() - 1;
                if (iM23850H != 1) {
                    return iM23850H != 2 ? EnumC6663u.UNINITIALIZED : EnumC6663u.DENIED;
                }
                return EnumC6663u.GRANTED;
            }
        }
        return EnumC6663u.UNINITIALIZED;
    }

    /* JADX INFO: renamed from: n */
    final boolean m25341n(String str) {
        mo25160h();
        m25313q(str);
        C4724Z1 c4724z1M25336R = m25336R(str);
        if (c4724z1M25336R == null) {
            return false;
        }
        for (C4623N1 c4623n1 : c4724z1M25336R.m24202F()) {
            if (c4623n1.m23849G() == 3 && c4623n1.m23851I() == 3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C4776f0 m25342o(String str) {
        m25432j();
        AbstractC3261n.m14637d(str);
        C5278p c5278pM25763N0 = this.f22118b.m25634F0().m25763N0(str);
        if (c5278pM25763N0 == null) {
            return null;
        }
        this.f21719a.mo25154a().m25595w().m25571b("Populate EES config from database on cache miss. appId", str);
        m25315s(str, m25316t(str, c5278pM25763N0.f22593a));
        return (C4776f0) this.f22011j.m33849k().get(str);
    }

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Map m25343p() {
        return this.f22005d;
    }

    /* JADX INFO: renamed from: w */
    protected final C4778f2 m25344w(String str) {
        m25432j();
        mo25160h();
        AbstractC3261n.m14637d(str);
        m25313q(str);
        return (C4778f2) this.f22009h.get(str);
    }

    /* JADX INFO: renamed from: x */
    final String m25345x(String str) {
        mo25160h();
        m25313q(str);
        return (String) this.f22013l.get(str);
    }

    /* JADX INFO: renamed from: y */
    protected final String m25346y(String str) {
        mo25160h();
        return (String) this.f22014m.get(str);
    }

    /* JADX INFO: renamed from: z */
    protected final String m25347z(String str) {
        mo25160h();
        return (String) this.f22015n.get(str);
    }
}
