package p331j4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: j4.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC6480f extends Handler {

    /* JADX INFO: renamed from: a */
    private final Looper f28621a;

    public HandlerC6480f(Looper looper) {
        super(looper);
        this.f28621a = Looper.getMainLooper();
    }

    public HandlerC6480f(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f28621a = Looper.getMainLooper();
    }
}
