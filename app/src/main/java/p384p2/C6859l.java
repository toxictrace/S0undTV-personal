package p384p2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p365n2.C6708e;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: p2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6859l extends AbstractC6852e {

    /* JADX INFO: renamed from: g */
    private final ConnectivityManager f29820g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6859l(Context context, InterfaceC7330c interfaceC7330c) {
        super(context, interfaceC7330c);
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC7330c, "taskExecutor");
        Object systemService = m32711d().getSystemService("connectivity");
        AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f29820g = (ConnectivityManager) systemService;
    }

    @Override // p384p2.AbstractC6852e
    /* JADX INFO: renamed from: j */
    public IntentFilter mo32699j() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    @Override // p384p2.AbstractC6852e
    /* JADX INFO: renamed from: k */
    public void mo32700k(Intent intent) {
        AbstractC6232n.m31003e(intent, "intent");
        if (AbstractC6232n.m30999a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            AbstractC6340v.m31329e().mo31332a(AbstractC6858k.f29819a, "Network broadcast received");
            m32713g(AbstractC6858k.m32719c(this.f29820g));
        }
    }

    @Override // p384p2.AbstractC6855h
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C6708e mo32698e() {
        return AbstractC6858k.m32719c(this.f29820g);
    }
}
