package com.s0und.s0undtv.service;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.text.format.Formatter;
import android.util.Log;
import com.s0und.s0undtv.AbstractC5841m;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.helpers.AbstractC5830b;
import com.s0und.s0undtv.service.AutoUpdateService;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p018C.AbstractC0218g;
import p043E6.C0416b;
import p043E6.C0429o;
import p089J7.C1332D;
import p089J7.C1334F;
import p089J7.C1336H;
import p089J7.InterfaceC1347e;
import p089J7.InterfaceC1348f;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1642e;
import p276d8.AbstractC5900N;
import p276d8.InterfaceC5922f;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class AutoUpdateService extends Service {

    /* JADX INFO: renamed from: r */
    private C1332D f26258r;

    /* JADX INFO: renamed from: u */
    private String f26261u;

    /* JADX INFO: renamed from: v */
    private boolean f26262v;

    /* JADX INFO: renamed from: p */
    private final String f26256p = "https://share.s0und.cloudns.cl/app-release.apk";

    /* JADX INFO: renamed from: q */
    private final int f26257q = 10;

    /* JADX INFO: renamed from: s */
    private String f26259s = "";

    /* JADX INFO: renamed from: t */
    Context f26260t = this;

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f26254n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o */
    private final AtomicBoolean f26255o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.s0und.s0undtv.service.AutoUpdateService$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5848a implements InterfaceC1348f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5849b f26263a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AutoUpdateService f26264b;

        C5848a(AutoUpdateService autoUpdateService, InterfaceC5849b interfaceC5849b) {
            this.f26263a = interfaceC5849b;
            this.f26264b = autoUpdateService;
        }

        @Override // p089J7.InterfaceC1348f
        /* JADX INFO: renamed from: a */
        public void mo1646a(InterfaceC1347e interfaceC1347e, C1336H c1336h) {
            File fileM29333a = AbstractC5830b.m29333a(this.f26264b.f26260t);
            if (fileM29333a == null) {
                this.f26263a.mo29378a(false, "");
                return;
            }
            File file = new File(fileM29333a, "update.apk");
            InterfaceC5922f interfaceC5922fM29562b = AbstractC5900N.m29562b(AbstractC5900N.m29566f(file));
            interfaceC5922fM29562b.mo29624P(c1336h.m5918b().mo5954m());
            interfaceC5922fM29562b.close();
            String shortFileSize = Formatter.formatShortFileSize(this.f26264b.f26260t, file.length());
            if (file.length() > 0) {
                this.f26263a.mo29378a(true, shortFileSize);
            } else {
                this.f26264b.f26259s = "file size is 0 bytes";
                this.f26263a.mo29378a(false, "");
            }
        }

        @Override // p089J7.InterfaceC1348f
        /* JADX INFO: renamed from: b */
        public void mo1647b(InterfaceC1347e interfaceC1347e, IOException iOException) {
            String message = iOException.getMessage();
            if (message != null) {
                new C0416b(this.f26264b.f26260t, message, new C0429o(20.0f, 5, 4000L), 1);
            }
            iOException.printStackTrace();
            AbstractC1642e.m7753b(iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.s0und.s0undtv.service.AutoUpdateService$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC5849b {
        /* JADX INFO: renamed from: a */
        void mo29378a(boolean z8, String str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29371a(AutoUpdateService autoUpdateService, String str) {
        autoUpdateService.getClass();
        new C0416b(autoUpdateService.f26260t, "Update downloaded: " + str, new C0429o(20.0f, 5, 4000L), 1);
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(AbstractC5830b.m29334b(autoUpdateService.f26260t), "application/vnd.android.package-archive");
            intent.setFlags(268435457);
            autoUpdateService.f26260t.startActivity(intent);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m29372b(AutoUpdateService autoUpdateService, boolean z8, String str) {
        if (z8) {
            autoUpdateService.m29377f(str);
        } else {
            autoUpdateService.getClass();
            new C0416b(autoUpdateService.f26260t, autoUpdateService.f26259s, new C0429o(20.0f, 5, 4000L), 1);
        }
        autoUpdateService.stopSelf();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m29373c(final AutoUpdateService autoUpdateService) {
        autoUpdateService.getClass();
        autoUpdateService.m29375e(new InterfaceC5849b() { // from class: com.s0und.s0undtv.service.a
            @Override // com.s0und.s0undtv.service.AutoUpdateService.InterfaceC5849b
            /* JADX INFO: renamed from: a */
            public final void mo29378a(boolean z8, String str) {
                AutoUpdateService.m29372b(this.f26265a, z8, str);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private void m29375e(InterfaceC5849b interfaceC5849b) {
        if (this.f26261u == null) {
            this.f26259s = "missing *.APK Url";
            interfaceC5849b.mo29378a(false, "");
            return;
        }
        try {
            this.f26258r = new C1332D();
            this.f26258r.mo5793a(new C1334F.a().m5894s(this.f26261u).m5878b()).mo6047k(new C5848a(this, interfaceC5849b));
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            stopSelf();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m29376g() {
        Log.d("S0undTV_AutoUpdateSrv", "serviceWork: start");
        this.f26254n.set(true);
        new C0416b(this.f26260t, getString(AbstractC5844p.f26020E1), new C0429o(20.0f, 5, 4000L), 1);
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: F6.b
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                AutoUpdateService.m29373c(this.f2360a);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public void m29377f(final String str) {
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: F6.c
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                AutoUpdateService.m29371a(this.f2361a, str);
            }
        });
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        int i8;
        super.onCreate();
        if (!this.f26254n.get() && (i8 = Build.VERSION.SDK_INT) >= 26) {
            Notification notificationM801b = new AbstractC0218g.d(this.f26260t, "S0undTVNotification").m807i("S0undTV AutoUpdate").m806h("Running...").m810m(AbstractC5841m.f25735F).m801b();
            try {
                if (i8 >= 29) {
                    startForeground(1, notificationM801b, 1);
                } else {
                    startForeground(1, notificationM801b);
                }
            } catch (Exception e9) {
                Log.d("S0undTV_AutoUpdateSrv", "onCreate: startForeground rejected: " + e9);
                AbstractC1642e.m7753b(e9);
                this.f26262v = true;
                stopSelf();
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        if (this.f26262v || intent == null) {
            Log.d("S0undTV_AutoUpdateSrv", "onStartCommand: aborting, rejected: " + this.f26262v);
            stopSelf();
            return 2;
        }
        this.f26261u = intent.getStringExtra("APK");
        Log.d("S0undTV_AutoUpdateSrv", "onStartCommand: " + this.f26261u);
        m29376g();
        return 2;
    }
}
