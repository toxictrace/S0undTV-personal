package p115M6;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.preference.C4032f;
import com.s0und.s0undtv.activities.FireTVMainActivity;
import com.s0und.s0undtv.activities.FireTVMainNoSplashActivity;
import com.s0und.s0undtv.activities.MainActivity;
import com.s0und.s0undtv.activities.MainNoSplashActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import p027D.AbstractC0274b;
import p305g7.AbstractC6232n;
import p305g7.C6214B;

/* JADX INFO: renamed from: M6.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1632W {

    /* JADX INFO: renamed from: a */
    public static final C1632W f7015a = new C1632W();

    /* JADX INFO: renamed from: M6.W$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f7016a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Handler f7017b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Runnable f7018c;

        a(Context context, Handler handler, Runnable runnable) {
            this.f7016a = context;
            this.f7017b = handler;
            this.f7018c = runnable;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AbstractC6232n.m31003e(context, "c");
            AbstractC6232n.m31003e(intent, "intent");
            Uri data = intent.getData();
            if (AbstractC6232n.m30999a(data != null ? data.getSchemeSpecificPart() : null, this.f7016a.getPackageName())) {
                this.f7017b.post(this.f7018c);
            }
        }
    }

    private C1632W() {
    }

    /* JADX INFO: renamed from: b */
    public static final void m7674b(Context context, boolean z8) {
        AbstractC6232n.m31003e(context, "context");
        C1632W c1632w = f7015a;
        c1632w.m7681i(context, MainNoSplashActivity.class, z8);
        c1632w.m7681i(context, FireTVMainNoSplashActivity.class, z8);
        c1632w.m7681i(context, MainActivity.class, !z8);
        c1632w.m7681i(context, FireTVMainActivity.class, !z8);
    }

    /* JADX INFO: renamed from: c */
    public static final void m7675c(Context context, boolean z8, final Runnable runnable) {
        BroadcastReceiver broadcastReceiver;
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(runnable, "onApplied");
        final Context applicationContext = context.getApplicationContext();
        Handler handler = new Handler(Looper.getMainLooper());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final C6214B c6214b = new C6214B();
        Runnable runnable2 = new Runnable() { // from class: M6.V
            @Override // java.lang.Runnable
            public final void run() {
                C1632W.m7676d(atomicBoolean, applicationContext, c6214b, runnable);
            }
        };
        c6214b.f27849n = new a(applicationContext, handler, runnable2);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        Object obj = c6214b.f27849n;
        if (obj == null) {
            AbstractC6232n.m31013o("receiver");
            broadcastReceiver = null;
        } else {
            broadcastReceiver = (BroadcastReceiver) obj;
        }
        AbstractC0274b.m1187j(applicationContext, broadcastReceiver, intentFilter, 4);
        AbstractC6232n.m31000b(applicationContext);
        m7674b(applicationContext, z8);
        handler.postDelayed(runnable2, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m7676d(AtomicBoolean atomicBoolean, Context context, C6214B c6214b, Runnable runnable) {
        BroadcastReceiver broadcastReceiver;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                Object obj = c6214b.f27849n;
                if (obj == null) {
                    AbstractC6232n.m31013o("receiver");
                    broadcastReceiver = null;
                } else {
                    broadcastReceiver = (BroadcastReceiver) obj;
                }
                context.unregisterReceiver(broadcastReceiver);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Class m7677e(Context context) {
        AbstractC6232n.m31003e(context, "context");
        return m7680h(context) ? MainNoSplashActivity.class : MainActivity.class;
    }

    /* JADX INFO: renamed from: f */
    public static final Intent m7678f(Context context) {
        AbstractC6232n.m31003e(context, "context");
        return new Intent(context, (Class<?>) m7677e(context));
    }

    /* JADX INFO: renamed from: g */
    private final boolean m7679g(Context context) {
        return C4032f.m20542c(context).getBoolean("pref_disable_splash_screen", false);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m7680h(Context context) {
        AbstractC6232n.m31003e(context, "context");
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, (Class<?>) MainActivity.class)) == 2;
    }

    /* JADX INFO: renamed from: i */
    private final void m7681i(Context context, Class cls, boolean z8) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) cls), z8 ? 1 : 2, 1);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m7682j(Context context) {
        AbstractC6232n.m31003e(context, "context");
        boolean zM7679g = f7015a.m7679g(context);
        if (m7680h(context) != zM7679g) {
            m7674b(context, zM7679g);
        }
    }
}
