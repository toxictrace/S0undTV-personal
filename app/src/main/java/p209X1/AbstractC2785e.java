package p209X1;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class AbstractC2785e {
    /* JADX INFO: renamed from: a */
    public static final Void m13183a(String str) {
        AbstractC6232n.m31003e(str, "key");
        throw new IllegalArgumentException("No valid saved state was found for the key '" + str + "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly.");
    }
}
