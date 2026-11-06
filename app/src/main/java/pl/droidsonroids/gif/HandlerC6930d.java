package pl.droidsonroids.gif;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.AbstractC3307b;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: renamed from: pl.droidsonroids.gif.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
class HandlerC6930d extends Handler {

    /* JADX INFO: renamed from: a */
    private final WeakReference f30018a;

    HandlerC6930d(C6927a c6927a) {
        super(Looper.getMainLooper());
        this.f30018a = new WeakReference(c6927a);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C6927a c6927a = (C6927a) this.f30018a.get();
        if (c6927a == null) {
            return;
        }
        if (message.what == -1) {
            c6927a.invalidateSelf();
            return;
        }
        Iterator it = c6927a.f29984u.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
    }
}
