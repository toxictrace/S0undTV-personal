package p108M;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: M.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1584b {
    /* JADX INFO: renamed from: a */
    static Handler m7417a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
