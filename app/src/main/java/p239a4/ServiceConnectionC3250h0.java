package p239a4;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.util.AbstractC4486u;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import p211X3.C2835b;

/* JADX INFO: renamed from: a4.h0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class ServiceConnectionC3250h0 implements ServiceConnection, InterfaceC3258l0 {

    /* JADX INFO: renamed from: a */
    private final Map f13195a = new HashMap();

    /* JADX INFO: renamed from: b */
    private int f13196b = 2;

    /* JADX INFO: renamed from: c */
    private boolean f13197c;

    /* JADX INFO: renamed from: d */
    private IBinder f13198d;

    /* JADX INFO: renamed from: e */
    private final C3248g0 f13199e;

    /* JADX INFO: renamed from: f */
    private ComponentName f13200f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ C3256k0 f13201g;

    public ServiceConnectionC3250h0(C3256k0 c3256k0, C3248g0 c3248g0) {
        this.f13201g = c3256k0;
        this.f13199e = c3248g0;
    }

    /* JADX INFO: renamed from: d */
    static /* bridge */ /* synthetic */ C2835b m14613d(ServiceConnectionC3250h0 serviceConnectionC3250h0, String str, Executor executor) {
        try {
            Intent intentM14606b = serviceConnectionC3250h0.f13199e.m14606b(serviceConnectionC3250h0.f13201g.f13204h);
            serviceConnectionC3250h0.f13196b = 3;
            StrictMode.VmPolicy vmPolicyM23477a = AbstractC4486u.m23477a();
            try {
                C3256k0 c3256k0 = serviceConnectionC3250h0.f13201g;
                boolean zM29436d = c3256k0.f13207k.m29436d(c3256k0.f13204h, str, intentM14606b, serviceConnectionC3250h0, 4225, executor);
                serviceConnectionC3250h0.f13197c = zM29436d;
                if (zM29436d) {
                    serviceConnectionC3250h0.f13201g.f13205i.sendMessageDelayed(serviceConnectionC3250h0.f13201g.f13205i.obtainMessage(1, serviceConnectionC3250h0.f13199e), serviceConnectionC3250h0.f13201g.f13209m);
                    return C2835b.f11871r;
                }
                serviceConnectionC3250h0.f13196b = 2;
                try {
                    C3256k0 c3256k1 = serviceConnectionC3250h0.f13201g;
                    c3256k1.f13207k.m29435c(c3256k1.f13204h, serviceConnectionC3250h0);
                } catch (IllegalArgumentException unused) {
                }
                return new C2835b(16);
            } finally {
                StrictMode.setVmPolicy(vmPolicyM23477a);
            }
        } catch (C3229U e9) {
            return e9.f13095n;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m14614a() {
        return this.f13196b;
    }

    /* JADX INFO: renamed from: b */
    public final ComponentName m14615b() {
        return this.f13200f;
    }

    /* JADX INFO: renamed from: c */
    public final IBinder m14616c() {
        return this.f13198d;
    }

    /* JADX INFO: renamed from: e */
    public final void m14617e(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f13195a.put(serviceConnection, serviceConnection2);
    }

    /* JADX INFO: renamed from: f */
    public final void m14618f(ServiceConnection serviceConnection, String str) {
        this.f13195a.remove(serviceConnection);
    }

    /* JADX INFO: renamed from: g */
    public final void m14619g(String str) {
        this.f13201g.f13205i.removeMessages(1, this.f13199e);
        C3256k0 c3256k0 = this.f13201g;
        c3256k0.f13207k.m29435c(c3256k0.f13204h, this);
        this.f13197c = false;
        this.f13196b = 2;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m14620h(ServiceConnection serviceConnection) {
        return this.f13195a.containsKey(serviceConnection);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m14621i() {
        return this.f13195a.isEmpty();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m14622j() {
        return this.f13197c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f13201g.f13203g) {
            try {
                this.f13201g.f13205i.removeMessages(1, this.f13199e);
                this.f13198d = iBinder;
                this.f13200f = componentName;
                Iterator it = this.f13195a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f13196b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f13201g.f13203g) {
            try {
                this.f13201g.f13205i.removeMessages(1, this.f13199e);
                this.f13198d = null;
                this.f13200f = componentName;
                Iterator it = this.f13195a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f13196b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
