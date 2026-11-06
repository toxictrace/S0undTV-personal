package com.google.android.gms.internal.measurement;

import android.net.Uri;
import p408s.C7176p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.R3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4660R3 {

    /* JADX INFO: renamed from: a */
    private final C7176p f21151a;

    C4660R3(C7176p c7176p) {
        this.f21151a = c7176p;
    }

    /* JADX INFO: renamed from: a */
    public final String m23978a(Uri uri, String str, String str2, String str3) {
        C7176p c7176p = uri != null ? (C7176p) this.f21151a.get(uri.toString()) : null;
        if (c7176p == null) {
            return null;
        }
        return (String) c7176p.get("".concat(str3));
    }
}
