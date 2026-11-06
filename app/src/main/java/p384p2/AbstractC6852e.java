package p384p2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: p2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6852e extends AbstractC6855h {

    /* JADX INFO: renamed from: f */
    private final BroadcastReceiver f29805f;

    /* JADX INFO: renamed from: p2.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(intent, "intent");
            AbstractC6852e.this.mo32700k(intent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6852e(Context context, InterfaceC7330c interfaceC7330c) {
        super(context, interfaceC7330c);
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC7330c, "taskExecutor");
        this.f29805f = new a();
    }

    @Override // p384p2.AbstractC6855h
    /* JADX INFO: renamed from: h */
    public void mo32705h() {
        AbstractC6340v.m31329e().mo31332a(AbstractC6853f.f29807a, getClass().getSimpleName() + ": registering receiver");
        m32711d().registerReceiver(this.f29805f, mo32699j());
    }

    @Override // p384p2.AbstractC6855h
    /* JADX INFO: renamed from: i */
    public void mo32706i() {
        AbstractC6340v.m31329e().mo31332a(AbstractC6853f.f29807a, getClass().getSimpleName() + ": unregistering receiver");
        m32711d().unregisterReceiver(this.f29805f);
    }

    /* JADX INFO: renamed from: j */
    public abstract IntentFilter mo32699j();

    /* JADX INFO: renamed from: k */
    public abstract void mo32700k(Intent intent);
}
