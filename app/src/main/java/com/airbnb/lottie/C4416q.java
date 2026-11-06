package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import androidx.privacysandbox.ads.adservices.measurement.ExecutorC4044k;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p084J2.AbstractC1268g;
import p084J2.ThreadFactoryC1269h;
import p447w2.C7715z;
import p447w2.InterfaceC7712w;

/* JADX INFO: renamed from: com.airbnb.lottie.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4416q {

    /* JADX INFO: renamed from: e */
    public static Executor f20532e;

    /* JADX INFO: renamed from: a */
    private final Set f20533a;

    /* JADX INFO: renamed from: b */
    private final Set f20534b;

    /* JADX INFO: renamed from: c */
    private final Handler f20535c;

    /* JADX INFO: renamed from: d */
    private volatile C7715z f20536d;

    /* JADX INFO: renamed from: com.airbnb.lottie.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends FutureTask {

        /* JADX INFO: renamed from: n */
        private C4416q f20537n;

        a(C4416q c4416q, Callable callable) {
            super(callable);
            this.f20537n = c4416q;
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.f20537n.m23149l((C7715z) get());
                } catch (InterruptedException | ExecutionException e9) {
                    this.f20537n.m23149l(new C7715z(e9));
                }
            } finally {
                this.f20537n = null;
            }
        }
    }

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f20532e = new ExecutorC4044k();
        } else {
            f20532e = Executors.newCachedThreadPool(new ThreadFactoryC1269h());
        }
    }

    public C4416q(Callable callable) {
        this(callable, false);
    }

    /* JADX INFO: renamed from: f */
    private synchronized void m23145f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f20534b);
        if (arrayList.isEmpty()) {
            AbstractC1268g.m5462d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((InterfaceC7712w) obj).onResult(th);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m23146g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m23147h();
        } else {
            this.f20535c.post(new Runnable() { // from class: w2.A
                @Override // java.lang.Runnable
                public final void run() {
                    this.f32985n.m23147h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m23147h() {
        C7715z c7715z = this.f20536d;
        if (c7715z == null) {
            return;
        }
        if (c7715z.m35447b() != null) {
            m23148i(c7715z.m35447b());
        } else {
            m23145f(c7715z.m35446a());
        }
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m23148i(Object obj) {
        ArrayList arrayList = new ArrayList(this.f20533a);
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            ((InterfaceC7712w) obj2).onResult(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m23149l(C7715z c7715z) {
        if (this.f20536d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f20536d = c7715z;
        m23146g();
    }

    /* JADX INFO: renamed from: c */
    public synchronized C4416q m23150c(InterfaceC7712w interfaceC7712w) {
        try {
            C7715z c7715z = this.f20536d;
            if (c7715z != null && c7715z.m35446a() != null) {
                interfaceC7712w.onResult(c7715z.m35446a());
            }
            this.f20534b.add(interfaceC7712w);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public synchronized C4416q m23151d(InterfaceC7712w interfaceC7712w) {
        try {
            C7715z c7715z = this.f20536d;
            if (c7715z != null && c7715z.m35447b() != null) {
                interfaceC7712w.onResult(c7715z.m35447b());
            }
            this.f20533a.add(interfaceC7712w);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C7715z m23152e() {
        return this.f20536d;
    }

    /* JADX INFO: renamed from: j */
    public synchronized C4416q m23153j(InterfaceC7712w interfaceC7712w) {
        this.f20534b.remove(interfaceC7712w);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public synchronized C4416q m23154k(InterfaceC7712w interfaceC7712w) {
        this.f20533a.remove(interfaceC7712w);
        return this;
    }

    public C4416q(Object obj) {
        this.f20533a = new LinkedHashSet(1);
        this.f20534b = new LinkedHashSet(1);
        this.f20535c = new Handler(Looper.getMainLooper());
        this.f20536d = null;
        m23149l(new C7715z(obj));
    }

    C4416q(Callable callable, boolean z8) {
        this.f20533a = new LinkedHashSet(1);
        this.f20534b = new LinkedHashSet(1);
        this.f20535c = new Handler(Looper.getMainLooper());
        this.f20536d = null;
        if (z8) {
            try {
                m23149l((C7715z) callable.call());
                return;
            } catch (Throwable th) {
                m23149l(new C7715z(th));
                return;
            }
        }
        f20532e.execute(new a(this, callable));
    }
}
