package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.joda.time.DateTimeConstants;
import p058G3.C0702b;
import p067H3.AbstractC0928a;
import p067H3.AbstractC0941n;
import p067H3.AbstractC0942o;
import p067H3.AbstractC0943p;
import p067H3.AbstractC0944q;
import p067H3.AbstractC0945r;
import p067H3.AbstractC0946s;
import p067H3.AbstractC0947t;
import p067H3.AbstractC0948u;
import p067H3.AbstractC0949v;
import p067H3.AbstractC0950w;
import p067H3.EnumC0951x;
import p076I3.AbstractC1122i;
import p076I3.C1121h;
import p085J3.AbstractC1293f;
import p085J3.AbstractC1294g;
import p085J3.InterfaceC1300m;
import p112M3.AbstractC1604a;
import p121N3.AbstractC1749b;
import p121N3.InterfaceC1748a;
import p121N3.InterfaceC1750c;
import p166S3.InterfaceC2331a;
import p377o5.C6791b;
import p377o5.InterfaceC6790a;

/* JADX INFO: renamed from: com.google.android.datatransport.cct.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4461d implements InterfaceC1300m {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6790a f20836a;

    /* JADX INFO: renamed from: b */
    private final ConnectivityManager f20837b;

    /* JADX INFO: renamed from: c */
    private final Context f20838c;

    /* JADX INFO: renamed from: d */
    final URL f20839d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2331a f20840e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2331a f20841f;

    /* JADX INFO: renamed from: g */
    private final int f20842g;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        final URL f20843a;

        /* JADX INFO: renamed from: b */
        final AbstractC0941n f20844b;

        /* JADX INFO: renamed from: c */
        final String f20845c;

        a(URL url, AbstractC0941n abstractC0941n, String str) {
            this.f20843a = url;
            this.f20844b = abstractC0941n;
            this.f20845c = str;
        }

        /* JADX INFO: renamed from: a */
        a m23414a(URL url) {
            return new a(url, this.f20844b, this.f20845c);
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: a */
        final int f20846a;

        /* JADX INFO: renamed from: b */
        final URL f20847b;

        /* JADX INFO: renamed from: c */
        final long f20848c;

        b(int i8, URL url, long j8) {
            this.f20846a = i8;
            this.f20847b = url;
            this.f20848c = j8;
        }
    }

    C4461d(Context context, InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2, int i8) {
        this.f20836a = AbstractC0941n.m4147b();
        this.f20838c = context;
        this.f20837b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f20839d = m23413n(C4458a.f20827c);
        this.f20840e = interfaceC2331a2;
        this.f20841f = interfaceC2331a;
        this.f20842g = i8;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ a m23403d(a aVar, b bVar) {
        URL url = bVar.f20847b;
        if (url == null) {
            return null;
        }
        AbstractC1604a.m7514b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.m23414a(bVar.f20847b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public b m23404e(a aVar) throws IOException {
        AbstractC1604a.m7518f("CctTransportBackend", "Making request to: %s", aVar.f20843a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f20843a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f20842g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f20845c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f20836a.mo32480a(aVar.f20844b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    AbstractC1604a.m7518f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    AbstractC1604a.m7514b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    AbstractC1604a.m7514b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM23412m = m23412m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, AbstractC0949v.m4160b(new BufferedReader(new InputStreamReader(inputStreamM23412m))).mo4140c());
                            if (inputStreamM23412m != null) {
                                inputStreamM23412m.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th) {
                            if (inputStreamM23412m != null) {
                                try {
                                    inputStreamM23412m.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        } catch (ConnectException e9) {
            e = e9;
            AbstractC1604a.m7516d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e10) {
            e = e10;
            AbstractC1604a.m7516d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e11) {
            e = e11;
            AbstractC1604a.m7516d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (C6791b e12) {
            e = e12;
            AbstractC1604a.m7516d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m23405f(Context context) {
        String simOperator = m23410k(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    /* JADX INFO: renamed from: g */
    private static int m23406g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return AbstractC0950w.b.UNKNOWN_MOBILE_SUBTYPE.m4163f();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return AbstractC0950w.b.COMBINED.m4163f();
        }
        if (AbstractC0950w.b.m4162b(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    private static int m23407h(NetworkInfo networkInfo) {
        return networkInfo == null ? AbstractC0950w.c.NONE.m4165f() : networkInfo.getType();
    }

    /* JADX INFO: renamed from: i */
    private static int m23408i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e9) {
            AbstractC1604a.m7516d("CctTransportBackend", "Unable to find version code for package", e9);
            return -1;
        }
    }

    /* JADX INFO: renamed from: j */
    private AbstractC0941n m23409j(AbstractC1293f abstractC1293f) {
        AbstractC0947t.a aVarM4155l;
        HashMap map = new HashMap();
        for (AbstractC1122i abstractC1122i : abstractC1293f.mo5553b()) {
            String strMo5006n = abstractC1122i.mo5006n();
            if (map.containsKey(strMo5006n)) {
                ((List) map.get(strMo5006n)).add(abstractC1122i);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC1122i);
                map.put(strMo5006n, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            AbstractC1122i abstractC1122i2 = (AbstractC1122i) ((List) entry.getValue()).get(0);
            AbstractC0948u.a aVarMo4133b = AbstractC0948u.m4156a().mo4137f(EnumC0951x.DEFAULT).mo4138g(this.f20841f.mo10864a()).mo4139h(this.f20840e.mo10864a()).mo4133b(AbstractC0942o.m4148a().mo4089c(AbstractC0942o.b.ANDROID_FIREBASE).mo4088b(AbstractC0928a.m4048a().mo4073m(Integer.valueOf(abstractC1122i2.m5049i("sdk-version"))).mo4070j(abstractC1122i2.m5048b("model")).mo4066f(abstractC1122i2.m5048b("hardware")).mo4064d(abstractC1122i2.m5048b("device")).mo4072l(abstractC1122i2.m5048b("product")).mo4071k(abstractC1122i2.m5048b("os-uild")).mo4068h(abstractC1122i2.m5048b("manufacturer")).mo4065e(abstractC1122i2.m5048b("fingerprint")).mo4063c(abstractC1122i2.m5048b("country")).mo4067g(abstractC1122i2.m5048b("locale")).mo4069i(abstractC1122i2.m5048b("mcc_mnc")).mo4062b(abstractC1122i2.m5048b("application_build")).mo4061a()).mo4087a());
            try {
                aVarMo4133b.m4157i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarMo4133b.m4158j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (AbstractC1122i abstractC1122i3 : (List) entry.getValue()) {
                C1121h c1121hMo5000e = abstractC1122i3.mo5000e();
                C0702b c0702bM5046b = c1121hMo5000e.m5046b();
                if (c0702bM5046b.equals(C0702b.m3170b("proto"))) {
                    aVarM4155l = AbstractC0947t.m4155l(c1121hMo5000e.m5045a());
                } else if (c0702bM5046b.equals(C0702b.m3170b("json"))) {
                    aVarM4155l = AbstractC0947t.m4154k(new String(c1121hMo5000e.m5045a(), Charset.forName("UTF-8")));
                } else {
                    AbstractC1604a.m7519g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", c0702bM5046b);
                }
                aVarM4155l.mo4118d(abstractC1122i3.mo5001f()).mo4119e(abstractC1122i3.mo5007o()).mo4124j(abstractC1122i3.m5050j("tz-offset")).mo4121g(AbstractC0950w.m4161a().mo4145c(AbstractC0950w.c.m4164b(abstractC1122i3.m5049i("net-type"))).mo4144b(AbstractC0950w.b.m4162b(abstractC1122i3.m5049i("mobile-subtype"))).mo4143a());
                if (abstractC1122i3.mo4999d() != null) {
                    aVarM4155l.mo4117c(abstractC1122i3.mo4999d());
                }
                if (abstractC1122i3.mo5004l() != null) {
                    aVarM4155l.mo4116b(AbstractC0943p.m4149a().mo4093b(AbstractC0946s.m4152a().mo4105b(AbstractC0945r.m4151a().mo4102b(abstractC1122i3.mo5004l()).mo4101a()).mo4104a()).mo4094c(AbstractC0943p.b.EVENT_OVERRIDE).mo4092a());
                }
                if (abstractC1122i3.mo5002g() != null || abstractC1122i3.mo5003h() != null) {
                    AbstractC0944q.a aVarM4150a = AbstractC0944q.m4150a();
                    if (abstractC1122i3.mo5002g() != null) {
                        aVarM4150a.mo4098b(abstractC1122i3.mo5002g());
                    }
                    if (abstractC1122i3.mo5003h() != null) {
                        aVarM4150a.mo4099c(abstractC1122i3.mo5003h());
                    }
                    aVarM4155l.mo4120f(aVarM4150a.mo4097a());
                }
                arrayList3.add(aVarM4155l.mo4115a());
            }
            aVarMo4133b.mo4134c(arrayList3);
            arrayList2.add(aVarMo4133b.mo4132a());
        }
        return AbstractC0941n.m4146a(arrayList2);
    }

    /* JADX INFO: renamed from: k */
    private static TelephonyManager m23410k(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: l */
    static long m23411l() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / DateTimeConstants.MILLIS_PER_SECOND;
    }

    /* JADX INFO: renamed from: m */
    private static InputStream m23412m(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* JADX INFO: renamed from: n */
    private static URL m23413n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e9) {
            throw new IllegalArgumentException("Invalid url: " + str, e9);
        }
    }

    @Override // p085J3.InterfaceC1300m
    /* JADX INFO: renamed from: a */
    public AbstractC1294g mo5582a(AbstractC1293f abstractC1293f) {
        AbstractC0941n abstractC0941nM23409j = m23409j(abstractC1293f);
        URL urlM23413n = this.f20839d;
        String strM23400d = null;
        if (abstractC1293f.mo5554c() != null) {
            try {
                C4458a c4458aM23398c = C4458a.m23398c(abstractC1293f.mo5554c());
                strM23400d = c4458aM23398c.m23400d() != null ? c4458aM23398c.m23400d() : null;
                if (c4458aM23398c.m23401e() != null) {
                    urlM23413n = m23413n(c4458aM23398c.m23401e());
                }
            } catch (IllegalArgumentException unused) {
                return AbstractC1294g.m5566a();
            }
        }
        try {
            b bVar = (b) AbstractC1749b.m8352a(5, new a(urlM23413n, abstractC0941nM23409j, strM23400d), new InterfaceC1748a() { // from class: com.google.android.datatransport.cct.b
                @Override // p121N3.InterfaceC1748a
                public final Object apply(Object obj) {
                    return this.f20835a.m23404e((C4461d.a) obj);
                }
            }, new InterfaceC1750c() { // from class: com.google.android.datatransport.cct.c
                @Override // p121N3.InterfaceC1750c
                /* JADX INFO: renamed from: a */
                public final Object mo8353a(Object obj, Object obj2) {
                    return C4461d.m23403d((C4461d.a) obj, (C4461d.b) obj2);
                }
            });
            int i8 = bVar.f20846a;
            if (i8 == 200) {
                return AbstractC1294g.m5568e(bVar.f20848c);
            }
            if (i8 < 500 && i8 != 404) {
                return i8 == 400 ? AbstractC1294g.m5567d() : AbstractC1294g.m5566a();
            }
            return AbstractC1294g.m5569f();
        } catch (IOException e9) {
            AbstractC1604a.m7516d("CctTransportBackend", "Could not make request to the backend", e9);
            return AbstractC1294g.m5569f();
        }
    }

    @Override // p085J3.InterfaceC1300m
    /* JADX INFO: renamed from: b */
    public AbstractC1122i mo5583b(AbstractC1122i abstractC1122i) {
        NetworkInfo activeNetworkInfo = this.f20837b.getActiveNetworkInfo();
        return abstractC1122i.m5052p().m5053a("sdk-version", Build.VERSION.SDK_INT).m5055c("model", Build.MODEL).m5055c("hardware", Build.HARDWARE).m5055c("device", Build.DEVICE).m5055c("product", Build.PRODUCT).m5055c("os-uild", Build.ID).m5055c("manufacturer", Build.MANUFACTURER).m5055c("fingerprint", Build.FINGERPRINT).m5054b("tz-offset", m23411l()).m5053a("net-type", m23407h(activeNetworkInfo)).m5053a("mobile-subtype", m23406g(activeNetworkInfo)).m5055c("country", Locale.getDefault().getCountry()).m5055c("locale", Locale.getDefault().getLanguage()).m5055c("mcc_mnc", m23405f(this.f20838c)).m5055c("application_build", Integer.toString(m23408i(this.f20838c))).mo5008d();
    }

    C4461d(Context context, InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2) {
        this(context, interfaceC2331a, interfaceC2331a2, 130000);
    }
}
