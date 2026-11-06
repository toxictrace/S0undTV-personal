package p459x5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.common.util.AbstractC4466a;
import com.google.android.gms.common.util.AbstractC4475j;
import com.google.firebase.installations.C5610d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import p239a4.AbstractC3261n;
import p386p4.AbstractC6898o;
import p423t5.InterfaceC7343i;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: x5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7781c {

    /* JADX INFO: renamed from: d */
    private static final Pattern f33745d = Pattern.compile("[0-9]+s");

    /* JADX INFO: renamed from: e */
    private static final Charset f33746e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final Context f33747a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7433b f33748b;

    /* JADX INFO: renamed from: c */
    private final C7783e f33749c = new C7783e();

    public C7781c(Context context, InterfaceC7433b interfaceC7433b) {
        this.f33747a = context;
        this.f33748b = interfaceC7433b;
    }

    /* JADX INFO: renamed from: a */
    private static String m36111a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m36112b(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            return jSONObject;
        } catch (JSONException e9) {
            throw new IllegalStateException(e9);
        }
    }

    /* JADX INFO: renamed from: c */
    private static JSONObject m36113c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e9) {
            throw new IllegalStateException(e9);
        }
    }

    /* JADX INFO: renamed from: f */
    private String m36114f() {
        try {
            Context context = this.f33747a;
            byte[] bArrM23437a = AbstractC4466a.m23437a(context, context.getPackageName());
            if (bArrM23437a != null) {
                return AbstractC4475j.m23457b(bArrM23437a, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f33747a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e9) {
            Log.e("ContentValues", "No such package: " + this.f33747a.getPackageName(), e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private URL m36115g(String str) throws C5610d {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e9) {
            throw new C5610d(e9.getMessage(), C5610d.a.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: h */
    private static byte[] m36116h(JSONObject jSONObject) {
        return jSONObject.toString().getBytes("UTF-8");
    }

    /* JADX INFO: renamed from: i */
    private static boolean m36117i(int i8) {
        return i8 >= 200 && i8 < 300;
    }

    /* JADX INFO: renamed from: j */
    private static void m36118j() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    /* JADX INFO: renamed from: k */
    private static void m36119k(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        String strM36123o = m36123o(httpURLConnection);
        if (TextUtils.isEmpty(strM36123o)) {
            return;
        }
        Log.w("Firebase-Installations", strM36123o);
        Log.w("Firebase-Installations", m36111a(str, str2, str3));
    }

    /* JADX INFO: renamed from: l */
    private HttpURLConnection m36120l(URL url, String str) throws C5610d {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f33747a.getPackageName());
            InterfaceC7343i interfaceC7343i = (InterfaceC7343i) this.f33748b.get();
            if (interfaceC7343i != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) AbstractC6898o.m32787a(interfaceC7343i.mo34580a()));
                } catch (InterruptedException e9) {
                    Thread.currentThread().interrupt();
                    Log.w("ContentValues", "Failed to get heartbeats header", e9);
                } catch (ExecutionException e10) {
                    Log.w("ContentValues", "Failed to get heartbeats header", e10);
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m36114f());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new C5610d("Firebase Installations Service is unavailable. Please try again later.", C5610d.a.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: m */
    static long m36121m(String str) {
        AbstractC3261n.m14635b(f33745d.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* JADX INFO: renamed from: n */
    private AbstractC7782d m36122n(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f33746e));
        AbstractC7784f.a aVarM36138a = AbstractC7784f.m36138a();
        AbstractC7782d.a aVarM36130a = AbstractC7782d.m36130a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                aVarM36130a.mo36103f(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                aVarM36130a.mo36100c(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                aVarM36130a.mo36101d(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        aVarM36138a.mo36109c(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        aVarM36138a.mo36110d(m36121m(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                aVarM36130a.mo36099b(aVarM36138a.mo36107a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarM36130a.mo36102e(AbstractC7782d.b.OK).mo36098a();
    }

    /* JADX INFO: renamed from: o */
    private static String m36123o(HttpURLConnection httpURLConnection) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f33746e));
        try {
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append('\n');
                    return null;
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
            }
        } catch (IOException unused3) {
            bufferedReader.close();
            return null;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    private AbstractC7784f m36124p(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f33746e));
        AbstractC7784f.a aVarM36138a = AbstractC7784f.m36138a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                aVarM36138a.mo36109c(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                aVarM36138a.mo36110d(m36121m(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return aVarM36138a.mo36108b(AbstractC7784f.b.OK).mo36107a();
    }

    /* JADX INFO: renamed from: q */
    private void m36125q(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        m36127s(httpURLConnection, m36116h(m36112b(str, str2)));
    }

    /* JADX INFO: renamed from: r */
    private void m36126r(HttpURLConnection httpURLConnection) throws IOException {
        m36127s(httpURLConnection, m36116h(m36113c()));
    }

    /* JADX INFO: renamed from: s */
    private static void m36127s(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public AbstractC7782d m36128d(String str, String str2, String str3, String str4, String str5) {
        AbstractC7782d abstractC7782dM36122n;
        if (!this.f33749c.m36136b()) {
            throw new C5610d("Firebase Installations Service is unavailable. Please try again later.", C5610d.a.UNAVAILABLE);
        }
        URL urlM36115g = m36115g(String.format("projects/%s/installations", str3));
        for (int i8 = 0; i8 <= 1; i8++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM36120l = m36120l(urlM36115g, str);
            try {
                try {
                    httpURLConnectionM36120l.setRequestMethod("POST");
                    httpURLConnectionM36120l.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM36120l.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    m36125q(httpURLConnectionM36120l, str2, str4);
                    int responseCode = httpURLConnectionM36120l.getResponseCode();
                    this.f33749c.m36137f(responseCode);
                    if (m36117i(responseCode)) {
                        abstractC7782dM36122n = m36122n(httpURLConnectionM36120l);
                    } else {
                        m36119k(httpURLConnectionM36120l, str4, str, str3);
                        if (responseCode == 429) {
                            throw new C5610d("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", C5610d.a.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            m36118j();
                            abstractC7782dM36122n = AbstractC7782d.m36130a().mo36102e(AbstractC7782d.b.BAD_CONFIG).mo36098a();
                        }
                        httpURLConnectionM36120l.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    httpURLConnectionM36120l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return abstractC7782dM36122n;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th) {
                httpURLConnectionM36120l.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new C5610d("Firebase Installations Service is unavailable. Please try again later.", C5610d.a.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC7784f m36129e(String str, String str2, String str3, String str4) {
        AbstractC7784f abstractC7784fM36124p;
        if (!this.f33749c.m36136b()) {
            throw new C5610d("Firebase Installations Service is unavailable. Please try again later.", C5610d.a.UNAVAILABLE);
        }
        URL urlM36115g = m36115g(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i8 = 0; i8 <= 1; i8++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM36120l = m36120l(urlM36115g, str);
            try {
                try {
                    httpURLConnectionM36120l.setRequestMethod("POST");
                    httpURLConnectionM36120l.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM36120l.setDoOutput(true);
                    m36126r(httpURLConnectionM36120l);
                    int responseCode = httpURLConnectionM36120l.getResponseCode();
                    this.f33749c.m36137f(responseCode);
                    if (m36117i(responseCode)) {
                        abstractC7784fM36124p = m36124p(httpURLConnectionM36120l);
                    } else {
                        m36119k(httpURLConnectionM36120l, null, str, str3);
                        if (responseCode == 401 || responseCode == 404) {
                            abstractC7784fM36124p = AbstractC7784f.m36138a().mo36108b(AbstractC7784f.b.AUTH_ERROR).mo36107a();
                        } else {
                            if (responseCode == 429) {
                                throw new C5610d("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", C5610d.a.TOO_MANY_REQUESTS);
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                m36118j();
                                abstractC7784fM36124p = AbstractC7784f.m36138a().mo36108b(AbstractC7784f.b.BAD_CONFIG).mo36107a();
                            }
                            httpURLConnectionM36120l.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                    httpURLConnectionM36120l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return abstractC7784fM36124p;
                } catch (Throwable th) {
                    httpURLConnectionM36120l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        throw new C5610d("Firebase Installations Service is unavailable. Please try again later.", C5610d.a.UNAVAILABLE);
    }
}
