package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4903t1 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C4912u1 f21574n;

    C4903t1(C4912u1 c4912u1) {
        Objects.requireNonNull(c4912u1);
        this.f21574n = c4912u1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f21574n.m24945f(new C4831l1(this, bundle, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f21574n.m24945f(new C4885r1(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f21574n.m24945f(new C4858o1(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f21574n.m24945f(new C4849n1(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        this.f21574n.m24945f(new C4876q1(this, activity, binderC4902t0));
        Bundle bundleM24849c0 = binderC4902t0.m24849c0(50L);
        if (bundleM24849c0 != null) {
            bundle.putAll(bundleM24849c0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f21574n.m24945f(new C4840m1(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f21574n.m24945f(new C4867p1(this, activity));
    }
}
