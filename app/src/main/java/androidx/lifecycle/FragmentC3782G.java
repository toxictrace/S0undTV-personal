package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class FragmentC3782G extends Fragment {

    /* JADX INFO: renamed from: o */
    public static final b f17224o = new b(null);

    /* JADX INFO: renamed from: n */
    private a f17225n;

    /* JADX INFO: renamed from: androidx.lifecycle.G$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo18914b();

        /* JADX INFO: renamed from: c */
        void mo18915c();

        /* JADX INFO: renamed from: d */
        void mo18916d();
    }

    /* JADX INFO: renamed from: androidx.lifecycle.G$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m18923a(Activity activity, AbstractC3816m.a aVar) {
            AbstractC6232n.m31003e(activity, "activity");
            AbstractC6232n.m31003e(aVar, "event");
            if (activity instanceof InterfaceC3820q) {
                AbstractC3816m abstractC3816mMo14807s = ((InterfaceC3820q) activity).mo14807s();
                if (abstractC3816mMo14807s instanceof C3823t) {
                    ((C3823t) abstractC3816mMo14807s).m19038l(aVar);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final FragmentC3782G m18924b(Activity activity) {
            AbstractC6232n.m31003e(activity, "<this>");
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            AbstractC6232n.m31001c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            return (FragmentC3782G) fragmentFindFragmentByTag;
        }

        /* JADX INFO: renamed from: c */
        public final void m18925c(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
            if (Build.VERSION.SDK_INT >= 29) {
                c.Companion.m18926a(activity);
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
                fragmentManager.beginTransaction().add(new FragmentC3782G(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
                fragmentManager.executePendingTransactions();
            }
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.G$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements Application.ActivityLifecycleCallbacks {
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: androidx.lifecycle.G$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final void m18926a(Activity activity) {
                AbstractC6232n.m31003e(activity, "activity");
                activity.registerActivityLifecycleCallbacks(new c());
            }

            private a() {
            }
        }

        public static final void registerIn(Activity activity) {
            Companion.m18926a(activity);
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
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            AbstractC6232n.m31003e(activity, "activity");
            FragmentC3782G.f17224o.m18923a(activity, AbstractC3816m.a.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
            FragmentC3782G.f17224o.m18923a(activity, AbstractC3816m.a.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
            FragmentC3782G.f17224o.m18923a(activity, AbstractC3816m.a.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
            FragmentC3782G.f17224o.m18923a(activity, AbstractC3816m.a.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
            FragmentC3782G.f17224o.m18923a(activity, AbstractC3816m.a.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
            FragmentC3782G.f17224o.m18923a(activity, AbstractC3816m.a.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AbstractC6232n.m31003e(activity, "activity");
            AbstractC6232n.m31003e(bundle, "bundle");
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

    /* JADX INFO: renamed from: a */
    private final void m18917a(AbstractC3816m.a aVar) {
        if (Build.VERSION.SDK_INT < 29) {
            b bVar = f17224o;
            Activity activity = getActivity();
            AbstractC6232n.m31002d(activity, "getActivity(...)");
            bVar.m18923a(activity, aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m18918b(a aVar) {
        if (aVar != null) {
            aVar.mo18915c();
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m18919c(a aVar) {
        if (aVar != null) {
            aVar.mo18916d();
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m18920d(a aVar) {
        if (aVar != null) {
            aVar.mo18914b();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m18921e(Activity activity) {
        f17224o.m18925c(activity);
    }

    /* JADX INFO: renamed from: f */
    public final void m18922f(a aVar) {
        this.f17225n = aVar;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m18918b(this.f17225n);
        m18917a(AbstractC3816m.a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m18917a(AbstractC3816m.a.ON_DESTROY);
        this.f17225n = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        m18917a(AbstractC3816m.a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m18919c(this.f17225n);
        m18917a(AbstractC3816m.a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m18920d(this.f17225n);
        m18917a(AbstractC3816m.a.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        m18917a(AbstractC3816m.a.ON_STOP);
    }
}
