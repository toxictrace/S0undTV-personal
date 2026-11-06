package p384p2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: p2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6860m extends AbstractC6852e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6860m(Context context, InterfaceC7330c interfaceC7330c) {
        super(context, interfaceC7330c);
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC7330c, "taskExecutor");
    }

    @Override // p384p2.AbstractC6852e
    /* JADX INFO: renamed from: j */
    public IntentFilter mo32699j() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    @Override // p384p2.AbstractC6852e
    /* JADX INFO: renamed from: k */
    public void mo32700k(Intent intent) {
        AbstractC6232n.m31003e(intent, "intent");
        if (intent.getAction() == null) {
            return;
        }
        AbstractC6340v.m31329e().mo31332a(AbstractC6861n.f29821a, "Received " + intent.getAction());
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -1181163412) {
                if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                    m32713g(Boolean.FALSE);
                }
            } else if (iHashCode == -730838620 && action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                m32713g(Boolean.TRUE);
            }
        }
    }

    @Override // p384p2.AbstractC6855h
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Boolean mo32698e() {
        Intent intentRegisterReceiver = m32711d().registerReceiver(null, mo32699j());
        boolean z8 = true;
        if (intentRegisterReceiver != null && intentRegisterReceiver.getAction() != null) {
            String action = intentRegisterReceiver.getAction();
            if (action == null) {
                z8 = false;
            } else {
                int iHashCode = action.hashCode();
                if (iHashCode == -1181163412) {
                    action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                } else if (iHashCode != -730838620 || !action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                }
                z8 = false;
            }
        }
        return Boolean.valueOf(z8);
    }
}
