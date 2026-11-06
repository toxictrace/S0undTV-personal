package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import p358m4.C6656n;
import p358m4.InterfaceC6655m;
import p418t0.AbstractC7299a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends AbstractC7299a implements InterfaceC6655m {

    /* JADX INFO: renamed from: c */
    private C6656n f21706c;

    @Override // p358m4.InterfaceC6655m
    /* JADX INFO: renamed from: a */
    public void mo25133a(Context context, Intent intent) {
        AbstractC7299a.m34313c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f21706c == null) {
            this.f21706c = new C6656n(this);
        }
        this.f21706c.m32166a(context, intent);
    }
}
