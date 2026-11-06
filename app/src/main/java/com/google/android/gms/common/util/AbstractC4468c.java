package com.google.android.gms.common.util;

import android.util.Base64;

/* JADX INFO: renamed from: com.google.android.gms.common.util.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4468c {
    /* JADX INFO: renamed from: a */
    public static String m23441a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }
}
