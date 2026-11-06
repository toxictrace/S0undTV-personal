package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3780E implements InterfaceC3820q {

    /* JADX INFO: renamed from: v */
    public static final b f17210v = new b(null);

    /* JADX INFO: renamed from: w */
    private static final C3780E f17211w = new C3780E();

    /* JADX INFO: renamed from: n */
    private int f17212n;

    /* JADX INFO: renamed from: o */
    private int f17213o;

    /* JADX INFO: renamed from: r */
    private Handler f17216r;

    /* JADX INFO: renamed from: p */
    private boolean f17214p = true;

    /* JADX INFO: renamed from: q */
    private boolean f17215q = true;

    /* JADX INFO: renamed from: s */
    private final C3823t f17217s = new C3823t(this);

    /* JADX INFO: renamed from: t */
    private final Runnable f17218t = new Runnable() { // from class: androidx.lifecycle.D
        @Override // java.lang.Runnable
        public final void run() {
            C3780E.m18902j(this.f17209n);
        }
    };

    /* JADX INFO: renamed from: u */
    private final FragmentC3782G.a f17219u = new d();

    /* JADX INFO: renamed from: androidx.lifecycle.E$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f17220a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public static final void m18911a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            AbstractC6232n.m31003e(activity, "activity");
            AbstractC6232n.m31003e(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.E$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC3820q m18912a() {
            return C3780E.f17211w;
        }

        /* JADX INFO: renamed from: b */
        public final void m18913b(Context context) {
            AbstractC6232n.m31003e(context, "context");
            C3780E.f17211w.m18908i(context);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.E$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends AbstractC3811h {

        /* JADX INFO: renamed from: androidx.lifecycle.E$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a extends AbstractC3811h {
            final /* synthetic */ C3780E this$0;

            a(C3780E c3780e) {
                this.this$0 = c3780e;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                AbstractC6232n.m31003e(activity, "activity");
                this.this$0.m18905f();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                AbstractC6232n.m31003e(activity, "activity");
                this.this$0.m18906g();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.AbstractC3811h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC6232n.m31003e(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                FragmentC3782G.f17224o.m18924b(activity).m18922f(C3780E.this.f17219u);
            }
        }

        @Override // androidx.lifecycle.AbstractC3811h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
            C3780E.this.m18904e();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            AbstractC6232n.m31003e(activity, "activity");
            a.m18911a(activity, new a(C3780E.this));
        }

        @Override // androidx.lifecycle.AbstractC3811h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AbstractC6232n.m31003e(activity, "activity");
            C3780E.this.m18907h();
        }
    }

    private C3780E() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m18902j(C3780E c3780e) {
        c3780e.m18909k();
        c3780e.m18910l();
    }

    /* JADX INFO: renamed from: n */
    public static final InterfaceC3820q m18903n() {
        return f17210v.m18912a();
    }

    /* JADX INFO: renamed from: e */
    public final void m18904e() {
        int i8 = this.f17213o - 1;
        this.f17213o = i8;
        if (i8 == 0) {
            Handler handler = this.f17216r;
            AbstractC6232n.m31000b(handler);
            handler.postDelayed(this.f17218t, 700L);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m18905f() {
        int i8 = this.f17213o + 1;
        this.f17213o = i8;
        if (i8 == 1) {
            if (this.f17214p) {
                this.f17217s.m19038l(AbstractC3816m.a.ON_RESUME);
                this.f17214p = false;
            } else {
                Handler handler = this.f17216r;
                AbstractC6232n.m31000b(handler);
                handler.removeCallbacks(this.f17218t);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m18906g() {
        int i8 = this.f17212n + 1;
        this.f17212n = i8;
        if (i8 == 1 && this.f17215q) {
            this.f17217s.m19038l(AbstractC3816m.a.ON_START);
            this.f17215q = false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m18907h() {
        this.f17212n--;
        m18910l();
    }

    /* JADX INFO: renamed from: i */
    public final void m18908i(Context context) {
        AbstractC6232n.m31003e(context, "context");
        this.f17216r = new Handler();
        this.f17217s.m19038l(AbstractC3816m.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        AbstractC6232n.m31001c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    /* JADX INFO: renamed from: k */
    public final void m18909k() {
        if (this.f17213o == 0) {
            this.f17214p = true;
            this.f17217s.m19038l(AbstractC3816m.a.ON_PAUSE);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m18910l() {
        if (this.f17212n == 0 && this.f17214p) {
            this.f17217s.m19038l(AbstractC3816m.a.ON_STOP);
            this.f17215q = true;
        }
    }

    @Override // androidx.lifecycle.InterfaceC3820q
    /* JADX INFO: renamed from: s */
    public AbstractC3816m mo14807s() {
        return this.f17217s;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.E$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d implements FragmentC3782G.a {
        d() {
        }

        @Override // androidx.lifecycle.FragmentC3782G.a
        /* JADX INFO: renamed from: b */
        public void mo18914b() {
            C3780E.this.m18906g();
        }

        @Override // androidx.lifecycle.FragmentC3782G.a
        /* JADX INFO: renamed from: d */
        public void mo18916d() {
            C3780E.this.m18905f();
        }

        @Override // androidx.lifecycle.FragmentC3782G.a
        /* JADX INFO: renamed from: c */
        public void mo18915c() {
        }
    }
}
