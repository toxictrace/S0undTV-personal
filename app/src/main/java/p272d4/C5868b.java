package p272d4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.util.AbstractC4477l;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p239a4.AbstractC3261n;
import p239a4.InterfaceC3258l0;
import p282e4.C5986e;

/* JADX INFO: renamed from: d4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5868b {

    /* JADX INFO: renamed from: b */
    private static final Object f26293b = new Object();

    /* JADX INFO: renamed from: c */
    private static volatile C5868b f26294c;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f26295a = new ConcurrentHashMap();

    private C5868b() {
    }

    /* JADX INFO: renamed from: b */
    public static C5868b m29429b() {
        if (f26294c == null) {
            synchronized (f26293b) {
                try {
                    if (f26294c == null) {
                        f26294c = new C5868b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C5868b c5868b = f26294c;
        AbstractC3261n.m14643j(c5868b);
        return c5868b;
    }

    /* JADX INFO: renamed from: e */
    private static void m29430e(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    private final boolean m29431f(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i8, boolean z8, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C5986e.m30038a(context).m30033b(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!m29432g(serviceConnection)) {
            return m29433h(context, intent, serviceConnection, i8, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.f26295a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        try {
            boolean zM29433h = m29433h(context, intent, serviceConnection, i8, executor);
            if (zM29433h) {
                return zM29433h;
            }
            this.f26295a.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th) {
            this.f26295a.remove(serviceConnection, serviceConnection);
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m29432g(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof InterfaceC3258l0);
    }

    /* JADX INFO: renamed from: h */
    private static final boolean m29433h(Context context, Intent intent, ServiceConnection serviceConnection, int i8, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!AbstractC4477l.m23464f() || executor == null) ? context.bindService(intent, serviceConnection, i8) : context.bindService(intent, i8, executor, serviceConnection);
    }

    /* JADX INFO: renamed from: a */
    public boolean m29434a(Context context, Intent intent, ServiceConnection serviceConnection, int i8) {
        return m29431f(context, context.getClass().getName(), intent, serviceConnection, i8, true, null);
    }

    /* JADX INFO: renamed from: c */
    public void m29435c(Context context, ServiceConnection serviceConnection) {
        if (!m29432g(serviceConnection) || !this.f26295a.containsKey(serviceConnection)) {
            m29430e(context, serviceConnection);
            return;
        }
        try {
            m29430e(context, (ServiceConnection) this.f26295a.get(serviceConnection));
        } finally {
            this.f26295a.remove(serviceConnection);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m29436d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i8, Executor executor) {
        return m29431f(context, str, intent, serviceConnection, 4225, true, executor);
    }
}
