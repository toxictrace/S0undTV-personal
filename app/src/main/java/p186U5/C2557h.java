package p186U5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: renamed from: U5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2557h {

    /* JADX INFO: renamed from: a */
    private final Context f10866a;

    /* JADX INFO: renamed from: e */
    private Runnable f10870e;

    /* JADX INFO: renamed from: f */
    private boolean f10871f;

    /* JADX INFO: renamed from: c */
    private boolean f10868c = false;

    /* JADX INFO: renamed from: b */
    private final BroadcastReceiver f10867b = new b();

    /* JADX INFO: renamed from: d */
    private Handler f10869d = new Handler();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U5.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                final boolean z8 = intent.getIntExtra("plugged", -1) <= 0;
                C2557h.this.f10869d.post(new Runnable() { // from class: U5.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2557h.this.m12148f(z8);
                    }
                });
            }
        }
    }

    public C2557h(Context context, Runnable runnable) {
        this.f10866a = context;
        this.f10870e = runnable;
    }

    /* JADX INFO: renamed from: e */
    private void m12147e() {
        this.f10869d.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m12148f(boolean z8) {
        this.f10871f = z8;
        if (this.f10868c) {
            m12151c();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m12149g() {
        if (this.f10868c) {
            return;
        }
        this.f10866a.registerReceiver(this.f10867b, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.f10868c = true;
    }

    /* JADX INFO: renamed from: i */
    private void m12150i() {
        if (this.f10868c) {
            this.f10866a.unregisterReceiver(this.f10867b);
            this.f10868c = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12151c() {
        m12147e();
        if (this.f10871f) {
            this.f10869d.postDelayed(this.f10870e, 300000L);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m12152d() {
        m12147e();
        m12150i();
    }

    /* JADX INFO: renamed from: h */
    public void m12153h() {
        m12149g();
        m12151c();
    }
}
