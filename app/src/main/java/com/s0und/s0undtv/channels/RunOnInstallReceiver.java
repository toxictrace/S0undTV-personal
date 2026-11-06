package com.s0und.s0undtv.channels;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.concurrent.TimeUnit;
import p320i2.AbstractC6310O;
import p320i2.C6301F;
import p320i2.EnumC6327i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class RunOnInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC6310O.m31238d(context).mo31242c("Recommendations", EnumC6327i.KEEP, (C6301F) new C6301F.a(RecommendationWorker.class, 30L, TimeUnit.MINUTES).m31250a());
        }
    }
}
