package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import androidx.privacysandbox.ads.adservices.measurement.ExecutorC4044k;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p386p4.InterfaceC6888e;
import p386p4.InterfaceC6890g;
import p386p4.InterfaceC6891h;
import p386p4.InterfaceC6894k;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5624f {

    /* JADX INFO: renamed from: d */
    private static final Map f24347d = new HashMap();

    /* JADX INFO: renamed from: e */
    private static final Executor f24348e = new ExecutorC4044k();

    /* JADX INFO: renamed from: a */
    private final Executor f24349a;

    /* JADX INFO: renamed from: b */
    private final C5639u f24350b;

    /* JADX INFO: renamed from: c */
    private AbstractC6895l f24351c = null;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements InterfaceC6891h, InterfaceC6890g, InterfaceC6888e {

        /* JADX INFO: renamed from: a */
        private final CountDownLatch f24352a;

        private b() {
            this.f24352a = new CountDownLatch(1);
        }

        @Override // p386p4.InterfaceC6891h
        /* JADX INFO: renamed from: a */
        public void mo1123a(Object obj) {
            this.f24352a.countDown();
        }

        @Override // p386p4.InterfaceC6888e
        /* JADX INFO: renamed from: b */
        public void mo27964b() {
            this.f24352a.countDown();
        }

        /* JADX INFO: renamed from: c */
        public boolean m27965c(long j8, TimeUnit timeUnit) {
            return this.f24352a.await(j8, timeUnit);
        }

        @Override // p386p4.InterfaceC6890g
        /* JADX INFO: renamed from: d */
        public void mo13408d(Exception exc) {
            this.f24352a.countDown();
        }
    }

    private C5624f(Executor executor, C5639u c5639u) {
        this.f24349a = executor;
        this.f24350b = c5639u;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AbstractC6895l m27953a(C5624f c5624f, boolean z8, C5625g c5625g, Void r8) {
        if (z8) {
            c5624f.m27957k(c5625g);
        } else {
            c5624f.getClass();
        }
        return AbstractC6898o.m32791e(c5625g);
    }

    /* JADX INFO: renamed from: c */
    private static Object m27955c(AbstractC6895l abstractC6895l, long j8, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        b bVar = new b();
        Executor executor = f24348e;
        abstractC6895l.mo32763f(executor, bVar);
        abstractC6895l.mo32761d(executor, bVar);
        abstractC6895l.mo32758a(executor, bVar);
        if (!bVar.m27965c(j8, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (abstractC6895l.mo32770m()) {
            return abstractC6895l.mo32767j();
        }
        throw new ExecutionException(abstractC6895l.mo32766i());
    }

    /* JADX INFO: renamed from: h */
    public static synchronized C5624f m27956h(Executor executor, C5639u c5639u) {
        String strM28081b;
        Map map;
        try {
            strM28081b = c5639u.m28081b();
            map = f24347d;
            if (!map.containsKey(strM28081b)) {
                map.put(strM28081b, new C5624f(executor, c5639u));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C5624f) map.get(strM28081b);
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m27957k(C5625g c5625g) {
        this.f24351c = AbstractC6898o.m32791e(c5625g);
    }

    /* JADX INFO: renamed from: d */
    public void m27958d() {
        synchronized (this) {
            this.f24351c = AbstractC6898o.m32791e(null);
        }
        this.f24350b.m28080a();
    }

    /* JADX INFO: renamed from: e */
    public synchronized AbstractC6895l m27959e() {
        try {
            AbstractC6895l abstractC6895l = this.f24351c;
            if (abstractC6895l == null || (abstractC6895l.mo32769l() && !this.f24351c.mo32770m())) {
                Executor executor = this.f24349a;
                final C5639u c5639u = this.f24350b;
                Objects.requireNonNull(c5639u);
                this.f24351c = AbstractC6898o.m32789c(executor, new Callable() { // from class: com.google.firebase.remoteconfig.internal.c
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return c5639u.m28082d();
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f24351c;
    }

    /* JADX INFO: renamed from: f */
    public C5625g m27960f() {
        return m27961g(5L);
    }

    /* JADX INFO: renamed from: g */
    C5625g m27961g(long j8) {
        synchronized (this) {
            try {
                AbstractC6895l abstractC6895l = this.f24351c;
                if (abstractC6895l != null && abstractC6895l.mo32770m()) {
                    return (C5625g) this.f24351c.mo32767j();
                }
                try {
                    return (C5625g) m27955c(m27959e(), j8, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e9) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e9);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public AbstractC6895l m27962i(C5625g c5625g) {
        return m27963j(c5625g, true);
    }

    /* JADX INFO: renamed from: j */
    public AbstractC6895l m27963j(final C5625g c5625g, final boolean z8) {
        return AbstractC6898o.m32789c(this.f24349a, new Callable() { // from class: com.google.firebase.remoteconfig.internal.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f24342a.f24350b.m28083e(c5625g);
            }
        }).mo32771n(this.f24349a, new InterfaceC6894k() { // from class: com.google.firebase.remoteconfig.internal.e
            @Override // p386p4.InterfaceC6894k
            /* JADX INFO: renamed from: a */
            public final AbstractC6895l mo735a(Object obj) {
                return C5624f.m27953a(this.f24344a, z8, c5625g, (Void) obj);
            }
        });
    }
}
