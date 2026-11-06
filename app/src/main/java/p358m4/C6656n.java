package p358m4;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.C5140X2;
import com.google.android.gms.measurement.internal.C5289q2;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: m4.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6656n {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6655m f29328a;

    public C6656n(InterfaceC6655m interfaceC6655m) {
        AbstractC3261n.m14643j(interfaceC6655m);
        this.f29328a = interfaceC6655m;
    }

    /* JADX INFO: renamed from: a */
    public final void m32166a(Context context, Intent intent) {
        C5140X2 c5140x2M25389O = C5140X2.m25389O(context, null, null);
        C5289q2 c5289q2Mo25154a = c5140x2M25389O.mo25154a();
        if (intent == null) {
            c5289q2Mo25154a.m25590r().m25570a("Receiver called with null intent");
            return;
        }
        c5140x2M25389O.mo25156c();
        String action = intent.getAction();
        c5289q2Mo25154a.m25595w().m25571b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c5289q2Mo25154a.m25590r().m25570a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            c5289q2Mo25154a.m25595w().m25570a("Starting wakeful intent.");
            this.f29328a.mo25133a(context, className);
        }
    }
}
