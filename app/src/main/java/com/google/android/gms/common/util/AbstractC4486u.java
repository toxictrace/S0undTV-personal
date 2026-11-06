package com.google.android.gms.common.util;

import android.os.StrictMode;

/* JADX INFO: renamed from: com.google.android.gms.common.util.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4486u {
    /* JADX INFO: renamed from: a */
    public static StrictMode.VmPolicy m23477a() {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (AbstractC4477l.m23466h()) {
            StrictMode.setVmPolicy(AbstractC4485t.m23476a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }
}
