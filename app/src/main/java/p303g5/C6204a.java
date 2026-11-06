package p303g5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import p221Y4.C2969g;
import p262c5.C4355i;

/* JADX INFO: renamed from: g5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6204a {

    /* JADX INFO: renamed from: a */
    private final String f27821a;

    /* JADX INFO: renamed from: b */
    private final Map f27822b;

    /* JADX INFO: renamed from: c */
    private final Map f27823c = new HashMap();

    public C6204a(String str, Map map) {
        this.f27821a = str;
        this.f27822b = map;
    }

    /* JADX INFO: renamed from: a */
    private String m30916a(Map map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private String m30917b(String str, Map map) {
        String strM30916a = m30916a(map);
        if (strM30916a.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return str + "?" + strM30916a;
        }
        if (!str.endsWith("&")) {
            strM30916a = "&" + strM30916a;
        }
        return str + strM30916a;
    }

    /* JADX INFO: renamed from: e */
    private String m30918e(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        char[] cArr = new char[8192];
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i8 = bufferedReader.read(cArr);
            if (i8 == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, i8);
        }
    }

    /* JADX INFO: renamed from: c */
    public C6206c m30919c() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        C4355i.m22782d();
        InputStream inputStream = null;
        String strM30918e = null;
        inputStream = null;
        try {
            String strM30917b = m30917b(this.f27821a, this.f27822b);
            C2969g.m13753f().m13760i("GET Request URL: " + strM30917b);
            httpsURLConnection = (HttpsURLConnection) new URL(strM30917b).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : this.f27823c.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        strM30918e = m30918e(inputStream2);
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new C6206c(responseCode, strM30918e);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public C6204a m30920d(String str, String str2) {
        this.f27823c.put(str, str2);
        return this;
    }
}
