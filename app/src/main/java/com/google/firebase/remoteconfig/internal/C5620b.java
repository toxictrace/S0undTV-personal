package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.common.util.C4473h;
import com.google.android.gms.common.util.InterfaceC4470e;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p015B5.AbstractC0188b;
import p015B5.C0195i;
import p015B5.C0196j;
import p015B5.C0198l;
import p015B5.InterfaceC0189c;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p386p4.InterfaceC6886c;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5620b {

    /* JADX INFO: renamed from: a */
    private final Set f24328a;

    /* JADX INFO: renamed from: b */
    private final HttpURLConnection f24329b;

    /* JADX INFO: renamed from: c */
    private final C5631m f24330c;

    /* JADX INFO: renamed from: d */
    private final C5624f f24331d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0189c f24332e;

    /* JADX INFO: renamed from: f */
    private final ScheduledExecutorService f24333f;

    /* JADX INFO: renamed from: i */
    private final C5638t f24336i;

    /* JADX INFO: renamed from: g */
    private final Random f24334g = new Random();

    /* JADX INFO: renamed from: j */
    private boolean f24337j = false;

    /* JADX INFO: renamed from: h */
    private final InterfaceC4470e f24335h = C4473h.m23448d();

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f24338n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ long f24339o;

        a(int i8, long j8) {
            this.f24338n = i8;
            this.f24339o = j8;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C5620b.this.m27950d(this.f24338n, this.f24339o);
        }
    }

    public C5620b(HttpURLConnection httpURLConnection, C5631m c5631m, C5624f c5624f, Set set, InterfaceC0189c interfaceC0189c, ScheduledExecutorService scheduledExecutorService, C5638t c5638t) {
        this.f24329b = httpURLConnection;
        this.f24330c = c5631m;
        this.f24331d = c5624f;
        this.f24328a = set;
        this.f24332e = interfaceC0189c;
        this.f24333f = scheduledExecutorService;
        this.f24336i = c5638t;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AbstractC6895l m27941a(C5620b c5620b, AbstractC6895l abstractC6895l, AbstractC6895l abstractC6895l2, long j8, int i8, AbstractC6895l abstractC6895l3) throws JSONException {
        c5620b.getClass();
        if (!abstractC6895l.mo32770m()) {
            return AbstractC6898o.m32790d(new C0195i("Failed to auto-fetch config update.", abstractC6895l.mo32766i()));
        }
        if (!abstractC6895l2.mo32770m()) {
            return AbstractC6898o.m32790d(new C0195i("Failed to get activated config for auto-fetch", abstractC6895l2.mo32766i()));
        }
        C5631m.a aVar = (C5631m.a) abstractC6895l.mo32767j();
        C5625g c5625gM27978a = (C5625g) abstractC6895l2.mo32767j();
        if (!m27944e(aVar, j8).booleanValue()) {
            Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
            c5620b.m27942b(i8, j8);
            return AbstractC6898o.m32791e(null);
        }
        if (aVar.m28012d() == null) {
            Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
            return AbstractC6898o.m32791e(null);
        }
        if (c5625gM27978a == null) {
            c5625gM27978a = C5625g.m27970l().m27978a();
        }
        Set setM27972f = c5625gM27978a.m27972f(aVar.m28012d());
        if (setM27972f.isEmpty()) {
            Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
            return AbstractC6898o.m32791e(null);
        }
        c5620b.m27943c(AbstractC0188b.m732a(setM27972f));
        return AbstractC6898o.m32791e(null);
    }

    /* JADX INFO: renamed from: b */
    private void m27942b(int i8, long j8) {
        if (i8 == 0) {
            m27948j(new C0198l("Unable to fetch the latest version of the template.", C0196j.a.CONFIG_UPDATE_NOT_FETCHED));
        } else {
            this.f24333f.schedule(new a(i8, j8), this.f24334g.nextInt(4), TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m27943c(AbstractC0188b abstractC0188b) {
        Iterator it = this.f24328a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189c) it.next()).mo734b(abstractC0188b);
        }
    }

    /* JADX INFO: renamed from: e */
    private static Boolean m27944e(C5631m.a aVar, long j8) {
        if (aVar.m28012d() != null) {
            return Boolean.valueOf(aVar.m28012d().m27977k() >= j8);
        }
        return Boolean.valueOf(aVar.m28014f() == 1);
    }

    /* JADX INFO: renamed from: f */
    private void m27945f(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        loop0: while (true) {
            String strM27947i = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break loop0;
                }
                strM27947i = strM27947i + line;
                if (line.contains("}")) {
                    strM27947i = m27947i(strM27947i);
                    if (strM27947i.isEmpty()) {
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(strM27947i);
                if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                    this.f24332e.mo733a(new C0198l("The server is temporarily unavailable. Try again in a few minutes.", C0196j.a.CONFIG_UPDATE_UNAVAILABLE));
                    break;
                }
                if (m27946g()) {
                    break;
                }
                if (jSONObject.has("latestTemplateVersionNumber")) {
                    long jM28008r = this.f24330c.m28008r();
                    long j8 = jSONObject.getLong("latestTemplateVersionNumber");
                    if (j8 > jM28008r) {
                        m27942b(3, j8);
                    }
                }
                if (jSONObject.has("retryIntervalSeconds")) {
                    m27949l(jSONObject.getInt("retryIntervalSeconds"));
                }
            } catch (JSONException e9) {
                m27948j(new C0195i("Unable to parse config update message.", e9.getCause(), C0196j.a.CONFIG_UPDATE_MESSAGE_INVALID));
                Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e9);
            }
        }
        bufferedReader.close();
    }

    /* JADX INFO: renamed from: g */
    private synchronized boolean m27946g() {
        return this.f24328a.isEmpty();
    }

    /* JADX INFO: renamed from: i */
    private String m27947i(String str) {
        int iIndexOf = str.indexOf(123);
        int iLastIndexOf = str.lastIndexOf(125);
        return (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : str.substring(iIndexOf, iLastIndexOf + 1);
    }

    /* JADX INFO: renamed from: j */
    private synchronized void m27948j(C0196j c0196j) {
        Iterator it = this.f24328a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0189c) it.next()).mo733a(c0196j);
        }
    }

    /* JADX INFO: renamed from: l */
    private synchronized void m27949l(int i8) {
        this.f24336i.m28070o(new Date(new Date(this.f24335h.mo23442a()).getTime() + (((long) i8) * 1000)));
    }

    /* JADX INFO: renamed from: d */
    public synchronized AbstractC6895l m27950d(int i8, final long j8) throws Throwable {
        final int i9 = i8 - 1;
        try {
            try {
                final AbstractC6895l abstractC6895lM28007n = this.f24330c.m28007n(C5631m.b.REALTIME, 3 - i9);
                final AbstractC6895l abstractC6895lM27959e = this.f24331d.m27959e();
                return AbstractC6898o.m32796j(abstractC6895lM28007n, abstractC6895lM27959e).mo32765h(this.f24333f, new InterfaceC6886c() { // from class: com.google.firebase.remoteconfig.internal.a
                    @Override // p386p4.InterfaceC6886c
                    /* JADX INFO: renamed from: a */
                    public final Object mo736a(AbstractC6895l abstractC6895l) {
                        return C5620b.m27941a(this.f24323a, abstractC6895lM28007n, abstractC6895lM27959e, j8, i9, abstractC6895l);
                    }
                });
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m27951h() {
        HttpURLConnection httpURLConnection = this.f24329b;
        if (httpURLConnection == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = httpURLConnection.getInputStream();
                    m27945f(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException e9) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e9);
                }
            } catch (IOException e10) {
                if (!this.f24337j) {
                    Log.d("FirebaseRemoteConfig", "Real-time connection was closed due to an exception.", e10);
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e11) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e11);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m27952k(boolean z8) {
        this.f24337j = z8;
    }
}
