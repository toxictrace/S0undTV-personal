package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC3787L;
import androidx.lifecycle.AbstractC3802a0;
import androidx.lifecycle.AbstractC3804b0;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.C3791P;
import androidx.lifecycle.C3796V;
import androidx.lifecycle.C3798X;
import androidx.lifecycle.C3823t;
import androidx.lifecycle.FragmentC3782G;
import androidx.lifecycle.InterfaceC3799Y;
import androidx.lifecycle.InterfaceC3814k;
import androidx.lifecycle.InterfaceC3818o;
import androidx.lifecycle.InterfaceC3820q;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p018C.AbstractActivityC0215d;
import p018C.AbstractC0212a;
import p018C.AbstractC0213b;
import p018C.C0216e;
import p018C.C0225n;
import p018C.InterfaceC0222k;
import p018C.InterfaceC0223l;
import p027D.InterfaceC0276d;
import p027D.InterfaceC0277e;
import p126O.InterfaceC1763a;
import p135P.C1936z;
import p135P.InterfaceC1833B;
import p135P.InterfaceC1934y;
import p160R6.C2267A;
import p209X1.AbstractC2793m;
import p209X1.C2786f;
import p209X1.C2788h;
import p209X1.InterfaceC2789i;
import p267d.C5851a;
import p267d.InterfaceC5852b;
import p277e.AbstractC5950d;
import p277e.C5952f;
import p277e.InterfaceC5951e;
import p287f.AbstractC6047a;
import p290f2.AbstractC6061a;
import p295f7.InterfaceC6112a;
import p445w0.AbstractC7657a;
import p445w0.C7658b;

