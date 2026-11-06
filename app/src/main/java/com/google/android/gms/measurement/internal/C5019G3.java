package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C4586J0;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.G3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5019G3 {

    /* JADX INFO: renamed from: a */
    final Context f21880a;

    /* JADX INFO: renamed from: b */
    Boolean f21881b;

    /* JADX INFO: renamed from: c */
    long f21882c;

    /* JADX INFO: renamed from: d */
    C4586J0 f21883d;

    /* JADX INFO: renamed from: e */
    boolean f21884e;

    /* JADX INFO: renamed from: f */
    final Long f21885f;

    /* JADX INFO: renamed from: g */
    String f21886g;

    public C5019G3(Context context, C4586J0 c4586j0, Long l8) {
        this.f21884e = true;
        AbstractC3261n.m14643j(context);
        Context applicationContext = context.getApplicationContext();
        AbstractC3261n.m14643j(applicationContext);
        this.f21880a = applicationContext;
        this.f21885f = l8;
        if (c4586j0 != null) {
            this.f21883d = c4586j0;
            this.f21884e = c4586j0.f20992p;
            this.f21882c = c4586j0.f20991o;
            this.f21886g = c4586j0.f20994r;
            Bundle bundle = c4586j0.f20993q;
            if (bundle != null) {
                this.f21881b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
