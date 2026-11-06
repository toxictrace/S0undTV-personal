package p301g3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import p366n3.AbstractC6720f;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: g3.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6197r {

    /* JADX INFO: renamed from: d */
    private static volatile C6197r f27791d;

    /* JADX INFO: renamed from: a */
    private final c f27792a;

    /* JADX INFO: renamed from: b */
    final Set f27793b = new HashSet();

    /* JADX INFO: renamed from: c */
    private boolean f27794c;

    /* JADX INFO: renamed from: g3.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements AbstractC6720f.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f27795a;

        a(Context context) {
            this.f27795a = context;
        }

        @Override // p366n3.AbstractC6720f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f27795a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: renamed from: g3.r$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements InterfaceC6181b.a {
        b() {
        }

        @Override // p301g3.InterfaceC6181b.a
        /* JADX INFO: renamed from: a */
        public void mo23341a(boolean z8) {
            ArrayList arrayList;
            AbstractC6726l.m32305b();
            synchronized (C6197r.this) {
                arrayList = new ArrayList(C6197r.this.f27793b);
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((InterfaceC6181b.a) obj).mo23341a(z8);
            }
        }
    }

    /* JADX INFO: renamed from: g3.r$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface c {
        /* JADX INFO: renamed from: a */
        boolean mo30902a();

        /* JADX INFO: renamed from: b */
        void mo30903b();
    }

    /* JADX INFO: renamed from: g3.r$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements c {

        /* JADX INFO: renamed from: a */
        boolean f27798a;

        /* JADX INFO: renamed from: b */
        final InterfaceC6181b.a f27799b;

        /* JADX INFO: renamed from: c */
        private final AbstractC6720f.b f27800c;

        /* JADX INFO: renamed from: d */
        private final ConnectivityManager.NetworkCallback f27801d = new a();

        /* JADX INFO: renamed from: g3.r$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: g3.r$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            class RunnableC8133a implements Runnable {

                /* JADX INFO: renamed from: n */
                final /* synthetic */ boolean f27803n;

                RunnableC8133a(boolean z8) {
                    this.f27803n = z8;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.m30905a(this.f27803n);
                }
            }

            a() {
            }

            /* JADX INFO: renamed from: b */
            private void m30904b(boolean z8) {
                AbstractC6726l.m32327x(new RunnableC8133a(z8));
            }

            /* JADX INFO: renamed from: a */
            void m30905a(boolean z8) {
                AbstractC6726l.m32305b();
                d dVar = d.this;
                boolean z9 = dVar.f27798a;
                dVar.f27798a = z8;
                if (z9 != z8) {
                    dVar.f27799b.mo23341a(z8);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                m30904b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                m30904b(false);
            }
        }

        d(AbstractC6720f.b bVar, InterfaceC6181b.a aVar) {
            this.f27800c = bVar;
            this.f27799b = aVar;
        }

        @Override // p301g3.C6197r.c
        /* JADX INFO: renamed from: a */
        public boolean mo30902a() {
            this.f27798a = ((ConnectivityManager) this.f27800c.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f27800c.get()).registerDefaultNetworkCallback(this.f27801d);
                return true;
            } catch (RuntimeException e9) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e9);
                }
                return false;
            }
        }

        @Override // p301g3.C6197r.c
        /* JADX INFO: renamed from: b */
        public void mo30903b() {
            ((ConnectivityManager) this.f27800c.get()).unregisterNetworkCallback(this.f27801d);
        }
    }

    /* JADX INFO: renamed from: g3.r$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e implements c {

        /* JADX INFO: renamed from: g */
        static final Executor f27805g = AsyncTask.SERIAL_EXECUTOR;

        /* JADX INFO: renamed from: a */
        final Context f27806a;

        /* JADX INFO: renamed from: b */
        final InterfaceC6181b.a f27807b;

        /* JADX INFO: renamed from: c */
        private final AbstractC6720f.b f27808c;

        /* JADX INFO: renamed from: d */
        volatile boolean f27809d;

        /* JADX INFO: renamed from: e */
        volatile boolean f27810e;

        /* JADX INFO: renamed from: f */
        final BroadcastReceiver f27811f = new a();

        /* JADX INFO: renamed from: g3.r$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                e.this.m30908e();
            }
        }

        /* JADX INFO: renamed from: g3.r$e$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f27809d = eVar.m30906c();
                try {
                    e eVar2 = e.this;
                    eVar2.f27806a.registerReceiver(eVar2.f27811f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    e.this.f27810e = true;
                } catch (SecurityException e9) {
                    if (Log.isLoggable("ConnectivityMonitor", 5)) {
                        Log.w("ConnectivityMonitor", "Failed to register", e9);
                    }
                    e.this.f27810e = false;
                }
            }
        }

        /* JADX INFO: renamed from: g3.r$e$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (e.this.f27810e) {
                    e.this.f27810e = false;
                    e eVar = e.this;
                    eVar.f27806a.unregisterReceiver(eVar.f27811f);
                }
            }
        }

        /* JADX INFO: renamed from: g3.r$e$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z8 = e.this.f27809d;
                e eVar = e.this;
                eVar.f27809d = eVar.m30906c();
                if (z8 != e.this.f27809d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.f27809d);
                    }
                    e eVar2 = e.this;
                    eVar2.m30907d(eVar2.f27809d);
                }
            }
        }

        /* JADX INFO: renamed from: g3.r$e$e, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class RunnableC8134e implements Runnable {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ boolean f27816n;

            RunnableC8134e(boolean z8) {
                this.f27816n = z8;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f27807b.mo23341a(this.f27816n);
            }
        }

        e(Context context, AbstractC6720f.b bVar, InterfaceC6181b.a aVar) {
            this.f27806a = context.getApplicationContext();
            this.f27808c = bVar;
            this.f27807b = aVar;
        }

        @Override // p301g3.C6197r.c
        /* JADX INFO: renamed from: a */
        public boolean mo30902a() {
            f27805g.execute(new b());
            return true;
        }

        @Override // p301g3.C6197r.c
        /* JADX INFO: renamed from: b */
        public void mo30903b() {
            f27805g.execute(new c());
        }

        /* JADX INFO: renamed from: c */
        boolean m30906c() {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f27808c.get()).getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            } catch (RuntimeException e9) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e9);
                }
                return true;
            }
        }

        /* JADX INFO: renamed from: d */
        void m30907d(boolean z8) {
            AbstractC6726l.m32327x(new RunnableC8134e(z8));
        }

        /* JADX INFO: renamed from: e */
        void m30908e() {
            f27805g.execute(new d());
        }
    }

    private C6197r(Context context) {
        AbstractC6720f.b bVarM32284a = AbstractC6720f.m32284a(new a(context));
        b bVar = new b();
        this.f27792a = Build.VERSION.SDK_INT >= 24 ? new d(bVarM32284a, bVar) : new e(context, bVarM32284a, bVar);
    }

    /* JADX INFO: renamed from: a */
    static C6197r m30896a(Context context) {
        if (f27791d == null) {
            synchronized (C6197r.class) {
                try {
                    if (f27791d == null) {
                        f27791d = new C6197r(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f27791d;
    }

    /* JADX INFO: renamed from: b */
    private void m30897b() {
        if (this.f27794c || this.f27793b.isEmpty()) {
            return;
        }
        this.f27794c = this.f27792a.mo30902a();
    }

    /* JADX INFO: renamed from: c */
    private void m30898c() {
        if (this.f27794c && this.f27793b.isEmpty()) {
            this.f27792a.mo30903b();
            this.f27794c = false;
        }
    }

    /* JADX INFO: renamed from: d */
    synchronized void m30899d(InterfaceC6181b.a aVar) {
        this.f27793b.add(aVar);
        m30897b();
    }

    /* JADX INFO: renamed from: e */
    synchronized void m30900e(InterfaceC6181b.a aVar) {
        this.f27793b.remove(aVar);
        m30898c();
    }
}
