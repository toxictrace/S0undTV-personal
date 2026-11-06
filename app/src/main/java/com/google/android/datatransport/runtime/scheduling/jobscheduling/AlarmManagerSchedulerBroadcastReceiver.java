package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import p076I3.AbstractC1129p;
import p076I3.C1134u;
import p175T3.AbstractC2456a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i8 = intent.getExtras().getInt("attemptNumber");
        C1134u.m5074f(context);
        AbstractC1129p.a aVarMo5037d = AbstractC1129p.m5065a().mo5035b(queryParameter).mo5037d(AbstractC2456a.m11551b(iIntValue));
        if (queryParameter2 != null) {
            aVarMo5037d.mo5036c(Base64.decode(queryParameter2, 0));
        }
        C1134u.m5072c().m5075e().m9392m(aVarMo5037d.mo5034a(), i8, new Runnable() { // from class: P3.a
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.m23416a();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m23416a() {
    }
}
