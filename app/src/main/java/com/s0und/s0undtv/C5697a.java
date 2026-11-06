package com.s0und.s0undtv;

import android.content.Context;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3778C;
import androidx.lifecycle.InterfaceC3819p;
import p115M6.AbstractC1640c;
import p115M6.C1637a0;

/* JADX INFO: renamed from: com.s0und.s0undtv.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5697a implements InterfaceC3819p {

    /* JADX INFO: renamed from: n */
    private final Context f24902n;

    public C5697a(Context context) {
        this.f24902n = context.getApplicationContext();
    }

    @InterfaceC3778C(AbstractC3816m.a.ON_STOP)
    void onBackground() {
        AbstractC1640c.f7058H = true;
    }

    @InterfaceC3778C(AbstractC3816m.a.ON_START)
    void onForeground() {
        C1637a0.m7706i(this.f24902n);
    }
}
