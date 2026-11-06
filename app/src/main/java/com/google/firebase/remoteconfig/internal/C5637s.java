package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.util.AbstractC4466a;
import com.google.android.gms.common.util.AbstractC4475j;
import com.google.android.gms.common.util.C4473h;
import com.google.android.gms.common.util.InterfaceC4470e;
import com.google.firebase.installations.AbstractC5613g;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p015B5.AbstractC0188b;
import p015B5.C0195i;
import p015B5.C0196j;
import p015B5.C0198l;
import p015B5.InterfaceC0189c;
import p149Q4.C2178f;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p386p4.InterfaceC6886c;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5637s {

    /* JADX INFO: renamed from: t */
    static final int[] f24424t = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: u */
    private static final Pattern f24425u = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* JADX INFO: renamed from: a */
    private final Set f24426a;

    /* JADX INFO: renamed from: c */
    private int f24428c;

    /* JADX INFO: renamed from: f */
    private HttpURLConnection f24431f;

    /* JADX INFO: renamed from: g */
    private C5620b f24432g;

    /* JADX INFO: renamed from: i */
    private final ScheduledExecutorService f24434i;

    /* JADX INFO: renamed from: j */
    private final C5631m f24435j;

    /* JADX INFO: renamed from: k */
    private final C2178f f24436k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC7497e f24437l;

    /* JADX INFO: renamed from: m */
    C5624f f24438m;

    /* JADX INFO: renamed from: n */
    private final Context f24439n;

    /* JADX INFO: renamed from: o */
    private final String f24440o;

    /* JADX INFO: renamed from: r */
    private final C5638t f24443r;

    /* JADX INFO: renamed from: h */
    private final int f24433h = 8;

    /* JADX INFO: renamed from: b */
    private boolean f24427b = false;

    /* JADX INFO: renamed from: p */
    private final Random f24441p = new Random();

    /* JADX INFO: renamed from: q */
    private final InterfaceC4470e f24442q = C4473h.m23448d();

    /* JADX INFO: renamed from: d */
    private boolean f24429d = false;

    /* JADX INFO: renamed from: e */
    private boolean f24430e = false;

    /* JADX INFO: renamed from: s */
    private final Object f24444s = new Object();

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5637s.this.m28051e();
        }
    }

    public C5637s(C2178f c2178f, InterfaceC7497e interfaceC7497e, C5631m c5631m, C5624f c5624f, Context context, String str, Set set, C5638t c5638t, ScheduledExecutorService scheduledExecutorService) {
        this.f24426a = set;
        this.f24434i = scheduledExecutorService;
        this.f24428c = Math.max(8 - c5638t.m28063h().m28078b(), 1);
        this.f24436k = c2178f;
        this.f24435j = c5631m;
        this.f24437l = interfaceC7497e;
        this.f24438m = c5624f;
        this.f24439n = context;
        this.f24440o = str;
        this.f24443r = c5638t;
    }

    /* JADX INFO: renamed from: D */
    private void m28026D(Date date) {
        int iM28078b = this.f24443r.m28063h().m28078b() + 1;
        this.f24443r.m28071p(iM28078b, new Date(date.getTime() + m28038o(iM28078b)));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:9:0x0030, B:47:0x00be, B:49:0x00c2, B:50:0x00c6), top: B:88:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:9:0x0030, B:47:0x00be, B:49:0x00c2, B:50:0x00c6), top: B:88:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AbstractC6895l m28027a(C5637s c5637s, AbstractC6895l abstractC6895l, AbstractC6895l abstractC6895l2) throws Throwable {
        InputStream errorStream;
        Integer numValueOf;
        Throwable th;
        InputStream inputStream;
        boolean z8;
        C0198l c0198l;
        c5637s.getClass();
        try {
            if (!abstractC6895l.mo32770m()) {
                throw new IOException(abstractC6895l.mo32766i());
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) abstractC6895l.mo32767j();
            c5637s.f24431f = httpURLConnection;
            inputStream = httpURLConnection.getInputStream();
            try {
                errorStream = c5637s.f24431f.getErrorStream();
                try {
                    int responseCode = c5637s.f24431f.getResponseCode();
                    numValueOf = Integer.valueOf(responseCode);
                    if (responseCode == 200) {
                        try {
                            try {
                                c5637s.m28045v();
                                c5637s.f24443r.m28065j();
                                C5620b c5620bM28049B = c5637s.m28049B(c5637s.f24431f);
                                c5637s.f24432g = c5620bM28049B;
                                c5620bM28049B.m27951h();
                            } catch (IOException e9) {
                                e = e9;
                                if (c5637s.f24430e) {
                                    c5637s.m28045v();
                                } else {
                                    Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                                }
                                c5637s.m28052i(inputStream, errorStream);
                                c5637s.m28047y(false);
                                if (c5637s.f24430e && (numValueOf == 0 || c5637s.m28041r(numValueOf.intValue()))) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    c5637s.m28026D(new Date(c5637s.f24442q.mo23442a()));
                                }
                                if (!z8 || numValueOf.intValue() == 200) {
                                    c5637s.m28054w();
                                } else {
                                    String strM28043t = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                                    if (numValueOf.intValue() == 403) {
                                        strM28043t = c5637s.m28043t(c5637s.f24431f.getErrorStream());
                                    }
                                    c0198l = new C0198l(numValueOf.intValue(), strM28043t, C0196j.a.CONFIG_UPDATE_STREAM_ERROR);
                                }
                                c5637s.f24431f = null;
                                c5637s.f24432g = null;
                                return AbstractC6898o.m32791e(null);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c5637s.m28052i(inputStream, errorStream);
                            c5637s.m28047y(false);
                            boolean z9 = !c5637s.f24430e && (numValueOf == 0 || c5637s.m28041r(numValueOf.intValue()));
                            if (z9) {
                                c5637s.m28026D(new Date(c5637s.f24442q.mo23442a()));
                            }
                            if (z9 || numValueOf.intValue() == 200) {
                                c5637s.m28054w();
                            } else {
                                String strM28043t2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                                if (numValueOf.intValue() == 403) {
                                    strM28043t2 = c5637s.m28043t(c5637s.f24431f.getErrorStream());
                                }
                                c5637s.m28044u(new C0198l(numValueOf.intValue(), strM28043t2, C0196j.a.CONFIG_UPDATE_STREAM_ERROR));
                            }
                            throw th;
                        }
                    }
                    c5637s.m28052i(inputStream, errorStream);
                    c5637s.m28047y(false);
                    boolean z10 = !c5637s.f24430e && c5637s.m28041r(responseCode);
                    if (z10) {
                        c5637s.m28026D(new Date(c5637s.f24442q.mo23442a()));
                    }
                    if (z10 || responseCode == 200) {
                        c5637s.m28054w();
                    } else {
                        String strM28043t3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                        if (responseCode == 403) {
                            strM28043t3 = c5637s.m28043t(c5637s.f24431f.getErrorStream());
                        }
                        c0198l = new C0198l(responseCode, strM28043t3, C0196j.a.CONFIG_UPDATE_STREAM_ERROR);
                        c5637s.m28044u(c0198l);
                    }
                } catch (IOException e10) {
                    e = e10;
                    numValueOf = 0;
                } catch (Throwable th3) {
                    numValueOf = 0;
                    th = th3;
                }
            } catch (IOException e11) {
                e = e11;
                errorStream = null;
                numValueOf = errorStream;
                if (c5637s.f24430e) {
                    c5637s.m28045v();
                } else {
                    Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                }
                c5637s.m28052i(inputStream, errorStream);
                c5637s.m28047y(false);
                if (c5637s.f24430e) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    c5637s.m28026D(new Date(c5637s.f24442q.mo23442a()));
                }
                if (z8) {
                }
                c5637s.m28054w();
                c5637s.f24431f = null;
                c5637s.f24432g = null;
                return AbstractC6898o.m32791e(null);
            } catch (Throwable th4) {
                numValueOf = 0;
                th = th4;
                errorStream = null;
            }
            c5637s.f24431f = null;
            c5637s.f24432g = null;
            return AbstractC6898o.m32791e(null);
        } catch (IOException e12) {
            e = e12;
            inputStream = null;
            errorStream = null;
        } catch (Throwable th5) {
            errorStream = null;
            numValueOf = 0;
            th = th5;
            inputStream = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AbstractC6895l m28028b(C5637s c5637s, AbstractC6895l abstractC6895l, AbstractC6895l abstractC6895l2, AbstractC6895l abstractC6895l3) {
        c5637s.getClass();
        if (!abstractC6895l.mo32770m()) {
            return AbstractC6898o.m32790d(new C0195i("Firebase Installations failed to get installation auth token for config update listener connection.", abstractC6895l.mo32766i()));
        }
        if (!abstractC6895l2.mo32770m()) {
            return AbstractC6898o.m32790d(new C0195i("Firebase Installations failed to get installation ID for config update listener connection.", abstractC6895l2.mo32766i()));
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) c5637s.m28040q().openConnection();
            c5637s.m28048A(httpURLConnection, (String) abstractC6895l2.mo32767j(), ((AbstractC5613g) abstractC6895l.mo32767j()).mo27838b());
            return AbstractC6898o.m32791e(httpURLConnection);
        } catch (IOException e9) {
            return AbstractC6898o.m32790d(new C0195i("Failed to open HTTP stream connection", e9));
        }
    }

    /* JADX INFO: renamed from: f */
    private synchronized boolean m28031f() {
        return (this.f24426a.isEmpty() || this.f24427b || this.f24429d || this.f24430e) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    private synchronized boolean m28032g() {
        boolean zM28031f;
        zM28031f = m28031f();
        if (zM28031f) {
            m28047y(true);
        }
        return zM28031f;
    }

    /* JADX INFO: renamed from: h */
    private void m28033h(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e9) {
                Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e9);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private JSONObject m28034k(String str) {
        HashMap map = new HashMap();
        map.put("project", m28036m(this.f24436k.m10309n().m10323c()));
        map.put("namespace", this.f24440o);
        map.put("lastKnownVersionNumber", Long.toString(this.f24435j.m28008r()));
        map.put("appId", this.f24436k.m10309n().m10323c());
        map.put("sdkVersion", "23.0.0");
        map.put("appInstanceId", str);
        return new JSONObject(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public synchronized void m28035l() {
        this.f24429d = true;
    }

    /* JADX INFO: renamed from: m */
    private static String m28036m(String str) {
        Matcher matcher = f24425u.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private String m28037n() {
        try {
            Context context = this.f24439n;
            byte[] bArrM23437a = AbstractC4466a.m23437a(context, context.getPackageName());
            if (bArrM23437a != null) {
                return AbstractC4475j.m23457b(bArrM23437a, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f24439n.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + this.f24439n.getPackageName());
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private long m28038o(int i8) {
        int[] iArr = f24424t;
        int length = iArr.length;
        if (i8 >= length) {
            i8 = length;
        }
        long millis = TimeUnit.MINUTES.toMillis(iArr[i8 - 1]);
        return (millis / 2) + ((long) this.f24441p.nextInt((int) millis));
    }

    /* JADX INFO: renamed from: p */
    private String m28039p(String str) {
        return String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", m28036m(this.f24436k.m10309n().m10323c()), str);
    }

    /* JADX INFO: renamed from: q */
    private URL m28040q() {
        try {
            return new URL(m28039p(this.f24440o));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m28041r(int i8) {
        return i8 == 408 || i8 == 429 || i8 == 502 || i8 == 503 || i8 == 504;
    }

    /* JADX INFO: renamed from: s */
    private synchronized void m28042s(long j8) {
        try {
            if (m28031f()) {
                int i8 = this.f24428c;
                if (i8 > 0) {
                    this.f24428c = i8 - 1;
                    this.f24434i.schedule(new a(), j8, TimeUnit.MILLISECONDS);
                } else if (!this.f24430e) {
                    m28044u(new C0195i("Unable to connect to the server. Check your connection and try again.", C0196j.a.CONFIG_UPDATE_STREAM_ERROR));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    private String m28043t(InputStream inputStream) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
        } catch (IOException unused) {
            if (sb.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public synchronized void m28044u(C0196j c0196j) {
        Iterator it = this.f24426a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189c) it.next()).mo733a(c0196j);
        }
    }

    /* JADX INFO: renamed from: v */
    private synchronized void m28045v() {
        this.f24428c = 8;
    }

    /* JADX INFO: renamed from: x */
    private void m28046x(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f24436k.m10309n().m10322b());
        httpURLConnection.setRequestProperty("X-Android-Package", this.f24439n.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", m28037n());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
    }

    /* JADX INFO: renamed from: y */
    private synchronized void m28047y(boolean z8) {
        this.f24427b = z8;
    }

    /* JADX INFO: renamed from: A */
    public void m28048A(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        httpURLConnection.setRequestMethod("POST");
        m28046x(httpURLConnection, str2);
        byte[] bytes = m28034k(str).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    /* JADX INFO: renamed from: B */
    public synchronized C5620b m28049B(HttpURLConnection httpURLConnection) {
        return new C5620b(httpURLConnection, this.f24435j, this.f24438m, this.f24426a, new b(), this.f24434i, this.f24443r);
    }

    /* JADX INFO: renamed from: C */
    public void m28050C() {
        m28042s(0L);
    }

    /* JADX INFO: renamed from: e */
    public void m28051e() {
        if (m28032g()) {
            if (new Date(this.f24442q.mo23442a()).before(this.f24443r.m28063h().m28077a())) {
                m28054w();
            } else {
                final AbstractC6895l abstractC6895lM28053j = m28053j();
                AbstractC6898o.m32796j(abstractC6895lM28053j).mo32764g(this.f24434i, new InterfaceC6886c() { // from class: com.google.firebase.remoteconfig.internal.q
                    @Override // p386p4.InterfaceC6886c
                    /* JADX INFO: renamed from: a */
                    public final Object mo736a(AbstractC6895l abstractC6895l) {
                        return C5637s.m28027a(this.f24419a, abstractC6895lM28053j, abstractC6895l);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m28052i(InputStream inputStream, InputStream inputStream2) {
        HttpURLConnection httpURLConnection = this.f24431f;
        if (httpURLConnection != null && !this.f24430e) {
            httpURLConnection.disconnect();
        }
        m28033h(inputStream);
        m28033h(inputStream2);
    }

    /* JADX INFO: renamed from: j */
    public AbstractC6895l m28053j() {
        final AbstractC6895l abstractC6895lMo27871a = this.f24437l.mo27871a(false);
        final AbstractC6895l id = this.f24437l.getId();
        return AbstractC6898o.m32796j(abstractC6895lMo27871a, id).mo32765h(this.f24434i, new InterfaceC6886c() { // from class: com.google.firebase.remoteconfig.internal.r
            @Override // p386p4.InterfaceC6886c
            /* JADX INFO: renamed from: a */
            public final Object mo736a(AbstractC6895l abstractC6895l) {
                return C5637s.m28028b(this.f24421a, abstractC6895lMo27871a, id, abstractC6895l);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public synchronized void m28054w() {
        m28042s(Math.max(0L, this.f24443r.m28063h().m28077a().getTime() - new Date(this.f24442q.mo23442a()).getTime()));
    }

    /* JADX INFO: renamed from: z */
    public void m28055z(boolean z8) {
        HttpURLConnection httpURLConnection;
        synchronized (this.f24444s) {
            try {
                this.f24430e = z8;
                C5620b c5620b = this.f24432g;
                if (c5620b != null) {
                    c5620b.m27952k(z8);
                }
                if (Build.VERSION.SDK_INT >= 26 && z8 && (httpURLConnection = this.f24431f) != null) {
                    httpURLConnection.disconnect();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements InterfaceC0189c {
        b() {
        }

        @Override // p015B5.InterfaceC0189c
        /* JADX INFO: renamed from: a */
        public void mo733a(C0196j c0196j) {
            C5637s.this.m28035l();
            C5637s.this.m28044u(c0196j);
        }

        @Override // p015B5.InterfaceC0189c
        /* JADX INFO: renamed from: b */
        public void mo734b(AbstractC0188b abstractC0188b) {
        }
    }
}
