package p252b5;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p149Q4.C2178f;
import p221Y4.C2969g;
import p221Y4.C2974l;
import p221Y4.InterfaceC2963a;
import p230Z4.InterfaceC3113a;
import p240a5.InterfaceC3278a;
import p240a5.InterfaceC3279b;
import p262c5.C4355i;
import p273d5.C5874f;
import p273d5.C5884p;
import p313h5.C6276g;
import p332j5.InterfaceC6492j;
import p341k5.C6534a;
import p341k5.C6536c;
import p386p4.AbstractC6895l;

/* JADX INFO: renamed from: b5.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4255A {

    /* JADX INFO: renamed from: a */
    private final Context f19941a;

    /* JADX INFO: renamed from: b */
    private final C2178f f19942b;

    /* JADX INFO: renamed from: c */
    private final C4261G f19943c;

    /* JADX INFO: renamed from: f */
    private C4256B f19946f;

    /* JADX INFO: renamed from: g */
    private C4256B f19947g;

    /* JADX INFO: renamed from: h */
    private boolean f19948h;

    /* JADX INFO: renamed from: i */
    private C4302q f19949i;

    /* JADX INFO: renamed from: j */
    private final C4266L f19950j;

    /* JADX INFO: renamed from: k */
    private final C6276g f19951k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC3279b f19952l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC3113a f19953m;

    /* JADX INFO: renamed from: n */
    private final C4299n f19954n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2963a f19955o;

    /* JADX INFO: renamed from: p */
    private final C2974l f19956p;

    /* JADX INFO: renamed from: q */
    private final C4355i f19957q;

    /* JADX INFO: renamed from: e */
    private final long f19945e = System.currentTimeMillis();

    /* JADX INFO: renamed from: d */
    private final C4271Q f19944d = new C4271Q();

    public C4255A(C2178f c2178f, C4266L c4266l, InterfaceC2963a interfaceC2963a, C4261G c4261g, InterfaceC3279b interfaceC3279b, InterfaceC3113a interfaceC3113a, C6276g c6276g, C4299n c4299n, C2974l c2974l, C4355i c4355i) {
        this.f19942b = c2178f;
        this.f19943c = c4261g;
        this.f19941a = c2178f.m10307k();
        this.f19950j = c4266l;
        this.f19955o = interfaceC2963a;
        this.f19952l = interfaceC3279b;
        this.f19953m = interfaceC3113a;
        this.f19951k = c6276g;
        this.f19954n = c4299n;
        this.f19956p = c2974l;
        this.f19957q = c4355i;
    }

    /* JADX INFO: renamed from: i */
    private void m22350i() {
        try {
            this.f19948h = Boolean.TRUE.equals((Boolean) this.f19957q.f20252a.m22776d().submit(new Callable() { // from class: b5.u
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f20115a.f19949i.m22594r());
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f19948h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m22351k(InterfaceC6492j interfaceC6492j) {
        C4355i.m22781c();
        m22360s();
        try {
            try {
                this.f19952l.mo13395a(new InterfaceC3278a() { // from class: b5.x
                    @Override // p240a5.InterfaceC3278a
                    /* JADX INFO: renamed from: a */
                    public final void mo14679a(String str) {
                        this.f20121a.m22357p(str);
                    }
                });
                this.f19949i.m22587Q();
                if (!interfaceC6492j.mo31805b().f28627b.f28634a) {
                    C2969g.m13753f().m13754b("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f19949i.m22597y(interfaceC6492j)) {
                    C2969g.m13753f().m13762k("Previous sessions could not be finalized.");
                }
                this.f19949i.m22591U(interfaceC6492j.mo31804a());
                m22359r();
            } catch (Exception e9) {
                C2969g.m13753f().m13757e("Crashlytics encountered a problem during asynchronous initialization.", e9);
                m22359r();
            }
        } catch (Throwable th) {
            m22359r();
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m22352m(final InterfaceC6492j interfaceC6492j) {
        Future<?> futureSubmit = this.f19957q.f20252a.m22776d().submit(new Runnable() { // from class: b5.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f20119n.m22351k(interfaceC6492j);
            }
        });
        C2969g.m13753f().m13754b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e9) {
            C2969g.m13753f().m13757e("Crashlytics was interrupted during initialization.", e9);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            C2969g.m13753f().m13757e("Crashlytics encountered a problem during initialization.", e10);
        } catch (TimeoutException e11) {
            C2969g.m13753f().m13757e("Crashlytics timed out during initialization.", e11);
        }
    }

    /* JADX INFO: renamed from: n */
    public static String m22353n() {
        return "20.0.0";
    }

    /* JADX INFO: renamed from: o */
    static boolean m22354o(String str, boolean z8) {
        if (!z8) {
            C2969g.m13753f().m13760i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    /* JADX INFO: renamed from: j */
    boolean m22355j() {
        return this.f19946f.m22366c();
    }

    /* JADX INFO: renamed from: l */
    public AbstractC6895l m22356l(final InterfaceC6492j interfaceC6492j) {
        return this.f19957q.f20252a.m22777e(new Runnable() { // from class: b5.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f20108n.m22351k(interfaceC6492j);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public void m22357p(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f19945e;
        this.f19957q.f20252a.m22777e(new Runnable() { // from class: b5.v
            @Override // java.lang.Runnable
            public final void run() {
                C4255A c4255a = this.f20116n;
                c4255a.f19957q.f20253b.m22777e(new Runnable() { // from class: b5.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        c4255a.f19949i.m22593Y(j, str);
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public void m22358q(final Throwable th, final Map map) {
        this.f19957q.f20252a.m22777e(new Runnable() { // from class: b5.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f20122n.f19949i.m22592X(Thread.currentThread(), th, map);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    void m22359r() {
        C4355i.m22781c();
        try {
            if (this.f19946f.m22367d()) {
                return;
            }
            C2969g.m13753f().m13762k("Initialization marker file was not properly removed.");
        } catch (Exception e9) {
            C2969g.m13753f().m13757e("Problem encountered deleting Crashlytics initialization marker.", e9);
        }
    }

    /* JADX INFO: renamed from: s */
    void m22360s() {
        C4355i.m22781c();
        this.f19946f.m22365a();
        C2969g.m13753f().m13760i("Initialization marker file was created.");
    }

    /* JADX INFO: renamed from: t */
    public boolean m22361t(C4282b c4282b, InterfaceC6492j interfaceC6492j) {
        if (!m22354o(c4282b.f20017b, AbstractC4295j.m22518i(this.f19941a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strM22507c = new C4294i().m22507c();
        try {
            this.f19947g = new C4256B("crash_marker", this.f19951k);
            this.f19946f = new C4256B("initialization_marker", this.f19951k);
            C5884p c5884p = new C5884p(strM22507c, this.f19951k, this.f19957q);
            C5874f c5874f = new C5874f(this.f19951k);
            C6534a c6534a = new C6534a(1024, new C6536c(10));
            this.f19956p.m13772b(c5884p);
            this.f19949i = new C4302q(this.f19941a, this.f19950j, this.f19943c, this.f19951k, this.f19947g, c4282b, c5884p, c5874f, C4285c0.m22472j(this.f19941a, this.f19950j, this.f19951k, c4282b, c5874f, c5884p, c6534a, interfaceC6492j, this.f19944d, this.f19954n, this.f19957q), this.f19955o, this.f19953m, this.f19954n, this.f19957q);
            boolean zM22355j = m22355j();
            m22350i();
            this.f19949i.m22596w(strM22507c, Thread.getDefaultUncaughtExceptionHandler(), interfaceC6492j);
            if (!zM22355j || !AbstractC4295j.m22513d(this.f19941a)) {
                C2969g.m13753f().m13754b("Successfully configured exception handler.");
                return true;
            }
            C2969g.m13753f().m13754b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            m22352m(interfaceC6492j);
            return false;
        } catch (Exception e9) {
            C2969g.m13753f().m13757e("Crashlytics was not started due to an exception during initialization", e9);
            this.f19949i = null;
            return false;
        }
    }

    /* JADX INFO: renamed from: u */
    public void m22362u(final String str, final String str2) {
        this.f19957q.f20252a.m22777e(new Runnable() { // from class: b5.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f20112n.f19949i.m22588R(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public void m22363v(final String str) {
        this.f19957q.f20252a.m22777e(new Runnable() { // from class: b5.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f20110n.f19949i.m22590T(str);
            }
        });
    }
}
