package com.google.firebase.installations;

import android.support.v4.media.session.AbstractC3307b;
import android.text.TextUtils;
import com.google.firebase.installations.C5609c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p149Q4.C2178f;
import p194V4.C2635x;
import p239a4.AbstractC3261n;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p386p4.C6896m;
import p432u5.InterfaceC7433b;
import p441v5.C7499g;
import p441v5.InterfaceC7497e;
import p450w5.AbstractC7730d;
import p450w5.C7728b;
import p450w5.C7729c;
import p459x5.AbstractC7782d;
import p459x5.AbstractC7784f;
import p459x5.C7781c;

/* JADX INFO: renamed from: com.google.firebase.installations.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5609c implements InterfaceC7497e {

    /* JADX INFO: renamed from: m */
    private static final Object f24256m = new Object();

    /* JADX INFO: renamed from: n */
    private static final ThreadFactory f24257n = new a();

    /* JADX INFO: renamed from: a */
    private final C2178f f24258a;

    /* JADX INFO: renamed from: b */
    private final C7781c f24259b;

    /* JADX INFO: renamed from: c */
    private final C7729c f24260c;

    /* JADX INFO: renamed from: d */
    private final C5615i f24261d;

    /* JADX INFO: renamed from: e */
    private final C2635x f24262e;

    /* JADX INFO: renamed from: f */
    private final C7499g f24263f;

    /* JADX INFO: renamed from: g */
    private final Object f24264g;

    /* JADX INFO: renamed from: h */
    private final ExecutorService f24265h;

    /* JADX INFO: renamed from: i */
    private final Executor f24266i;

    /* JADX INFO: renamed from: j */
    private String f24267j;

    /* JADX INFO: renamed from: k */
    private Set f24268k;

    /* JADX INFO: renamed from: l */
    private final List f24269l;

    /* JADX INFO: renamed from: com.google.firebase.installations.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f24270a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f24270a.getAndIncrement())));
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.installations.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f24271a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f24272b;

        static {
            int[] iArr = new int[AbstractC7784f.b.values().length];
            f24272b = iArr;
            try {
                iArr[AbstractC7784f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24272b[AbstractC7784f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24272b[AbstractC7784f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AbstractC7782d.b.values().length];
            f24271a = iArr2;
            try {
                iArr2[AbstractC7782d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24271a[AbstractC7782d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    C5609c(final C2178f c2178f, InterfaceC7433b interfaceC7433b, ExecutorService executorService, Executor executor) {
        this(executorService, executor, c2178f, new C7781c(c2178f.m10307k(), interfaceC7433b), new C7729c(c2178f), C5615i.m27879c(), new C2635x(new InterfaceC7433b() { // from class: v5.a
            @Override // p432u5.InterfaceC7433b
            public final Object get() {
                return C5609c.m27852e(c2178f);
            }
        }), new C7499g());
    }

    /* JADX INFO: renamed from: A */
    private synchronized void m27847A(String str) {
        this.f24267j = str;
    }

    /* JADX INFO: renamed from: B */
    private synchronized void m27848B(AbstractC7730d abstractC7730d, AbstractC7730d abstractC7730d2) {
        if (this.f24268k.size() != 0 && !TextUtils.equals(abstractC7730d.mo35579d(), abstractC7730d2.mo35579d())) {
            Iterator it = this.f24268k.iterator();
            if (it.hasNext()) {
                AbstractC3307b.m14783a(it.next());
                abstractC7730d2.mo35579d();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C7728b m27852e(C2178f c2178f) {
        return new C7728b(c2178f);
    }

    /* JADX INFO: renamed from: f */
    private AbstractC6895l m27853f() {
        C6896m c6896m = new C6896m();
        m27855h(new C5611e(this.f24261d, c6896m));
        return c6896m.m32783a();
    }

    /* JADX INFO: renamed from: g */
    private AbstractC6895l m27854g() {
        C6896m c6896m = new C6896m();
        m27855h(new C5612f(c6896m));
        return c6896m.m32783a();
    }

    /* JADX INFO: renamed from: h */
    private void m27855h(InterfaceC5614h interfaceC5614h) {
        synchronized (this.f24264g) {
            this.f24269l.add(interfaceC5614h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m27856i(boolean z8) {
        AbstractC7730d abstractC7730dM27868x;
        AbstractC7730d abstractC7730dM27863r = m27863r();
        try {
            if (abstractC7730dM27863r.m35608i() || abstractC7730dM27863r.m35611l()) {
                abstractC7730dM27868x = m27868x(abstractC7730dM27863r);
            } else {
                if (!z8 && !this.f24261d.m27886f(abstractC7730dM27863r)) {
                    return;
                }
                abstractC7730dM27868x = m27858k(abstractC7730dM27863r);
            }
            m27865u(abstractC7730dM27868x);
            m27848B(abstractC7730dM27863r, abstractC7730dM27868x);
            if (abstractC7730dM27868x.m35610k()) {
                m27847A(abstractC7730dM27868x.mo35579d());
            }
            if (abstractC7730dM27868x.m35608i()) {
                m27869y(new C5610d(C5610d.a.BAD_CONFIG));
            } else if (abstractC7730dM27868x.m35609j()) {
                m27869y(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                m27870z(abstractC7730dM27868x);
            }
        } catch (C5610d e9) {
            m27869y(e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m27857j(final boolean z8) {
        AbstractC7730d abstractC7730dM27864s = m27864s();
        if (z8) {
            abstractC7730dM27864s = abstractC7730dM27864s.m35614p();
        }
        m27870z(abstractC7730dM27864s);
        this.f24266i.execute(new Runnable() { // from class: v5.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f32626n.m27856i(z8);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    private AbstractC7730d m27858k(AbstractC7730d abstractC7730d) throws C5610d {
        AbstractC7784f abstractC7784fM36129e = this.f24259b.m36129e(m27872l(), abstractC7730d.mo35579d(), m27874t(), abstractC7730d.mo35581f());
        int i8 = b.f24272b[abstractC7784fM36129e.mo36104b().ordinal()];
        if (i8 == 1) {
            return abstractC7730d.m35613o(abstractC7784fM36129e.mo36105c(), abstractC7784fM36129e.mo36106d(), this.f24261d.m27884b());
        }
        if (i8 == 2) {
            return abstractC7730d.m35615q("BAD CONFIG");
        }
        if (i8 != 3) {
            throw new C5610d("Firebase Installations Service is unavailable. Please try again later.", C5610d.a.UNAVAILABLE);
        }
        m27847A(null);
        return abstractC7730d.m35616r();
    }

    /* JADX INFO: renamed from: n */
    private synchronized String m27859n() {
        return this.f24267j;
    }

    /* JADX INFO: renamed from: o */
    private C7728b m27860o() {
        return (C7728b) this.f24262e.get();
    }

    /* JADX INFO: renamed from: p */
    public static C5609c m27861p() {
        return m27862q(C2178f.m10297l());
    }

    /* JADX INFO: renamed from: q */
    public static C5609c m27862q(C2178f c2178f) {
        AbstractC3261n.m14635b(c2178f != null, "Null is not a valid value of FirebaseApp.");
        return (C5609c) c2178f.m10306j(InterfaceC7497e.class);
    }

    /* JADX INFO: renamed from: r */
    private AbstractC7730d m27863r() {
        AbstractC7730d abstractC7730dM35605d;
        synchronized (f24256m) {
            try {
                C5608b c5608bM27845a = C5608b.m27845a(this.f24258a.m10307k(), "generatefid.lock");
                try {
                    abstractC7730dM35605d = this.f24260c.m35605d();
                    if (c5608bM27845a != null) {
                        c5608bM27845a.m27846b();
                    }
                } catch (Throwable th) {
                    if (c5608bM27845a != null) {
                        c5608bM27845a.m27846b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC7730dM35605d;
    }

    /* JADX INFO: renamed from: s */
    private AbstractC7730d m27864s() {
        AbstractC7730d abstractC7730dM35605d;
        synchronized (f24256m) {
            try {
                C5608b c5608bM27845a = C5608b.m27845a(this.f24258a.m10307k(), "generatefid.lock");
                try {
                    abstractC7730dM35605d = this.f24260c.m35605d();
                    if (abstractC7730dM35605d.m35609j()) {
                        abstractC7730dM35605d = this.f24260c.m35604b(abstractC7730dM35605d.m35618t(m27867w(abstractC7730dM35605d)));
                    }
                    if (c5608bM27845a != null) {
                        c5608bM27845a.m27846b();
                    }
                } catch (Throwable th) {
                    if (c5608bM27845a != null) {
                        c5608bM27845a.m27846b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC7730dM35605d;
    }

    /* JADX INFO: renamed from: u */
    private void m27865u(AbstractC7730d abstractC7730d) {
        synchronized (f24256m) {
            try {
                C5608b c5608bM27845a = C5608b.m27845a(this.f24258a.m10307k(), "generatefid.lock");
                try {
                    this.f24260c.m35604b(abstractC7730d);
                    if (c5608bM27845a != null) {
                        c5608bM27845a.m27846b();
                    }
                } catch (Throwable th) {
                    if (c5608bM27845a != null) {
                        c5608bM27845a.m27846b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private void m27866v() {
        AbstractC3261n.m14638e(m27873m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC3261n.m14638e(m27874t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC3261n.m14638e(m27872l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC3261n.m14635b(C5615i.m27882h(m27873m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC3261n.m14635b(C5615i.m27881g(m27872l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* JADX INFO: renamed from: w */
    private String m27867w(AbstractC7730d abstractC7730d) {
        if ((!this.f24258a.m10308m().equals("CHIME_ANDROID_SDK") && !this.f24258a.m10312u()) || !abstractC7730d.m35612m()) {
            return this.f24263f.m35172a();
        }
        String strM35600f = m27860o().m35600f();
        return TextUtils.isEmpty(strM35600f) ? this.f24263f.m35172a() : strM35600f;
    }

    /* JADX INFO: renamed from: x */
    private AbstractC7730d m27868x(AbstractC7730d abstractC7730d) throws C5610d {
        AbstractC7782d abstractC7782dM36128d = this.f24259b.m36128d(m27872l(), abstractC7730d.mo35579d(), m27874t(), m27873m(), (abstractC7730d.mo35579d() == null || abstractC7730d.mo35579d().length() != 11) ? null : m27860o().m35601i());
        int i8 = b.f24271a[abstractC7782dM36128d.mo36096e().ordinal()];
        if (i8 == 1) {
            return abstractC7730d.m35617s(abstractC7782dM36128d.mo36094c(), abstractC7782dM36128d.mo36095d(), this.f24261d.m27884b(), abstractC7782dM36128d.mo36093b().mo36105c(), abstractC7782dM36128d.mo36093b().mo36106d());
        }
        if (i8 == 2) {
            return abstractC7730d.m35615q("BAD CONFIG");
        }
        throw new C5610d("Firebase Installations Service is unavailable. Please try again later.", C5610d.a.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: y */
    private void m27869y(Exception exc) {
        synchronized (this.f24264g) {
            try {
                Iterator it = this.f24269l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC5614h) it.next()).mo27877b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private void m27870z(AbstractC7730d abstractC7730d) {
        synchronized (this.f24264g) {
            try {
                Iterator it = this.f24269l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC5614h) it.next()).mo27876a(abstractC7730d)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p441v5.InterfaceC7497e
    /* JADX INFO: renamed from: a */
    public AbstractC6895l mo27871a(final boolean z8) {
        m27866v();
        AbstractC6895l abstractC6895lM27853f = m27853f();
        this.f24265h.execute(new Runnable() { // from class: v5.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f32624n.m27857j(z8);
            }
        });
        return abstractC6895lM27853f;
    }

    @Override // p441v5.InterfaceC7497e
    public AbstractC6895l getId() {
        m27866v();
        String strM27859n = m27859n();
        if (strM27859n != null) {
            return AbstractC6898o.m32791e(strM27859n);
        }
        AbstractC6895l abstractC6895lM27854g = m27854g();
        this.f24265h.execute(new Runnable() { // from class: v5.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f32623n.m27857j(false);
            }
        });
        return abstractC6895lM27854g;
    }

    /* JADX INFO: renamed from: l */
    String m27872l() {
        return this.f24258a.m10309n().m10322b();
    }

    /* JADX INFO: renamed from: m */
    String m27873m() {
        return this.f24258a.m10309n().m10323c();
    }

    /* JADX INFO: renamed from: t */
    String m27874t() {
        return this.f24258a.m10309n().m10325e();
    }

    C5609c(ExecutorService executorService, Executor executor, C2178f c2178f, C7781c c7781c, C7729c c7729c, C5615i c5615i, C2635x c2635x, C7499g c7499g) {
        this.f24264g = new Object();
        this.f24268k = new HashSet();
        this.f24269l = new ArrayList();
        this.f24258a = c2178f;
        this.f24259b = c7781c;
        this.f24260c = c7729c;
        this.f24261d = c5615i;
        this.f24262e = c2635x;
        this.f24263f = c7499g;
        this.f24265h = executorService;
        this.f24266i = executor;
    }
}
