package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.util.AbstractC4466a;
import com.google.android.gms.common.util.AbstractC4475j;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p015B5.C0195i;
import p015B5.C0196j;
import p015B5.C0198l;
import p036E.AbstractC0372a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ConfigFetchHttpClient {

    /* JADX INFO: renamed from: h */
    private static final Pattern f24315h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* JADX INFO: renamed from: a */
    private final Context f24316a;

    /* JADX INFO: renamed from: b */
    private final String f24317b;

    /* JADX INFO: renamed from: c */
    private final String f24318c;

    /* JADX INFO: renamed from: d */
    private final String f24319d;

    /* JADX INFO: renamed from: e */
    private final String f24320e;

    /* JADX INFO: renamed from: f */
    private final long f24321f;

    /* JADX INFO: renamed from: g */
    private final long f24322g;

    public ConfigFetchHttpClient(Context context, String str, String str2, String str3, long j8, long j9) {
        this.f24316a = context;
        this.f24317b = str;
        this.f24318c = str2;
        this.f24319d = m27932f(str);
        this.f24320e = str3;
        this.f24321f = j8;
        this.f24322g = j9;
    }

    /* JADX INFO: renamed from: a */
    private boolean m27928a(JSONObject jSONObject) {
        try {
            return !jSONObject.get("state").equals("NO_CHANGE");
        } catch (JSONException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    private String m27929b(long j8) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(Long.valueOf(j8));
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m27930c(String str, String str2, Map map, Long l8, Map map2) throws C0195i {
        HashMap map3 = new HashMap();
        if (str == null) {
            throw new C0195i("Fetch failed: Firebase installation id is null.");
        }
        map3.put("appInstanceId", str);
        map3.put("appInstanceIdToken", str2);
        map3.put("appId", this.f24317b);
        Locale locale = this.f24316a.getResources().getConfiguration().locale;
        map3.put("countryCode", locale.getCountry());
        int i8 = Build.VERSION.SDK_INT;
        map3.put("languageCode", locale.toLanguageTag());
        map3.put("platformVersion", Integer.toString(i8));
        map3.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo = this.f24316a.getPackageManager().getPackageInfo(this.f24316a.getPackageName(), 0);
            if (packageInfo != null) {
                map3.put("appVersion", packageInfo.versionName);
                map3.put("appBuild", Long.toString(AbstractC0372a.m1639a(packageInfo)));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        map3.put("packageName", this.f24316a.getPackageName());
        map3.put("sdkVersion", "23.0.0");
        map3.put("analyticsUserProperties", new JSONObject(map));
        if (!map2.isEmpty()) {
            map3.put("customSignals", new JSONObject(map2));
            Log.d("FirebaseRemoteConfig", "Keys of custom signals during fetch: " + map2.keySet());
        }
        if (l8 != null) {
            map3.put("firstOpenTime", m27929b(l8.longValue()));
        }
        return new JSONObject(map3);
    }

    /* JADX INFO: renamed from: e */
    private static C5625g m27931e(JSONObject jSONObject, Date date) throws C0195i {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONObject jSONObject3;
        try {
            C5625g.b bVarM27981d = C5625g.m27970l().m27981d(date);
            JSONArray jSONArray2 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject("entries");
            } catch (JSONException unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                bVarM27981d = bVarM27981d.m27979b(jSONObject2);
            }
            try {
                jSONArray = jSONObject.getJSONArray("experimentDescriptions");
            } catch (JSONException unused2) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                bVarM27981d = bVarM27981d.m27980c(jSONArray);
            }
            try {
                jSONObject3 = jSONObject.getJSONObject("personalizationMetadata");
            } catch (JSONException unused3) {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                bVarM27981d = bVarM27981d.m27982e(jSONObject3);
            }
            String string = jSONObject.has("templateVersion") ? jSONObject.getString("templateVersion") : null;
            if (string != null) {
                bVarM27981d.m27984g(Long.parseLong(string));
            }
            try {
                jSONArray2 = jSONObject.getJSONArray("rolloutMetadata");
            } catch (JSONException unused4) {
            }
            if (jSONArray2 != null) {
                bVarM27981d = bVarM27981d.m27983f(jSONArray2);
            }
            return bVarM27981d.m27978a();
        } catch (JSONException e9) {
            throw new C0195i("Fetch failed: fetch response could not be parsed.", e9);
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m27932f(String str) {
        Matcher matcher = f24315h.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private JSONObject m27933g(URLConnection uRLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), "utf-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i8 = bufferedReader.read();
            if (i8 == -1) {
                return new JSONObject(sb.toString());
            }
            sb.append((char) i8);
        }
    }

    /* JADX INFO: renamed from: h */
    private String m27934h(String str, String str2) {
        return String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", str, str2);
    }

    /* JADX INFO: renamed from: i */
    private String m27935i() {
        try {
            Context context = this.f24316a;
            byte[] bArrM23437a = AbstractC4466a.m23437a(context, context.getPackageName());
            if (bArrM23437a != null) {
                return AbstractC4475j.m23457b(bArrM23437a, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f24316a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e9) {
            Log.e("FirebaseRemoteConfig", "No such package: " + this.f24316a.getPackageName(), e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m27936j(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f24318c);
        httpURLConnection.setRequestProperty("X-Android-Package", this.f24316a.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", m27935i());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
    }

    /* JADX INFO: renamed from: k */
    private void m27937k(HttpURLConnection httpURLConnection, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: l */
    private void m27938l(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    /* JADX INFO: renamed from: m */
    private void m27939m(HttpURLConnection httpURLConnection, String str, String str2, Map map) {
        httpURLConnection.setDoOutput(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(this.f24321f));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(this.f24322g));
        httpURLConnection.setRequestProperty("If-None-Match", str);
        m27936j(httpURLConnection, str2);
        m27937k(httpURLConnection, map);
    }

    /* JADX INFO: renamed from: d */
    HttpURLConnection m27940d() throws C0196j {
        try {
            return (HttpURLConnection) new URL(m27934h(this.f24319d, this.f24320e)).openConnection();
        } catch (IOException e9) {
            throw new C0196j(e9.getMessage());
        }
    }

    @Keep
    C5631m.a fetch(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Long l8, Date date, Map<String, String> map3) throws C0195i {
        m27939m(httpURLConnection, str3, str2, map2);
        try {
            try {
                m27938l(httpURLConnection, m27930c(str, str2, map, l8, map3).toString().getBytes("utf-8"));
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    throw new C0198l(responseCode, httpURLConnection.getResponseMessage());
                }
                String headerField = httpURLConnection.getHeaderField("ETag");
                JSONObject jSONObjectM27933g = m27933g(httpURLConnection);
                httpURLConnection.disconnect();
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException unused) {
                }
                C5625g c5625gM27931e = m27931e(jSONObjectM27933g, date);
                return !m27928a(jSONObjectM27933g) ? C5631m.a.m28009a(date, c5625gM27931e) : C5631m.a.m28010b(c5625gM27931e, headerField);
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                try {
                    httpURLConnection.getInputStream().close();
                    throw th;
                } catch (IOException unused2) {
                    throw th;
                }
            }
        } catch (IOException | JSONException e9) {
            throw new C0195i("The client had an error while calling the backend!", e9);
        }
    }
}
