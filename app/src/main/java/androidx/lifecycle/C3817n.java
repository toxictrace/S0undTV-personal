package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3817n {

    /* JADX INFO: renamed from: a */
    public static final C3817n f17302a = new C3817n();

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f17303b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: androidx.lifecycle.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC3811h {
        @Override // androidx.lifecycle.AbstractC3811h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC6232n.m31003e(activity, "activity");
            FragmentC3782G.f17224o.m18925c(activity);
        }
    }

    private C3817n() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m19026a(Context context) {
        AbstractC6232n.m31003e(context, "context");
        if (f17303b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        AbstractC6232n.m31001c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
