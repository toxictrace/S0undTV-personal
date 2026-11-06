package p010B0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.joda.time.DateTimeConstants;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: B0.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0177z {

    /* JADX INFO: renamed from: f */
    private static C0177z f603f;

    /* JADX INFO: renamed from: a */
    private final Executor f604a;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f605b;

    /* JADX INFO: renamed from: c */
    private final Object f606c;

    /* JADX INFO: renamed from: d */
    private int f607d;

    /* JADX INFO: renamed from: e */
    private boolean f608e;

    /* JADX INFO: renamed from: B0.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: B0.z$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a */
            private final C0177z f609a;

            public a(C0177z c0177z) {
                this.f609a = c0177z;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f609a.m644m(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m647a(Context context, C0177z c0177z) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) AbstractC1315o.m5662p((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(c0177z);
                telephonyManager.registerTelephonyCallback(c0177z.f604a, aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                c0177z.m644m(5);
            }
        }
    }

    /* JADX INFO: renamed from: B0.z$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo648a(int i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0.z$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class d {

        /* JADX INFO: renamed from: a */
        private final WeakReference f610a;

        /* JADX INFO: renamed from: b */
        private final Executor f611b;

        public d(c cVar, Executor executor) {
            this.f610a = new WeakReference(cVar);
            this.f611b = executor;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m649a(d dVar) {
            c cVar = (c) dVar.f610a.get();
            if (cVar != null) {
                cVar.mo648a(C0177z.this.m645g());
            }
        }

        /* JADX INFO: renamed from: b */
        public void m650b() {
            this.f611b.execute(new Runnable() { // from class: B0.D
                @Override // java.lang.Runnable
                public final void run() {
                    C0177z.d.m649a(this.f378n);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public boolean m651c() {
            return this.f610a.get() == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0.z$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            C0177z.this.f604a.execute(new Runnable() { // from class: B0.E
                @Override // java.lang.Runnable
                public final void run() {
                    C0177z.this.m641i(context);
                }
            });
        }
    }

    private C0177z(final Context context) {
        Executor executorM305a = AbstractC0135a.m305a();
        this.f604a = executorM305a;
        this.f605b = new CopyOnWriteArrayList();
        this.f606c = new Object();
        this.f607d = 0;
        executorM305a.execute(new Runnable() { // from class: B0.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f601n.m642j(context);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C0177z m638e(Context context) {
        try {
            if (f603f == null) {
                f603f = new C0177z(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f603f;
    }

    /* JADX INFO: renamed from: f */
    private static int m639f(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
            case DateTimeConstants.NOVEMBER /* 11 */:
            case DateTimeConstants.DECEMBER /* 12 */:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return Build.VERSION.SDK_INT >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: renamed from: h */
    private static int m640h(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i8 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i8 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return m639f(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m641i(Context context) {
        int iM640h = m640h(context);
        if (Build.VERSION.SDK_INT < 31 || iM640h != 5) {
            m644m(iM640h);
        } else {
            b.m647a(context, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m642j(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new e(), intentFilter);
    }

    /* JADX INFO: renamed from: l */
    private void m643l() {
        for (d dVar : this.f605b) {
            if (dVar.m651c()) {
                this.f605b.remove(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m644m(int i8) {
        m643l();
        synchronized (this.f606c) {
            try {
                if (this.f608e && this.f607d == i8) {
                    return;
                }
                this.f608e = true;
                this.f607d = i8;
                Iterator it = this.f605b.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).m650b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public int m645g() {
        int i8;
        synchronized (this.f606c) {
            i8 = this.f607d;
        }
        return i8;
    }

    /* JADX INFO: renamed from: k */
    public void m646k(c cVar, Executor executor) {
        boolean z8;
        m643l();
        d dVar = new d(cVar, executor);
        synchronized (this.f606c) {
            this.f605b.add(dVar);
            z8 = this.f608e;
        }
        if (z8) {
            dVar.m650b();
        }
    }
}
