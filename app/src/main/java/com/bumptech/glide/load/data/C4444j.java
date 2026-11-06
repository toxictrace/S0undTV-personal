package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.EnumC4429j;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import p156R2.C2252e;
import p156R2.EnumC2248a;
import p210X2.C2801h;
import p366n3.AbstractC6721g;
import p366n3.C6717c;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4444j implements InterfaceC4438d {

    /* JADX INFO: renamed from: t */
    static final b f20688t = new a();

    /* JADX INFO: renamed from: n */
    private final C2801h f20689n;

    /* JADX INFO: renamed from: o */
    private final int f20690o;

    /* JADX INFO: renamed from: p */
    private final b f20691p;

    /* JADX INFO: renamed from: q */
    private HttpURLConnection f20692q;

    /* JADX INFO: renamed from: r */
    private InputStream f20693r;

    /* JADX INFO: renamed from: s */
    private volatile boolean f20694s;

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.C4444j.b
        /* JADX INFO: renamed from: a */
        public HttpURLConnection mo23295a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        /* JADX INFO: renamed from: a */
        HttpURLConnection mo23295a(URL url);
    }

    public C4444j(C2801h c2801h, int i8) {
        this(c2801h, i8, f20688t);
    }

    /* JADX INFO: renamed from: c */
    private HttpURLConnection m23289c(URL url, Map map) throws C2252e {
        try {
            HttpURLConnection httpURLConnectionMo23295a = this.f20691p.mo23295a(url);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionMo23295a.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnectionMo23295a.setConnectTimeout(this.f20690o);
            httpURLConnectionMo23295a.setReadTimeout(this.f20690o);
            httpURLConnectionMo23295a.setUseCaches(false);
            httpURLConnectionMo23295a.setDoInput(true);
            httpURLConnectionMo23295a.setInstanceFollowRedirects(false);
            return httpURLConnectionMo23295a;
        } catch (IOException e9) {
            throw new C2252e("URL.openConnection threw", 0, e9);
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m23290f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e9) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e9);
            return -1;
        }
    }

    /* JADX INFO: renamed from: g */
    private InputStream m23291g(HttpURLConnection httpURLConnection) throws C2252e {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f20693r = C6717c.m32277b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f20693r = httpURLConnection.getInputStream();
            }
            return this.f20693r;
        } catch (IOException e9) {
            throw new C2252e("Failed to obtain InputStream", m23290f(httpURLConnection), e9);
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m23292h(int i8) {
        return i8 / 100 == 2;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m23293i(int i8) {
        return i8 / 100 == 3;
    }

    /* JADX INFO: renamed from: j */
    private InputStream m23294j(URL url, int i8, URL url2, Map map) throws C2252e {
        if (i8 >= 5) {
            throw new C2252e("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new C2252e("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionM23289c = m23289c(url, map);
        this.f20692q = httpURLConnectionM23289c;
        try {
            httpURLConnectionM23289c.connect();
            this.f20693r = this.f20692q.getInputStream();
            if (this.f20694s) {
                return null;
            }
            int iM23290f = m23290f(this.f20692q);
            if (m23292h(iM23290f)) {
                return m23291g(this.f20692q);
            }
            if (!m23293i(iM23290f)) {
                if (iM23290f == -1) {
                    throw new C2252e(iM23290f);
                }
                try {
                    throw new C2252e(this.f20692q.getResponseMessage(), iM23290f);
                } catch (IOException e9) {
                    throw new C2252e("Failed to get a response message", iM23290f, e9);
                }
            }
            String headerField = this.f20692q.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new C2252e("Received empty or null redirect url", iM23290f);
            }
            try {
                URL url3 = new URL(url, headerField);
                mo10856b();
                return m23294j(url3, i8 + 1, url, map);
            } catch (MalformedURLException e10) {
                throw new C2252e("Bad redirect url: " + headerField, iM23290f, e10);
            }
        } catch (IOException e11) {
            throw new C2252e("Failed to connect or obtain data", m23290f(this.f20692q), e11);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: a */
    public Class mo10855a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: b */
    public void mo10856b() {
        InputStream inputStream = this.f20693r;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f20692q;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f20692q = null;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    public void cancel() {
        this.f20694s = true;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: d */
    public EnumC2248a mo10857d() {
        return EnumC2248a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: e */
    public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
        long jM32286b = AbstractC6721g.m32286b();
        try {
            aVar.mo11393f(m23294j(this.f20689n.m13254h(), 0, null, this.f20689n.m13253e()));
        } catch (IOException e9) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e9);
            }
            aVar.mo11392c(e9);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + AbstractC6721g.m32285a(jM32286b));
            }
        }
    }

    C4444j(C2801h c2801h, int i8, b bVar) {
        this.f20689n = c2801h;
        this.f20690o = i8;
        this.f20691p = bVar;
    }
}
