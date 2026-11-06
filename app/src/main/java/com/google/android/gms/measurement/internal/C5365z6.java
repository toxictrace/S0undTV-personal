package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import com.google.android.gms.common.util.AbstractC4471f;
import com.google.android.gms.internal.measurement.InterfaceC4956z0;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.joda.time.DateTimeConstants;
import p128O1.AbstractC1776a;
import p211X3.C2844k;
import p239a4.AbstractC3261n;
import p282e4.C5986e;
import p358m4.AbstractC6662t;
import p358m4.AbstractC6665w;
import p358m4.AbstractC6666x;
import p358m4.AbstractC6667y;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5365z6 extends AbstractC4979B3 {

    /* JADX INFO: renamed from: i */
    private static final String[] f22926i = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: j */
    private static final String[] f22927j = {"_err"};

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f22928k = 0;

    /* JADX INFO: renamed from: c */
    private SecureRandom f22929c;

    /* JADX INFO: renamed from: d */
    private final AtomicLong f22930d;

    /* JADX INFO: renamed from: e */
    private int f22931e;

    /* JADX INFO: renamed from: f */
    private AbstractC1776a f22932f;

    /* JADX INFO: renamed from: g */
    private Boolean f22933g;

    /* JADX INFO: renamed from: h */
    private Integer f22934h;

    C5365z6(C5140X2 c5140x2) {
        super(c5140x2);
        this.f22934h = null;
        this.f22930d = new AtomicLong(0L);
    }

    /* JADX INFO: renamed from: C */
    static MessageDigest m26090C() {
        for (int i8 = 0; i8 < 2; i8++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    static long m26091D(byte[] bArr) {
        AbstractC3261n.m14643j(bArr);
        int length = bArr.length;
        int i8 = 0;
        AbstractC3261n.m14646m(length > 0);
        long j8 = 0;
        for (int i9 = length - 1; i9 >= 0 && i9 >= bArr.length - 8; i9--) {
            j8 += (((long) bArr[i9]) & 255) << i8;
            i8 += 8;
        }
        return j8;
    }

    /* JADX INFO: renamed from: E */
    static boolean m26092E(Context context, boolean z8) {
        AbstractC3261n.m14643j(context);
        return Build.VERSION.SDK_INT >= 24 ? m26093F(context, "com.google.android.gms.measurement.AppMeasurementJobService") : m26093F(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    /* JADX INFO: renamed from: F */
    static boolean m26093F(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: N */
    static boolean m26094N(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* JADX INFO: renamed from: O */
    private static boolean m26095O(String str, String[] strArr) {
        AbstractC3261n.m14643j(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m26096U(String str) {
        return !f22927j[0].equals(str);
    }

    /* JADX INFO: renamed from: h0 */
    public static ArrayList m26097h0(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C5222i c5222i = (C5222i) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", c5222i.f22459n);
            bundle.putString("origin", c5222i.f22460o);
            bundle.putLong("creation_timestamp", c5222i.f22462q);
            bundle.putString("name", c5222i.f22461p.f22777o);
            AbstractC6662t.m32174a(bundle, AbstractC3261n.m14643j(c5222i.f22461p.m25843d()));
            bundle.putBoolean("active", c5222i.f22463r);
            String str = c5222i.f22464s;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C5015G c5015g = c5222i.f22465t;
            if (c5015g != null) {
                bundle.putString("timed_out_event_name", c5015g.f21872n);
                C4999E c4999e = c5015g.f21873o;
                if (c4999e != null) {
                    bundle.putBundle("timed_out_event_params", c4999e.m25218o());
                }
            }
            bundle.putLong("trigger_timeout", c5222i.f22466u);
            C5015G c5015g2 = c5222i.f22467v;
            if (c5015g2 != null) {
                bundle.putString("triggered_event_name", c5015g2.f21872n);
                C4999E c4999e2 = c5015g2.f21873o;
                if (c4999e2 != null) {
                    bundle.putBundle("triggered_event_params", c4999e2.m25218o());
                }
            }
            bundle.putLong("triggered_timestamp", c5222i.f22461p.f22778p);
            bundle.putLong("time_to_live", c5222i.f22468w);
            C5015G c5015g3 = c5222i.f22469x;
            if (c5015g3 != null) {
                bundle.putString("expired_event_name", c5015g3.f21872n);
                C4999E c4999e3 = c5015g3.f21873o;
                if (c4999e3 != null) {
                    bundle.putBundle("expired_event_params", c4999e3.m25218o());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j0 */
    static boolean m26098j0(Context context) {
        ActivityInfo receiverInfo;
        AbstractC3261n.m14643j(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static void m26099k0(C5004E4 c5004e4, Bundle bundle, boolean z8) {
        if (bundle != null && c5004e4 != null) {
            if (!bundle.containsKey("_sc") || z8) {
                String str = c5004e4.f21849a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = c5004e4.f21850b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", c5004e4.f21851c);
                return;
            }
            z8 = false;
        }
        if (bundle != null && c5004e4 == null && z8) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    /* JADX INFO: renamed from: m0 */
    static final boolean m26100m0(Bundle bundle, int i8) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i8);
        return true;
    }

    /* JADX INFO: renamed from: n0 */
    private final Object m26101n0(int i8, Object obj, boolean z8, boolean z9, String str) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return m26139q(obj.toString(), i8, z8);
        }
        if (!z9 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleM26118Q = m26118Q((Bundle) parcelable, null);
                if (!bundleM26118Q.isEmpty()) {
                    arrayList.add(bundleM26118Q);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: o0 */
    private final int m26102o0(String str) {
        if ("_ldl".equals(str)) {
            this.f21719a.m25422w();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.f21719a.m25422w();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.f21719a.m25422w();
            return 100;
        }
        this.f21719a.m25422w();
        return 36;
    }

    /* JADX INFO: renamed from: r0 */
    static boolean m26103r0(String str) {
        AbstractC3261n.m14637d(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* JADX INFO: renamed from: A */
    final void m26104A(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            C5140X2 c5140x2 = this.f21719a;
            c5140x2.mo25154a().m25592t().m25572c("Not putting event parameter. Invalid value type. name, type", c5140x2.m25398D().m25512b(str), simpleName);
        }
    }

    /* JADX INFO: renamed from: A0 */
    final int m26105A0(String str) {
        if (!m26147u0("event param", str)) {
            return 3;
        }
        if (!m26149v0("event param", null, null, str)) {
            return 14;
        }
        this.f21719a.m25422w();
        return !m26151w0("event param", 40, str) ? 3 : 0;
    }

    /* JADX INFO: renamed from: B */
    final void m26106B(InterfaceC5357y6 interfaceC5357y6, String str, int i8, String str2, String str3, int i9) {
        Bundle bundle = new Bundle();
        m26100m0(bundle, i8);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i8 == 6 || i8 == 7 || i8 == 2) {
            bundle.putLong("_el", i9);
        }
        interfaceC5357y6.mo25430a(str, "_err", bundle);
    }

    /* JADX INFO: renamed from: B0 */
    final boolean m26107B0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    /* JADX INFO: renamed from: C0 */
    final boolean m26108C0(String str, String str2, int i8, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i8) {
                this.f21719a.mo25154a().m25592t().m25573d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: D0 */
    final void m26109D0(String str, String str2, String str3, Bundle bundle, List list, boolean z8) {
        int iM26157z0;
        String str4;
        int iM26141r;
        list = list;
        if (bundle == null) {
            return;
        }
        C5140X2 c5140x2 = this.f21719a;
        int i8 = true != c5140x2.m25422w().f21719a.m25397C().m26122V(231100000, true) ? 0 : 35;
        int i9 = 0;
        boolean z9 = false;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str5)) {
                iM26157z0 = !z8 ? m26157z0(str5) : 0;
                if (iM26157z0 == 0) {
                    iM26157z0 = m26105A0(str5);
                }
            } else {
                iM26157z0 = 0;
            }
            if (iM26157z0 != 0) {
                m26152x(bundle, iM26157z0, str5, iM26157z0 == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (m26107B0(bundle.get(str5))) {
                    c5140x2.mo25154a().m25592t().m25573d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    iM26141r = 22;
                    str4 = null;
                } else {
                    str4 = null;
                    iM26141r = m26141r(str, str2, str5, bundle.get(str5), bundle, list, z8, false);
                }
                if (iM26141r != 0 && !"_ev".equals(str5)) {
                    m26152x(bundle, iM26141r, str5, bundle.get(str5));
                    bundle.remove(str5);
                } else if (m26103r0(str5) && !m26095O(str5, AbstractC6666x.f29348d)) {
                    i9++;
                    if (!m26122V(231100000, true)) {
                        c5140x2.mo25154a().m25589q().m25572c("Item array not supported on client's version of Google Play Services (Android Only)", c5140x2.m25398D().m25511a(str2), c5140x2.m25398D().m25515e(bundle));
                        m26100m0(bundle, 23);
                        bundle.remove(str5);
                    } else if (i9 > i8) {
                        if (!c5140x2.m25422w().m25536H(str4, AbstractC5185d2.f22318f1) || !z9) {
                            C5273o2 c5273o2M25589q = c5140x2.mo25154a().m25589q();
                            StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 55);
                            sb.append("Item can't contain more than ");
                            sb.append(i8);
                            sb.append(" item-scoped custom params");
                            c5273o2M25589q.m25572c(sb.toString(), c5140x2.m25398D().m25511a(str2), c5140x2.m25398D().m25515e(bundle));
                        }
                        m26100m0(bundle, 28);
                        bundle.remove(str5);
                        z9 = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    final boolean m26110G() {
        mo25160h();
        return m26113J() == 1;
    }

    /* JADX INFO: renamed from: H */
    final AbstractC1776a m26111H() {
        if (this.f22932f == null) {
            this.f22932f = AbstractC1776a.m8456a(this.f21719a.mo25157e());
        }
        return this.f22932f;
    }

    /* JADX INFO: renamed from: I */
    final int m26112I() {
        if (Build.VERSION.SDK_INT < 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
            return 0;
        }
        return SdkExtensions.getExtensionVersion(1000000);
    }

    /* JADX INFO: renamed from: J */
    final long m26113J() {
        long j8;
        mo25160h();
        if (!m26115L(this.f21719a.m25406L().m25490q())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j8 = 4;
        } else if (SdkExtensions.getExtensionVersion(30) < 4) {
            j8 = 8;
        } else {
            C5140X2 c5140x2 = this.f21719a;
            int iM26112I = m26112I();
            c5140x2.m25422w();
            j8 = iM26112I < ((Integer) AbstractC5185d2.f22338m0.m25442b(null)).intValue() ? 16L : 0L;
        }
        if (!m26116M("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j8 |= 2;
        }
        if (j8 == 0 && !m26114K()) {
            j8 = 64;
        }
        if (j8 == 0) {
            return 1L;
        }
        return j8;
    }

    /* JADX INFO: renamed from: K */
    final boolean m26114K() {
        Object e9;
        Integer num;
        if (this.f22933g == null) {
            AbstractC1776a abstractC1776aM26111H = m26111H();
            boolean z8 = false;
            if (abstractC1776aM26111H == null) {
                return false;
            }
            try {
                num = (Integer) abstractC1776aM26111H.mo8457b().get(10000L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z8 = true;
                        }
                    } catch (InterruptedException e10) {
                        e9 = e10;
                        this.f21719a.mo25154a().m25590r().m25571b("Measurement manager api exception", e9);
                        this.f22933g = Boolean.FALSE;
                    } catch (CancellationException e11) {
                        e9 = e11;
                        this.f21719a.mo25154a().m25590r().m25571b("Measurement manager api exception", e9);
                        this.f22933g = Boolean.FALSE;
                    } catch (ExecutionException e12) {
                        e9 = e12;
                        this.f21719a.mo25154a().m25590r().m25571b("Measurement manager api exception", e9);
                        this.f22933g = Boolean.FALSE;
                    } catch (TimeoutException e13) {
                        e9 = e13;
                        this.f21719a.mo25154a().m25590r().m25571b("Measurement manager api exception", e9);
                        this.f22933g = Boolean.FALSE;
                    }
                }
                this.f22933g = Boolean.valueOf(z8);
            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e14) {
                e9 = e14;
                num = null;
            }
            this.f21719a.mo25154a().m25595w().m25571b("Measurement manager api status result", num);
        }
        return this.f22933g.booleanValue();
    }

    /* JADX INFO: renamed from: L */
    final boolean m26115L(String str) {
        String str2 = (String) AbstractC5185d2.f22350s0.m25442b(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    /* JADX INFO: renamed from: M */
    final boolean m26116M(String str) {
        mo25160h();
        C5140X2 c5140x2 = this.f21719a;
        if (C5986e.m30038a(c5140x2.mo25157e()).m30032a(str) == 0) {
            return true;
        }
        c5140x2.mo25154a().m25594v().m25571b("Permission not granted", str);
        return false;
    }

    /* JADX INFO: renamed from: P */
    final boolean m26117P(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C5140X2 c5140x2 = this.f21719a;
        String strM25547i = c5140x2.m25422w().m25547i();
        c5140x2.mo25156c();
        return strM25547i.equals(str);
    }

    /* JADX INFO: renamed from: Q */
    final Bundle m26118Q(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object objM26142s = m26142s(str2, bundle.get(str2));
                if (objM26142s == null) {
                    C5140X2 c5140x2 = this.f21719a;
                    c5140x2.mo25154a().m25592t().m25571b("Param value can't be null", c5140x2.m25398D().m25512b(str2));
                } else {
                    m26104A(bundle2, str2, objM26142s);
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: R */
    final C5015G m26119R(String str, String str2, Bundle bundle, String str3, long j8, boolean z8, boolean z9) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m26153x0(str2) != 0) {
            C5140X2 c5140x2 = this.f21719a;
            c5140x2.mo25154a().m25587o().m25571b("Invalid conditional property event name", c5140x2.m25398D().m25513c(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleM26144t = m26144t(str, str2, bundle2, AbstractC4471f.m23445a("_o"), true);
        if (z8) {
            bundleM26144t = m26118Q(bundleM26144t, str);
        }
        AbstractC3261n.m14643j(bundleM26144t);
        return new C5015G(str2, new C4999E(bundleM26144t), str3, j8);
    }

    /* JADX INFO: renamed from: S */
    final boolean m26120S(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoM30035d = C5986e.m30038a(context).m30035d(str, 64);
            if (packageInfoM30035d == null || (signatureArr = packageInfoM30035d.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("Package name not found", e9);
            return true;
        } catch (CertificateException e10) {
            this.f21719a.mo25154a().m25587o().m25571b("Error obtaining certificate", e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: T */
    final byte[] m26121T(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: V */
    public final boolean m26122V(int i8, boolean z8) {
        Boolean boolM25981x = this.f21719a.m25404J().m25981x();
        if (m26123W() < i8 / DateTimeConstants.MILLIS_PER_SECOND) {
            return (boolM25981x == null || boolM25981x.booleanValue()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: W */
    public final int m26123W() {
        if (this.f22934h == null) {
            this.f22934h = Integer.valueOf(C2844k.m13370f().m13371a(this.f21719a.mo25157e()) / DateTimeConstants.MILLIS_PER_SECOND);
        }
        return this.f22934h.intValue();
    }

    /* JADX INFO: renamed from: X */
    public final int m26124X(int i8) {
        return C2844k.m13370f().mo13356h(this.f21719a.mo25157e(), 12451000);
    }

    /* JADX INFO: renamed from: Y */
    public final long m26125Y(long j8, long j9) {
        return (j8 + (j9 * 60000)) / 86400000;
    }

    /* JADX INFO: renamed from: Z */
    final void m26126Z(Bundle bundle, long j8) {
        long j9 = bundle.getLong("_et");
        if (j9 != 0) {
            this.f21719a.mo25154a().m25590r().m25571b("Params already contained engagement", Long.valueOf(j9));
        } else {
            j9 = 0;
        }
        bundle.putLong("_et", j8 + j9);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m26127a0(InterfaceC4956z0 interfaceC4956z0, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25590r().m25571b("Error returning string value to wrapper", e9);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m26128b0(InterfaceC4956z0 interfaceC4956z0, long j8) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j8);
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25590r().m25571b("Error returning long value to wrapper", e9);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m26129c0(InterfaceC4956z0 interfaceC4956z0, int i8) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i8);
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25590r().m25571b("Error returning int value to wrapper", e9);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m26130d0(InterfaceC4956z0 interfaceC4956z0, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25590r().m25571b("Error returning byte array to wrapper", e9);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m26131e0(InterfaceC4956z0 interfaceC4956z0, boolean z8) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z8);
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25590r().m25571b("Error returning boolean value to wrapper", e9);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m26132f0(InterfaceC4956z0 interfaceC4956z0, Bundle bundle) {
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25590r().m25571b("Error returning bundle value to wrapper", e9);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m26133g0(InterfaceC4956z0 interfaceC4956z0, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25590r().m25571b("Error returning bundle list to wrapper", e9);
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4979B3
    /* JADX INFO: renamed from: i */
    protected final boolean mo25148i() {
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public final URL m26134i0(long j8, String str, String str2, long j9, String str3) {
        try {
            AbstractC3261n.m14637d(str2);
            AbstractC3261n.m14637d(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 133005L, Integer.valueOf(m26123W())), str2, str, Long.valueOf(j9));
            if (str.equals(this.f21719a.m25422w().m25548j())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    strConcat = strConcat.concat("&");
                }
                strConcat = strConcat.concat(str3);
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException e9) {
            e = e9;
            this.f21719a.mo25154a().m25587o().m25571b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e10) {
            e = e10;
            this.f21719a.mo25154a().m25587o().m25571b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4979B3
    /* JADX INFO: renamed from: j */
    protected final void mo25169j() {
        mo25160h();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                this.f21719a.mo25154a().m25590r().m25570a("Utils falling back to Random for random id");
            }
        }
        this.f22930d.set(jNextLong);
    }

    /* JADX INFO: renamed from: l0 */
    final String m26135l0() {
        byte[] bArr = new byte[16];
        m26140q0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX INFO: renamed from: o */
    final boolean m26136o(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f21719a.mo25154a().m25589q().m25570a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        AbstractC3261n.m14643j(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        this.f21719a.mo25154a().m25589q().m25571b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C5289q2.m25582x(str));
        return false;
    }

    /* JADX INFO: renamed from: p */
    final boolean m26137p(String str, String str2) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            AbstractC3261n.m14643j(str);
            if (!str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p0 */
    public final long m26138p0() {
        long andIncrement;
        long j8;
        AtomicLong atomicLong = this.f22930d;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f22930d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long jNextLong = new Random(System.nanoTime() ^ this.f21719a.mo25158f().mo23442a()).nextLong();
            int i8 = this.f22931e + 1;
            this.f22931e = i8;
            j8 = jNextLong + ((long) i8);
        }
        return j8;
    }

    /* JADX INFO: renamed from: q */
    public final String m26139q(String str, int i8, boolean z8) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i8) {
            return str;
        }
        if (z8) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i8))).concat("...");
        }
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    final SecureRandom m26140q0() {
        mo25160h();
        if (this.f22929c == null) {
            this.f22929c = new SecureRandom();
        }
        return this.f22929c;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX INFO: renamed from: r */
    final int m26141r(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z8, boolean z9) {
        int i8;
        int size;
        mo25160h();
        if (!m26107B0(obj)) {
            i8 = 0;
        } else {
            if (!z9) {
                return 21;
            }
            if (!m26095O(str3, AbstractC6666x.f29347c)) {
                return 20;
            }
            C5340w5 c5340w5M25404J = this.f21719a.m25404J();
            c5340w5M25404J.mo25160h();
            c5340w5M25404J.m25484j();
            if (c5340w5M25404J.m25982y() && c5340w5M25404J.f21719a.m25397C().m26123W() < 200900) {
                return 25;
            }
            C5140X2 c5140x2 = this.f21719a;
            c5140x2.m25422w();
            boolean z10 = obj instanceof Parcelable[];
            if (z10) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i8 = 0;
            }
            if (size > 200) {
                c5140x2.mo25154a().m25592t().m25573d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                c5140x2.m25422w();
                if (z10) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, 200));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, 200)));
                    }
                }
                i8 = 17;
            } else {
                i8 = 0;
            }
        }
        if (!m26108C0("param", str3, (m26094N(str2) || m26094N(str3)) ? this.f21719a.m25422w().m25557y(null, false) : this.f21719a.m25422w().m25556x(null, false), obj)) {
            if (!z9) {
                return 4;
            }
            if (obj instanceof Bundle) {
                m26109D0(str, str2, str3, (Bundle) obj, list, z8);
                return i8;
            }
            if (obj instanceof Parcelable[]) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        this.f21719a.mo25154a().m25592t().m25572c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                        return 4;
                    }
                    m26109D0(str, str2, str3, (Bundle) parcelable, list, z8);
                }
            } else {
                if (!(obj instanceof ArrayList)) {
                    return 4;
                }
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    Object obj2 = arrayList2.get(i9);
                    if (!(obj2 instanceof Bundle)) {
                        this.f21719a.mo25154a().m25592t().m25572c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str3);
                        return 4;
                    }
                    m26109D0(str, str2, str3, (Bundle) obj2, list, z8);
                }
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: s */
    final Object m26142s(String str, Object obj) {
        if ("_ev".equals(str)) {
            return m26101n0(this.f21719a.m25422w().m25557y(null, false), obj, true, true, null);
        }
        return m26101n0(m26094N(str) ? this.f21719a.m25422w().m25557y(null, false) : this.f21719a.m25422w().m25556x(null, false), obj, false, true, null);
    }

    /* JADX INFO: renamed from: s0 */
    final Bundle m26143s0(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
                queryParameter5 = uri.getQueryParameter("gbraid");
                queryParameter6 = uri.getQueryParameter("utm_id");
                queryParameter7 = uri.getQueryParameter("dclid");
                queryParameter8 = uri.getQueryParameter("srsltid");
                queryParameter9 = uri.getQueryParameter("sfmc_id");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
                queryParameter5 = null;
                queryParameter6 = null;
                queryParameter7 = null;
                queryParameter8 = null;
                queryParameter9 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6) && TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8) && TextUtils.isEmpty(queryParameter9)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("campaign", queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("source", queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("medium", queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("gbraid", queryParameter5);
            }
            String queryParameter10 = uri.getQueryParameter("gad_source");
            if (!TextUtils.isEmpty(queryParameter10)) {
                bundle.putString("gad_source", queryParameter10);
            }
            String queryParameter11 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter11)) {
                bundle.putString("term", queryParameter11);
            }
            String queryParameter12 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter12)) {
                bundle.putString("content", queryParameter12);
            }
            String queryParameter13 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter13)) {
                bundle.putString("aclid", queryParameter13);
            }
            String queryParameter14 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter14)) {
                bundle.putString("cp1", queryParameter14);
            }
            String queryParameter15 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter15)) {
                bundle.putString("anid", queryParameter15);
            }
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("campaign_id", queryParameter6);
            }
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("dclid", queryParameter7);
            }
            String queryParameter16 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter16)) {
                bundle.putString("source_platform", queryParameter16);
            }
            String queryParameter17 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter17)) {
                bundle.putString("creative_format", queryParameter17);
            }
            String queryParameter18 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter18)) {
                bundle.putString("marketing_tactic", queryParameter18);
            }
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("srsltid", queryParameter8);
            }
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("sfmc_id", queryParameter9);
            }
            for (String str : uri.getQueryParameterNames()) {
                if (str.startsWith("gad_")) {
                    String queryParameter19 = uri.getQueryParameter(str);
                    if (!TextUtils.isEmpty(queryParameter19)) {
                        bundle.putString(str, queryParameter19);
                    }
                }
            }
            return bundle;
        } catch (UnsupportedOperationException e9) {
            this.f21719a.mo25154a().m25590r().m25571b("Install referrer url isn't a hierarchical URI", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    final Bundle m26144t(String str, String str2, Bundle bundle, List list, boolean z8) {
        int iM26157z0;
        boolean zM26095O = m26095O(str2, AbstractC6665w.f29344d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        C5140X2 c5140x2 = this.f21719a;
        int iM25554v = c5140x2.m25422w().m25554v();
        int i8 = 0;
        boolean z9 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list == 0 || !list.contains(str3)) {
                iM26157z0 = !z8 ? m26157z0(str3) : 0;
                if (iM26157z0 == 0) {
                    iM26157z0 = m26105A0(str3);
                }
            } else {
                iM26157z0 = 0;
            }
            if (iM26157z0 != 0) {
                m26152x(bundle2, iM26157z0, str3, iM26157z0 == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int iM26141r = m26141r(str, str2, str3, bundle.get(str3), bundle2, list, z8, zM26095O);
                if (iM26141r == 17) {
                    m26152x(bundle2, 17, str3, Boolean.FALSE);
                } else if (iM26141r != 0 && !"_ev".equals(str3)) {
                    m26152x(bundle2, iM26141r, iM26141r == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (m26103r0(str3) && (i8 = i8 + 1) > iM25554v) {
                    if (!c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22318f1) || !z9) {
                        StringBuilder sb = new StringBuilder(String.valueOf(iM25554v).length() + 37);
                        sb.append("Event can't contain more than ");
                        sb.append(iM25554v);
                        sb.append(" params");
                        c5140x2.mo25154a().m25589q().m25572c(sb.toString(), c5140x2.m25398D().m25511a(str2), c5140x2.m25398D().m25515e(bundle));
                    }
                    m26100m0(bundle2, 5);
                    bundle2.remove(str3);
                    z9 = true;
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: t0 */
    final boolean m26145t0(String str, String str2) {
        if (str2 == null) {
            this.f21719a.mo25154a().m25589q().m25571b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f21719a.mo25154a().m25589q().m25571b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            this.f21719a.mo25154a().m25589q().m25572c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f21719a.mo25154a().m25589q().m25572c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    final void m26146u(C5297r2 c5297r2, int i8) {
        Bundle bundle = c5297r2.f22681d;
        int i9 = 0;
        boolean z8 = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (m26103r0(str) && (i9 = i9 + 1) > i8) {
                C5140X2 c5140x2 = this.f21719a;
                if (!c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22318f1) || !z8) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 37);
                    sb.append("Event can't contain more than ");
                    sb.append(i8);
                    sb.append(" params");
                    c5140x2.mo25154a().m25589q().m25572c(sb.toString(), c5140x2.m25398D().m25511a(c5297r2.f22678a), c5140x2.m25398D().m25515e(bundle));
                    m26100m0(bundle, 5);
                }
                bundle.remove(str);
                z8 = true;
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    final boolean m26147u0(String str, String str2) {
        if (str2 == null) {
            this.f21719a.mo25154a().m25589q().m25571b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f21719a.mo25154a().m25589q().m25571b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                this.f21719a.mo25154a().m25589q().m25572c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.f21719a.mo25154a().m25589q().m25572c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    final void m26148v(Parcelable[] parcelableArr, int i8) {
        AbstractC3261n.m14643j(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i9 = 0;
            boolean z8 = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (m26103r0(str) && !m26095O(str, AbstractC6666x.f29348d) && (i9 = i9 + 1) > i8) {
                    C5140X2 c5140x2 = this.f21719a;
                    if (!c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22318f1) || !z8) {
                        C5273o2 c5273o2M25589q = c5140x2.mo25154a().m25589q();
                        StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 60);
                        sb.append("Param can't contain more than ");
                        sb.append(i8);
                        sb.append(" item-scoped custom parameters");
                        c5273o2M25589q.m25572c(sb.toString(), c5140x2.m25398D().m25512b(str), c5140x2.m25398D().m25515e(bundle));
                    }
                    m26100m0(bundle, 28);
                    bundle.remove(str);
                    z8 = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    final boolean m26149v0(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f21719a.mo25154a().m25589q().m25571b("Name is required and can't be null. Type", str);
            return false;
        }
        AbstractC3261n.m14643j(str2);
        String[] strArr3 = f22926i;
        for (int i8 = 0; i8 < 3; i8++) {
            if (str2.startsWith(strArr3[i8])) {
                this.f21719a.mo25154a().m25589q().m25572c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !m26095O(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && m26095O(str2, strArr2)) {
            return true;
        }
        this.f21719a.mo25154a().m25589q().m25572c("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* JADX INFO: renamed from: w */
    final void m26150w(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.f21719a.m25397C().m26104A(bundle, str, bundle2.get(str));
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    final boolean m26151w0(String str, int i8, String str2) {
        if (str2 == null) {
            this.f21719a.mo25154a().m25589q().m25571b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i8) {
            return true;
        }
        this.f21719a.mo25154a().m25589q().m25573d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i8), str2);
        return false;
    }

    /* JADX INFO: renamed from: x */
    final void m26152x(Bundle bundle, int i8, String str, Object obj) {
        if (m26100m0(bundle, i8)) {
            this.f21719a.m25422w();
            bundle.putString("_ev", m26139q(str, 40, true));
            if (obj != null) {
                AbstractC3261n.m14643j(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    final int m26153x0(String str) {
        if (!m26147u0("event", str)) {
            return 2;
        }
        if (!m26149v0("event", AbstractC6665w.f29341a, AbstractC6665w.f29342b, str)) {
            return 13;
        }
        this.f21719a.m25422w();
        return !m26151w0("event", 40, str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: y */
    final int m26154y(String str, Object obj) {
        return "_ldl".equals(str) ? m26108C0("user property referrer", str, m26102o0(str), obj) : m26108C0("user property", str, m26102o0(str), obj) ? 0 : 7;
    }

    /* JADX INFO: renamed from: y0 */
    final int m26155y0(String str) {
        if (!m26147u0("user property", str)) {
            return 6;
        }
        if (!m26149v0("user property", AbstractC6667y.f29349a, null, str)) {
            return 15;
        }
        this.f21719a.m25422w();
        return !m26151w0("user property", 24, str) ? 6 : 0;
    }

    /* JADX INFO: renamed from: z */
    final Object m26156z(String str, Object obj) {
        return "_ldl".equals(str) ? m26101n0(m26102o0(str), obj, true, false, null) : m26101n0(m26102o0(str), obj, false, false, null);
    }

    /* JADX INFO: renamed from: z0 */
    final int m26157z0(String str) {
        if (!m26145t0("event param", str)) {
            return 3;
        }
        if (!m26149v0("event param", null, null, str)) {
            return 14;
        }
        this.f21719a.m25422w();
        return !m26151w0("event param", 40, str) ? 3 : 0;
    }
}
