package p322i4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: i4.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC6359i extends Handler {

    /* JADX INFO: renamed from: a */
    private final Looper f28210a;

    public HandlerC6359i(Looper looper) {
        super(looper);
        this.f28210a = Looper.getMainLooper();
    }

    public HandlerC6359i(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f28210a = Looper.getMainLooper();
    }
}
