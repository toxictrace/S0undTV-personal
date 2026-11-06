package p184U3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p211X3.C2844k;
import p211X3.C2845l;
import p211X3.ServiceConnectionC2834a;
import p239a4.AbstractC3261n;
import p272d4.C5868b;
import p312h4.AbstractBinderC6265e;
import p312h4.InterfaceC6266f;

/* JADX INFO: renamed from: U3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2542a {

    /* JADX INFO: renamed from: a */
    ServiceConnectionC2834a f10830a;

    /* JADX INFO: renamed from: b */
    InterfaceC6266f f10831b;

    /* JADX INFO: renamed from: c */
    boolean f10832c;

    /* JADX INFO: renamed from: d */
    final Object f10833d = new Object();

    /* JADX INFO: renamed from: e */
    C2544c f10834e;

    /* JADX INFO: renamed from: f */
    private final Context f10835f;

    /* JADX INFO: renamed from: g */
    final long f10836g;

    /* JADX INFO: renamed from: U3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f10837a;

        /* JADX INFO: renamed from: b */
        private final boolean f10838b;

        public a(String str, boolean z8) {
            this.f10837a = str;
            this.f10838b = z8;
        }

        /* JADX INFO: renamed from: a */
        public String m12129a() {
            return this.f10837a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m12130b() {
            return this.f10838b;
        }

        public String toString() {
            String str = this.f10837a;
            boolean z8 = this.f10838b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z8);
            return sb.toString();
        }
    }

    public C2542a(Context context, long j8, boolean z8, boolean z9) {
        Context applicationContext;
        AbstractC3261n.m14643j(context);
        if (z8 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f10835f = context;
        this.f10832c = false;
        this.f10836g = j8;
    }

    /* JADX INFO: renamed from: a */
    public static a m12122a(Context context) {
        C2542a c2542a = new C2542a(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c2542a.m12127d(false);
            a aVarM12124f = c2542a.m12124f(-1);
            c2542a.m12128e(aVarM12124f, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, "", null);
            c2542a.m12126c();
            return aVarM12124f;
        } catch (Throwable th) {
            try {
                c2542a.m12128e(null, true, 0.0f, -1L, "", th);
                throw th;
            } catch (Throwable th2) {
                c2542a.m12126c();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final a m12124f(int i8) {
        a aVar;
        AbstractC3261n.m14642i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f10832c) {
                    synchronized (this.f10833d) {
                        C2544c c2544c = this.f10834e;
                        if (c2544c == null || !c2544c.f10843q) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        m12127d(false);
                        if (!this.f10832c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e9) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e9);
                    }
                }
                AbstractC3261n.m14643j(this.f10830a);
                AbstractC3261n.m14643j(this.f10831b);
                try {
                    aVar = new a(this.f10831b.mo31120b(), this.f10831b.mo31121q(true));
                } catch (RemoteException e10) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e10);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m12125g();
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    private final void m12125g() {
        synchronized (this.f10833d) {
            C2544c c2544c = this.f10834e;
            if (c2544c != null) {
                c2544c.f10842p.countDown();
                try {
                    this.f10834e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j8 = this.f10836g;
            if (j8 > 0) {
                this.f10834e = new C2544c(this, j8);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12126c() {
        AbstractC3261n.m14642i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f10835f == null || this.f10830a == null) {
                    return;
                }
                try {
                    if (this.f10832c) {
                        C5868b.m29429b().m29435c(this.f10835f, this.f10830a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f10832c = false;
                this.f10831b = null;
                this.f10830a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected final void m12127d(boolean z8) {
        AbstractC3261n.m14642i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f10832c) {
                    m12126c();
                }
                Context context = this.f10835f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iMo13356h = C2844k.m13370f().mo13356h(context, 12451000);
                    if (iMo13356h != 0 && iMo13356h != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC2834a serviceConnectionC2834a = new ServiceConnectionC2834a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!C5868b.m29429b().m29434a(context, intent, serviceConnectionC2834a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f10830a = serviceConnectionC2834a;
                        try {
                            this.f10831b = AbstractBinderC6265e.m31122a(serviceConnectionC2834a.m13336a(10000L, TimeUnit.MILLISECONDS));
                            this.f10832c = true;
                            if (z8) {
                                m12125g();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C2845l(9);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    final boolean m12128e(a aVar, boolean z8, float f9, long j8, String str, Throwable th) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (aVar != null) {
            map.put("limit_ad_tracking", true != aVar.m12130b() ? "0" : "1");
            String strM12129a = aVar.m12129a();
            if (strM12129a != null) {
                map.put("ad_id_size", Integer.toString(strM12129a.length()));
            }
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j8));
        new C2543b(this, map).start();
        return true;
    }

    protected final void finalize() throws Throwable {
        m12126c();
        super.finalize();
    }

    /* JADX INFO: renamed from: b */
    public static void m12123b(boolean z8) {
    }
}
