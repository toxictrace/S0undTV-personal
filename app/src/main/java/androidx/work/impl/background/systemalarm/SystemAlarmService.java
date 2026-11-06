package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.AbstractServiceC3826w;
import p320i2.AbstractC6340v;
import p411s2.AbstractC7197E;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends AbstractServiceC3826w implements C4204e.c {

    /* JADX INFO: renamed from: q */
    private static final String f19709q = AbstractC6340v.m31331i("SystemAlarmService");

    /* JADX INFO: renamed from: o */
    private C4204e f19710o;

    /* JADX INFO: renamed from: p */
    private boolean f19711p;

    /* JADX INFO: renamed from: f */
    private void m22106f() {
        C4204e c4204e = new C4204e(this);
        this.f19710o = c4204e;
        c4204e.m22150m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.C4204e.c
    /* JADX INFO: renamed from: a */
    public void mo22107a() {
        this.f19711p = true;
        AbstractC6340v.m31329e().mo31332a(f19709q, "All commands completed in dispatcher");
        AbstractC7197E.m33957a();
        stopSelf();
    }

    @Override // androidx.lifecycle.AbstractServiceC3826w, android.app.Service
    public void onCreate() {
        super.onCreate();
        m22106f();
        this.f19711p = false;
    }

    @Override // androidx.lifecycle.AbstractServiceC3826w, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f19711p = true;
        this.f19710o.m22149k();
    }

    @Override // androidx.lifecycle.AbstractServiceC3826w, android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        super.onStartCommand(intent, i8, i9);
        if (this.f19711p) {
            AbstractC6340v.m31329e().mo31336f(f19709q, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f19710o.m22149k();
            m22106f();
            this.f19711p = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f19710o.m22142a(intent, i9);
        return 3;
    }
}
