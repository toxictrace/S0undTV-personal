package p229Z3;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.util.AbstractC4480o;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Z3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C3088c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: r */
    private static final ComponentCallbacks2C3088c f12783r = new ComponentCallbacks2C3088c();

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f12784n = new AtomicBoolean();

    /* JADX INFO: renamed from: o */
    private final AtomicBoolean f12785o = new AtomicBoolean();

    /* JADX INFO: renamed from: p */
    private final ArrayList f12786p = new ArrayList();

    /* JADX INFO: renamed from: q */
    private boolean f12787q = false;

    /* JADX INFO: renamed from: Z3.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10315a(boolean z8);
    }

    private ComponentCallbacks2C3088c() {
    }

    /* JADX INFO: renamed from: b */
    public static ComponentCallbacks2C3088c m14109b() {
        return f12783r;
    }

    /* JADX INFO: renamed from: c */
    public static void m14110c(Application application) {
        ComponentCallbacks2C3088c componentCallbacks2C3088c = f12783r;
        synchronized (componentCallbacks2C3088c) {
            try {
                if (!componentCallbacks2C3088c.f12787q) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C3088c);
                    application.registerComponentCallbacks(componentCallbacks2C3088c);
                    componentCallbacks2C3088c.f12787q = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m14111f(boolean z8) {
        synchronized (f12783r) {
            try {
                ArrayList arrayList = this.f12786p;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((a) obj).mo10315a(z8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14112a(a aVar) {
        synchronized (f12783r) {
            this.f12786p.add(aVar);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m14113d() {
        return this.f12784n.get();
    }

    /* JADX INFO: renamed from: e */
    public boolean m14114e(boolean z8) {
        if (!this.f12785o.get()) {
            if (AbstractC4480o.m23470b()) {
                return z8;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f12785o.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f12784n.set(true);
            }
        }
        return m14113d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f12785o;
        boolean zCompareAndSet = this.f12784n.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m14111f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f12785o;
        boolean zCompareAndSet = this.f12784n.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m14111f(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i8) {
        if (i8 == 20 && this.f12784n.compareAndSet(false, true)) {
            this.f12785o.set(true);
            m14111f(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
