package com.s0und.s0undtv.notification;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import androidx.preference.C4032f;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.AbstractC5841m;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.database.AppDatabase;
import com.s0und.s0undtv.notification.NotificationService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.joda.time.DateTimeConstants;
import p018C.AbstractC0218g;
import p025C6.AbstractC0270a;
import p025C6.AbstractC0271b;
import p034D6.C0358h;
import p043E6.C0416b;
import p043E6.C0418d;
import p043E6.C0419e;
import p043E6.C0428n;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.InterfaceC1613C;
import p469y6.EnumC7932i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationService extends Service {

    /* JADX INFO: renamed from: D */
    public static AtomicBoolean f25949D;

    /* JADX INFO: renamed from: E */
    public static AtomicBoolean f25950E;

    /* JADX INFO: renamed from: A */
    private Runnable f25951A;

    /* JADX INFO: renamed from: u */
    private boolean f25961u;

    /* JADX INFO: renamed from: v */
    private boolean f25962v;

    /* JADX INFO: renamed from: w */
    private boolean f25963w;

    /* JADX INFO: renamed from: x */
    private C0428n f25964x;

    /* JADX INFO: renamed from: z */
    private boolean f25966z;

    /* JADX INFO: renamed from: o */
    private ArrayList f25955o = new ArrayList();

    /* JADX INFO: renamed from: p */
    private ArrayList f25956p = new ArrayList();

    /* JADX INFO: renamed from: q */
    private List f25957q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public final int f25958r = DateTimeConstants.MILLIS_PER_MINUTE;

    /* JADX INFO: renamed from: s */
    private final int f25959s = 0;

    /* JADX INFO: renamed from: t */
    private final int f25960t = 1;

    /* JADX INFO: renamed from: y */
    private int f25965y = -1;

    /* JADX INFO: renamed from: B */
    private final String f25952B = "Foreground";

    /* JADX INFO: renamed from: C */
    private final String f25953C = "Background";

    /* JADX INFO: renamed from: n */
    private Context f25954n = this;

    public NotificationService() {
        f25949D = new AtomicBoolean(false);
        f25950E = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29353a(NotificationService notificationService, C0358h c0358h) {
        notificationService.getClass();
        new C0418d(notificationService.f25954n, c0358h, notificationService.f25964x);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m29354b(final NotificationService notificationService) {
        notificationService.getClass();
        Looper.prepare();
        Thread.currentThread().setName("Thread NotificationService " + Thread.currentThread().getId());
        f25949D = new AtomicBoolean(true);
        final Handler handler = new Handler();
        Runnable runnable = new Runnable() { // from class: E6.h
            @Override // java.lang.Runnable
            public final void run() {
                NotificationService.m29356d(this.f1758n, handler);
            }
        };
        notificationService.f25951A = runnable;
        handler.post(runnable);
        Looper.loop();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m29355c(NotificationService notificationService, String str) {
        notificationService.getClass();
        new C0416b(notificationService.f25954n, str, notificationService.f25964x, 0);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m29356d(NotificationService notificationService, Handler handler) {
        notificationService.getClass();
        if (f25950E.get()) {
            Log.d("NotificationService", "serviceWork: SHUTTING DOWN!");
            notificationService.stopSelf();
            return;
        }
        notificationService.m29361i();
        if (!AbstractC1640c.f7058H) {
            if (notificationService.f25963w) {
                notificationService.m29369r();
            }
            notificationService.m29360h("Foreground");
        } else if (notificationService.f25961u) {
            if (notificationService.f25962v) {
                notificationService.m29369r();
            }
            notificationService.m29360h("Background");
        }
        handler.postDelayed(notificationService.f25951A, 60000L);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m29357e(NotificationService notificationService, Exception exc, C5675j c5675j) {
        C5654f c5654fM28318C;
        long jM1940a;
        notificationService.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return;
            }
        }
        if (c5675j != null && (c5654fM28318C = c5675j.m28318C("data")) != null) {
            ArrayList arrayListM1160b = AbstractC0271b.m1160b(notificationService.f25954n, AbstractC1641d.n.FOLLOWED, c5654fM28318C);
            if (arrayListM1160b.size() > 0) {
                notificationService.f25956p = new ArrayList();
                if (notificationService.f25955o.size() == 0) {
                    notificationService.f25955o = arrayListM1160b;
                    return;
                }
                int size = arrayListM1160b.size();
                int i8 = 0;
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayListM1160b.get(i9);
                    i9++;
                    C0358h c0358h = (C0358h) obj;
                    if (!notificationService.m29362j(c0358h.m1531j())) {
                        notificationService.f25956p.add(c0358h);
                    }
                }
                notificationService.f25955o = arrayListM1160b;
                if (notificationService.f25956p.size() > 0) {
                    ArrayList arrayList = notificationService.f25956p;
                    int size2 = arrayList.size();
                    long j8 = 0;
                    while (i8 < size2) {
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        C0358h c0358h2 = (C0358h) obj2;
                        boolean z8 = AbstractC1640c.f7058H;
                        if (z8 || !notificationService.f25963w) {
                            if (!z8 || !notificationService.f25961u || !notificationService.f25962v) {
                                notificationService.m29368p(c0358h2, Long.valueOf(j8));
                                jM1940a = notificationService.f25964x.m1940a();
                                j8 += jM1940a + 500;
                            } else if (notificationService.m29363k(c0358h2.m1561y())) {
                                notificationService.m29368p(c0358h2, Long.valueOf(j8));
                                jM1940a = notificationService.f25964x.m1940a();
                                j8 += jM1940a + 500;
                            }
                        } else if (notificationService.m29363k(c0358h2.m1561y())) {
                            notificationService.m29368p(c0358h2, Long.valueOf(j8));
                            jM1940a = notificationService.f25964x.m1940a();
                            j8 += jM1940a + 500;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m29358f(NotificationService notificationService, String str) {
        notificationService.getClass();
        new C0419e(notificationService.f25954n, str, notificationService.f25964x);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m29359g(NotificationService notificationService, C0358h c0358h) {
        notificationService.getClass();
        new C0416b(notificationService.f25954n, c0358h, notificationService.f25964x);
    }

    /* JADX INFO: renamed from: h */
    private void m29360h(String str) {
        Context context = this.f25954n;
        if (context == null) {
            return;
        }
        AbstractC0270a.m1146n(context, new InterfaceC1613C() { // from class: E6.i
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                NotificationService.m29357e(this.f1760a, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    private void m29361i() {
        Context context = this.f25954n;
        if (context == null) {
            Log.d("NotificationService", "UpdateSettings: context is null");
            this.f25961u = false;
            this.f25962v = false;
            this.f25963w = false;
            this.f25964x = new C0428n(20.0f, 1, 3000L, 1);
            return;
        }
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
        if (sharedPreferencesM20542c != null) {
            this.f25961u = sharedPreferencesM20542c.getBoolean("pref_notification_background", false);
            this.f25962v = sharedPreferencesM20542c.getBoolean("pref_notification_background_favorite_only", false);
            this.f25963w = sharedPreferencesM20542c.getBoolean("pref_notification_foreground_favorite_only", false);
            this.f25965y = Integer.parseInt(sharedPreferencesM20542c.getString("prefs_notification_type", "0"));
            this.f25964x = new C0428n(Float.parseFloat(sharedPreferencesM20542c.getString("prefs_notification_font_size", "20")), Integer.parseInt(sharedPreferencesM20542c.getString("prefs_notification_position", "1")), Long.parseLong(sharedPreferencesM20542c.getString("pref_notification_duration", "3000")), Integer.parseInt(sharedPreferencesM20542c.getString("pref_notification_animation", "1")));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f25966z = Settings.canDrawOverlays(this.f25954n);
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m29362j(String str) {
        ArrayList arrayList = this.f25955o;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (((C0358h) obj).m1531j().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private boolean m29363k(int i8) {
        if (this.f25957q.size() <= 0) {
            return false;
        }
        List list = this.f25957q;
        StringBuilder sb = new StringBuilder();
        sb.append(i8);
        sb.append("");
        return list.contains(sb.toString());
    }

    /* JADX INFO: renamed from: l */
    private void m29364l(final C0358h c0358h, long j8) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: E6.l
            @Override // java.lang.Runnable
            public final void run() {
                NotificationService.m29359g(this.f1765n, c0358h);
            }
        }, j8);
    }

    /* JADX INFO: renamed from: m */
    private void m29365m(final C0358h c0358h, long j8) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: E6.k
            @Override // java.lang.Runnable
            public final void run() {
                NotificationService.m29353a(this.f1763n, c0358h);
            }
        }, j8);
    }

    /* JADX INFO: renamed from: n */
    private void m29366n(final String str, long j8) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: E6.j
            @Override // java.lang.Runnable
            public final void run() {
                NotificationService.m29355c(this.f1761n, str);
            }
        }, j8);
    }

    /* JADX INFO: renamed from: o */
    private void m29367o(final String str, long j8) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: E6.m
            @Override // java.lang.Runnable
            public final void run() {
                NotificationService.m29358f(this.f1767n, str);
            }
        }, j8);
    }

    /* JADX INFO: renamed from: p */
    private void m29368p(C0358h c0358h, Long l8) {
        if (this.f25966z) {
            int i8 = this.f25965y;
            if (i8 == 0) {
                m29367o(c0358h.m1531j(), l8.longValue());
                return;
            } else {
                if (i8 == 1) {
                    m29365m(c0358h, l8.longValue());
                    return;
                }
                return;
            }
        }
        int i9 = this.f25965y;
        if (i9 == 0) {
            m29366n(c0358h.m1531j(), l8.longValue());
        } else if (i9 == 1) {
            m29364l(c0358h, l8.longValue());
        }
    }

    /* JADX INFO: renamed from: r */
    private void m29369r() {
        this.f25957q = AppDatabase.m28918c0(this.f25954n).mo28919a0().mo37210d(EnumC7932i.CHANNEL.name());
    }

    @Override // android.app.Service, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d("NotificationService", "onCreate: ");
        if (f25949D.get()) {
            return;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            Notification notificationM801b = new AbstractC0218g.d(this.f25954n, "S0undTVNotification").m807i(getString(AbstractC5844p.f26066U)).m806h(getString(AbstractC5844p.f26063T)).m810m(AbstractC5841m.f25734E).m801b();
            try {
                if (i8 >= 29) {
                    startForeground(1, notificationM801b, 1);
                } else {
                    startForeground(1, notificationM801b);
                }
            } catch (Exception e9) {
                Log.d("NotificationService", "onCreate: startForeground rejected: " + e9);
                AbstractC1642e.m7753b(e9);
                stopSelf();
                return;
            }
        }
        m29370q();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.d("NotificationService", "onDestroy");
        f25949D = new AtomicBoolean(false);
        f25950E = new AtomicBoolean(false);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        return 2;
    }

    /* JADX INFO: renamed from: q */
    public void m29370q() {
        Log.d("NotificationService", "serviceWork: started");
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: E6.g
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                NotificationService.m29354b(this.f1757a);
            }
        });
    }
}
