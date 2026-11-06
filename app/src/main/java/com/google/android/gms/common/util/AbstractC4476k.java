package com.google.android.gms.common.util;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.common.util.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4476k {
    /* JADX INFO: renamed from: a */
    public static void m23458a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
