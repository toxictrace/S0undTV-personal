package p051F5;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0507S implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: n */
    private final InterfaceC0509U f2201n;

    /* JADX INFO: renamed from: o */
    private boolean f2202o;

    public C0507S(InterfaceC0509U interfaceC0509U) {
        AbstractC6232n.m31003e(interfaceC0509U, "sharedSessionRepository");
        this.f2201n = interfaceC0509U;
        this.f2202o = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC6232n.m31003e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        AbstractC6232n.m31003e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AbstractC6232n.m31003e(activity, "activity");
        if (this.f2202o) {
            this.f2201n.mo2535b();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        AbstractC6232n.m31003e(activity, "activity");
        if (this.f2202o) {
            this.f2201n.mo2536c();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        AbstractC6232n.m31003e(activity, "activity");
        AbstractC6232n.m31003e(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        AbstractC6232n.m31003e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AbstractC6232n.m31003e(activity, "activity");
    }
}
