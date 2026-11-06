package p099L;

import android.os.Build;

/* JADX INFO: renamed from: L.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1494b {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m6973a() {
        int i8 = Build.VERSION.SDK_INT;
        return i8 < 36 ? i8 * 100000 : Build.VERSION.SDK_INT_FULL;
    }
}
