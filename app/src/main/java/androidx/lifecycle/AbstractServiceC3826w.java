package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC3826w extends Service implements InterfaceC3820q {

    /* JADX INFO: renamed from: n */
    private final C3793S f17320n = new C3793S(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        AbstractC6232n.m31003e(intent, "intent");
        this.f17320n.m18953b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f17320n.m18954c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f17320n.m18955d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i8) {
        this.f17320n.m18956e();
        super.onStart(intent, i8);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        return super.onStartCommand(intent, i8, i9);
    }

    @Override // androidx.lifecycle.InterfaceC3820q
    /* JADX INFO: renamed from: s */
    public AbstractC3816m mo14807s() {
        return this.f17320n.m18952a();
    }
}
