package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.lifecycle.AbstractServiceC3826w;
import p320i2.AbstractC6340v;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends AbstractServiceC3826w implements C4214a.b {

    /* JADX INFO: renamed from: r */
    private static final String f19764r = AbstractC6340v.m31331i("SystemFgService");

    /* JADX INFO: renamed from: s */
    private static SystemForegroundService f19765s = null;

    /* JADX INFO: renamed from: o */
    private boolean f19766o;

    /* JADX INFO: renamed from: p */
    C4214a f19767p;

    /* JADX INFO: renamed from: q */
    NotificationManager f19768q;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4212a {
        /* JADX INFO: renamed from: a */
        static void m22163a(Service service, int i8, Notification notification, int i9) {
            service.startForeground(i8, notification, i9);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4213b {
        /* JADX INFO: renamed from: a */
        static void m22164a(Service service, int i8, Notification notification, int i9) {
            try {
                service.startForeground(i8, notification, i9);
            } catch (ForegroundServiceStartNotAllowedException e9) {
                AbstractC6340v.m31329e().mo31340l(SystemForegroundService.f19764r, "Unable to start foreground service", e9);
            } catch (SecurityException e10) {
                AbstractC6340v.m31329e().mo31340l(SystemForegroundService.f19764r, "Unable to start foreground service", e10);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m22159g() {
        this.f19768q = (NotificationManager) getApplicationContext().getSystemService("notification");
        C4214a c4214a = new C4214a(getApplicationContext());
        this.f19767p = c4214a;
        c4214a.m22177o(this);
    }

    @Override // androidx.work.impl.foreground.C4214a.b
    /* JADX INFO: renamed from: c */
    public void mo22160c(int i8, int i9, Notification notification) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            C4213b.m22164a(this, i8, notification, i9);
        } else if (i10 >= 29) {
            C4212a.m22163a(this, i8, notification, i9);
        } else {
            startForeground(i8, notification);
        }
    }

    @Override // androidx.work.impl.foreground.C4214a.b
    /* JADX INFO: renamed from: d */
    public void mo22161d(int i8, Notification notification) {
        this.f19768q.notify(i8, notification);
    }

    @Override // androidx.work.impl.foreground.C4214a.b
    /* JADX INFO: renamed from: e */
    public void mo22162e(int i8) {
        this.f19768q.cancel(i8);
    }

    @Override // androidx.lifecycle.AbstractServiceC3826w, android.app.Service
    public void onCreate() {
        super.onCreate();
        f19765s = this;
        m22159g();
    }

    @Override // androidx.lifecycle.AbstractServiceC3826w, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f19767p.m22174l();
    }

    @Override // androidx.lifecycle.AbstractServiceC3826w, android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        super.onStartCommand(intent, i8, i9);
        if (this.f19766o) {
            AbstractC6340v.m31329e().mo31336f(f19764r, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f19767p.m22174l();
            m22159g();
            this.f19766o = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f19767p.m22175m(intent);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int i8) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f19767p.m22176n(i8, 2048);
    }

    @Override // androidx.work.impl.foreground.C4214a.b
    public void stop() {
        this.f19766o = true;
        AbstractC6340v.m31329e().mo31332a(f19764r, "Shutting down.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f19765s = null;
        stopSelf();
    }

    public void onTimeout(int i8, int i9) {
        this.f19767p.m22176n(i8, i9);
    }
}
