package p384p2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: p2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6848a extends AbstractC6852e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6848a(Context context, InterfaceC7330c interfaceC7330c) {
        super(context, interfaceC7330c);
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC7330c, "taskExecutor");
    }

    /* JADX INFO: renamed from: l */
    private final boolean m32697l(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    @Override // p384p2.AbstractC6852e
    /* JADX INFO: renamed from: j */
    public IntentFilter mo32699j() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p384p2.AbstractC6852e
    /* JADX INFO: renamed from: k */
    public void mo32700k(Intent intent) {
        AbstractC6232n.m31003e(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        AbstractC6340v.m31329e().mo31332a(AbstractC6849b.f29803a, "Received " + action);
        switch (action.hashCode()) {
            case -1886648615:
                if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                    m32713g(Boolean.FALSE);
                    break;
                }
                break;
            case -54942926:
                if (action.equals("android.os.action.DISCHARGING")) {
                    m32713g(Boolean.FALSE);
                    break;
                }
                break;
            case 948344062:
                if (action.equals("android.os.action.CHARGING")) {
                    m32713g(Boolean.TRUE);
                    break;
                }
                break;
            case 1019184907:
                if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                    m32713g(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    @Override // p384p2.AbstractC6855h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Boolean mo32698e() {
        Intent intentRegisterReceiver = m32711d().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(m32697l(intentRegisterReceiver));
        }
        AbstractC6340v.m31329e().mo31334c(AbstractC6849b.f29803a, "getInitialState - null intent received");
        return Boolean.FALSE;
    }
}