/* JADX INFO: renamed from: androidx.activity.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC3315h extends AbstractActivityC0215d implements InterfaceC3820q, InterfaceC3799Y, InterfaceC3814k, InterfaceC2789i, InterfaceC3328u, InterfaceC5951e, InterfaceC0276d, InterfaceC0277e, InterfaceC0222k, InterfaceC0223l, InterfaceC1934y, InterfaceC3322o {

    /* JADX INFO: renamed from: A */
    private final AbstractC5950d f13351A;

    /* JADX INFO: renamed from: B */
    private final CopyOnWriteArrayList f13352B;

    /* JADX INFO: renamed from: C */
    private final CopyOnWriteArrayList f13353C;

    /* JADX INFO: renamed from: D */
    private final CopyOnWriteArrayList f13354D;

    /* JADX INFO: renamed from: E */
    private final CopyOnWriteArrayList f13355E;

    /* JADX INFO: renamed from: F */
    private final CopyOnWriteArrayList f13356F;

    /* JADX INFO: renamed from: G */
    private boolean f13357G;

    /* JADX INFO: renamed from: H */
    private boolean f13358H;

    /* JADX INFO: renamed from: p */
    final C5851a f13359p = new C5851a();

    /* JADX INFO: renamed from: q */
    private final C1936z f13360q = new C1936z(new Runnable() { // from class: androidx.activity.d
        @Override // java.lang.Runnable
        public final void run() {
            this.f13347n.m14800F();
        }
    });

    /* JADX INFO: renamed from: r */
    private final C3823t f13361r = new C3823t(this);

    /* JADX INFO: renamed from: s */
    final C2788h f13362s;

    /* JADX INFO: renamed from: t */
    private C3798X f13363t;

    /* JADX INFO: renamed from: u */
    private C3796V.c f13364u;

    /* JADX INFO: renamed from: v */
    private C3326s f13365v;

    /* JADX INFO: renamed from: w */
    final j f13366w;

    /* JADX INFO: renamed from: x */
    final C3321n f13367x;

    /* JADX INFO: renamed from: y */
    private int f13368y;

    /* JADX INFO: renamed from: z */
    private final AtomicInteger f13369z;

    /* JADX INFO: renamed from: androidx.activity.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5950d {

        /* JADX INFO: renamed from: androidx.activity.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class RunnableC8085a implements Runnable {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ int f13371n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ AbstractC6047a.a f13372o;

            RunnableC8085a(int i8, AbstractC6047a.a aVar) {
                this.f13371n = i8;
                this.f13372o = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.m29876c(this.f13371n, this.f13372o.m30513a());
            }
        }

        /* JADX INFO: renamed from: androidx.activity.h$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b implements Runnable {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ int f13374n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ IntentSender.SendIntentException f13375o;

            b(int i8, IntentSender.SendIntentException sendIntentException) {
                this.f13374n = i8;
                this.f13375o = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.m29875b(this.f13374n, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f13375o));
            }
        }

        a() {
        }

        @Override // p277e.AbstractC5950d
        /* JADX INFO: renamed from: f */
        public void mo14808f(int i8, AbstractC6047a abstractC6047a, Object obj, AbstractC0213b abstractC0213b) {
            Bundle bundleExtra;
            int i9;
            AbstractActivityC3315h abstractActivityC3315h = AbstractActivityC3315h.this;
            AbstractC6047a.a aVarMo30512b = abstractC6047a.mo30512b(abstractActivityC3315h, obj);
            if (aVarMo30512b != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC8085a(i8, aVarMo30512b));
                return;
            }
            Intent intentMo17439a = abstractC6047a.mo17439a(abstractActivityC3315h, obj);
            if (intentMo17439a.getExtras() != null && intentMo17439a.getExtras().getClassLoader() == null) {
                intentMo17439a.setExtrasClassLoader(abstractActivityC3315h.getClassLoader());
            }
            if (intentMo17439a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleExtra = intentMo17439a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentMo17439a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleExtra = null;
            }
            Bundle bundle = bundleExtra;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo17439a.getAction())) {
                String[] stringArrayExtra = intentMo17439a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                AbstractC0212a.m763o(abstractActivityC3315h, stringArrayExtra, i8);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo17439a.getAction())) {
                AbstractC0212a.m765q(abstractActivityC3315h, intentMo17439a, i8, bundle);
                return;
            }
            C5952f c5952f = (C5952f) intentMo17439a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i9 = i8;
                try {
                    AbstractC0212a.m766r(abstractActivityC3315h, c5952f.m29887e(), i9, c5952f.m29884a(), c5952f.m29885c(), c5952f.m29886d(), 0, bundle);
                } catch (IntentSender.SendIntentException e9) {
                    e = e9;
                    new Handler(Looper.getMainLooper()).post(new b(i9, e));
                }
            } catch (IntentSender.SendIntentException e10) {
                e = e10;
                i9 = i8;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements InterfaceC3818o {
        b() {
        }

        @Override // androidx.lifecycle.InterfaceC3818o
        /* JADX INFO: renamed from: c */
        public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            if (aVar == AbstractC3816m.a.ON_STOP) {
                Window window = AbstractActivityC3315h.this.getWindow();
                View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                if (viewPeekDecorView != null) {
                    g.m14809a(viewPeekDecorView);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements InterfaceC3818o {
        c() {
        }

        @Override // androidx.lifecycle.InterfaceC3818o
        /* JADX INFO: renamed from: c */
        public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            if (aVar == AbstractC3816m.a.ON_DESTROY) {
                AbstractActivityC3315h.this.f13359p.m29382b();
                if (!AbstractActivityC3315h.this.isChangingConfigurations()) {
                    AbstractActivityC3315h.this.mo14806k().m18975a();
                }
                AbstractActivityC3315h.this.f13366w.mo14812n();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements InterfaceC3818o {
        d() {
        }

        @Override // androidx.lifecycle.InterfaceC3818o
        /* JADX INFO: renamed from: c */
        public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            AbstractActivityC3315h.this.m14798D();
            AbstractActivityC3315h.this.mo14807s().mo19019c(this);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractActivityC3315h.super.onBackPressed();
            } catch (IllegalStateException e9) {
                if (!TextUtils.equals(e9.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e9;
                }
            } catch (NullPointerException e10) {
                if (!TextUtils.equals(e10.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e10;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f implements InterfaceC3818o {
        f() {
        }

        @Override // androidx.lifecycle.InterfaceC3818o
        /* JADX INFO: renamed from: c */
        public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            if (aVar != AbstractC3816m.a.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                return;
            }
            AbstractActivityC3315h.this.f13365v.m14851n(h.m14810a((AbstractActivityC3315h) interfaceC3820q));
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class g {
        /* JADX INFO: renamed from: a */
        static void m14809a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class h {
        /* JADX INFO: renamed from: a */
        static OnBackInvokedDispatcher m14810a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class i {

        /* JADX INFO: renamed from: a */
        Object f13382a;

        /* JADX INFO: renamed from: b */
        C3798X f13383b;

        i() {
        }
    }

    /* JADX INFO: renamed from: androidx.activity.h$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface j extends Executor {
        /* JADX INFO: renamed from: D0 */
        void mo14811D0(View view);

        /* JADX INFO: renamed from: n */
        void mo14812n();
    }

    /* JADX INFO: renamed from: androidx.activity.h$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class k implements j, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: o */
        Runnable f13385o;

        /* JADX INFO: renamed from: n */
        final long f13384n = SystemClock.uptimeMillis() + 10000;

        /* JADX INFO: renamed from: p */
        boolean f13386p = false;

        k() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m14813a(k kVar) {
            Runnable runnable = kVar.f13385o;
            if (runnable != null) {
                runnable.run();
                kVar.f13385o = null;
            }
        }

        @Override // androidx.activity.AbstractActivityC3315h.j
        /* JADX INFO: renamed from: D0 */
        public void mo14811D0(View view) {
            if (this.f13386p) {
                return;
            }
            this.f13386p = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f13385o = runnable;
            View decorView = AbstractActivityC3315h.this.getWindow().getDecorView();
            if (!this.f13386p) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractActivityC3315h.k.m14813a(this.f13388n);
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // androidx.activity.AbstractActivityC3315h.j
        /* JADX INFO: renamed from: n */
        public void mo14812n() {
            AbstractActivityC3315h.this.getWindow().getDecorView().removeCallbacks(this);
            AbstractActivityC3315h.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f13385o;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f13384n) {
                    this.f13386p = false;
                    AbstractActivityC3315h.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f13385o = null;
            if (AbstractActivityC3315h.this.f13367x.m14822c()) {
                this.f13386p = false;
                AbstractActivityC3315h.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractActivityC3315h.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public AbstractActivityC3315h() {
        C2788h c2788hM13189a = C2788h.m13189a(this);
        this.f13362s = c2788hM13189a;
        this.f13365v = null;
        j jVarM14790C = m14790C();
        this.f13366w = jVarM14790C;
        this.f13367x = new C3321n(jVarM14790C, new InterfaceC6112a() { // from class: androidx.activity.e
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return AbstractActivityC3315h.m14793x(this.f13348n);
            }
        });
        this.f13369z = new AtomicInteger();
        this.f13351A = new a();
        this.f13352B = new CopyOnWriteArrayList();
        this.f13353C = new CopyOnWriteArrayList();
        this.f13354D = new CopyOnWriteArrayList();
        this.f13355E = new CopyOnWriteArrayList();
        this.f13356F = new CopyOnWriteArrayList();
        this.f13357G = false;
        this.f13358H = false;
        if (mo14807s() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        int i8 = Build.VERSION.SDK_INT;
        mo14807s().mo19017a(new b());
        mo14807s().mo19017a(new c());
        mo14807s().mo19017a(new d());
        c2788hM13189a.m13191c();
        AbstractC3787L.m18935c(this);
        if (i8 <= 23) {
            mo14807s().mo19017a(new C3323p(this));
        }
        mo13197m().m13186c("android:support:activity-result", new C2786f.b() { // from class: androidx.activity.f
            @Override // p209X1.C2786f.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo13173a() {
                return AbstractActivityC3315h.m14792w(this.f13349a);
            }
        });
        m14796A(new InterfaceC5852b() { // from class: androidx.activity.g
            @Override // p267d.InterfaceC5852b
            /* JADX INFO: renamed from: a */
            public final void mo14789a(Context context) {
                AbstractActivityC3315h.m14791v(this.f13350a, context);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    private j m14790C() {
        return new k();
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m14791v(AbstractActivityC3315h abstractActivityC3315h, Context context) {
        Bundle bundleM13184a = abstractActivityC3315h.mo13197m().m13184a("android:support:activity-result");
        if (bundleM13184a != null) {
            abstractActivityC3315h.f13351A.m29877g(bundleM13184a);
        }
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ Bundle m14792w(AbstractActivityC3315h abstractActivityC3315h) {
        abstractActivityC3315h.getClass();
        Bundle bundle = new Bundle();
        abstractActivityC3315h.f13351A.m29878h(bundle);
        return bundle;
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ C2267A m14793x(AbstractActivityC3315h abstractActivityC3315h) {
        abstractActivityC3315h.reportFullyDrawn();
        return null;
    }

    /* JADX INFO: renamed from: A */
    public final void m14796A(InterfaceC5852b interfaceC5852b) {
        this.f13359p.m29381a(interfaceC5852b);
    }

    /* JADX INFO: renamed from: B */
    public final void m14797B(InterfaceC1763a interfaceC1763a) {
        this.f13354D.add(interfaceC1763a);
    }

    /* JADX INFO: renamed from: D */
    void m14798D() {
        if (this.f13363t == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this.f13363t = iVar.f13383b;
            }
            if (this.f13363t == null) {
                this.f13363t = new C3798X();
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public void m14799E() {
        AbstractC3802a0.m18981a(getWindow().getDecorView(), this);
        AbstractC3804b0.m18982a(getWindow().getDecorView(), this);
        AbstractC2793m.m13205a(getWindow().getDecorView(), this);
        AbstractC3331x.m14866a(getWindow().getDecorView(), this);
        AbstractC3330w.m14865a(getWindow().getDecorView(), this);
    }

    /* JADX INFO: renamed from: F */
    public void m14800F() {
        invalidateOptionsMenu();
    }

    /* JADX INFO: renamed from: G */
    public Object m14801G() {
        return null;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m14799E();
        this.f13366w.mo14811D0(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.activity.InterfaceC3328u
    /* JADX INFO: renamed from: b */
    public final C3326s mo14802b() {
        if (this.f13365v == null) {
            this.f13365v = new C3326s(new e());
            mo14807s().mo19017a(new f());
        }
        return this.f13365v;
    }

    @Override // p135P.InterfaceC1934y
    /* JADX INFO: renamed from: c */
    public void mo9253c(InterfaceC1833B interfaceC1833B) {
        this.f13360q.m9349f(interfaceC1833B);
    }

    @Override // androidx.lifecycle.InterfaceC3814k
    /* JADX INFO: renamed from: d */
    public C3796V.c mo14803d() {
        if (this.f13364u == null) {
            this.f13364u = new C3791P(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.f13364u;
    }

    @Override // androidx.lifecycle.InterfaceC3814k
    /* JADX INFO: renamed from: e */
    public AbstractC7657a mo14804e() {
        C7658b c7658b = new C7658b();
        if (getApplication() != null) {
            c7658b.m35327c(C3796V.a.f17262g, getApplication());
        }
        c7658b.m35327c(AbstractC3787L.f17233a, this);
        c7658b.m35327c(AbstractC3787L.f17234b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            c7658b.m35327c(AbstractC3787L.f17235c, getIntent().getExtras());
        }
        return c7658b;
    }

    @Override // p018C.InterfaceC0223l
    /* JADX INFO: renamed from: f */
    public final void mo851f(InterfaceC1763a interfaceC1763a) {
        this.f13356F.add(interfaceC1763a);
    }

    @Override // p027D.InterfaceC0277e
    /* JADX INFO: renamed from: g */
    public final void mo1212g(InterfaceC1763a interfaceC1763a) {
        this.f13353C.add(interfaceC1763a);
    }

    @Override // p135P.InterfaceC1934y
    /* JADX INFO: renamed from: h */
    public void mo9254h(InterfaceC1833B interfaceC1833B) {
        this.f13360q.m9344a(interfaceC1833B);
    }

    @Override // p277e.InterfaceC5951e
    /* JADX INFO: renamed from: i */
    public final AbstractC5950d mo14805i() {
        return this.f13351A;
    }

    @Override // p027D.InterfaceC0277e
    /* JADX INFO: renamed from: j */
    public final void mo1213j(InterfaceC1763a interfaceC1763a) {
        this.f13353C.remove(interfaceC1763a);
    }

    @Override // androidx.lifecycle.InterfaceC3799Y
    /* JADX INFO: renamed from: k */
    public C3798X mo14806k() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        m14798D();
        return this.f13363t;
    }

    @Override // p027D.InterfaceC0276d
    /* JADX INFO: renamed from: l */
    public final void mo1210l(InterfaceC1763a interfaceC1763a) {
        this.f13352B.add(interfaceC1763a);
    }

    @Override // p209X1.InterfaceC2789i
    /* JADX INFO: renamed from: m */
    public final C2786f mo13197m() {
        return this.f13362s.m13190b();
    }

    @Override // p018C.InterfaceC0222k
    /* JADX INFO: renamed from: o */
    public final void mo849o(InterfaceC1763a interfaceC1763a) {
        this.f13355E.remove(interfaceC1763a);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i8, int i9, Intent intent) {
        if (this.f13351A.m29875b(i8, i9, intent)) {
            return;
        }
        super.onActivityResult(i8, i9, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mo14802b().m14850k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f13352B.iterator();
        while (it.hasNext()) {
            ((InterfaceC1763a) it.next()).accept(configuration);
        }
    }

    @Override // p018C.AbstractActivityC0215d, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f13362s.m13192d(bundle);
        this.f13359p.m29383c(this);
        super.onCreate(bundle);
        FragmentC3782G.m18921e(this);
        int i8 = this.f13368y;
        if (i8 != 0) {
            setContentView(i8);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i8, Menu menu) {
        if (i8 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i8, menu);
        this.f13360q.m9345b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i8, MenuItem menuItem) {
        if (super.onMenuItemSelected(i8, menuItem)) {
            return true;
        }
        if (i8 == 0) {
            return this.f13360q.m9347d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z8) {
        if (this.f13357G) {
            return;
        }
        Iterator it = this.f13355E.iterator();
        while (it.hasNext()) {
            ((InterfaceC1763a) it.next()).accept(new C0216e(z8));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f13354D.iterator();
        while (it.hasNext()) {
            ((InterfaceC1763a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i8, Menu menu) {
        this.f13360q.m9346c(menu);
        super.onPanelClosed(i8, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z8) {
        if (this.f13358H) {
            return;
        }
        Iterator it = this.f13356F.iterator();
        while (it.hasNext()) {
            ((InterfaceC1763a) it.next()).accept(new C0225n(z8));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i8, View view, Menu menu) {
        if (i8 != 0) {
            return true;
        }
        super.onPreparePanel(i8, view, menu);
        this.f13360q.m9348e(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        if (this.f13351A.m29875b(i8, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i8, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        Object objM14801G = m14801G();
        C3798X c3798x = this.f13363t;
        if (c3798x == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            c3798x = iVar.f13383b;
        }
        if (c3798x == null && objM14801G == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.f13382a = objM14801G;
        iVar2.f13383b = c3798x;
        return iVar2;
    }

    @Override // p018C.AbstractActivityC0215d, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        AbstractC3816m abstractC3816mMo14807s = mo14807s();
        if (abstractC3816mMo14807s instanceof C3823t) {
            ((C3823t) abstractC3816mMo14807s).m19039o(AbstractC3816m.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f13362s.m13193e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i8) {
        super.onTrimMemory(i8);
        Iterator it = this.f13353C.iterator();
        while (it.hasNext()) {
            ((InterfaceC1763a) it.next()).accept(Integer.valueOf(i8));
        }
    }

    @Override // p018C.InterfaceC0222k
    /* JADX INFO: renamed from: p */
    public final void mo850p(InterfaceC1763a interfaceC1763a) {
        this.f13355E.add(interfaceC1763a);
    }

    @Override // p018C.InterfaceC0223l
    /* JADX INFO: renamed from: q */
    public final void mo852q(InterfaceC1763a interfaceC1763a) {
        this.f13356F.remove(interfaceC1763a);
    }

    @Override // p027D.InterfaceC0276d
    /* JADX INFO: renamed from: r */
    public final void mo1211r(InterfaceC1763a interfaceC1763a) {
        this.f13352B.remove(interfaceC1763a);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (AbstractC6061a.m30572h()) {
                AbstractC6061a.m30567c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.f13367x.m14821b();
        } finally {
            AbstractC6061a.m30570f();
        }
    }

    @Override // androidx.lifecycle.InterfaceC3820q
    /* JADX INFO: renamed from: s */
    public AbstractC3816m mo14807s() {
        return this.f13361r;
    }

    @Override // android.app.Activity
    public void setContentView(int i8) {
        m14799E();
        this.f13366w.mo14811D0(getWindow().getDecorView());
        super.setContentView(i8);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i8) {
        super.startActivityForResult(intent, i8);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i8, Intent intent, int i9, int i10, int i11) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i8, Bundle bundle) {
        super.startActivityForResult(intent, i8, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i8, Intent intent, int i9, int i10, int i11, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z8, Configuration configuration) {
        this.f13357G = true;
        try {
            super.onMultiWindowModeChanged(z8, configuration);
            this.f13357G = false;
            Iterator it = this.f13355E.iterator();
            while (it.hasNext()) {
                ((InterfaceC1763a) it.next()).accept(new C0216e(z8, configuration));
            }
        } catch (Throwable th) {
            this.f13357G = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z8, Configuration configuration) {
        this.f13358H = true;
        try {
            super.onPictureInPictureModeChanged(z8, configuration);
            this.f13358H = false;
            Iterator it = this.f13356F.iterator();
            while (it.hasNext()) {
                ((InterfaceC1763a) it.next()).accept(new C0225n(z8, configuration));
            }
        } catch (Throwable th) {
            this.f13358H = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        m14799E();
        this.f13366w.mo14811D0(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m14799E();
        this.f13366w.mo14811D0(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
