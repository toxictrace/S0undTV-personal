package com.google.android.gms.internal.measurement;

import android.net.Uri;
import p408s.C7161a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4744b4 {

    /* JADX INFO: renamed from: a */
    private static final C7161a f21300a = new C7161a();

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f21301b = 0;

    /* JADX INFO: renamed from: a */
    public static synchronized Uri m24391a(String str) {
        C7161a c7161a = f21300a;
        Uri uri = (Uri) c7161a.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        c7161a.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }
}
